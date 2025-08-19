package com.ss.android.ugc.aweme.setting.model;

import X.AbstractC1023460cdB;
import X.C1008460cEz;
import X.CallableC2256081DBz;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes44.dex */
public class BlackListModel extends AbstractC1023460cdB<User, BlackList> {
    public int mBlockSource;
    public int mIndex;

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        return false;
    }

    public final int LJIILIIL() {
        return this.mBlockSource;
    }

    public BlackListModel() {
        this(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<User> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((BlackList) t2).blockList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((BlackList) t2).hasMore) {
            return true;
        }
        return false;
    }

    public BlackListModel(int i) {
        this.mBlockSource = i;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        int i = 0;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC2256081DBz(this, i, i, i), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        int i = this.mIndex;
        BlackList blackList = (BlackList) this.mData;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC2256081DBz(this, i, blackList.hotsoonFilteredCount, blackList.hotsoonHasMore), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIILL, reason: merged with bridge method [inline-methods] */
    public final void handleData(BlackList blackList) {
        boolean z;
        if (blackList != 0 && !CollectionUtils.isEmpty(blackList.blockList)) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        int i = this.mListQueryType;
        if (i != 1) {
            if (i == 4) {
                if (blackList != 0) {
                    BlackList blackList2 = (BlackList) this.mData;
                    blackList2.hotsoonFilteredCount = blackList.hotsoonFilteredCount;
                    blackList2.hotsoonHasMore = blackList.hotsoonHasMore;
                    blackList2.hotsoonText = blackList.hotsoonText;
                }
                if (!z || (blackList != 0 && isHasMore())) {
                    ((BlackList) this.mData).blockList.addAll(blackList.blockList);
                    ((BlackList) this.mData).hasMore = blackList.hasMore;
                    this.mIndex = blackList.index;
                    return;
                }
                ((BlackList) this.mData).hasMore = false;
                return;
            }
            return;
        }
        this.mData = blackList;
        if (z && (blackList == 0 || !isHasMore())) {
            return;
        }
        this.mIndex = blackList.index;
    }
}
