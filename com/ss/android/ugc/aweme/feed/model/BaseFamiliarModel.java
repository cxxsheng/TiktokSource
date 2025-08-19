package com.ss.android.ugc.aweme.feed.model;

import X.C1020750cYo;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020390cYE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.mvp.TetrisBaseListModel;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS49S0210000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class BaseFamiliarModel<PARAM extends InterfaceC1020390cYE> extends TetrisBaseListModel<PARAM, FamiliarFeedList, FamiliarFeed, BaseFamiliarModel<InterfaceC1020390cYE>> {
    public int autoPullCount;
    public int dataLoadType;
    public String familiarCountContext;
    public List<String> forceInsertAwemeIds;
    public boolean isAfterPreload;
    public Boolean isUnfollowFeed;
    public String lastHeadAwemeAid;
    public boolean tempAfterPreloadSameData;
    public int yellowPointCount;
    public Set<String> yellowPointGids;
    public final Set<String> duplicateAawemeIdSet = new LinkedHashSet();
    public int lastReadPosition = -1;
    public int requestTypeAfterPreload = 1;
    public int requestTypeBeforeAutoPull = 1;
    public int requestTypeAfterCache = 1;

    public boolean LJJLIIIJJI() {
        return false;
    }

    public boolean LJJLIIIJLLLLLLLZ() {
        return false;
    }

    public final void LJJLIL() {
        this.autoPullCount = 0;
    }

    public final void LJLIL() {
        this.requestTypeAfterCache = 4;
    }

    public final void LJLILLLLZI() {
        this.requestTypeAfterPreload = 4;
    }

    @Override // X.AbstractC1023460cdB
    public boolean isHasMore() {
        return false;
    }

    public final int LJJJJ() {
        return this.autoPullCount;
    }

    public final Set<String> LJJJJI() {
        return this.duplicateAawemeIdSet;
    }

    public final String LJJJJIZL() {
        return this.familiarCountContext;
    }

    public final List<String> LJJJJJ() {
        return this.forceInsertAwemeIds;
    }

    public final Boolean LJJJJJL() {
        return this.isUnfollowFeed;
    }

    public final int LJJJJL() {
        return this.dataLoadType;
    }

    public final int LJJJJLI() {
        return this.lastReadPosition;
    }

    public final int LJJJJLL() {
        return this.requestTypeAfterCache;
    }

    public final int LJJJJZ() {
        return this.requestTypeAfterPreload;
    }

    public final int LJJJJZI() {
        return this.requestTypeBeforeAutoPull;
    }

    public final boolean LJJJLL() {
        return this.tempAfterPreloadSameData;
    }

    public final int LJJJLZIJ() {
        return this.yellowPointCount;
    }

    public final Set<String> LJJLI() {
        return this.yellowPointGids;
    }

    public final boolean LJJLIIIJ() {
        return this.isAfterPreload;
    }

    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel
    public final List<InterfaceC1020310cY6<PARAM, BaseFamiliarModel<InterfaceC1020390cYE>>> LJJIIJ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel
    public final List<InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>>> LJJIIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final boolean LJJLIIIJILLIZJL() {
        if (this.autoPullCount > 0) {
            return true;
        }
        return false;
    }

    public final void LJJJIL() {
        this.yellowPointCount = 0;
        this.yellowPointGids = null;
        this.familiarCountContext = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public List<FamiliarFeed> getItems() {
        return ((FamiliarFeedList) this.mData).getItems();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJJLIIIIJ() {
        List<FamiliarFeed> items;
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        String str;
        FamiliarFeedList familiarFeedList = (FamiliarFeedList) this.mData;
        if (familiarFeedList == null || (items = familiarFeedList.getItems()) == null || (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.getOrNull(items, 0)) == null || (aweme = baseFlowFeed.getAweme()) == null || (str = aweme.aid) == null) {
            return false;
        }
        return !Intrinsics.areEqual(str, this.lastHeadAwemeAid);
    }

    public final void LJJLJ(boolean z) {
        this.isAfterPreload = z;
    }

    public final void LJJLJLI(int i) {
        this.autoPullCount = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJJLL(FamiliarFeedList familiarFeedList) {
        this.mData = familiarFeedList;
    }

    public final void LJJZ(String str) {
        this.familiarCountContext = str;
    }

    public final void LJJZZI(List<String> list) {
        this.forceInsertAwemeIds = list;
    }

    public final void LJJZZIII(boolean z) {
        this.mIsNewDataEmpty = z;
    }

    public final void LJLI(int i) {
        this.dataLoadType = i;
    }

    public final void LJLIIIL(String str) {
        this.lastHeadAwemeAid = str;
    }

    public final void LJLIIL(int i) {
        this.lastReadPosition = i;
    }

    public final void LJLJI(int i) {
        this.requestTypeBeforeAutoPull = i;
    }

    public final void LJLJJI(boolean z) {
        this.tempAfterPreloadSameData = z;
    }

    public final void LJLJJL(int i) {
        this.yellowPointCount = i;
    }

    public final void LJLJJLL(Set<String> set) {
        this.yellowPointGids = set;
    }

    public final void LJL(boolean z) {
        this.isUnfollowFeed = Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJJJ(FamiliarFeed targetFeed) {
        Intrinsics.checkNotNullParameter(targetFeed, "targetFeed");
        FamiliarFeedModelUtils familiarFeedModelUtils = FamiliarFeedModelUtils.INSTANCE;
        FamiliarFeedList familiarFeedList = (FamiliarFeedList) this.mData;
        ALambdaS49S0210000_23 aLambdaS49S0210000_23 = new ALambdaS49S0210000_23(false, (boolean) targetFeed, (FamiliarFeed) this, (BaseFamiliarModel<InterfaceC1020390cYE>) 2);
        familiarFeedModelUtils.getClass();
        return FamiliarFeedModelUtils.LJFF(familiarFeedList, targetFeed, aLambdaS49S0210000_23);
    }

    public final boolean LJJLIIIJLJLI(FamiliarFeed familiarFeed) {
        String str;
        Intrinsics.checkNotNullParameter(familiarFeed, "familiarFeed");
        List<String> list = this.forceInsertAwemeIds;
        if (list != null) {
            Aweme aweme = familiarFeed.getAweme();
            if (aweme != null) {
                str = aweme.aid;
            } else {
                str = null;
            }
            return CollectionsKt___CollectionsKt.contains(list, str);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJLIIJ(String method) {
        String strRelease;
        String strLJJLJ;
        Intrinsics.checkNotNullParameter(method, "method");
        if (method.length() == 0) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" at ");
            sb.append(method);
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update ");
        sb2.append(getClass().getSimpleName());
        sb2.append(" feed: ");
        FamiliarFeedList familiarFeedList = (FamiliarFeedList) this.mData;
        if (familiarFeedList != null) {
            strLJJLJ = familiarFeedList.LJJLJ();
        } else {
            strLJJLJ = null;
        }
        sb2.append(strLJJLJ);
        sb2.append(' ');
        sb2.append(strRelease);
        CrashlyticsWrapper.log(4, "FamiliarFeedModel", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJJIJL(FamiliarFeedList rawData, List<FamiliarFeed> dataList) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        rawData.setItems(dataList);
        this.mData = rawData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJJIZ(FamiliarFeedList rawData, List<FamiliarFeed> dataList) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        if (this.mData == 0) {
            this.mData = rawData;
            CrashlyticsWrapper.log(4, "FamiliarFeedModel", "addTolerateData: mData is null");
        } else if (!dataList.isEmpty()) {
            ((FamiliarFeedList) this.mData).LJJLIIIJLLLLLLLZ(dataList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJJIJIL(FamiliarFeedList rawData, List<FamiliarFeed> dataList) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        T t2 = this.mData;
        if (t2 == 0) {
            this.mData = rawData;
            CrashlyticsWrapper.log(4, "FamiliarFeedModel", "addNewDataThroughAppend: mData is null");
            return;
        }
        ((FamiliarFeedList) t2).setCursor(rawData.getCursor());
        ((FamiliarFeedList) this.mData).setLevel(rawData.getLevel());
        ((FamiliarFeedList) this.mData).LJLJJI(rawData.LJJZZIII());
        ((FamiliarFeedList) this.mData).setHasMore(rawData.getHasMore());
        ((FamiliarFeedList) this.mData).setLastViewData(rawData.getLastViewData());
        this.mData.getClass();
        if (!dataList.isEmpty()) {
            ((FamiliarFeedList) this.mData).LJJLIIIJLLLLLLLZ(dataList);
        }
    }
}
