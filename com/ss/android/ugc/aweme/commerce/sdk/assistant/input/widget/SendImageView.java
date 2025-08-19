package com.ss.android.ugc.aweme.commerce.sdk.assistant.input.widget;

import X.C0XNL;
import X.C1478905js;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SendImageView extends ECSmartImageView {
    public final Lazy c;
    public final Lazy d;
    public boolean e;
    public C1478905js f;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    private final String getEnableImage() {
        return (String) this.c.getValue();
    }

    private final String getUnableImage() {
        return (String) this.d.getValue();
    }

    public final void LJIIL(String str) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.into(this);
        lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.05jt
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                ECSmartImageView eCSmartImageView;
                if ((view instanceof ECSmartImageView) && (eCSmartImageView = (ECSmartImageView) view) != null && imageInfo != null) {
                    eCSmartImageView.setImageInfo(imageInfo);
                    eCSmartImageView.requestLayout();
                }
            }
        });
    }

    public final void LJI(C1478905js c1478905js) {
        String unableImage;
        String enableImage;
        this.f = c1478905js;
        if (this.e) {
            if (c1478905js == null || (enableImage = c1478905js.LIZIZ) == null) {
                enableImage = getEnableImage();
            }
            LJIIL(enableImage);
            return;
        }
        if (c1478905js == null || (unableImage = c1478905js.LIZ) == null) {
            unableImage = getUnableImage();
        }
        LJIIL(unableImage);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.inp.w.SendImageView", "com_ss_android_ugc_aweme_commerce_sdk_assistant_input_widget_SendImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setEnableState(boolean z) {
        String unableImage;
        String enableImage;
        if (this.e == z) {
            return;
        }
        this.e = z;
        if (z) {
            C1478905js c1478905js = this.f;
            if (c1478905js == null || (enableImage = c1478905js.LIZIZ) == null) {
                enableImage = getEnableImage();
            }
            LJIIL(enableImage);
            return;
        }
        C1478905js c1478905js2 = this.f;
        if (c1478905js2 == null || (unableImage = c1478905js2.LIZ) == null) {
            unableImage = getUnableImage();
        }
        LJIIL(unableImage);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SendImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 197));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 198));
        LJIIL(getUnableImage());
        setAdjustMode(33);
    }
}
