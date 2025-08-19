package com.ss.android.ugc.aweme.feed.quick.uimodule.extension;

import Y.AComparatorS55S0000000_1;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VideoViewHolderTypeProvider {
    public static final VideoViewHolderTypeProvider LIZ = new VideoViewHolderTypeProvider();

    public final Map<Integer, FeedTypeConfig> createConfigs() {
        int feedType;
        FeedConfigExt.e1.getClass();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt = MonsterSingleTon.com_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt, "getServices(...)");
        List<FeedConfigExt> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt, new AComparatorS55S0000000_1(23)));
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_customview_CustomViewFeedConfigExt = MonsterSingleTon.com_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_customview_CustomViewFeedConfigExt(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_customview_CustomViewFeedConfigExt, "getServices(...)");
        mutableList.addAll(setCom_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_customview_CustomViewFeedConfigExt);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
        int i = 100;
        for (FeedConfigExt feedConfigExt : mutableList) {
            if (feedConfigExt.getFeedType() < 99) {
                feedType = feedConfigExt.getFeedType();
            } else {
                feedType = i;
                i++;
            }
            arrayList.add(TuplesKt.to(Integer.valueOf(feedType), new FeedTypeConfig(feedType, new ALambdaS885S0100000_1(feedConfigExt, 169), feedConfigExt.LJI(), new ALambdaS885S0100000_1(feedConfigExt, 170), feedConfigExt.getId())));
        }
        return MapsKt__MapsKt.toMap(arrayList);
    }
}
