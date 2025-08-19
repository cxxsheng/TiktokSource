package com.bytedance.ies.ugc.aweme.commercialize.splash.core;

import X.C03HC;
import X.C1238570iE8;
import X.C1279030jHO;
import X.C143400Zx;
import X.C18NE;
import X.C18NF;
import X.C18SD;
import X.C18T0;
import X.C18TJ;
import X.C18UD;
import X.C18UK;
import X.C18VD;
import X.C18VH;
import X.C18VK;
import X.C18VL;
import X.C18VN;
import X.C18VO;
import X.C18WK;
import X.C18WQ;
import X.C18WZ;
import X.C18XK;
import X.C19812012Wt;
import X.C21331018Sz;
import X.C21336118Uy;
import X.C21338918Wa;
import X.C21339218Wd;
import X.C21340718Ws;
import X.C21340918Wu;
import X.C21341018Wv;
import X.C21343218Xr;
import X.C777590UVm;
import X.InterfaceC21335718Uu;
import X.InterfaceC21376618eP;
import Y.ACallableS137S0200000_44;
import Y.ACallableS219S0000000_19;
import Y.ARunnableS380S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.DependProvider;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashLifecycleDelegate;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataManagerSelector;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdDowngradeController;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdRealtimeHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeManager;
import com.ss.android.downloadad.api.AdDownloadCompletedEventHandler;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogRawAdInterceptorServiceImpl;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SplashService implements ISplashServiceV2 {
    public static volatile SplashService LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(50));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(49));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(316));

    public static SplashService LJJIFFI() {
        if (LIZLLL == null) {
            synchronized (SplashService.class) {
                if (LIZLLL == null) {
                    LIZLLL = new SplashService();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LJIIIZ() {
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final boolean LJIIJ() {
        return SplashAdRealtimeHelper.LIZIZ(false);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LJIL() {
        SplashAdInterceptorManager.LIZ(20019, 20019, "mini_app_ad_jump");
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LJIIL() {
        Map<String, C18T0> map = SplashAdInterceptorManager.LIZ;
        SplashAdInterceptorManager.LIZ.remove("dyyap");
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final C18UD LJIJJ() {
        C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
        C18WQ c18wq = C777590UVm.LIZ.LIZ;
        Intrinsics.checkNotNullExpressionValue(c18wq, "getsAdManager(...)");
        return c18wq;
    }

    public final SplashStateMachine LJJII() {
        return (SplashStateMachine) this.LIZ.getValue();
    }

    public static ISplashServiceV2 LJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISplashServiceV2.class, false);
        if (serviceFromMap != null) {
            return (ISplashServiceV2) serviceFromMap;
        }
        return LJJIFFI();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LJIJJLI() {
        Map<String, C18T0> map = SplashAdInterceptorManager.LIZ;
        Map<String, C18T0> map2 = SplashAdInterceptorManager.LIZ;
        if (!map2.containsKey("dyyap")) {
            map2.put("dyyap", new C21331018Sz("dyyap", 20006, -1, "dyyap"));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final boolean LJJ() {
        Lazy lazy = SplashAdDowngradeController.LIZ;
        if (!C18SD.LIZIZ() && !C18SD.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LJIJI() {
        SplashAdLogger.COMMON.i("SplashService", "doSplashRequest");
        C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
        SplashSDKManager splashSDKManager = C777590UVm.LIZ;
        AppContextManager.INSTANCE.getApplicationContext();
        splashSDKManager.getClass();
        C18VN.LIZLLL.getClass();
        C18WZ.LIZIZ().submit(new ARunnableS380S0100000_44(null, 92));
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LIZ() {
        C21336118Uy c21336118Uy = LJJII().LIZIZ;
        if (c21336118Uy.LIZJ() instanceof C18VD) {
            Object objLIZJ = c21336118Uy.LIZJ();
            if (objLIZJ != null) {
                C18VD c18vd = (C18VD) objLIZJ;
                if (c18vd != null) {
                    c18vd.LIZ();
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IInsertState");
        }
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCurrentState: current: ");
        sb.append(c21336118Uy.LIZJ().LJII());
        sb.append(" not: ");
        sb.append(Reflection.getOrCreateKotlinClass(C18VD.class).getSimpleName());
        splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LIZJ() {
        C21336118Uy c21336118Uy = LJJII().LIZIZ;
        c21336118Uy.getClass();
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        splashAdLogger.i("SSM:StateController", "onNormalSplashActivityRenderFinish");
        if (c21336118Uy.LIZJ() instanceof C18VK) {
            Object objLIZJ = c21336118Uy.LIZJ();
            if (objLIZJ != null) {
                C18VK c18vk = (C18VK) objLIZJ;
                if (c18vk != null) {
                    c18vk.LIZJ();
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IShowState");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCurrentState: current: ");
        sb.append(c21336118Uy.LIZJ().LJII());
        sb.append(" not: ");
        sb.append(Reflection.getOrCreateKotlinClass(C18VK.class).getSimpleName());
        splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LJFF() {
        C21336118Uy c21336118Uy = LJJII().LIZIZ;
        if (c21336118Uy.LIZJ() instanceof C18VK) {
            Object objLIZJ = c21336118Uy.LIZJ();
            if (objLIZJ != null) {
                C18VK c18vk = (C18VK) objLIZJ;
                if (c18vk != null) {
                    c18vk.LJFF();
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IShowState");
        }
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCurrentState: current: ");
        sb.append(c21336118Uy.LIZJ().LJII());
        sb.append(" not: ");
        sb.append(Reflection.getOrCreateKotlinClass(C18VK.class).getSimpleName());
        splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final InterfaceC21376618eP LJIILL() {
        InterfaceC21376618eP interfaceC21376618eP;
        InterfaceC21376618eP interfaceC21376618eP2;
        InterfaceC21376618eP interfaceC21376618eP3;
        Reference reference = (Reference) ((ConcurrentHashMap) this.LIZJ.getValue()).get(0);
        if (reference != null && (interfaceC21376618eP3 = (InterfaceC21376618eP) reference.get()) != null && interfaceC21376618eP3.LJIJJLI()) {
            return interfaceC21376618eP3;
        }
        Reference reference2 = (Reference) ((ConcurrentHashMap) this.LIZJ.getValue()).get(2);
        if (reference2 != null && (interfaceC21376618eP2 = (InterfaceC21376618eP) reference2.get()) != null && interfaceC21376618eP2.LJIJJLI()) {
            return interfaceC21376618eP2;
        }
        Reference reference3 = (Reference) ((ConcurrentHashMap) this.LIZJ.getValue()).get(1);
        if (reference3 != null && (interfaceC21376618eP = (InterfaceC21376618eP) reference3.get()) != null && interfaceC21376618eP.LJIJJLI()) {
            return interfaceC21376618eP;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v75, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void onAppEnterBackground() {
        CallScope callScope = new CallScope();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (SplashAdInterceptorManager.LJIIIZ(false)) {
                C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
                C777590UVm.LIZ.LIZIZ = false;
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        C21336118Uy c21336118Uy = LJJII().LIZIZ;
        c21336118Uy.getClass();
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        splashAdLogger.i("SSM:StateController", "onAppEnterBackground");
        boolean z = C143400Zx.LIZ;
        if (z) {
            if (c21336118Uy.LIZJ() instanceof C18VH) {
                Object objLIZJ = c21336118Uy.LIZJ();
                if (objLIZJ != null) {
                    C18VH c18vh = (C18VH) objLIZJ;
                    if (c18vh != null) {
                        c18vh.onAppEnterBackground();
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IPickState");
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkCurrentState: current: ");
                sb.append(c21336118Uy.LIZJ().LJII());
                sb.append(" not: ");
                sb.append(Reflection.getOrCreateKotlinClass(C18VH.class).getSimpleName());
                splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb));
            }
            if (c21336118Uy.LIZJ() instanceof C18VK) {
                Object objLIZJ2 = c21336118Uy.LIZJ();
                if (objLIZJ2 != null) {
                    C18VK c18vk = (C18VK) objLIZJ2;
                    if (c18vk != null) {
                        c18vk.onAppEnterBackground();
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IShowState");
                }
            } else {
                splashAdLogger.d("SSM:StateController", "checkCurrentState: current: " + c21336118Uy.LIZJ().LJII() + " not: " + Reflection.getOrCreateKotlinClass(C18VK.class).getSimpleName());
            }
            if (c21336118Uy.LIZJ() instanceof C18VD) {
                Object objLIZJ3 = c21336118Uy.LIZJ();
                if (objLIZJ3 != null) {
                    C18VD c18vd = (C18VD) objLIZJ3;
                    if (c18vd != null) {
                        c18vd.onAppEnterBackground();
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IInsertState");
                }
            } else {
                splashAdLogger.d("SSM:StateController", "checkCurrentState: current: " + c21336118Uy.LIZJ().LJII() + " not: " + Reflection.getOrCreateKotlinClass(C18VD.class).getSimpleName());
            }
        }
        if (c21336118Uy.LIZJ() instanceof C18VO) {
            Object objLIZJ4 = c21336118Uy.LIZJ();
            if (objLIZJ4 != null) {
                C18VO c18vo = (C18VO) objLIZJ4;
                if (c18vo != null) {
                    c18vo.onAppEnterBackground();
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IEndState");
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkCurrentState: current: ");
            sb2.append(c21336118Uy.LIZJ().LJII());
            sb2.append(" not: ");
            sb2.append(Reflection.getOrCreateKotlinClass(C18VO.class).getSimpleName());
            splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb2));
        }
        if (!z) {
            if (c21336118Uy.LIZJ() instanceof C18VH) {
                Object objLIZJ5 = c21336118Uy.LIZJ();
                if (objLIZJ5 != null) {
                    C18VH c18vh2 = (C18VH) objLIZJ5;
                    if (c18vh2 != null) {
                        c18vh2.onAppEnterBackground();
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IPickState");
                }
            } else {
                splashAdLogger.d("SSM:StateController", "checkCurrentState: current: " + c21336118Uy.LIZJ().LJII() + " not: " + Reflection.getOrCreateKotlinClass(C18VH.class).getSimpleName());
            }
            if (c21336118Uy.LIZJ() instanceof C18VK) {
                Object objLIZJ6 = c21336118Uy.LIZJ();
                if (objLIZJ6 != null) {
                    C18VK c18vk2 = (C18VK) objLIZJ6;
                    if (c18vk2 != null) {
                        c18vk2.onAppEnterBackground();
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IShowState");
                }
            } else {
                splashAdLogger.d("SSM:StateController", "checkCurrentState: current: " + c21336118Uy.LIZJ().LJII() + " not: " + Reflection.getOrCreateKotlinClass(C18VK.class).getSimpleName());
            }
        }
        C1279030jHO c1279030jHO2 = SplashSDKManager.LIZJ;
        C777590UVm.LIZ.getClass();
        C18WQ c18wq = C18VN.LIZ;
        C21338918Wa.LIZIZ(applicationContext, null);
        C18WQ c18wq2 = C18VN.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(c18wq2, "getSplashAdLifecycleHandler(...)");
        c18wq2.LJIILIIL();
        C18TJ.LJ = false;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LJIIZILJ(int i) {
        ((ConcurrentHashMap) this.LIZJ.getValue()).remove(Integer.valueOf(i));
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void onActivityPause(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJJII().getClass();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LJIIJJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
        C777590UVm.LIZ.getClass();
        C18WQ c18wq = C18VN.LIZ;
        C21338918Wa.LIZIZ(context, null);
        C18WQ c18wq2 = C18VN.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(c18wq2, "getSplashAdLifecycleHandler(...)");
        c18wq2.getClass();
        C18WK.LJIIIIZZ = 0L;
        c18wq2.LIZ = null;
        C18NE.LIZIZ(4);
        C18NF.LIZJ();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LJIILLIIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Task.call(new ACallableS219S0000000_19(context, 10), Task.BACKGROUND_EXECUTOR);
        LJJII().LIZIZ.getClass();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LJI(String finishType) {
        Intrinsics.checkNotNullParameter(finishType, "finishType");
        SplashStateMachine splashStateMachineLJJII = LJJII();
        splashStateMachineLJJII.getClass();
        C21336118Uy c21336118Uy = splashStateMachineLJJII.LIZIZ;
        c21336118Uy.getClass();
        if (c21336118Uy.LIZJ() instanceof C18VK) {
            Object objLIZJ = c21336118Uy.LIZJ();
            if (objLIZJ != null) {
                C18VK c18vk = (C18VK) objLIZJ;
                if (c18vk != null) {
                    c18vk.LJI(finishType);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IShowState");
        }
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCurrentState: current: ");
        sb.append(c21336118Uy.LIZJ().LJII());
        sb.append(" not: ");
        sb.append(Reflection.getOrCreateKotlinClass(C18VK.class).getSimpleName());
        splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LIZIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DependProvider dependProvider = LJJII().LIZJ;
        dependProvider.LIZJ = null;
        dependProvider.LIZ = null;
        dependProvider.LIZIZ = null;
        SplashLifecycleDelegate splashLifecycleDelegate = (SplashLifecycleDelegate) this.LIZIZ.getValue();
        splashLifecycleDelegate.getClass();
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        SplashPublicLifecycleVM splashPublicLifecycleVMLIZ = C03HC.LIZ();
        splashPublicLifecycleVMLIZ.LIZ.LIZ();
        splashPublicLifecycleVMLIZ.LIZIZ.LIZ();
        splashPublicLifecycleVMLIZ.LIZJ.LIZ();
        splashPublicLifecycleVMLIZ.LIZ.setValue(null);
        splashPublicLifecycleVMLIZ.LIZIZ.setValue(null);
        splashPublicLifecycleVMLIZ.LIZJ.setValue(null);
        Task.call(new Callable() { // from class: X.11az
            @Override // java.util.concurrent.Callable
            public final Object call() {
                TTDownloader tTDownloader;
                AdDownloadCompletedEventHandler adDownloadCompletedEventHandler;
                IAdAppDownloadService iAdAppDownloadServiceLJIIL = AppDownloadServiceDelegate.LJIIL();
                if (iAdAppDownloadServiceLJIIL != null && (tTDownloader = iAdAppDownloadServiceLJIIL.getTTDownloader()) != null && (adDownloadCompletedEventHandler = tTDownloader.getAdDownloadCompletedEventHandler()) != null) {
                    adDownloadCompletedEventHandler.checkEventStatus(2);
                    return null;
                }
                return null;
            }
        }, ThreadPoolHelper.getSerialExecutor());
        SplashAdDataManagerSelector.LIZ.LJI();
        C18XK c18xk = splashLifecycleDelegate.LIZIZ;
        if (c18xk != null) {
            WsServiceManager.INSTANCE.getWsChannelBridgeService().unregisterDataReceiveListener((PsmIdentifier) splashLifecycleDelegate.LIZJ.getValue(), c18xk);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (splashLifecycleDelegate.LIZ != null) {
                AdLogRawAdInterceptorServiceImpl.LIZJ().LIZ(splashLifecycleDelegate.LIZ);
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        C18NE.LIZIZ(2);
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SplashStateMachine splashStateMachineLJJII = LJJII();
        splashStateMachineLJJII.getClass();
        splashStateMachineLJJII.LIZIZ(activity);
        C21336118Uy c21336118Uy = splashStateMachineLJJII.LIZIZ;
        c21336118Uy.getClass();
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        splashAdLogger.i("SSM:StateController", "onActivityCreate");
        if (c21336118Uy.LIZJ() instanceof C18VH) {
            Object objLIZJ = c21336118Uy.LIZJ();
            if (objLIZJ != null) {
                C18VH c18vh = (C18VH) objLIZJ;
                if (c18vh != null) {
                    c18vh.onActivityCreate();
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IPickState");
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkCurrentState: current: ");
            sb.append(c21336118Uy.LIZJ().LJII());
            sb.append(" not: ");
            sb.append(Reflection.getOrCreateKotlinClass(C18VH.class).getSimpleName());
            splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb));
        }
        SplashLifecycleDelegate splashLifecycleDelegate = (SplashLifecycleDelegate) this.LIZIZ.getValue();
        splashLifecycleDelegate.getClass();
        Task.call(new Callable() { // from class: X.11b1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                TTDownloader tTDownloader;
                AdDownloadCompletedEventHandler adDownloadCompletedEventHandler;
                IAdAppDownloadService iAdAppDownloadServiceLJIIL = AppDownloadServiceDelegate.LJIIL();
                if (iAdAppDownloadServiceLJIIL != null && (tTDownloader = iAdAppDownloadServiceLJIIL.getTTDownloader()) != null && (adDownloadCompletedEventHandler = tTDownloader.getAdDownloadCompletedEventHandler()) != null) {
                    adDownloadCompletedEventHandler.checkEventStatus(1);
                }
                if (C19572211b3.LIZJ == null) {
                    synchronized (C19572211b3.class) {
                        if (C19572211b3.LIZJ == null) {
                            C19572211b3.LIZJ = new C19572211b3();
                        }
                    }
                    return null;
                }
                return null;
            }
        }, ThreadPoolHelper.getSerialExecutor());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            splashLifecycleDelegate.LIZ = new C19812012Wt();
            AdLogRawAdInterceptorServiceImpl.LIZJ().LIZIZ(splashLifecycleDelegate.LIZ);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LJII(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C21336118Uy c21336118Uy = LJJII().LIZIZ;
        if (c21336118Uy.LIZJ() instanceof C18VH) {
            Object objLIZJ = c21336118Uy.LIZJ();
            if (objLIZJ != null) {
                C18VH c18vh = (C18VH) objLIZJ;
                if (c18vh != null) {
                    c18vh.LIZIZ();
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IPickState");
            }
        } else {
            SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkCurrentState: current: ");
            sb.append(c21336118Uy.LIZJ().LJII());
            sb.append(" not: ");
            sb.append(Reflection.getOrCreateKotlinClass(C18VH.class).getSimpleName());
            splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb));
        }
        if (SplashAdRealtimeHelper.LIZJ()) {
            SplashAdLogger.COMMON.i("SplashAdRealtimeHelper", "onFragmentViewCreated onTimeOutStart");
            SplashAdRealtimeManager.LIZ.getValue().getClass();
            C21340918Wu.LIZ("onLaunchFirstView");
            C21339218Wd c21339218WdLIZ = C21341018Wv.LIZ();
            if (c21339218WdLIZ != null) {
                c21339218WdLIZ.LJI = C21340718Ws.LIZ();
            }
            SplashAdRealtimeManager.LJII();
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final boolean LJIILJJIL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FragmentActivity fragmentActivity = null;
        if (activity instanceof FragmentActivity) {
            fragmentActivity = activity;
        }
        if (fragmentActivity != null && !C1238570iE8.LIZ(fragmentActivity.getIntent())) {
            SplashAdInterceptorManager.LIZ(1000, 6, "filter_launcher");
        }
        SplashStateMachine splashStateMachineLJJII = LJJII();
        splashStateMachineLJJII.getClass();
        splashStateMachineLJJII.LIZIZ(activity);
        C21336118Uy c21336118Uy = splashStateMachineLJJII.LIZIZ;
        c21336118Uy.getClass();
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        splashAdLogger.i("SSM:StateController", "onBeforeSuperCreate");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (c21336118Uy.LIZJ() instanceof C18VL) {
            Object objLIZJ = c21336118Uy.LIZJ();
            if (objLIZJ != null) {
                C18VL c18vl = (C18VL) objLIZJ;
                if (c18vl != null) {
                    c18vl.LJ(activity);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IIdleState");
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkCurrentState: current: ");
            sb.append(c21336118Uy.LIZJ().LJII());
            sb.append(" not: ");
            sb.append(Reflection.getOrCreateKotlinClass(C18VL.class).getSimpleName());
            splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb));
        }
        C18UK c18uk = splashStateMachineLJJII.LIZ.LIZIZ;
        if (c18uk.LJFF || c18uk.LJIIJJI) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void onActivityResume(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SplashStateMachine splashStateMachineLJJII = LJJII();
        splashStateMachineLJJII.getClass();
        splashStateMachineLJJII.LIZIZ(activity);
        C21336118Uy c21336118Uy = splashStateMachineLJJII.LIZIZ;
        c21336118Uy.getClass();
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        splashAdLogger.i("SSM:StateController", "onActivityResume");
        if (c21336118Uy.LIZJ() instanceof C18VH) {
            Object objLIZJ = c21336118Uy.LIZJ();
            if (objLIZJ != null) {
                C18VH c18vh = (C18VH) objLIZJ;
                if (c18vh != null) {
                    c18vh.onActivityResume(activity);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IPickState");
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkCurrentState: current: ");
            sb.append(c21336118Uy.LIZJ().LJII());
            sb.append(" not: ");
            sb.append(Reflection.getOrCreateKotlinClass(C18VH.class).getSimpleName());
            splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb));
        }
        if (c21336118Uy.LIZJ() instanceof C18VD) {
            Object objLIZJ2 = c21336118Uy.LIZJ();
            if (objLIZJ2 != null) {
                C18VD c18vd = (C18VD) objLIZJ2;
                if (c18vd != null) {
                    c18vd.onActivityResume(activity);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IInsertState");
            }
        } else {
            splashAdLogger.d("SSM:StateController", "checkCurrentState: current: " + c21336118Uy.LIZJ().LJII() + " not: " + Reflection.getOrCreateKotlinClass(C18VD.class).getSimpleName());
        }
        SplashLifecycleDelegate splashLifecycleDelegate = (SplashLifecycleDelegate) this.LIZIZ.getValue();
        splashLifecycleDelegate.getClass();
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Task.callInBackground(new ACallableS137S0200000_44(splashLifecycleDelegate, applicationContext, 4));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            splashLifecycleDelegate.LIZ = new C19812012Wt();
            AdLogRawAdInterceptorServiceImpl.LIZJ().LIZIZ(splashLifecycleDelegate.LIZ);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LJIJ(InterfaceC21376618eP component, int i) {
        Intrinsics.checkNotNullParameter(component, "component");
        ((ConcurrentHashMap) this.LIZJ.getValue()).put(Integer.valueOf(i), new WeakReference(component));
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void onWindowFocusChanged(Activity activity, boolean z) {
        if (SplashAdRealtimeHelper.LIZLLL) {
            if (SplashAdRealtimeHelper.LIZJ() && activity != null && !(activity instanceof AppMonitor.IHomeActivity) && z) {
                SplashAdLogger.COMMON.i("SplashAdRealtimeHelper", "冷启动非MainActivity场景，兜底，onWindowFocusChanged onTimeOutStart");
                SplashAdRealtimeManager.LJII();
            }
            SplashAdRealtimeHelper.LIZLLL = false;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final boolean LIZLLL(Aweme aweme, View rootView, IFeedViewHolder iFeedViewHolder) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (!(iFeedViewHolder instanceof IFeedViewHolder)) {
            iFeedViewHolder = null;
        }
        if (iFeedViewHolder == null) {
            return false;
        }
        SplashStateMachine splashStateMachineLJJII = LJJII();
        splashStateMachineLJJII.getClass();
        C21336118Uy c21336118Uy = splashStateMachineLJJII.LIZIZ;
        c21336118Uy.getClass();
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        splashAdLogger.i("SSM:StateController", "onViewHolderBind");
        if (c21336118Uy.LIZJ() instanceof C18VD) {
            Object objLIZJ = c21336118Uy.LIZJ();
            if (objLIZJ != null) {
                C18VD c18vd = (C18VD) objLIZJ;
                if (c18vd != null) {
                    c18vd.LIZLLL(aweme, rootView, iFeedViewHolder);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IInsertState");
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkCurrentState: current: ");
            sb.append(c21336118Uy.LIZJ().LJII());
            sb.append(" not: ");
            sb.append(Reflection.getOrCreateKotlinClass(C18VD.class).getSimpleName());
            splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb));
        }
        if (LJJII().LIZIZ.LIZJ().LJII() != SplashStateMachine.SplashState.SHOW) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final boolean LJIIIIZZ(View rootView, Fragment feedItemFragment, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        SplashStateMachine splashStateMachineLJJII = LJJII();
        splashStateMachineLJJII.getClass();
        C21336118Uy c21336118Uy = splashStateMachineLJJII.LIZIZ;
        c21336118Uy.getClass();
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        splashAdLogger.i("SSM:StateController", "onViewHolderSelect");
        if (c21336118Uy.LIZJ() instanceof C18VD) {
            Object objLIZJ = c21336118Uy.LIZJ();
            if (objLIZJ != null) {
                C18VD c18vd = (C18VD) objLIZJ;
                if (c18vd != null) {
                    c18vd.LJIIIIZZ(rootView, feedItemFragment, aweme);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IInsertState");
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkCurrentState: current: ");
            sb.append(c21336118Uy.LIZJ().LJII());
            sb.append(" not: ");
            sb.append(Reflection.getOrCreateKotlinClass(C18VD.class).getSimpleName());
            splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb));
        }
        if (LJJII().LIZIZ.LIZJ().LJII() == SplashStateMachine.SplashState.SHOW) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2
    public final void LJIILIIL(Activity activity, boolean z, boolean z2) throws JSONException {
        InterfaceC21335718Uu interfaceC21335718Uu;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
        C777590UVm.LIZ.getClass();
        C18WQ c18wq = C18VN.LIZ;
        C21338918Wa.LIZIZ(applicationContext, null);
        C18WQ c18wq2 = C18VN.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(c18wq2, "getSplashAdLifecycleHandler(...)");
        c18wq2.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C18WZ.LJFF = true;
        WeakReference<InterfaceC21335718Uu> weakReference = c18wq2.LIZ;
        if (weakReference != null && (interfaceC21335718Uu = weakReference.get()) != null) {
            interfaceC21335718Uu.onAppForeground();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
            C21343218Xr.LIZJ().LJFF("service_onapp_foreground", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.spl6", "oappfor3", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (z2) {
            SplashStateMachine splashStateMachineLJJII = LJJII();
            splashStateMachineLJJII.getClass();
            C21336118Uy c21336118Uy = splashStateMachineLJJII.LIZIZ;
            c21336118Uy.getClass();
            if (c21336118Uy.LIZJ() instanceof C18VL) {
                Object objLIZJ = c21336118Uy.LIZJ();
                if (objLIZJ != null) {
                    C18VL c18vl = (C18VL) objLIZJ;
                    if (c18vl != null) {
                        c18vl.onAppEnterForeground(activity);
                        return;
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IIdleState");
                }
            } else {
                SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkCurrentState: current: ");
                sb.append(c21336118Uy.LIZJ().LJII());
                sb.append(" not: ");
                sb.append(Reflection.getOrCreateKotlinClass(C18VL.class).getSimpleName());
                splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb));
            }
            SplashAdLogger splashAdLogger2 = SplashAdLogger.STATE;
            splashAdLogger2.w("SSM:StateController", "onAppEnterForeground: waring state:" + c21336118Uy.LIZJ().LJII());
            if (c21336118Uy.LIZJ() instanceof C18VO) {
                Object objLIZJ2 = c21336118Uy.LIZJ();
                if (objLIZJ2 != null) {
                    C18VO c18vo = (C18VO) objLIZJ2;
                    if (c18vo == null) {
                        return;
                    }
                    c18vo.onAppEnterForeground();
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IEndState");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkCurrentState: current: ");
            sb2.append(c21336118Uy.LIZJ().LJII());
            sb2.append(" not: ");
            sb2.append(Reflection.getOrCreateKotlinClass(C18VO.class).getSimpleName());
            splashAdLogger2.d("SSM:StateController", StringBuilderCache.release(sb2));
        }
    }
}
