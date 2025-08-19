package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel;

import X.C0FQE;
import X.C1008460cEz;
import X.C1437305dA;
import X.C1438205dJ;
import X.C16ET;
import X.C1726060uuP;
import X.C1740710vI2;
import X.C1749990vX0;
import X.C1750380vXd;
import X.C1833130xh6;
import X.C1833860xiH;
import X.C1833870xiI;
import X.C1835430xko;
import X.C1835540xkz;
import X.C1836390xmM;
import X.C1838770xqC;
import X.C1838840xqJ;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C561100Lsn;
import X.InterfaceC1835680xlD;
import X.InterfaceC1838920xqR;
import X.InterfaceC19389010mb;
import Y.ACallableS19S1100000_34;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.group.api.exp.IMPublicGroupCreateMobFix;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroupResponse;
import com.ss.android.ugc.aweme.im.sdk.group.review.autocreate.AutoCreateInfoGetResponse;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMonitorHelper;
import com.ss.android.ugc.aweme.im.sdk.monitor.MonitorData;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApi;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.CardEntriesInfoV3;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.ExpandCardInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class SelfFansGroupViewModel extends ViewModel implements WeakHandler.IHandler, InterfaceC19389010mb {
    public static final /* synthetic */ int Q = 0;
    public String A;
    public final MutableLiveData<Boolean> B;
    public boolean C;
    public boolean D;
    public final MutableLiveData<Integer> E;
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10724J;
    public boolean K;
    public boolean L;
    public float M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public int f10725O;
    public boolean P;
    public C1835540xkz a;
    public SelfFansGroupResponse b;
    public long c;
    public final List<Long> d = new ArrayList();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 519));
    public final MutableLiveData<Integer> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final MutableLiveData<Pair<Integer, String>> h;
    public final MutableLiveData<Boolean> i;
    public final MutableLiveData<Boolean> j;
    public final MutableLiveData<Boolean> k;
    public final MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f10726m;
    public final MutableLiveData<List<SelfFansGroup>> n;
    public final MutableLiveData<C1833130xh6> o;
    public final MutableLiveData<Boolean> p;
    public final MutableLiveData<AutoCreateInfoGetResponse> q;
    public final MutableLiveData<Boolean> r;
    public final MutableLiveData<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10727t;
    public final Lazy u;
    public final Lazy v;
    public List<SelfFansGroup> w;
    public InterfaceC1835680xlD x;
    public int y;
    public Long z;

    @Override // X.InterfaceC19389010mb
    public final String getListenerTag() {
        return "SelfFansGroupViewModel";
    }

    @Override // X.InterfaceC19389010mb
    public final void onUserLogin(User user) {
    }

    @Override // X.InterfaceC19389010mb
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC19389010mb
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    public final Set<Long> el1() {
        return (Set) this.v.getValue();
    }

    public final List<Long> fl1() {
        return (List) this.u.getValue();
    }

    public final List<Long> gl1() {
        return (List) this.f10727t.getValue();
    }

    public final boolean ll1() {
        return Intrinsics.areEqual(this.B.getValue(), Boolean.TRUE);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.x = null;
        PlatformAbility.LIZIZ.getAccount().LIZJ(this);
    }

    public final boolean Zk1() {
        if (fl1().size() != gl1().size()) {
            return true;
        }
        int size = fl1().size();
        for (int i = 0; i < size; i++) {
            if (!Intrinsics.areEqual(fl1().get(i), gl1().get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void al1() {
        List<SelfFansGroup> value = this.n.getValue();
        if (value != null) {
            int i = 0;
            for (Object obj : value) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("index :");
                sb.append(i);
                sb.append(" selfGroup ");
                sb.append(obj);
                IMLog.i("SelfFansGroupViewModel", StringBuilderCache.release(sb));
                i = i2;
            }
        }
    }

    public final void cl1() {
        IMLog.i("SelfFansGroupViewModel", "fetch update");
        this.g.setValue(Boolean.TRUE);
        C1750380vXd.LIZ((WeakHandler) this.e.getValue(), 0L, 4, this.I, this.A);
        this.E.setValue(0);
        C1835430xko c1835430xko = C1838770xqC.LIZ;
        C1838770xqC.LJII(new ALambdaS903S0100000_19(this, 497));
    }

    public final void il1() {
        int iIntValue;
        String strValueOf;
        InterfaceC1838920xqR interfaceC1838920xqRLJI = C1838840xqJ.LIZIZ.LJI();
        C1833870xiI c1833870xiI = new C1833870xiI();
        c1833870xiI.LIZ.LIZ = "personal_homepage";
        C1833860xiH c1833860xiH = c1833870xiI.LIZ;
        c1833860xiH.LIZIZ = "my_group_list";
        interfaceC1838920xqRLJI.LJIIJJI(c1833860xiH);
        String str = C1848800y6N.LIZ;
        Integer value = this.E.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        C1835430xko c1835430xko = C1838770xqC.LIZ;
        if (iIntValue > 99) {
            strValueOf = "99+";
        } else {
            strValueOf = String.valueOf(iIntValue);
        }
        C1848800y6N.LJJLJLI("personal_homepage", "my_group_list", "click", strValueOf);
    }

    public final void ql1() {
        SelfFansGroup selfFansGroupLIZ;
        List<SelfFansGroup> list = this.w;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (SelfFansGroup selfFansGroup : list) {
            if (selfFansGroup != null) {
                selfFansGroupLIZ = selfFansGroup.LIZ();
            } else {
                selfFansGroupLIZ = null;
            }
            arrayList.add(selfFansGroupLIZ);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.n.setValue(arrayList2);
        pl1(arrayList2);
        this.j.setValue(Boolean.FALSE);
    }

    public final Pair<Integer, String> Yk1() {
        String strLIZJ;
        int i;
        String strLIZJ2;
        List<SelfFansGroup> value = this.n.getValue();
        if (value != null) {
            int i2 = 0;
            for (Object obj : value) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                SelfFansGroup selfFansGroup = (SelfFansGroup) obj;
                if (selfFansGroup != null) {
                    int i4 = selfFansGroup.LJIIIZ;
                    C1437305dA c1437305dA = selfFansGroup.LJIIL;
                    if (c1437305dA != null) {
                        strLIZJ = c1437305dA.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    if (Intrinsics.areEqual(strLIZJ, "group_auth_level")) {
                        i = 5;
                    } else {
                        i = 4;
                    }
                    if (i4 == i) {
                        Integer numValueOf = Integer.valueOf(i2);
                        C1437305dA c1437305dA2 = selfFansGroup.LJIIL;
                        if (c1437305dA2 == null || (strLIZJ2 = c1437305dA2.LIZJ()) == null) {
                            strLIZJ2 = "";
                        }
                        return new Pair<>(numValueOf, strLIZJ2);
                    }
                }
                i2 = i3;
            }
        }
        return null;
    }

    public final void bl1() {
        IMLog.i("SelfFansGroupViewModel", "fetch init");
        this.g.setValue(Boolean.TRUE);
        MonitorData monitorDataLIZ = ImMonitorHelper.LIZ("im_self_fans_group_activity");
        if (monitorDataLIZ != null) {
            MonitorData.traceTag$default(monitorDataLIZ, "request_start", null, 2, null);
        }
        this.c = System.currentTimeMillis();
        C1750380vXd.LIZ((WeakHandler) this.e.getValue(), 0L, 1, this.I, this.A);
        C1008460cEz.LIZIZ().LIZ((Handler) this.e.getValue(), new Callable() { // from class: X.0vY1
            public final /* synthetic */ int a = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    return C1750380vXd.LIZ.getAutoCreateFansGroupInfo(ImApiDyeHelper.LIZ(false), this.a).get();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ima40", "lam2autcfangrinf21", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJ(e);
                    IMLog.e(e);
                    return null;
                }
            }
        }, 5);
        this.E.setValue(0);
        C1835430xko c1835430xko = C1838770xqC.LIZ;
        C1838770xqC.LJII(new ALambdaS903S0100000_19(this, 497));
    }

    public final int[] dl1() {
        int i;
        List<SelfFansGroup> value = this.n.getValue();
        int iNextIndex = -1;
        if (value != null) {
            i = 0;
            for (SelfFansGroup selfFansGroup : value) {
                if (selfFansGroup != null && C1438205dJ.LIZIZ(selfFansGroup)) {
                    break;
                }
                i++;
            }
            i = -1;
        } else {
            i = -1;
        }
        List<SelfFansGroup> value2 = this.n.getValue();
        if (value2 != null) {
            ListIterator<SelfFansGroup> listIterator = value2.listIterator(value2.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                SelfFansGroup selfFansGroupPrevious = listIterator.previous();
                if (selfFansGroupPrevious != null && C1438205dJ.LIZIZ(selfFansGroupPrevious)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
        }
        return new int[]{i, iNextIndex};
    }

    public final String hl1() {
        String strLIZLLL = "fan_group_manage";
        if (((Boolean) IMPublicGroupCreateMobFix.LIZ.getValue()).booleanValue()) {
            String str = this.F;
            int iHashCode = str.hashCode();
            if (iHashCode != -562830579) {
                if (iHashCode != 1008942158) {
                    if (iHashCode == 1549173023) {
                        strLIZLLL = "anchor_center";
                        if (!str.equals("anchor_center")) {
                        }
                    }
                } else if (!str.equals("live_room")) {
                }
                return strLIZLLL;
            }
            if (str.equals("personal_homepage")) {
                return "my_group_list";
            }
            strLIZLLL = C1749990vX0.LIZLLL(this.G);
            if (strLIZLLL == null) {
                return "my_group_list";
            }
            return strLIZLLL;
        }
        if (this.G.length() > 0) {
            return this.G;
        }
        if (Intrinsics.areEqual(this.F, "live_room")) {
            return "fan_group_manage";
        }
        return "my_group_list";
    }

    public final void ml1() {
        String str;
        Integer numLIZLLL;
        int size = fl1().size();
        int size2 = el1().size() - fl1().size();
        C1833130xh6 value = this.o.getValue();
        boolean z = false;
        if (value != null && (numLIZLLL = value.LIZLLL()) != null && numLIZLLL.intValue() > 0) {
            z = true;
        }
        String str2 = this.F;
        String str3 = this.H;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", str2);
        c1849320y7D.LJIL(size, "show_count");
        c1849320y7D.LJIL(size2, "hide_count");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1849320y7D.LJJIFFI("if_contain_button", str);
        if (str3 == null) {
            str3 = "";
        }
        c1849320y7D.LJJIFFI("schema_link", str3);
        C1866710yZG.LJFF("enter_my_fan_group_list", c1849320y7D.builder());
    }

    public final void ul1() {
        List<CardEntry> defaultOrderCards;
        List<Integer> displayCardIdList;
        CardEntriesInfoV3 serviceInfo;
        CardEntriesInfoV3 serviceInfo2;
        User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
        ExpandCardInfo expandCardInfo = curUser.cardEntriesInfoV3;
        Object obj = null;
        if (expandCardInfo != null && (serviceInfo2 = expandCardInfo.getServiceInfo()) != null) {
            defaultOrderCards = serviceInfo2.getDefaultOrderCards();
        } else {
            defaultOrderCards = null;
        }
        ExpandCardInfo expandCardInfo2 = curUser.cardEntriesInfoV3;
        if (expandCardInfo2 != null && (serviceInfo = expandCardInfo2.getServiceInfo()) != null) {
            displayCardIdList = serviceInfo.getDisplayCardIdList();
        } else {
            displayCardIdList = null;
        }
        boolean z = false;
        if (defaultOrderCards != null) {
            Iterator<T> it = defaultOrderCards.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((CardEntry) next).type == 2) {
                    obj = next;
                    break;
                }
            }
            CardEntry cardEntry = (CardEntry) obj;
            if (cardEntry != null) {
                MutableLiveData<Boolean> mutableLiveData = this.s;
                if (displayCardIdList != null && displayCardIdList.contains(Integer.valueOf(cardEntry.type))) {
                    z = true;
                }
                mutableLiveData.setValue(Boolean.valueOf(!z));
                return;
            }
        }
        this.s.setValue(Boolean.FALSE);
    }

    public SelfFansGroupViewModel() {
        MutableLiveData<Pair<Integer, String>> mutableLiveData = new MutableLiveData<>();
        this.h = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.i = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this.j = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this.k = mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>();
        this.l = mutableLiveData5;
        this.f10726m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>();
        this.p = mutableLiveData6;
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
        this.f10727t = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(600));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(599));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(273));
        this.w = new ArrayList();
        this.y = CameraPositionSearchWaitTime.DEFAULT;
        this.z = -1L;
        Boolean bool = Boolean.FALSE;
        this.B = new MutableLiveData<>(bool);
        this.E = new MutableLiveData<>(0);
        this.F = "";
        this.G = "";
        this.H = "";
        this.M = 1.0f;
        mutableLiveData3.setValue(bool);
        mutableLiveData6.setValue(bool);
        mutableLiveData2.setValue(bool);
        mutableLiveData4.setValue(bool);
        mutableLiveData5.setValue(bool);
        mutableLiveData.setValue(new Pair<>(-1, null));
    }

    public final void ol1() {
        int i;
        int i2;
        if (C0FQE.LIZIZ().getOnlyCreateServiceGroup()) {
            i = 1900;
        } else {
            i = 1000;
        }
        C16ET c16etLIZ = C1726060uuP.LIZ("aweme://im/public_group_create", "public_group_create_page");
        c16etLIZ.LIZJ.putExtra("source", "public_group_base");
        c16etLIZ.LIZJ.putExtra("enter_from", this.F);
        c16etLIZ.LIZJ.putExtra("enter_method", hl1());
        c16etLIZ.LIZJ.putExtra("float_mode", this.L ? 1 : 0);
        c16etLIZ.LIZJ.putExtra("height_bias", this.M);
        if (Intrinsics.areEqual(this.F, "live_room")) {
            i2 = 7;
        } else {
            i2 = 1;
        }
        c16etLIZ.LIZJ.putExtra("check_source", i2);
        c16etLIZ.LIZJ.putExtra("group_type", i);
        c16etLIZ.LIZJ.putExtra("enter_chat_on_create", !Intrinsics.areEqual(this.F, "live_room") ? 1 : 0);
        c16etLIZ.LIZJ.putExtra("restore_edit_info_from_live_room", this.N ? 1 : 0);
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZIZ();
        if (C0FQE.LIZIZ().getOnlyCreateServiceGroup()) {
            C1866710yZG.LJFF("create_group_cell_click", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "personal_homepage"), TuplesKt.to("is_service_group", ProfileManager.VERSION)));
        }
        String str = C1848800y6N.LIZ;
        C1848800y6N.LJJIJLIJ(this.F, hl1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    public final void xl1() {
        int i;
        int iNextIndex;
        ?? EmptyList;
        List<SelfFansGroup> value;
        List<SelfFansGroup> listSubList;
        Long lLJFF;
        List<SelfFansGroup> value2 = this.n.getValue();
        if (value2 != null) {
            i = 0;
            for (SelfFansGroup selfFansGroup : value2) {
                if (selfFansGroup != null && C1438205dJ.LIZIZ(selfFansGroup)) {
                    break;
                } else {
                    i++;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        List<SelfFansGroup> value3 = this.n.getValue();
        if (value3 != null) {
            ListIterator<SelfFansGroup> listIterator = value3.listIterator(value3.size());
            while (listIterator.hasPrevious()) {
                SelfFansGroup selfFansGroupPrevious = listIterator.previous();
                if (selfFansGroupPrevious != null && C1438205dJ.LIZIZ(selfFansGroupPrevious)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            iNextIndex = -1;
        } else {
            iNextIndex = -1;
        }
        if (i != -1 && iNextIndex != -1 && (value = this.n.getValue()) != null && (listSubList = value.subList(i, iNextIndex + 1)) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
            for (SelfFansGroup selfFansGroup2 : listSubList) {
                if (selfFansGroup2 != null) {
                    lLJFF = selfFansGroup2.LJFF();
                } else {
                    lLJFF = null;
                }
                EmptyList.add(lLJFF);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        gl1().clear();
        gl1().addAll(EmptyList);
    }

    public final List<Long> sl1() {
        boolean z;
        String str;
        String str2;
        Integer numLIZLLL;
        Long lLJFF;
        if (!PlatformAbility.LIZIZ.getNetwork().LJIIJJI(C1740710vI2.LIZJ())) {
            this.h.setValue(new Pair<>(10001, null));
            return null;
        }
        List<SelfFansGroup> value = this.n.getValue();
        ((ArrayList) this.d).clear();
        if (value != null) {
            int size = value.size();
            for (int i = 0; i < size; i++) {
                if (C1438205dJ.LIZIZ(value.get(i))) {
                    List<Long> list = this.d;
                    SelfFansGroup selfFansGroup = value.get(i);
                    if (selfFansGroup != null) {
                        lLJFF = selfFansGroup.LJFF();
                    } else {
                        lLJFF = null;
                    }
                    ((ArrayList) list).add(lLJFF);
                } else if (!C1438205dJ.LIZ(value.get(i))) {
                    break;
                }
            }
            this.c = System.currentTimeMillis();
            Handler handler = (Handler) this.e.getValue();
            List<Long> list2 = this.d;
            String str3 = this.I;
            ImApi imApi = C1750380vXd.LIZ;
            C1008460cEz.LIZIZ().LIZ(handler, new ACallableS19S1100000_34(list2, str3, 9), 2);
        }
        int size2 = gl1().size();
        int size3 = el1().size() - gl1().size();
        C1833130xh6 value2 = this.o.getValue();
        if (value2 != null && (numLIZLLL = value2.LIZLLL()) != null && numLIZLLL.intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        int size4 = gl1().size() - fl1().size();
        String str4 = this.F;
        int iMin = Math.min(fl1().size(), gl1().size());
        int i2 = 0;
        while (true) {
            str = ProfileManager.VERSION;
            if (i2 >= iMin) {
                str2 = "0";
                break;
            }
            if (!Intrinsics.areEqual(fl1().get(i2), gl1().get(i2))) {
                str2 = ProfileManager.VERSION;
                break;
            }
            i2++;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", str4);
        c1849320y7D.LJIL(size2, "show_count");
        c1849320y7D.LJIL(size3, "hide_count");
        if (!z) {
            str = "0";
        }
        c1849320y7D.LJJIFFI("if_contain_button", str);
        c1849320y7D.LJIL(size4, "add_cnt");
        c1849320y7D.LJJIFFI("if_change_order", str2);
        C1866710yZG.LJFF("edit_my_fan_group_list", c1849320y7D.builder());
        boolean z2 = this.D;
        String str5 = C1848800y6N.LIZ;
        C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D2.LJJIFFI("enter_from", "personal_homepage");
        c1849320y7D2.LJIL(size4, "add_cnt");
        c1849320y7D2.LJIL(size2, "show_cnt");
        c1849320y7D2.LJIL(z2 ? 1 : 0, "is_change_order");
        C1866710yZG.LJFF("edit_group_list", c1849320y7D2.builder());
        this.D = false;
        return this.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tl1() {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel.tl1():void");
    }

    public final void rl1(List<SelfFansGroup> list) {
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            SelfFansGroup selfFansGroup = (SelfFansGroup) it.next();
            if (selfFansGroup != null && selfFansGroup.LJIIIZ == 3) {
                if (i != -1) {
                    arrayList.remove(i);
                    InterfaceC1835680xlD interfaceC1835680xlD = this.x;
                    if (interfaceC1835680xlD != null) {
                        interfaceC1835680xlD.LJJIL(i);
                        return;
                    }
                    return;
                }
                return;
            }
            i++;
        }
    }

    public final int pl1(List<SelfFansGroup> list) {
        boolean z;
        Long lLJFF;
        gl1().clear();
        fl1().clear();
        el1().clear();
        int size = list.size();
        int i = -1;
        for (int i2 = 1; i2 < size; i2++) {
            if (!C1438205dJ.LIZ(list.get(i2))) {
                SelfFansGroup selfFansGroup = list.get(i2);
                if (selfFansGroup != null && !C1438205dJ.LIZIZ(selfFansGroup)) {
                    z = true;
                } else {
                    z = false;
                }
                Long lLJFF2 = null;
                if (z) {
                    if (i == -1) {
                        i = i2;
                    }
                } else {
                    List<Long> listFl1 = fl1();
                    SelfFansGroup selfFansGroup2 = list.get(i2);
                    if (selfFansGroup2 != null) {
                        lLJFF = selfFansGroup2.LJFF();
                    } else {
                        lLJFF = null;
                    }
                    listFl1.add(lLJFF);
                }
                Set<Long> setEl1 = el1();
                SelfFansGroup selfFansGroup3 = list.get(i2);
                if (selfFansGroup3 != null) {
                    lLJFF2 = selfFansGroup3.LJFF();
                }
                setEl1.add(lLJFF2);
            }
        }
        gl1().addAll(fl1());
        return i;
    }

    public final void kl1(SelfFansGroupResponse selfFansGroupResponse) {
        int iIntValue;
        C1833130xh6 c1833130xh6LJJLIIIJLJLI;
        MutableLiveData<C1833130xh6> mutableLiveData;
        Integer numLJJLJ;
        MutableLiveData<C1833130xh6> mutableLiveData2;
        IMLog.i("SelfFansGroupViewModel", "handleRefreshedData");
        ArrayList arrayList = new ArrayList();
        List<SelfFansGroup> groupList = selfFansGroupResponse.getGroupList();
        if (groupList != null) {
            arrayList.addAll(groupList);
        }
        C1835540xkz c1835540xkz = this.a;
        if (c1835540xkz != null && (mutableLiveData2 = c1835540xkz.a) != null) {
            mutableLiveData2.setValue(selfFansGroupResponse.LJJLIIIJLJLI());
        }
        this.r.setValue(Boolean.valueOf(selfFansGroupResponse.LJJLIIJ()));
        this.B.setValue(Boolean.FALSE);
        SelfFansGroupResponse selfFansGroupResponse2 = this.b;
        if (selfFansGroupResponse2 != null && (numLJJLJ = selfFansGroupResponse2.LJJLJ()) != null) {
            iIntValue = numLJJLJ.intValue();
        } else {
            iIntValue = CameraPositionSearchWaitTime.DEFAULT;
        }
        this.y = iIntValue;
        MutableLiveData<C1833130xh6> mutableLiveData3 = this.o;
        C1833130xh6 c1833130xh6LJJLIIIJLJLI2 = null;
        if (selfFansGroupResponse2 != null) {
            c1833130xh6LJJLIIIJLJLI = selfFansGroupResponse2.LJJLIIIJLJLI();
        } else {
            c1833130xh6LJJLIIIJLJLI = null;
        }
        mutableLiveData3.setValue(c1833130xh6LJJLIIIJLJLI);
        C1835540xkz c1835540xkz2 = this.a;
        if (c1835540xkz2 != null && (mutableLiveData = c1835540xkz2.a) != null) {
            if (selfFansGroupResponse2 != null) {
                c1833130xh6LJJLIIIJLJLI2 = selfFansGroupResponse2.LJJLIIIJLJLI();
            }
            mutableLiveData.setValue(c1833130xh6LJJLIIIJLJLI2);
        }
        SelfFansGroupResponse selfFansGroupResponse3 = this.b;
        if (selfFansGroupResponse3 != null) {
            Intrinsics.checkNotNull(selfFansGroupResponse3);
            List<SelfFansGroup> groupList2 = selfFansGroupResponse3.getGroupList();
            int i = 0;
            if (groupList2 == null || groupList2.isEmpty()) {
                i = 2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showWitchFragment:");
            sb.append(this.f.getValue());
            IMLog.i("SelfFansGroupEducationFragment", StringBuilderCache.release(sb));
            Integer value = this.f.getValue();
            if (value != null && value.intValue() == i) {
                if (i == 0) {
                    tl1();
                    return;
                }
                return;
            }
            this.f.setValue(Integer.valueOf(i));
        }
    }

    public final void wl1(List<SelfFansGroup> list) {
        int iIntValue;
        boolean zBooleanValue;
        Integer value = this.E.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        Boolean value2 = this.k.getValue();
        if (value2 != null) {
            zBooleanValue = value2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Iterator<SelfFansGroup> it = list.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                SelfFansGroup next = it.next();
                if (next != null && next.LJIIIZ == 9) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        Iterator it2 = ((ArrayList) this.w).iterator();
        int i2 = 0;
        while (true) {
            if (it2.hasNext()) {
                SelfFansGroup selfFansGroup = (SelfFansGroup) it2.next();
                if (selfFansGroup != null && selfFansGroup.LJIIIZ == 9) {
                    break;
                } else {
                    i2++;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        SelfFansGroup selfFansGroup2 = new SelfFansGroup();
        selfFansGroup2.LJIIIZ = 9;
        if (iIntValue > 0 && !zBooleanValue) {
            if (i == -1) {
                list.add(selfFansGroup2);
            } else {
                list.remove(i);
                list.add(selfFansGroup2);
            }
            if (i2 == -1) {
                ((ArrayList) this.w).add(selfFansGroup2);
                return;
            } else {
                ((ArrayList) this.w).remove(i2);
                ((ArrayList) this.w).add(selfFansGroup2);
                return;
            }
        }
        if (i != -1) {
            list.remove(i);
        }
        if (i2 == -1) {
            return;
        }
        ((ArrayList) this.w).remove(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x017c  */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r27) {
        /*
            Method dump skipped, instructions count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel.handleMsg(android.os.Message):void");
    }

    @Override // X.InterfaceC19389010mb
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ul1();
    }

    public final void jl1(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loading fail action ");
        sb.append(i);
        sb.append(", statusMsg = ");
        sb.append(str);
        IMLog.i("SelfFansGroupViewModel", StringBuilderCache.release(sb));
        this.h.setValue(new Pair<>(Integer.valueOf(i), str));
    }

    public final void vl1(SelfFansGroupResponse selfFansGroupResponse, List<SelfFansGroup> list) {
        Boolean hasMore;
        MutableLiveData<Boolean> mutableLiveData = this.k;
        if (selfFansGroupResponse == null || (hasMore = selfFansGroupResponse.getHasMore()) == null) {
            hasMore = Boolean.FALSE;
        }
        mutableLiveData.setValue(hasMore);
        if (selfFansGroupResponse != null && Intrinsics.areEqual(selfFansGroupResponse.getHasMore(), Boolean.TRUE)) {
            long nextCursor = selfFansGroupResponse.getNextCursor();
            if (nextCursor == null) {
                nextCursor = -1L;
            }
            this.z = nextCursor;
            rl1(list);
            return;
        }
        rl1(list);
    }

    public final void nl1(SelfFansGroupResponse selfFansGroupResponse, boolean z) {
        int i;
        boolean z2;
        String str;
        Integer numValueOf;
        String strJoinToString$default;
        String str2;
        String str3;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        List<SelfFansGroup> groupList;
        Long lLJFF;
        if (selfFansGroupResponse != null) {
            i = selfFansGroupResponse.status_code;
        } else {
            i = -1;
        }
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1836390xmM c1836390xmM = C1836390xmM.LIZIZ;
        Integer numValueOf2 = Integer.valueOf(i);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (selfFansGroupResponse != null) {
            str = selfFansGroupResponse.status_msg;
            numValueOf = Integer.valueOf(selfFansGroupResponse.error_code);
        } else {
            str = null;
            numValueOf = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
        Pair[] pairArr = new Pair[2];
        if (selfFansGroupResponse != null && (groupList = selfFansGroupResponse.getGroupList()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(groupList, 10));
            for (SelfFansGroup selfFansGroup : groupList) {
                if (selfFansGroup != null) {
                    lLJFF = selfFansGroup.LJFF();
                } else {
                    lLJFF = null;
                }
                arrayList.add(lLJFF);
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        pairArr[0] = TuplesKt.to("conversation_ids", strJoinToString$default);
        if (selfFansGroupResponse != null && (serverTimeExtra = selfFansGroupResponse.extra) != null) {
            str2 = serverTimeExtra.logid;
        } else {
            str2 = null;
        }
        pairArr[1] = TuplesKt.to("log_id", str2);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        c1836390xmM.getClass();
        new JSONObject();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, "my_group_list");
        c1849320y7D.LJJIFFI(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "im/group/list/self");
        String str4 = ProfileManager.VERSION;
        if (!z2) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("is_success", str3);
        c1849320y7D.LJI(numValueOf2, "status_code");
        c1849320y7D.LJJIFFI("status_message", str);
        c1849320y7D.LJI(numValueOf, "error_code");
        c1849320y7D.LJIJJLI(jCurrentTimeMillis, "duration");
        if (!z) {
            str4 = "0";
        }
        c1849320y7D.LJJIFFI("is_first_request", str4);
        if (mapMapOf != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mapMapOf));
        }
        c1849320y7D.LJJIFFI("ext", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        C561100Lsn.LIZ(c1849320y7D, "im_group_monitor_api");
    }
}
