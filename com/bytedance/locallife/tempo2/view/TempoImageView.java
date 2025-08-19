package com.bytedance.locallife.tempo2.view;

import X.C0XNL;
import X.C1758870vlK;
import X.C1869390yda;
import X.C1870220yev;
import X.C1870400yfD;
import X.C1872930yjI;
import X.C1874200ylL;
import X.C1874230ylO;
import X.C1874360ylb;
import X.C1874800ymJ;
import X.C1878540ysL;
import X.C1890170zB6;
import X.InterfaceC1871030ygE;
import X.InterfaceC1872950yjK;
import X.RunnableC1869780yeD;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Looper;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.yoga.YogaNode;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS136S0101000_37;
import kotlin.jvm.internal.ALambdaS15S0000001_1;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes32.dex */
public final class TempoImageView extends SimpleDraweeView implements InterfaceC1871030ygE {
    public final boolean a;
    public Function1<? super AnimatedDrawable2, Unit> b;
    public Function1<? super AnimatedDrawable2, Unit> c;
    public Function1<? super ImageInfo, Unit> d;
    public Function1<? super Throwable, Unit> e;
    public AnimatedDrawable2 f;
    public int g;
    public String h;
    public String i;
    public final AtomicInteger j;
    public C1874800ymJ k;
    public ImageRequest l;

    /* renamed from: m, reason: collision with root package name */
    public long f8068m;
    public Integer n;
    public Integer o;
    public Boolean p;
    public C1874230ylO q;
    public C1874200ylL r;
    public C1874200ylL s;

    public final Function1<AnimatedDrawable2, Unit> getAnimationStartListener() {
        return this.b;
    }

    public final Function1<AnimatedDrawable2, Unit> getAnimationStopListener() {
        return this.c;
    }

    public final C1874200ylL getLastLoadRequest() {
        return this.s;
    }

    public final int getLoopCount() {
        return this.g;
    }

    public final Function1<Throwable, Unit> getOnLoadFail() {
        return this.e;
    }

    public final Function1<ImageInfo, Unit> getOnLoadSuccess() {
        return this.d;
    }

    @Override // X.InterfaceC1871030ygE
    public boolean getClipsToBounds() {
        return C1872930yjI.LIZIZ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public DrawDecorator getDrawDecorator() {
        return C1872930yjI.LIZJ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public boolean getEnableInterceptRequestLayoutFlag() {
        return C1872930yjI.LIZLLL(this);
    }

    @Override // X.InterfaceC1871030ygE
    public StretchNode getNodeData() {
        return C1872930yjI.LJ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public InterfaceC1872950yjK getShaderIDrawer() {
        return C1872930yjI.LJFF(this);
    }

    public String getSlot() {
        return C1872930yjI.LJI(this);
    }

    @Override // X.InterfaceC1871030ygE
    public NodeViewHolder getViewHolder() {
        return C1872930yjI.LJII(this);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // android.view.View
    public final void requestLayout() {
        LJIJJ(false);
        super.requestLayout();
    }

    @Override // android.widget.ImageView, android.view.View
    public int getBaseline() {
        if (getBaselineAlignBottom()) {
            return getMeasuredHeight();
        }
        return C1872930yjI.LIZ(this);
    }

    public final void LJIIZILJ() {
        int i;
        Boolean bool = this.p;
        if (bool != null) {
            if (!bool.booleanValue()) {
                LJIL();
                return;
            }
            C1874230ylO c1874230ylO = this.q;
            if (c1874230ylO == null) {
                return;
            }
            int i2 = c1874230ylO.LIZ;
            if (i2 != 0 && (i = c1874230ylO.LIZIZ) != 0) {
                float f = i2 / i;
                C1869390yda.LIZ("TempoImageView", new ALambdaS15S0000001_1(f, 0));
                setYogaNodeAndRefreshLayout(f);
            } else {
                C1869390yda.LIZ("TempoImageView", AFLambdaS335S0000000_37.get$arr$(290));
                LJIL();
            }
        }
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C1870400yfD c1870400yfD = C1870400yfD.LIZ;
            C1870400yfD.LIZJ(new RunnableC1869780yeD(null, new ALambdaS921S0100000_37(this, 284)), false);
        } else {
            super.onAttachedToWindow();
        }
    }

    public final void LJIL() {
        Object obj;
        boolean z;
        Map<String, Object> styleMap;
        StretchNode nodeData = getNodeData();
        String str = null;
        if (nodeData != null && (styleMap = nodeData.getStyleMap()) != null) {
            obj = styleMap.get("aspect-ratio");
        } else {
            obj = null;
        }
        if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1869390yda.LIZ("TempoImageView", AFLambdaS335S0000000_37.get$arr$(291));
            setYogaNodeAndRefreshLayout(Float.NaN);
            return;
        }
        Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str);
        if (floatOrNull != null) {
            float fFloatValue = floatOrNull.floatValue();
            C1869390yda.LIZ("TempoImageView", new ALambdaS15S0000001_1(fFloatValue, 1));
            setYogaNodeAndRefreshLayout(fFloatValue);
        }
    }

    public final void LJIJJ(boolean z) {
        C1872930yjI.LJIIJ(this, z);
    }

    public final void setAnimationStartListener(Function1<? super AnimatedDrawable2, Unit> function1) {
        this.b = function1;
    }

    public final void setAnimationStopListener(Function1<? super AnimatedDrawable2, Unit> function1) {
        this.c = function1;
    }

    @Override // X.InterfaceC1871030ygE
    public void setClipsToBounds(boolean z) {
        C1872930yjI.LJIIJJI(this, z);
    }

    @Override // X.InterfaceC1871030ygE
    public void setEnableInterceptRequestLayoutFlag(boolean z) {
        C1872930yjI.LJIIL(this, z);
    }

    public final void setLoopCount(int i) {
        this.g = i;
    }

    @Override // X.InterfaceC1871030ygE
    public void setNodeData(StretchNode stretchNode) {
        C1872930yjI.LJIILIIL(this, stretchNode);
    }

    public final void setOnLoadFail(Function1<? super Throwable, Unit> function1) {
        this.e = function1;
    }

    public final void setOnLoadSuccess(Function1<? super ImageInfo, Unit> function1) {
        this.d = function1;
    }

    @Override // X.InterfaceC1871030ygE
    public void setShaderIDrawer(InterfaceC1872950yjK interfaceC1872950yjK) {
        C1872930yjI.LJIILJJIL(this, interfaceC1872950yjK);
    }

    @Override // X.InterfaceC1871030ygE
    public void setSlot(String str) {
        C1872930yjI.LJIILL(this, str);
    }

    @Override // X.InterfaceC1871030ygE
    public void setViewHolder(NodeViewHolder nodeViewHolder) {
        C1872930yjI.LJIILLIIL(this, nodeViewHolder);
    }

    @Override // android.view.View
    public final void draw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        C1872930yjI.LJIIIIZZ(this, c, new ALambdaS921S0100000_37(this, 283));
    }

    public final void setAutoSize(boolean z) {
        if (Intrinsics.areEqual(Boolean.valueOf(z), this.p)) {
            return;
        }
        this.p = Boolean.valueOf(z);
        LJIIZILJ();
    }

    public final void setLoopCount(Integer num) {
        int iIntValue = UserPublishActiveness.INVALID_VALUE;
        if (num != null && num.intValue() != 0) {
            iIntValue = num.intValue();
        }
        this.g = iIntValue;
    }

    private final void setYogaNodeAndRefreshLayout(float f) {
        YogaNode yogaNode;
        YogaNode yogaNode2;
        NodeViewHolder viewHolder = getViewHolder();
        Float fValueOf = null;
        if (viewHolder != null && (yogaNode2 = viewHolder.LJI) != null) {
            fValueOf = Float.valueOf(yogaNode2.getAspectRatio());
        }
        if (Intrinsics.areEqual(fValueOf, f)) {
            return;
        }
        NodeViewHolder viewHolder2 = getViewHolder();
        if (viewHolder2 != null && (yogaNode = viewHolder2.LJI) != null) {
            yogaNode.setAspectRatio(f);
        }
        C1872930yjI.LJIIJ(this, true);
        super.requestLayout();
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.TempoImageView", "com_bytedance_locallife_tempo2_view_TempoImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        if (isAttachedToWindow() && !Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C1870400yfD c1870400yfD = C1870400yfD.LIZ;
            C1870400yfD.LIZJ(new RunnableC1869780yeD(null, new ALambdaS136S0101000_37(this, i, 3)), false);
        } else {
            super.setVisibility(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ad  */
    /* JADX WARN: Type inference failed for: r4v7, types: [X.0ylP] */
    @Override // android.widget.ImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r26) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.view.TempoImageView.onDraw(android.graphics.Canvas):void");
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        C1872930yjI.LJIIIZ(this, i, i2, new ALambdaS970S0100000_33(this, 7));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoImageView(Context context, C1758870vlK imageOptions) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageOptions, "imageOptions");
        getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
        this.a = imageOptions.LIZ;
        this.g = 1;
        this.j = new AtomicInteger(0);
    }

    public final void LJIJJLI(final int i, final int i2) {
        C1874200ylL c1874200ylL;
        Object objCreateFailure;
        Integer num;
        C1874200ylL c1874200ylL2;
        C1869390yda.LIZ("TempoImageView", new Function0<String>() { // from class: com.bytedance.locallife.tempo2.view.TempoImageView$doLoadImage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doLoadImage width = ");
                sb.append(i);
                sb.append(", height = ");
                sb.append(i2);
                sb.append(", cost time = ");
                sb.append(System.currentTimeMillis() - this.f8068m);
                return StringBuilderCache.release(sb);
            }
        });
        if (this.a) {
            Integer num2 = this.n;
            if ((num2 == null || i != num2.intValue() || (num = this.o) == null || i2 != num.intValue() || (c1874200ylL2 = this.r) == null || !c1874200ylL2.LIZ(this.s)) && (c1874200ylL = this.r) != null) {
                try {
                    objCreateFailure = new ResizeOptions(i, i2);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.v.TempoImageView", "doloim", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                LJIJ(c1874200ylL, (ResizeOptions) objCreateFailure);
            }
            this.n = Integer.valueOf(i);
            this.o = Integer.valueOf(i2);
        }
    }

    public final void LJIJ(final C1874200ylL c1874200ylL, ResizeOptions resizeOptions) {
        Priority priority;
        int iIncrementAndGet = this.j.incrementAndGet();
        C1874800ymJ c1874800ymJ = this.k;
        if (c1874800ymJ != null) {
            c1874800ymJ.LIZLLL = iIncrementAndGet;
            C1874360ylb c1874360ylb = c1874800ymJ.LIZIZ;
            if (c1874360ylb != null) {
                c1874360ylb.LIZ();
            }
            c1874800ymJ.LIZIZ = null;
        }
        this.s = c1874200ylL;
        setLoopCount(c1874200ylL.LIZJ);
        BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: com.bytedance.locallife.tempo2.view.TempoImageView$fetchResourceAndLoad$controllerListener$1
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
                TempoImageView tempoImageView = this.LIZ;
                ExtKt.LIZ(tempoImageView, new ALambdaS562S0200000_37(tempoImageView, th, 88));
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                Object objCreateFailure;
                C1874230ylO c1874230ylO;
                AnimatedDrawable2 animatedDrawable2;
                ImageInfo imageInfo = (ImageInfo) obj;
                super.onFinalImageSet(str, imageInfo, animatable);
                C1869390yda.LIZ("TempoImageView", new ALambdaS562S0200000_37(imageInfo, this.LIZ, 89));
                final TempoImageView tempoImageView = this.LIZ;
                C1874200ylL c1874200ylL2 = c1874200ylL;
                try {
                    ExtKt.LIZ(tempoImageView, new ALambdaS562S0200000_37(tempoImageView, imageInfo, 90));
                    if (imageInfo == null) {
                        c1874230ylO = null;
                    } else {
                        c1874230ylO = new C1874230ylO(imageInfo.getWidth(), imageInfo.getHeight());
                    }
                    tempoImageView.q = c1874230ylO;
                    tempoImageView.LJIIZILJ();
                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                        animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
                        if (c1874200ylL2.LIZIZ) {
                            animatedDrawable2.start();
                        } else {
                            animatedDrawable2.stop();
                        }
                        tempoImageView.f = animatedDrawable2;
                        final Ref.IntRef intRef = new Ref.IntRef();
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0ylS
                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationFrame(AnimatedDrawable2 drawable, int i) {
                                Intrinsics.checkNotNullParameter(drawable, "drawable");
                                if (i == 0 && !booleanRef.element) {
                                    Function1<AnimatedDrawable2, Unit> animationStartListener = tempoImageView.getAnimationStartListener();
                                    if (animationStartListener != null) {
                                        animationStartListener.invoke(drawable);
                                    }
                                    booleanRef.element = true;
                                }
                                if (drawable.getFrameCount() - 1 == i) {
                                    Ref.IntRef intRef2 = intRef;
                                    int i2 = intRef2.element + 1;
                                    intRef2.element = i2;
                                    if (i2 >= tempoImageView.getLoopCount()) {
                                        drawable.stop();
                                        Function1<AnimatedDrawable2, Unit> animationStopListener = tempoImageView.getAnimationStopListener();
                                        if (animationStopListener != null) {
                                            animationStopListener.invoke(drawable);
                                        }
                                    }
                                }
                            }
                        });
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.v.TempoImageView$fetchResourceAndLoad$controllerListener$1", "onFinalImageSet", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                TempoImageView tempoImageView2 = this.LIZ;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    tempoImageView2.q = null;
                    ExtKt.LIZ(tempoImageView2, new ALambdaS562S0200000_37(tempoImageView2, thM1869exceptionOrNullimpl, 91));
                }
            }
        };
        Uri uri = Uri.parse(c1874200ylL.LIZ);
        C1870220yev.LIZLLL().LJIIL();
        AbstractDraweeControllerBuilder abstractDraweeControllerBuilder = (AbstractDraweeControllerBuilder) C1878540ysL.LIZ.LIZ().get();
        abstractDraweeControllerBuilder.setAutoPlayAnimations(false);
        abstractDraweeControllerBuilder.setControllerListener(baseControllerListener);
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
        if (resizeOptions != null && resizeOptions.width > 0 && resizeOptions.height > 0) {
            C1869390yda.LIZ("TempoImageView", new ALambdaS864S0100000_33(this, 134));
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
        }
        imageRequestBuilderNewBuilderWithSource.setRotationOptions(RotationOptions.autoRotateAtRenderTime());
        String str = c1874200ylL.LJ;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "high")) {
                priority = Priority.HIGH;
            } else if (Intrinsics.areEqual(lowerCase, "low")) {
                priority = Priority.LOW;
            } else {
                priority = Priority.MEDIUM;
            }
            if (priority != null) {
                imageRequestBuilderNewBuilderWithSource.setRequestPriority(priority);
            }
        }
        String str2 = c1874200ylL.LIZLLL;
        if (str2 != null && str2.length() != 0) {
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName(c1874200ylL.LIZLLL);
        }
        Integer num = c1874200ylL.LJI;
        if (num != null) {
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(new IterativeBoxBlurPostProcessor(num.intValue()));
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        this.l = imageRequestBuild;
        abstractDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        String str3 = c1874200ylL.LJFF;
        if (str3 != null && str3.length() != 0) {
            abstractDraweeControllerBuilder.setLowResImageRequest(ImageRequestBuilder.newBuilderWithSource(Uri.parse(str3)).build());
        }
        final AbstractDraweeController abstractDraweeControllerBuild = abstractDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "controllerBuilder.build()");
        Runnable runnable = new Runnable() { // from class: X.0ylN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setController(abstractDraweeControllerBuild);
            }
        };
        if (hasController() && !Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C1870400yfD c1870400yfD = C1870400yfD.LIZ;
            C1870400yfD.LIZJ(new RunnableC1869780yeD(null, new ALambdaS903S0100000_19(runnable, 64)), false);
        } else {
            runnable.run();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C1869390yda.LIZ("TempoImageView", new ALambdaS864S0100000_33(this, 135));
        super.onLayout(z, i, i2, i3, i4);
    }
}
