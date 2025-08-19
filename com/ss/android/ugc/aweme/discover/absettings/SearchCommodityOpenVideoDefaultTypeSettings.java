package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;

@ABKey("open_video_callback_whitelist")
/* loaded from: classes.dex */
public final class SearchCommodityOpenVideoDefaultTypeSettings {

    @Group(isDefault = true, value = "白名单")
    public static final Set<String> LIZ = SetsKt__SetsKt.emptySet();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchCommodityOpenVideoDefaultTypeSettings$whiteList$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.discover.absettings.SearchCommodityOpenVideoDefaultTypeSettings$whiteList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            ABManager aBManager = ABManager.getInstance();
            Set<String> set = SearchCommodityOpenVideoDefaultTypeSettings.LIZ;
            Set<? extends String> set2 = (Set) aBManager.getValueSafely(true, "open_video_callback_whitelist", 31744, Set.class, set);
            if (set2 == null) {
                Set<String> set3 = SearchCommodityOpenVideoDefaultTypeSettings.LIZ;
                return set;
            }
            return set2;
        }
    });
}
