package com.ss.android.ugc.aweme.profile.notice;

import X.C03WC;
import X.C0G0B;
import X.C0VVM;
import X.C0W3W;
import Y.AConsumerS106S0100000_19;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiSidServiceImpl;
import com.ss.android.ugc.aweme.account.service.IMultiSidService;
import com.ss.android.ugc.aweme.profile.experiment.MultiAccountNoticeCountFix;
import com.ss.android.ugc.aweme.profile.notice.MultiAccountNoticeKeva;
import com.ss.android.ugc.aweme.profile.notice.MultiAccountNoticeResponse;
import com.ss.android.ugc.aweme.profile.util.EasySwitchAccountHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class MultiAccountNoticeViewModel extends ViewModel {
    public final Map<String, Triple<Long, Boolean, Integer>> a = new LinkedHashMap();
    public final MutableLiveData<Integer> b = new MutableLiveData<>();
    public final CompositeDisposable c;
    public boolean d;
    public final Lazy e;
    public final Lazy f;
    public final List<String> g;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.c.dispose();
    }

    public final int Yk1() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        Map<String, Triple<Long, Boolean, Integer>> map = this.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), curUserId)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Number) ((Triple) it.next()).getThird()).intValue()));
        }
        return CollectionsKt___CollectionsKt.sumOfInt(arrayList);
    }

    public MultiAccountNoticeViewModel() {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(786));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(362));
        ArrayList arrayList = new ArrayList();
        this.g = arrayList;
        List<String> listAllUidList = AccountProxyService.userService().allUidList();
        Intrinsics.checkNotNullExpressionValue(listAllUidList, "allUidList(...)");
        arrayList.addAll(listAllUidList);
        if (C0VVM.LIZ()) {
            C03WC.LIZ(Observable.create(new ObservableOnSubscribe() { // from class: X.02Im
                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<MultiAccountNoticeResponse> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    String string = ((Keva) MultiAccountNoticeKeva.LIZ.getValue()).getString("local_notice_data", "");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if (!StringsKt__StringsKt.isBlank(string)) {
                        it.onNext(GsonUtil.fromJson(string, MultiAccountNoticeResponse.class));
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 562), 195), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(438), 195)), compositeDisposable);
        }
        Lazy lazy = MultiAccountNoticeKeva.LIZ;
        ((Keva) MultiAccountNoticeKeva.LIZ.getValue()).storeLong("last_request_time", 0L);
    }

    public final void al1() {
        IMultiSidService iMultiSidServiceLIZIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - ((Keva) MultiAccountNoticeKeva.LIZ.getValue()).getLong("last_request_time", 0L);
        if (((ArrayList) this.g).size() > 1 && jCurrentTimeMillis > ((Number) this.e.getValue()).intValue() * 60 * 1000 && !this.d) {
            this.d = true;
            AConsumerS106S0100000_19 aConsumerS106S0100000_19 = new AConsumerS106S0100000_19(this, 194);
            AConsumerS106S0100000_19 aConsumerS106S0100000_192 = new AConsumerS106S0100000_19(this, 193);
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMultiSidService.class, false);
            if (serviceFromMap != null) {
                iMultiSidServiceLIZIZ = (IMultiSidService) serviceFromMap;
            } else {
                iMultiSidServiceLIZIZ = MultiSidServiceImpl.LIZIZ();
            }
            String strLIZ = iMultiSidServiceLIZIZ.LIZ();
            if (strLIZ.length() <= 0) {
                strLIZ = null;
            }
            Object value = this.f.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            C03WC.LIZ(C0G0B.LIZ(((IMultiAccountNoticeApi) value).refreshNoticeCount(strLIZ)).subscribe(aConsumerS106S0100000_19, aConsumerS106S0100000_192), this.c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    public final void Zk1(MultiAccountNoticeResponse multiAccountNoticeResponse, boolean z) {
        ?? arrayList;
        boolean z2 = MultiAccountNoticeKeva.LIZ().getBoolean("should_show_notice", true);
        List<C0W3W> listLJJLIIIJLJLI = multiAccountNoticeResponse.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            Iterator it = listLJJLIIIJLJLI.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((C0W3W) next).LJFF()) {
                    if (next != null && !z) {
                        MultiAccountNoticeKeva.LIZ().storeBoolean("should_show_notice", true);
                        z2 = true;
                    }
                }
            }
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (((Number) MultiAccountNoticeCountFix.LIZ.getValue()).intValue() == 1) {
            List<String> list = this.g;
            arrayList = new ArrayList();
            Iterator it2 = ((ArrayList) list).iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (AccountProxyService.userService().findSignificanUserInfo((String) next2) != null) {
                    arrayList.add(next2);
                }
            }
        } else {
            arrayList = this.g;
        }
        List<C0W3W> listLJJLIIIJLJLI2 = multiAccountNoticeResponse.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listLJJLIIIJLJLI2) {
                C0W3W c0w3w = (C0W3W) obj;
                if (Long.valueOf(c0w3w.LJ()) != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : arrayList) {
                        if (!Intrinsics.areEqual(obj2, curUserId)) {
                            arrayList3.add(obj2);
                        }
                    }
                    if (arrayList3.contains(String.valueOf(c0w3w.LJ()))) {
                        arrayList2.add(obj);
                    }
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10)), 16));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                C0W3W c0w3w2 = (C0W3W) it3.next();
                linkedHashMap.put(String.valueOf(c0w3w2.LJ()), new Triple(Long.valueOf(c0w3w2.LIZIZ()), Boolean.valueOf(c0w3w2.LJFF()), Integer.valueOf(c0w3w2.LIZ() + c0w3w2.LIZJ())));
            }
            ((LinkedHashMap) this.a).clear();
            this.a.putAll(linkedHashMap);
            Map<String, Triple<Long, Boolean, Integer>> map = EasySwitchAccountHelper.Cache.LIZ;
            Map<String, Triple<Long, Boolean, Integer>> noticeCacheMap = this.a;
            Intrinsics.checkNotNullParameter(noticeCacheMap, "noticeCacheMap");
            EasySwitchAccountHelper.Cache.LIZ = noticeCacheMap;
            if (!z) {
                Lazy lazy = MultiAccountNoticeKeva.LIZ;
                ((Keva) MultiAccountNoticeKeva.LIZ.getValue()).storeLong("last_request_time", System.currentTimeMillis());
            }
        }
        if (multiAccountNoticeResponse.LJJLIIIJLJLI() == null) {
            ((LinkedHashMap) this.a).clear();
        }
        if (z2) {
            MutableLiveData<Integer> mutableLiveData = this.b;
            Collection collectionValues = ((LinkedHashMap) this.a).values();
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
            Iterator it4 = collectionValues.iterator();
            while (it4.hasNext()) {
                arrayList4.add(Integer.valueOf(((Number) ((Triple) it4.next()).getThird()).intValue()));
            }
            mutableLiveData.setValue(Integer.valueOf(CollectionsKt___CollectionsKt.sumOfInt(arrayList4)));
        }
    }
}
