package com.ss.android.ugc.aweme.feedliveshare.model;

import X.C0G64;
import X.C10K4;
import X.C1293250jeK;
import X.C1293260jeL;
import X.C147P;
import X.C14HE;
import X.C19273010Ll;
import X.C202557147k;
import X.C215293197g;
import X.C414230G5y;
import X.C807920Vfv;
import X.C920003bv;
import X.InterfaceC410620Fwf;
import Y.AConsumerS127S0100000_40;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feedliveshare.api.IFeedLiveShareApi;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedShareHostRecommendModel extends C0G64<Aweme, FeedItemList> {
    public boolean d = true;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(476));
    public final TreeMap<Integer, Long> f = new TreeMap<>();
    public final Map<Long, Aweme> g = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        FeedItemList feedItemList = (FeedItemList) this.mData;
        if (feedItemList == null || feedItemList.getHasMore() != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<Aweme> items;
        FeedItemList feedItemList = (FeedItemList) this.mData;
        if (feedItemList == null || (items = feedItemList.getItems()) == null) {
            return new ArrayList();
        }
        return items;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    public final void LJJ(Aweme aweme) {
        IMLog.i("xr/innerpush/fs, setFirstAweme");
        if (aweme != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(aweme);
            ?? feedItemList = new FeedItemList();
            feedItemList.setItems(arrayList);
            this.mData = feedItemList;
        }
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2 && (params[1] instanceof C202557147k)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IMLog.i("xr/innerpush/fs, request...loadMoreList");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedliveshare.model.FeedShareHostRequestParams");
        LJIJJ((C202557147k) obj);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IMLog.i("xr/innerpush/fs, request...refreshList");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedliveshare.model.FeedShareHostRequestParams");
        LJIJJ((C202557147k) obj);
        if (!this.d) {
            List list = (List) this.e.getValue();
            if (list != null) {
                list.clear();
            }
            this.f.clear();
            ((LinkedHashMap) this.g).clear();
        }
        this.d = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xr/innerpush/fs, request...setItems ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.i(StringBuilderCache.release(sb));
        FeedItemList feedItemList = (FeedItemList) this.mData;
        ?? feedItemList2 = feedItemList;
        if (feedItemList == null) {
            feedItemList2 = new FeedItemList();
        }
        feedItemList2.setItems(list);
        this.mData = feedItemList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        r1 = ((java.util.LinkedHashMap) r6.g).get(r2.getValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
    
        if (r1 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        r7.add(r2.getKey().intValue(), r1);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r7) {
        /*
            r6 = this;
            java.util.TreeMap<java.lang.Integer, java.lang.Long> r0 = r6.f
            if (r0 == 0) goto L8c
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L8c
            java.util.TreeMap<java.lang.Integer, java.lang.Long> r0 = r6.f
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L8b
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            int r1 = r7.size()
            java.lang.Object r0 = r2.getKey()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r1 < r0) goto L14
            java.util.Iterator r5 = r7.iterator()
        L34:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L5b
            java.lang.Object r4 = r5.next()
            r0 = r4
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r3 = r0.getAid()
            java.lang.Object r0 = r2.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L34
            if (r4 != 0) goto L76
        L5b:
            java.util.Map<java.lang.Long, com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r6.g
            java.lang.Object r0 = r2.getValue()
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L76
            java.lang.Object r0 = r2.getKey()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r7.add(r0, r1)
        L76:
            java.util.TreeMap<java.lang.Integer, java.lang.Long> r1 = r6.f
            java.lang.Object r0 = r2.getKey()
            r1.remove(r0)
            java.util.Map<java.lang.Long, com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r6.g
            java.lang.Object r0 = r2.getValue()
            r1.remove(r0)
            r6.LJJI(r7)
        L8b:
            return
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feedliveshare.model.FeedShareHostRecommendModel.LJJI(java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJJ(C202557147k c202557147k) {
        long maxCursor;
        long j;
        int iIntValue;
        long jLongValue;
        long jLongValue2;
        int iIntValue2;
        int iIntValue3;
        String strRelease;
        FeedItemList feedItemList;
        if (this.mListQueryType != 1 && (feedItemList = (FeedItemList) this.mData) != null) {
            maxCursor = feedItemList.getMaxCursor();
        } else {
            maxCursor = 0;
        }
        if (this.mListQueryType == 1) {
            j = 0;
        } else {
            j = -1;
        }
        Integer num = 0;
        Long lValueOf = Long.valueOf(maxCursor);
        Long lValueOf2 = Long.valueOf(j);
        Integer num2 = 6;
        c202557147k.getClass();
        Integer numValueOf = Integer.valueOf(this.mListQueryType);
        String str = c202557147k.LIZJ;
        C1293260jeL c1293260jeL = new C1293260jeL(num, lValueOf, lValueOf2, num2, null, null, numValueOf, null, null, null, null, null, null, null, null, null, 0, null, str, null, false);
        C19273010Ll.LIZJ("fetch_aweme", str, "host", null);
        if (!C147P.c) {
            C147P.f = SystemClock.elapsedRealtime();
        }
        IFeedLiveShareApi iFeedLiveShareApi = C414230G5y.LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        if (lValueOf2 != null) {
            jLongValue2 = lValueOf2.longValue();
        } else {
            jLongValue2 = 0;
        }
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        if (numValueOf != null) {
            iIntValue3 = numValueOf.intValue();
        } else {
            iIntValue3 = 1;
        }
        C1293250jeK c1293250jeK = new C1293250jeK();
        c1293250jeK.LIZ(iIntValue3, null, 0);
        int iLJIILLIIL = FreeFlowMemberServiceImpl.LJIJI().LJIILLIIL();
        int[] iArrLIZ = C10K4.LIZ(101);
        if (iArrLIZ == null) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iArrLIZ[0]);
            sb.append('_');
            sb.append(iArrLIZ[1]);
            strRelease = StringBuilderCache.release(sb);
        }
        String strLIZ = C807920Vfv.LIZ.LIZ("need_personal_recommend", ProfileManager.VERSION);
        C215293197g.LIZIZ.LJJJI().LIZIZ();
        String str2 = c1293260jeL.LJFF;
        double d = c1293250jeK.LIZLLL;
        int i = c1293250jeK.LJ;
        String str3 = c1293260jeL.LJII;
        String str4 = c1293260jeL.LJIIIIZZ;
        int i2 = c1293250jeK.LJFF;
        int i3 = c1293250jeK.LJI;
        String str5 = c1293250jeK.LIZ;
        String str6 = c1293250jeK.LJII;
        String str7 = c1293250jeK.LJIIIIZZ;
        String str8 = c1293250jeK.LIZIZ;
        String str9 = c1293250jeK.LIZJ;
        String str10 = c1293250jeK.LJIIIZ;
        int i4 = c1293250jeK.LJIIJ;
        String str11 = c1293250jeK.LJIIJJI;
        int i5 = c1293250jeK.LJIILJJIL;
        int i6 = c1293250jeK.LJIILL;
        int i7 = c1293250jeK.LJIILLIIL;
        String str12 = c1293260jeL.LJIILJJIL;
        int i8 = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        int iLJIILL = C14HE.LJIILL();
        Intrinsics.checkNotNull(strLIZ);
        int i9 = iIntValue3;
        Disposable disposableSubscribe = C414230G5y.LIZ.getFeedShareMixItemList(iIntValue, jLongValue, jLongValue2, iIntValue2, null, str2, d, i9, 0, i, "", str3, str4, 0, i2, i3, null, null, null, 0, -1L, str5, str6, str7, str8, str9, str10, null, i4, str11, i5, i6, i7, null, null, iLJIILLIIL, strRelease, str12, iLJIILL, strLIZ, 0, 0, null, SimpleLocationHelper.Companion.isLocationEnabled(), null, c202557147k.LIZJ, null, null, 0, Integer.valueOf(c202557147k.LIZLLL), c202557147k.LJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS513S0200000_40(this, c202557147k, 26), 51), new AConsumerS127S0100000_40((Function1) new ALambdaS513S0200000_40(this, c202557147k, 27), 51));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.a.add(disposableSubscribe);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0126  */
    /* JADX WARN: Type inference failed for: r14v0, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.ArrayList] */
    @Override // X.C0G80
    /* renamed from: LJIL, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(com.ss.android.ugc.aweme.feed.model.FeedItemList r14) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feedliveshare.model.FeedShareHostRecommendModel.handleData(com.ss.android.ugc.aweme.feed.model.FeedItemList):void");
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
        FeedItemList data = getData();
        if (data != null) {
            items = data.getItems();
        } else {
            items = null;
        }
        LJIIJJI(Boolean.TRUE, items);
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
        FeedItemList data = getData();
        if (data != null) {
            items = data.getItems();
        } else {
            items = null;
        }
        LJIIJJI(Boolean.TRUE, items);
        return zInsertItemList;
    }

    @Override // X.C0G64
    public final void LJIILIIL(int i, Aweme newData) {
        List<Aweme> arrayList;
        List<Aweme> items;
        Intrinsics.checkNotNullParameter(newData, "newData");
        FeedItemList data = getData();
        if (data == null || (arrayList = data.getItems()) == null) {
            arrayList = new ArrayList<>();
        }
        if (i < arrayList.size() && i >= 0) {
            if (i < arrayList.size()) {
                arrayList.set(i, newData);
            } else {
                arrayList.add(newData);
            }
            FeedItemList data2 = getData();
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
            FeedItemList data3 = getData();
            if (data3 != null) {
                items = data3.getItems();
            } else {
                items = null;
            }
            LJIIJJI(Boolean.FALSE, items);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position: ");
        sb.append(i);
        sb.append(", aweme: ");
        sb.append(newData);
        C147P.LIZ("replaceAweme error", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo r8, java.lang.String r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feedliveshare.model.FeedShareHostRecommendModel.LJIIZILJ(com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo, java.lang.String, kotlin.jvm.functions.Function0):void");
    }
}
