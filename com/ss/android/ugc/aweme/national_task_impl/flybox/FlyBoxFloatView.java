package com.ss.android.ugc.aweme.national_task_impl.flybox;

import X.C0XNL;
import X.C1313380kAn;
import X.InterfaceC1328910kZq;
import X.InterfaceC1892800zFL;
import X.RunnableC1655506Tm;
import Y.ACListenerS41S0100000_3;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.national_task_impl.flybox.FlyBoxFloatView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class FlyBoxFloatView extends FrameLayout implements InterfaceC1328910kZq, ByteXGenericLifecycleObserver {
    public final SmartImageView a;
    public final SmartImageView b;
    public final float c;
    public final RunnableC1655506Tm d;
    public boolean e;
    public int f;
    public String g;
    public String h;
    public Function1<? super View, Unit> i;
    public int j;

    @Override // X.InterfaceC1328910kZq
    public View getView() {
        return this;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onActivityDestory() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onActivityResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onActivityDestory();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0kAn] */
    private final C1313380kAn getlightenImageEventCallback() {
        return new InterfaceC1892800zFL() { // from class: X.0kAn
            public boolean LIZ;

            @Override // X.InterfaceC1892800zFL
            public final void onRequestCancellation(String str) {
            }

            @Override // X.InterfaceC1892800zFL
            public final void onRequestFailure(Uri uri, C1892360zEd c1892360zEd, String str, Throwable th, boolean z) {
            }

            @Override // X.InterfaceC1892800zFL
            public final void onRequestStart(Uri uri, C1892360zEd c1892360zEd, Object obj, String str, boolean z) {
            }

            @Override // X.InterfaceC1892800zFL
            public final void onUltimateProducerReached(String str, String str2, boolean z) {
            }

            @Override // X.InterfaceC1892800zFL
            public final void onRequestSuccess(Uri uri, C1892360zEd c1892360zEd, String str, boolean z) {
                if (!this.LIZ) {
                    this.LIZ = true;
                    this.LIZIZ.LJ();
                }
            }
        };
    }

    @Override // X.InterfaceC1328910kZq
    public final void LIZ() {
        if (this.f == 5) {
            return;
        }
        setCurrentStatus(5);
        LJII(0, new ALambdaS859S0100000_28(this, 471));
    }

    @Override // X.InterfaceC1328910kZq
    public final void LIZIZ() {
        if (this.f == 4) {
            return;
        }
        setCurrentStatus(4);
        LJII(this.j, new ALambdaS859S0100000_28(this, 472));
    }

    public final void LJ() {
        if (this.e) {
            setCurrentStatus(2);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0kAo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJFF();
                }
            });
        } else {
            this.e = true;
        }
    }

    public final void LJFF() {
        if (!this.e) {
            return;
        }
        setCurrentStatus(4);
        setVisibility(0);
        LIZLLL(this.a);
        LJI(this.b);
        setTranslationX(0.0f);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onActivityResume() {
        if (this.f == 4) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.d);
            TimonTransmit.android_view_View_postDelayed(this, this.d, PageSessionHandleDelay.DEFAULT);
        }
    }

    private final void setCurrentStatus(int i) {
        this.f = i;
    }

    @Override // X.InterfaceC1328910kZq
    public void setJumpToLandPageListener(Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
    }

    public static void LIZLLL(SmartImageView smartImageView) {
        AnimatedDrawable2 animatedDrawable2;
        smartImageView.setVisibility(8);
        DraweeController controller = smartImageView.getController();
        Animatable animatable = null;
        if (controller != null) {
            animatable = controller.getAnimatable();
        }
        if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
            animatedDrawable2.stop();
        }
    }

    public static void LJI(SmartImageView smartImageView) {
        AnimatedDrawable2 animatedDrawable2;
        smartImageView.setVisibility(0);
        DraweeController controller = smartImageView.getController();
        Animatable animatable = null;
        if (controller != null) {
            animatable = controller.getAnimatable();
        }
        if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
            animatedDrawable2.start();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.nat7.fly.FlyBoxFloatView", "com_ss_android_ugc_aweme_national_task_impl_flybox_FlyBoxFloatView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.06Tm] */
    public FlyBoxFloatView(Context context) throws Throwable {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        float fDip2Px = UIUtils.dip2Px(context, 80.0f);
        this.c = fDip2Px;
        this.d = new Runnable() { // from class: X.06Tm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FlyBoxFloatView flyBoxFloatView = this.a;
                if (flyBoxFloatView.f == 4) {
                    flyBoxFloatView.LIZ();
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1f8f, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nj2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mnj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS41S0100000_3(this, 386));
        setTranslationX(fDip2Px);
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    public final void LJII(int i, final Function0<Unit> function0) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationX", this.c - i);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.04YO
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                function0.invoke();
            }
        });
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    public final void LIZJ(String str, String str2) {
        String str3;
        this.h = str;
        this.g = str2;
        if (this.e) {
            LJFF();
            return;
        }
        if (str2 == null || str2.length() == 0 || (str3 = this.h) == null || str3.length() == 0) {
            return;
        }
        this.e = false;
        setCurrentStatus(1);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) this.g);
        lightenImageRequestBuilderLoad.callerId("FloatIconView_big");
        lightenImageRequestBuilderLoad.into(this.b);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.LJJJJJ = getlightenImageEventCallback();
        lightenImageRequestBuilderLoad.display();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) this.h);
        lightenImageRequestBuilderLoad2.callerId("FloatIconView_small");
        lightenImageRequestBuilderLoad2.into(this.a);
        lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad2.LJJJJJ = getlightenImageEventCallback();
        lightenImageRequestBuilderLoad2.display(new DummyImageDisplayListener() { // from class: X.0jzO
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                if (imageInfo != null) {
                    final int width = imageInfo.getWidth();
                    final FlyBoxFloatView flyBoxFloatView = this.LIZIZ;
                    if (width > 63) {
                        flyBoxFloatView.j = width / 2;
                        TimonTransmit.android_view_View_post(flyBoxFloatView, new Runnable() { // from class: X.0jqq
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                flyBoxFloatView.a.getLayoutParams().width = width + ((int) UIUtils.dip2Px(flyBoxFloatView.getContext(), 12.0f));
                            }
                        });
                    }
                }
            }
        });
    }
}
