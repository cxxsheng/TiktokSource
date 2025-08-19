package com.ss.android.ugc.aweme.setting;

import X.C1331430kdu;
import X.C840820Wrt;
import android.content.Context;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes22.dex */
public class DynamicCoverSettings {
    public static boolean shouldUseDynamicCover(Context context) {
        return C1331430kdu.LIZLLL();
    }

    public static void setShouldUseDynamicCover(Context context, boolean z) {
        KevaSpAopHook.getSharedPreferences(C840820Wrt.LIZJ(), "aweme_app", 0).edit().putBoolean("use_dynamic_cover", z).apply();
        C1331430kdu.LIZ.put(C1331430kdu.LJ("aweme_app", "use_dynamic_cover"), Boolean.valueOf(z));
    }
}
