package com.ss.android.ugc.aweme.emoji.utils;

import X.C1746130vQm;
import X.C1844710xzm;
import X.InterfaceC1744070vNS;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LoadParams {
    public RemoteImageView LIZ;
    public UrlModel LIZIZ;
    public String LIZJ;
    public BaseRequestListener LJFF;
    public boolean LJI;
    public Integer LJIIIZ;
    public String LJIIJ;
    public boolean LJIIJJI;
    public BaseControllerListener<ImageInfo> LJIIL;
    public Priority LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public Drawable LJIIZILJ;
    public ScalingUtils.ScaleType LJIJ;
    public Drawable LJIJI;
    public ScalingUtils.ScaleType LJIJJ;
    public Drawable LJIJJLI;
    public ScalingUtils.ScaleType LJIL;
    public ScalingUtils.ScaleType LJJ;
    public int LIZLLL = -1;
    public int LJ = -1;
    public boolean LJII = true;
    public Bitmap.Config LJIIIIZZ = Bitmap.Config.ARGB_8888;

    public static final class Builder {
        public final RemoteImageView LIZ;
        public final LoadParams LIZIZ = new LoadParams();

        public final LoadParams LIZ() {
            LoadParams loadParams = this.LIZIZ;
            loadParams.LIZ = this.LIZ;
            return loadParams;
        }

        public Builder(RemoteImageView remoteImageView) {
            this.LIZ = remoteImageView;
        }

        public final void LIZJ(Bitmap.Config config) {
            Intrinsics.checkNotNullParameter(config, "config");
            LoadParams loadParams = this.LIZIZ;
            loadParams.getClass();
            loadParams.LJIIIIZZ = config;
        }

        public final void LIZLLL(final InterfaceC1744070vNS interfaceC1744070vNS) {
            BaseControllerListener<ImageInfo> baseControllerListener;
            LoadParams loadParams = this.LIZIZ;
            if (interfaceC1744070vNS == null) {
                baseControllerListener = null;
            } else {
                baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0vNR
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str, Throwable th) {
                        interfaceC1744070vNS.onFail();
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onSubmit(String str, Object obj) {
                        interfaceC1744070vNS.R1();
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                        if (animatable != null) {
                            interfaceC1744070vNS.onSuccess();
                        }
                    }
                };
            }
            loadParams.LJIIL = baseControllerListener;
        }

        public final void LIZIZ(boolean z) {
            C1746130vQm c1746130vQmUserFrescoImCache;
            LoadParams loadParams = this.LIZIZ;
            boolean z2 = false;
            if (z) {
                IIMInternalService.Companion.getClass();
                IIMMainProxy imMainProxy = C1844710xzm.LIZ().getImMainProxy();
                if (imMainProxy != null && (c1746130vQmUserFrescoImCache = imMainProxy.userFrescoImCache()) != null && c1746130vQmUserFrescoImCache.LIZ) {
                    z2 = true;
                }
            }
            loadParams.LJIILLIIL = z2;
        }
    }
}
