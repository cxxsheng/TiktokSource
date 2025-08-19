package com.ss.android.ugc.aweme.pad_impl.performance;

import X.AbstractC786750Ums;
import X.C04SK;
import X.C087J;
import X.C20092213cj;
import X.C407390FrS;
import X.C785940UlZ;
import X.C786140Ult;
import X.C786250Um4;
import X.C786580Umb;
import X.C786590Umc;
import X.C786680Uml;
import X.C789890Urw;
import X.C789920Urz;
import X.C789990Us6;
import X.C790000Us7;
import X.C790010Us8;
import X.ChoreographerFrameCallbackC786240Um3;
import X.InterfaceC789930Us0;
import android.content.Context;
import android.os.Handler;
import android.os.Process;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.threads.ThreadCore;
import com.bytedance.common.jato.threads.ThreadInfo;
import com.bytedance.common.jato.threads.ThreadSuspensionManager;
import com.bytedance.ies.ugc.aweme.dito.utils.ApplicationUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_api.performance.IPadDistributeService;
import com.ss.android.ugc.aweme.pad_impl.performance.ability.impl.GoldenHouseBufferingAbility;
import com.ss.android.ugc.aweme.pad_impl.performance.ability.impl.SpecialThreadBoostAbility;
import com.ss.android.ugc.aweme.pad_impl.performance.base.ExtensionsKt;
import com.ss.android.ugc.aweme.pad_impl.performance.base.NetworkRecorder;
import com.ss.android.ugc.aweme.pad_impl.performance.base.Strategy;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadEventDistributorExperiment;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadPythiaFirstFrameExperiment;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadStrategyExperiment;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadStrategyExperimentV10;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadStrategyExperimentV2;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadStrategyExperimentV3;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadStrategyExperimentV4;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadStrategyExperimentV5;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadStrategyExperimentV6;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadStrategyExperimentV7;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadStrategyExperimentV8;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadStrategyExperimentV9;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.StrategyConfig;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class PadEventDistributor implements IPadDistributeService {
    public static volatile PadEventDistributor LIZLLL;
    public final List<Strategy> LIZ = new LinkedList();
    public final List<AbstractC786750Ums> LIZIZ = new LinkedList();
    public final C786680Uml LIZJ = new C786680Uml();

    public static PadEventDistributor LIZIZ() {
        if (LIZLLL == null) {
            synchronized (PadEventDistributor.class) {
                if (LIZLLL == null) {
                    LIZLLL = new PadEventDistributor();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.performance.IPadDistributeService
    public final void LIZ(AbstractC786750Ums event) {
        Intrinsics.checkNotNullParameter(event, "event");
        synchronized (this) {
            if (!PadEventDistributorExperiment.LIZ().LIZJ()) {
                return;
            }
            if (!this.LIZJ.LIZ(event, this.LIZIZ)) {
                return;
            }
            List<AbstractC786750Ums> list = this.LIZIZ;
            ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(event, 532);
            Lazy lazy = ExtensionsKt.LIZ;
            Intrinsics.checkNotNullParameter(list, "<this>");
            Iterator<AbstractC786750Ums> it = list.iterator();
            while (it.hasNext()) {
                if (((Boolean) aLambdaS903S0100000_19.invoke(it.next())).booleanValue()) {
                    it.remove();
                }
            }
            ((LinkedList) this.LIZIZ).add(event);
            Iterator<Strategy> it2 = this.LIZ.iterator();
            while (it2.hasNext()) {
                it2.next().LIZ(this.LIZIZ);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.ss.android.ugc.aweme.pad_api.performance.IPadDistributeService
    public final void init(final Context context) throws NumberFormatException {
        Object specialThreadBoostAbility;
        if (!PadEventDistributorExperiment.LIZ().LIZJ()) {
            return;
        }
        C20092213cj.b.LJFF(new OnUIPlayListener() { // from class: X.0YC8
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str) {
                OnUIPlayListener.CC.$default$onPlaying(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                C789890Urw.LIZIZ.LIZ(C786770Umu.LIZJ);
                C20092213cj.b.LJI(this);
            }
        });
        List<Strategy> list = this.LIZ;
        Strategy.Builder builder = new Strategy.Builder();
        AFLambdaS377S0000000_19 judgement = AFLambdaS377S0000000_19.get$arr$(407);
        Intrinsics.checkNotNullParameter(judgement, "judgement");
        builder.LIZ = judgement;
        builder.LIZ(new InterfaceC789930Us0<Unit>() { // from class: com.ss.android.ugc.aweme.pad_impl.performance.PadEventDistributor$registerStaticStrategy$2
            @Override // X.InterfaceC789930Us0
            public final void LIZ() {
            }

            @Override // X.InterfaceC789930Us0
            public final void invoke() {
                C786580Umb c786580UmbLIZ = ExtensionsKt.LIZ("monitor-strategy");
                final Context context2 = context;
                c786580UmbLIZ.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.pad_impl.performance.PadEventDistributor$registerStaticStrategy$2$invoke$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C789890Urw.LIZIZ.LIZ(new C785940UlZ(ActivityStack.isAppBackGround()));
                        ChoreographerFrameCallbackC786240Um3 choreographerFrameCallbackC786240Um3 = new ChoreographerFrameCallbackC786240Um3(context2);
                        choreographerFrameCallbackC786240Um3.LIZ();
                        C786140Ult c786140Ult = new C786140Ult(context2);
                        c786140Ult.LIZ();
                        C786250Um4 c786250Um4 = C786250Um4.a;
                        ALambdaS544S0200000_19 aLambdaS544S0200000_19 = new ALambdaS544S0200000_19(choreographerFrameCallbackC786240Um3, c786140Ult, 81);
                        c786250Um4.getClass();
                        C786250Um4.b = aLambdaS544S0200000_19;
                        C786250Um4.c = new ALambdaS544S0200000_19(choreographerFrameCallbackC786240Um3, c786140Ult, 82);
                        ActivityStack.addAppBackGroundListener(c786250Um4);
                        ExtensionsKt.LIZ("DeviceIdleChecker").postDelayed(new Runnable(context2) { // from class: X.0UmT
                            public CallbackRunnable _d_p;
                            public final Context a;

                            /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() {
                                /*
                                    r8 = this;
                                    boolean r0 = com.ss.android.ugc.aweme.utils.ActivityStack.isAppBackGround()
                                    if (r0 == 0) goto L75
                                    android.content.Context r3 = r8.a
                                    if (r3 == 0) goto L75
                                    android.content.IntentFilter r1 = new android.content.IntentFilter
                                    java.lang.String r0 = "android.intent.action.BATTERY_CHANGED"
                                    r1.<init>(r0)
                                    r0 = 0
                                    android.content.Intent r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(r3, r0, r1)
                                    r7 = -1
                                    if (r2 == 0) goto L35
                                    java.lang.String r0 = "status"
                                    int r1 = r2.getIntExtra(r0, r7)
                                L1f:
                                    r0 = 2
                                    r5 = 1
                                    if (r1 == r0) goto L6b
                                    r0 = 5
                                    if (r1 == r0) goto L6b
                                    if (r2 == 0) goto L37
                                    java.lang.String r0 = "level"
                                    int r6 = r2.getIntExtra(r0, r7)
                                    java.lang.String r0 = "scale"
                                    int r7 = r2.getIntExtra(r0, r7)
                                    goto L38
                                L35:
                                    r1 = -1
                                    goto L1f
                                L37:
                                    r6 = -1
                                L38:
                                    java.lang.Class<android.os.BatteryManager> r0 = android.os.BatteryManager.class
                                    java.lang.Object r1 = r3.getSystemService(r0)     // Catch: java.lang.Exception -> L47
                                    android.os.BatteryManager r1 = (android.os.BatteryManager) r1     // Catch: java.lang.Exception -> L47
                                    r0 = 4
                                    int r0 = r1.getIntProperty(r0)     // Catch: java.lang.Exception -> L47
                                    float r1 = (float) r0     // Catch: java.lang.Exception -> L47
                                    goto L65
                                L47:
                                    r4 = move-exception
                                    java.lang.String r3 = "java/lang/Exception"
                                    java.lang.String r2 = "1"
                                    java.lang.String r1 = "c.s.a.u.aw.pad.pe.ba.dev28"
                                    java.lang.String r0 = "bat2eno"
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                                    r0 = 1120403456(0x42c80000, float:100.0)
                                    float r1 = (float) r6
                                    float r1 = r1 * r0
                                    float r0 = (float) r7
                                    float r1 = r1 / r0
                                    boolean r0 = java.lang.Float.isInfinite(r1)
                                    if (r0 != 0) goto L75
                                    boolean r0 = java.lang.Float.isNaN(r1)
                                    if (r0 != 0) goto L75
                                L65:
                                    r0 = 1109393408(0x42200000, float:40.0)
                                    int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                                    if (r0 <= 0) goto L75
                                L6b:
                                    X.0Urw r1 = X.C789890Urw.LIZIZ
                                    X.0Ula r0 = new X.0Ula
                                    r0.<init>(r5)
                                    r1.LIZ(r0)
                                L75:
                                    java.lang.String r0 = "DeviceIdleChecker"
                                    X.0Umb r2 = com.ss.android.ugc.aweme.pad_impl.performance.base.ExtensionsKt.LIZ(r0)
                                    r0 = 3600000(0x36ee80, double:1.7786363E-317)
                                    r2.postDelayed(r8, r0)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC786500UmT.run():void");
                            }

                            {
                                this.a = context;
                            }
                        }, 3600000L);
                    }
                });
            }
        });
        ((LinkedList) list).add(builder.LIZIZ());
        List<Strategy> list2 = this.LIZ;
        Strategy.Builder builder2 = new Strategy.Builder();
        AFLambdaS375S0000000_18 judgement2 = AFLambdaS375S0000000_18.get$arr$(29);
        Intrinsics.checkNotNullParameter(judgement2, "judgement");
        builder2.LIZ = judgement2;
        builder2.LIZ(new InterfaceC789930Us0<Unit>() { // from class: X.0Umy
            @Override // X.InterfaceC789930Us0
            public final void LIZ() {
            }

            @Override // X.InterfaceC789930Us0
            public final void invoke() {
                List<C786830Un0> list3 = NetworkRecorder.LIZ;
                List<AbstractC786750Ums> list4 = this.LIZIZ.LIZIZ;
                ArrayList arrayList = new ArrayList();
                for (AbstractC786750Ums abstractC786750Ums : list4) {
                    if (abstractC786750Ums instanceof C786800Umx) {
                        arrayList.add(abstractC786750Ums);
                    }
                }
                final C786800Umx event = (C786800Umx) CollectionsKt___CollectionsKt.first((List) arrayList);
                Intrinsics.checkNotNullParameter(event, "event");
                ExtensionsKt.LIZ("network_record").LIZIZ(new Runnable() { // from class: X.0Umz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        QmiHandler.removeCallbacksAndMessages2((Handler) ExtensionsKt.LIZIZ.getValue(), ExtensionsKt.LIZ("network_record").LIZ);
                        ExtensionsKt.LIZ("network_record").postDelayed(NetworkRecorder.LIZIZ, 60000L);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        List<C786830Un0> list5 = NetworkRecorder.LIZ;
                        C786830Un0 c786830Un0 = (C786830Un0) CollectionsKt__MutableCollectionsKt.removeLastOrNull(list5);
                        if (c786830Un0 != null) {
                            list5.add(new C786830Un0(c786830Un0.LIZ, c786830Un0.LIZIZ, jCurrentTimeMillis));
                        }
                        list5.add(new C786830Un0(event.LIZJ, jCurrentTimeMillis, jCurrentTimeMillis));
                        if (list5.size() > 300) {
                            list5.remove(0);
                        }
                    }
                });
            }
        });
        ((LinkedList) list2).add(builder2.LIZIZ());
        List<Strategy> list3 = this.LIZ;
        Strategy.Builder builder3 = new Strategy.Builder();
        AFLambdaS377S0000000_19 judgement3 = AFLambdaS377S0000000_19.get$arr$(408);
        Intrinsics.checkNotNullParameter(judgement3, "judgement");
        builder3.LIZ = judgement3;
        builder3.LIZ(new GoldenHouseBufferingAbility());
        builder3.LIZ(new InterfaceC789930Us0<Unit>() { // from class: X.0cMV
            @Override // X.InterfaceC789930Us0
            public final void LIZ() {
            }

            @Override // X.InterfaceC789930Us0
            public final void invoke() {
                if (((C1013130cMW) PadPythiaFirstFrameExperiment.LIZIZ.getValue()).LIZ()) {
                    C199997136y.LIZJ(ApplicationUtil.LIZ());
                    InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
                    if (interfaceC1279060jHRLIZ != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C987680bhT c987680bhT = (C987680bhT) interfaceC1279060jHRLIZ;
                        LIZIZ(c987680bhT.LIZ, linkedHashMap, "main");
                        LIZIZ(c987680bhT.LIZIZ, linkedHashMap, "compute");
                        LIZIZ(c987680bhT.LIZJ, linkedHashMap, "memory");
                        LIZIZ(c987680bhT.LIZLLL, linkedHashMap, "network");
                        LIZIZ(c987680bhT.LJ, linkedHashMap, "power");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_pythia_pref_level", linkedHashMap, "com.ss.android.ugc.aweme.pad_impl.performance.ability.impl.PythiaFirstFrameAbility", "com.ss.android.ugc.aweme.pad_impl.performance.ability.impl.PythiaFirstFrameAbility", "report", "()Lkotlin/Unit;", "0");
                    }
                }
            }

            public static final void LIZIZ(InterfaceC1013140cMX interfaceC1013140cMX, Map<String, String> map, String str) {
                float fLIZJ;
                float fLIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_instant");
                String strRelease = StringBuilderCache.release(sb);
                float fLIZ = 0.0f;
                if (interfaceC1013140cMX != null) {
                    fLIZJ = interfaceC1013140cMX.LIZJ();
                } else {
                    fLIZJ = 0.0f;
                }
                map.put(strRelease, String.valueOf(fLIZJ));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("_recent");
                String strRelease2 = StringBuilderCache.release(sb2);
                if (interfaceC1013140cMX != null) {
                    fLIZIZ = interfaceC1013140cMX.LIZIZ();
                } else {
                    fLIZIZ = 0.0f;
                }
                map.put(strRelease2, String.valueOf(fLIZIZ));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str);
                sb3.append("_stable");
                String strRelease3 = StringBuilderCache.release(sb3);
                if (interfaceC1013140cMX != null) {
                    fLIZ = interfaceC1013140cMX.LIZ();
                }
                map.put(strRelease3, String.valueOf(fLIZ));
            }
        });
        ((LinkedList) list3).add(builder3.LIZIZ());
        for (StrategyConfig strategyConfig : CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) ((C407390FrS) PadStrategyExperiment.LIZIZ.getValue()).LIZ(), (Iterable) ((C407390FrS) PadStrategyExperimentV2.LIZIZ.getValue()).LIZ()), (Iterable) ((C407390FrS) PadStrategyExperimentV3.LIZIZ.getValue()).LIZ()), (Iterable) ((C407390FrS) PadStrategyExperimentV4.LIZIZ.getValue()).LIZ()), (Iterable) ((C407390FrS) PadStrategyExperimentV5.LIZIZ.getValue()).LIZ()), (Iterable) ((C407390FrS) PadStrategyExperimentV6.LIZIZ.getValue()).LIZ()), (Iterable) ((C407390FrS) PadStrategyExperimentV7.LIZIZ.getValue()).LIZ()), (Iterable) ((C407390FrS) PadStrategyExperimentV8.LIZIZ.getValue()).LIZ()), (Iterable) ((C407390FrS) PadStrategyExperimentV9.LIZIZ.getValue()).LIZ()), (Iterable) ((C407390FrS) PadStrategyExperimentV10.LIZIZ.getValue()).LIZ())) {
            Strategy.Builder builder4 = new Strategy.Builder();
            Function1<List<? extends AbstractC786750Ums>, Boolean> judgement4 = strategyConfig.LJFF();
            Intrinsics.checkNotNullParameter(judgement4, "judgement");
            builder4.LIZ = judgement4;
            builder4.LIZJ = strategyConfig.LIZLLL();
            List<C04SK> listLIZ = strategyConfig.LIZ();
            ArrayList arrayList = new ArrayList();
            for (C04SK c04sk : listLIZ) {
                C789920Urz c789920Urz = InterfaceC789930Us0.LIZ;
                String tag = c04sk.LIZJ();
                String[] strArr = (String[]) c04sk.LIZ().toArray(new String[0]);
                String[] args = (String[]) Arrays.copyOf(strArr, strArr.length);
                c789920Urz.getClass();
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(args, "args");
                switch (tag.hashCode()) {
                    case -1683056032:
                        if (tag.equals("pad_boost_cpu")) {
                            final long j = Long.parseLong(args[0]);
                            specialThreadBoostAbility = new InterfaceC789930Us0<Long>(j) { // from class: X.0Uru
                                public final long LIZIZ;

                                @Override // X.InterfaceC789930Us0
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC789930Us0
                                public final void invoke() {
                                    JatoXL.tryCpuBoost(Long.valueOf(this.LIZIZ).longValue());
                                }

                                {
                                    this.LIZIZ = j;
                                }
                            };
                            arrayList.add(specialThreadBoostAbility);
                            break;
                        } else {
                            break;
                        }
                    case -1683052188:
                        if (tag.equals("pad_boost_gpu")) {
                            final long j2 = Long.parseLong(args[0]);
                            specialThreadBoostAbility = new InterfaceC789930Us0<Long>(j2) { // from class: X.0Urv
                                public final long LIZIZ;

                                @Override // X.InterfaceC789930Us0
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC789930Us0
                                public final void invoke() {
                                    JatoXL.tryGpuBoost(Long.valueOf(this.LIZIZ).longValue());
                                }

                                {
                                    this.LIZIZ = j2;
                                }
                            };
                            arrayList.add(specialThreadBoostAbility);
                            break;
                        } else {
                            break;
                        }
                    case -1439639776:
                        if (tag.equals("pad_special_thread_boost")) {
                            specialThreadBoostAbility = new SpecialThreadBoostAbility(new C789990Us6(Boolean.parseBoolean(args[0]), Integer.parseInt(args[1]), Boolean.parseBoolean(args[2]), Integer.parseInt(args[3])));
                            arrayList.add(specialThreadBoostAbility);
                            break;
                        } else {
                            break;
                        }
                    case -1283920054:
                        if (tag.equals("pad_thread_set_priority")) {
                            final C790000Us7 c790000Us7 = new C790000Us7(Boolean.parseBoolean(args[0]), args[1], Integer.parseInt(args[2]));
                            specialThreadBoostAbility = new InterfaceC789930Us0<C790000Us7>(c790000Us7) { // from class: X.0Us9
                                public final C790000Us7 LIZIZ;
                                public final Map<Integer, Integer> LIZJ;

                                @Override // X.InterfaceC789930Us0
                                public final void LIZ() {
                                    int iIntValue;
                                    Integer numLIZIZ = LIZIZ(this.LIZIZ);
                                    if (numLIZIZ != null && Process.getThreadPriority(numLIZIZ.intValue()) == this.LIZIZ.LIZJ) {
                                        int iIntValue2 = numLIZIZ.intValue();
                                        Integer num = (Integer) ((HashMap) this.LIZJ).get(numLIZIZ);
                                        if (num != null) {
                                            iIntValue = num.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        JatoXL.setPriority(iIntValue2, iIntValue);
                                    }
                                }

                                @Override // X.InterfaceC789930Us0
                                public final void invoke() {
                                    Integer numLIZIZ = LIZIZ(this.LIZIZ);
                                    if (numLIZIZ != null) {
                                        ((HashMap) this.LIZJ).put(numLIZIZ, Integer.valueOf(Process.getThreadPriority(numLIZIZ.intValue())));
                                        JatoXL.setPriority(numLIZIZ.intValue(), this.LIZIZ.LIZJ);
                                    }
                                }

                                {
                                    Intrinsics.checkNotNullParameter(c790000Us7, "config");
                                    this.LIZIZ = c790000Us7;
                                    this.LIZJ = new HashMap();
                                }

                                public static Integer LIZIZ(C790000Us7 c790000Us72) {
                                    if (c790000Us72.LIZ) {
                                        return Integer.valueOf(Process.myPid());
                                    }
                                    ThreadInfo[] allThreadInfo = ThreadCore.getAllThreadInfo(false);
                                    if (allThreadInfo == null) {
                                        allThreadInfo = new ThreadInfo[0];
                                    }
                                    for (ThreadInfo threadInfo : allThreadInfo) {
                                        String threadName = threadInfo.getThreadName();
                                        if (threadName != null) {
                                            Locale locale = Locale.getDefault();
                                            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                                            String lowerCase = threadName.toLowerCase(locale);
                                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                            String str = c790000Us72.LIZIZ;
                                            Locale locale2 = Locale.getDefault();
                                            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                                            String lowerCase2 = str.toLowerCase(locale2);
                                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                            if (StringsKt__StringsJVMKt.startsWith$default(lowerCase, lowerCase2, false, 2, null)) {
                                                return Integer.valueOf(threadInfo.getTid());
                                            }
                                        }
                                    }
                                    return null;
                                }
                            };
                            arrayList.add(specialThreadBoostAbility);
                            break;
                        } else {
                            break;
                        }
                    case -444370792:
                        if (tag.equals("pad_thread_bind_core")) {
                            final C790010Us8 c790010Us8 = new C790010Us8(Boolean.parseBoolean(args[0]), args[1], Boolean.parseBoolean(args[2]), Boolean.parseBoolean(args[3]));
                            specialThreadBoostAbility = new InterfaceC789930Us0<C790010Us8>(c790010Us8) { // from class: X.0UsA
                                public final C790010Us8 LIZIZ;

                                @Override // X.InterfaceC789930Us0
                                public final void LIZ() {
                                    Integer numLIZIZ = LIZIZ(this.LIZIZ);
                                    if (numLIZIZ != null) {
                                        JatoXL.resetCoreBind(numLIZIZ.intValue());
                                    }
                                }

                                @Override // X.InterfaceC789930Us0
                                public final void invoke() {
                                    Integer numLIZIZ = LIZIZ(this.LIZIZ);
                                    if (numLIZIZ != null) {
                                        if (this.LIZIZ.LIZJ) {
                                            JatoXL.bindBigCore(numLIZIZ.intValue());
                                        }
                                        if (this.LIZIZ.LIZLLL) {
                                            JatoXL.bindLittleCore(numLIZIZ.intValue());
                                        }
                                    }
                                }

                                {
                                    Intrinsics.checkNotNullParameter(c790010Us8, "config");
                                    this.LIZIZ = c790010Us8;
                                }

                                public static Integer LIZIZ(C790010Us8 c790010Us82) {
                                    if (c790010Us82.LIZ) {
                                        return Integer.valueOf(Process.myPid());
                                    }
                                    ThreadInfo[] allThreadInfo = ThreadCore.getAllThreadInfo(false);
                                    if (allThreadInfo == null) {
                                        allThreadInfo = new ThreadInfo[0];
                                    }
                                    for (ThreadInfo threadInfo : allThreadInfo) {
                                        String threadName = threadInfo.getThreadName();
                                        if (threadName != null) {
                                            Locale locale = Locale.getDefault();
                                            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                                            String lowerCase = threadName.toLowerCase(locale);
                                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                            String str = c790010Us82.LIZIZ;
                                            Locale locale2 = Locale.getDefault();
                                            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                                            String lowerCase2 = str.toLowerCase(locale2);
                                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                            if (StringsKt__StringsJVMKt.startsWith$default(lowerCase, lowerCase2, false, 2, null)) {
                                                return Integer.valueOf(threadInfo.getTid());
                                            }
                                        }
                                    }
                                    return null;
                                }
                            };
                            arrayList.add(specialThreadBoostAbility);
                            break;
                        } else {
                            break;
                        }
                    case 123916339:
                        if (tag.equals("pad_thread_suspend")) {
                            final C087J c087j = new C087J(Long.parseLong(args[0]), (String[]) ArraysKt___ArraysKt.drop(args, 1).toArray(new String[0]));
                            specialThreadBoostAbility = new InterfaceC789930Us0<C087J>(c087j) { // from class: X.08C2
                                public final C087J LIZIZ;

                                @Override // X.InterfaceC789930Us0
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC789930Us0
                                public final void invoke() {
                                    ThreadSuspensionManager ins = ThreadSuspensionManager.getIns();
                                    C087J c087j2 = this.LIZIZ;
                                    ins.suspendThread(c087j2.LIZ, c087j2.LIZIZ);
                                }

                                {
                                    Intrinsics.checkNotNullParameter(c087j, "config");
                                    this.LIZIZ = c087j;
                                }
                            };
                            arrayList.add(specialThreadBoostAbility);
                            break;
                        } else {
                            break;
                        }
                    case 316193786:
                        if (tag.equals("pad_block_gc")) {
                            specialThreadBoostAbility = new C786590Umc(Long.parseLong(args[0]));
                            arrayList.add(specialThreadBoostAbility);
                            break;
                        } else {
                            break;
                        }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                builder4.LIZ((InterfaceC789930Us0) it.next());
            }
            ((LinkedList) this.LIZ).add(builder4.LIZIZ());
        }
    }
}
