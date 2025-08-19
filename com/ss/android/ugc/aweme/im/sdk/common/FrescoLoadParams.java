package com.ss.android.ugc.aweme.im.sdk.common;

import X.InterfaceC1893170zFw;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.lighten.core.CircleOptions;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FrescoLoadParams {
    public ImageView LIZ;
    public ImageOriginListener LIZIZ;
    public UrlModel LIZJ;
    public String LIZLLL;
    public Priority LJIIIIZZ;
    public Postprocessor LJIIIZ;
    public Bitmap.Config LJIIJ;
    public BaseControllerListener<ImageInfo> LJIIJJI;
    public InterfaceC1893170zFw LJIIL;
    public RequestListener LJIILIIL;
    public String LJIILJJIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public String LJIL;
    public CircleOptions LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public boolean LJJII;
    public boolean LJJIII;
    public Drawable LJJIIJ;
    public ScalingUtils.ScaleType LJJIIJZLJL;
    public Drawable LJJIIZ;
    public ScalingUtils.ScaleType LJJIIZI;
    public Drawable LJJIJ;
    public ScalingUtils.ScaleType LJJIJIIJI;
    public ScalingUtils.ScaleType LJJIJIIJIL;
    public boolean LJJIJIL;
    public boolean LJJIJL;
    public int LJ = -1;
    public int LJFF = -1;
    public int LJI = -1;
    public float LJII = -1.0f;
    public int LJIILL = -1;
    public int LJIILLIIL = -1;
    public String LJIJJLI = "";

    public final void setAutoPlayAnimations(boolean z) {
        this.LJJIFFI = z;
    }

    public final void setConfig(Bitmap.Config config) {
        this.LJIIJ = config;
    }

    public final void setFrescoDisplayListener(BaseControllerListener<ImageInfo> baseControllerListener) {
        this.LJIIJJI = baseControllerListener;
    }

    public final void setLowUrl(String str) {
        this.LJIILJJIL = str;
    }

    public final void setPostprocessor(Postprocessor postprocessor) {
        this.LJIIIZ = postprocessor;
    }

    public final void setUrlModel(UrlModel urlModel) {
        this.LIZJ = urlModel;
    }

    public final void setUseEncrypt(boolean z) {
        this.LJIJI = z;
    }

    public final void setUsePrivate(boolean z) {
        this.LJIJ = z;
    }

    public final void setCallerId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIJJLI = str;
    }

    public FrescoLoadParams(ImageView imageView) {
        this.LIZ = imageView;
    }
}
