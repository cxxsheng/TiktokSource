package com.ss.android.ugc.aweme.feed.resolution;

import X.C0ZTJ;
import X.C0ZVG;
import X.C902900ZNl;
import X.InterfaceC902890ZNk;
import X.InterfaceC912590ZkM;
import Y.AConsumerS109S0100000_22;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes16.dex */
public final class PreviewAutoResolution {
    public C0ZVG LIZ;
    public final TransmitHandler LIZIZ;
    public Observer<Integer> LIZJ;
    public Runnable LIZLLL;
    public Runnable LJ;
    public Disposable LJFF;
    public int LJI;

    public PreviewAutoResolution() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PreviewAutoResolution_<init>_mHandler");
        this.LIZIZ = transmitHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.util.Map] */
    public final void LIZJ() {
        IStrategyService iStrategyService;
        Double d;
        Double d2;
        ?? r0;
        InterfaceC912590ZkM featureManager;
        if (this.LIZ == null) {
            return;
        }
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        int iDoubleValue = 1;
        int iDoubleValue2 = 0;
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJIILL("player_stall_count", Integer.valueOf(((Number) iFeatureService.getFeatureManager().getFeature("player_stall_count", 0)).intValue() + 1), FeatureType.MONITOR);
        }
        if (this.LJFF == null && (iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class)) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LiveData factor = iStrategyService.getFactor("preview_long_loading_info", (String) linkedHashMap, false, false);
            if (factor != null && (r0 = (Map) factor.getValue()) != 0) {
                linkedHashMap = r0;
            }
            if (linkedHashMap.get("loading_inteval") != null && (linkedHashMap.get("loading_inteval") instanceof Double) && (d2 = (Double) linkedHashMap.get("loading_inteval")) != null) {
                iDoubleValue2 = (int) d2.doubleValue();
            }
            if (linkedHashMap.get("count_interval") != null && (linkedHashMap.get("count_interval") instanceof Double) && (d = (Double) linkedHashMap.get("count_interval")) != null) {
                iDoubleValue = (int) d.doubleValue();
            }
            if (iDoubleValue2 > 0 && iDoubleValue > this.LJI) {
                this.LJFF = Observable.timer(iDoubleValue2, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(iStrategyService, this, 85), 140));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Object, java.util.LinkedHashMap] */
    public final void LIZ(ILiveService iLiveService, C0ZVG c0zvg) {
        IFeatureService iFeatureServiceLIZ;
        InterfaceC912590ZkM featureManager;
        String currentResolution;
        ILivePlayerClient iLivePlayerClient;
        this.LIZ = c0zvg;
        if (iLiveService != null) {
            InterfaceC902890ZNk featureOuterService = iLiveService.getFeatureOuterService();
            if (featureOuterService != null && (iFeatureServiceLIZ = ((C902900ZNl) featureOuterService).LIZ()) != null && (featureManager = iFeatureServiceLIZ.getFeatureManager()) != null) {
                if (c0zvg == null || (iLivePlayerClient = c0zvg.c) == null || (currentResolution = iLivePlayerClient.getCurrentResolution()) == null) {
                    currentResolution = "";
                }
                featureManager.LJIILL("preview_current_resolution", currentResolution, FeatureType.DYNAMIC);
            }
            C0ZTJ strategyOuterService = iLiveService.getStrategyOuterService();
            if (strategyOuterService != null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? linkedHashMap = new LinkedHashMap();
                objectRef.element = linkedHashMap;
                objectRef.element = strategyOuterService.LJFF("preview_smooth_resolution", linkedHashMap, true, true);
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PreviewAutoResolution$onFirstFrame$1$1(objectRef, c0zvg, this, iLiveService, null), 2, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Object, java.util.LinkedHashMap] */
    public final void LIZIZ(C0ZTJ c0ztj, C0ZVG c0zvg) {
        InterfaceC912590ZkM featureManager;
        String currentResolution;
        ILivePlayerClient iLivePlayerClient;
        this.LIZ = c0zvg;
        if (c0ztj != null) {
            IFeatureService iFeatureServiceLIZJ = c0ztj.LIZJ();
            if (iFeatureServiceLIZJ != null && (featureManager = iFeatureServiceLIZJ.getFeatureManager()) != null) {
                if (c0zvg == null || (iLivePlayerClient = c0zvg.c) == null || (currentResolution = iLivePlayerClient.getCurrentResolution()) == null) {
                    currentResolution = "";
                }
                featureManager.LJIILL("preview_current_resolution", currentResolution, FeatureType.DYNAMIC);
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? linkedHashMap = new LinkedHashMap();
            objectRef.element = linkedHashMap;
            objectRef.element = c0ztj.LJFF("preview_smooth_resolution", linkedHashMap, true, true);
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PreviewAutoResolution$onFirstFrame$2$1(objectRef, c0zvg, this, c0ztj, null), 2, null);
        }
    }
}
