package com.ss.android.ugc.aweme.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;

@ABKey("pause_draw_background_white_list")
/* loaded from: classes.dex */
public final class PauseDrawBackgroundWhiteList {

    @Group(isDefault = true, value = "默认白名单列表")
    public static final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"com.ss.android.ugc.aweme.main.MainActivity", "com.ss.android.ugc.aweme.search.activity.SearchResultActivity", "com.ss.android.ugc.aweme.detail.ui.DetailActivity"});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PauseDrawBackgroundWhiteList$configValue$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.ab.PauseDrawBackgroundWhiteList$configValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                Set<String> set = PauseDrawBackgroundWhiteList.LIZ;
                Set<? extends String> set2 = (Set) aBManager.getValueSafely(true, "pause_draw_background_white_list", 31744, Set.class, set);
                if (set2 == null) {
                    Set<String> set3 = PauseDrawBackgroundWhiteList.LIZ;
                    return set;
                }
                return set2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.PauseDrawBackgroundWhiteList$configValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Set<String> set4 = PauseDrawBackgroundWhiteList.LIZ;
                return PauseDrawBackgroundWhiteList.LIZ;
            }
        }
    });
}
