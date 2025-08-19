package com.minigame.merge.miniapp.livecast.core.caster;

import X.C0JA4;
import X.C0JA6;
import X.C483860IrV;
import X.C486620Ivx;
import X.C489510J1m;
import X.InterfaceC483870IrW;
import android.app.Activity;
import android.app.Application;
import android.graphics.Rect;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReasonEntity;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.minigame.merge.miniapp.livecast.core.LiveCastStatus;
import com.minigame.merge.miniapp.livecast.core.caster.MiniGameLiveCastWrapper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS473S0000000_11;
import kotlin.jvm.internal.ALambdaS163S0110000_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS632S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniGameLiveCastWrapper implements InterfaceC483870IrW {
    public final String LIZ;
    public final C0JA6 LIZIZ;
    public final C483860IrV LIZJ;
    public final String LIZLLL;
    public final Application LJ;
    public final int LJFF;
    public final int LJI;
    public final CopyOnWriteArrayList<C0JA4> LJII;
    public LiveCastStatus LJIIIIZZ;
    public final Object LJIIIZ;
    public Rect LJIIJ;
    public Throwable LJIIJJI;
    public BdpAppContext LJIIL;
    public final C489510J1m LJIILIIL;

    public final LiveCastStatus LIZJ() {
        LiveCastStatus liveCastStatus;
        synchronized (this.LJIIIZ) {
            liveCastStatus = this.LJIIIIZZ;
        }
        return liveCastStatus;
    }

    public final void LIZIZ() {
        BdpAppContext bdpAppContext = this.LJIIL;
        if (bdpAppContext != null) {
            bdpAppContext.removeLifeObserver(this.LJIILIIL);
            synchronized (this.LJIIIZ) {
                this.LJIIL = null;
            }
        }
    }

    public final void LIZ(Function1<? super C0JA4, Unit> function1) {
        Iterator<C0JA4> it = this.LJII.iterator();
        while (it.hasNext()) {
            C0JA4 it2 = it.next();
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            function1.invoke(it2);
        }
    }

    public final void LJ(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (Intrinsics.areEqual(appContext, this.LJIIL)) {
            return;
        }
        LIZIZ();
        appContext.addLifeObserver(this.LJIILIIL);
        synchronized (this.LJIIIZ) {
            this.LJIIL = appContext;
        }
    }

    public static boolean LIZLLL(BdpAppContext bdpAppContext) {
        C486620Ivx foreBackgroundManager = ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getForeBackgroundManager();
        if (!foreBackgroundManager.LIZJ && foreBackgroundManager.LIZIZ && !(!r3.getForeBackgroundManager().LIZIZ)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC483870IrW
    public final void onCastStopReceived(boolean z, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCastStopReceived from liveBiz success:");
        sb.append(z);
        sb.append(" extraParam:");
        String strOptString = null;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("live_cast_importance_key", objArr);
        if (jSONObject != null) {
            strOptString = jSONObject.optString("key_stop_reason");
        }
        LJI(false, strOptString).certain(new ALambdaS998S0100000_11(this, 41)).start();
    }

    public final Chain<Throwable> LJI(boolean z, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopScreencast currentStatus: ");
        sb.append(this.LJIIIIZZ.getValue());
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        synchronized (this.LJIIIZ) {
            if (this.LJIIIIZZ == LiveCastStatus.STOPPED) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cast is stopped current: ");
                sb2.append(this.LJIIIIZZ.getValue());
                BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb2));
                Chain.Companion companion = Chain.Companion;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("live cast has stopped current status:");
                sb3.append(this.LJIIIIZZ.getValue());
                return companion.simple(new IllegalStateException(StringBuilderCache.release(sb3)));
            }
            this.LJIIIIZZ = LiveCastStatus.STOPPING;
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.lock(this.LJIIIZ);
            chainCreate.runOnAsync();
            Chain chainJoin = chainCreate.map(new ALambdaS163S0110000_11(z, this, 7)).join(new ALambdaS230S1100000_11(this, str, 75));
            chainJoin.unlock(this.LJIIIZ);
            return chainJoin.certain(new ALambdaS998S0100000_11(this, 43));
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0J1m] */
    public MiniGameLiveCastWrapper(String appId, C0JA6 liveCaster, C483860IrV actionHandler) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(liveCaster, "liveCaster");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.LIZ = appId;
        this.LIZIZ = liveCaster;
        this.LIZJ = actionHandler;
        this.LIZLLL = "MiniGameLiveCastWrapper";
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        this.LJ = hostApplication;
        this.LJFF = UIUtils.getScreenWidth(hostApplication);
        this.LJI = UIUtils.getScreenHeightWithNavBar(hostApplication);
        this.LJII = new CopyOnWriteArrayList<>();
        this.LJIIIIZZ = LiveCastStatus.INIT;
        this.LJIIIZ = new Object();
        new Object() { // from class: X.0JA5
        };
        actionHandler.LJ = this;
        synchronized (liveCaster.LIZLLL) {
        }
        this.LJIILIIL = new ILifecycleObserver() { // from class: X.0J1m
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public final void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                int i = C098V.LIZ[event.ordinal()];
                if (i != 1) {
                    String schema = null;
                    if (i != 2 && i != 3) {
                        if (i != 4) {
                            String str = this.a.LIZLLL;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(" lifecycle stateChanged: ");
                            sb.append(event.name());
                            BdpLogger.i(str, StringBuilderCache.release(sb));
                            return;
                        }
                        MiniGameLiveCastWrapper miniGameLiveCastWrapper = this.a;
                        BdpAppContext bdpAppContext = miniGameLiveCastWrapper.LJIIL;
                        if (bdpAppContext == null) {
                            return;
                        }
                        ExitReasonEntity exitReason = ((ExitReasonService) bdpAppContext.getService(ExitReasonService.class)).getExitReason();
                        String str2 = miniGameLiveCastWrapper.LIZLLL;
                        Object[] objArr = new Object[1];
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("lifecycle stateChanged onAppDestroy exitReason: ");
                        sb2.append(exitReason.getExitReason());
                        sb2.append(" subExitReason:");
                        sb2.append(exitReason.getSubExitReason());
                        sb2.append(' ');
                        SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
                        if (schemeInfo != null) {
                            schema = schemeInfo.toSchema();
                        }
                        sb2.append(schema);
                        sb2.append(' ');
                        objArr[0] = StringBuilderCache.release(sb2);
                        BdpLogger.i(str2, objArr);
                        miniGameLiveCastWrapper.LJI(true, exitReason.getExitReason().getValue());
                        miniGameLiveCastWrapper.LIZIZ();
                        return;
                    }
                    String str3 = this.a.LIZLLL;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("lifecycle stateChanged onAppPause ");
                    sb3.append(SystemClock.elapsedRealtime());
                    BdpLogger.i(str3, StringBuilderCache.release(sb3));
                    MiniGameLiveCastWrapper miniGameLiveCastWrapper2 = this.a;
                    miniGameLiveCastWrapper2.getClass();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("pauseScreencast currentStatus: ");
                    sb4.append(miniGameLiveCastWrapper2.LJIIIIZZ.getValue());
                    sb4.append(" callback:");
                    sb4.append((Object) null);
                    BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb4));
                    synchronized (miniGameLiveCastWrapper2.LJIIIZ) {
                        if (miniGameLiveCastWrapper2.LJIIIIZZ != LiveCastStatus.CASTING) {
                            return;
                        }
                        Chain<Object> chainCreate = Chain.Companion.create();
                        chainCreate.lock(miniGameLiveCastWrapper2.LJIIIZ);
                        Chain chainCertain = chainCreate.join(new ALambdaS587S0200000_11(miniGameLiveCastWrapper2, (MiniGameLiveCastWrapper) null, (Function0<Unit>) 189)).certain(new ALambdaS998S0100000_11((Function0) null, (Function0<Unit>) 42));
                        chainCertain.unlock(miniGameLiveCastWrapper2.LJIIIZ);
                        chainCertain.start();
                        return;
                    }
                }
                BdpLogger.i(this.a.LIZLLL, "lifecycle stateChanged onAppResume");
                MiniGameLiveCastWrapper miniGameLiveCastWrapper3 = this.a;
                miniGameLiveCastWrapper3.getClass();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("resumeScreencast currentStatus: ");
                sb5.append(miniGameLiveCastWrapper3.LJIIIIZZ.getValue());
                BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb5));
                Chain<Object> chainCreate2 = Chain.Companion.create();
                chainCreate2.postOnLogic(300L);
                chainCreate2.lock(miniGameLiveCastWrapper3.LJIIIZ);
                Chain chainCertain2 = chainCreate2.join(new ALambdaS948S0100000_11(miniGameLiveCastWrapper3, 449)).certain(AFLambdaS473S0000000_11.get$arr$(16));
                chainCertain2.unlock(miniGameLiveCastWrapper3.LJIIIZ);
                chainCertain2.start();
            }
        };
    }

    public final Chain<Throwable> LJFF(BdpAppContext appContext, Rect liveCastRect, Rect cameraLittleWindowRect) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(liveCastRect, "liveCastRect");
        Intrinsics.checkNotNullParameter(cameraLittleWindowRect, "cameraLittleWindowRect");
        Throwable th = this.LJIIJJI;
        if (th != null) {
            return Chain.Companion.simple(th);
        }
        BdpLogger.i("live_cast_importance_key", "MiniGameLiveCastWrapper startScreencast");
        synchronized (this.LJIIIZ) {
            if (this.LJIIIIZZ.compareTo(LiveCastStatus.INIT) > 0) {
                Chain.Companion companion = Chain.Companion;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiniGameLiveCastWrapper appId:");
                sb.append(this.LIZ);
                sb.append(" has started current status:");
                sb.append(this.LJIIIIZZ.getValue());
                return companion.simple(new IllegalStateException(StringBuilderCache.release(sb)));
            }
            Activity currentActivity = appContext.getCurrentActivity();
            if (currentActivity == null) {
                return Chain.Companion.simple(new IllegalStateException("current activity is null"));
            }
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.lock(this.LJIIIZ);
            Chain<Throwable> chainCertain = chainCreate.join(new ALambdaS172S0400000_11(this, liveCastRect, appContext, cameraLittleWindowRect, 27)).join(new ALambdaS172S0400000_11(this, appContext, currentActivity, liveCastRect, 28)).certain(new ALambdaS632S0200000_11(this, appContext, 5));
            chainCertain.unlock(this.LJIIIZ);
            return chainCertain;
        }
    }
}
