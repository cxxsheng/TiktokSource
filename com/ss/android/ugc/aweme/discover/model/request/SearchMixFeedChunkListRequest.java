package com.ss.android.ugc.aweme.discover.model.request;

import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public final class SearchMixFeedChunkListRequest extends SearchMixFeedListCommonRequest<ChunkDataStream<SearchMixFeedList>> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty searchReRankInfo$delegate;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SearchMixFeedChunkListRequest.class, "searchReRankInfo", "getSearchReRankInfo()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public SearchMixFeedChunkListRequest(String str) {
        super(str);
        this.searchReRankInfo$delegate = LIZIZ(new ALambdaS857S0100000_26(this, 116));
    }
}
