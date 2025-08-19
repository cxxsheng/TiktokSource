package com.ss.android.ugc.aweme.dsp.minibar;

import X.AbstractC618200O6l;
import X.C0E4J;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.C18RH;
import X.C2191661AjJ;
import X.C2192401AkV;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2194621Ao5;
import X.C2195581Apd;
import X.C2198481AuJ;
import X.C2198491AuK;
import X.InterfaceC2195061Aon;
import X.InterfaceC2195121Aot;
import X.InterfaceC2199061AvF;
import X.ViewOnClickListenerC1234604lZ;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import Y.AUListenerS228S0100000_46;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.facebook.drawee.view.SimpleDraweeView;
import com.luna.biz.entitlement.bean.SubsInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarView;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class MinibarView extends AbstractC618200O6l implements InterfaceC2199061AvF, IMusicQueueListener, InterfaceC2195121Aot {
    public final LinearInterpolator A;
    public final LinearOutSlowInInterpolator B;
    public final AUListenerS228S0100000_46 C;
    public final AUListenerS228S0100000_46 D;
    public final C2198481AuJ E;
    public final C2198491AuK F;

    /* renamed from: t, reason: collision with root package name */
    public Map<Integer, View> f9599t;
    public boolean u;
    public final ValueAnimator v;
    public final ValueAnimator w;
    public boolean x;
    public boolean y;
    public float z;

    @Override // X.InterfaceC2195121Aot
    public final void HI0() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView
    public final boolean isShowing() {
        return this.u;
    }

    @Override // X.InterfaceC2195121Aot
    public final void oP() {
        E1();
    }

    @Override // X.InterfaceC2195121Aot
    public final void tZ0() {
        E1();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Lazy<VipRefresher> lazy = VipRefresher.f;
        C2191661AjJ.LIZ().LIZJ(this);
    }

    public final void E1() {
        TextView textView = (TextView) D1(R.id._1jp_res_0x7f0ab345);
        if (textView != null) {
            String string = (String) C2192401AkV.LIZ(new ALambdaS877S0100000_46(this, 373), null);
            if (string == null) {
                string = getContext().getString(R.string.__res_0x7f115719);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView.setText(string);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        C2191661AjJ.LIZ().LJIIJ(this);
        this.v.removeUpdateListener(this.C);
        TimonTransmit.android_animation_Animator_removeListener(this.v, this.E);
        this.w.removeUpdateListener(this.D);
        TimonTransmit.android_animation_Animator_removeListener(this.w, this.F);
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView
    public final void hide() {
        if (this.u) {
            this.u = false;
            if (!this.y) {
                this.y = true;
                if (this.v.isStarted()) {
                    this.v.cancel();
                }
                this.w.setDuration(200L);
                this.w.setInterpolator(this.A);
                this.w.removeUpdateListener(this.D);
                TimonTransmit.android_animation_Animator_removeListener(this.w, this.F);
                this.w.addUpdateListener(this.D);
                TimonTransmit.android_animation_Animator_addListener(this.w, this.F);
                this.w.start();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView
    public final void show() {
        if (this.u) {
            return;
        }
        this.u = true;
        if (!this.x) {
            this.x = true;
            if (this.w.isStarted()) {
                this.w.cancel();
            }
            this.v.setDuration(333L);
            this.v.setInterpolator(this.B);
            this.v.removeUpdateListener(this.C);
            TimonTransmit.android_animation_Animator_removeListener(this.v, this.E);
            this.v.addUpdateListener(this.C);
            TimonTransmit.android_animation_Animator_addListener(this.v, this.E);
            this.v.start();
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    @Override // com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView
    public void setGuideUseClickListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        View viewD1 = D1(R.id.p_2_res_0x7f0a6c32);
        if (viewD1 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewD1, new ViewOnClickListenerC1234604lZ(onClickListener));
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView
    public void setPlayButtonClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        View viewD1 = D1(R.id.mhu);
        if (viewD1 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewD1, new ViewOnClickListenerC1234604lZ(listener));
        }
    }

    @Override // X.AbstractC618200O6l, com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView
    public void setPlayListClickListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        View viewD1 = D1(R.id.mhw);
        if (viewD1 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewD1, new ViewOnClickListenerC1234604lZ(onClickListener));
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView
    public final void showPlayList(boolean z) {
        int i;
        ImageView imageView = (ImageView) D1(R.id.mhw);
        if (imageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    public final View D1(int i) {
        if (this.f9599t == null) {
            this.f9599t = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f9599t.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.f9599t.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC618200O6l, com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.min122.MinibarView", "com_ss_android_ugc_aweme_dsp_minibar_MinibarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView
    public final void updatePlaybackButton(boolean z) {
        ImageView imageView = (ImageView) D1(R.id.mhu);
        if (imageView != null) {
            if (z) {
                imageView.setImageResource(R.drawable.__res_0x7f082a8c);
                imageView.setContentDescription(imageView.getResources().getString(R.string.__res_0x7f115742));
            } else {
                imageView.setImageResource(R.drawable.__res_0x7f082a8e);
                imageView.setContentDescription(imageView.getResources().getString(R.string.__res_0x7f115744));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView
    public final void bind(C2194521Anv dataSource) {
        Boolean boolValueOf;
        Track track;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        TrackPlayable trackPlayableLIZIZ = C2194621Ao5.LIZIZ(dataSource);
        if (trackPlayableLIZIZ != null && (track = trackPlayableLIZIZ.getTrack()) != null) {
            boolValueOf = Boolean.valueOf(track.getOnlyVipPlayable());
        } else {
            boolValueOf = null;
        }
        setMIsVipPlayOnly(boolValueOf);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) D1(R.id._03x_res_0x7f0ab02d);
        if (simpleDraweeView != null) {
            simpleDraweeView.setImageURI(Uri.parse(dataSource.getCoverUrl()));
        }
        TextView textView = (TextView) D1(R.id._1kt_res_0x7f0ab372);
        if (textView != null) {
            textView.setText(dataSource.getSongName());
        }
        String str = dataSource.LJIIIIZZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            String str3 = dataSource.LJIIIZ;
            if (str3 != null) {
                str2 = str3;
            }
            str = str2;
        }
        TextView textView2 = (TextView) D1(R.id._1id_res_0x7f0ab311);
        if (textView2 != null) {
            textView2.setText(str);
        }
        PieProgressBar pieProgressBar = (PieProgressBar) D1(R.id.tdc);
        if (pieProgressBar != null) {
            pieProgressBar.j = 0;
            pieProgressBar.postInvalidate();
        }
        E1();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View.OnClickListener viewOnClickListenerC1234604lZ = new ViewOnClickListenerC1234604lZ(onClickListener);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            viewOnClickListenerC1234604lZ = new C0E4J(this, viewOnClickListenerC1234604lZ);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            viewOnClickListenerC1234604lZ = new OnClickListenerDelegate(this, viewOnClickListenerC1234604lZ);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(viewOnClickListenerC1234604lZ);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MinibarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC2195121Aot
    public final void cW(SubsInfo oldState, SubsInfo newState) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        E1();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        super.onMeasure(i, i2);
        this.z = getMeasuredHeight();
    }

    @Override // com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView
    public final void updatePlaybackTime(long j, long j2) {
        if (this.u && j2 > 0) {
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((int) ((j * 100) / j2), 100);
            PieProgressBar pieProgressBar = (PieProgressBar) D1(R.id.tdc);
            if (pieProgressBar != null) {
                pieProgressBar.j = iCoerceAtMost;
                pieProgressBar.postInvalidate();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.1AuJ] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.1AuK] */
    public MinibarView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f9599t = new LinkedHashMap();
        this.v = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.w = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.A = new LinearInterpolator();
        this.B = new LinearOutSlowInInterpolator();
        this.C = new AUListenerS228S0100000_46(this, 9);
        this.D = new AUListenerS228S0100000_46(this, 10);
        this.E = new Animator.AnimatorListener() { // from class: X.1AuJ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                MinibarView minibarView = this.a;
                minibarView.x = false;
                minibarView.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setVisibility(0);
            }
        };
        this.F = new Animator.AnimatorListener() { // from class: X.1AuK
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setVisibility(8);
                this.a.y = false;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2458, this, true);
    }
}
