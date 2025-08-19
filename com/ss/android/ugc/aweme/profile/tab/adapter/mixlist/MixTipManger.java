package com.ss.android.ugc.aweme.profile.tab.adapter.mixlist;

import X.C19308210Yz;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.mix.experiment.CompilationCreationTipExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MixTipManger {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(586));
    public static boolean LIZIZ;

    public static Keva LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static String LIZIZ() {
        return AccountProxyService.userService().getCurUser().getSecUid();
    }

    public static boolean LIZJ() {
        if (C19308210Yz.LIZ(CompilationCreationTipExperiment.LIZ())) {
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser == null || curUser.getRecMixCount() <= 0) {
                return false;
            }
        } else {
            User curUser2 = AccountProxyService.userService().getCurUser();
            if (curUser2 == null || curUser2.getAutoMixCount() <= 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZLLL() {
        boolean zLIZJ = LIZJ();
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("manage_mix_tip_show_frequency_of");
        String strLIZIZ = LIZIZ();
        String str = "";
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        sb.append(strLIZIZ);
        int i = kevaLIZ.getInt(StringBuilderCache.release(sb), 0);
        Keva kevaLIZ2 = LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("manage_mix_tip_click_frequency_of");
        String strLIZIZ2 = LIZIZ();
        if (strLIZIZ2 != null) {
            str = strLIZIZ2;
        }
        sb2.append(str);
        int i2 = kevaLIZ2.getInt(StringBuilderCache.release(sb2), 0);
        if ((!zLIZJ || i >= 10 || i2 >= 3) && !LIZIZ) {
            return false;
        }
        return true;
    }

    public static void LJ() {
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mix_tip_click_frequency_of");
        String strLIZIZ = LIZIZ();
        String str = "";
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        sb.append(strLIZIZ);
        int i = kevaLIZ.getInt(StringBuilderCache.release(sb), 0);
        Keva kevaLIZ2 = LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mix_tip_click_frequency_of");
        String strLIZIZ2 = LIZIZ();
        if (strLIZIZ2 == null) {
            strLIZIZ2 = "";
        }
        sb2.append(strLIZIZ2);
        kevaLIZ2.storeInt(StringBuilderCache.release(sb2), i + 1);
        if (C19308210Yz.LIZ(CompilationCreationTipExperiment.LIZ())) {
            Keva kevaLIZ3 = LIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mix_tip_show_frequency_of");
            String strLIZIZ3 = LIZIZ();
            if (strLIZIZ3 != null) {
                str = strLIZIZ3;
            }
            sb3.append(str);
            kevaLIZ3.storeInt(StringBuilderCache.release(sb3), 0);
        }
    }

    public static void LJFF(boolean z) {
        String str = "";
        if (z) {
            Keva kevaLIZ = LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mix_tip_show_frequency_of");
            String strLIZIZ = LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            sb.append(strLIZIZ);
            int i = kevaLIZ.getInt(StringBuilderCache.release(sb), 0);
            Keva kevaLIZ2 = LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mix_tip_show_frequency_of");
            String strLIZIZ2 = LIZIZ();
            if (strLIZIZ2 != null) {
                str = strLIZIZ2;
            }
            sb2.append(str);
            kevaLIZ2.storeInt(StringBuilderCache.release(sb2), i + 1);
            return;
        }
        if (C19308210Yz.LIZ(CompilationCreationTipExperiment.LIZ())) {
            Keva kevaLIZ3 = LIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mix_tip_close_from");
            String strLIZIZ3 = LIZIZ();
            if (strLIZIZ3 != null) {
                str = strLIZIZ3;
            }
            sb3.append(str);
            kevaLIZ3.storeLong(StringBuilderCache.release(sb3), System.currentTimeMillis());
            return;
        }
        Keva kevaLIZ4 = LIZ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("mix_tip_show_frequency_of");
        String strLIZIZ4 = LIZIZ();
        if (strLIZIZ4 != null) {
            str = strLIZIZ4;
        }
        sb4.append(str);
        kevaLIZ4.storeInt(StringBuilderCache.release(sb4), 3);
    }
}
