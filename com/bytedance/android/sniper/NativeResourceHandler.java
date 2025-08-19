package com.bytedance.android.sniper;

import X.C1276890jDw;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NativeResourceHandler {
    public C1276890jDw LIZ;

    private final native void initRecorder(String str);

    private final native void recordResourceId(boolean z, int i);

    public final void LIZ(int i) {
        C1276890jDw c1276890jDw = this.LIZ;
        if (c1276890jDw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sniper");
        }
        recordResourceId(c1276890jDw.LIZLLL, i);
    }

    public final void LIZIZ(C1276890jDw c1276890jDw) {
        this.LIZ = c1276890jDw;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("sniper_record");
        String strLIZJ = c1276890jDw.LIZJ();
        if (strLIZJ != null) {
            initRecorder(strLIZJ);
        }
    }
}
