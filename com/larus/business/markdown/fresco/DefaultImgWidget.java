package com.larus.business.markdown.fresco;

import X.C0XNL;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS49S0100000_12;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.Spanned;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.viewbinding.ViewBinding;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.larus.business.markdown.api.depend.IMarkdownLogger;
import com.larus.business.markdown.api.depend.IMarkdownLoggerKt;
import com.larus.business.markdown.api.extplugin.image.ICustomImgLoader;
import com.larus.business.markdown.api.extplugin.image.ICustomImgSpan;
import com.larus.business.markdown.api.extplugin.image.ICustomImgWidget;
import com.larus.business.markdown.api.extplugin.image.ImageInfo;
import com.larus.business.markdown.api.extplugin.image.ImageLoaderInfo;
import com.larus.business.markdown.fresco.DefaultImgWidget;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes14.dex */
public final class DefaultImgWidget extends FrameLayout implements ICustomImgWidget {
    public final ICustomImgLoader a;
    public Size b;
    public Size c;
    public Job d;
    public final List<ICustomImgSpan> e;
    public final List<Pair<Integer, View>> f;
    public final List<ImageInfo> g;
    public final AtomicInteger h;

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgWidget
    public final View asView() {
        return this;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @DebugMetadata(c = "com.larus.business.markdown.fresco.DefaultImgWidget$bindData$1", f = "DefaultImgWidget.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.larus.business.markdown.fresco.DefaultImgWidget$bindData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ICustomImgSpan $span;
        public final /* synthetic */ Spanned $text;
        public final /* synthetic */ TextView $textView;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ICustomImgSpan iCustomImgSpan, Spanned spanned, TextView textView, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$span = iCustomImgSpan;
            this.$text = spanned;
            this.$textView = textView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DefaultImgWidget.this.new AnonymousClass1(this.$span, this.$text, this.$textView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r6v1, types: [T, com.larus.business.markdown.fresco.DefaultImgWidget$bindImage$2] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean z;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                final DefaultImgWidget defaultImgWidget = DefaultImgWidget.this;
                final ICustomImgSpan iCustomImgSpan = this.$span;
                Spanned spanned = this.$text;
                final TextView textView = this.$textView;
                defaultImgWidget.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(defaultImgWidget);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(defaultImgWidget.getContext()), R.layout.__res_0x7f0d23e2, defaultImgWidget, false);
                defaultImgWidget.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                final SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fil);
                if (simpleDraweeView != null) {
                    final ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    new ViewBinding(constraintLayout, simpleDraweeView) { // from class: X.0XIa
                        public final ConstraintLayout LIZ;

                        @Override // androidx.viewbinding.ViewBinding
                        public final View getRoot() {
                            return this.LIZ;
                        }

                        {
                            this.LIZ = constraintLayout;
                        }
                    };
                    Intrinsics.checkNotNullExpressionValue(constraintLayout, "binding.root");
                    ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = -1;
                        layoutParams.height = -1;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams);
                        defaultImgWidget.LIZIZ(spanned, iCustomImgSpan);
                        final int width = defaultImgWidget.c.getWidth();
                        final int height = defaultImgWidget.c.getHeight();
                        try {
                            simpleDraweeView.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadius(iCustomImgSpan.getImgCornerRadius()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(simpleDraweeView, new View.OnLongClickListener() { // from class: X.0XIZ
                                @Override // android.view.View.OnLongClickListener
                                public final boolean onLongClick(View view) {
                                    TextView textView2 = textView;
                                    Intrinsics.checkNotNullParameter(textView2, "$textView");
                                    return textView2.performLongClick();
                                }
                            });
                            final ImageLoaderInfo imageLoaderInfo = new ImageLoaderInfo(simpleDraweeView, textView, iCustomImgSpan, defaultImgWidget.f, defaultImgWidget.g, defaultImgWidget.h, width, height);
                            ICustomImgLoader iCustomImgLoader = defaultImgWidget.a;
                            if (iCustomImgLoader != null && iCustomImgLoader.getEnableCustomHandle()) {
                                defaultImgWidget.a.handle(imageLoaderInfo);
                                z = true;
                            } else {
                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                z = true;
                                try {
                                    iCustomImgSpan = iCustomImgSpan;
                                    ?? r6 = new Function0<Unit>() { // from class: com.larus.business.markdown.fresco.DefaultImgWidget$bindImage$2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(iCustomImgSpan.getUrl()));
                                            imageRequestBuilderNewBuilderWithSource.setLocalThumbnailPreviewsEnabled(true);
                                            imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(width, height));
                                            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                                            final SimpleDraweeView simpleDraweeView2 = simpleDraweeView;
                                            final DefaultImgWidget defaultImgWidget2 = defaultImgWidget;
                                            final ICustomImgSpan iCustomImgSpan2 = iCustomImgSpan;
                                            final Ref.ObjectRef<Function0<Unit>> objectRef2 = objectRef;
                                            final ImageLoaderInfo imageLoaderInfo2 = imageLoaderInfo;
                                            BaseControllerListener<com.facebook.imagepipeline.image.ImageInfo> baseControllerListener = new BaseControllerListener<com.facebook.imagepipeline.image.ImageInfo>() { // from class: X.0XIX
                                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                                public final void onSubmit(String str, Object obj2) {
                                                    simpleDraweeView2.getHierarchy().setPlaceholderImage(ContextCompat.getDrawable(defaultImgWidget2.getContext(), R.drawable.__res_0x7f084556), ScalingUtils.ScaleType.CENTER_CROP);
                                                }

                                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                                public final void onFailure(String str, Throwable th) {
                                                    if (iCustomImgSpan2.getUrl().length() == 0) {
                                                        simpleDraweeView2.getHierarchy().setPlaceholderImage(ContextCompat.getDrawable(defaultImgWidget2.getContext(), R.drawable.__res_0x7f084555), ScalingUtils.ScaleType.CENTER_CROP);
                                                    } else {
                                                        simpleDraweeView2.getHierarchy().setPlaceholderImage(ContextCompat.getDrawable(defaultImgWidget2.getContext(), R.drawable.__res_0x7f084554), ScalingUtils.ScaleType.CENTER_CROP);
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView2, new ACListenerS49S0100000_12(objectRef2, 10));
                                                    }
                                                }

                                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                                public final void onFinalImageSet(String id, Object obj2, Animatable animatable) {
                                                    Intrinsics.checkNotNullParameter(id, "id");
                                                    if (obj2 != null) {
                                                        simpleDraweeView2.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                                                        Integer imgBgColor = iCustomImgSpan2.getImgBgColor();
                                                        if (imgBgColor != null) {
                                                            DefaultImgWidget defaultImgWidget3 = defaultImgWidget2;
                                                            SimpleDraweeView simpleDraweeView3 = simpleDraweeView2;
                                                            imgBgColor.intValue();
                                                            simpleDraweeView3.getHierarchy().setActualImageColorFilter(new PorterDuffColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(defaultImgWidget3.getContext(), R.color.__res_0x7f0615db), PorterDuff.Mode.DST_OVER));
                                                        }
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView2, new ACListenerS33S0200000_20(imageLoaderInfo2, defaultImgWidget2, 24));
                                                    }
                                                }
                                            };
                                            SimpleDraweeView simpleDraweeView3 = simpleDraweeView;
                                            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
                                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setTapToRetryEnabled(false);
                                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
                                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
                                            simpleDraweeView3.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    objectRef.element = r6;
                                    r6.invoke();
                                } catch (Throwable th) {
                                    th = th;
                                    IMarkdownLogger markdownLoggerDelegate = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
                                    if (markdownLoggerDelegate != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("error:");
                                        sb.append(th.getMessage());
                                        sb.append(",url:");
                                        sb.append(iCustomImgSpan.getUrl());
                                        markdownLoggerDelegate.e("DefaultImgWidget", StringBuilderCache.release(sb));
                                    }
                                    final int imgCornerRadius = iCustomImgSpan.getImgCornerRadius();
                                    defaultImgWidget.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08L3
                                        @Override // android.view.ViewOutlineProvider
                                        public final void getOutline(View view, Outline outline) {
                                            Intrinsics.checkNotNullParameter(view, "view");
                                            Intrinsics.checkNotNullParameter(outline, "outline");
                                            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), imgCornerRadius);
                                        }
                                    });
                                    defaultImgWidget.setClipToOutline(z);
                                    return Unit.INSTANCE;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z = true;
                        }
                        final int imgCornerRadius2 = iCustomImgSpan.getImgCornerRadius();
                        defaultImgWidget.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08L3
                            @Override // android.view.ViewOutlineProvider
                            public final void getOutline(View view, Outline outline) {
                                Intrinsics.checkNotNullParameter(view, "view");
                                Intrinsics.checkNotNullParameter(outline, "outline");
                                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), imgCornerRadius2);
                            }
                        });
                        defaultImgWidget.setClipToOutline(z);
                        return Unit.INSTANCE;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                throw new NullPointerException("Missing required view with ID: ".concat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getResources().getResourceName(R.id.fil)));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgWidget
    public final void LIZ(Spanned text, ICustomImgSpan span) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(span, "span");
        LIZIZ(text, span);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultImgWidget(Context context, ICustomImgLoader iCustomImgLoader) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = iCustomImgLoader;
        this.b = new Size(0, 0);
        this.c = new Size(0, 0);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new AtomicInteger(0);
    }

    public final void LIZIZ(Spanned spanned, ICustomImgSpan iCustomImgSpan) {
        ((ArrayList) this.e).clear();
        List<ICustomImgSpan> list = this.e;
        int i = 0;
        Object[] spans = spanned.getSpans(0, spanned.length(), ICustomImgSpan.class);
        Intrinsics.checkNotNullExpressionValue(spans, "text.getSpans(0, text.le…ustomImgSpan::class.java)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : spans) {
            if (((ICustomImgSpan) obj).getWidget() != null) {
                arrayList.add(obj);
            }
        }
        ((ArrayList) list).addAll(CollectionsKt___CollectionsKt.reversed(arrayList));
        ((ArrayList) this.f).clear();
        List<Pair<Integer, View>> list2 = this.f;
        List<ICustomImgSpan> list3 = this.e;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        for (ICustomImgSpan iCustomImgSpan2 : list3) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Integer numValueOf = Integer.valueOf(i);
            ICustomImgWidget widget = iCustomImgSpan2.getWidget();
            Intrinsics.checkNotNull(widget);
            arrayList2.add(TuplesKt.to(numValueOf, widget.asView()));
            i = i2;
        }
        ((ArrayList) list2).addAll(arrayList2);
        ((ArrayList) this.g).clear();
        List<ImageInfo> list4 = this.g;
        List<ICustomImgSpan> list5 = this.e;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        Iterator<ICustomImgSpan> it = list5.iterator();
        while (it.hasNext()) {
            String url = it.next().getUrl();
            arrayList3.add(new ImageInfo(url, url, url));
        }
        ((ArrayList) list4).addAll(arrayList3);
        this.h.set(((ArrayList) this.e).indexOf(iCustomImgSpan));
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgWidget
    public final Size bindData(TextView textView, Spanned text, ICustomImgSpan span, Rect rect, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(span, "span");
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.b = new Size(rect.width(), rect.height());
        this.c = new Size(rect.width(), rect.height());
        Job job = this.d;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.d = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new AnonymousClass1(span, text, textView, null), 3, null);
        return this.b;
    }
}
