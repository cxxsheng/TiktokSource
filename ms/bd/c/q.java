package ms.bd.c;

import android.hardware.display.DisplayManager;
import android.text.TextUtils;
import android.view.Display;

/* loaded from: classes3.dex */
public final class q implements DisplayManager.DisplayListener {
    public DisplayManager a;

    public q(DisplayManager displayManager) {
        this.a = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
        try {
            Display[] displays = this.a.getDisplays();
            int length = displays.length;
            if (length > 0) {
                q1 q1VarA = q1.a();
                q1VarA.getClass();
                String strB = q1.b(displays);
                String strA = q1.a(displays);
                q1VarA.a(length);
                if (!TextUtils.isEmpty(strB)) {
                    q1VarA.b(strB);
                }
                if (!TextUtils.isEmpty(strA)) {
                    q1VarA.a(strA);
                }
                q1VarA.a(System.currentTimeMillis() / 1000);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
        try {
            Display[] displays = this.a.getDisplays();
            int length = displays.length;
            if (length > 0) {
                q1 q1VarA = q1.a();
                q1VarA.getClass();
                String strB = q1.b(displays);
                String strA = q1.a(displays);
                q1VarA.a(length);
                if (!TextUtils.isEmpty(strB)) {
                    q1VarA.b(strB);
                }
                if (!TextUtils.isEmpty(strA)) {
                    q1VarA.a(strA);
                }
                q1VarA.b(System.currentTimeMillis() / 1000);
            }
        } catch (Exception unused) {
        }
    }
}
