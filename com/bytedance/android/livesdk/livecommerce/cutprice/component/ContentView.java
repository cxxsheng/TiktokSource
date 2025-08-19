package com.bytedance.android.livesdk.livecommerce.cutprice.component;

import X.C0OV0;
import X.C0XNL;
import X.RunnableC902603Xx;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Animatable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.InstantBargainSuccess;
import com.bytedance.android.ec.model.response.PromotionBargainAnimation;
import com.bytedance.android.ec.model.response.PromotionBargainAnimationBlock;
import com.bytedance.android.livesdk.livecommerce.cutprice.component.ContentView;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ContentView extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public C0OV0 c;
    public ILivePromotionCard d;
    public Function0<Unit> e;
    public PromotionParams f;
    public View g;
    public Bitmap h;
    public Canvas i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6816m;
    public final Lazy n;
    public ViewPropertyAnimator o;
    public final Lazy p;
    public final CardTopAnimationView q;
    public final ECDraweeView r;
    public Animatable s;

    private final BaseControllerListener<Object> getControllerListener() {
        return new BaseControllerListener<Object>() { // from class: X.0OW9
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                this.LIZ.s = animatable;
                if (animatable instanceof AnimatedDrawable2) {
                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                    final AnimationBackend animationBackend = animatedDrawable2.getAnimationBackend();
                    animatedDrawable2.setAnimationBackend(new AnimationBackendDelegate<AnimationBackend>(animationBackend) { // from class: X.0zFQ
                        public final int LIZ = UserPublishActiveness.INVALID_VALUE;

                        @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
                        public final int getLoopCount() {
                            return this.LIZ;
                        }
                    });
                }
                if (animatable != null) {
                    animatable.start();
                }
            }
        };
    }

    private final List<Runnable> getAnimationTaskList() {
        return (List) this.n.getValue();
    }

    private final Path getBackgroundPath() {
        return (Path) this.j.getValue();
    }

    private final Paint getClearPaint() {
        return (Paint) this.f6816m.getValue();
    }

    private final Paint getOverlayPaint() {
        return (Paint) this.l.getValue();
    }

    private final Path getUnderViewPath() {
        return (Path) this.k.getValue();
    }

    public final void LIZJ() {
        Runnable runnable = (Runnable) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(getAnimationTaskList());
        if (runnable != null) {
            runnable.run();
        }
    }

    public final Handler getMainHandler() {
        return (Handler) this.p.getValue();
    }

    public final int[] getUnderViewScreenLocation() {
        return (int[]) this.b.getValue();
    }

    public final int[] getViewScreenLocation() {
        return (int[]) this.a.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Bitmap bitmap = this.h;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.h = null;
        this.i = null;
        ViewPropertyAnimator viewPropertyAnimator = this.o;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.o = null;
        getAnimationTaskList().clear();
        QmiHandler.removeCallbacksAndMessages2(getMainHandler(), null);
        Animatable animatable = this.s;
        if (animatable != null) {
            animatable.stop();
        }
        super.onDetachedFromWindow();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.cutprice.com3.ContentView", "com_bytedance_android_livesdk_livecommerce_cutprice_component_ContentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d5 A[Catch: all -> 0x0168, TryCatch #0 {all -> 0x0168, blocks: (B:10:0x001d, B:12:0x0029, B:13:0x002e, B:15:0x008e, B:16:0x0099, B:18:0x00b8, B:19:0x00bd, B:21:0x00c5, B:23:0x00c9, B:32:0x00e1, B:34:0x00e5, B:35:0x00e9, B:37:0x0151, B:38:0x015c, B:40:0x0160, B:41:0x0164, B:28:0x00d5, B:30:0x00d9), top: B:50:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0151 A[Catch: all -> 0x0168, TryCatch #0 {all -> 0x0168, blocks: (B:10:0x001d, B:12:0x0029, B:13:0x002e, B:15:0x008e, B:16:0x0099, B:18:0x00b8, B:19:0x00bd, B:21:0x00c5, B:23:0x00c9, B:32:0x00e1, B:34:0x00e5, B:35:0x00e9, B:37:0x0151, B:38:0x015c, B:40:0x0160, B:41:0x0164, B:28:0x00d5, B:30:0x00d9), top: B:50:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0160 A[Catch: all -> 0x0168, TryCatch #0 {all -> 0x0168, blocks: (B:10:0x001d, B:12:0x0029, B:13:0x002e, B:15:0x008e, B:16:0x0099, B:18:0x00b8, B:19:0x00bd, B:21:0x00c5, B:23:0x00c9, B:32:0x00e1, B:34:0x00e5, B:35:0x00e9, B:37:0x0151, B:38:0x015c, B:40:0x0160, B:41:0x0164, B:28:0x00d5, B:30:0x00d9), top: B:50:0x001d }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r25) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.cutprice.component.ContentView.onDraw(android.graphics.Canvas):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(143));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(142));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(140));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(141));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(54));
        this.f6816m = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(21));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(139));
        this.p = LazyKt__LazyJVMKt.lazy((ContentView$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.livecommerce.cutprice.component.ContentView$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ContentView$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        FrameLayout.inflate(context, R.layout.__res_0x7f0d0d17, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c56);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.q = (CardTopAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u35);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.r = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        setWillNotDraw(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C0OV0 cutPriceVO, ILivePromotionCard promotionCardListener, Function0<Unit> callBack) {
        float fFloatValue;
        int height;
        List<PromotionBargainAnimationBlock> cardTop;
        ECUrlModel frame;
        PromotionBargainAnimation animation;
        PromotionBargainAnimation animation2;
        Float f;
        Intrinsics.checkNotNullParameter(cutPriceVO, "cutPriceVO");
        Intrinsics.checkNotNullParameter(promotionCardListener, "promotionCardListener");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.c = cutPriceVO;
        this.d = promotionCardListener;
        this.e = callBack;
        this.f = promotionCardListener.getPromotion();
        View view = promotionCardListener.getView(PromotionCardModuleName.CardModule);
        this.g = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, getUnderViewScreenLocation());
        ECDraweeView eCDraweeView = this.r;
        int width = view.getWidth();
        Float f2 = cutPriceVO.LIZ;
        if (f2 != null) {
            fFloatValue = f2.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        final Function0 function0 = null;
        if (fFloatValue >= 0.0f && (f = cutPriceVO.LIZ) != null) {
            height = (int) f.floatValue();
        } else {
            View view2 = this.g;
            if (view2 != null) {
                height = view2.getHeight();
            } else {
                height = 0;
            }
        }
        ViewGroup.LayoutParams layoutParams = eCDraweeView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = height;
            layoutParams.width = width;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
        }
        CardTopAnimationView cardTopAnimationView = this.q;
        int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(64);
        ViewGroup.LayoutParams layoutParams2 = cardTopAnimationView.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = iLIZJ;
            layoutParams2.width = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cardTopAnimationView, layoutParams2);
        }
        CardTopAnimationView cardTopAnimationView2 = this.q;
        InstantBargainSuccess bargainSuccess = cutPriceVO.LIZIZ.getBargainSuccess();
        if (bargainSuccess != null && (animation2 = bargainSuccess.getAnimation()) != null) {
            cardTop = animation2.getCardTop();
        } else {
            cardTop = null;
        }
        cardTopAnimationView2.g = cardTop;
        ECDraweeView eCDraweeView2 = this.r;
        InstantBargainSuccess bargainSuccess2 = cutPriceVO.LIZIZ.getBargainSuccess();
        if (bargainSuccess2 != null && (animation = bargainSuccess2.getAnimation()) != null) {
            frame = animation.getFrame();
        } else {
            frame = null;
        }
        ImageHelper.LIZIZ(eCDraweeView2, frame, null, null, null, null, getControllerListener());
        invalidate();
        TimonTransmit.android_view_View_post(this.q, new Runnable() { // from class: X.0OWA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.q.setY((r0.getUnderViewScreenLocation()[1] - this.a.getViewScreenLocation()[1]) - this.a.q.getHeight());
            }
        });
        TimonTransmit.android_view_View_post(this.r, new Runnable() { // from class: X.0OW8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.r.setX(r0.getUnderViewScreenLocation()[0] - this.a.getViewScreenLocation()[0]);
                this.a.r.setY(r0.getUnderViewScreenLocation()[1] - this.a.getViewScreenLocation()[1]);
                this.a.r.setVisibility(0);
            }
        });
        getAnimationTaskList().add(LIZIZ(this, this, 260L, true, null, new ALambdaS845S0100000_14(this, 104), 8));
        getAnimationTaskList().add(LIZIZ(this, this.q, 300L, true, new ALambdaS868S0100000_37(this, 36), null, 16));
        getAnimationTaskList().add(LIZIZ(this, this.q, 100L, false, null, new ALambdaS845S0100000_14(this, 105), 8));
        List<Runnable> animationTaskList = getAnimationTaskList();
        final CardTopAnimationView cardTopAnimationView3 = this.q;
        final ALambdaS868S0100000_37 aLambdaS868S0100000_37 = new ALambdaS868S0100000_37(this, 37);
        animationTaskList.add(new Runnable() { // from class: X.03pU
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean a = true;
            public final /* synthetic */ long f = 300;

            @Override // java.lang.Runnable
            public final void run() {
                float f3;
                float f4 = 1.0f;
                if (this.a) {
                    cardTopAnimationView3.setAlpha(0.0f);
                    cardTopAnimationView3.setScaleX(0.0f);
                    cardTopAnimationView3.setScaleY(0.0f);
                } else {
                    cardTopAnimationView3.setAlpha(1.0f);
                    cardTopAnimationView3.setScaleX(1.0f);
                    cardTopAnimationView3.setScaleY(1.0f);
                }
                ContentView contentView = this;
                ViewPropertyAnimator viewPropertyAnimatorAnimate = cardTopAnimationView3.animate();
                float f5 = 1.1f;
                if (this.a) {
                    f3 = 1.1f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(f3);
                if (!this.a) {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(f5);
                if (!this.a) {
                    f4 = 0.0f;
                }
                ViewPropertyAnimator viewPropertyAnimatorAlpha = viewPropertyAnimatorScaleY.alpha(f4);
                final View view3 = cardTopAnimationView3;
                final Function0 function02 = aLambdaS868S0100000_37;
                ViewPropertyAnimator viewPropertyAnimatorWithStartAction = viewPropertyAnimatorAlpha.withStartAction(new Runnable() { // from class: X.037f
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        view3.setVisibility(0);
                        Function0<Unit> function03 = function02;
                        if (function03 != null) {
                            function03.invoke();
                        }
                    }
                });
                final boolean z = this.a;
                final View view4 = cardTopAnimationView3;
                final Function0 function03 = function0;
                ViewPropertyAnimator viewPropertyAnimatorWithEndAction = viewPropertyAnimatorWithStartAction.withEndAction(new Runnable() { // from class: X.03pW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z) {
                            ViewPropertyAnimator duration = view4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(200L);
                            final Function0<Unit> function04 = function03;
                            duration.withEndAction(new Runnable() { // from class: X.03pX
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Function0<Unit> function05 = function04;
                                    if (function05 != null) {
                                        function05.invoke();
                                    }
                                }
                            }).setInterpolator(new OvershootInterpolator(1.0f)).start();
                        } else {
                            Function0<Unit> function05 = function03;
                            if (function05 == null) {
                                return;
                            }
                            function05.invoke();
                        }
                    }
                });
                viewPropertyAnimatorWithEndAction.setDuration(this.f);
                viewPropertyAnimatorWithEndAction.start();
                contentView.o = viewPropertyAnimatorWithEndAction;
            }
        });
        getAnimationTaskList().add(LIZIZ(this, this.q, 100L, false, null, new ALambdaS845S0100000_14(this, 106), 8));
        PromotionParams promotionParams = this.f;
        if (promotionParams != null) {
            List<Runnable> animationTaskList2 = getAnimationTaskList();
            final ALambdaS539S0200000_14 aLambdaS539S0200000_14 = new ALambdaS539S0200000_14(promotionParams, this, 23);
            final ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(this, 107);
            final Object[] objArr = null == true ? 1 : 0;
            animationTaskList2.add(new Runnable() { // from class: X.03DW
                public CallbackRunnable _d_p;
                public final /* synthetic */ long d = 500;

                @Override // java.lang.Runnable
                public final void run() {
                    Function0 function02 = aLambdaS539S0200000_14;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    View view3 = objArr;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    Handler mainHandler = this.getMainHandler();
                    final View view4 = objArr;
                    final Function0 function03 = aLambdaS845S0100000_14;
                    mainHandler.postDelayed(new Runnable() { // from class: X.037e
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View view5 = view4;
                            if (view5 != null) {
                                view5.setVisibility(8);
                            }
                            Function0<Unit> function04 = function03;
                            if (function04 != null) {
                                function04.invoke();
                            }
                        }
                    }, this.d);
                }
            });
        }
        getAnimationTaskList().add(LIZIZ(this, this, 260L, false, null, new ALambdaS845S0100000_14(this, 108), 8));
        LIZJ();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Object objCreateFailure = null;
        try {
            if (i > 0 && i2 > 0) {
                Bitmap bitmap = this.h;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
                this.h = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                    this.i = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    objCreateFailure = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                }
            } else {
                Bitmap bitmap2 = this.h;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                this.h = null;
                this.i = null;
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.cutprice.com3.ContentView", "osicha1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.03Xx] */
    public static RunnableC902603Xx LIZIZ(final ContentView contentView, final View view, final long j, final boolean z, Function0 function0, Function0 function02, int i) {
        final Function0 function03 = function0;
        final Function0 function04 = null;
        if ((i & 8) != 0) {
            function03 = null;
        }
        if ((i & 16) == 0) {
            function04 = function02;
        }
        contentView.getClass();
        return new Runnable() { // from class: X.03Xx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float f = 0.0f;
                if (z) {
                    view.setAlpha(0.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                ContentView contentView2 = contentView;
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                if (z) {
                    f = 1.0f;
                }
                ViewPropertyAnimator viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(f);
                final View view2 = view;
                final Function0 function05 = function03;
                ViewPropertyAnimator viewPropertyAnimatorWithStartAction = viewPropertyAnimatorAlpha.withStartAction(new Runnable() { // from class: X.037d
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        view2.setVisibility(0);
                        Function0<Unit> function06 = function05;
                        if (function06 != null) {
                            function06.invoke();
                        }
                    }
                });
                final Function0 function06 = function04;
                ViewPropertyAnimator viewPropertyAnimatorWithEndAction = viewPropertyAnimatorWithStartAction.withEndAction(new Runnable() { // from class: X.03Xy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function0<Unit> function07 = function06;
                        if (function07 != null) {
                            function07.invoke();
                        }
                    }
                });
                viewPropertyAnimatorWithEndAction.setDuration(j);
                viewPropertyAnimatorWithEndAction.start();
                contentView2.o = viewPropertyAnimatorWithEndAction;
            }
        };
    }
}
