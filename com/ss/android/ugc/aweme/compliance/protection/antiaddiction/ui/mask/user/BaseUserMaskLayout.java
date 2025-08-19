package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user;

import X.C01VX;
import X.C0XNL;
import X.C1025640cgh;
import X.C1314590kCk;
import X.C1316600kFz;
import X.C1316620kG1;
import X.C1316680kG7;
import X.C1316760kGF;
import X.C1319130kK4;
import X.C1319160kK7;
import X.C1325440kUF;
import X.C13S7;
import X.C13ZW;
import X.C2160908Rw;
import X.C2227308hI;
import X.C299240BhP;
import X.C959510ay2;
import X.InterfaceC1321880kOV;
import X.InterfaceC1662260tFV;
import X.InterfaceC20076613aD;
import X.InterfaceC20091213cZ;
import Y.AActionS589S0100000_28;
import Y.ACListenerS28S0300000_28;
import Y.ACListenerS3S0400000_4;
import Y.ACListenerS6S0300000_4;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.user.UserMaskScene;
import com.ss.android.ugc.aweme.compliance.protection.CommonFallbackSettings;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.xiaomi.push.BuildConfig;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public abstract class BaseUserMaskLayout extends FrameLayout implements InterfaceC1321880kOV {
    public static final /* synthetic */ int x = 0;
    public final View a;
    public final RadiusLayout b;
    public final FrameLayout c;
    public final CoverImageView d;
    public final DuxTextView e;
    public final DuxTextView f;
    public final RadiusLayout g;
    public final ConstraintLayout h;
    public final DuxTextView i;
    public final AppCompatButton j;
    public final AppCompatButton k;
    public final AppCompatButton l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtLoadingLayout f9247m;
    public boolean n;
    public final C1319160kK7 o;
    public C1316760kGF p;
    public Aweme q;
    public C2160908Rw r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public final Disposable f9248t;
    public final Lazy u;
    public final Lazy v;
    public final C1319130kK4 w;

    public abstract void LIZIZ();

    public abstract int LJII();

    public abstract void LJIIJ(boolean z);

    public abstract void LJIIJJI(int i, int i2, Aweme aweme);

    public final DmtLoadingLayout getLoadingView() {
        return this.f9247m;
    }

    public final DuxTextView getMainTitle() {
        return this.e;
    }

    public final ConstraintLayout getOperateFrame() {
        return this.h;
    }

    public final AppCompatButton getRestIgnoreBtn() {
        return this.l;
    }

    public final View getRoot() {
        return this.a;
    }

    public final DuxTextView getRouteBtn() {
        return this.i;
    }

    public final AppCompatButton getSleepIgnoreBtn() {
        return this.k;
    }

    public final AppCompatButton getSleepRemindLaterBtn() {
        return this.j;
    }

    public final DuxTextView getSubTitle() {
        return this.f;
    }

    public final RadiusLayout getTitleBgMask() {
        return this.g;
    }

    public final FrameLayout getVideoContainer() {
        return this.c;
    }

    public final CoverImageView getVideoCover() {
        return this.d;
    }

    public final RadiusLayout getVideoFrame() {
        return this.b;
    }

    public C1316760kGF getCurrentModel() {
        C1316760kGF c1316760kGF = this.p;
        Intrinsics.checkNotNull(c1316760kGF);
        return c1316760kGF;
    }

    @Override // X.InterfaceC1321880kOV
    public ViewGroup getView() {
        ALog.i("BaseUserMaskLayout", "getView");
        return this;
    }

    public final int getStatusBarHeight() {
        return ((Number) this.v.getValue()).intValue();
    }

    public final void LJIIIZ() {
        C1316760kGF c1316760kGF = this.p;
        if (c1316760kGF != null) {
            this.j.setText(LJIIIIZZ(c1316760kGF.LJFF.LIZLLL));
        }
    }

    public void release() {
        UserMaskScene userMaskScene;
        ViewGroup viewGroup;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ALog.i("BaseUserMaskLayout", BuildConfig.BUILD_TYPE);
        this.r = null;
        C1316760kGF c1316760kGF = this.p;
        if (c1316760kGF != null && (lifecycleOwner = c1316760kGF.LIZIZ) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this.w);
        }
        Disposable disposable = this.s;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        Disposable disposable2 = this.f9248t;
        if (disposable2 != null && !disposable2.isDisposed()) {
            disposable2.dispose();
        }
        C1319160kK7 c1319160kK7 = this.o;
        InterfaceC1662260tFV interfaceC1662260tFV = c1319160kK7.LJ;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.LJIIIZ(null);
        }
        InterfaceC1662260tFV interfaceC1662260tFV2 = c1319160kK7.LJ;
        if (interfaceC1662260tFV2 != null) {
            interfaceC1662260tFV2.release();
        }
        c1319160kK7.LJ = null;
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        }
        C1316760kGF c1316760kGF2 = this.p;
        if (c1316760kGF2 != null && (userMaskScene = c1316760kGF2.LIZ) != null) {
            int i = C1316680kG7.LIZ[userMaskScene.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    C1316620kG1.LIZIZ = null;
                    return;
                }
                return;
            }
            C1316620kG1.LIZ = null;
        }
    }

    @Override // X.InterfaceC1321880kOV
    public final void LIZLLL() {
        boolean z;
        C1314590kCk c1314590kCk;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPlay: ");
        if (this.q != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALog.i("BaseUserMaskLayout", StringBuilderCache.release(sb));
        this.n = true;
        Aweme aweme = this.q;
        if (aweme != null) {
            Intrinsics.checkNotNull(aweme);
            Video video = aweme.getVideo();
            if (video != null) {
                Pair pairLIZ = C1025640cgh.LIZ(getContext(), video, this.a.getHeight());
                if (pairLIZ != null) {
                    int iIntValue = ((Number) pairLIZ.getFirst()).intValue();
                    int iIntValue2 = ((Number) pairLIZ.getSecond()).intValue();
                    if (iIntValue > 0 && iIntValue2 > 0) {
                        UIUtils.updateLayout(this.c, iIntValue, iIntValue2);
                        UIUtils.updateLayout(this.d, iIntValue, iIntValue2);
                        LJIIJJI(iIntValue, iIntValue2, aweme);
                    }
                }
            }
            C1319160kK7 c1319160kK7 = this.o;
            Aweme aweme2 = this.q;
            Intrinsics.checkNotNull(aweme2);
            C1316760kGF c1316760kGF = this.p;
            if (c1316760kGF == null || (c1314590kCk = c1316760kGF.LJI) == null) {
                c1314590kCk = new C1314590kCk(true, true);
            }
            c1319160kK7.getClass();
            Intrinsics.checkNotNullParameter(aweme2, "aweme");
            InterfaceC20076613aD interfaceC20076613aDLIZ = C1325440kUF.LIZ(aweme2, "user_mask");
            C13ZW c13zwLJ = interfaceC20076613aDLIZ.LJ();
            if (c13zwLJ != null) {
                c13zwLJ.LIZIZ = c1314590kCk.LIZ;
            }
            ALog.i("UserMaskSimplePlayer", "startPlay");
            InterfaceC1662260tFV interfaceC1662260tFV = c1319160kK7.LJ;
            if (interfaceC1662260tFV != null) {
                interfaceC1662260tFV.LIZ(interfaceC20076613aDLIZ);
            }
            LJIIJ(true);
            return;
        }
        LJIIJ(false);
    }

    public static String LJIIIIZZ(String str) {
        int iLIZ = C1316600kFz.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iLIZ);
        sb.append("分钟");
        return StringsKt__StringsJVMKt.replace$default(str, "{}", StringBuilderCache.release(sb), false, 4, (Object) null);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.mas.us.BaseUserMaskLayout", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_mask_user_BaseUserMaskLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LJFF(C1316760kGF model) {
        Intrinsics.checkNotNullParameter(model, "model");
        DuxTextView duxTextView = this.i;
        duxTextView.setText(model.LJFF.LIZ);
        C299240BhP.LIZJ(duxTextView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS3S0400000_4(duxTextView, duxTextView, model, this, 1));
        if (model.LJ.LIZ) {
            AppCompatButton appCompatButton = this.j;
            ViewExtensionsKt.LJIIIIZZ(appCompatButton);
            appCompatButton.setText(LJIIIIZZ(model.LJFF.LIZLLL));
            C299240BhP.LIZIZ(appCompatButton);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatButton, new ACListenerS28S0300000_28(appCompatButton, this, model, 2));
            AppCompatButton appCompatButton2 = this.k;
            ViewExtensionsKt.LJIIIIZZ(appCompatButton2);
            appCompatButton2.setText(model.LJFF.LJ);
            C299240BhP.LIZIZ(appCompatButton2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatButton2, new ACListenerS6S0300000_4(appCompatButton2, this, model, 25));
            return;
        }
        AppCompatButton appCompatButton3 = this.l;
        ViewExtensionsKt.LJIIIIZZ(appCompatButton3);
        appCompatButton3.setText(model.LJFF.LJ);
        C299240BhP.LIZIZ(appCompatButton3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatButton3, new ACListenerS6S0300000_4(appCompatButton3, this, model, 24));
    }

    public void LJI(C1316760kGF model) {
        Intrinsics.checkNotNullParameter(model, "model");
        DuxTextView duxTextView = this.e;
        duxTextView.setText(model.LJFF.LIZIZ);
        C299240BhP.LIZJ(duxTextView);
        DuxTextView duxTextView2 = this.f;
        duxTextView2.setText(model.LJFF.LIZJ);
        C299240BhP.LIZJ(duxTextView2);
        if (model.LIZ == UserMaskScene.PREVIEW) {
            DuxTextView duxTextView3 = this.e;
            duxTextView3.setMaxWidth(duxTextView3.getMaxWidth() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 35, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    public void LIZ(C1316760kGF model, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (z) {
            DuxTextView duxTextView = this.i;
            LayoutParamExtensionsKt.LJII(LayoutParamExtensionsKt.LIZIZ(duxTextView) + getStatusBarHeight(), duxTextView);
        }
    }

    public final void LJ(Aweme aweme, C1316760kGF c1316760kGF) {
        UrlModel originCover;
        this.q = aweme;
        long jLIZLLL = ((C959510ay2) CommonFallbackSettings.LIZIZ.getValue()).LIZLLL();
        if (c1316760kGF.LJI.LIZIZ && jLIZLLL > 0) {
            C13S7.LJIIJ(jLIZLLL, aweme);
        }
        Video video = aweme.getVideo();
        if (video != null && (originCover = video.getOriginCover()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(originCover));
            lightenImageRequestBuilderLoad.into(this.d);
            lightenImageRequestBuilderLoad.display();
        }
        C2160908Rw c2160908Rw = this.r;
        if (c2160908Rw != null) {
            c2160908Rw.LIZ();
        }
    }

    public final void LIZJ(final C1316760kGF model, C2160908Rw actionListener) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        this.p = model;
        this.r = actionListener;
        model.LIZIZ.getLifecycle().addObserver(this.w);
        final C1319160kK7 c1319160kK7 = this.o;
        c1319160kK7.getClass();
        InterfaceC1662260tFV interfaceC1662260tFVCreatePlayer = C01VX.LIZ().createPlayer();
        interfaceC1662260tFVCreatePlayer.LIZLLL(new InterfaceC20091213cZ() { // from class: X.0kK9
            @Override // X.InterfaceC20091213cZ
            public final /* synthetic */ Surface getSurface() {
                return null;
            }

            @Override // X.InterfaceC20091213cZ
            public final boolean isUseTextureViewDirectly() {
                return true;
            }

            @Override // X.InterfaceC20091213cZ
            public final /* synthetic */ boolean useForSharePlayer() {
                return false;
            }

            @Override // X.InterfaceC20091213cZ
            public final FrameLayout getPlayViewContainer() {
                return c1319160kK7.LIZIZ;
            }
        });
        interfaceC1662260tFVCreatePlayer.LJIIIZ(new IPlayListener() { // from class: X.0kKK
            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                IPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                IPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                IPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                IPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                IPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                IPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayCompleted(String str) {
                IPlayListener.CC.$default$onPlayCompleted(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                IPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                IPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                IPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                IPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayPrepare(String str) {
                IPlayListener.CC.$default$onPlayPrepare(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                IPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                IPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                IPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                IPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                IPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlaying(String str) {
                IPlayListener.CC.$default$onPlaying(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
            public final /* synthetic */ void onPreRenderReady(String str) {
                OnPreRenderListener.CC.$default$onPreRenderReady(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                IPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                IPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                IPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                IPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                IPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                IPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                IPlayListener.CC.$default$onSeekStart(this, str, i, f);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                IPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                IPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
                ALog.i("UserMaskSimplePlayer", "onPlayFailed");
                View view = c1319160kK7.LIZLLL;
                if (view != null) {
                    ViewExtensionsKt.makeGone(view);
                }
                DmtToast.makeNeutralToast(c1319160kK7.LIZ, "网络不给力").show();
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                ALog.i("UserMaskSimplePlayer", "onRenderFirstFrame");
                C1319160kK7 c1319160kK72 = c1319160kK7;
                c1319160kK72.LJFF = true;
                View view = c1319160kK72.LIZJ;
                if (view != null) {
                    ViewExtensionsKt.makeGone(view);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onBuffering(String str, boolean z) {
                C1319160kK7 c1319160kK72 = c1319160kK7;
                if (!c1319160kK72.LJFF || !NetworkUtils.isNetworkAvailable(c1319160kK72.LIZ)) {
                    return;
                }
                if (z) {
                    View view = c1319160kK7.LIZLLL;
                    if (view != null) {
                        ViewExtensionsKt.LJIIIIZZ(view);
                        return;
                    }
                    return;
                }
                View view2 = c1319160kK7.LIZLLL;
                if (view2 == null) {
                    return;
                }
                ViewExtensionsKt.makeGone(view2);
            }
        });
        c1319160kK7.LJ = interfaceC1662260tFVCreatePlayer;
        Aweme aweme = model.LIZLLL;
        if (aweme != null) {
            ALog.i("BaseUserMaskLayout", "already has aweme");
            LJ(aweme, model);
        } else {
            ALog.i("BaseUserMaskLayout", "request aweme");
            C1319160kK7 c1319160kK72 = this.o;
            c1319160kK72.getClass();
            Observable observableDoFinally = Observable.create(new ObservableOnSubscribe<Aweme>() { // from class: X.0kKO
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Aweme> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    emitter.onNext(DetailFeedServiceImpl.LIZ().queryAweme(model.LIZJ, "anti_addiction_aweme"));
                    emitter.onComplete();
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(c1319160kK72, 74), 28)).doFinally(new AActionS589S0100000_28(c1319160kK72, 1));
            Intrinsics.checkNotNullExpressionValue(observableDoFinally, "doFinally(...)");
            this.s = observableDoFinally.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(this, model, 20), 27), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 73), 27));
        }
        LIZIZ();
        UserMaskScene userMaskScene = model.LIZ;
        UserMaskScene userMaskScene2 = UserMaskScene.PREVIEW;
        if (userMaskScene != userMaskScene2 && ((Boolean) this.u.getValue()).booleanValue()) {
            LIZ(model, true);
        } else {
            LIZ(model, false);
        }
        LJI(model);
        if (model.LIZ != userMaskScene2) {
            LJFF(model);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v45, types: [X.0kK4] */
    public BaseUserMaskLayout(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), LJII(), this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._32g_res_0x7f0ac2d9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (RadiusLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._32e_res_0x7f0ac2d7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._32f_res_0x7f0ac2d8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        CoverImageView coverImageView = (CoverImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.d = coverImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._311_res_0x7f0ac2c6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._32a_res_0x7f0ac2d3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._32c_res_0x7f0ac2d5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (RadiusLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._315_res_0x7f0ac2ca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._31__res_0x7f0ac2cf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._31__res_0x7f0ac2d2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.j = (AppCompatButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._31__res_0x7f0ac2d1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.k = (AppCompatButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._319_res_0x7f0ac2ce);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.l = (AppCompatButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._310_res_0x7f0ac2c5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        DmtLoadingLayout dmtLoadingLayout = (DmtLoadingLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        this.f9247m = dmtLoadingLayout;
        this.o = new C1319160kK7(context, frameLayout, coverImageView, dmtLoadingLayout);
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(155));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 146));
        this.f9248t = AppMonitor.INSTANCE.getAppEnterBackgroundOb().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS888S0100000_4(this, 168), 27));
        this.w = new ByteXGenericLifecycleObserver() { // from class: X.0kK4
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            private final void onPause() {
                InterfaceC1662260tFV interfaceC1662260tFV;
                BaseUserMaskLayout baseUserMaskLayout = this.a;
                if (baseUserMaskLayout.n && (interfaceC1662260tFV = baseUserMaskLayout.o.LJ) != null) {
                    interfaceC1662260tFV.pause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            private final void onResume() {
                InterfaceC1662260tFV interfaceC1662260tFV;
                BaseUserMaskLayout baseUserMaskLayout = this.a;
                if (baseUserMaskLayout.n && (interfaceC1662260tFV = baseUserMaskLayout.o.LJ) != null) {
                    interfaceC1662260tFV.resume();
                }
            }
        };
    }
}
