package com.bytedance.platform.ka;

import X.C450870HfO;
import X.C450910HfS;
import X.InterfaceC450950HfW;
import android.app.Application;
import android.os.Build;
import android.os.IBinder;
import com.bytedance.platform.ka.ability.q.KaAbilityQ;

/* loaded from: classes3.dex */
public class SysPlatform extends C450910HfS {
    public final InterfaceC450950HfW LJ;

    private native int lockfNonBlock(String str);

    private native int unlockfNonBlock(int i);

    private native boolean waitpid(int i);

    public final int LIZJ(String str) {
        LIZIZ();
        if (this.LIZJ) {
            return lockfNonBlock(str);
        }
        return -1;
    }

    public final int LIZLLL(int i) {
        LIZIZ();
        if (this.LIZJ && i > 0) {
            return unlockfNonBlock(i);
        }
        return -1;
    }

    public final void LJ(int i) {
        LIZIZ();
        if (this.LIZJ) {
            waitpid(i);
        }
    }

    public SysPlatform(Application application, C450870HfO c450870HfO) {
        super(application, c450870HfO);
        this.LIZLLL = "sys-platform";
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            this.LJ = new KaAbilityQ(application, c450870HfO);
        } else if (i >= 26) {
            this.LJ = new InterfaceC450950HfW() { // from class: X.0HfV
                @Override // X.InterfaceC450950HfW
                public final int LIZ(IBinder iBinder, long[] jArr, String str, long j, String str2, String str3, String str4, String str5, String str6, boolean z, String str7, String str8, int i2, int i3) {
                    return -1;
                }
            };
        } else {
            UnDeadLog.d("not support less Android O");
        }
    }
}
