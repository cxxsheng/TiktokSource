package com.bytedance.platform.ka.ability.q;

import X.C450870HfO;
import X.C450910HfS;
import X.InterfaceC450950HfW;
import android.app.Application;
import android.os.IBinder;
import com.bytedance.platform.ka.UnDeadLog;

/* loaded from: classes3.dex */
public class KaAbilityQ extends C450910HfS implements InterfaceC450950HfW {
    private native int doKaOnNative(IBinder iBinder, long[] jArr, String str, long j, String str2, String str3, String str4, String str5, String str6, boolean z, String str7, String str8, int i, int i2);

    public KaAbilityQ(Application application, C450870HfO c450870HfO) {
        super(application, c450870HfO);
        this.LIZLLL = "undead_native_ability_q";
    }

    @Override // X.InterfaceC450950HfW
    public final int LIZ(IBinder iBinder, long[] jArr, String str, long j, String str2, String str3, String str4, String str5, String str6, boolean z, String str7, String str8, int i, int i2) {
        LIZIZ();
        if (this.LIZJ) {
            UnDeadLog.d("KaAbilityQ", "library load success,invoke doKaOnNative");
            return doKaOnNative(iBinder, jArr, str, j, str2, str3, str4, str5, str6, z, str7, str8, i, i2);
        }
        UnDeadLog.e("KaAbilityQ", "library load failed,not doKA");
        return -1;
    }
}
