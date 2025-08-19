package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("fold_replay_card_bundle_list")
/* loaded from: classes.dex */
public final class FoldReplayCardBundleListAB {

    @Group(isDefault = true, value = "开")
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FoldReplayCardBundleListAB$value$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.discover.absettings.FoldReplayCardBundleListAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                List<String> list = FoldReplayCardBundleListAB.LIZ;
                List<? extends String> list2 = (List) aBManager.getValueSafely(true, "fold_replay_card_bundle_list", 31744, List.class, list);
                if (list2 != null) {
                    return list2;
                }
                return list;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.abs1.FoldReplayCardBundleListAB$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return FoldReplayCardBundleListAB.LIZ;
            }
        }
    });
}
