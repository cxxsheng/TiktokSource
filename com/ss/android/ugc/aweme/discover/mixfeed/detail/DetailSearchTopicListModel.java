package com.ss.android.ugc.aweme.discover.mixfeed.detail;

import X.AbstractC1023460cdB;
import X.C1008460cEz;
import X.C1972707hK;
import X.C21629519e6;
import X.C410200Fvz;
import Y.ACallableS0S2001100_9;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DetailSearchTopicListModel extends AbstractC1023460cdB<Aweme, ChallengeAwemeList> {
    public boolean a;

    @Override // X.C0G80, X.InterfaceC1351250l9s
    public final boolean isLoading() {
        return this.a;
    }

    public DetailSearchTopicListModel() {
        new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((ChallengeAwemeList) t2).isHasMore()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<Aweme> items;
        ArrayList arrayList = new ArrayList();
        T t2 = this.mData;
        if (t2 == 0) {
            items = null;
        } else {
            items = ((ChallengeAwemeList) t2).getItems();
        }
        if (!CollectionUtils.isEmpty(items)) {
            Intrinsics.checkNotNull(items);
            arrayList.addAll(items);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        T t2 = this.mData;
        if ((t2 == 0 || !((ChallengeAwemeList) t2).isHasMore()) && CollectionUtils.isEmpty(getItems())) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean deleteItem(Aweme aweme) {
        Aweme deleteItem = aweme;
        Intrinsics.checkNotNullParameter(deleteItem, "deleteItem");
        return C21629519e6.LIZIZ(getItems(), deleteItem, this.mNotifyListeners);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        long cursor;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        if (isDataEmpty()) {
            cursor = 0;
        } else {
            cursor = ((ChallengeAwemeList) this.mData).getCursor();
        }
        this.a = true;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS0S2001100_9(str, cursor, 1), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        this.a = true;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS0S2001100_9((String) obj, 0L, 1), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        List<Aweme> mutableList;
        if (this.mData == 0) {
            this.mData = new ChallengeAwemeList();
        }
        ((ChallengeAwemeList) this.mData).setHasMore(1);
        ChallengeAwemeList challengeAwemeList = (ChallengeAwemeList) this.mData;
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        challengeAwemeList.setItems(mutableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public final void handleData(ChallengeAwemeList data) {
        boolean z;
        List<Aweme> items;
        Aweme aweme;
        List<Aweme> items2;
        int isTop;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = false;
        C1972707hK.LIZ.LJII(data.getLogPb(), data.getRequestId());
        if (CollectionUtils.isEmpty(data.getItems()) && !data.isHasMore()) {
            z = true;
        } else {
            z = false;
        }
        this.mIsNewDataEmpty = z;
        if (!z) {
            if (data.getItems() != null && (items = data.getItems()) != null) {
                int size = items.size();
                for (int i = 0; i < size; i++) {
                    List<Aweme> items3 = data.getItems();
                    String aid = null;
                    if (items3 != null) {
                        aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(items3, i);
                    } else {
                        aweme = null;
                    }
                    Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme);
                    if (awemeLLIIIZ != null) {
                        List<Aweme> items4 = data.getItems();
                        if (items4 != null && (aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(items4, i)) != null) {
                            isTop = aweme2.getIsTop();
                        } else {
                            isTop = 0;
                        }
                        awemeLLIIIZ.setIsTop(isTop);
                    }
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    if (awemeLLIIIZ != null) {
                        aid = awemeLLIIIZ.getAid();
                    }
                    sb.append(aid);
                    sb.append("3000");
                    iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), data.getRequestId());
                    if (awemeLLIIIZ != null && (items2 = data.getItems()) != null) {
                        items2.set(i, awemeLLIIIZ);
                    }
                }
            }
            int i2 = this.mListQueryType;
            if (i2 != 1) {
                if (i2 == 4) {
                    if (data.getItems() != null) {
                        if (CollectionUtils.isEmpty(((ChallengeAwemeList) this.mData).getItems())) {
                            ((ChallengeAwemeList) this.mData).setItems(data.getItems());
                        } else {
                            List<Aweme> items5 = ((ChallengeAwemeList) this.mData).getItems();
                            if (items5 == null) {
                                items5 = new ArrayList<>();
                            }
                            List items6 = data.getItems();
                            if (items6 == null) {
                                items6 = new ArrayList();
                            }
                            C410200Fvz.LIZ(items5, items6, AFLambdaS414S0000000_1.get$arr$(67));
                        }
                    }
                    ((ChallengeAwemeList) this.mData).setCursor(data.getCursor());
                    ((ChallengeAwemeList) this.mData).setHasMore(data.getHasMore() & ((ChallengeAwemeList) this.mData).getHasMore());
                    return;
                }
                return;
            }
            this.mData = data;
            return;
        }
        T t2 = this.mData;
        if (t2 != 0) {
            ((ChallengeAwemeList) t2).setHasMore(0);
        }
    }
}
