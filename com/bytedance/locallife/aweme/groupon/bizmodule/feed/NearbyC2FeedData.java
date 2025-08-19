package com.bytedance.locallife.aweme.groupon.bizmodule.feed;

import X.C973600bKl;
import X.C976610bPc;
import X.C978060bRx;
import X.InterfaceC972330bIi;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskConfig;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabConfig;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2FeedData<ITEM extends C2Model> implements InterfaceC972330bIi {
    public AtomicTaskConfig atomicTaskConfig;
    public final List<ITEM> cardList;
    public final List<ITEM> diamondCacheList;
    public final Extra extra;
    public C976610bPc feedConfig;
    public C978060bRx feedControlInfo;
    public final FeedTabConfig feedTabConfig;
    public final boolean hasMore;
    public final boolean isCache;
    public final boolean isError;
    public final boolean isFromHomepageApi;
    public final boolean isLoadMore;
    public final boolean isPreload;
    public final boolean isSuc;
    public final int pullType;
    public final int realFeedStartIndex;
    public C973600bKl refreshEvent;
    public final RefreshType refreshType;
    public final String serverLatency;

    public final AtomicTaskConfig getAtomicTaskConfig() {
        return this.atomicTaskConfig;
    }

    public final List<ITEM> getCardList() {
        return this.cardList;
    }

    public final List<ITEM> getDiamondCacheList() {
        return this.diamondCacheList;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final C976610bPc getFeedConfig() {
        return this.feedConfig;
    }

    public final C978060bRx getFeedControlInfo() {
        return this.feedControlInfo;
    }

    public final FeedTabConfig getFeedTabConfig() {
        return this.feedTabConfig;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final int getPullType() {
        return this.pullType;
    }

    public final int getRealFeedStartIndex() {
        return this.realFeedStartIndex;
    }

    public C973600bKl getRefreshEvent() {
        return this.refreshEvent;
    }

    public final RefreshType getRefreshType() {
        return this.refreshType;
    }

    public final String getServerLatency() {
        return this.serverLatency;
    }

    public final boolean isCache() {
        return this.isCache;
    }

    public final boolean isError() {
        return this.isError;
    }

    public final boolean isFromHomepageApi() {
        return this.isFromHomepageApi;
    }

    public final boolean isLoadMore() {
        return this.isLoadMore;
    }

    public final boolean isPreload() {
        return this.isPreload;
    }

    @Override // X.InterfaceC972330bIi
    public boolean isSuc() {
        return this.isSuc;
    }

    public final boolean isPartlyRefresh() {
        if (this.pullType == 10) {
            return true;
        }
        return false;
    }

    public final void setAtomicTaskConfig(AtomicTaskConfig atomicTaskConfig) {
        this.atomicTaskConfig = atomicTaskConfig;
    }

    public final void setFeedConfig(C976610bPc c976610bPc) {
        this.feedConfig = c976610bPc;
    }

    public final void setFeedControlInfo(C978060bRx c978060bRx) {
        this.feedControlInfo = c978060bRx;
    }

    @Override // X.InterfaceC972330bIi
    public void setRefreshEvent(C973600bKl c973600bKl) {
        this.refreshEvent = c973600bKl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NearbyC2FeedData(List<ITEM> cardList, boolean z, boolean z2, boolean z3, Extra extra, int i, String str, boolean z4, boolean z5, RefreshType refreshType, int i2, boolean z6, List<? extends ITEM> list, FeedTabConfig feedTabConfig) {
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        this.cardList = cardList;
        this.isLoadMore = z;
        this.hasMore = z2;
        this.isError = z3;
        this.extra = extra;
        this.pullType = i;
        this.serverLatency = str;
        this.isCache = z4;
        this.isPreload = z5;
        this.refreshType = refreshType;
        this.realFeedStartIndex = i2;
        this.isFromHomepageApi = z6;
        this.diamondCacheList = list;
        this.feedTabConfig = feedTabConfig;
        this.isSuc = !z3;
    }
}
