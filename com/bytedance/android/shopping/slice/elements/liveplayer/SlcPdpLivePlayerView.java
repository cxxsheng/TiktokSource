package com.bytedance.android.shopping.slice.elements.liveplayer;

import X.C0DV4;
import X.C0XNL;
import X.RunnableC612630Nti;
import Y.AObjectS147S0100000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub;
import com.bytedance.android.ec.adapter.api.model.ECLiveMode;
import com.bytedance.android.ec.adapter.api.player.ECLiveRequest;
import com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient;
import com.bytedance.android.ec.adapter.api.player.IECPlayerView;
import com.bytedance.android.ec.adapter.api.player.IECPlayerViewService;
import com.bytedance.android.ec.core.utils.LiveUtil;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.slice.elements.liveplayer.SlcPdpLivePlayerView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes7.dex */
public final class SlcPdpLivePlayerView extends SlcRoundFrameLayout implements ByteXGenericLifecycleObserver {
    public final ECDraweeView c;
    public IECPlayerView d;
    public C0DV4 e;
    public final RunnableC612630Nti f;

    public static /* synthetic */ void getStartPlayAction$annotations() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onPageStop();
        } else if (event == Lifecycle.Event.ON_START) {
            onPageStart();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onPageDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onPageStart() {
        LIZLLL("onPageStart");
        if (ViewCompat.isAttachedToWindow(this)) {
            LJFF();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onPageDestroy() {
        IECLivePlayerClient playerClient;
        LIZLLL("onPageDestroy");
        IECPlayerView iECPlayerView = this.d;
        if (iECPlayerView != null && (playerClient = iECPlayerView.getPlayerClient()) != null) {
            playerClient.release();
        }
        this.d = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onPageStop() {
        IECLivePlayerClient playerClient;
        LIZLLL("onPageStop");
        LIZLLL("stopPlay");
        IECPlayerView iECPlayerView = this.d;
        if (iECPlayerView != null && (playerClient = iECPlayerView.getPlayerClient()) != null) {
            playerClient.stop();
        }
    }

    public final void LJFF() {
        LIZLLL("startPlay");
        IECPlayerView iECPlayerView = this.d;
        if (iECPlayerView == null) {
            C0DV4 c0dv4 = this.e;
            if (c0dv4 != null) {
                LIZJ(c0dv4);
                return;
            }
            return;
        }
        C0DV4 c0dv42 = this.e;
        if (c0dv42 == null) {
            return;
        }
        LJI(c0dv42, iECPlayerView.getPlayerClient());
    }

    public final void LIZIZ() {
        FrameLayout view;
        FrameLayout.LayoutParams layoutParams;
        int width = getWidth();
        if (width == 0) {
            return;
        }
        int i = (int) ((width * 16.0f) / 9);
        IECPlayerView iECPlayerView = this.d;
        if (iECPlayerView != null && (view = iECPlayerView.getView()) != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (!(layoutParams2 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams2) == null) {
                layoutParams = new FrameLayout.LayoutParams(width, i);
            }
            layoutParams.gravity = 17;
            layoutParams.width = width;
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public final void LJ() {
        IECLivePlayerClient playerClient;
        IECPlayerView iECPlayerView = this.d;
        if (iECPlayerView != null && (playerClient = iECPlayerView.getPlayerClient()) != null) {
            IECRoomEventHub eventHub = playerClient.getEventHub();
            eventHub.getFirstFrame().observe(playerClient.getLifecycleOwner(), new AObjectS147S0100000_7(this, 131));
            eventHub.getStopped().observe(playerClient.getLifecycleOwner(), new AObjectS147S0100000_7(this, 132));
            eventHub.getReleased().observe(playerClient.getLifecycleOwner(), new AObjectS147S0100000_7(this, 133));
            eventHub.getPlayComplete().observe(playerClient.getLifecycleOwner(), new AObjectS147S0100000_7(this, 134));
            eventHub.getLiveEnd().observe(playerClient.getLifecycleOwner(), new AObjectS147S0100000_7(this, 135));
            eventHub.getPlayerMediaError().observe(playerClient.getLifecycleOwner(), new AObjectS147S0100000_7(this, 136));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void LIZLLL(String str) {
        ECLogService.INSTANCE.tag("SlcPdpLivePlayerView").i(str);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.ele.liv16.slc3", "com_bytedance_android_shopping_slice_elements_liveplayer_SlcPdpLivePlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(C0DV4 c0dv4) {
        Long longOrNull;
        IECPlayerViewService playerViewService;
        if (!LiveUtil.INSTANCE.isLivePluginInstalled()) {
            return;
        }
        this.c.setVisibility(0);
        String str = c0dv4.LIZIZ;
        IECLivePlayerClient playerClient = null;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            long jLongValue = longOrNull.longValue();
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (playerViewService = iAdapterService.getPlayerViewService()) != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                IECPlayerView playView$default = IECPlayerViewService.DefaultImpls.getPlayView$default(playerViewService, context, null, 0, String.valueOf(jLongValue), "ec_detail_shop_live_player", false, false, null, null, 384, null);
                if (playView$default != null) {
                    playView$default.setScaleType(2);
                    playView$default.getView().setVisibility(0);
                    if (playView$default.getPlayerClient().isPlaying()) {
                        try {
                            IECLivePlayerClient playerClient2 = playView$default.getPlayerClient();
                            if (playerClient2 != null) {
                                playerClient2.resumePlay();
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.ele.liv16.slc3", "gplcli", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                        }
                    } else {
                        try {
                            playerClient = playView$default.getPlayerClient();
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.sh.sl.ele.liv16.slc3", "gplcli", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e2);
                        }
                        LJI(c0dv4, playerClient);
                    }
                    this.d = playView$default;
                    if (getChildCount() > 1) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, getChildCount() - 1);
                    }
                    addView(playView$default.getView());
                    LIZIZ();
                    if (playView$default.getPlayerClient().isPlaying()) {
                        LJ();
                        this.c.setVisibility(8);
                    }
                }
            }
        }
    }

    public final void LJI(C0DV4 c0dv4, IECLivePlayerClient iECLivePlayerClient) {
        ECLiveRequest.Builder builder = new ECLiveRequest.Builder();
        String str = c0dv4.LIZ;
        if (str == null) {
            str = "";
        }
        builder.streamData(str);
        String str2 = c0dv4.LIZJ;
        if (str2 != null) {
            builder.resolution(str2);
        }
        builder.streamType(ECLiveMode.MEDIA);
        builder.mute(true);
        builder.preview(true);
        ECLiveRequest eCLiveRequestBuild = builder.build();
        if (iECLivePlayerClient != null) {
            iECLivePlayerClient.stream(eCLiveRequestBuild, new ALambdaS898S0100000_14(this, 266));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Nti] */
    public SlcPdpLivePlayerView(Context context, LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
        GenericDraweeHierarchy hierarchy = eCDraweeView.getHierarchy();
        if (hierarchy != null) {
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        }
        addView(eCDraweeView, new ViewGroup.LayoutParams(-1, -1));
        this.c = eCDraweeView;
        this.f = new Runnable() { // from class: X.0Nti
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJFF();
            }
        };
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Nth
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LIZLLL("onAttach");
                Lazy lazy = UIUtils.LIZ;
                UIUtils.LIZIZ().post(this.a.f);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                IECLivePlayerClient playerClient;
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LIZLLL("onDetach");
                Lazy lazy = UIUtils.LIZ;
                QmiHandler.removeCallbacks2(UIUtils.LIZIZ(), this.a.f);
                SlcPdpLivePlayerView slcPdpLivePlayerView = this.a;
                slcPdpLivePlayerView.LIZLLL("stopPlay");
                IECPlayerView iECPlayerView = slcPdpLivePlayerView.d;
                if (iECPlayerView != null && (playerClient = iECPlayerView.getPlayerClient()) != null) {
                    playerClient.stop();
                }
            }
        });
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZIZ();
    }
}
