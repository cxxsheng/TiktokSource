package ms.bd.c;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes48.dex */
public final class k0 {
    public final boolean a;
    public Context b;
    public WindowManager c;
    public View d;
    public boolean e = false;
    public final m0 g = new m0();
    public final LinkedBlockingDeque<m0> f = new LinkedBlockingDeque<>();
    public final Object h = new Object();

    static {
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b222ad", new byte[]{87, 63, 84, Byte.MAX_VALUE, 87, 125, 77, 26, 117, 103});
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "1110f3", new byte[]{44, 58, 84, 65, 102, 48, 55, 3});
    }

    public k0(Context context) {
        boolean zA = a(context);
        this.a = zA;
        if (zA) {
            this.b = context;
            this.c = (WindowManager) context.getSystemService((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "01d4fd", new byte[]{54, 58, 25, 68, 86, 100}));
        } else {
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "385538", new byte[]{6, 53, 83, 120, 5, 33, 28, 16, 114, 96});
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "7e7c84", new byte[]{9, 113, 65, 5, 11, 34, 45, 4, 118, 54, 52, 106, 77, 4, 20, 42, 59, 74, 38, 58, 53, 39, 74, 24, 19, 99, 51, 86, 103, 61, 50, 98, 64, 89});
        }
    }

    public static boolean a(Context context) {
        return Settings.canDrawOverlays(context);
    }

    public final boolean a() {
        return this.a;
    }

    public final void b() {
        int i;
        if (this.a) {
            if (this.d == null) {
                this.d = new j0(this, this.b);
            }
            if (!this.e) {
                if (Build.VERSION.SDK_INT >= 26) {
                    i = 2038;
                } else {
                    i = 2002;
                }
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(1, 1, i, 262152, -3);
                layoutParams.gravity = 8388661;
                try {
                    this.c.addView(this.d, layoutParams);
                } catch (Exception unused) {
                }
                this.e = true;
            }
        }
    }

    public final void d() {
        if (this.a) {
            this.g.f = SystemClock.uptimeMillis();
            this.g.a++;
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ca2239", new byte[]{47, 62, 28, 27, 81, 115, 61, 29, 62, 63, 50, 38, 82, 6, 81, 115, 61, 29, 62, 63, 47, 62, 28, 27, 76});
            m0 m0VarClone = this.g.clone();
            synchronized (this.h) {
                if (this.f.size() > 50) {
                    this.f.pop();
                }
                this.f.add(m0VarClone);
            }
            m0 m0Var = this.g;
            m0Var.b = 0L;
            m0Var.c = 0L;
        }
    }

    public final String c() {
        String string;
        if (!this.a) {
            m0 m0Var = this.g;
            m0Var.b = -1L;
            return m0Var.toString();
        }
        if (!this.f.isEmpty()) {
            synchronized (this.h) {
                int i = 0;
                this.f.size();
                LinkedBlockingDeque<m0> linkedBlockingDeque = this.f;
                int i2 = w1.a;
                if (linkedBlockingDeque != null && !linkedBlockingDeque.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    Iterator<m0> it = linkedBlockingDeque.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next().toString());
                        if (i < linkedBlockingDeque.size() - 1) {
                            sb.append((Object) '|');
                        }
                        i++;
                    }
                    string = sb.toString();
                } else {
                    string = "";
                }
                this.f.clear();
            }
            return string;
        }
        return "";
    }

    public final void a(boolean z) {
        if (this.a) {
            View view = this.d;
            if (view != null && this.e) {
                try {
                    this.c.removeView(view);
                } catch (Exception unused) {
                }
                this.e = false;
            }
            if (z) {
                this.d = null;
                m0 m0Var = this.g;
                m0Var.b = 0L;
                m0Var.c = 0L;
                m0Var.a = 0L;
            }
        }
    }
}
