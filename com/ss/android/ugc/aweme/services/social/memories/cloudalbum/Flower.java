package com.ss.android.ugc.aweme.services.social.memories.cloudalbum;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public final class Flower {
    public Bitmap.Config bitmapConfig;
    public Context context;
    public ImgDescriptor descriptor;
    public ImageDisplayListener displayListener;
    public int failureImage;
    public ScaleType failureImageScaleType;
    public String id;
    public Job imageLoadJob;
    public ImageView imageView;
    public String path;
    public int placeholder;
    public ScaleType placeholderScaleType;
    public CoroutineScope scope;
    public SmartImageView smartImageView;
    public String url;
    public int width = -1;
    public int height = -1;
    public ScaleType actualImageScaleType = ScaleType.CENTER_CROP;

    public static final class Builder {
        public final Flower flower = new Flower();

        public final Flower build() {
            return this.flower;
        }

        public final Builder bitmapConfig(Bitmap.Config config) {
            this.flower.setBitmapConfig(config);
            return this;
        }

        public final Builder descriptor(ImgDescriptor imgDescriptor) {
            this.flower.setDescriptor(imgDescriptor);
            return this;
        }

        public final Builder failureImage(int i) {
            this.flower.setFailureImage(i);
            return this;
        }

        public final Builder localPath(String str) {
            this.flower.setPath(str);
            return this;
        }

        public final Builder placeholder(int i) {
            this.flower.setPlaceholder(i);
            return this;
        }

        public final Builder remoteUrl(String str) {
            this.flower.setUrl(str);
            return this;
        }

        public final Builder requestHeight(int i) {
            this.flower.setHeight(i);
            return this;
        }

        public final Builder requestWidth(int i) {
            this.flower.setWidth(i);
            return this;
        }

        public final Builder actualImageScaleType(ScaleType scaleType) {
            Intrinsics.checkNotNullParameter(scaleType, "scaleType");
            this.flower.setActualImageScaleType(scaleType);
            return this;
        }

        public final Builder displayListener(ImageDisplayListener displayListener) {
            Intrinsics.checkNotNullParameter(displayListener, "displayListener");
            this.flower.setDisplayListener(displayListener);
            return this;
        }

        public final Builder failureImageScaleType(ScaleType scaleType) {
            Intrinsics.checkNotNullParameter(scaleType, "scaleType");
            this.flower.setFailureImageScaleType(scaleType);
            return this;
        }

        public final Builder into(SmartImageView smartImageView) {
            Intrinsics.checkNotNullParameter(smartImageView, "smartImageView");
            this.flower.setSmartImageView(smartImageView);
            return this;
        }

        public final Builder itemId(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.flower.setId(id);
            return this;
        }

        public final Builder placeholderScaleType(ScaleType scaleType) {
            Intrinsics.checkNotNullParameter(scaleType, "scaleType");
            this.flower.setPlaceholderScaleType(scaleType);
            return this;
        }

        public final Builder into(ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            this.flower.setImageView(imageView);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Builder with(Context context) {
            if (context != 0) {
                this.flower.setContext(context);
                if (context instanceof CoroutineScope) {
                    this.flower.scope = (CoroutineScope) context;
                }
                return this;
            }
            throw new RuntimeException("context cannot be null!");
        }

        public final Builder requestSize(int i, int i2) {
            this.flower.setWidth(i);
            this.flower.setHeight(i2);
            return this;
        }
    }

    public final ScaleType getActualImageScaleType() {
        return this.actualImageScaleType;
    }

    public final Bitmap.Config getBitmapConfig() {
        return this.bitmapConfig;
    }

    public final ImgDescriptor getDescriptor() {
        return this.descriptor;
    }

    public final ImageDisplayListener getDisplayListener() {
        return this.displayListener;
    }

    public final int getFailureImage() {
        return this.failureImage;
    }

    public final ScaleType getFailureImageScaleType() {
        return this.failureImageScaleType;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getId() {
        return this.id;
    }

    public final Job getImageLoadJob() {
        return this.imageLoadJob;
    }

    public final ImageView getImageView() {
        return this.imageView;
    }

    public final String getPath() {
        return this.path;
    }

    public final int getPlaceholder() {
        return this.placeholder;
    }

    public final ScaleType getPlaceholderScaleType() {
        return this.placeholderScaleType;
    }

    public final SmartImageView getSmartImageView() {
        return this.smartImageView;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    public final CoroutineScope getScope() {
        CoroutineScope coroutineScope = this.scope;
        if (coroutineScope == null) {
            return GlobalScope.INSTANCE;
        }
        return coroutineScope;
    }

    public final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public Flower() {
        ScaleType scaleType = ScaleType.CENTER;
        this.placeholderScaleType = scaleType;
        this.failureImageScaleType = scaleType;
        this.id = "";
    }

    public final void setBitmapConfig(Bitmap.Config config) {
        this.bitmapConfig = config;
    }

    public final void setDescriptor(ImgDescriptor imgDescriptor) {
        this.descriptor = imgDescriptor;
    }

    public final void setDisplayListener(ImageDisplayListener imageDisplayListener) {
        this.displayListener = imageDisplayListener;
    }

    public final void setFailureImage(int i) {
        this.failureImage = i;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setImageLoadJob(Job job) {
        this.imageLoadJob = job;
    }

    public final void setImageView(ImageView imageView) {
        this.imageView = imageView;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setPlaceholder(int i) {
        this.placeholder = i;
    }

    public final void setSmartImageView(SmartImageView smartImageView) {
        this.smartImageView = smartImageView;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setActualImageScaleType(ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "<set-?>");
        this.actualImageScaleType = scaleType;
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final void setFailureImageScaleType(ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "<set-?>");
        this.failureImageScaleType = scaleType;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setPlaceholderScaleType(ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "<set-?>");
        this.placeholderScaleType = scaleType;
    }
}
