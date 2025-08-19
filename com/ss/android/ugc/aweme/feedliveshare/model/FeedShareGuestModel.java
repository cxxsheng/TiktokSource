package com.ss.android.ugc.aweme.feedliveshare.model;

import X.AbstractC1023460cdB;
import X.AnonymousClass1477;
import X.AnonymousClass1478;
import X.C147P;
import X.C148D;
import X.C19273010Ll;
import X.C202550147d;
import X.C414230G5y;
import Y.AConsumerS127S0100000_40;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.IFeedLiveShareApi;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareEmptyAweme;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS25S1201000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedShareGuestModel extends AbstractC1023460cdB<Aweme, FeedShareAwemeDetailsResp> {
    public final TreeMap<Integer, FeedShareAwemeSimpleInfo> a;
    public final HashMap<String, Aweme> b;
    public int c;
    public boolean d;
    public final HashSet<Integer> e;

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<Aweme> items;
        List<Aweme> mutableList;
        FeedShareAwemeDetailsResp feedShareAwemeDetailsResp = (FeedShareAwemeDetailsResp) this.mData;
        if (feedShareAwemeDetailsResp == null || (items = feedShareAwemeDetailsResp.getItems()) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) items)) == null) {
            return new ArrayList();
        }
        return mutableList;
    }

    public FeedShareGuestModel() {
        new CompositeDisposable();
        this.a = new TreeMap<>();
        this.b = new HashMap<>();
        this.c = -1;
        this.d = true;
        this.e = new HashSet<>();
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2 && (params[1] instanceof C202550147d)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedliveshare.model.FeedShareGuestRequestParams");
        LJIILIIL((C202550147d) obj);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedliveshare.model.FeedShareGuestRequestParams");
        LJIILIIL((C202550147d) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIILL, reason: merged with bridge method [inline-methods] */
    public final void handleData(FeedShareAwemeDetailsResp feedShareAwemeDetailsResp) {
        Integer numValueOf;
        boolean z;
        String str;
        List<Aweme> items;
        List<String> listLJJLIIIJLJLI;
        List<Aweme> items2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleData...");
        if (feedShareAwemeDetailsResp != 0 && (items2 = feedShareAwemeDetailsResp.getItems()) != null) {
            numValueOf = Integer.valueOf(items2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.i("xr/innerpush/fs/guest", StringBuilderCache.release(sb));
        int i = 0;
        if (feedShareAwemeDetailsResp == 0 || (((items = feedShareAwemeDetailsResp.getItems()) == null || items.isEmpty()) && ((listLJJLIIIJLJLI = feedShareAwemeDetailsResp.LJJLIIIJLJLI()) == null || listLJJLIIIJLJLI.isEmpty()))) {
            z = true;
        } else {
            z = false;
        }
        this.mIsNewDataEmpty = z;
        if (!z) {
            ArrayList arrayList = new ArrayList();
            if (feedShareAwemeDetailsResp != 0) {
                List<Aweme> items3 = feedShareAwemeDetailsResp.getItems();
                if (items3 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : items3) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Aweme aweme = (Aweme) obj;
                        Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme);
                        if (awemeLLIIIZ != null) {
                            aweme = awemeLLIIIZ;
                        }
                        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(aweme.getAid());
                        sb2.append('0');
                        String strRelease = StringBuilderCache.release(sb2);
                        BaseResponse.ServerTimeExtra serverTimeExtra = feedShareAwemeDetailsResp.extra;
                        if (serverTimeExtra != null) {
                            str = serverTimeExtra.logid;
                        } else {
                            str = null;
                        }
                        iRequestIdServiceLJ.LIZJ(i, strRelease, str);
                        if (arrayList.add(aweme)) {
                            arrayList2.add(obj);
                        }
                        i = i2;
                    }
                }
                feedShareAwemeDetailsResp.setItems(arrayList);
            }
            int i3 = this.mListQueryType;
            if (i3 != 1) {
                if (i3 == 4) {
                    ((FeedShareAwemeDetailsResp) this.mData).setItems(LJIIJJI(feedShareAwemeDetailsResp));
                    return;
                }
                return;
            } else {
                this.mData = feedShareAwemeDetailsResp;
                feedShareAwemeDetailsResp.setItems(LJIIJJI(feedShareAwemeDetailsResp));
                return;
            }
        }
        if (C148D.LIZ()) {
            IMLog.e("MsgLogger", "请求回来没数据");
        }
        int i4 = this.mListQueryType;
        if (i4 != 1) {
            if (i4 == 4) {
                ((FeedShareAwemeDetailsResp) this.mData).setItems(LJIIJJI(feedShareAwemeDetailsResp));
            }
        } else {
            this.mData = feedShareAwemeDetailsResp;
            feedShareAwemeDetailsResp.setItems(LJIIJJI(feedShareAwemeDetailsResp));
        }
    }

    public final void LJIILIIL(C202550147d c202550147d) {
        ArrayList arrayList;
        AnonymousClass1478 anonymousClass1478;
        IMLog.i("xr/innerpush/fs/guest", "fetchFeedShareBatchAweme");
        if (C148D.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("thread:");
            sb.append(ThreadMethodProxy.currentThread());
            sb.append(",feedShareParams:");
            sb.append(c202550147d);
            IMLog.e("MsgLogger", StringBuilderCache.release(sb));
        }
        int iHashCode = c202550147d.LIZLLL.hashCode();
        if (this.e.contains(Integer.valueOf(iHashCode))) {
            if (C148D.LIZ()) {
                IMLog.e("MsgLogger", "dealing =true , drop");
                return;
            }
            return;
        }
        this.e.add(Integer.valueOf(iHashCode));
        if (c202550147d.LIZ == 1) {
            this.a.clear();
            this.b.clear();
        }
        if (c202550147d.LIZLLL.keySet().contains(0) && (anonymousClass1478 = AnonymousClass1477.f4144t) != null && anonymousClass1478.LJIJJ()) {
            this.a.clear();
        }
        for (Map.Entry<Integer, FeedShareAwemeSimpleInfo> entry : c202550147d.LIZLLL.entrySet()) {
            this.a.put(entry.getKey(), entry.getValue());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mAwemeIdCache 赋-> ");
            sb2.append(entry.getKey().intValue());
            sb2.append(':');
            sb2.append(entry.getValue());
            sb2.append(", queryType:");
            sb2.append(c202550147d.LIZ);
            IMLog.e("FeedShareGuestModel", StringBuilderCache.release(sb2));
        }
        String json = GsonUtil.toJson(c202550147d.LJFF);
        int i = c202550147d.LJ;
        this.c = i;
        if (i >= 0) {
            StringBuilder sb3 = new StringBuilder("queryType ");
            sb3.append(c202550147d.LIZ);
            sb3.append(" index:");
            sb3.append(this.c);
            sb3.append(" mAwemeIdCache：");
            TreeMap<Integer, FeedShareAwemeSimpleInfo> treeMap = this.a;
            if (treeMap != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<Integer, FeedShareAwemeSimpleInfo> entry2 : treeMap.entrySet()) {
                    if (Math.abs(entry2.getKey().intValue() - this.c) < 4) {
                        linkedHashMap.put(entry2.getKey(), entry2.getValue());
                    }
                }
                arrayList = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                    arrayList.add(TuplesKt.to(entry3.getKey(), entry3.getValue()));
                }
            } else {
                arrayList = null;
            }
            sb3.append(arrayList);
            sb3.append(" queryAwemeIds:");
            sb3.append(json);
            sb3.append(' ');
            C147P.LIZ("FeedShareGuestModel", sb3.toString());
        }
        C19273010Ll.LIZJ("fetch_aweme", c202550147d.LIZJ, "guest", json);
        C147P.LIZJ(this, "fetchFeedShareBatchAweme");
        if (C148D.LIZ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("request:requestIds:");
            sb4.append(json);
            sb4.append(", roomId:");
            sb4.append(c202550147d.LIZJ);
            IMLog.e("MsgLogger", StringBuilderCache.release(sb4));
        }
        IFeedLiveShareApi iFeedLiveShareApi = C414230G5y.LIZ;
        Intrinsics.checkNotNull(json);
        Intrinsics.checkNotNullExpressionValue(C414230G5y.LIZ(json, c202550147d.LIZJ, "fetchFeedShareBatchAweme").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS25S1201000_40(this, iHashCode, c202550147d, json, 4), 50), new AConsumerS127S0100000_40((Function1) new ALambdaS25S1201000_40(this, iHashCode, c202550147d, json, 5), 50)), "subscribe(...)");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49, types: [T, java.lang.Boolean] */
    public final List LJIIJJI(FeedShareAwemeDetailsResp feedShareAwemeDetailsResp) {
        List<String> listLJJLIIIJLJLI;
        String aid;
        String desc;
        String string;
        String string2;
        List<String> listLJJLIIIJLJLI2;
        String string3;
        String str;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        List<Aweme> items;
        if (C148D.LIZ()) {
            StringBuilder sb = new StringBuilder("thread:");
            sb.append(ThreadMethodProxy.currentThread());
            sb.append(",together/detail:resp:");
            if (feedShareAwemeDetailsResp != null && (items = feedShareAwemeDetailsResp.getItems()) != null) {
                StringBuilder sb2 = new StringBuilder();
                for (Aweme aweme : items) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("aid:");
                    sb3.append(aweme.getAid());
                    sb3.append(", desc:");
                    sb3.append(aweme.getDesc());
                    sb3.append('\n');
                    sb2.append(StringBuilderCache.release(sb3));
                }
                string3 = sb2.toString();
            } else {
                string3 = null;
            }
            sb.append(string3);
            sb.append(", logId:");
            if (feedShareAwemeDetailsResp != null && (serverTimeExtra = feedShareAwemeDetailsResp.extra) != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            sb.append(str);
            IMLog.e("MsgLogger", sb.toString());
        }
        ArrayList arrayList = new ArrayList();
        if (feedShareAwemeDetailsResp != null) {
            List<Aweme> items2 = feedShareAwemeDetailsResp.getItems();
            if (items2 != null) {
                for (Aweme aweme2 : items2) {
                    String aid2 = aweme2.getAid();
                    if (aid2 != null) {
                        this.b.put(aid2, aweme2);
                    }
                }
            }
            listLJJLIIIJLJLI = feedShareAwemeDetailsResp.LJJLIIIJLJLI();
        } else {
            listLJJLIIIJLJLI = null;
        }
        if (listLJJLIIIJLJLI != null && !listLJJLIIIJLJLI.isEmpty() && feedShareAwemeDetailsResp != null && (listLJJLIIIJLJLI2 = feedShareAwemeDetailsResp.LJJLIIIJLJLI()) != null) {
            Iterator<T> it = listLJJLIIIJLJLI2.iterator();
            while (it.hasNext()) {
                this.b.remove(it.next());
            }
        }
        Set<Map.Entry<Integer, FeedShareAwemeSimpleInfo>> setEntrySet = this.a.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it2 = setEntrySet.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Aweme aweme3 = this.b.get(String.valueOf(((FeedShareAwemeSimpleInfo) entry.getValue()).getAweme_id()));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("mAwemeCache get:");
            sb4.append(((FeedShareAwemeSimpleInfo) entry.getValue()).getAweme_id());
            sb4.append(", realAweme:");
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            sb4.append(aid);
            sb4.append(" desc:");
            if (aweme3 != null) {
                desc = aweme3.getDesc();
            } else {
                desc = null;
            }
            sb4.append(desc);
            IMLog.e("GuestSyncAwemeList", StringBuilderCache.release(sb4));
            if (aweme3 != null) {
                if (SettingsManager.getInstance().getBooleanValue("live_invalid_filter_setting", true)) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Boolean.FALSE;
                    }
                    if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                        FeedShareEmptyAweme feedShareEmptyAweme = new FeedShareEmptyAweme(((FeedShareAwemeSimpleInfo) entry.getValue()).getAweme_type());
                        Long aweme_id = ((FeedShareAwemeSimpleInfo) entry.getValue()).getAweme_id();
                        if (aweme_id != null) {
                            string = aweme_id.toString();
                        } else {
                            string = null;
                        }
                        feedShareEmptyAweme.setAid(string);
                        feedShareEmptyAweme.setAwemeType(6000);
                        arrayList.add(feedShareEmptyAweme);
                    }
                }
                arrayList.add(aweme3);
            } else {
                FeedShareEmptyAweme feedShareEmptyAweme2 = new FeedShareEmptyAweme(((FeedShareAwemeSimpleInfo) entry.getValue()).getAweme_type());
                Long aweme_id2 = ((FeedShareAwemeSimpleInfo) entry.getValue()).getAweme_id();
                if (aweme_id2 != null) {
                    string2 = aweme_id2.toString();
                } else {
                    string2 = null;
                }
                feedShareEmptyAweme2.setAid(string2);
                feedShareEmptyAweme2.setAwemeType(6000);
                arrayList.add(feedShareEmptyAweme2);
            }
        }
        int currentIndex = getCurrentIndex();
        if (currentIndex >= 0) {
            StringBuilder sb5 = new StringBuilder("index:");
            sb5.append(currentIndex);
            sb5.append(" awemeList:");
            sb5.append(arrayList.size());
            sb5.append(' ');
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            int i = 0;
            while (it3.hasNext()) {
                Object next = it3.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Math.abs(i - currentIndex) < 4) {
                    arrayList2.add(next);
                }
                i = i2;
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                arrayList3.add(((Aweme) it4.next()).getAid());
            }
            sb5.append(arrayList3);
            C147P.LIZ("FeedShareGuestModel", sb5.toString());
        }
        return arrayList;
    }
}
