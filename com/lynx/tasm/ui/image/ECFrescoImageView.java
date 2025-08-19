package com.lynx.tasm.ui.image;

import X.C0XNL;
import X.C1776740wE9;
import X.C1886270z4o;
import X.C1886380z4z;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.model.ECImageLoadConfig;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.ui.image.helper.ImageSource;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ECFrescoImageView extends FrescoImageView {
    public float[] ecBorderRadii;
    public Object ecCallerContext;
    public AbstractDraweeControllerBuilder<?, ?, ?, ?> ecDraweeControllerBuilder;
    public int ecHeight;
    public int ecPaddingBottom;
    public int ecPaddingLeft;
    public int ecPaddingRight;
    public int ecPaddingTop;
    public String ecPiercedSrc;
    public String ecRawSrc;
    public ScalingUtils.ScaleType ecScaleType;
    public int ecWidth;
    public boolean isUseRadiusBitmap;

    public void com_lynx_tasm_ui_image_ECFrescoImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_lynx_tasm_ui_image_ECFrescoImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView, com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_lynx_tasm_ui_image_ECFrescoImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_ui_image_ECFrescoImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final Object getEcCallerContext() {
        return this.ecCallerContext;
    }

    private final boolean canUseRGB565() {
        if (!this.isUseRadiusBitmap && !Intrinsics.areEqual(getFrescoScaleType(), ScalingUtils.ScaleType.CENTER_CROP)) {
            return true;
        }
        return false;
    }

    public final void recordUseRadiusBitmap(boolean z) {
        this.isUseRadiusBitmap = z;
    }

    public final void setEcCallerContext(Object obj) {
        this.ecCallerContext = obj;
    }

    public static void com_lynx_tasm_ui_image_ECFrescoImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(ECFrescoImageView eCFrescoImageView) {
        eCFrescoImageView.com_lynx_tasm_ui_image_ECFrescoImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(eCFrescoImageView);
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView
    public ImageRequestBuilder createImageRequestBuilder(Uri uri) {
        ImageRequestBuilder imageRequestBuilderCreateImageRequestBuilder = super.createImageRequestBuilder(uri);
        C1886270z4o.LIZIZ(imageRequestBuilderCreateImageRequestBuilder, uri, this.ecCallerContext, canUseRGB565());
        Intrinsics.checkNotNullExpressionValue(imageRequestBuilderCreateImageRequestBuilder, "apply(...)");
        return imageRequestBuilderCreateImageRequestBuilder;
    }

    public final void setPiercedSrc(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.ecPiercedSrc = url;
        if (Intrinsics.areEqual(url, this.ecRawSrc)) {
            super.setSrcSkippingRedirection("");
        }
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView
    public void setSrc(String str) {
        this.ecRawSrc = str;
        if (str != null && Intrinsics.areEqual(str, this.ecPiercedSrc)) {
            setSrcSkippingRedirection("");
        } else {
            super.setSrc(str);
        }
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView
    public void setSrcSkippingRedirection(String str) {
        if (str != null && Intrinsics.areEqual(str, this.ecPiercedSrc)) {
            super.setSrcSkippingRedirection("");
        } else {
            super.setSrcSkippingRedirection(str);
        }
    }

    @Override // com.facebook.drawee.view.DraweeView
    public void setController(DraweeController draweeController) {
        AbstractDraweeController abstractDraweeControllerBuild;
        hookSetControllerForEC(getContext(), this.ecWidth, this.ecHeight, this.ecPaddingLeft, this.ecPaddingTop, this.ecPaddingRight, this.ecPaddingBottom, this.ecBorderRadii, this.ecScaleType, this.ecCallerContext, this.ecDraweeControllerBuilder);
        AbstractDraweeControllerBuilder<?, ?, ?, ?> abstractDraweeControllerBuilder = this.ecDraweeControllerBuilder;
        if (abstractDraweeControllerBuilder != null) {
            abstractDraweeControllerBuild = abstractDraweeControllerBuilder.build();
        } else {
            abstractDraweeControllerBuild = null;
        }
        super.setController(abstractDraweeControllerBuild);
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView
    public void onPostprocessorPreparing(List<Postprocessor> list) {
        String str;
        String str2;
        super.onPostprocessorPreparing(list);
        if (list == null) {
            return;
        }
        Object obj = this.ecCallerContext;
        if (obj instanceof C1886380z4z) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.core.imagex.ImageCallerContext");
            str = ((C1886380z4z) obj).LIZ;
            Object obj2 = this.ecCallerContext;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.bytedance.android.ec.core.imagex.ImageCallerContext");
            str2 = ((C1886380z4z) obj2).LIZIZ;
        } else {
            str = null;
            str2 = null;
        }
        if (ImageExtensionsKt.LIZJ(getSrc(), str, str2)) {
            ArrayList arrayList = new ArrayList(list);
            Postprocessor postprocessorLJIIJJI = ImageExtensionsKt.LJIIJJI();
            if (postprocessorLJIIJJI != null) {
                arrayList.add(postprocessorLJIIJJI);
            }
            Postprocessor postprocessorLIZ = C1776740wE9.LIZ(arrayList);
            if (postprocessorLIZ != null) {
                list.clear();
                list.add(postprocessorLIZ);
            }
            Object obj3 = this.ecCallerContext;
            if (obj3 instanceof C1886380z4z) {
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.bytedance.android.ec.core.imagex.ImageCallerContext");
                ((C1886380z4z) obj3).LJ("use_image_sr", ProfileManager.VERSION);
            }
        }
    }

    public static boolean com_lynx_tasm_ui_image_ECFrescoImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ECFrescoImageView eCFrescoImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(eCFrescoImageView.com_lynx_tasm_ui_image_ECFrescoImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, eCFrescoImageView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECFrescoImageView(Context context, AbstractDraweeControllerBuilder<?, ?, ?, ?> abstractDraweeControllerBuilder, GlobalImageLoadListener globalImageLoadListener, Object obj, LynxBaseUI lynxBaseUI) {
        super(context, abstractDraweeControllerBuilder, globalImageLoadListener, obj, lynxBaseUI);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxBaseUI, "lynxBaseUI");
        this.isUseRadiusBitmap = true;
        this.ecDraweeControllerBuilder = abstractDraweeControllerBuilder;
        this.ecCallerContext = obj;
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView
    public ImageRequest createImageRequest(ImageSource imageSource, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, ScalingUtils.ScaleType scaleType) {
        this.ecWidth = i;
        this.ecHeight = i2;
        this.ecPaddingLeft = i3;
        this.ecPaddingTop = i4;
        this.ecPaddingRight = i5;
        this.ecPaddingBottom = i6;
        this.ecBorderRadii = fArr;
        this.ecScaleType = scaleType;
        return super.createImageRequest(C1886270z4o.LIZJ(getContext(), imageSource, this.ecCallerContext), i, i2, i3, i4, i5, i6, fArr, scaleType);
    }

    private final void hookSetControllerForEC(Context context, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, ScalingUtils.ScaleType scaleType, Object obj, AbstractDraweeControllerBuilder<?, ?, ?, ?> abstractDraweeControllerBuilder) {
        ImageRequest imageRequest;
        Uri sourceUri;
        String string;
        ECImageLoadConfig value;
        if (context != null && (obj instanceof C1886380z4z) && (abstractDraweeControllerBuilder instanceof PipelineDraweeControllerBuilder) && (imageRequest = (ImageRequest) abstractDraweeControllerBuilder.getImageRequest()) != null && (sourceUri = imageRequest.getSourceUri()) != null && (string = sourceUri.toString()) != null && string.length() != 0) {
            C1886380z4z c1886380z4z = (C1886380z4z) obj;
            if (!canUseRGB565()) {
                value = ECImageLoadConfig.LIZIZ.getValue();
            } else {
                value = null;
            }
            String strLIZLLL = C1886270z4o.LIZLLL(context, i, i2, string, c1886380z4z, value);
            if (strLIZLLL != null && strLIZLLL.length() != 0) {
                Object[] objArr = {createImageRequest(new ImageSource(context, strLIZLLL), i, i2, i3, i4, i5, i6, fArr, scaleType), imageRequest};
                abstractDraweeControllerBuilder.setImageRequest(null);
                abstractDraweeControllerBuilder.setFirstAvailableImageRequests(objArr);
            }
            C1886270z4o.LIZ(c1886380z4z);
        }
    }
}
