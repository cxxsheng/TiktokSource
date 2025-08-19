package com.ss.android.ugc.aweme.feedliveshare.screen.model;

import X.C0G64;
import X.C19265110Ik;
import X.C414110G5m;
import X.InterfaceC410620Fwf;
import Y.AConsumerS97S0100000_9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.screen.api.IFeedLiveShareProfileApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FlsChallengeAwemeListModel extends C0G64<Aweme, ChallengeAwemeList> {
    public final C19265110Ik d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        if (((ChallengeAwemeList) this.mData).getHasMore() == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<Aweme> items;
        List<Aweme> mutableList;
        ChallengeAwemeList challengeAwemeList = (ChallengeAwemeList) this.mData;
        if (challengeAwemeList == null || (items = challengeAwemeList.getItems()) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) items)) == null) {
            return new ArrayList();
        }
        return mutableList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIZILJ() {
        long cursor;
        ChallengeAwemeList challengeAwemeList;
        if (this.mListQueryType != 1 && (challengeAwemeList = (ChallengeAwemeList) this.mData) != null) {
            cursor = challengeAwemeList.getCursor();
        } else {
            cursor = 0;
        }
        IFeedLiveShareProfileApi iFeedLiveShareProfileApi = C414110G5m.LIZ;
        C19265110Ik c19265110Ik = this.d;
        String challengeId = c19265110Ik.LIZ;
        boolean z = c19265110Ik.LIZJ;
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            linkedHashMap.put("hashtag_name", challengeId);
            linkedHashMap.put("query_type", ProfileManager.VERSION);
        } else {
            linkedHashMap.put("ch_id", challengeId);
            linkedHashMap.put("query_type", "0");
        }
        this.a.add(C414110G5m.LIZ.getChallengeAweme(cursor, 20, 2, linkedHashMap, 0L, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 187), 22), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 188), 22)));
    }

    public FlsChallengeAwemeListModel(C19265110Ik challengeParams) {
        Intrinsics.checkNotNullParameter(challengeParams, "challengeParams");
        this.d = challengeParams;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ();
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ();
    }

    @Override // X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!checkParams(params)) {
            return false;
        }
        this.mIsLoading = true;
        Object obj = params[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        this.mListQueryType = iIntValue;
        if (iIntValue != 1) {
            if (iIntValue == 4) {
                LJIIZILJ();
            }
            return true;
        }
        LJIIZILJ();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00aa A[PHI: r1
      0x00aa: PHI (r1v2 java.util.List) = (r1v0 java.util.List), (r1v3 java.util.List) binds: [B:48:0x00a7, B:53:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b4  */
    @Override // X.C0G80
    /* renamed from: LJIJJ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList r9) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feedliveshare.screen.model.FlsChallengeAwemeListModel.handleData(com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList):void");
    }

    @Override // X.AbstractC1023460cdB
    public final boolean insertItem(Object obj, int i) {
        List<Aweme> items;
        boolean zInsertItem = super.insertItem(obj, i);
        this.mListQueryType = 1;
        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onSuccess();
            }
        }
        ChallengeAwemeList data = getData();
        if (data != null) {
            items = data.getItems();
        } else {
            items = null;
        }
        LJIIJJI(Boolean.FALSE, items);
        return zInsertItem;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean insertItemList(List<Aweme> list, int i) {
        List<Aweme> items;
        boolean zInsertItemList = super.insertItemList(list, i);
        this.mListQueryType = 1;
        List<InterfaceC410620Fwf> list2 = this.mNotifyListeners;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onSuccess();
            }
        }
        ChallengeAwemeList data = getData();
        if (data != null) {
            items = data.getItems();
        } else {
            items = null;
        }
        LJIIJJI(Boolean.FALSE, items);
        return zInsertItemList;
    }

    @Override // X.C0G64
    public final void LJIILIIL(int i, Aweme newData) {
        List<Aweme> arrayList;
        List<Aweme> items;
        Intrinsics.checkNotNullParameter(newData, "newData");
        ChallengeAwemeList data = getData();
        if (data == null || (arrayList = data.getItems()) == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.size() > i - 1) {
            arrayList.set(i, newData);
        } else {
            arrayList.add(newData);
        }
        ChallengeAwemeList data2 = getData();
        if (data2 != null) {
            data2.setItems(arrayList);
        }
        this.mListQueryType = 6;
        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onSuccess();
            }
        }
        ChallengeAwemeList data3 = getData();
        if (data3 != null) {
            items = data3.getItems();
        } else {
            items = null;
        }
        LJIIJJI(Boolean.FALSE, items);
    }
}
