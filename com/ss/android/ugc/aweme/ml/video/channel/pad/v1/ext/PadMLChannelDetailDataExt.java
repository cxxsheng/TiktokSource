package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.ext;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt;
import com.ss.android.ugc.aweme.ml.video.channel.inner.manager.CacheType;
import com.ss.android.ugc.aweme.ml.video.channel.inner.manager.InnerCacheManager;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes28.dex */
public final class PadMLChannelDetailDataExt extends MLVideoChannelDetailDataExt {
    @Override // com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        List<Aweme> mutableList;
        Aweme injectData = getInjectData();
        if (injectData == null) {
            return null;
        }
        List<? extends Aweme> list = InnerCacheManager.LIZ;
        setCache(InnerCacheManager.LJ(CacheType.Normal, null));
        List<Aweme> cache = getCache();
        if (cache != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) cache)) != null) {
            mutableList.add(0, injectData);
            return mutableList;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(injectData);
    }
}
