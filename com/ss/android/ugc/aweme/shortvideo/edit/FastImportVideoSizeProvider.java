package com.ss.android.ugc.aweme.shortvideo.edit;

import X.AbstractC756520TfD;
import X.C542540L9l;
import X.C704590Rde;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes11.dex */
public class FastImportVideoSizeProvider extends AbstractC756520TfD {
    public int calcTargetWidth;
    public int calvTargetHeight;
    public int canvasHeight;
    public int canvasWidth;
    public final VideoPublishEditModel editModel;

    public final int getCalcTargetWidth() {
        return this.calcTargetWidth;
    }

    public final int getCalvTargetHeight() {
        return this.calvTargetHeight;
    }

    public final VideoPublishEditModel getEditModel() {
        return this.editModel;
    }

    @Override // X.C0SFV
    public int getCanvasVideoHeight() {
        initSize();
        return this.canvasHeight;
    }

    @Override // X.C0SFV
    public int getCanvasVideoWidth() {
        initSize();
        return this.canvasWidth;
    }

    @Override // X.C0SFV
    public int getCompileVideoHeight() {
        initSize();
        if (getNeedExpandCompiledSize()) {
            return this.canvasHeight;
        }
        return this.calvTargetHeight;
    }

    @Override // X.C0SFV
    public int getCompileVideoWidth() {
        initSize();
        if (getNeedExpandCompiledSize()) {
            return this.canvasWidth;
        }
        return this.calcTargetWidth;
    }

    public final void initSize() {
        int i;
        int iAto16;
        int iCeil;
        if (this.editModel.clipSupportCut() || getForceUpdate()) {
            this.calcTargetWidth = 0;
            this.canvasWidth = 0;
            setForceUpdate(false);
        }
        if (this.calcTargetWidth == 0 || this.calvTargetHeight == 0) {
            if (!this.editModel.isFastImport()) {
                this.calcTargetWidth = this.editModel.videoWidth();
                this.calvTargetHeight = this.editModel.videoHeight();
            } else {
                VESize vESizeCalcTargetRes = VEUtils.calcTargetRes(new int[]{getSourceVideoWidth(true)}, new int[]{getSourceVideoHeight(true)}, new ROTATE_DEGREE[]{ROTATE_DEGREE.ROTATE_NONE}, this.editModel.getPreviewInfo().getPreviewWidth());
                this.calcTargetWidth = vESizeCalcTargetRes.width;
                this.calvTargetHeight = vESizeCalcTargetRes.height;
            }
        }
        if (this.canvasWidth == 0 || this.canvasHeight == 0) {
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
            if (zLIZIZ) {
                iAto16 = this.editModel.videoWidth();
            } else {
                int[] iArrLJII = C704590Rde.LJII();
                if (iArrLJII != null) {
                    i = iArrLJII[0];
                } else {
                    i = OpenOptimizeTakePhotoMaxW.OPTION_W;
                }
                iAto16 = ato16(RangesKt___RangesKt.coerceAtMost(this.editModel.videoWidth(), i));
            }
            this.canvasWidth = iAto16;
            if (zLIZIZ) {
                iCeil = this.editModel.videoHeight();
            } else {
                iCeil = (int) (16 * Math.ceil(iAto16 / 9.0d));
            }
            this.canvasHeight = iCeil;
        }
    }

    public final void setCalcTargetWidth(int i) {
        this.calcTargetWidth = i;
    }

    public final void setCalvTargetHeight(int i) {
        this.calvTargetHeight = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastImportVideoSizeProvider(VideoPublishEditModel editModel) {
        super(editModel);
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.editModel = editModel;
    }
}
