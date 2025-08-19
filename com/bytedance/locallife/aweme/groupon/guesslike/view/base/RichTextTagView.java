package com.bytedance.locallife.aweme.groupon.guesslike.view.base;

import X.C0XNL;
import X.C1884370z1k;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.drawable.ForwardingDrawable;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class RichTextTagView extends DuxTextView {
    public boolean i;
    public boolean j;

    public RichTextTagView() {
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RichTextTagView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LJIJJLI();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJIL();
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        LJIJJLI();
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        LJIL();
    }

    private final C1884370z1k[] getImages() {
        if (this.i && length() > 0) {
            CharSequence text = getText();
            Intrinsics.checkNotNull(text, "null cannot be cast to non-null type android.text.Spanned");
            Object[] spans = ((Spanned) text).getSpans(0, length(), C1884370z1k.class);
            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
            return (C1884370z1k[]) spans;
        }
        return new C1884370z1k[0];
    }

    public final void LJIL() {
        for (C1884370z1k c1884370z1k : getImages()) {
            if (c1884370z1k != null) {
                ForwardingDrawable forwardingDrawable = c1884370z1k.d;
                if (forwardingDrawable != null) {
                    unscheduleDrawable(forwardingDrawable);
                }
                if (c1884370z1k != null && c1884370z1k.l) {
                    c1884370z1k.d.setCallback(null);
                    c1884370z1k.i = null;
                    Drawable drawable = c1884370z1k.b;
                    if (drawable != null) {
                        c1884370z1k.d.setDrawable(drawable);
                    }
                    c1884370z1k.c.scheduleDeferredRelease(c1884370z1k);
                }
            }
        }
        this.j = false;
    }

    public final void LJIJJLI() {
        int iHashCode;
        Context applicationContext;
        ImagePipelineFactory imagePipelineFactory;
        Context context;
        for (final C1884370z1k c1884370z1k : getImages()) {
            if (c1884370z1k != null) {
                c1884370z1k.l = true;
                if (!Intrinsics.areEqual(c1884370z1k.i, this)) {
                    c1884370z1k.d.setCallback(null);
                    if (c1884370z1k.i == null) {
                        c1884370z1k.i = this;
                        Drawable drawable = c1884370z1k.h;
                        if (drawable != null) {
                            c1884370z1k.d.setDrawable(drawable);
                        }
                        c1884370z1k.d.setCallback(c1884370z1k.i);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("has been attached to view:");
                        sb.append(c1884370z1k.i);
                        String strRelease = StringBuilderCache.release(sb);
                        strRelease.toString();
                        throw new IllegalStateException(strRelease);
                    }
                }
                c1884370z1k.c.cancelDeferredRelease(c1884370z1k);
                if (!c1884370z1k.g && !TextUtils.isEmpty(c1884370z1k.a)) {
                    c1884370z1k.g = true;
                    String str = c1884370z1k.a;
                    if (str != null) {
                        iHashCode = str.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    final String strValueOf = String.valueOf(iHashCode);
                    BaseDataSubscriber<CloseableReference<CloseableImage>> baseDataSubscriber = new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0z1j
                        @Override // com.facebook.datasource.BaseDataSubscriber
                        public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                            Throwable failureCause;
                            C1884370z1k c1884370z1k2 = c1884370z1k;
                            String str2 = strValueOf;
                            if (dataSource != null) {
                                failureCause = dataSource.getFailureCause();
                            } else {
                                failureCause = null;
                            }
                            c1884370z1k2.LIZIZ(str2, dataSource, failureCause, true);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.facebook.datasource.BaseDataSubscriber
                        public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                            int iHashCode2;
                            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                            boolean zIsFinished = dataSource.isFinished();
                            CloseableReference<CloseableImage> result = dataSource.getResult();
                            if (result != null) {
                                C1884370z1k c1884370z1k2 = c1884370z1k;
                                String str2 = strValueOf;
                                String str3 = c1884370z1k2.a;
                                if (str3 != null) {
                                    iHashCode2 = str3.hashCode();
                                } else {
                                    iHashCode2 = 0;
                                }
                                if (Intrinsics.areEqual(String.valueOf(iHashCode2), str2) && Intrinsics.areEqual(dataSource, c1884370z1k2.f) && c1884370z1k2.g) {
                                    try {
                                        Drawable drawableLIZ = c1884370z1k2.LIZ(result);
                                        CloseableReference<CloseableImage> closeableReference = c1884370z1k2.e;
                                        Drawable drawable2 = c1884370z1k2.h;
                                        c1884370z1k2.e = result;
                                        if (zIsFinished) {
                                            try {
                                                c1884370z1k2.f = null;
                                                if (drawable2 != drawableLIZ) {
                                                    c1884370z1k2.LIZJ(drawable2);
                                                    if (drawableLIZ != 0) {
                                                        c1884370z1k2.d.setDrawable(drawableLIZ);
                                                    }
                                                    if (drawableLIZ instanceof Animatable) {
                                                        ((Animatable) drawableLIZ).start();
                                                    }
                                                    c1884370z1k2.h = drawableLIZ;
                                                }
                                            } finally {
                                                if (drawable2 != null && drawable2 != drawableLIZ) {
                                                    c1884370z1k2.LIZJ(drawable2);
                                                }
                                                if (closeableReference != null && closeableReference != result) {
                                                    CloseableReference.closeSafely(closeableReference);
                                                }
                                            }
                                        }
                                        if (closeableReference != null && closeableReference != result) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.ba.dra42", "oneresint1", "java/lang/Exception", ProfileManager.VERSION);
                                        CloseableReference.closeSafely(result);
                                        c1884370z1k2.LIZIZ(str2, dataSource, e, zIsFinished);
                                        return;
                                    }
                                }
                                CloseableReference.closeSafely(result);
                                dataSource.close();
                                return;
                            }
                            if (zIsFinished) {
                                c1884370z1k.LIZIZ(strValueOf, dataSource, new NullPointerException(), true);
                            }
                        }
                    };
                    try {
                        imagePipelineFactory = ImagePipelineFactory.getInstance();
                        Intrinsics.checkNotNull(imagePipelineFactory);
                    } catch (NullPointerException e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.ba.dra42", "fetdec5im", "java/lang/NullPointerException", ProfileManager.VERSION);
                        RichTextTagView richTextTagView = c1884370z1k.i;
                        if (richTextTagView != null && (context = richTextTagView.getContext()) != null) {
                            applicationContext = context.getApplicationContext();
                        } else {
                            applicationContext = null;
                        }
                        ImagePipelineFactory.initialize(applicationContext);
                        imagePipelineFactory = ImagePipelineFactory.getInstance();
                        Intrinsics.checkNotNull(imagePipelineFactory);
                    }
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(c1884370z1k.a));
                    ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
                    imageDecodeOptionsBuilderNewBuilder.setDecodePreviewFrame(true);
                    imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilderNewBuilder.build());
                    DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = imagePipelineFactory.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), null);
                    Intrinsics.checkNotNullExpressionValue(dataSourceFetchDecodedImage, "fetchDecodedImage(...)");
                    c1884370z1k.f = dataSourceFetchDecodedImage;
                    dataSourceFetchDecodedImage.subscribe(baseDataSubscriber, UiThreadImmediateExecutorService.getInstance());
                }
            }
        }
        this.j = true;
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (this.i) {
            invalidate();
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.ba.RichTextTagView", "com_bytedance_locallife_aweme_groupon_guesslike_view_base_RichTextTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
        if (!super.verifyDrawable(who)) {
            if (this.i && (who instanceof ForwardingDrawable) && (((ForwardingDrawable) who).getCurrent() instanceof Animatable)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence text, TextView.BufferType bufferType) {
        Intrinsics.checkNotNullParameter(text, "text");
        boolean z = this.j;
        boolean z2 = false;
        if (this.i && z) {
            LJIL();
            this.i = false;
        }
        if (text instanceof Spanned) {
            Object[] spans = ((Spanned) text).getSpans(0, text.length(), C1884370z1k.class);
            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
            if (((C1884370z1k[]) spans).length == 0) {
                z2 = true;
            }
            this.i = !z2;
        }
        super.setText(text, bufferType);
        if (this.i && z) {
            LJIJJLI();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RichTextTagView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
