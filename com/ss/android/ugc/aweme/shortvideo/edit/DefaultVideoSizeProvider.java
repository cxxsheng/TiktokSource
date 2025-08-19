package com.ss.android.ugc.aweme.shortvideo.edit;

import X.AbstractC756520TfD;
import X.C1776250wDM;
import X.C1G59;
import X.C542540L9l;
import X.C704590Rde;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes11.dex */
public final class DefaultVideoSizeProvider extends AbstractC756520TfD {
    public int canvasHeight;
    public int canvasWidth;
    public final VideoPublishEditModel editModel;

    public final VideoPublishEditModel getEditModel() {
        return this.editModel;
    }

    @Override // X.C0SFV
    public int getCanvasVideoHeight() {
        if (this.canvasHeight == 0) {
            initCanvasSize();
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultVideoSizeProvider->getCanvasVideoHeight: ");
        sb.append(this.canvasHeight);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        return this.canvasHeight;
    }

    @Override // X.C0SFV
    public int getCanvasVideoWidth() {
        if (this.canvasWidth == 0) {
            initCanvasSize();
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultVideoSizeProvider->getCanvasVideoWidth: ");
        sb.append(this.canvasWidth);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        return this.canvasWidth;
    }

    @Override // X.C0SFV
    public int getCompileVideoHeight() {
        if (getNeedExpandCompiledSize()) {
            int canvasVideoHeight = getCanvasVideoHeight();
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DefaultVideoSizeProvider->getCompileVideoHeight1: ");
            sb.append(canvasVideoHeight);
            C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
            return canvasVideoHeight;
        }
        int iVideoHeight = this.editModel.videoHeight();
        C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DefaultVideoSizeProvider->getCompileVideoHeight2: ");
        sb2.append(iVideoHeight);
        C1G59.LIZJ(c1776250wDM2, StringBuilderCache.release(sb2));
        return iVideoHeight;
    }

    @Override // X.C0SFV
    public int getCompileVideoWidth() {
        if (getNeedExpandCompiledSize()) {
            int canvasVideoWidth = getCanvasVideoWidth();
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DefaultVideoSizeProvider->getCompileVideoWidth1: ");
            sb.append(canvasVideoWidth);
            C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
            return canvasVideoWidth;
        }
        int iVideoWidth = this.editModel.videoWidth();
        C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DefaultVideoSizeProvider->getCompileVideoWidth2: ");
        sb2.append(iVideoWidth);
        C1G59.LIZJ(c1776250wDM2, StringBuilderCache.release(sb2));
        return iVideoWidth;
    }

    private final void initCanvasSize() {
        int iCeil;
        if (this.editModel.getEditContextModel().isPhotoMvMode()) {
            if (this.editModel.isPhotoMvMode1080p) {
                this.canvasWidth = 1080;
                this.canvasHeight = 1920;
                return;
            } else {
                this.canvasWidth = OpenOptimizeTakePhotoMaxW.OPTION_W;
                this.canvasHeight = OpenOptimizeTakePhotoMaxH.OPTION_H;
                return;
            }
        }
        if (this.editModel.fromDraft() && this.editModel.hasStickers()) {
            VideoPublishEditModel videoPublishEditModel = this.editModel;
            int iVideoWidth = videoPublishEditModel.mVideoCanvasWidth;
            if (iVideoWidth <= 0) {
                iVideoWidth = videoPublishEditModel.videoWidth();
            }
            this.canvasWidth = iVideoWidth;
            VideoPublishEditModel videoPublishEditModel2 = this.editModel;
            int iVideoHeight = videoPublishEditModel2.mVideoCanvasHeight;
            if (iVideoHeight <= 0) {
                iVideoHeight = videoPublishEditModel2.videoHeight();
            }
            this.canvasHeight = iVideoHeight;
            return;
        }
        boolean zLIZIZ = C542540L9l.LIZIZ(this.editModel.videoWidth(), this.editModel.videoHeight());
        int canvasWidth = getCanvasWidth(zLIZIZ);
        this.canvasWidth = canvasWidth;
        if (zLIZIZ) {
            iCeil = this.editModel.videoHeight();
        } else {
            iCeil = (int) (16 * Math.ceil(canvasWidth / 9.0d));
        }
        this.canvasHeight = iCeil;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canvasWidth : ");
        sb.append(this.canvasWidth);
        sb.append("  + canvasHeight: ");
        sb.append(this.canvasHeight);
        StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultVideoSizeProvider(VideoPublishEditModel editModel) {
        super(editModel);
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.editModel = editModel;
    }

    public final void setCanvasVideoHeight(int i) {
        this.canvasHeight = i;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultVideoSizeProvider->setCanvasVideoHeight: ");
        sb.append(this.canvasHeight);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
    }

    public final void setCanvasVideoWidth(int i) {
        this.canvasWidth = i;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultVideoSizeProvider->setCanvasVideoWidth: ");
        sb.append(this.canvasWidth);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
    }

    private final int getCanvasWidth(boolean z) {
        if (z) {
            return this.editModel.videoWidth();
        }
        if (this.editModel.getCutSameResolutionFlag() == 2) {
            return 1080;
        }
        int cutSameResolutionFlag = this.editModel.getCutSameResolutionFlag();
        int i = OpenOptimizeTakePhotoMaxW.OPTION_W;
        if (cutSameResolutionFlag == 1) {
            return OpenOptimizeTakePhotoMaxW.OPTION_W;
        }
        int[] iArrLJII = C704590Rde.LJII();
        if (iArrLJII != null) {
            i = iArrLJII[0];
        }
        return ato16(RangesKt___RangesKt.coerceAtMost(this.editModel.videoWidth(), i));
    }
}
