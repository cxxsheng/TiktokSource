package com.bytedance.android.shopping.anchorv3.detail.widget.playerblock;

import X.AbstractC329380Cov;
import X.AbstractC329930Cpo;
import X.C0CTK;
import X.C0XNL;
import X.C14BO;
import X.C329430Cp0;
import X.C329450Cp2;
import X.C329630CpK;
import X.C329800Cpb;
import X.C331150Crm;
import X.C331160Crn;
import X.C333640Cvn;
import X.C357840Dtj;
import X.InterfaceC317820CRd;
import X.InterfaceC329440Cp1;
import X.InterfaceC329470Cp4;
import X.InterfaceC329490Cp6;
import X.InterfaceC329510Cp8;
import X.InterfaceC329520Cp9;
import X.InterfaceC330240CqJ;
import android.animation.Animator;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.LiveUtil;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.host.api.player.IPlayAbility;
import com.bytedance.android.ec.host.api.player.PlayListener;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.events.ImagePosition;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class PlayerBlock extends FrameLayout implements PlayListener, InterfaceC329520Cp9 {
    public static final /* synthetic */ int T = 0;
    public C329450Cp2 A;
    public boolean B;
    public String C;
    public boolean D;
    public final List<Function1<Boolean, Unit>> E;
    public final List<InterfaceC329510Cp8> F;
    public PlayerViewScene G;
    public boolean H;
    public InterfaceC330240CqJ I;

    /* renamed from: J, reason: collision with root package name */
    public float f7023J;
    public C329430Cp0 K;
    public Boolean L;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f7024O;
    public boolean P;
    public boolean Q;
    public Function1<? super Function0<Unit>, Unit> R;
    public Function0<Integer> S;
    public InterfaceC329470Cp4 a;
    public InterfaceC317820CRd b;
    public boolean c;
    public boolean d;
    public String e;
    public boolean f;
    public final boolean g;
    public final ImageView h;
    public final ECStatusView i;
    public final ECDraweeView j;
    public final ECDraweeView k;
    public final FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public IVideoPlayListener.Stub f7025m;
    public AVScene n;
    public ECUrlModel o;
    public Function0<Unit> p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7026t;
    public String u;
    public boolean v;
    public final Set<C0CTK> w;
    public C329630CpK x;
    public long y;
    public Function1<? super Boolean, Unit> z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayerBlock(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, false, false, false, 1020);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC329520Cp9
    public final boolean LIZJ() {
        return this.v;
    }

    public final InterfaceC317820CRd getAudioInterceptor() {
        return this.b;
    }

    public final Function1<Function0<Unit>, Unit> getClick2PlayInterceptor() {
        return this.R;
    }

    public final boolean getCompleteMode() {
        return this.r;
    }

    public final InterfaceC330240CqJ getDetachHandler() {
        return this.I;
    }

    public final boolean getDisableCoverHideAnim() {
        return this.g;
    }

    public final boolean getExpandMode() {
        return this.q;
    }

    public final InterfaceC329470Cp4 getLogAction() {
        return this.a;
    }

    public final boolean getOptPlayer() {
        return this.d;
    }

    public final float getPlayProgress() {
        return this.f7023J;
    }

    public final ViewGroup getPlayerContainer() {
        return this.l;
    }

    public final boolean getUseFillForVideoSize() {
        return this.f;
    }

    public final boolean getV4Head() {
        return this.c;
    }

    public final Function0<Integer> getVideoExtraHeightProvider() {
        return this.S;
    }

    public final C329630CpK getVideoModel() {
        return this.x;
    }

    public final String getVideoType() {
        return this.e;
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onCallCompleted() {
        PlayListener.DefaultImpls.onCallCompleted(this);
    }

    static {
        new Object() { // from class: X.0CQa
        };
    }

    @Override // X.InterfaceC329520Cp9
    public final void LIZ() {
        setIsMute(true);
    }

    @Override // X.InterfaceC329520Cp9
    public final void LIZIZ() {
        LJJII(true);
    }

    /* renamed from: getSharePlayer, reason: collision with other method in class */
    public final AbstractC329930Cpo m330getSharePlayer() {
        return getSharePlayer();
    }

    private final Bundle getGaussianBundle() {
        return (Bundle) this.M.getValue();
    }

    private final C329800Cpb getSharePlayer() {
        return (C329800Cpb) this.f7024O.getValue();
    }

    private final boolean getUseVideoFill() {
        return ((Boolean) this.N.getValue()).booleanValue();
    }

    public final long LJIILL() {
        C329630CpK c329630CpK = this.x;
        if (c329630CpK != null) {
            return c329630CpK.LIZ();
        }
        return 0L;
    }

    public final boolean LJIILLIIL() {
        C329450Cp2 c329450Cp2 = this.A;
        if (c329450Cp2 == null || c329450Cp2.LIZ == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    public final void LJJIFFI() {
        LJJIJIIJI(false);
        ?? r0 = this.f7025m;
        if (r0 != 0) {
            r0.pause();
        }
    }

    public final String getFromEntrance() {
        if (this.q) {
            return "big_picture";
        }
        return "main_picture";
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    @Override // X.InterfaceC329520Cp9
    public final boolean isPlaying() {
        ?? r0 = this.f7025m;
        if (r0 != 0 && r0.isPlaying()) {
            return true;
        }
        return false;
    }

    public final boolean LJIJ() {
        C14BO c14bo;
        ECPlayerOptions eCPlayerOptions;
        IVideoPlayListener.Stub stub = this.f7025m;
        if ((stub instanceof C14BO) && (c14bo = (C14BO) stub) != null && (eCPlayerOptions = c14bo.d) != null && eCPlayerOptions.getLoop()) {
            return true;
        }
        return false;
    }

    public final void LJIJI() {
        InterfaceC329470Cp4 interfaceC329470Cp4;
        if (isPlaying() && (interfaceC329470Cp4 = this.a) != null) {
            interfaceC329470Cp4.LJFF(getFromEntrance());
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    public final void LJI() {
        if (BusinessSample.LJJII() == 0) {
            ?? r0 = this.f7025m;
            if (r0 != 0) {
                r0.attachParentAndPlay();
            }
        } else {
            ?? r02 = this.f7025m;
            if (r02 != 0) {
                r02.play();
            }
        }
        this.f7026t = false;
        LJIJJLI(true, true);
        LJJIJIIJI(true);
        C329450Cp2 c329450Cp2 = this.A;
        if (c329450Cp2 != null) {
            c329450Cp2.LIZJ(this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    public final void LJJIII() {
        View view;
        ECVideoPlayerView eCVideoPlayerView;
        if (getUseVideoFill()) {
            ?? r0 = this.f7025m;
            if (r0 != 0) {
                view = r0.view();
            } else {
                view = null;
            }
            if ((view instanceof ECVideoPlayerView) && (eCVideoPlayerView = (ECVideoPlayerView) view) != null) {
                eCVideoPlayerView.setTextureVGravity(17);
                eCVideoPlayerView.setTextureVExtraWidthHeight(0, 0);
                eCVideoPlayerView.configGaussianParams(null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    public final void LJJIIZI() {
        ECVideoPlayerView eCVideoPlayerView;
        if (getUseVideoFill()) {
            ?? r0 = this.f7025m;
            View view = null;
            if (r0 != 0) {
                view = r0.view();
            }
            if ((view instanceof ECVideoPlayerView) && (eCVideoPlayerView = (ECVideoPlayerView) view) != null) {
                eCVideoPlayerView.setTextureVGravity(48);
                eCVideoPlayerView.setTextureVExtraWidthHeight(C357840Dtj.LIZIZ(12), 0);
                if (this.f) {
                    eCVideoPlayerView.configGaussianParams(getGaussianBundle());
                    return;
                }
                return;
            }
            return;
        }
        LJJIII();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    public final void LJJIJ() {
        boolean z;
        ?? r0 = this.f7025m;
        if (r0 == 0 || r0.isMute() != this.v) {
            LJIIJ(Boolean.TRUE, true);
        }
        ?? r02 = this.f7025m;
        if (r02 != 0 && r02.isPlaying()) {
            z = true;
        } else {
            z = false;
        }
        Iterator<C0CTK> it = this.w.iterator();
        while (it.hasNext()) {
            it.next().onPlayStatusChange(z);
        }
        ?? r03 = this.f7025m;
        if (r03 != 0 && r03.isPlaying()) {
            onResumePlay(null);
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayPrepare(String str) {
        PlayListener.DefaultImpls.onPlayPrepare(this, str);
    }

    public final void setAudioInterceptor(InterfaceC317820CRd interfaceC317820CRd) {
        this.b = interfaceC317820CRd;
    }

    public final void setClick2PlayInterceptor(Function1<? super Function0<Unit>, Unit> function1) {
        this.R = function1;
    }

    public final void setDetachHandler(InterfaceC330240CqJ interfaceC330240CqJ) {
        this.I = interfaceC330240CqJ;
    }

    public final void setForbidPlay(boolean z) {
        this.B = z;
    }

    public final void setIndicatorInfo(String str) {
        this.C = str;
    }

    public final void setLogAction(InterfaceC329470Cp4 interfaceC329470Cp4) {
        this.a = interfaceC329470Cp4;
    }

    public final void setOptPlayer(boolean z) {
        this.d = z;
    }

    public final void setPlayBlockClickListener(Function1<? super Boolean, Unit> function1) {
        this.z = function1;
    }

    public final void setPlayProgress(float f) {
        this.f7023J = f;
    }

    public final void setUseFillForVideoSize(boolean z) {
        this.f = z;
    }

    public final void setV4Head(boolean z) {
        this.c = z;
    }

    public final void setVideoType(String str) {
        this.e = str;
    }

    public final void setVideoExtraHeightProvider(Function0<Integer> function0) {
        this.S = function0;
        requestLayout();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    public final void LJJII(boolean z) {
        ?? r0 = this.f7025m;
        if (r0 != 0) {
            r0.pause();
        }
        this.P = z;
    }

    public final void setCollisionNegotiator(C329450Cp2 c329450Cp2) {
        this.A = c329450Cp2;
        if (c329450Cp2 != null && c329450Cp2.LIZ == null) {
            c329450Cp2.LIZIZ.add(this);
        }
    }

    public final void LIZLLL(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.E).contains(listener)) {
            ((ArrayList) this.E).add(listener);
        }
    }

    public final void LJ(InterfaceC329510Cp8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.F).contains(listener)) {
            ((ArrayList) this.F).add(listener);
        }
        LJIILJJIL(listener);
    }

    public final void LJFF(C0CTK reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        if (!this.w.contains(reporter)) {
            this.w.add(reporter);
        }
    }

    public final void LJIIL(boolean z) {
        this.q = z;
        Iterator<Function1<Boolean, Unit>> it = this.E.iterator();
        while (it.hasNext()) {
            it.next().invoke(Boolean.valueOf(z));
        }
    }

    public final void LJIILJJIL(InterfaceC329510Cp8 interfaceC329510Cp8) {
        if (this.Q) {
            if (interfaceC329510Cp8 == null) {
                Iterator<InterfaceC329510Cp8> it = this.F.iterator();
                while (it.hasNext()) {
                    it.next().LJII();
                }
                return;
            }
            interfaceC329510Cp8.LJII();
        }
    }

    public final void LJJIIJZLJL(boolean z) {
        Iterator<C0CTK> it = this.w.iterator();
        while (it.hasNext()) {
            it.next().LJIIJJI(z);
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onBuffering(boolean z) {
        PlayListener.DefaultImpls.onBuffering(this, z);
        if (z) {
            this.i.showLoading();
        } else {
            this.i.reset();
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayCompletedFirstTime(String str) {
        PlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
        if (LJIJ()) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0Cbo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onPlayProgressChange(100.0f);
            }
        }, 100L);
        LJJIIJ(true);
        LJJIJIIJI(false);
        LJJIIJZLJL(false);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayProgressChange(float f) {
        PlayListener.DefaultImpls.onPlayProgressChange(this, f);
        this.f7023J = f;
        Iterator<C0CTK> it = this.w.iterator();
        while (it.hasNext()) {
            it.next().onPlayProgressChange(f);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    private final void setIsMute(boolean z) {
        this.v = z;
        ?? r0 = this.f7025m;
        if (r0 != 0) {
            r0.toggleAudio(z);
        }
        boolean z2 = this.v;
        Iterator<C0CTK> it = this.w.iterator();
        while (it.hasNext()) {
            it.next().LJIL(z2);
        }
    }

    private final void setParentClip(boolean z) {
        ViewGroup viewGroup;
        if (getUseVideoFill()) {
            ViewParent parent = this.l.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                Lazy lazy = UIUtils.LIZ;
                UIUtils.LJ(viewGroup, z, AFLambdaS359S0000000_7.get$arr$(69));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0025  */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(boolean r3) {
        /*
            r2 = this;
            com.ss.android.videoshop.api.IVideoPlayListener$Stub r0 = r2.f7025m
            if (r0 == 0) goto L25
            boolean r0 = r0.isPlaying()
            r1 = 1
            if (r0 != r1) goto L25
        Lb:
            r2.LJIJI()
            com.ss.android.videoshop.api.IVideoPlayListener$Stub r0 = r2.f7025m
            if (r0 == 0) goto L15
            r0.pause()
        L15:
            if (r3 == 0) goto L24
            if (r1 == 0) goto L24
            X.0Cp0 r1 = r2.K
            if (r1 == 0) goto L24
            X.0Cp6 r0 = r1.LIZIZ
            if (r0 == 0) goto L24
            r0.LJ(r1)
        L24:
            return
        L25:
            r1 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock.LJJ(boolean):void");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    public final void LJJIIZ(float f) {
        String strLJII;
        ?? r1 = this.f7025m;
        if (r1 != 0) {
            r1.seek(f / 100.0f);
        }
        InterfaceC329470Cp4 interfaceC329470Cp4 = this.a;
        if (interfaceC329470Cp4 != null) {
            String fromEntrance = getFromEntrance();
            String str = this.e;
            if (str == null) {
                str = "";
            }
            C329630CpK c329630CpK = this.x;
            if (c329630CpK != null) {
                strLJII = c329630CpK.LJII();
            } else {
                strLJII = null;
            }
            interfaceC329470Cp4.LIZLLL(fromEntrance, str, strLJII);
        }
    }

    public final void LJJIJIIJI(boolean z) {
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService;
        if (!LJIILLIIL() && LiveUtil.INSTANCE.isLivePluginInstalled() && !this.q && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.toggleLiveAudio(z);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.playerblock.PlayerBlock", "com_bytedance_android_shopping_anchorv3_detail_widget_playerblock_PlayerBlock_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIL(C329630CpK c329630CpK) {
        C329430Cp0 c329430Cp0;
        InterfaceC329490Cp6 interfaceC329490Cp6;
        if (!this.H) {
            return;
        }
        Function1<? super Boolean, Unit> function1 = this.z;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(isPlaying()));
        }
        if (this.B) {
            return;
        }
        InterfaceC329470Cp4 interfaceC329470Cp4 = this.a;
        if (interfaceC329470Cp4 != null) {
            String str = this.C;
            boolean z = C329630CpK.LJ;
            interfaceC329470Cp4.LJIIJ(str, c329630CpK.LJIIIIZZ(null), c329630CpK.LJI());
        }
        setParentClip(false);
        if (isPlaying()) {
            if (this.q) {
                LJIJI();
                LJJIFFI();
                return;
            } else {
                Function0<Unit> function0 = this.p;
                if (function0 == null) {
                    return;
                }
                function0.invoke();
                return;
            }
        }
        if (!LJIILLIIL() && this.f7026t && (c329430Cp0 = this.K) != null && (interfaceC329490Cp6 = c329430Cp0.LIZIZ) != null && interfaceC329490Cp6.LIZJ(c329430Cp0)) {
            LJIIJ(null, false);
        }
        LJI();
        LJIJJ(this, true, false, null, 6);
        if (this.q) {
            return;
        }
        LJJIIZI();
    }

    public final void LJJIIJ(boolean z) {
        if (this.r == z) {
            return;
        }
        if (z) {
            this.l.setAlpha(0.0f);
            if (this.D && !this.q && !this.d) {
                this.k.setVisibility(0);
            } else {
                this.j.setVisibility(0);
                this.j.setAlpha(1.0f);
            }
        } else {
            this.l.setAlpha(1.0f);
            if (this.g) {
                this.j.setVisibility(4);
            } else {
                ViewPropertyAnimator viewPropertyAnimatorAlpha = this.j.animate().alpha(0.0f);
                viewPropertyAnimatorAlpha.setDuration(300L);
                viewPropertyAnimatorAlpha.setListener(new Animator.AnimatorListener() { // from class: X.0Cp5
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        this.a.j.setVisibility(4);
                    }
                });
                viewPropertyAnimatorAlpha.start();
            }
            this.k.setVisibility(8);
        }
        this.r = z;
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayCompleted(String str) {
        InterfaceC329490Cp6 interfaceC329490Cp6;
        PlayListener.DefaultImpls.onPlayCompleted(this, str);
        if (LJIJ()) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0Cbn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onPlayProgressChange(100.0f);
            }
        }, 100L);
        LJJIIJ(true);
        LJJIJIIJI(false);
        LJJIIJZLJL(false);
        C329430Cp0 c329430Cp0 = this.K;
        if (c329430Cp0 != null && (interfaceC329490Cp6 = c329430Cp0.LIZIZ) != null) {
            interfaceC329490Cp6.LJFF(c329430Cp0, true, false);
        }
        Iterator it = ((ArrayList) this.F).iterator();
        while (it.hasNext()) {
            InterfaceC329510Cp8 interfaceC329510Cp8 = (InterfaceC329510Cp8) it.next();
            interfaceC329510Cp8.onPlayCompleted();
            if (getUseVideoFill()) {
                interfaceC329510Cp8.LIZIZ(true);
            }
        }
        this.L = null;
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onRenderFirstFrame(String str) {
        InterfaceC329490Cp6 interfaceC329490Cp6;
        PlayListener.DefaultImpls.onRenderFirstFrame(this, str);
        C329430Cp0 c329430Cp0 = this.K;
        if (c329430Cp0 != null && (interfaceC329490Cp6 = c329430Cp0.LIZIZ) != null) {
            interfaceC329490Cp6.LIZ(c329430Cp0, true, false);
        }
        this.h.setVisibility(8);
        this.y = SystemClock.elapsedRealtime();
        LJJIIJ(false);
        LJJIIJZLJL(true);
        Iterator it = ((ArrayList) this.F).iterator();
        while (it.hasNext()) {
            InterfaceC329510Cp8 interfaceC329510Cp8 = (InterfaceC329510Cp8) it.next();
            interfaceC329510Cp8.onRenderFirstFrame();
            if (getUseVideoFill()) {
                interfaceC329510Cp8.LIZIZ(false);
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onResumePlay(String str) {
        InterfaceC329490Cp6 interfaceC329490Cp6;
        PlayListener.DefaultImpls.onResumePlay(this, str);
        C329430Cp0 c329430Cp0 = this.K;
        if (c329430Cp0 != null && (interfaceC329490Cp6 = c329430Cp0.LIZIZ) != null) {
            interfaceC329490Cp6.LIZ(c329430Cp0, true, false);
        }
        this.h.setVisibility(8);
        LJJIIJ(false);
        this.y = SystemClock.elapsedRealtime();
        LJJIIJZLJL(true);
        Iterator it = ((ArrayList) this.F).iterator();
        while (it.hasNext()) {
            InterfaceC329510Cp8 interfaceC329510Cp8 = (InterfaceC329510Cp8) it.next();
            interfaceC329510Cp8.LIZJ();
            if (getUseVideoFill()) {
                interfaceC329510Cp8.LIZIZ(false);
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onRetryOnError(String str, String str2) {
        PlayListener.DefaultImpls.onRetryOnError(this, str, str2);
        InterfaceC329470Cp4 interfaceC329470Cp4 = this.a;
        if (interfaceC329470Cp4 != null) {
            interfaceC329470Cp4.LIZJ(this.x, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Cov, X.0Cp0] */
    public final void LJIIZILJ(final InterfaceC329490Cp6 playerStateManager, final InterfaceC329440Cp1 callback) {
        Intrinsics.checkNotNullParameter(playerStateManager, "playerStateManager");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.K == null) {
            ?? r0 = new AbstractC329380Cov(playerStateManager) { // from class: X.0Cp0
                @Override // X.InterfaceC329310Coo
                public final boolean LIZIZ() {
                    return this.v;
                }

                @Override // X.InterfaceC329310Coo
                public final boolean isPlaying() {
                    return this.isPlaying();
                }

                @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                public final boolean LJ() {
                    this.LJI();
                    PlayerBlock.LJIJJ(this, false, false, null, 7);
                    return true;
                }

                @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                public final boolean LJIIIZ() {
                    this.LJJII(true);
                    this.LJIJI();
                    return true;
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
                @Override // X.InterfaceC329310Coo
                public final Object getPlayer() {
                    ?? r02 = this.f7025m;
                    if (r02 != 0) {
                        return r02.getPlayer();
                    }
                    return null;
                }

                @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                public final boolean LJFF(boolean z) {
                    PlayerBlock playerBlock = this;
                    if (playerBlock.v != z) {
                        playerBlock.LJIIJ(null, false);
                        return true;
                    }
                    return true;
                }

                @Override // X.AbstractC329380Cov
                public final void LJIIJ(boolean z, boolean z2) {
                    super.LJIIJ(z, z2);
                    if (z2) {
                        callback.LIZIZ();
                    }
                }

                @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                public final Boolean LJII(Boolean bool, boolean z) {
                    Boolean boolLIZ = callback.LIZ(bool, this.L, z);
                    if (boolLIZ != null) {
                        return Boolean.valueOf(boolLIZ.booleanValue());
                    }
                    Boolean bool2 = this.L;
                    Boolean bool3 = Boolean.TRUE;
                    if (Intrinsics.areEqual(bool2, bool3) && bool == null) {
                        return bool3;
                    }
                    if (!this.LJI) {
                        if (ECExperiments.LJIIZILJ()) {
                            if (callback.isFullScreen()) {
                            }
                        } else if (callback.isExpanded()) {
                            return null;
                        }
                        return bool3;
                    }
                    return null;
                }
            };
            playerStateManager.LIZIZ(r0);
            this.K = r0;
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayFailed(String str, String str2) {
        PlayListener.DefaultImpls.onPlayFailed(this, str, str2);
        InterfaceC329470Cp4 interfaceC329470Cp4 = this.a;
        if (interfaceC329470Cp4 != null) {
            interfaceC329470Cp4.LIZIZ(this.x, str2);
        }
        ECHostUIService.INSTANCE.showToast(getContext(), C333640Cvn.LIZJ(R.string.__res_0x7f1182de), false, false);
    }

    public final void LJII(Boolean bool, Boolean bool2) {
        int i;
        ImageView imageView = this.h;
        Boolean bool3 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool3)) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        this.L = bool2;
        setIsMute(Intrinsics.areEqual(bool2, bool3));
        LJI();
        LJIJJ(this, false, false, null, 7);
    }

    public final void LJIILIIL(Integer num, boolean z) {
        int iLIZIZ;
        this.c = z;
        if (z) {
            if (num != null) {
                iLIZIZ = num.intValue();
            } else {
                iLIZIZ = C357840Dtj.LIZIZ(79);
            }
            this.h.setBackgroundResource(R.drawable.__res_0x7f081ada);
            ImageView imageView = this.h;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = iLIZIZ;
            layoutParams.height = iLIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    public final void LJIJJLI(boolean z, boolean z2) {
        ?? r0;
        if (this.v) {
            return;
        }
        if (z || ((r0 = this.f7025m) != 0 && r0.isPlaying())) {
            if (z2) {
                C329450Cp2 c329450Cp2 = this.A;
                if (c329450Cp2 != null) {
                    c329450Cp2.LIZ(this);
                    return;
                }
                return;
            }
            C329450Cp2 c329450Cp22 = this.A;
            if (c329450Cp22 == null) {
                return;
            }
            c329450Cp22.LIZIZ(this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    public final void LJIIJ(Boolean bool, boolean z) {
        InterfaceC329470Cp4 interfaceC329470Cp4;
        boolean z2 = !this.v;
        this.v = z2;
        ?? r0 = this.f7025m;
        if (r0 != 0) {
            r0.toggleAudio(z2);
        }
        LJIJJLI(false, false);
        boolean z3 = this.v;
        Iterator<C0CTK> it = this.w.iterator();
        while (it.hasNext()) {
            it.next().LJIL(z3);
        }
        if (z && (interfaceC329470Cp4 = this.a) != null) {
            interfaceC329470Cp4.LJIIJJI(this.v);
        }
        C329430Cp0 c329430Cp0 = this.K;
        if (c329430Cp0 != null) {
            boolean z4 = this.v;
            if (bool != null) {
                z = bool.booleanValue();
            }
            c329430Cp0.LJIIJ(z4, z);
        }
        if (!this.v) {
            LJJIJIIJI(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Function0<Integer> function0 = this.S;
        if (function0 != null) {
            int iIntValue = function0.invoke().intValue();
            int size = View.MeasureSpec.getSize(i2);
            int size2 = View.MeasureSpec.getSize(i);
            FrameLayout frameLayout = this.l;
            frameLayout.getLayoutParams().width = size2;
            frameLayout.getLayoutParams().height = size + iIntValue;
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = -iIntValue;
            }
        } else {
            ViewGroup.LayoutParams layoutParams2 = this.l.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = -1;
                layoutParams2.height = -1;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPausePlay(String str, boolean z) {
        InterfaceC329490Cp6 interfaceC329490Cp6;
        PlayListener.DefaultImpls.onPausePlay(this, str, z);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        InterfaceC329470Cp4 interfaceC329470Cp4 = this.a;
        if (interfaceC329470Cp4 != null) {
            interfaceC329470Cp4.LJ(jElapsedRealtime - this.y, getFromEntrance());
        }
        this.y = jElapsedRealtime;
        LJJIII();
        this.h.setVisibility(0);
        Iterator it = ((ArrayList) this.F).iterator();
        while (it.hasNext()) {
            InterfaceC329510Cp8 interfaceC329510Cp8 = (InterfaceC329510Cp8) it.next();
            interfaceC329510Cp8.LIZ();
            if (getUseVideoFill()) {
                interfaceC329510Cp8.LIZIZ(true);
            }
        }
        C329430Cp0 c329430Cp0 = this.K;
        if (c329430Cp0 != null && (interfaceC329490Cp6 = c329430Cp0.LIZIZ) != null) {
            interfaceC329490Cp6.LJFF(c329430Cp0, this.P, false);
        }
        this.P = true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    public final void LJJI(boolean z, boolean z2, boolean z3) {
        String str;
        if (z) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "picture";
        }
        if (Intrinsics.areEqual(this.u, str)) {
            return;
        }
        this.u = str;
        boolean z4 = false;
        if (z) {
            if (!this.f7026t && this.s && !z3) {
                LJI();
                LJIJJ(this, false, !z2, null, 5);
                return;
            }
            return;
        }
        if (!this.f7026t) {
            ?? r0 = this.f7025m;
            if (r0 != 0 && r0.isPlaying()) {
                z4 = true;
            }
            this.s = z4;
        }
        LJJIFFI();
        LJIJI();
    }

    public static void LJIJJ(PlayerBlock playerBlock, boolean z, boolean z2, String str, int i) {
        String str2;
        String strLJIIIIZZ;
        Integer numLJI;
        String str3;
        String fromEntrance = str;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        String strLJII = null;
        if ((i & 4) != 0) {
            fromEntrance = null;
        }
        playerBlock.getClass();
        if (z) {
            str2 = "click_button";
        } else if (z2) {
            str2 = "click_tab";
        } else {
            str2 = "auto";
        }
        InterfaceC329470Cp4 interfaceC329470Cp4 = playerBlock.a;
        if (interfaceC329470Cp4 != null) {
            if (fromEntrance == null) {
                fromEntrance = playerBlock.getFromEntrance();
            }
            C329630CpK c329630CpK = playerBlock.x;
            if (c329630CpK != null) {
                boolean z3 = C329630CpK.LJ;
                strLJIIIIZZ = c329630CpK.LJIIIIZZ(null);
            } else {
                strLJIIIIZZ = null;
            }
            C329630CpK c329630CpK2 = playerBlock.x;
            if (c329630CpK2 != null) {
                numLJI = c329630CpK2.LJI();
            } else {
                numLJI = null;
            }
            C329630CpK c329630CpK3 = playerBlock.x;
            if (c329630CpK3 != null) {
                str3 = c329630CpK3.LIZLLL;
                strLJII = c329630CpK3.LJII();
            } else {
                str3 = null;
            }
            interfaceC329470Cp4.LJII(fromEntrance, str2, strLJIIIIZZ, numLJI, str3, strLJII);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PlayerBlock(Context context, AttributeSet attributeSet, InterfaceC329470Cp4 interfaceC329470Cp4, boolean z, boolean z2, boolean z3, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        interfaceC329470Cp4 = (i & 8) != 0 ? null : interfaceC329470Cp4;
        z = (i & 64) != 0 ? false : z;
        z2 = (i & 256) != 0 ? false : z2;
        z3 = (i & 512) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = interfaceC329470Cp4;
        this.b = null;
        this.c = false;
        this.d = z;
        this.e = null;
        this.f = z2;
        this.g = z3;
        this.n = AVScene.CONTENT_DEFAULT;
        this.r = true;
        this.s = true;
        this.f7026t = true;
        this.u = "unknown";
        this.w = new LinkedHashSet();
        this.y = -1L;
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = PlayerViewScene.SCENE_OTHERS;
        this.H = true;
        this.M = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(264));
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 172));
        this.f7024O = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 171));
        this.P = true;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0cbe, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zhl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.blx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ECDraweeView eCDraweeView = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.j = eCDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b1q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4cf_res_0x7f0ac50b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.l = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pwm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ECStatusView eCStatusView = (ECStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.i = eCStatusView;
        eCStatusView.setEmptyViewAndErrorView(context, null, null);
        imageView.setVisibility(0);
        if (this.d) {
            eCDraweeView.setAdjustMode(0);
            ViewGroup.LayoutParams layoutParams = eCDraweeView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
            eCDraweeView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    public static void LJIIIZ(final PlayerBlock playerBlock, final C329630CpK c329630CpK, ECUrlModel eCUrlModel, boolean z, AVScene aVScene, ECPlayerOptions eCPlayerOptions, Function0 function0, int i) {
        final List<String> urlList;
        Object obj;
        ?? r0;
        Function0 function02 = function0;
        ECPlayerOptions playerOptions = eCPlayerOptions;
        AVScene scene = aVScene;
        boolean z2 = z;
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            scene = AVScene.CONTENT_DEFAULT;
        }
        if ((i & 16) != 0) {
            playerOptions = new ECPlayerOptions(false, false, 0, 0, 0, false, false, false, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME, null);
        }
        List<String> urlList2 = null;
        if ((i & 32) != 0) {
            function02 = null;
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(playerOptions, "playerOptions");
        playerBlock.x = c329630CpK;
        playerBlock.o = eCUrlModel;
        playerBlock.n = scene;
        playerBlock.D = z2;
        if (z2) {
            playerBlock.j.setVisibility(8);
        }
        if (c329630CpK != null) {
            playerBlock.x = c329630CpK;
            if (ECSettingKeys.getPDP_OPT_REPLAY_VIDEO() > 0 && (r0 = playerBlock.f7025m) != 0) {
                r0.bindVideoData(c329630CpK, playerOptions);
            } else {
                PlayAbilityUtil playAbilityUtil = PlayAbilityUtil.LIZ;
                FrameLayout frameLayout = playerBlock.l;
                PlayerViewScene playerViewScene = playerBlock.G;
                AVScene aVScene2 = playerBlock.n;
                playAbilityUtil.getClass();
                final IPlayAbility iPlayAbilityLIZIZ = PlayAbilityUtil.LIZIZ(c329630CpK, frameLayout, playerViewScene, aVScene2, playerOptions);
                if (iPlayAbilityLIZIZ != null) {
                    iPlayAbilityLIZIZ.addListener(playerBlock);
                    if (BusinessSample.LJJII() != 0) {
                        TimonTransmit.android_view_View_post(playerBlock, new Runnable() { // from class: X.0Cp3
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
                            /* JADX WARN: Type inference failed for: r0v16, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
                            @Override // java.lang.Runnable
                            public final void run() {
                                ECVideoPlayerView eCVideoPlayerView;
                                Object value;
                                Object value2;
                                ?? r02;
                                ECVideoPlayerView eCVideoPlayerView2;
                                PlayerBlock playerBlock2 = this.a;
                                playerBlock2.getClass();
                                int iLJJII = BusinessSample.LJJII();
                                if (iLJJII != 1) {
                                    if (iLJJII == 2 && (r02 = playerBlock2.f7025m) != 0) {
                                        r02.attachParent();
                                        View view = r02.view();
                                        if ((view instanceof ECVideoPlayerView) && (eCVideoPlayerView2 = (ECVideoPlayerView) view) != null) {
                                            eCVideoPlayerView2.preRender();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                ?? r03 = playerBlock2.f7025m;
                                if (r03 == 0) {
                                    return;
                                }
                                r03.attachParent();
                                View view2 = r03.view();
                                if (!(view2 instanceof ECVideoPlayerView) || (eCVideoPlayerView = (ECVideoPlayerView) view2) == null) {
                                    return;
                                }
                                Object hostSettings = 64;
                                if (OptSettingManager.autoAnalysisChangedConfig()) {
                                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_pdp_video_preload_size", hostSettings, true)) == null) {
                                        value2 = hostSettings;
                                    }
                                    hostSettings = OptSettingManager.getHostSettings("iesec_pdp_video_preload_size", value2, hostSettings);
                                } else {
                                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_pdp_video_preload_size", hostSettings, true)) != null) {
                                        hostSettings = value;
                                    }
                                }
                                eCVideoPlayerView.preLoad(((Number) hostSettings).intValue());
                            }
                        });
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(playerBlock, new View.OnClickListener() { // from class: com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock$prepare$1$2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, PlayerBlock$prepare$1$2.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(PlayerBlock$prepare$1$2 playerBlock$prepare$1$2, View view) {
                            String simpleName;
                            if (iPlayAbilityLIZIZ.isPlaying()) {
                                playerBlock.LJIL(c329630CpK);
                            } else {
                                PlayerBlock playerBlock2 = playerBlock;
                                ALambdaS532S0200000_7 aLambdaS532S0200000_7 = new ALambdaS532S0200000_7(playerBlock2, c329630CpK, 35);
                                Function1<? super Function0<Unit>, Unit> function1 = playerBlock2.R;
                                if (function1 == null) {
                                    aLambdaS532S0200000_7.invoke();
                                } else {
                                    function1.invoke(aLambdaS532S0200000_7);
                                }
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(playerBlock$prepare$1$2.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.playerblock.PlayerBlock$prepare$1$2", "com_bytedance_android_shopping_anchorv3_detail_widget_playerblock_PlayerBlock$prepare$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    obj = iPlayAbilityLIZIZ;
                } else {
                    obj = null;
                }
                playerBlock.f7025m = (IVideoPlayListener.Stub) obj;
            }
        }
        if (eCUrlModel != null) {
            urlList = eCUrlModel.getUrlList();
        } else {
            urlList = null;
        }
        if (C331160Crn.LIZJ && urlList != null && (!urlList.isEmpty())) {
            ECDraweeView eCDraweeView = playerBlock.j;
            final String value = ImagePosition.GOODS_HEADER.getValue();
            final ALambdaS532S0200000_7 aLambdaS532S0200000_7 = new ALambdaS532S0200000_7(playerBlock, (PlayerBlock) function02, (Function0<Unit>) 33);
            ImageExtensionsKt.LJIJ(eCDraweeView, urlList, null, null, null, null, null, null, new C331150Crm(urlList, value, aLambdaS532S0200000_7) { // from class: X.0Cp7
            }, true, null, AFLambdaS359S0000000_7.get$arr$(68), null, null);
            return;
        }
        ECDraweeView eCDraweeView2 = playerBlock.j;
        ECUrlModel eCUrlModel2 = playerBlock.o;
        if (eCUrlModel2 != null) {
            urlList2 = eCUrlModel2.getUrlList();
        }
        ECFrescoHelper.bindImage(eCDraweeView2, eCUrlModel2, new C331150Crm((List) urlList2, ImagePosition.GOODS_HEADER.getValue(), (Function0) new ALambdaS532S0200000_7(playerBlock, (PlayerBlock) function02, (Function0<Unit>) 34), false, 24));
    }
}
