package com.ss.android.ugc.aweme.payment.perf.lynx;

import X.C0UJS;
import X.C1141100fgv;
import X.C1694570u5c;
import X.C1694670u5m;
import X.C1694680u5n;
import X.InterfaceC1694710u5q;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.model.LynxViewBuilderParamsKt;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.payment.experiment.LynxViewPreloadExperiment;
import com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS300S0300000_26;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes28.dex */
public final class LynxViewPreloadManager {
    public static final LynxViewPreloadManager LIZ = new LynxViewPreloadManager();
    public static final TransmitHandler LIZIZ;
    public static final LRUCache<String, C1694680u5n> LIZJ;
    public static final ConcurrentHashSet<String> LIZLLL;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LynxViewPreloadManager_<clinit>_mHandler");
        LIZIZ = transmitHandler;
        LIZJ = new LRUCache<>(5);
        LIZLLL = new ConcurrentHashSet<>();
    }

    public static Object LIZ(Observable observable, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new ALambdaS888S0100000_4(observable.subscribe(new AConsumerS106S0100000_19((Function1) new LynxViewPreloadManager$await$2$disposable$1(cancellableContinuationImpl), 180), new AConsumerS106S0100000_19((Function1) new LynxViewPreloadManager$await$2$disposable$2(cancellableContinuationImpl), 180)), 623));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void LIZIZ(String str, C1694680u5n c1694680u5n) {
        synchronized (this) {
            LRUCache<String, C1694680u5n> lRUCache = LIZJ;
            if (lRUCache.map().size() == 5) {
                Map.Entry<String, C1694680u5n> next = lRUCache.map().entrySet().iterator().next();
                lRUCache.LIZLLL(next.getKey());
                AnnieXLynxView annieXLynxView = next.getValue().LIZ;
                if (annieXLynxView != null) {
                    annieXLynxView.destroy();
                }
                next.getValue().LIZ = null;
            }
            lRUCache.LIZJ(str, c1694680u5n);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077 A[Catch: Exception -> 0x009b, TryCatch #0 {Exception -> 0x009b, blocks: (B:26:0x006a, B:27:0x006d, B:29:0x0077, B:31:0x007c, B:32:0x0083, B:15:0x0035, B:17:0x0043, B:19:0x0046, B:21:0x004c, B:23:0x0052), top: B:37:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c A[Catch: Exception -> 0x009b, TryCatch #0 {Exception -> 0x009b, blocks: (B:26:0x006a, B:27:0x006d, B:29:0x0077, B:31:0x007c, B:32:0x0083, B:15:0x0035, B:17:0x0043, B:19:0x0046, B:21:0x004c, B:23:0x0052), top: B:37:0x001b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(android.content.Context r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadManager$initAnnieEnv$1
            if (r0 == 0) goto L24
            r5 = r8
            com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadManager$initAnnieEnv$1 r5 = (com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadManager$initAnnieEnv$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L24
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L32
            if (r0 != r3) goto L2a
            java.lang.Object r7 = r5.L$0
            android.content.Context r7 = (android.content.Context) r7
            goto L6a
        L24:
            com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadManager$initAnnieEnv$1 r5 = new com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadManager$initAnnieEnv$1
            r5.<init>(r6, r8)
            goto L12
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L32:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.Class<com.bytedance.android.livesdkapi.jsb.IExternalBrowserService> r0 = com.bytedance.android.livesdkapi.jsb.IExternalBrowserService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)     // Catch: java.lang.Exception -> L9b
            com.bytedance.android.livesdkapi.jsb.IExternalBrowserService r2 = (com.bytedance.android.livesdkapi.jsb.IExternalBrowserService) r2     // Catch: java.lang.Exception -> L9b
            com.ss.android.ugc.aweme.live.ILiveOuterService r1 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()     // Catch: java.lang.Exception -> L9b
            if (r1 != 0) goto L46
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L9b
            return r0
        L46:
            boolean r0 = r1.LIZIZ()     // Catch: java.lang.Exception -> L9b
            if (r0 == 0) goto L52
            boolean r0 = r1.LJLLLL()     // Catch: java.lang.Exception -> L9b
            if (r0 == 0) goto L75
        L52:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)     // Catch: java.lang.Exception -> L9b
            io.reactivex.subjects.BehaviorSubject r1 = r1.LLILLIZIL(r0)     // Catch: java.lang.Exception -> L9b
            java.lang.String r0 = "getLiveInitObservable(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L9b
            r5.L$0 = r7     // Catch: java.lang.Exception -> L9b
            r5.label = r3     // Catch: java.lang.Exception -> L9b
            java.lang.Object r0 = LIZ(r1, r5)     // Catch: java.lang.Exception -> L9b
            if (r0 != r4) goto L6d
            return r4
        L6a:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L9b
        L6d:
            java.lang.Class<com.bytedance.android.livesdkapi.jsb.IExternalBrowserService> r0 = com.bytedance.android.livesdkapi.jsb.IExternalBrowserService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)     // Catch: java.lang.Exception -> L9b
            com.bytedance.android.livesdkapi.jsb.IExternalBrowserService r2 = (com.bytedance.android.livesdkapi.jsb.IExternalBrowserService) r2     // Catch: java.lang.Exception -> L9b
        L75:
            if (r2 == 0) goto L7a
            r2.initAnnie()     // Catch: java.lang.Exception -> L9b
        L7a:
            if (r2 == 0) goto L83
            boolean r0 = r2.initAnnieXCardLiveEnv()     // Catch: java.lang.Exception -> L9b
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)     // Catch: java.lang.Exception -> L9b
        L83:
            com.bytedance.android.annie.business.AnnieBusinessUtil r2 = com.bytedance.android.annie.business.AnnieBusinessUtil.INSTANCE     // Catch: java.lang.Exception -> L9b
            java.lang.String r0 = ""
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L9b
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L9b
            java.lang.String r0 = "card"
            r2.initBulletSDK(r7, r1, r0)     // Catch: java.lang.Exception -> L9b
            com.bytedance.android.anniex.assemble.AnnieX r0 = com.bytedance.android.anniex.assemble.AnnieX.INSTANCE     // Catch: java.lang.Exception -> L9b
            r0.ensureLynxInitialized(r7)     // Catch: java.lang.Exception -> L9b
            goto Lbc
        L9b:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pay.per1.ly.LynxViewPreloadManager"
            java.lang.String r2 = "initAnnieEnv"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "initAnnieEnv: crash "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LynxViewPreloadManager"
            com.ss.android.agilelogger.ALog.i(r0, r1)
        Lbc:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadManager.LJ(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static AnnieXLynxModel LIZLLL(Uri uri, String str, String str2) {
        return new AnnieXLynxModelBuilder(str2, new LinkedHashMap(), LynxViewBuilderParamsKt.parseUri(new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), uri), false).build(uri, true, null, null, str);
    }

    public static void LIZJ(AnnieXLynxModel annieXLynxModel, AnnieXLynxView annieXLynxView, FeedPaymentAnnieXCardPresenter feedPaymentAnnieXCardPresenter, LoadType loadType, String str, C1694670u5m c1694670u5m) {
        c1694670u5m.LIZIZ(annieXLynxView, str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        TemplateData globalProps = annieXLynxModel.getGlobalProps();
        if (globalProps != null) {
            globalProps.put("ce_open_time", Long.valueOf(jCurrentTimeMillis));
            annieXLynxView.updateGlobalProps(globalProps);
        }
        annieXLynxView.markOpenTime(annieXLynxModel, Long.valueOf(jCurrentTimeMillis));
        HashMap map = new HashMap();
        map.put("open_time", Long.valueOf(jCurrentTimeMillis));
        map.put("openTime", Long.valueOf(jCurrentTimeMillis));
        annieXLynxView.setExtraTiming(map);
        int i = C0UJS.LIZ[loadType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                annieXLynxView.reloadTemplate(annieXLynxModel, new ContextProviderFactory(), feedPaymentAnnieXCardPresenter);
            }
        } else {
            annieXLynxView.load(annieXLynxModel, new ContextProviderFactory(), feedPaymentAnnieXCardPresenter);
        }
        c1694670u5m.LIZ(annieXLynxView, str);
    }

    public static void LJFF(FragmentActivity fragmentActivity, String eventType, VideoItemParams videoItemParams, Aweme aweme, long j, C1694570u5c factory) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (!LynxViewPreloadExperiment.LIZ()) {
            ALog.i("LynxViewPreloadManager", "preload, disable, skip");
            return;
        }
        if (fragmentActivity == null) {
            ALog.i("LynxViewPreloadManager", "preload, activity is null, skip");
        } else if (factory.LIZLLL(aweme, videoItemParams, eventType)) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new LynxViewPreloadManager$preload$1(fragmentActivity, j, eventType, videoItemParams, aweme, null, factory, null), 3, null);
        } else {
            ALog.i("LynxViewPreloadManager", "preload, isMeetCondition false, skip");
        }
    }

    public static void LJI(Context context, String str, VideoItemParams videoItemParams, Aweme aweme, IAnnieXLifeCycle iAnnieXLifeCycle, InterfaceC1694710u5q interfaceC1694710u5q) {
        Object objCreateFailure;
        if (!LynxViewPreloadExperiment.LIZ()) {
            ALog.i("LynxViewPreloadManager", "preloadAnnieXLynxView, disable, skip");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(interfaceC1694710u5q.LIZIZ(aweme));
        sb.append('_');
        sb.append(context.hashCode());
        String strRelease = StringBuilderCache.release(sb);
        if (LIZJ.LIZIZ(strRelease) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preloadAnnieXLynxView, has cache ");
            sb2.append(strRelease);
            sb2.append(" annieXLynxView, skip");
            ALog.i("LynxViewPreloadManager", StringBuilderCache.release(sb2));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cs_");
            sb3.append(System.currentTimeMillis());
            sb3.append("_preload");
            String strRelease2 = StringBuilderCache.release(sb3);
            Uri uriLIZ = interfaceC1694710u5q.LIZ(context, str, videoItemParams, aweme, strRelease2);
            if (uriLIZ != null) {
                LynxViewPreloadManager lynxViewPreloadManager = LIZ;
                interfaceC1694710u5q.getBid();
                AnnieXLynxModel annieXLynxModelLIZLLL = LIZLLL(uriLIZ, str, "webcast");
                AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, context, annieXLynxModelLIZLLL);
                ALog.i("LynxViewPreloadManager", "annieXLynxViewPreload, preload start");
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS300S0300000_26(annieXLynxViewCreateLynxView, annieXLynxModelLIZLLL, iAnnieXLifeCycle, 15));
                lynxViewPreloadManager.LIZIZ(strRelease, new C1694680u5n(annieXLynxViewCreateLynxView, annieXLynxModelLIZLLL, uriLIZ, strRelease2, null));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("preloadAnnieXLynxView, create ");
                sb4.append(strRelease);
                sb4.append(" annieXLynxView success");
                ALog.i("LynxViewPreloadManager", StringBuilderCache.release(sb4));
                interfaceC1694710u5q.LIZJ();
                C1141100fgv.LIZIZ(0, System.currentTimeMillis() - jCurrentTimeMillis, true, "ent_bill_card", interfaceC1694710u5q.LIZIZ(aweme), "");
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("preloadAnnieXLynxView, load ");
                sb5.append(strRelease);
                sb5.append(" uri failed");
                ALog.i("LynxViewPreloadManager", StringBuilderCache.release(sb5));
                interfaceC1694710u5q.LIZJ();
                C1141100fgv.LIZIZ(-1, System.currentTimeMillis() - jCurrentTimeMillis, false, "ent_bill_card", interfaceC1694710u5q.LIZIZ(aweme), "load uri fail");
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.per1.ly.LynxViewPreloadManager", "preloadAnnieXLynxView", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("preloadAnnieXLynxView, create ");
            sb6.append(strRelease);
            sb6.append(" annieXLynxView failed");
            ALog.i("LynxViewPreloadManager", StringBuilderCache.release(sb6));
            interfaceC1694710u5q.LIZJ();
            String strLIZIZ = interfaceC1694710u5q.LIZIZ(aweme);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            C1141100fgv.LIZIZ(-1, jCurrentTimeMillis2, false, "ent_bill_card", strLIZIZ, message);
        }
    }
}
