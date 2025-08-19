package com.ss.android.ugc.gamora.editor.v2.sticker.delegate;

import X.C0SFV;
import X.InterfaceC680210QfQ;
import X.InterfaceC736820SoX;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MediaPreviewDataDelegate implements InterfaceC736820SoX, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;

    @Override // X.InterfaceC736820SoX
    public final boolean LJFF() {
        return false;
    }

    @Override // X.InterfaceC736820SoX
    public final String LJIIIIZZ() {
        return null;
    }

    @Override // X.InterfaceC736820SoX
    public final boolean LJIIJ() {
        return false;
    }

    @Override // X.InterfaceC736820SoX
    public final boolean LJIIJJI() {
        return false;
    }

    @Override // X.InterfaceC736820SoX
    public final boolean LJIILL(String str) {
        return false;
    }

    @Override // X.InterfaceC736820SoX
    public final boolean LJLJJLL() {
        return false;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC736820SoX
    public final int LIZ() {
        return LJIILLIIL().mediaWidth;
    }

    @Override // X.InterfaceC736820SoX
    public final float LIZIZ() {
        return LJIILLIIL().previewStartTime;
    }

    @Override // X.InterfaceC736820SoX
    public final int LIZJ() {
        return LJIILLIIL().mediaHeight;
    }

    @Override // X.InterfaceC736820SoX
    public final List<String> LJIIL() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC736820SoX
    public final CanvasVideoData LJIILIIL() {
        return LJIILLIIL().canvasVideoData;
    }

    @Override // X.InterfaceC736820SoX
    public final MvCreateVideoData LJIILJJIL() {
        return LJIILLIIL().mvCreateVideoData;
    }

    @Override // X.InterfaceC736820SoX
    public final List<MediaModel> LJI() {
        List<MediaModel> mediaModelList = LJIILLIIL().getMediaModelList();
        Intrinsics.checkNotNullExpressionValue(mediaModelList, "getMediaModelList(...)");
        return mediaModelList;
    }

    @Override // X.InterfaceC736820SoX
    public final long LJII() {
        return LJIILLIIL().getMultiEditVideoStartTime();
    }

    public final VideoPublishEditModel LJIILLIIL() {
        return (VideoPublishEditModel) this.c.getValue();
    }

    @Override // X.InterfaceC736820SoX
    public final int LIZLLL() {
        C0SFV c0sfv = (C0SFV) this.b.getValue();
        if (c0sfv != null) {
            return c0sfv.getCanvasVideoWidth();
        }
        return LJIILLIIL().mVideoCanvasWidth;
    }

    @Override // X.InterfaceC736820SoX
    public final int[] LJ() {
        return IExternalService.Companion.ensureReady().modelService().videoPublishEditModelService().getOutVideoSizeExceptZero(LJIILLIIL());
    }

    @Override // X.InterfaceC736820SoX
    public final int LJIIIZ() {
        C0SFV c0sfv = (C0SFV) this.b.getValue();
        if (c0sfv != null) {
            return c0sfv.getCanvasVideoHeight();
        }
        return LJIILLIIL().mVideoCanvasHeight;
    }

    @Override // X.InterfaceC736820SoX
    public final Float getScale() {
        List<CanvasFilterParam> transformInfo;
        CanvasFilterParam canvasFilterParam;
        CanvasVideoData canvasVideoDataLJIILIIL = LJIILIIL();
        if (canvasVideoDataLJIILIIL != null && (transformInfo = canvasVideoDataLJIILIIL.getTransformInfo()) != null && (canvasFilterParam = (CanvasFilterParam) CollectionsKt___CollectionsKt.first((List) transformInfo)) != null) {
            return Float.valueOf(canvasFilterParam.getScaleFactor());
        }
        return null;
    }

    public MediaPreviewDataDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1135));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1134));
    }
}
