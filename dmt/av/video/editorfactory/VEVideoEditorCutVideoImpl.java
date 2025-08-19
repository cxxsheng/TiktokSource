package dmt.av.video.editorfactory;

import X.C0SRG;
import X.C715310Ruw;
import X.InterfaceC714950RuM;
import android.content.Context;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.vesdk.VEEditor;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.VEPreviewParams;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VEVideoEditorCutVideoImpl extends VEVideoEditor {
    public VEVideoEditorCutVideoImpl(VideoEditorConfigure videoEditorConfigure) {
        super(videoEditorConfigure, ThreadPoolHelper.getScheduledExecutor());
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final boolean LJIIJ(VEPreviewMusicParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJIIJ(params);
        return false;
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final NLEEditor LJFF(InterfaceC714950RuM params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.setLoadMixImageOptimizeByVEUserConfig(true);
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        C715310Ruw.LIZJ(this, "", new ALambdaS291S0300000_17(params, nLEEditorLIZ, this, 36));
        return nLEEditorLIZ;
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final void LJJIIZI(InterfaceC714950RuM interfaceC714950RuM) {
        VEPreviewParams vEPreviewParams;
        boolean z;
        Triple triple;
        if ((interfaceC714950RuM instanceof VEPreviewParams) && (vEPreviewParams = (VEPreviewParams) interfaceC714950RuM) != null) {
            if (vEPreviewParams.getCanvasWidth() > 0 && vEPreviewParams.getCanvasHeight() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.LJIIZILJ != null && z) {
                LJIJI().LLIFFJFJJ(VEEditor.SCALE_MODE.SCALE_MODE_CENTER_INSIDE_WITH_2DENGINE);
                if (vEPreviewParams.getPageType() == 3) {
                    LJIJI().LLILLL(vEPreviewParams.getCanvasWidth(), vEPreviewParams.getCanvasHeight());
                    return;
                }
                SurfaceView surfaceView = this.LJIIZILJ;
                Intrinsics.checkNotNull(surfaceView);
                Intrinsics.checkNotNullExpressionValue(surfaceView.getContext(), "getContext(...)");
                int canvasWidth = vEPreviewParams.getCanvasWidth();
                int canvasHeight = vEPreviewParams.getCanvasHeight();
                List<EditVideoSegment> editVideoSegments = vEPreviewParams.getEditVideoSegments();
                if (editVideoSegments == null || !editVideoSegments.isEmpty()) {
                    triple = new Triple(Boolean.FALSE, Integer.valueOf(canvasWidth), Integer.valueOf(canvasHeight));
                } else {
                    triple = new Triple(Boolean.FALSE, Integer.valueOf(canvasWidth), Integer.valueOf(canvasHeight));
                }
                if (((Boolean) triple.getFirst()).booleanValue()) {
                    LJIJI().LLILLL(((Number) triple.getSecond()).intValue(), ((Number) triple.getThird()).intValue());
                    LJIJI().LJJIIJZLJL();
                } else {
                    LJIJI().LLILLL(vEPreviewParams.getCanvasWidth(), vEPreviewParams.getCanvasHeight());
                }
            }
        }
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final int LJJII(Context context, InterfaceC714950RuM params, SurfaceView surfaceView, LifecycleOwner lifecycleOwner) {
        VEPreviewParams vEPreviewParams;
        Intrinsics.checkNotNullParameter(params, "params");
        params.setLoadMixImageOptimizeByVEUserConfig(true);
        boolean z = params instanceof VEPreviewParams;
        if (z) {
            VEPreviewParams vEPreviewParams2 = (VEPreviewParams) params;
            if (vEPreviewParams2.singleImageCoverBitmapData != null) {
                vEPreviewParams2.setLoadImageOptimizeByVEUserConfig(true);
            }
        }
        super.LJJII(context, params, surfaceView, lifecycleOwner);
        if (z && (vEPreviewParams = (VEPreviewParams) params) != null) {
            LJIJI().LJJLJ(vEPreviewParams.mCanvasHeight / vEPreviewParams.mCanvasWidth);
            return 0;
        }
        return 0;
    }
}
