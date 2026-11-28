package by.comfortfm.btn;
import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
public class FloatService extends Service {
    private WindowManager wm;
    private View btn;
    @Override
    public IBinder onBind(Intent intent) { return null; }
    @Override
    public void onCreate() {
        super.onCreate();
        wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        btn = new View(this);
        btn.setBackgroundColor(Color.argb(45, 255, 255, 255));
        int type = Build.VERSION.SDK_INT >= 26 ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY : WindowManager.LayoutParams.TYPE_PHONE;
        int size = (int) (42 * getResources().getDisplayMetrics().density);
        WindowManager.LayoutParams p = new WindowManager.LayoutParams(size, size, type, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE, PixelFormat.TRANSLUCENT);
        p.gravity = Gravity.BOTTOM | Gravity.RIGHT;
        p.x = 0;
        p.y = 0;
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = getPackageManager().getLaunchIntentForPackage("com.android.chrome");
                if (i == null) {
                    i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://comfortfm.by"));
                }
                i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(i);
            }
        });
        wm.addView(btn, p);
    }
    @Override
    public void onDestroy() {
        super.onDestroy();
        if (btn != null && wm != null) wm.removeView(btn);
    }
}
