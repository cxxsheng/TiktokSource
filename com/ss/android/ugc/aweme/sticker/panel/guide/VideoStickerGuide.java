package com.ss.android.ugc.aweme.sticker.panel.guide;

import X.C01BL;
import X.C0LAZ;
import X.C0R66;
import X.C0RBT;
import X.C0RVH;
import X.C14JC;
import X.C1795710wik;
import X.C1G59;
import X.C2268221DjV;
import X.C418520GMl;
import X.C699860RQn;
import Y.ACListenerS53S0100000_16;
import Y.ADListenerS705S0100000_16;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.panel.guide.VideoStickerGuide;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.style.StyleButton;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttvideoengine.TTVideoEngine;
import java.io.File;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class VideoStickerGuide implements C0RVH, ByteXGenericLifecycleObserver {
    public final Effect a;
    public final SdkExtraParams b;
    public final ShortVideoContext c;
    public final C0RBT d;
    public final Function1<String, Unit> e;
    public final Function1<Boolean, Unit> f;
    public FrameLayout g;
    public ViewGroup h;
    public SurfaceView i;
    public StyleButton j;
    public C14JC k;
    public Context l;

    /* renamed from: m, reason: collision with root package name */
    public AlertDialog f12790m;
    public boolean n;
    public final Keva o;
    public boolean p;
    public LifecycleOwner q;
    public final Lazy r;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResumed();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPaused();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroyed();
        }
    }

    @Override // X.C0RVH
    public final boolean isShowing() {
        return this.p;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResumed() {
        C14JC c14jc = this.k;
        if (c14jc != null) {
            c14jc.LJI();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroyed() {
        C14JC c14jc = this.k;
        if (c14jc != null) {
            c14jc.release();
        }
        this.n = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPaused() {
        C14JC c14jc = this.k;
        if (c14jc != null) {
            c14jc.pause();
        }
        this.n = true;
    }

    public static boolean LIZIZ() {
        boolean zLIZ = true;
        try {
            String MODEL = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = MODEL.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            C1G59.LIZJ(C418520GMl.LIZIZ, "VideoStickerGuide::deviceCompat deviceName = " + lowerCase);
            zLIZ = true ^ C01BL.LIZ(lowerCase);
            return zLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pa.gu.vid264", "devcom12", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C418520GMl.LIZIZ, "VideoStickerGuide::deviceCompat error, exception = " + e);
            return zLIZ;
        }
    }

    @Override // X.C0RVH
    public final void hide(boolean z) {
        Lifecycle lifecycle;
        Window window;
        if (!this.n) {
            AlertDialog alertDialog = this.f12790m;
            if (alertDialog != null) {
                C0LAZ.LIZ(alertDialog);
                AlertDialog alertDialog2 = this.f12790m;
                if (alertDialog2 != null && (window = alertDialog2.getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
                }
            }
            LifecycleOwner lifecycleOwner = this.q;
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
        }
        this.p = false;
    }

    /* JADX WARN: Type inference failed for: r0v55, types: [T, kotlin.Unit] */
    @Override // X.C0RVH
    public final void LIZ(FrameLayout frameLayout) {
        C14JC c14jc;
        TTVideoEngine tTVideoEngine;
        Window window;
        Lifecycle lifecycle;
        if (!C2268221DjV.LIZ().LJLIIIL().LJJ()) {
            return;
        }
        if (frameLayout == null) {
            this.d.LIZJ(this.a, false);
            return;
        }
        if (this.b.LIZIZ() <= 0) {
            this.d.LIZJ(this.a, false);
            return;
        }
        int i = this.o.getInt(this.a.getEffectId(), this.b.LIZIZ());
        if (i == this.b.LIZIZ()) {
            this.o.storeInt(this.a.getEffectId(), this.b.LIZIZ());
        }
        if (i != 0) {
            Iterator<TimeSpeedModelExtension> it = this.c.LIZLLL().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            boolean z = false;
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().getStickerId(), this.a.getEffectId())) {
                    z = true;
                }
            }
            if (!z) {
                Function1<Boolean, Unit> function1 = this.f;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                this.d.LIZIZ();
                this.g = frameLayout;
                Context context = frameLayout.getContext();
                this.l = context;
                C14JC c14jc2 = null;
                if ((context instanceof FragmentActivity) && context != null) {
                    FrameLayout frameLayout2 = this.g;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    LifecycleOwner lifecycleOwnerLJI = C0R66.LJI(frameLayout2, (ComponentActivity) context);
                    this.q = lifecycleOwnerLJI;
                    if (lifecycleOwnerLJI != null && (lifecycle = lifecycleOwnerLJI.getLifecycle()) != null) {
                        lifecycle.addObserver(this);
                    }
                }
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.l), R.layout.__res_0x7f0d210e, frameLayout, false);
                this.h = viewGroup;
                if (viewGroup != null) {
                    this.i = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ke__res_0x7f0a46ea);
                    this.j = (StyleButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cop);
                    if (viewGroup.getContext() != null && !LIZIZ()) {
                        StyleButton styleButton = this.j;
                        if (styleButton != null) {
                            styleButton.setBackground(ContextCompat.getDrawable(viewGroup.getContext(), R.drawable.__res_0x7f087438));
                        }
                        StyleButton styleButton2 = this.j;
                        if (styleButton2 != null) {
                            styleButton2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewGroup.getContext(), R.color.__res_0x7f061bd2));
                        }
                    }
                }
                StyleButton styleButton3 = this.j;
                if (styleButton3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleButton3, new ACListenerS53S0100000_16(this, 112));
                }
                Context context2 = this.l;
                if (context2 != null) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context2);
                    builder.setView(this.h);
                    AlertDialog alertDialogCreate = builder.create();
                    alertDialogCreate.setCanceledOnTouchOutside(false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    this.f12790m = alertDialogCreate;
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(alertDialogCreate, new ADListenerS705S0100000_16(this, 2));
                    AlertDialog alertDialog = this.f12790m;
                    if (alertDialog != null) {
                        alertDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0Ra7
                            @Override // android.content.DialogInterface.OnKeyListener
                            public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                                if (i2 != 4) {
                                    return false;
                                }
                                VideoStickerGuide videoStickerGuide = this.a;
                                videoStickerGuide.n = false;
                                videoStickerGuide.hide(false);
                                C14JC c14jc3 = videoStickerGuide.k;
                                if (c14jc3 != null) {
                                    c14jc3.LJ(null);
                                }
                                C14JC c14jc4 = videoStickerGuide.k;
                                if (c14jc4 != null) {
                                    c14jc4.release();
                                }
                                videoStickerGuide.k = null;
                                return true;
                            }
                        });
                    }
                    AlertDialog alertDialog2 = this.f12790m;
                    if (alertDialog2 != null && (window = alertDialog2.getWindow()) != null) {
                        window.setBackgroundDrawable(new ColorDrawable(0));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        if (LIZIZ()) {
                            attributes.dimAmount = 0.85f;
                        } else {
                            attributes.dimAmount = 0.4f;
                        }
                        window.setAttributes(attributes);
                    }
                }
                synchronized (this) {
                    this.o.storeInt(this.a.getEffectId(), this.o.getInt(this.a.getEffectId(), 0) - 1);
                }
                if (C699860RQn.LJIJ(this.a)) {
                    this.o.storeBoolean("multi_segment_prop_showed", true);
                }
                SurfaceView surfaceView = this.i;
                Intrinsics.checkNotNull(surfaceView);
                String strLIZ = this.b.LIZ();
                if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                    Context context3 = this.l;
                    if (context3 != null) {
                        SurfaceHolder holder = surfaceView.getHolder();
                        Intrinsics.checkNotNullExpressionValue(holder, "getHolder(...)");
                        c14jc2 = new C14JC(context3, holder);
                    }
                    this.k = c14jc2;
                    if (c14jc2 != null) {
                        c14jc2.LJ((C1795710wik) this.r.getValue());
                    }
                    C14JC c14jc3 = this.k;
                    if (c14jc3 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.a.getUnzipPath());
                        sb.append(File.separator);
                        sb.append(this.b.LIZ());
                        c14jc3.LIZLLL(StringBuilderCache.release(sb));
                    }
                    C14JC c14jc4 = this.k;
                    if (c14jc4 != null && (tTVideoEngine = c14jc4.LIZ) != null) {
                        tTVideoEngine.setIntOption(4, 2);
                    }
                }
                C14JC c14jc5 = this.k;
                if (c14jc5 != null && !c14jc5.LIZJ() && (c14jc = this.k) != null) {
                    c14jc.LJI();
                }
                this.p = true;
                return;
            }
        }
        this.d.LIZJ(this.a, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoStickerGuide(Effect currentEffect, SdkExtraParams extra, ShortVideoContext videoContext, C0RBT stickerLoader, Function1<? super String, Unit> function1, Function1<? super Boolean, Unit> function12) {
        Intrinsics.checkNotNullParameter(currentEffect, "currentEffect");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(videoContext, "videoContext");
        Intrinsics.checkNotNullParameter(stickerLoader, "stickerLoader");
        this.a = currentEffect;
        this.b = extra;
        this.c = videoContext;
        this.d = stickerLoader;
        this.e = function1;
        this.f = function12;
        this.o = Keva.getRepo("tc_effect_repo");
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 839));
    }
}
