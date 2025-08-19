package com.ss.android.ugc.aweme.base.experiment;

import X.C1660490tCe;
import X.C21629519e6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("search_experience_opt_for_album_card")
/* loaded from: classes15.dex */
public final class SearchExperienceOptForAlbumCardExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchExperienceOptForAlbumCardExperiment$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.base.experiment.SearchExperienceOptForAlbumCardExperiment$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "search_experience_opt_for_album_card", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ex.SearchExperienceOptForAlbumCardExperiment$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });

    public static boolean LIZIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Aweme aweme) {
        if (LIZIZ() && LIZ(aweme)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        boolean zLJJJIL = C21629519e6.LJJJIL(aweme);
        boolean zLJIIJJI = C1660490tCe.LJIIJJI(aweme);
        boolean zIsAd = aweme.isAd();
        if (!zLJJJIL || zLJIIJJI || zIsAd) {
            return false;
        }
        return true;
    }
}
