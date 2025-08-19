package com.ss.android.ugc.aweme.sidebar.entrance;

import X.C0XFM;
import X.C0XFY;
import X.C0XHP;
import X.C0XP4;
import X.C0XPC;
import X.C0XQ2;
import X.C0XQD;
import X.C0XU3;
import X.C1021060cZJ;
import X.C1BQX;
import X.C849850XFk;
import X.C849860XFl;
import X.C852230XOo;
import X.C852320XOx;
import X.C852390XPe;
import X.C852410XPg;
import X.C852470XPm;
import X.C853280XSp;
import X.CallableC851750XMs;
import X.InterfaceC853680XUd;
import android.os.SystemClock;
import androidx.collection.RenamedArrayMap;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes14.dex */
public final class HomeSideBarContainerViewModel extends ViewModel implements InterfaceC853680XUd, C0XFM {
    public static final /* synthetic */ int v = 0;
    public C0XPC a;
    public List<String> f;
    public List<String> g;
    public long i;
    public boolean o;
    public C0XFY p;
    public final C852390XPe q;
    public final MutableLiveData<C0XPC> r;
    public final MutableLiveData<Pair<C0XPC, Integer>> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f12686t;
    public final MutableLiveData<Pair<String, Boolean>> u;
    public final MutableLiveData<C852410XPg> b = new MutableLiveData<>();
    public final Map<String, Boolean> c = new LinkedHashMap();
    public final Map<String, Integer> d = new LinkedHashMap();
    public final Map<String, Integer> e = new LinkedHashMap();
    public final CopyOnWriteArrayList<String> h = new CopyOnWriteArrayList<>();
    public int j = 1;
    public final Set<String> k = new LinkedHashSet();
    public final Set<String> l = new LinkedHashSet();

    /* renamed from: m, reason: collision with root package name */
    public String f12685m = "";
    public String n = "";

    @Override // X.InterfaceC853680XUd
    public final MutableLiveData<C852410XPg> tM0() {
        return this.b;
    }

    public final List<String> fl1() {
        List<String> list = this.f;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public final long gl1() {
        if (this.i <= 0) {
            return 0L;
        }
        return SystemClock.elapsedRealtime() - this.i;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        AccountProxyService.get().removeLoginOrLogoutListener(this.q);
        EventBusWrapper.unregister(this);
    }

    public final C0XPC bl1() {
        if (this.a == null) {
            C0XPC c0xpcDl1 = dl1();
            this.a = c0xpcDl1;
            Task.callInBackground(new CallableC851750XMs(c0xpcDl1, this, this.j));
        }
        return this.a;
    }

    public final boolean kl1() {
        Integer numValueOf;
        C0XPC c0xpcBl1 = bl1();
        if (c0xpcBl1 != null && (numValueOf = Integer.valueOf(c0xpcBl1.LJIIIIZZ())) != null) {
            if (numValueOf.intValue() == 0) {
                return TiktokSkinHelper.isNightMode();
            }
            if (numValueOf.intValue() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0XPe, com.ss.android.ugc.aweme.account.service.IAccountService$ILoginOrLogoutListener] */
    public HomeSideBarContainerViewModel() {
        ?? r1 = new IAccountService.ILoginOrLogoutListener() { // from class: X.0XPe
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "HomeSideBarContainerViewModel";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if ((i == 1 || i == 3 || i == 2) && z) {
                    C1BQX c1bqx = C1BQX.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loginOrLogoutListener, type: ");
                    sb.append(i);
                    c1bqx.LIZLLL("HomeSideBarViewModel", StringBuilderCache.release(sb));
                    IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                    LuckyDogSDK.setUserId(iAccountUserServiceUserService.getCurUserId(), iAccountUserServiceUserService.getCurSecUserId());
                    C852320XOx.LJIILJJIL();
                    C0XPC c0xpcDl1 = this.a.dl1();
                    HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.a;
                    homeSideBarContainerViewModel.j = 2;
                    homeSideBarContainerViewModel.a = c0xpcDl1;
                    Task.callInBackground(new CallableC851750XMs(c0xpcDl1, homeSideBarContainerViewModel, 2));
                    homeSideBarContainerViewModel.f = null;
                    homeSideBarContainerViewModel.g = null;
                    homeSideBarContainerViewModel.o = false;
                    homeSideBarContainerViewModel.p = null;
                    homeSideBarContainerViewModel.r.postValue(c0xpcDl1);
                }
            }
        };
        this.q = r1;
        this.r = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
        this.f12686t = new MutableLiveData<>();
        this.u = new MutableLiveData<>();
        EventBusWrapper.register(this);
        AccountProxyService.get().addLoginOrLogoutListener(r1);
    }

    public final C0XPC dl1() {
        List<String> listLJII;
        C0XPC c0xpcLIZJ = C852320XOx.LIZ.LIZJ();
        boolean z = false;
        if (c0xpcLIZJ != null && (listLJII = c0xpcLIZJ.LJII()) != null && listLJII.contains("homepage_profile")) {
            z = true;
        }
        boolean zIsHomeProfileSideBarExpOpen = HomeSideBarServiceProxy.INSTANCE.isHomeProfileSideBarExpOpen();
        if (c0xpcLIZJ == null) {
            C1BQX.LIZIZ.LIZLLL("HomeSideBarViewModel", "get data is null");
            return el1(zIsHomeProfileSideBarExpOpen);
        }
        if (zIsHomeProfileSideBarExpOpen != z) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get data not null, but newSupportProfile:");
            sb.append(z);
            sb.append(", currentSupportProfile:");
            sb.append(zIsHomeProfileSideBarExpOpen);
            c1bqx.LIZLLL("HomeSideBarViewModel", StringBuilderCache.release(sb));
            return el1(zIsHomeProfileSideBarExpOpen);
        }
        C1BQX.LIZIZ.LIZLLL("HomeSideBarViewModel", "use normal data");
        return c0xpcLIZJ;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdateSideBarData(C0XP4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        al1(true, event.LIZ, 2);
    }

    @Override // X.InterfaceC853680XUd
    public final int DI0(Function1<? super String, Boolean> function1) {
        int iIntValue = 0;
        for (Map.Entry entry : ((LinkedHashMap) this.d).entrySet()) {
            if (function1 == null || function1.invoke(entry.getKey()).booleanValue()) {
                iIntValue += ((Number) entry.getValue()).intValue();
            }
        }
        return iIntValue;
    }

    public final void Zk1(Integer num) {
        if (ny0(null)) {
            ((LinkedHashMap) this.c).clear();
            ((LinkedHashMap) this.e).clear();
            nl1(1, Boolean.TRUE, "", null, null, num, null, null);
        }
    }

    public final C0XPC el1(boolean z) {
        this.j = 3;
        if (z) {
            C1BQX.LIZIZ.LIZLLL("HomeSideBarViewModel", "use default data with profile");
            return C852470XPm.LIZIZ.LIZIZ();
        }
        C1BQX.LIZIZ.LIZLLL("HomeSideBarViewModel", "use default data");
        return C852470XPm.LIZIZ.LIZJ();
    }

    public final boolean ll1(String tabId) {
        List<String> listLJII;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (Intrinsics.areEqual(tabId, C852470XPm.LIZIZ.LIZ())) {
            return true;
        }
        C0XPC c0xpcBl1 = bl1();
        if (c0xpcBl1 != null && (listLJII = c0xpcBl1.LJII()) != null && listLJII.contains(tabId)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC853680XUd
    public final boolean ny0(Function1<? super String, Boolean> function1) {
        for (Map.Entry entry : ((LinkedHashMap) this.c).entrySet()) {
            if (((Boolean) entry.getValue()).booleanValue() && (function1 == null || function1.invoke(entry.getKey()).booleanValue())) {
                return true;
            }
        }
        return false;
    }

    public static C0XFY pl1(Map map) {
        if (map == null) {
            return null;
        }
        try {
            return (C0XFY) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(map), C0XFY.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.ent.hom17", "pacom14celd", "java/lang/Exception", ProfileManager.VERSION);
            C1BQX.LIZIZ.LIZ("HomeSideBarViewModel", "error: " + e);
            return null;
        }
    }

    @Override // X.InterfaceC853680XUd
    public final String KY0(Function1<? super String, Boolean> function1) {
        String str;
        if (this.n.length() > 0) {
            if (function1 == null) {
                return this.n;
            }
        } else {
            if (function1 == null) {
                str = (String) CollectionsKt___CollectionsKt.lastOrNull(this.l);
            }
            if (str == null && str.length() != 0) {
                return cl1(str, 2);
            }
        }
        String str2 = null;
        for (String str3 : this.l) {
            if (function1.invoke(str3).booleanValue()) {
                str2 = str3;
            }
        }
        str = str2;
        return str == null ? "" : "";
    }

    @Override // X.InterfaceC853680XUd
    public final String oH0(Function1<? super String, Boolean> function1) {
        String str;
        int iIntValue = 1;
        if (this.f12685m.length() > 0) {
            if (function1 == null) {
                return this.f12685m;
            }
        } else {
            if (function1 == null) {
                str = (String) CollectionsKt___CollectionsKt.lastOrNull(this.k);
            }
            if (str == null && str.length() != 0) {
                Integer num = (Integer) ((LinkedHashMap) this.e).get(str);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return cl1(str, iIntValue);
            }
        }
        String str2 = null;
        for (String str3 : this.k) {
            if (function1.invoke(str3).booleanValue()) {
                str2 = str3;
            }
        }
        str = str2;
        return str == null ? "" : "";
    }

    public static Object Yk1(Continuation continuation, Function1 function1) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new HomeSideBarContainerViewModel$callBackInMain$2(function1, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    @Override // X.C0XFM
    public final void Ss(String businessId, boolean z) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.u.setValue(new Pair<>(businessId, Boolean.valueOf(z)));
    }

    public final String cl1(String businessId, int i) {
        String str;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "NumberDot";
            }
        } else {
            str = "RedDot";
        }
        return C0XU3.LIZ(businessId, str);
    }

    public final void il1(String businessId, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new HomeSideBarContainerViewModel$isBusinessInSideBar$1(this, businessId, callback, null), 3, null);
    }

    public final boolean hl1(String str, CommonPageFragment commonPageFragment) {
        List<C849850XFk> listLJI;
        Object next;
        List<C0XHP> listLIZJ;
        Object next2;
        C0XFY c0xfy = this.p;
        if (c0xfy != null) {
            C849850XFk c849850XFkLIZIZ = c0xfy.LIZIZ();
            if (c849850XFkLIZIZ != null && (listLIZJ = c849850XFkLIZIZ.LIZJ()) != null) {
                Iterator<T> it = listLIZJ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (Intrinsics.areEqual(((C0XHP) next2).LIZIZ(), str)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                C0XHP c0xhp = (C0XHP) next2;
                if (c0xhp != null && ql1(c0xhp, commonPageFragment)) {
                    return true;
                }
            }
            C0XPC c0xpcLIZLLL = c0xfy.LIZLLL();
            if (c0xpcLIZLLL != null && (listLJI = c0xpcLIZLLL.LJI()) != null) {
                Iterator<T> it2 = listLJI.iterator();
                while (it2.hasNext()) {
                    List<C0XHP> listLIZJ2 = ((C849850XFk) it2.next()).LIZJ();
                    if (listLIZJ2 != null) {
                        Iterator<T> it3 = listLIZJ2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next = it3.next();
                                if (Intrinsics.areEqual(((C0XHP) next).LIZIZ(), str)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C0XHP c0xhp2 = (C0XHP) next;
                        if (c0xhp2 != null && ql1(c0xhp2, commonPageFragment)) {
                            return true;
                        }
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean ql1(C0XHP c0xhp, CommonPageFragment commonPageFragment) {
        RenamedArrayMap<String, Class<? extends BaseSideBarEntranceComponent>> renamedArrayMap = C852230XOo.LIZ;
        String strLIZJ = c0xhp.LIZJ();
        String str = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        Class clsLIZ = C852230XOo.LIZ(strLIZJ);
        if (clsLIZ != null) {
            boolean zKl1 = kl1();
            String strLIZIZ = c0xhp.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            String strLIZJ2 = c0xhp.LIZJ();
            if (strLIZJ2 != null) {
                str = strLIZJ2;
            }
            Map<String, Object> mapLIZ = c0xhp.LIZ();
            if (mapLIZ == null) {
                mapLIZ = new LinkedHashMap<>();
            }
            try {
                if (((BaseSideBarCellComponent) clsLIZ.getConstructor(C849860XFl.class).newInstance(new C849860XFl(commonPageFragment, zKl1, strLIZIZ, str, mapLIZ, 96))).LJIJJ()) {
                    return true;
                }
                C1BQX c1bqx = C1BQX.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isBusinessInSideBar, can't load target biz:");
                sb.append(c0xhp.LIZIZ());
                sb.append(" by env. isLogin:");
                sb.append(AccountProxyService.userService().isLogin());
                sb.append(",  current server time:");
                sb.append(SpecActUtilImpl.LIZIZ().getServerTime());
                c1bqx.LIZLLL("HomeSideBarViewModel", StringBuilderCache.release(sb));
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.ent.hom17", "trccom2", "java/lang/Exception", ProfileManager.VERSION);
                C1BQX c1bqx2 = C1BQX.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isBusinessInSideBar e: ");
                sb2.append(e);
                c1bqx2.LIZ("HomeSideBarViewModel", StringBuilderCache.release(sb2));
            }
        }
        return false;
    }

    public final void al1(boolean z, final C0XPC c0xpc, int i) {
        int i2;
        this.j = 2;
        this.a = c0xpc;
        Task.callInBackground(new CallableC851750XMs(c0xpc, this, 2));
        this.f = null;
        this.g = null;
        this.o = false;
        this.p = null;
        if (z) {
            this.r.setValue(c0xpc);
        } else {
            this.s.setValue(new Pair<>(c0xpc, Integer.valueOf(i)));
        }
        EventBusWrapper.post(new Object(c0xpc) { // from class: X.0XMt
            public final C0XPC LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("OnSideBarDataChangedEvent:%s", this.LIZ);
            }

            {
                Intrinsics.checkNotNullParameter(c0xpc, "data");
                this.LIZ = c0xpc;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C851760XMt)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C851760XMt) obj).LIZ}, new Object[]{this.LIZ});
            }
        });
        if (z) {
            i2 = 100;
        } else if (i == 1) {
            i2 = 101;
        } else {
            i2 = 102;
        }
        String strLIZIZ = c0xpc.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        SideBarMobHelper.LJIJI(1, i2, strLIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x025a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015b  */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, com.ss.android.ugc.aweme.base.ui.CommonPageFragment] */
    /* JADX WARN: Type inference failed for: r0v78, types: [T, com.ss.android.ugc.aweme.base.ui.CommonPageFragment] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object jl1(java.lang.String r14, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel.jl1(java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void ml1(int i, String componentId, Integer num, Long l) {
        String str;
        long jLongValue;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        int iIntValue = 1;
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "badge_number";
            }
        } else {
            str = "badge_dot_default";
        }
        if (num != null) {
            iIntValue = num.intValue();
        }
        String strLIZ = C0XQ2.LIZ(iIntValue);
        HomePageLeftEntranceList homePageLeftEntranceList = HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR;
        String id = homePageLeftEntranceList.getId();
        String id2 = homePageLeftEntranceList.getId();
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        new C0XQD(jLongValue, id, 0, id2, str, componentId, strLIZ).LIZ();
    }

    public final void sl1(String businessId, int i, C853280XSp c853280XSp, Integer num, C1021060cZJ c1021060cZJ, Function1<? super Integer, Unit> function1) {
        boolean z;
        int iIntValue;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (i <= 0) {
            z = true;
        } else {
            z = false;
        }
        Integer num2 = (Integer) ((LinkedHashMap) this.d).get(businessId);
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue != i) {
            this.d.put(businessId, Integer.valueOf(i));
            if (z) {
                this.l.remove(businessId);
            } else {
                this.l.add(businessId);
            }
            nl1(2, Boolean.valueOf(z), businessId, c853280XSp, null, num, c1021060cZJ, function1);
            return;
        }
        if (z) {
            if (this.e.containsKey(businessId)) {
                rl1(this, businessId, false, c853280XSp, null, false, num, null, null, 216);
                if (function1 == null) {
                    return;
                }
                function1.invoke(2);
                return;
            }
            if (function1 == null) {
                return;
            }
            function1.invoke(2);
            return;
        }
        if (function1 == null) {
            return;
        }
        function1.invoke(0);
    }

    public final void nl1(int i, Boolean bool, String fromBizId, C853280XSp c853280XSp, Integer num, Integer num2, C1021060cZJ c1021060cZJ, Function1<? super Integer, Unit> function1) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(fromBizId, "fromBizId");
        MutableLiveData<C852410XPg> mutableLiveData = this.b;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = i;
        }
        mutableLiveData.postValue(new C852410XPg(i, bool, fromBizId, c853280XSp, iIntValue, num2, c1021060cZJ, function1));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void rl1(com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel r11, java.lang.String r12, boolean r13, X.C853280XSp r14, java.lang.Integer r15, boolean r16, java.lang.Integer r17, X.C1021060cZJ r18, kotlin.jvm.functions.Function1 r19, int r20) {
        /*
            r2 = r20
            r9 = r18
            r8 = r17
            r6 = r14
            r7 = r15
            r10 = r19
            r0 = r2 & 4
            r4 = 0
            if (r0 == 0) goto L10
            r6 = r4
        L10:
            r0 = r2 & 8
            if (r0 == 0) goto L15
            r7 = r4
        L15:
            r0 = r2 & 16
            r1 = 0
            if (r0 == 0) goto L1c
            r16 = 0
        L1c:
            r0 = r2 & 32
            if (r0 == 0) goto L21
            r8 = r4
        L21:
            r0 = r2 & 64
            if (r0 == 0) goto L26
            r9 = r4
        L26:
            r0 = r2 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L2b
            r10 = r4
        L2b:
            r2 = r11
            r2.getClass()
            java.lang.String r0 = "businessId"
            r5 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = r2.c
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r5)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L97
            boolean r0 = r0.booleanValue()
        L45:
            if (r0 == r13) goto L8a
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r13)
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = r2.c
            r0.put(r5, r1)
            if (r13 == 0) goto L74
            java.util.Set<java.lang.String> r0 = r2.k
            r0.add(r5)
            r1 = 1
            if (r13 == 0) goto L79
            if (r7 == 0) goto L67
            int r0 = r7.intValue()
            if (r0 == r1) goto L67
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r2.e
            r0.put(r5, r7)
        L67:
            if (r16 != 0) goto L6f
            r0 = r13 ^ 1
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
        L6f:
            r3 = 1
            r2.nl1(r3, r4, r5, r6, r7, r8, r9, r10)
        L73:
            return
        L74:
            java.util.Set<java.lang.String> r0 = r2.k
            r0.remove(r5)
        L79:
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r2.e
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L67
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r2.e
            java.lang.Object r7 = r0.remove(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            goto L67
        L8a:
            if (r13 != 0) goto L8d
            r1 = 2
        L8d:
            if (r10 == 0) goto L73
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r10.invoke(r0)
            return
        L97:
            r0 = 0
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel.rl1(com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel, java.lang.String, boolean, X.0XSp, java.lang.Integer, boolean, java.lang.Integer, X.0cZJ, kotlin.jvm.functions.Function1, int):void");
    }
}
