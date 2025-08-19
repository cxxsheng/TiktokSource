package dmt.av.video.editorfactory;

import X.C0SRG;
import X.C714510Rte;
import X.C715310Ruw;
import X.InterfaceC714950RuM;
import android.content.Context;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import dmt.av.video.VEPreviewMusicParams;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public final class VEVideoEditorMusicEffectImpl extends VEVideoEditor {
    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final boolean LJIIJ(VEPreviewMusicParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return false;
    }

    public VEVideoEditorMusicEffectImpl(VideoEditorConfigure videoEditorConfigure) {
        super(videoEditorConfigure, ThreadPoolHelper.getScheduledExecutor());
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final NLEEditor LJFF(InterfaceC714950RuM iParams) {
        Intrinsics.checkNotNullParameter(iParams, "iParams");
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        C715310Ruw.LIZJ(this, "", new ALambdaS291S0300000_17(nLEEditorLIZ, iParams, this, 39));
        return nLEEditorLIZ;
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final void LJIIJJI(VEVolumeChangeOp op) {
        Intrinsics.checkNotNullParameter(op, "op");
        C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS490S0200000_17(op, new Ref.BooleanRef(), 480));
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final void LJIILL(C714510Rte op) {
        Intrinsics.checkNotNullParameter(op, "op");
        C715310Ruw.LIZIZ(this, "", LJIJI(), new ALambdaS490S0200000_17(op, new Ref.BooleanRef(), 481));
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final int LJJII(Context context, InterfaceC714950RuM params, SurfaceView surfaceView, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJII(context, params, surfaceView, lifecycleOwner);
        return 0;
    }
}
