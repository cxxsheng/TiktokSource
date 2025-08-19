package com.ss.android.ugc.aweme.search.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("search_poi_auth_popup_blacklist")
/* loaded from: classes13.dex */
public final class SearchPoiAuthPopupBlacklistSettings {
    public static final SearchPoiAuthPopupBlacklistSettings LIZ = new SearchPoiAuthPopupBlacklistSettings();

    @Group(isDefault = true, value = "搜索场景定位授权弹窗控制黑名单")
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(849));
}
