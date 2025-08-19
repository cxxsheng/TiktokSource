package com.tt.miniapp.util;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.tt.miniapp.util.FrescoImageUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class FrescoImageUtils {
    public static final FrescoImageUtils INSTANCE = new FrescoImageUtils();

    public interface IImageLoadResult {
        void onFail();

        void onSuccess();
    }

    public final ImageView createImageView(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, new ViewGroup.LayoutParams(i, i2));
        return simpleDraweeView;
    }

    public final void showImage(ImageView view, String url, final IImageLoadResult iImageLoadResult) {
        DraweeView draweeView;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        if ((view instanceof SimpleDraweeView) && (draweeView = (DraweeView) view) != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: com.tt.miniapp.util.FrescoImageUtils$showImage$1$controller$1
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public void onFailure(String str, Throwable th) {
                    FrescoImageUtils.IImageLoadResult iImageLoadResult2 = iImageLoadResult;
                    if (iImageLoadResult2 != null) {
                        iImageLoadResult2.onFail();
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    FrescoImageUtils.IImageLoadResult iImageLoadResult2 = iImageLoadResult;
                    if (iImageLoadResult2 != null) {
                        iImageLoadResult2.onSuccess();
                    }
                }
            });
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setUri(Uri.parse(url));
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
            ((GenericDraweeHierarchy) draweeView.getHierarchy()).setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
            draweeView.setController(abstractDraweeControllerBuild);
        }
    }
}
