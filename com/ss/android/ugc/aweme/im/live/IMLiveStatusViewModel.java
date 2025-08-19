package com.ss.android.ugc.aweme.im.live;

import X.AbstractC1859050yMu;
import X.C0KKF;
import X.C1857540yKT;
import X.C1EWD;
import X.C20455414uD;
import X.C20455514uE;
import X.C20455614uF;
import X.C428601er;
import X.C515860K4v;
import X.C780302uU;
import X.InterfaceC505000JkV;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.live.IMLiveStatusViewModel;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.service.IExternalGroupService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.live.settings.IMListEnterLiveOpt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class IMLiveStatusViewModel extends IMLiveStatusRepository implements InterfaceC505000JkV {
    public static final /* synthetic */ int s = 0;
    public Disposable i;
    public Disposable j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10641m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public Disposable r;

    public final C515860K4v gl1() {
        return (C515860K4v) this.p.getValue();
    }

    @Override // X.InterfaceC505000JkV
    public final void Ix() {
        C1EWD.LIZJ(3, "IMLiveStatusViewModel", "stopHeartbeatTask");
        Disposable disposable = this.r;
        if (disposable != null) {
            disposable.dispose();
        }
        this.r = null;
    }

    @Override // com.ss.android.ugc.aweme.im.live.IMLiveStatusRepository, X.InterfaceC505010JkW
    public final void clearCache() {
        super.clearCache();
        Disposable disposable = this.r;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.i;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.r = null;
        this.i = null;
        C1EWD.LIZJ(4, "IMLiveStatusViewModel", "clear cache");
    }

    public final boolean fl1() {
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        int userConsumeLevel;
        if (((Boolean) this.f10641m.getValue()).booleanValue() || (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) == null || (userConsumeLevel = iLiveOuterServiceLLLLLLIL.getUserConsumeLevel()) < 0 || userConsumeLevel >= ((Number) this.n.getValue()).intValue()) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        EventBusWrapper.unregister(this);
        Disposable disposable = this.r;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.i;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.j;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        this.r = null;
        this.i = null;
        this.j = null;
        C1EWD.LIZJ(4, "IMLiveStatusViewModel", "onCleared");
    }

    public IMLiveStatusViewModel() {
        EventBusWrapper.register(this);
        this.l = true;
        this.f10641m = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 176));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 177));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(223));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(222));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(689));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C780302uU c780302uU) {
        if (c780302uU == null) {
            return;
        }
        C20455514uE c20455514uE = al1().get(Long.valueOf(c780302uU.LIZ));
        int iIntValue = 0;
        if (c20455514uE != null) {
            c20455514uE.LJFF = c20455514uE.LIZ;
            c20455514uE.LIZ = 0;
        }
        LiveData liveData = (LiveData) this.f.getValue();
        Integer num = (Integer) ((LiveData) this.f.getValue()).getValue();
        if (num != null) {
            iIntValue = num.intValue();
        }
        liveData.postValue(Integer.valueOf(iIntValue + 1));
        if (((Boolean) this.h.getValue()).booleanValue()) {
            dl1();
        }
    }

    @Override // X.InterfaceC505000JkV
    public final void l41(boolean z) {
        int iLIZJ;
        Integer num;
        Long l;
        String strCurrentShowTab = null;
        if (z && gl1().LIZIZ()) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                C1EWD.LIZJ(5, "IMLiveStatusViewModel", "intercept heart beat task, since not in message tab");
                return;
            }
        }
        if (gl1().LIZIZ()) {
            iLIZJ = gl1().LIZLLL();
        } else {
            iLIZJ = ((C0KKF) this.o.getValue()).LIZJ();
        }
        long j = iLIZJ;
        if (gl1().LIZIZ() && gl1().LIZ() > 0) {
            Keva keva = C428601er.LIZ;
            long jLongValue = 0;
            Object objLIZJ = C428601er.LIZJ("key_message_access_time", 0L);
            if ((objLIZJ instanceof Long) && (l = (Long) objLIZJ) != null) {
                jLongValue = l.longValue();
            }
            int iIntValue = 0;
            if (jLongValue - System.currentTimeMillis() > gl1().LJIIIIZZ()) {
                C428601er.LIZLLL("key_message_access_count", 0);
                return;
            }
            Object objLIZJ2 = C428601er.LIZJ("key_message_access_count", 0);
            if ((objLIZJ2 instanceof Integer) && (num = (Integer) objLIZJ2) != null) {
                iIntValue = num.intValue();
            }
            if (iIntValue < gl1().LIZ()) {
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startHeartbeatTask ");
        sb.append(j);
        sb.append(' ');
        sb.append(this.r);
        C1EWD.LIZJ(3, "IMLiveStatusViewModel", StringBuilderCache.release(sb));
        Disposable disposable = this.r;
        if (disposable != null) {
            disposable.dispose();
        }
        this.r = Observable.interval(j, j, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS925S0100000_41(this, 41), 159), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(375), 159));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r2v13, types: [T, java.util.Map] */
    @Override // X.InterfaceC505000JkV
    public final void tr(String source) {
        long j;
        C20455514uE c20455514uE;
        Intrinsics.checkNotNullParameter(source, "source");
        final ArrayList arrayList = new ArrayList();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try fetchUserListStatus source=");
        sb.append(source);
        C1EWD.LIZJ(3, "IMLiveStatusViewModel", StringBuilderCache.release(sb));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        for (Map.Entry<String, C20455614uF> entry : Yk1().entrySet()) {
            C20455414uD c20455414uD = (C20455414uD) ((Map) objectRef.element).get(Long.valueOf(entry.getValue().LIZ));
            if (c20455414uD != null) {
                if (c20455414uD.LIZJ == null && entry.getValue().LIZLLL == 0) {
                    c20455414uD.LIZJ = entry.getValue().LIZJ;
                } else if (c20455414uD.LIZ == null && entry.getValue().LIZLLL == 20) {
                    c20455414uD.LIZ = entry.getValue().LIZJ;
                }
                String str = entry.getValue().LIZIZ;
                if (str != null) {
                    c20455414uD.LIZIZ.add(str);
                }
            } else {
                Map map = (Map) objectRef.element;
                Long lValueOf = Long.valueOf(entry.getValue().LIZ);
                C20455414uD c20455414uD2 = new C20455414uD(0);
                c20455414uD2.LIZLLL = entry.getValue().LIZJ;
                if (entry.getValue().LIZLLL == 0) {
                    c20455414uD2.LIZJ = entry.getValue().LIZJ;
                } else if (entry.getValue().LIZLLL == 20) {
                    c20455414uD2.LIZ = entry.getValue().LIZJ;
                }
                String str2 = entry.getValue().LIZIZ;
                if (str2 != null) {
                    c20455414uD2.LIZIZ.add(str2);
                }
                map.put(lValueOf, c20455414uD2);
            }
            long j2 = entry.getValue().LIZ;
            C20455414uD c20455414uD3 = (C20455414uD) ((Map) objectRef.element).get(Long.valueOf(entry.getValue().LIZ));
            if (c20455414uD3 != null && (c20455514uE = al1().get(Long.valueOf(j2))) != null) {
                c20455514uE.LJ = c20455414uD3;
            }
        }
        int iLIZLLL = ((C0KKF) this.o.getValue()).LIZLLL();
        if (gl1().LIZIZ()) {
            if (System.currentTimeMillis() - this.k < gl1().LJI()) {
                C1EWD.LIZJ(4, "IMLiveStatusViewModel", "request too frequently");
                return;
            }
            iLIZLLL = gl1().LJFF();
        }
        Map map2 = (Map) objectRef.element;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry2 : map2.entrySet()) {
            C20455514uE c20455514uE2 = al1().get(entry2.getKey());
            if (c20455514uE2 != null) {
                j = c20455514uE2.LIZIZ;
            } else {
                j = 0;
            }
            if (j < System.currentTimeMillis() - iLIZLLL) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        objectRef.element = MapsKt__MapsKt.toMutableMap(linkedHashMap);
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            long jLongValue = ((Number) entry3.getKey()).longValue();
            C20455414uD certificate = (C20455414uD) entry3.getValue();
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            C20455514uE c20455514uE3 = al1().get(Long.valueOf(jLongValue));
            if (c20455514uE3 != null) {
                c20455514uE3.LIZIZ = jCurrentTimeMillis;
            } else {
                al1().put(Long.valueOf(jLongValue), new C20455514uE(0, jCurrentTimeMillis, -1L, jLongValue, certificate));
            }
        }
        List list = CollectionsKt___CollectionsKt.toList(linkedHashMap.keySet());
        if (!list.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("check list ");
            Keva keva = C428601er.LIZ;
            sb2.append(C428601er.LIZIZ(list));
            C1EWD.LIZJ(4, "IMLiveStatusViewModel", StringBuilderCache.release(sb2));
            this.k = System.currentTimeMillis();
            int iLJFF = ((C0KKF) this.o.getValue()).LJFF();
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            while (i < list.size()) {
                int size = i + iLJFF;
                if (size >= list.size()) {
                    size = list.size();
                }
                arrayList2.add(list.subList(i, size));
                i = size;
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                List list2 = (List) it.next();
                LiveStateApi liveStateApi = (LiveStateApi) this.q.getValue();
                Keva keva2 = C428601er.LIZ;
                String strLIZIZ = C428601er.LIZIZ(list2);
                int size2 = list2.size();
                ArrayList arrayList4 = new ArrayList(size2);
                for (int i2 = 0; i2 < size2; i2++) {
                    arrayList4.add(483);
                }
                String strLIZIZ2 = C428601er.LIZIZ(arrayList4);
                Keva keva3 = C428601er.LIZ;
                int size3 = list2.size();
                ArrayList arrayList5 = new ArrayList(size3);
                for (int i3 = 0; i3 < size3; i3++) {
                    arrayList5.add(0);
                }
                String strLIZIZ3 = C428601er.LIZIZ(arrayList5);
                Keva keva4 = C428601er.LIZ;
                int size4 = list2.size();
                ArrayList arrayList6 = new ArrayList(size4);
                for (int i4 = 0; i4 < size4; i4++) {
                    arrayList6.add(0);
                }
                String strLIZIZ4 = C428601er.LIZIZ(arrayList6);
                Keva keva5 = C428601er.LIZ;
                int size5 = list2.size();
                ArrayList arrayList7 = new ArrayList(size5);
                for (int i5 = 0; i5 < size5; i5++) {
                    arrayList7.add(0);
                }
                arrayList3.add(liveStateApi.checkUserLiveStatus(strLIZIZ, strLIZIZ2, strLIZIZ3, strLIZIZ4, "", C428601er.LIZIZ(arrayList7), (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.live.IMLiveStatusViewModel$fetchUserListStatus$6$5
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                }).second, "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()));
            }
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            Disposable disposable = this.i;
            if (disposable != null) {
                disposable.dispose();
            }
            this.i = Observable.concatEager(arrayList3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(arrayList, (List<String>) 496), 159), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(374), 159), new Action() { // from class: X.0UmD
                @Override // io.reactivex.functions.Action
                public final void run() throws JSONException {
                    Object next;
                    List<UserLiveStatus> list3 = arrayList;
                    Ref.ObjectRef<Map<Long, C20455414uD>> objectRef2 = objectRef;
                    IMLiveStatusViewModel iMLiveStatusViewModel = this;
                    long j3 = jCurrentTimeMillis2;
                    for (Map.Entry<Long, C20455414uD> entry4 : objectRef2.element.entrySet()) {
                        Iterator<T> it2 = list3.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (entry4.getKey().longValue() == ((UserLiveStatus) next).LIZLLL()) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        UserLiveStatus userLiveStatus = (UserLiveStatus) next;
                        if (userLiveStatus != null) {
                            iMLiveStatusViewModel.el1(userLiveStatus.LIZLLL(), userLiveStatus.getLiveStatus(), j3, userLiveStatus.LIZJ(), entry4.getValue());
                        } else {
                            iMLiveStatusViewModel.el1(entry4.getKey().longValue(), 0, j3, -1L, entry4.getValue());
                        }
                    }
                    IMLiveStatusViewModel iMLiveStatusViewModel2 = this;
                    List<UserLiveStatus> list4 = arrayList;
                    if (iMLiveStatusViewModel2.fl1()) {
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj : list4) {
                            UserLiveStatus userLiveStatus2 = (UserLiveStatus) obj;
                            if (userLiveStatus2.getLiveStatus() == 1 || userLiveStatus2.getLiveStatus() == 2 || userLiveStatus2.getLiveStatus() == 7) {
                                arrayList8.add(obj);
                            }
                        }
                        if (!arrayList8.isEmpty()) {
                            ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList8, 10));
                            Iterator it3 = arrayList8.iterator();
                            while (it3.hasNext()) {
                                arrayList9.add(Long.valueOf(((UserLiveStatus) it3.next()).LIZJ()));
                            }
                            ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList8, 10));
                            Iterator it4 = arrayList8.iterator();
                            while (it4.hasNext()) {
                                arrayList10.add(Integer.valueOf(((UserLiveStatus) it4.next()).getLiveStatus()));
                            }
                            JSONObject jSONObject = new JSONObject();
                            Iterator it5 = arrayList8.iterator();
                            while (it5.hasNext()) {
                                UserLiveStatus userLiveStatus3 = (UserLiveStatus) it5.next();
                                jSONObject.put(String.valueOf(userLiveStatus3.LIZJ()), userLiveStatus3.LIZ());
                            }
                            Set<Long> setKeySet = iMLiveStatusViewModel2.Zk1().keySet();
                            ArrayList arrayList11 = new ArrayList();
                            for (Object obj2 : setKeySet) {
                                if (!arrayList9.contains(Long.valueOf(((Number) obj2).longValue()))) {
                                    arrayList11.add(obj2);
                                }
                            }
                            Iterator it6 = arrayList11.iterator();
                            while (it6.hasNext()) {
                                iMLiveStatusViewModel2.Zk1().remove(Long.valueOf(((Number) it6.next()).longValue()));
                            }
                            String str3 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.live.IMLiveStatusViewModel$fetchIMLiveRoomInfo$requestTag$1
                                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                                public final int triggerType() {
                                    return 0;
                                }
                            }).second;
                            LiveStateApi liveStateApi2 = (LiveStateApi) iMLiveStatusViewModel2.q.getValue();
                            Keva keva6 = C428601er.LIZ;
                            String strLIZIZ5 = C428601er.LIZIZ(arrayList9);
                            String strLIZIZ6 = C428601er.LIZIZ(arrayList10);
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            Intrinsics.checkNotNull(str3);
                            iMLiveStatusViewModel2.j = liveStateApi2.getMultipleRoomByScene(strLIZIZ5, "aweme_im_list", strLIZIZ6, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str3).map(new AFunctionS452S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(372), 20)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(iMLiveStatusViewModel2, 495), 159), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(373), 159));
                        }
                    }
                    this.dl1();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.live.IMLiveStatusRepository
    public final Room bl1(long j, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (!fl1()) {
            hl1(j, enterMethod, false, null, 1);
            return null;
        }
        if (gl1().LJ()) {
            if (gl1().LIZJ()) {
                Room roomBl1 = super.bl1(j, enterMethod);
                hl1(j, enterMethod, true, roomBl1, 2);
                return roomBl1;
            }
            hl1(j, enterMethod, false, null, 2);
            return null;
        }
        if (!IMListEnterLiveOpt.INSTANCE.enablePrePullStream()) {
            hl1(j, enterMethod, false, null, 3);
            return null;
        }
        Room roomBl12 = super.bl1(j, enterMethod);
        hl1(j, enterMethod, true, roomBl12, 3);
        return roomBl12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC505000JkV
    public final <T> boolean BX0(List<? extends T> sessionList, List<? extends T> list) {
        boolean z;
        AbstractC1859050yMu abstractC1859050yMu;
        SessionInteract sessionInteract;
        C20455614uF c20455614uFLIZIZ;
        Integer num;
        AbstractC1859050yMu abstractC1859050yMu2;
        SessionInteract sessionInteract2;
        C20455614uF c20455614uFLIZIZ2;
        Intrinsics.checkNotNullParameter(sessionList, "sessionList");
        IExternalGroupService groupService = IMProxy.get().getGroupService();
        Intrinsics.checkNotNullExpressionValue(groupService, "<get-groupService>(...)");
        int iIntValue = 0;
        if (groupService.LJJJJ()) {
            if (list != null && (!list.isEmpty())) {
                sessionList = list;
            } else {
                Yk1().clear();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(sessionList, 10)), 16));
            for (T t2 : sessionList) {
                if (t2 instanceof AbstractC1859050yMu) {
                    c20455614uFLIZIZ2 = C1857540yKT.LIZ((AbstractC1859050yMu) t2, groupService);
                } else if (t2 instanceof SessionInteract) {
                    c20455614uFLIZIZ2 = C1857540yKT.LIZIZ((SessionInteract) t2, groupService);
                } else {
                    c20455614uFLIZIZ2 = null;
                }
                linkedHashMap.put(t2, c20455614uFLIZIZ2);
            }
            z = false;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                C20455614uF c20455614uF = (C20455614uF) entry.getValue();
                if (c20455614uF != null) {
                    Object key = entry.getKey();
                    if ((key instanceof SessionInteract) && (sessionInteract2 = (SessionInteract) key) != null && !c20455614uF.equals(Yk1().get(sessionInteract2.a))) {
                        Yk1().put(sessionInteract2.a, c20455614uF);
                        z = true;
                    }
                    Object key2 = entry.getKey();
                    if ((key2 instanceof AbstractC1859050yMu) && (abstractC1859050yMu2 = (AbstractC1859050yMu) key2) != null && !c20455614uF.equals(Yk1().get(abstractC1859050yMu2.LJIIZILJ()))) {
                        Yk1().put(abstractC1859050yMu2.LJIIZILJ(), c20455614uF);
                        z = true;
                    }
                }
            }
            if (z) {
            }
            return z;
        }
        Yk1().clear();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(sessionList, 10)), 16));
        for (T t3 : sessionList) {
            if (t3 instanceof AbstractC1859050yMu) {
                c20455614uFLIZIZ = C1857540yKT.LIZ((AbstractC1859050yMu) t3, null);
            } else if (t3 instanceof SessionInteract) {
                c20455614uFLIZIZ = C1857540yKT.LIZIZ((SessionInteract) t3, null);
            } else {
                c20455614uFLIZIZ = null;
            }
            linkedHashMap2.put(t3, c20455614uFLIZIZ);
        }
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Object value = entry2.getValue();
            if (value != null) {
                Object key3 = entry2.getKey();
                if ((key3 instanceof SessionInteract) && (sessionInteract = (SessionInteract) key3) != null) {
                    Yk1().put(sessionInteract.a, value);
                }
                Object key4 = entry2.getKey();
                if ((key4 instanceof AbstractC1859050yMu) && (abstractC1859050yMu = (AbstractC1859050yMu) key4) != null) {
                    Yk1().put(abstractC1859050yMu.LJIIZILJ(), value);
                }
            }
        }
        z = true;
        if (this.l && gl1().LIZIZ() && gl1().LIZ() > 0) {
            this.l = false;
            Keva keva = C428601er.LIZ;
            Object objLIZJ = C428601er.LIZJ("key_message_access_count", 0);
            if ((objLIZJ instanceof Integer) && (num = (Integer) objLIZJ) != null) {
                iIntValue = num.intValue();
            }
            C428601er.LIZLLL("key_message_access_count", Integer.valueOf(iIntValue + 1));
            C428601er.LIZLLL("key_message_access_time", Long.valueOf(System.currentTimeMillis()));
        }
        return z;
    }

    public static void hl1(long j, String str, boolean z, Room room, int i) {
        int i2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "message");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("room_id", j);
        eventMapBuilderNewBuilder.appendParam("config_opt", z ? 1 : 0);
        if (room != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("real_opt", i2);
        eventMapBuilderNewBuilder.appendParam("status_code", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_rd_high_revenue_entrance_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.live.IMLiveStatusViewModel", "com.ss.android.ugc.aweme.im.live.IMLiveStatusViewModel", "monitorIMRoomCache", "(JLjava/lang/String;ZLcom/bytedance/android/livesdkapi/depend/model/live/Room;I)V", "0");
    }
}
