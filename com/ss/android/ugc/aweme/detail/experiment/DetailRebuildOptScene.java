package com.ss.android.ugc.aweme.detail.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("detail_rebuild_opt_scene")
/* loaded from: classes.dex */
public final class DetailRebuildOptScene {

    @Group(isDefault = true, value = "线上对照")
    public static final String[] LIZ = {"others_homepage", "personal_homepage", "general_search", "search_result", "search_result_lifeservice_live", "search_result_live"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((DetailRebuildOptScene$list$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.detail.experiment.DetailRebuildOptScene$list$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                String[] strArr = DetailRebuildOptScene.LIZ;
                String[] strArr2 = (String[]) aBManager.getValueSafely(true, "detail_rebuild_opt_scene", 31744, strArr);
                if (strArr2 == null) {
                    String[] strArr3 = DetailRebuildOptScene.LIZ;
                    return strArr;
                }
                return strArr2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ex.DetailRebuildOptScene$list$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                String[] strArr4 = DetailRebuildOptScene.LIZ;
                return DetailRebuildOptScene.LIZ;
            }
        }
    });
}
