package com.bytedance.android.xr.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xferrari.network.utils.XQExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class MayaAsyncImageView extends SimpleDraweeView {
    public final int a;
    public final int b;

    @Override // com.facebook.drawee.view.SimpleDraweeView
    public AbstractDraweeControllerBuilder getControllerBuilder() {
        AbstractDraweeControllerBuilder controllerBuilder = super.getControllerBuilder();
        controllerBuilder.reset();
        controllerBuilder.setOldController(getController());
        return controllerBuilder;
    }

    public void setPlaceHolderImage(Drawable drawable) {
        getHierarchy().setPlaceholderImage(drawable);
    }

    public void setPlaceHolderImage(int i) {
        getHierarchy().setPlaceholderImage(i);
    }

    public void setUrl(String str) {
        Uri uri;
        if (str == null) {
            uri = null;
        } else {
            uri = Uri.parse(str);
        }
        setImageURI(uri);
        setVisibility(getVisibility());
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.w.may1", "com_bytedance_android_xr_widget_MayaAsyncImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setAnimatedImage(String str) {
        ImageRequest imageRequestBuild;
        int i;
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        int i2 = this.a;
        if (i2 != -1 && (i = this.b) != -1) {
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i2, i));
            imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        } else {
            imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public void setUrlList(List<String> list) {
        ImageRequest imageRequestBuild;
        int i;
        if (list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                    int i2 = this.a;
                    if (i2 != -1 && (i = this.b) != -1) {
                        imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i2, i));
                        imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                    } else {
                        imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                    }
                    arrayList.add(imageRequestBuild);
                }
            }
            if (arrayList.size() > 0) {
                ImageRequest[] imageRequestArr = new ImageRequest[arrayList.size()];
                arrayList.toArray(imageRequestArr);
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
                setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
        }
    }

    public void setUrlListCanNull(List<String> list) {
        ImageRequest imageRequestBuild;
        int i;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                    int i2 = this.a;
                    if (i2 != -1 && (i = this.b) != -1) {
                        imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i2, i));
                        imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                    } else {
                        imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                    }
                    arrayList.add(imageRequestBuild);
                }
            }
        }
        int size = arrayList.size();
        ImageRequest[] imageRequestArr = new ImageRequest[size];
        arrayList.toArray(imageRequestArr);
        if (size == 0) {
            imageRequestArr = null;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
        setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public void setUrls(List<String> list) {
        ImageRequest imageRequestBuild;
        int i;
        LinkedList linkedList = new LinkedList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(it.next()));
            int i2 = this.a;
            if (i2 != -1 && (i = this.b) != -1) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i2, i));
                imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            } else {
                imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            }
            linkedList.add(imageRequestBuild);
        }
        if (linkedList.isEmpty()) {
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(linkedList.toArray(new ImageRequest[linkedList.size()]));
        setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public MayaAsyncImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
        this.b = -1;
    }

    public final void LJI(Integer num, Integer num2, String str) {
        ResizeOptions resizeOptions;
        if (TextUtils.isEmpty(str)) {
            XQExceptionMonitor.LIZ("MayaAsyncImageView_bindImage, url is null", XQExceptionMonitor.Module.ILLEGAL_PARAM, new IllegalArgumentException("MayaAsyncImageView_bindImage, url is null"));
            return;
        }
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        imageDecodeOptionsBuilder.setDecodeAllFrames(false);
        if (num != null && num2 != null) {
            resizeOptions = new ResizeOptions(num.intValue(), num2.intValue());
        } else {
            resizeOptions = null;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(new ImageDecodeOptions(imageDecodeOptionsBuilder));
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }
}
