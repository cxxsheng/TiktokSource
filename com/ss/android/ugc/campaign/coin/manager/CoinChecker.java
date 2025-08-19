package com.ss.android.ugc.campaign.coin.manager;

import X.C0CZE;
import X.C0UKH;
import X.C0UKI;
import X.C0UKJ;
import X.C0UKK;
import X.C0UKM;
import X.C0UKN;
import X.C1039703vE;
import X.C1107380eoX;
import X.C1107390eoY;
import X.C1107600eot;
import X.C1107640eox;
import X.C1107670ep0;
import X.C1107680ep1;
import X.C1107690ep2;
import X.C1ILL;
import X.InterfaceC1039403vB;
import X.InterfaceC1103330ei0;
import X.InterfaceC1106530enA;
import X.InterfaceC1107450eoe;
import X.InterfaceC1107740ep7;
import X.InterfaceC1107780epB;
import X.InterfaceC1107860epJ;
import X.InterfaceC1107880epL;
import Y.AObjectS163S0100000_25;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel;
import com.ss.android.ugc.aweme.specact.pendant.PendantConditionChangeCaller;
import com.ss.android.ugc.aweme.specact.pendant.manager.GlobalAcViewModelImpl;
import com.ss.android.ugc.aweme.ug.CoinStrategyParamsServiceImpl;
import com.ss.android.ugc.aweme.ug.ICoinStrategyParamsService;
import com.ss.android.ugc.campaign.api.coin.CoinEntryType;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService;
import com.ss.android.ugc.campaign.coin.manager.CoinChecker;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import com.ss.android.ugc.campaign.coin.util.DailyFrequencyUtils;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.campaign.timer.CountDownTimerV2;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public final class CoinChecker implements InterfaceC1107880epL, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int A = 0;
    public final InterfaceC1107880epL a;
    public final CoinEntryType b;
    public C1107600eot c;
    public long d;
    public long e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS163S0100000_25 f13759m;
    public final AObjectS163S0100000_25 n;
    public final AObjectS163S0100000_25 o;
    public final AObjectS163S0100000_25 p;
    public final AObjectS163S0100000_25 q;
    public final long r;
    public InterfaceC1107780epB s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13760t;
    public final InterfaceC1107740ep7 u;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final String z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final InterfaceC1107860epJ LJIIIZ() {
        return (InterfaceC1107860epJ) this.f13760t.getValue();
    }

    public final long LJIIJ() {
        long serverTime = LJIIIZ().getServerTime();
        return serverTime - ((28800 + serverTime) % 86400);
    }

    public final void LIZJ() {
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        Long[] lArr = new Long[4];
        C1107600eot c1107600eot = this.c;
        Long lValueOf4 = null;
        if (c1107600eot != null) {
            lValueOf = Long.valueOf(c1107600eot.LJIIZILJ());
        } else {
            lValueOf = null;
        }
        lArr[0] = lValueOf;
        C1107600eot c1107600eot2 = this.c;
        if (c1107600eot2 != null) {
            lValueOf2 = Long.valueOf(c1107600eot2.LJIILLIIL());
        } else {
            lValueOf2 = null;
        }
        lArr[1] = lValueOf2;
        C1107600eot c1107600eot3 = this.c;
        if (c1107600eot3 != null) {
            lValueOf3 = Long.valueOf(c1107600eot3.LJIILJJIL());
        } else {
            lValueOf3 = null;
        }
        lArr[2] = lValueOf3;
        C1107600eot c1107600eot4 = this.c;
        if (c1107600eot4 != null) {
            lValueOf4 = Long.valueOf(c1107600eot4.LJIILIIL());
        }
        lArr[3] = lValueOf4;
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(ArraysKt___ArraysKt.toMutableList(lArr));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (((Number) obj).longValue() > LJIIIZ().getServerTime()) {
                arrayList.add(obj);
            }
        }
        Long l = (Long) CollectionsKt___CollectionsKt.minOrNull((Iterable) arrayList);
        if (l != null) {
            long jLongValue = l.longValue();
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("autoCheck next time is ");
            sb.append(jLongValue);
            campaignLogger.i("CoinChecker", StringBuilderCache.release(sb));
            InterfaceC1107780epB interfaceC1107780epB = this.s;
            if (interfaceC1107780epB != null) {
                interfaceC1107780epB.stop();
            }
            CountDownTimerV2 countDownTimerV2 = new CountDownTimerV2(1.0f, (jLongValue - LJIIIZ().getServerTime()) * 1000, this.r, new C1ILL() { // from class: X.0ep4
                @Override // X.C1ILL
                public final void onPause() {
                }

                @Override // X.C1ILL
                public final void onStart() {
                }

                @Override // X.C1ILL
                public final void onStopped() {
                }

                @Override // X.C1ILL
                public final void onTick(long j) {
                }

                @Override // X.C1ILL
                public final void onFinish() {
                    this.LIZ.LIZLLL();
                    CoinChecker coinChecker = this.LIZ;
                    coinChecker.s = null;
                    coinChecker.LIZJ();
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onFinish: ");
                    sb2.append(this.LIZ.LJIIIZ().getServerTime());
                    campaignLogger2.i("CoinChecker", StringBuilderCache.release(sb2));
                    IGlobalAcViewModel iGlobalAcViewModelLJIIJJI = GlobalAcViewModelImpl.LJIIJJI();
                    if (iGlobalAcViewModelLJIIJJI != null) {
                        iGlobalAcViewModelLJIIJJI.LJIIJ(PendantConditionChangeCaller.COIN_COUNT_DOWN);
                    }
                }
            });
            this.s = countDownTimerV2;
            countDownTimerV2.LJII();
        }
    }

    public final boolean LJIIIIZZ() {
        String strLJI;
        int iLIZ;
        String strLJI2;
        int iLJIJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIJ());
        C1107600eot c1107600eot = this.c;
        Integer numValueOf = null;
        if (c1107600eot != null) {
            strLJI = c1107600eot.LJI();
        } else {
            strLJI = null;
        }
        sb.append(strLJI);
        String strRelease = StringBuilderCache.release(sb);
        long j = this.u.getLong(strRelease);
        C1107600eot c1107600eot2 = this.c;
        if (c1107600eot2 != null) {
            iLIZ = c1107600eot2.LIZ();
        } else {
            iLIZ = 0;
        }
        if (j >= iLIZ) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(" daily close time = ");
            sb2.append(j);
            sb2.append(", max is ");
            C1107600eot c1107600eot3 = this.c;
            if (c1107600eot3 != null) {
                numValueOf = Integer.valueOf(c1107600eot3.LIZ());
            }
            sb2.append(numValueOf);
            campaignLogger.e("CoinChecker", StringBuilderCache.release(sb2));
            return false;
        }
        InterfaceC1107740ep7 interfaceC1107740ep7 = this.u;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.v);
        C1107600eot c1107600eot4 = this.c;
        if (c1107600eot4 != null) {
            strLJI2 = c1107600eot4.LJI();
        } else {
            strLJI2 = null;
        }
        sb3.append(strLJI2);
        long j2 = interfaceC1107740ep7.getLong(StringBuilderCache.release(sb3));
        C1107600eot c1107600eot5 = this.c;
        if (c1107600eot5 != null) {
            iLJIJI = c1107600eot5.LJIJI();
        } else {
            iLJIJI = 0;
        }
        if (j2 >= iLJIJI) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(" total close time = ");
            sb4.append(j2);
            sb4.append(", max is ");
            C1107600eot c1107600eot6 = this.c;
            if (c1107600eot6 != null) {
                numValueOf = Integer.valueOf(c1107600eot6.LJIJI());
            }
            sb4.append(numValueOf);
            campaignLogger2.e("CoinChecker", StringBuilderCache.release(sb4));
            return false;
        }
        return true;
    }

    public final boolean LJIIJJI() {
        boolean z;
        Long lValueOf;
        long jLJIIZILJ;
        ICoinStrategyParamsService iCoinStrategyParamsServiceLIZ = CoinStrategyParamsServiceImpl.LIZ();
        if (iCoinStrategyParamsServiceLIZ != null && iCoinStrategyParamsServiceLIZ.openSeparateActivityExp()) {
            z = true;
        } else {
            z = false;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("time=");
        sb.append(LJIIIZ().getServerTime());
        sb.append(", startTime=");
        C1107600eot c1107600eot = this.c;
        Long lValueOf2 = null;
        if (c1107600eot != null) {
            lValueOf = Long.valueOf(c1107600eot.LJIILJJIL());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", endTime=");
        C1107600eot c1107600eot2 = this.c;
        if (c1107600eot2 != null) {
            lValueOf2 = Long.valueOf(c1107600eot2.LJIILIIL());
        }
        sb.append(lValueOf2);
        sb.append(" openSeparate:");
        sb.append(z);
        campaignLogger.i("CoinChecker", StringBuilderCache.release(sb));
        if (z) {
            return true;
        }
        C1107600eot c1107600eot3 = this.c;
        long jLJIILLIIL = 0;
        if (c1107600eot3 != null) {
            jLJIIZILJ = c1107600eot3.LJIIZILJ();
        } else {
            jLJIIZILJ = 0;
        }
        C1107600eot c1107600eot4 = this.c;
        if (c1107600eot4 != null) {
            jLJIILLIIL = c1107600eot4.LJIILLIIL();
        }
        long serverTime = LJIIIZ().getServerTime();
        if (jLJIIZILJ > serverTime || serverTime >= jLJIILLIIL) {
            return false;
        }
        return true;
    }

    public final void LJIILLIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.w);
        C1039703vE c1039703vE = C1039703vE.LIZ;
        c1039703vE.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        String userId = null;
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && interfaceC1106530enA.isLogin()) {
            c1039703vE.getClass();
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
            if (obj2 == null) {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("inject not found: ");
                sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb3));
            }
            if (!(obj2 instanceof InterfaceC1106530enA)) {
                obj2 = null;
            }
            InterfaceC1106530enA interfaceC1106530enA2 = (InterfaceC1106530enA) obj2;
            if (interfaceC1106530enA2 != null) {
                userId = interfaceC1106530enA2.getUserId();
            }
        } else {
            userId = "0";
        }
        sb.append(userId);
        this.u.putBoolean(StringBuilderCache.release(sb), false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("CoinChecker", "onDestroy");
        InterfaceC1107780epB interfaceC1107780epB = this.s;
        if (interfaceC1107780epB != null) {
            interfaceC1107780epB.stop();
        }
        Object obj = null;
        this.s = null;
        AObjectS163S0100000_25 aObjectS163S0100000_25 = this.f13759m;
        if (aObjectS163S0100000_25 != null) {
            C1039703vE.LIZ.getClass();
            Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKI.class));
            if (obj2 == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(C0UKI.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
            }
            if (!(obj2 instanceof C0UKI)) {
                obj2 = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj2;
            if (interfaceC1103330ei0 != null) {
                interfaceC1103330ei0.LIZLLL(aObjectS163S0100000_25);
            }
        }
        AObjectS163S0100000_25 aObjectS163S0100000_252 = this.n;
        if (aObjectS163S0100000_252 != null) {
            C1039703vE.LIZ.getClass();
            Object obj3 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKH.class));
            if (obj3 == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(C0UKH.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            if (!(obj3 instanceof C0UKH)) {
                obj3 = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj3;
            if (interfaceC1103330ei02 != null) {
                interfaceC1103330ei02.LIZLLL(aObjectS163S0100000_252);
            }
        }
        AObjectS163S0100000_25 aObjectS163S0100000_253 = this.o;
        if (aObjectS163S0100000_253 != null) {
            C1039703vE.LIZ.getClass();
            Object obj4 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKM.class));
            if (obj4 == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("inject not found: ");
                sb3.append(Reflection.getOrCreateKotlinClass(C0UKM.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb3));
            }
            if (!(obj4 instanceof C0UKM)) {
                obj4 = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei03 = (InterfaceC1103330ei0) obj4;
            if (interfaceC1103330ei03 != null) {
                interfaceC1103330ei03.LIZLLL(aObjectS163S0100000_253);
            }
        }
        AObjectS163S0100000_25 aObjectS163S0100000_254 = this.p;
        if (aObjectS163S0100000_254 != null) {
            C1039703vE.LIZ.getClass();
            Object obj5 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKJ.class));
            if (obj5 == null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("inject not found: ");
                sb4.append(Reflection.getOrCreateKotlinClass(C0UKJ.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb4));
            }
            if (obj5 instanceof C0UKJ) {
                obj = obj5;
            }
            InterfaceC1103330ei0 interfaceC1103330ei04 = (InterfaceC1103330ei0) obj;
            if (interfaceC1103330ei04 != null) {
                interfaceC1103330ei04.LIZLLL(aObjectS163S0100000_254);
            }
        }
    }

    public final synchronized void LIZLLL() {
        Boolean boolValueOf;
        int iLIZ;
        boolean z;
        IGlobalAcViewModel iGlobalAcViewModelLJIIJJI;
        C1107680ep1 c1107680ep1LIZIZ;
        C1107600eot value;
        C0CZE c0czeLIZJ;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check START. entryType=");
        sb.append(this.b);
        campaignLogger.i("CoinChecker", StringBuilderCache.release(sb));
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
        if (obj == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        C1107670ep0 value2 = null;
        if (!(obj instanceof C0UKK)) {
            obj = null;
        }
        C0UKK c0ukk = (C0UKK) obj;
        if (c0ukk != null && (value = c0ukk.getValue()) != null && (c0czeLIZJ = value.LIZJ()) != null) {
            boolValueOf = Boolean.valueOf(c0czeLIZJ.LIZ());
        } else {
            boolValueOf = null;
        }
        C1107600eot c1107600eot = this.c;
        if (c1107600eot != null && (c1107680ep1LIZIZ = c1107600eot.LIZIZ()) != null) {
            iLIZ = c1107680ep1LIZIZ.LIZ();
        } else {
            iLIZ = 0;
        }
        if (!this.f && !this.g && !this.i && !this.h && ((!this.k || ((!Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && iLIZ != 1) || CrowdIncentiveService.LIZIZ())) && !this.l)) {
            boolean zLJIIIIZZ = LJIIIIZZ();
            if (!zLJIIIIZZ) {
                z = true;
            } else {
                z = false;
            }
            this.k = z;
            if (!zLJIIIIZZ) {
                if (CrowdIncentiveService.LIZIZ()) {
                    campaignLogger.i("CoinChecker", "check ignore closeCountValid: crowdIncentive");
                } else {
                    campaignLogger.i("CoinChecker", "check false: time closeCountValid");
                    this.a.LIZ(false);
                    C1107640eox.LIZIZ(null, "close_count_invalid");
                    C1107390eoY.LIZ("show_conditional_judgment", "user_close");
                    return;
                }
            }
            if (this.b == CoinEntryType.PENDANT && (iGlobalAcViewModelLJIIJJI = GlobalAcViewModelImpl.LJIIJJI()) != null && iGlobalAcViewModelLJIIJJI.LIZ()) {
                campaignLogger.i("CoinChecker", "check false: time oldPendantShow");
                this.a.LIZ(false);
                C1107390eoY.LIZ("show_conditional_judgment", "feed_need_show_will");
                return;
            }
            if (!Intrinsics.areEqual(this.j, Boolean.TRUE)) {
                if (this.j == null) {
                    campaignLogger.i("CoinChecker", "命中抖音挂件加速首次默认视频合法");
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("check false: outerCheckValid invalid outerCheckValid:");
                    sb3.append(this.j);
                    campaignLogger.d("CoinChecker", StringBuilderCache.release(sb3));
                    this.a.LIZ(false);
                    if (this.j != null) {
                        C1107640eox.LIZIZ(null, "edge_valid_not_show");
                    }
                    return;
                }
            }
            campaignLogger.i("CoinChecker", "check true");
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
            if (obj2 == null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("inject not found: ");
                sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb4));
            }
            if (!(obj2 instanceof InterfaceC1106530enA)) {
                obj2 = null;
            }
            InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj2;
            if (interfaceC1106530enA != null && !interfaceC1106530enA.isLogin()) {
                Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1039403vB.class));
                if (obj3 == null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("inject not found: ");
                    sb5.append(Reflection.getOrCreateKotlinClass(InterfaceC1039403vB.class).getQualifiedName());
                    campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb5));
                }
                if (!(obj3 instanceof InterfaceC1039403vB)) {
                    obj3 = null;
                }
                InterfaceC1039403vB interfaceC1039403vB = (InterfaceC1039403vB) obj3;
                if (interfaceC1039403vB != null) {
                    value2 = interfaceC1039403vB.getValue();
                }
                boolean zLJI = LJI(value2);
                this.a.LIZ(zLJI);
                if (!zLJI) {
                    C1107390eoY.LIZ("show_conditional_judgment", "unlogin_not_show");
                }
            } else {
                this.a.LIZ(true);
                C1107390eoY.LIZ("show_conditional_judgment", "success");
            }
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("check false: longPress:");
        sb6.append(this.f);
        sb6.append(" skyLight:");
        sb6.append(this.g);
        sb6.append(" uploadProgress:");
        sb6.append(this.i);
        sb6.append(" outerCheckValid:");
        sb6.append(this.j);
        sb6.append(" userClose=");
        sb6.append(this.k);
        sb6.append(" pinchCleanMode: ");
        sb6.append(this.h);
        campaignLogger.i("CoinChecker", StringBuilderCache.release(sb6));
        this.a.LIZ(false);
        if (this.f) {
            C1107640eox.LIZIZ(null, "edge_long_pressed_mask_not_show");
        } else if (this.g) {
            C1107640eox.LIZIZ(null, "edge_sky_live_not_show");
        } else if (this.i) {
            C1107640eox.LIZIZ(null, "edge_upload_progress_not_show");
        } else if (this.h) {
            C1107640eox.LIZIZ(null, "edge_pinch_clean_not_show");
        } else if (this.l) {
            C1107640eox.LIZIZ(null, "top_window_show_not_show");
        } else {
            C1107640eox.LIZIZ(null, "hide_for_user_closed_in_same_life_cycle");
            C1107390eoY.LIZ("show_conditional_judgment", "user_close");
        }
    }

    @Override // X.InterfaceC1107880epL
    public final void LIZ(boolean z) {
        this.j = Boolean.valueOf(z);
        LIZLLL();
    }

    public final void LJIILL(C1107600eot c1107600eot) {
        if (c1107600eot == null) {
            return;
        }
        this.c = c1107600eot;
        this.d = c1107600eot.LJIILJJIL();
        this.e = c1107600eot.LJIILIIL();
        LIZLLL();
        LIZJ();
        this.k = !LJIIIIZZ();
    }

    public final boolean LIZIZ(C1107670ep0 c1107670ep0) {
        String strLJIIJJI;
        if (c1107670ep0 == null || (strLJIIJJI = c1107670ep0.LJIIJJI()) == null || strLJIIJJI.length() == 0) {
            return false;
        }
        InterfaceC1107740ep7 interfaceC1107740ep7 = this.u;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJIIJJI);
        sb.append("_unlogin_pendant_closed");
        if (interfaceC1107740ep7.getBoolean(StringBuilderCache.release(sb), false)) {
            return false;
        }
        return true;
    }

    public final boolean LJI(C1107670ep0 c1107670ep0) {
        if (c1107670ep0 != null && c1107670ep0.LJIIJ()) {
            C1039703vE.LIZ.getClass();
            Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
            if (obj == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
            }
            if (!(obj instanceof InterfaceC1106530enA)) {
                obj = null;
            }
            InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
            if (interfaceC1106530enA != null && !interfaceC1106530enA.isLogin()) {
                String strLJIIJJI = c1107670ep0.LJIIJJI();
                if (strLJIIJJI == null || strLJIIJJI.length() == 0 || LIZIZ(c1107670ep0) || Intrinsics.areEqual(c1107670ep0.LJIIJJI(), "unlogin_count_task")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LJ(C1107670ep0 c1107670ep0) throws NumberFormatException {
        int i;
        if (c1107670ep0 == null) {
            return false;
        }
        try {
            String strLJI = c1107670ep0.LJI();
            if (strLJI != null) {
                i = Integer.parseInt(strLJI);
            } else {
                i = 3;
            }
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            campaignLogger.d("CoinChecker", "getHasStartCoinTaskTimesWhenUnlogin: " + DailyFrequencyUtils.LIZ("finish_coin_task_times_when_unlogin") + ", freqFromService: " + i);
            if (!c1107670ep0.LJIIJ()) {
                return false;
            }
            C1039703vE.LIZ.getClass();
            Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
            if (obj == null) {
                campaignLogger.e("CampaignServiceManager", "inject not found: " + Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            }
            if (!(obj instanceof InterfaceC1106530enA)) {
                obj = null;
            }
            InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
            if (interfaceC1106530enA == null || interfaceC1106530enA.isLogin() || DailyFrequencyUtils.LIZ("finish_coin_task_times_when_unlogin") > i) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.man.coi3", "chcanfin1coitawhunlog", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(X.C1107670ep0 r7) throws java.lang.NumberFormatException {
        /*
            r6 = this;
            r5 = 0
            if (r7 != 0) goto L4
            return r5
        L4:
            com.ss.android.ugc.campaign.log.CampaignLogger r3 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getHasStartCoinTaskTimesWhenUnlogin: "
            r1.append(r0)
            java.lang.String r4 = "start_coin_task_times_when_unlogin"
            int r0 = com.ss.android.ugc.campaign.coin.util.DailyFrequencyUtils.LIZ(r4)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CoinChecker"
            r3.d(r0, r1)
            boolean r0 = r7.LJIIJ()
            if (r0 == 0) goto L87
            X.03vE r0 = X.C1039703vE.LIZ
            r0.getClass()
            java.util.concurrent.ConcurrentHashMap<kotlin.reflect.KClass<?>, java.lang.Object> r1 = X.C1039703vE.LIZIZ
            java.lang.Class<X.0enA> r0 = X.InterfaceC1106530enA.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r2 = r1.get(r0)
            if (r2 != 0) goto L59
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "inject not found: "
            r1.append(r0)
            java.lang.Class<X.0enA> r0 = X.InterfaceC1106530enA.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r0 = r0.getQualifiedName()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CampaignServiceManager"
            r3.e(r0, r1)
        L59:
            boolean r0 = r2 instanceof X.InterfaceC1106530enA
            if (r0 != 0) goto L5e
            r2 = 0
        L5e:
            X.0enA r2 = (X.InterfaceC1106530enA) r2
            if (r2 == 0) goto L87
            boolean r0 = r2.isLogin()
            if (r0 != 0) goto L87
            java.lang.String r0 = r7.LJIIJJI()
            if (r0 == 0) goto L74
            int r0 = r0.length()
            if (r0 != 0) goto L94
        L74:
            java.lang.String r0 = r7.LJI()     // Catch: java.lang.Exception -> L88
            if (r0 == 0) goto L7f
            int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L88
            goto L80
        L7f:
            r1 = 3
        L80:
            int r0 = com.ss.android.ugc.campaign.coin.util.DailyFrequencyUtils.LIZ(r4)
            if (r0 > r1) goto L94
        L86:
            r5 = 1
        L87:
            return r5
        L88:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.cam.coi.man.coi3"
            java.lang.String r0 = "unl3undcans"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L94:
            boolean r0 = r6.LIZIZ(r7)
            if (r0 == 0) goto L87
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.manager.CoinChecker.LJFF(X.0ep0):boolean");
    }

    public final void LJII(Context context, Function0<Unit> cancelTimerCallback) {
        int iLJIJI;
        String strLJI;
        String strLJI2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancelTimerCallback, "cancelTimerCallback");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("CoinChecker", "closeByPopup");
        try {
            C1039703vE.LIZ.getClass();
            Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
            if (obj == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
            }
            String strLJI3 = null;
            if (!(obj instanceof InterfaceC1107450eoe)) {
                obj = null;
            }
            InterfaceC1107450eoe interfaceC1107450eoe = (InterfaceC1107450eoe) obj;
            if (interfaceC1107450eoe != null) {
                interfaceC1107450eoe.LIZIZ(0L, new ALambdaS550S0200000_25(this, context, 75));
            }
            C1107600eot c1107600eot = this.c;
            if (c1107600eot != null) {
                iLJIJI = c1107600eot.LJIJI();
            } else {
                iLJIJI = 10;
            }
            InterfaceC1107740ep7 interfaceC1107740ep7 = this.u;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.v);
            C1107600eot c1107600eot2 = this.c;
            if (c1107600eot2 != null) {
                strLJI = c1107600eot2.LJI();
            } else {
                strLJI = null;
            }
            sb2.append(strLJI);
            String strRelease = StringBuilderCache.release(sb2);
            long j = iLJIJI;
            interfaceC1107740ep7.putLong(strRelease, j);
            C1107600eot c1107600eot3 = this.c;
            if (c1107600eot3 != null) {
                strLJI3 = c1107600eot3.LJI();
            }
            LJIIL(j, strLJI3);
            C1107600eot c1107600eot4 = this.c;
            if (c1107600eot4 == null || (strLJI2 = c1107600eot4.LJI()) == null) {
                strLJI2 = "";
            }
            C1107690ep2.LIZIZ(strLJI2);
            Task.callInBackground(new Callable() { // from class: X.03ut
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1037403ur.LIZJ(null);
                    return Unit.INSTANCE;
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.man.coi3", "clobpop", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("closeByPopup: ");
            sb3.append(e);
            campaignLogger2.e("CoinChecker", StringBuilderCache.release(sb3));
        }
        this.k = true;
        cancelTimerCallback.invoke();
        LIZLLL();
    }

    public final void LJIIL(long j, String str) {
        int iIntValue;
        Integer numLIZ;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && (numLIZ = C1107380eoX.LIZ(Boolean.valueOf(interfaceC1106530enA.isLogin()))) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        Long lValueOf = Long.valueOf(j);
        String str2 = this.x;
        String str3 = this.y;
        String str4 = this.z;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_login", numValueOf);
        eventMapBuilderNewBuilder.appendParam("pendant_id", str);
        eventMapBuilderNewBuilder.appendParam("close_times", lValueOf);
        eventMapBuilderNewBuilder.appendParam("activity_name", str2);
        eventMapBuilderNewBuilder.appendParam("task_id", str3);
        eventMapBuilderNewBuilder.appendParam("timer_status", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("read_progress_bar_close_all", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobCloseForeverEvent", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void LJIILIIL(boolean z, boolean z2, boolean z3, Function0 cancelTimerCallback) {
        String strLJI;
        String strLJI2;
        String strLJI3;
        int iLJIJI;
        String strLJI4;
        Intrinsics.checkNotNullParameter(cancelTimerCallback, "cancelTimerCallback");
        if (z && z2) {
            this.k = true;
            cancelTimerCallback.invoke();
            LIZLLL();
            Task.callInBackground(new Callable() { // from class: X.03uu
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1037403ur.LIZJ(null);
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        String strLJI5 = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJIIJ());
            C1107600eot c1107600eot = this.c;
            if (c1107600eot != null) {
                strLJI2 = c1107600eot.LJI();
            } else {
                strLJI2 = null;
            }
            sb.append(strLJI2);
            String strRelease = StringBuilderCache.release(sb);
            long j = this.u.getLong(strRelease) + 1;
            this.u.putLong(strRelease, j);
            InterfaceC1107740ep7 interfaceC1107740ep7 = this.u;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.v);
            C1107600eot c1107600eot2 = this.c;
            if (c1107600eot2 != null) {
                strLJI3 = c1107600eot2.LJI();
            } else {
                strLJI3 = null;
            }
            sb2.append(strLJI3);
            long j2 = interfaceC1107740ep7.getLong(StringBuilderCache.release(sb2)) + 1;
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setCloseStatus: close daily count=");
            sb3.append(j);
            sb3.append(", total is ");
            sb3.append(j2);
            campaignLogger.e("CoinChecker", StringBuilderCache.release(sb3));
            C1107600eot c1107600eot3 = this.c;
            if (c1107600eot3 != null) {
                iLJIJI = c1107600eot3.LJIJI();
            } else {
                iLJIJI = 10;
            }
            if (j2 < iLJIJI && !z3) {
                InterfaceC1107740ep7 interfaceC1107740ep72 = this.u;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.v);
                C1107600eot c1107600eot4 = this.c;
                if (c1107600eot4 != null) {
                    strLJI5 = c1107600eot4.LJI();
                }
                sb4.append(strLJI5);
                interfaceC1107740ep72.putLong(StringBuilderCache.release(sb4), j2);
            } else {
                try {
                    C1039703vE.LIZ.getClass();
                    Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
                    if (obj == null) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("inject not found: ");
                        sb5.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
                        campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb5));
                    }
                    if (!(obj instanceof InterfaceC1107450eoe)) {
                        obj = null;
                    }
                    InterfaceC1107450eoe interfaceC1107450eoe = (InterfaceC1107450eoe) obj;
                    if (interfaceC1107450eoe != null) {
                        interfaceC1107450eoe.LIZIZ(0L, new ALambdaS856S0100000_25(this, 407));
                    }
                    C1107600eot c1107600eot5 = this.c;
                    if (c1107600eot5 != null) {
                        strLJI4 = c1107600eot5.LJI();
                    } else {
                        strLJI4 = null;
                    }
                    LJIIL(j2, strLJI4);
                    InterfaceC1107740ep7 interfaceC1107740ep73 = this.u;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(this.v);
                    C1107600eot c1107600eot6 = this.c;
                    if (c1107600eot6 != null) {
                        strLJI5 = c1107600eot6.LJI();
                    }
                    sb6.append(strLJI5);
                    interfaceC1107740ep73.putLong(StringBuilderCache.release(sb6), j2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.man.coi3", "seclosta", "java/lang/Exception", ProfileManager.VERSION);
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("setCloseStatus: ");
                    sb7.append(e);
                    campaignLogger2.e("CoinChecker", StringBuilderCache.release(sb7));
                }
            }
            this.k = true;
            cancelTimerCallback.invoke();
            LIZLLL();
            Task.callInBackground(new Callable() { // from class: X.03uv
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1037403ur.LIZJ(null);
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        InterfaceC1107740ep7 interfaceC1107740ep74 = this.u;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(LJIIJ());
        C1107600eot c1107600eot7 = this.c;
        if (c1107600eot7 != null) {
            strLJI = c1107600eot7.LJI();
        } else {
            strLJI = null;
        }
        sb8.append(strLJI);
        interfaceC1107740ep74.putLong(StringBuilderCache.release(sb8), 0L);
        InterfaceC1107740ep7 interfaceC1107740ep75 = this.u;
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(this.v);
        C1107600eot c1107600eot8 = this.c;
        if (c1107600eot8 != null) {
            strLJI5 = c1107600eot8.LJI();
        }
        sb9.append(strLJI5);
        interfaceC1107740ep75.putLong(StringBuilderCache.release(sb9), 0L);
        this.k = false;
        LIZLLL();
        CampaignLogger.INSTANCE.i("CoinChecker", "setCloseStatus, reopen pendant");
    }

    public CoinChecker(LifecycleOwner lifecycleOwner, CoinPendantManager checkCallback, CoinEntryType entryType, String type) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(checkCallback, "checkCallback");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = checkCallback;
        this.b = entryType;
        this.r = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.f13760t = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(934));
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107740ep7.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107740ep7.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        InterfaceC1107740ep7 interfaceC1107740ep7 = (InterfaceC1107740ep7) (obj instanceof InterfaceC1107740ep7 ? obj : null);
        Intrinsics.checkNotNull(interfaceC1107740ep7);
        this.u = interfaceC1107740ep7.LIZ("CoinManager");
        this.v = "close_count";
        this.w = "edge_state";
        this.x = "";
        this.y = "";
        this.z = "";
        lifecycleOwner.getLifecycle().addObserver(this);
        if (this.f13759m == null) {
            this.f13759m = new AObjectS163S0100000_25(this, 26);
        }
        AObjectS163S0100000_25 aObjectS163S0100000_25 = this.f13759m;
        if (aObjectS163S0100000_25 != null) {
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKI.class));
            if (obj2 == null) {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(C0UKI.class).getQualifiedName());
                campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) (obj2 instanceof C0UKI ? obj2 : null);
            if (interfaceC1103330ei0 != null) {
                interfaceC1103330ei0.LJIIL(lifecycleOwner, aObjectS163S0100000_25);
            }
        }
        if (this.n == null) {
            this.n = new AObjectS163S0100000_25(this, 27);
        }
        AObjectS163S0100000_25 aObjectS163S0100000_252 = this.n;
        if (aObjectS163S0100000_252 != null) {
            Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKH.class));
            if (obj3 == null) {
                CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("inject not found: ");
                sb3.append(Reflection.getOrCreateKotlinClass(C0UKH.class).getQualifiedName());
                campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb3));
            }
            InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) (obj3 instanceof C0UKH ? obj3 : null);
            if (interfaceC1103330ei02 != null) {
                interfaceC1103330ei02.LJIIL(lifecycleOwner, aObjectS163S0100000_252);
            }
        }
        if (this.p == null) {
            this.p = new AObjectS163S0100000_25(this, 28);
        }
        AObjectS163S0100000_25 aObjectS163S0100000_253 = this.p;
        if (aObjectS163S0100000_253 != null) {
            Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKJ.class));
            if (obj4 == null) {
                CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("inject not found: ");
                sb4.append(Reflection.getOrCreateKotlinClass(C0UKJ.class).getQualifiedName());
                campaignLogger4.e("CampaignServiceManager", StringBuilderCache.release(sb4));
            }
            InterfaceC1103330ei0 interfaceC1103330ei03 = (InterfaceC1103330ei0) (obj4 instanceof C0UKJ ? obj4 : null);
            if (interfaceC1103330ei03 != null) {
                interfaceC1103330ei03.LJIIL(lifecycleOwner, aObjectS163S0100000_253);
            }
        }
        if (this.q == null) {
            this.q = new AObjectS163S0100000_25(this, 29);
        }
        AObjectS163S0100000_25 aObjectS163S0100000_254 = this.q;
        if (aObjectS163S0100000_254 != null) {
            Object obj5 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKN.class));
            if (obj5 == null) {
                CampaignLogger campaignLogger5 = CampaignLogger.INSTANCE;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("inject not found: ");
                sb5.append(Reflection.getOrCreateKotlinClass(C0UKN.class).getQualifiedName());
                campaignLogger5.e("CampaignServiceManager", StringBuilderCache.release(sb5));
            }
            InterfaceC1103330ei0 interfaceC1103330ei04 = (InterfaceC1103330ei0) (obj5 instanceof C0UKN ? obj5 : null);
            if (interfaceC1103330ei04 != null) {
                interfaceC1103330ei04.LJIIL(lifecycleOwner, aObjectS163S0100000_254);
            }
        }
        try {
            if (this.o == null) {
                this.o = new AObjectS163S0100000_25(this, 30);
            }
            AObjectS163S0100000_25 aObjectS163S0100000_255 = this.o;
            if (aObjectS163S0100000_255 != null) {
                Object obj6 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKM.class));
                if (obj6 == null) {
                    CampaignLogger campaignLogger6 = CampaignLogger.INSTANCE;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("inject not found: ");
                    sb6.append(Reflection.getOrCreateKotlinClass(C0UKM.class).getQualifiedName());
                    campaignLogger6.e("CampaignServiceManager", StringBuilderCache.release(sb6));
                }
                C0UKM c0ukm = (C0UKM) (obj6 instanceof C0UKM ? obj6 : null);
                if (c0ukm != null) {
                    c0ukm.LJIIL(lifecycleOwner, aObjectS163S0100000_255);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.man.coi3", "<i", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger campaignLogger7 = CampaignLogger.INSTANCE;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("register e: ");
            sb7.append(e);
            campaignLogger7.e("CoinChecker", StringBuilderCache.release(sb7));
        }
    }
}
