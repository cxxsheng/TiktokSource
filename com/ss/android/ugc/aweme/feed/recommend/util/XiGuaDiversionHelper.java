package com.ss.android.ugc.aweme.feed.recommend.util;

import com.bytedance.keva.Keva;
import com.ss.ugc.aweme.JumpConfirmParam;
import com.ss.ugc.aweme.RelatedVideoStruct;
import com.ss.ugc.aweme.XiguaRelatedBarStruct;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class XiGuaDiversionHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(552));

    public static Keva LIZLLL() {
        return (Keva) LIZ.getValue();
    }

    public static boolean LIZ(RelatedVideoStruct relatedVideoStruct) {
        if (relatedVideoStruct == null) {
            return false;
        }
        int i = relatedVideoStruct.jumpXiguaType;
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(XiguaRelatedBarStruct xiguaRelatedBarStruct) {
        if (xiguaRelatedBarStruct == null) {
            return false;
        }
        int i = xiguaRelatedBarStruct.type;
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public static void LJ(boolean z) {
        if (z) {
            LIZLLL().storeInt("xg_native_lv_diversion_dialog_replay_shown_count", LIZLLL().getInt("xg_native_lv_diversion_dialog_replay_shown_count", 0) + 1);
        }
        LIZLLL().storeLong("xg_native_lv_diversion_show_last_time_ms", System.currentTimeMillis());
    }

    public static boolean LIZJ(RelatedVideoStruct relatedVideoStruct, XiguaRelatedBarStruct xiguaRelatedBarStruct) {
        JumpConfirmParam jumpConfirmParam = null;
        if (relatedVideoStruct != null && relatedVideoStruct.jumpConfirmParam != null) {
            jumpConfirmParam = relatedVideoStruct.jumpConfirmParam;
            Intrinsics.checkNotNull(jumpConfirmParam);
        } else if (xiguaRelatedBarStruct != null && xiguaRelatedBarStruct.jumpConfirmParam != null) {
            jumpConfirmParam = xiguaRelatedBarStruct.jumpConfirmParam;
            Intrinsics.checkNotNull(jumpConfirmParam);
        }
        if (jumpConfirmParam == null) {
            return false;
        }
        int i = LIZLLL().getInt("xg_native_lv_diversion_dialog_replay_shown_count", 0);
        long j = LIZLLL().getLong("xg_native_lv_diversion_show_last_time_ms", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jumpConfirmParam.enableReplayCount == 0) {
            LIZLLL().storeInt("xg_native_lv_diversion_dialog_replay_shown_count", 0);
        }
        long j2 = jumpConfirmParam.enableReplayCount;
        if (j2 <= 0 || i >= j2) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Intrinsics.checkNotNull(calendar);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(jCurrentTimeMillis);
        Intrinsics.checkNotNull(calendar2);
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        if (((int) ((calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / 86400000)) <= jumpConfirmParam.showFrequentDay) {
            return false;
        }
        return true;
    }
}
