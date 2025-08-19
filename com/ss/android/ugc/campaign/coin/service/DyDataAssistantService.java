package com.ss.android.ugc.campaign.coin.service;

import X.C04CE;
import X.C04CT;
import X.C1101980efp;
import X.C1102220egD;
import X.C1103400ei7;
import X.C1107930epQ;
import X.C1107940epR;
import X.C1127840fLX;
import X.C1136690fZo;
import X.C537801wT;
import X.C964640b6J;
import X.C976580bPZ;
import X.InterfaceC1030103tg;
import X.InterfaceC1102270egI;
import Y.ACallableS389S0100000_1;
import Y.AConsumerS112S0100000_25;
import Y.AFunctionS458S0100000_25;
import android.os.SystemClock;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.dylite_assistant.DyTriggerGuideType;
import com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService;
import com.ss.android.ugc.aweme.dylite_assistant.ablity.XTTLogIdInterceptor;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.pendant.CoinTempStateManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS16S0300100_25;
import kotlin.jvm.internal.ALambdaS34S0200100_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS52S1000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public final class DyDataAssistantService implements IDataAssistantService {
    public static volatile DyDataAssistantService LJFF;
    public final List<String> LIZ = new ArrayList();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(558));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS323S0000000_25.get$arr$(559));
    public long LIZLLL = 60;
    public long LJ;

    public static DyDataAssistantService LIZIZ() {
        if (LJFF == null) {
            synchronized (DyDataAssistantService.class) {
                if (LJFF == null) {
                    LJFF = new DyDataAssistantService();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final BehaviorSubject<C964640b6J> getCurrentLuckyBagGuideBehavior() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BehaviorSubject) value;
    }

    public static IDataAssistantService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDataAssistantService.class, false);
        if (serviceFromMap != null) {
            return (IDataAssistantService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final C964640b6J getCurrentLuckyBagGuideTime() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C964640b6J) ((BehaviorSubject) value).getValue();
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final void notifyShowGuideConf(CoinPendantConf coinPendantConf) {
        if (coinPendantConf == null) {
            return;
        }
        Task.callInBackground(new ACallableS389S0100000_1(coinPendantConf, 41));
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final boolean containsTriggerGuideType(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return ((ArrayList) this.LIZ).contains(str);
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final void notifyLuckyBagGuideTime(C964640b6J c964640b6J) {
        if (c964640b6J != null) {
            Object value = this.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((BehaviorSubject) value).onNext(c964640b6J);
        }
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final void notifyResponse(C1136690fZo c1136690fZo) {
        CoinPendantConf coinPendantConfLJFF;
        InterfaceC1030103tg interfaceC1030103tg;
        InterfaceC1030103tg interfaceC1030103tg2;
        InterfaceC1030103tg interfaceC1030103tg3;
        InterfaceC1030103tg interfaceC1030103tg4;
        InterfaceC1030103tg interfaceC1030103tg5;
        InterfaceC1030103tg interfaceC1030103tg6;
        if (c1136690fZo != null && (coinPendantConfLJFF = c1136690fZo.LJFF()) != null) {
            C1107930epQ.LIZIZ.updatePendant(coinPendantConfLJFF, "douyin_assistant");
            C04CE c04ce = C04CE.LIZIZ;
            Object objFindOwnerByPriority = c04ce.findOwnerByPriority(200000);
            if ((objFindOwnerByPriority instanceof InterfaceC1030103tg) && (interfaceC1030103tg6 = (InterfaceC1030103tg) objFindOwnerByPriority) != null) {
                interfaceC1030103tg6.LJII(coinPendantConfLJFF);
            }
            Object objFindOwnerByPriority2 = c04ce.findOwnerByPriority(199998);
            if ((objFindOwnerByPriority2 instanceof InterfaceC1030103tg) && (interfaceC1030103tg5 = (InterfaceC1030103tg) objFindOwnerByPriority2) != null) {
                interfaceC1030103tg5.LJII(coinPendantConfLJFF);
            }
            Object objFindOwnerByPriority3 = c04ce.findOwnerByPriority(1000);
            if ((objFindOwnerByPriority3 instanceof InterfaceC1030103tg) && (interfaceC1030103tg4 = (InterfaceC1030103tg) objFindOwnerByPriority3) != null) {
                interfaceC1030103tg4.LJII(coinPendantConfLJFF);
            }
            Object objFindOwnerByPriority4 = c04ce.findOwnerByPriority(175000);
            if ((objFindOwnerByPriority4 instanceof InterfaceC1030103tg) && (interfaceC1030103tg3 = (InterfaceC1030103tg) objFindOwnerByPriority4) != null) {
                interfaceC1030103tg3.LJII(coinPendantConfLJFF);
            }
            Object objFindOwnerByPriority5 = c04ce.findOwnerByPriority(9950000);
            if ((objFindOwnerByPriority5 instanceof InterfaceC1030103tg) && (interfaceC1030103tg2 = (InterfaceC1030103tg) objFindOwnerByPriority5) != null) {
                interfaceC1030103tg2.LJII(coinPendantConfLJFF);
            }
            Object objFindOwnerByPriority6 = c04ce.findOwnerByPriority(9940000);
            if ((objFindOwnerByPriority6 instanceof InterfaceC1030103tg) && (interfaceC1030103tg = (InterfaceC1030103tg) objFindOwnerByPriority6) != null) {
                interfaceC1030103tg.LJII(coinPendantConfLJFF);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final void updateTriggerGuideTypes(List<String> list) {
        boolean z;
        ((ArrayList) this.LIZ).clear();
        if (list != null) {
            ((ArrayList) this.LIZ).addAll(list);
        }
        if (list != null && list.contains(DyTriggerGuideType.WATCH_VIDEO_STOP.getType())) {
            z = true;
        } else {
            z = false;
        }
        Object obj = null;
        if (z) {
            if (!C1103400ei7.LIZ) {
                C1127840fLX.LIZJ(false);
                Object obj2 = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class));
                if (obj2 == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getService not found: ");
                    sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class).getQualifiedName());
                    C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
                }
                if (obj2 instanceof InterfaceC1102270egI) {
                    obj = obj2;
                }
                InterfaceC1102270egI interfaceC1102270egI = (InterfaceC1102270egI) obj;
                if (interfaceC1102270egI != null) {
                    C1103400ei7.LIZ = true;
                    interfaceC1102270egI.LIZ(C1103400ei7.LIZLLL);
                    return;
                }
                return;
            }
            return;
        }
        if (!C1103400ei7.LIZ) {
            return;
        }
        Object obj3 = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class));
        if (obj3 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getService not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb2));
        }
        if (obj3 instanceof InterfaceC1102270egI) {
            obj = obj3;
        }
        InterfaceC1102270egI interfaceC1102270egI2 = (InterfaceC1102270egI) obj;
        if (interfaceC1102270egI2 == null) {
            return;
        }
        C1103400ei7.LIZ = false;
        interfaceC1102270egI2.LJ(C1103400ei7.LIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final Disposable doRequest(Function1<? super C1136690fZo, Unit> onSuccess, Function1<? super String, Unit> onFailed, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        if (Intrinsics.areEqual(C04CT.LIZ, Boolean.TRUE)) {
            CampaignLogger.INSTANCE.i("DyDataAssistantService", "pendant need grey so not to guide");
            onFailed.invoke("pendant need grey");
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.LJ < this.LIZLLL * 1000) {
            CampaignLogger.INSTANCE.i("DyDataAssistantService", "time interval invalid");
            onFailed.invoke("invalid_interval_time");
            return null;
        }
        this.LJ = jElapsedRealtime;
        C976580bPZ c976580bPZ = (C976580bPZ) this.LIZJ.getValue();
        ALambdaS498S0200000_25 aLambdaS498S0200000_25 = new ALambdaS498S0200000_25(this, (DyDataAssistantService) onSuccess, (Function1<? super C1136690fZo, Unit>) 62);
        c976580bPZ.getClass();
        if (c976580bPZ.LIZ.get()) {
            ALog.i("DyAssistantNetHelper", "request is called, is requesting.");
        }
        Map<String, String> mapLIZJ = C537801wT.LIZJ(str);
        if (mapLIZJ != null) {
            str2 = (String) ((LinkedHashMap) mapLIZJ).get("trigger_guide_type");
        } else {
            str2 = null;
        }
        if (!C1107940epR.LIZIZ.containsTriggerGuideType(str2)) {
            ALog.i("DyAssistantNetHelper", "not match trigger type");
            onFailed.invoke("not match trigger type");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        XTTLogIdInterceptor.a = null;
        c976580bPZ.LIZ.set(true);
        return c976580bPZ.LIZIZ.pendantGuide(CoinTempStateManager.LIZ ? 1 : 0, mapLIZJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS458S0100000_25(new ALambdaS52S1000000_1(str2, 24), 18)).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS16S0300100_25(c976580bPZ, (C976580bPZ) aLambdaS498S0200000_25, (Function1<? super C1136690fZo, Unit>) onFailed, (Function1<? super String, Unit>) jCurrentTimeMillis, 0L), 139), new AConsumerS112S0100000_25((Function1) new ALambdaS34S0200100_25(c976580bPZ, (C976580bPZ) onFailed, (Function1<? super String, Unit>) jCurrentTimeMillis, 5L), 139));
    }
}
