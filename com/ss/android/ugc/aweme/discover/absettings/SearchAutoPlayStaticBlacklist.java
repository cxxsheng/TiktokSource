package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("search_autoplay_static_blacklist")
/* loaded from: classes13.dex */
public final class SearchAutoPlayStaticBlacklist {
    public static final SearchAutoPlayStaticBlacklist LIZ = new SearchAutoPlayStaticBlacklist();

    @Group(isDefault = true, value = "搜索自动播放静态卡过滤白名单")
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(452));

    @JvmStatic
    public static final List<String> LIZ() {
        List<String> list;
        if (SearchAbPreloadExp.LIZIZ) {
            LIZ.getClass();
            return (List) LIZJ.getValue();
        }
        ABManager aBManager = ABManager.getInstance();
        List<String> list2 = LIZIZ;
        List list3 = (List) aBManager.getValueSafely(true, "search_autoplay_static_blacklist", 31744, List.class, list2);
        if (list3 == null || (list = CollectionsKt___CollectionsKt.toList(list3)) == null) {
            return list2;
        }
        return list;
    }
}
