package com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity;

import X.C039G;
import X.C0O4K;
import X.C1BNC;
import X.C1BTG;
import X.C20092213cj;
import X.C2244691Cme;
import X.C788130Up6;
import X.C888230YmA;
import X.InterfaceC2239671CeY;
import X.InterfaceC2244681Cmd;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.experiment.HpLaunchKeyPointExp;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachService;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.swipe.HpMainStructSwipeBackConfigExp;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class MAHomeActivityComponent extends BaseComponent<ViewModel> implements InterfaceC2244681Cmd {
    public static boolean c;
    public static Boolean d;
    public static final /* synthetic */ Collection e;
    public final String a = "MAHomeActivityComponent";
    public final LinkedList<InterfaceC2239671CeY> b = new LinkedList<>();

    static {
        ArrayList arrayList = new ArrayList(6);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "onBeforeSuperCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(103, 0, State.ON_WINDOW_FOCUS_CHANGED, false, "onWindowFocusChanged"));
        arrayList.add(new C0O4K(104, 0, State.ON_WINDOW_FOCUS_CHANGED_FIRST_VISIBLE, false, "onWindowFocusChangedFirstVisible"));
        arrayList.add(new C0O4K(105, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(106, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAHomeActivityComponent";
    }

    @Override // X.InterfaceC2244681Cmd
    public final boolean Zc1() {
        return c;
    }

    @Override // X.InterfaceC2244681Cmd
    public final boolean FO() {
        Boolean bool = d;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        if (getActivity() != null) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC2244681Cmd.class, this, activity);
        }
    }

    @Override // X.InterfaceC2244681Cmd
    public final void GG0(final C2244691Cme listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1BTG c1btg = C1BTG.LIZIZ;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerListener: ");
        sb.append(listener);
        c1btg.LIZLLL(str, StringBuilderCache.release(sb));
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1CeZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.b.contains(listener)) {
                    this.a.b.add(listener);
                }
            }
        });
    }

    @Override // X.InterfaceC2244681Cmd
    public final void za0(final C2244691Cme listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1BTG c1btg = C1BTG.LIZIZ;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unRegisterListener: ");
        sb.append(listener);
        c1btg.LIZLLL(str, StringBuilderCache.release(sb));
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1Cea
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b.remove(listener);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.1Cme] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        final Boolean boolValueOf;
        Object objLastOrNull;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (d == null) {
                d = Boolean.TRUE;
                Activity[] startedActivitys = ActivityStack.getStartedActivitys();
                if (startedActivitys != null && (objLastOrNull = ArraysKt___ArraysKt.lastOrNull(startedActivitys)) != null && !DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(objLastOrNull.getClass().getName())) {
                    d = Boolean.FALSE;
                    return;
                }
                return;
            }
            return;
        }
        if (i == 102) {
            if (((Boolean) HpLaunchKeyPointExp.LIZ.getValue()).booleanValue() && !C888230YmA.LIZLLL) {
                C888230YmA.LIZLLL = true;
                final LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
                if (mainActivityLifecycleOwner != null) {
                    C788130Up6.LIZ.getClass();
                    InterfaceC2244681Cmd interfaceC2244681Cmd = (InterfaceC2244681Cmd) C788130Up6.LJFF(InterfaceC2244681Cmd.class, mainActivityLifecycleOwner);
                    if (interfaceC2244681Cmd != 0) {
                        interfaceC2244681Cmd.GG0(new InterfaceC2239671CeY() { // from class: X.1Cme
                            /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
                            @Override // X.InterfaceC2239671CeY
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onWindowFocusChanged(boolean r4) {
                                /*
                                    r3 = this;
                                    boolean r0 = X.C888230YmA.LIZIZ
                                    if (r0 == 0) goto L48
                                    r0 = 0
                                    X.C888230YmA.LIZIZ = r0
                                    X.1Cmc r1 = new X.1Cmc
                                    androidx.lifecycle.LifecycleOwner r0 = r1
                                    r1.<init>()
                                    com.ss.android.ugc.aweme.base.utils.ThreadUtils.runOnUiThread(r1)
                                    java.util.concurrent.CopyOnWriteArrayList<X.0YgG> r0 = X.C888230YmA.LIZ
                                    java.util.Iterator r1 = r0.iterator()
                                L17:
                                    boolean r0 = r1.hasNext()
                                    if (r0 == 0) goto L27
                                    java.lang.Object r0 = r1.next()
                                    X.0YgG r0 = (X.InterfaceC884570YgG) r0
                                    r0.LIZ()
                                    goto L17
                                L27:
                                    com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                                    if (r0 == 0) goto L4b
                                    int r1 = r0.currentTabPosition()
                                    com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
                                    com.ss.android.ugc.aweme.ability.IMFPageAbility r0 = r0.getIMFPageAbility()
                                    if (r0 == 0) goto L49
                                    androidx.fragment.app.Fragment r0 = r0.v71(r1)
                                L3d:
                                    boolean r0 = r0 instanceof X.C140Z
                                    if (r0 == 0) goto L4b
                                    r1 = 20000(0x4e20, double:9.8813E-320)
                                L43:
                                    X.0YgF r0 = new java.lang.Runnable() { // from class: X.0YgF
                                        public com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable _d_p;

                                        static {
                                            /*
                                                X.0YgF r0 = new X.0YgF
                                                r0.<init>()
                                                
                                                // error: 0x0005: SPUT (r0 I:X.0YgF) X.0YgF.a X.0YgF
                                                return
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC884560YgF.<clinit>():void");
                                        }

                                        {
                                            /*
                                                r0 = this;
                                                r0.<init>()
                                                return
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC884560YgF.<init>():void");
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            /*
                                                r3 = this;
                                                boolean r0 = X.C888230YmA.LIZJ
                                                if (r0 == 0) goto L23
                                                r0 = 0
                                                X.C888230YmA.LIZJ = r0
                                                java.util.concurrent.CopyOnWriteArrayList<X.0YgG> r0 = X.C888230YmA.LIZ
                                                java.util.Iterator r2 = r0.iterator()
                                            Ld:
                                                boolean r0 = r2.hasNext()
                                                if (r0 == 0) goto L1e
                                                java.lang.Object r1 = r2.next()
                                                X.0YgG r1 = (X.InterfaceC884570YgG) r1
                                                r0 = 1
                                                r1.LIZIZ(r0)
                                                goto Ld
                                            L1e:
                                                java.util.concurrent.CopyOnWriteArrayList<X.0YgG> r0 = X.C888230YmA.LIZ
                                                r0.clear()
                                            L23:
                                                return
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC884560YgF.run():void");
                                        }
                                    }
                                    com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZJ(r1, r0)
                                L48:
                                    return
                                L49:
                                    r0 = 0
                                    goto L3d
                                L4b:
                                    r1 = 5000(0x1388, double:2.4703E-320)
                                    goto L43
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C2244691Cme.onWindowFocusChanged(boolean):void");
                            }
                        });
                    }
                }
                C20092213cj.b.LJFF(new OnUIPlayListener() { // from class: X.0YCD
                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBufferedPercent(String str, long j, int i2) {
                        OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                        OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBuffering(String str, boolean z2) {
                        OnUIPlayListener.CC.$default$onBuffering(this, str, z2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBuffering(String str, boolean z2, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onBuffering(this, str, z2, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBuffering(boolean z2) {
                        OnUIPlayListener.CC.$default$onBuffering(this, z2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onCompleteLoaded(String str, boolean z2) {
                        OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onDecoderBuffering(String str, boolean z2) {
                        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onDecoderBuffering(String str, boolean z2, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z2, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onDecoderBuffering(boolean z2) {
                        OnUIPlayListener.CC.$default$onDecoderBuffering(this, z2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onFrameAboutToBeRendered(int i2, long j, long j2, Map map) {
                        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i2, j, j2, map);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i2) {
                        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i2);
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
                    public final /* synthetic */ void onPlayCompleted(String str, int i2) {
                        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i2);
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
                    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z2) {
                        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z2);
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
                    public final /* synthetic */ void onPlayStop(String str, boolean z2) {
                        OnUIPlayListener.CC.$default$onPlayStop(this, str, z2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayerInternalEvent(String str, int i2, JSONObject jSONObject) {
                        OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i2, jSONObject);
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
                    public final /* synthetic */ void onSeekEnd(String str, boolean z2) {
                        OnUIPlayListener.CC.$default$onSeekEnd(this, str, z2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onSeekStart(String str, int i2, float f) {
                        OnUIPlayListener.CC.$default$onSeekStart(this, str, i2, f);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onSpeedChanged(String str, float f) {
                        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
                        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onVideoSizeChanged(String str, int i2, int i3) {
                        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i2, i3);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                        C20092213cj.b.LJI(this);
                        CopyOnWriteArrayList<InterfaceC884570YgG> copyOnWriteArrayList = C888230YmA.LIZ;
                        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0YgE
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (C888230YmA.LIZJ) {
                                    C888230YmA.LIZJ = false;
                                    Iterator<InterfaceC884570YgG> it = C888230YmA.LIZ.iterator();
                                    while (it.hasNext()) {
                                        it.next().LIZIZ(false);
                                    }
                                    C888230YmA.LIZ.clear();
                                }
                            }
                        });
                    }
                });
                return;
            }
            return;
        }
        if (i == 103) {
            if (bundle != null) {
                boolValueOf = Boolean.valueOf(bundle.getBoolean("onWindowFocusChanged_hasFocus"));
            } else {
                boolValueOf = null;
            }
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(this.a);
            sb.append("]onWindowFocusChanged, hasFocus=");
            sb.append(boolValueOf);
            c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
            if (boolValueOf != null) {
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.1CeX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LinkedList<InterfaceC2239671CeY> linkedList = this.a.b;
                        if (linkedList != null) {
                            Boolean bool = boolValueOf;
                            Iterator<InterfaceC2239671CeY> it = linkedList.iterator();
                            while (it.hasNext()) {
                                it.next().onWindowFocusChanged(bool.booleanValue());
                            }
                        }
                    }
                });
                return;
            }
            return;
        }
        if (i == 104) {
            IMsgReachService.l1.LJII();
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0jrS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HpMainStructSwipeBackConfigExp.LIZ(this.a.getActivity());
                }
            });
            c = true;
        } else if (i == 105) {
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.1CeW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.clear();
                    if (((Boolean) HpLaunchKeyPointExp.LIZ.getValue()).booleanValue()) {
                        C888230YmA.LIZ.clear();
                    }
                }
            });
        } else if (i == 106) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC2244681Cmd.class, this);
            ((LinkedHashMap) C1BNC.LIZ).clear();
        }
    }
}
