package com.lynx.tasm.ui.image;

import X.C1776740wE9;
import X.C1886270z4o;
import X.C1886380z4z;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.model.ECImageLoadConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.lynx.tasm.ui.image.LynxImageManager;
import com.lynx.tasm.ui.image.helper.ImageSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ECLynxImageManager3 extends LynxImageManager {
    public float[] ecBorderRadii;
    public Object ecCallerContext;
    public Context ecContext;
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

    public final Object getEcCallerContext() {
        return this.ecCallerContext;
    }

    public final boolean canUseRGB565() {
        if (!this.isUseRadiusBitmap && getScaleType() != ScalingUtils.ScaleType.CENTER_CROP) {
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

    public final void setPiercedSrc(String str) {
        this.ecPiercedSrc = str;
        if (Intrinsics.areEqual(str, this.ecRawSrc)) {
            super.setSrcSkippingRedirection("");
        }
    }

    @Override // com.lynx.tasm.ui.image.LynxImageManager
    public void setSrc(String str) {
        this.ecRawSrc = str;
        if (str != null && Intrinsics.areEqual(str, this.ecPiercedSrc)) {
            super.setSrcSkippingRedirection("");
        } else {
            super.setSrc(str);
        }
    }

    @Override // com.lynx.tasm.ui.image.LynxImageManager
    public void setSrcSkippingRedirection(String str) {
        if (str != null && Intrinsics.areEqual(str, this.ecPiercedSrc)) {
            super.setSrcSkippingRedirection("");
        } else {
            super.setSrcSkippingRedirection(str);
        }
    }

    @Override // com.lynx.tasm.ui.image.LynxImageManager
    public void onPostprocessorPreparing(List<Postprocessor> list) {
        String str;
        C1886380z4z c1886380z4z;
        C1886380z4z c1886380z4z2;
        C1886380z4z c1886380z4z3;
        super.onPostprocessorPreparing(list);
        if (list == null) {
            return;
        }
        Object obj = this.ecCallerContext;
        boolean z = obj instanceof C1886380z4z;
        String str2 = null;
        if (z && (c1886380z4z3 = (C1886380z4z) obj) != null) {
            str = c1886380z4z3.LIZ;
        } else {
            str = null;
        }
        if (z && (c1886380z4z2 = (C1886380z4z) obj) != null) {
            str2 = c1886380z4z2.LIZIZ;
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
                Object obj2 = this.ecCallerContext;
                if ((obj2 instanceof C1886380z4z) && (c1886380z4z = (C1886380z4z) obj2) != null) {
                    c1886380z4z.LJ("use_image_sr", ProfileManager.VERSION);
                }
            }
        }
    }

    private final void hookSetControllerForEC(Context context, Object obj, LynxDraweeControllerBuilder lynxDraweeControllerBuilder) {
        ImageRequest imageRequest;
        ECImageLoadConfig value;
        if (context != null && (obj instanceof C1886380z4z) && (imageRequest = lynxDraweeControllerBuilder.getImageRequest()) != null && imageRequest.getSourceUri() != null) {
            String string = imageRequest.getSourceUri().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (string.length() == 0) {
                return;
            }
            if (!canUseRGB565()) {
                value = ECImageLoadConfig.LIZIZ.getValue();
            } else {
                value = null;
            }
            C1886380z4z c1886380z4z = (C1886380z4z) obj;
            String strLIZLLL = C1886270z4o.LIZLLL(context, this.ecWidth, this.ecHeight, string, c1886380z4z, value);
            if (strLIZLLL != null && strLIZLLL.length() != 0) {
                lynxDraweeControllerBuilder.setImageRequest(createImageRequest(new ImageSource(context, strLIZLLL), this.ecWidth, this.ecHeight, this.ecPaddingLeft, this.ecPaddingTop, this.ecPaddingRight, this.ecPaddingBottom, this.ecBorderRadii, this.ecScaleType));
            }
            C1886270z4o.LIZ(c1886380z4z);
        }
    }

    private final void hookSetControllerForEC(Context context, Object obj, AbstractDraweeControllerBuilder<?, ?, ?, ?> abstractDraweeControllerBuilder) {
        ImageRequest imageRequest;
        Uri sourceUri;
        String string;
        ECImageLoadConfig value;
        if (context != null && (obj instanceof C1886380z4z) && (abstractDraweeControllerBuilder instanceof PipelineDraweeControllerBuilder) && (imageRequest = (ImageRequest) abstractDraweeControllerBuilder.getImageRequest()) != null && (sourceUri = imageRequest.getSourceUri()) != null && (string = sourceUri.toString()) != null && string.length() != 0) {
            if (!canUseRGB565()) {
                value = ECImageLoadConfig.LIZIZ.getValue();
            } else {
                value = null;
            }
            C1886380z4z c1886380z4z = (C1886380z4z) obj;
            String strLIZLLL = C1886270z4o.LIZLLL(context, this.ecWidth, this.ecHeight, string, c1886380z4z, value);
            if (strLIZLLL != null && strLIZLLL.length() != 0) {
                Object[] objArr = {createImageRequest(new ImageSource(context, strLIZLLL), this.ecWidth, this.ecHeight, this.ecPaddingLeft, this.ecPaddingTop, this.ecPaddingRight, this.ecPaddingBottom, this.ecBorderRadii, this.ecScaleType), imageRequest};
                abstractDraweeControllerBuilder.setImageRequest(null);
                abstractDraweeControllerBuilder.setFirstAvailableImageRequests(objArr);
            }
            C1886270z4o.LIZ(c1886380z4z);
        }
    }

    public ECLynxImageManager3(Context context, AbstractDraweeControllerBuilder<?, ?, ?, ?> abstractDraweeControllerBuilder, GlobalImageLoadListener globalImageLoadListener, Object obj, LynxImageManager.DrawableReadyListener drawableReadyListener, boolean z) {
        super(context, abstractDraweeControllerBuilder, globalImageLoadListener, obj, drawableReadyListener, z);
        this.isUseRadiusBitmap = true;
        this.ecContext = context;
        this.ecCallerContext = obj;
        setImageRequestBuilderHook(new ImageRequestBuilderHook() { // from class: com.lynx.tasm.ui.image.ECLynxImageManager3.1
            @Override // com.lynx.tasm.ui.image.ImageRequestBuilderHook
            public final ImageRequestBuilder hookImageRequestBuilder(ImageRequestBuilder imageRequestBuilder) {
                C1886270z4o.LIZIZ(imageRequestBuilder, imageRequestBuilder.getSourceUri(), ECLynxImageManager3.this.getEcCallerContext(), ECLynxImageManager3.this.canUseRGB565());
                return imageRequestBuilder;
            }
        });
    }

    @Override // com.lynx.tasm.ui.image.LynxImageManager
    public ImageRequest createImageRequest(ImageSource imageSource, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, ScalingUtils.ScaleType scaleType) {
        this.ecWidth = i;
        this.ecHeight = i2;
        this.ecPaddingLeft = i3;
        this.ecPaddingTop = i4;
        this.ecPaddingRight = i5;
        this.ecPaddingBottom = i6;
        this.ecBorderRadii = fArr;
        this.ecScaleType = scaleType;
        ImageRequest imageRequestCreateImageRequest = super.createImageRequest(C1886270z4o.LIZJ(this.ecContext, imageSource, this.ecCallerContext), i, i2, i3, i4, i5, i6, fArr, scaleType);
        Intrinsics.checkNotNullExpressionValue(imageRequestCreateImageRequest, "createImageRequest(...)");
        return imageRequestCreateImageRequest;
    }
}
