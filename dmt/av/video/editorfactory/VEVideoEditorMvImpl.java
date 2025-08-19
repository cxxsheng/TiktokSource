package dmt.av.video.editorfactory;

import X.C0SRG;
import X.C714510Rte;
import X.C715310Ruw;
import X.InterfaceC679930Qey;
import X.InterfaceC714950RuM;
import android.content.Context;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEMVExternalAlgorithmResult;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLETrackMV;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.List;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public final class VEVideoEditorMvImpl extends VEVideoEditor {
    public InterfaceC679930Qey LJJIIZI;
    public MvCreateVideoData LJJIJ;
    public List<String> LJJIJIIJI;

    public VEVideoEditorMvImpl(VideoEditorConfigure videoEditorConfigure) {
        super(videoEditorConfigure, ThreadPoolHelper.getScheduledExecutor());
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final void LJIILL(C714510Rte op) {
        Intrinsics.checkNotNullParameter(op, "op");
        super.LJIILL(op);
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final NLEEditor LJFF(InterfaceC714950RuM iParams) {
        Intrinsics.checkNotNullParameter(iParams, "iParams");
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        C715310Ruw.LIZJ(this, "", new ALambdaS291S0300000_17(iParams, this, nLEEditorLIZ, 40));
        return nLEEditorLIZ;
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final void LJIIJJI(VEVolumeChangeOp op) {
        Intrinsics.checkNotNullParameter(op, "op");
        C715310Ruw.LIZJ(this, "", new ALambdaS291S0300000_17(new Ref.BooleanRef(), this, op, 41));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00eb  */
    @Override // dmt.av.video.editorfactory.VEVideoEditor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(dmt.av.video.VEPreviewMusicParams r8) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dmt.av.video.editorfactory.VEVideoEditorMvImpl.LJIIJ(dmt.av.video.VEPreviewMusicParams):boolean");
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final int LJJII(Context context, InterfaceC714950RuM params, SurfaceView surfaceView, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJII(context, params, surfaceView, lifecycleOwner);
        C715310Ruw.LIZJ(this, "", new ALambdaS542S0200000_17(params, this, 142));
        return 0;
    }

    public static void LJJIZ(NLETrackMV nLETrackMV, String str, String str2, String str3, int i) {
        NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult = new NLEMVExternalAlgorithmResult();
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIILJJIL(str);
        nLEMVExternalAlgorithmResult.LIZLLL(nLEResourceNode);
        nLEMVExternalAlgorithmResult.LIZIZ(str2);
        NLEResourceNode nLEResourceNode2 = new NLEResourceNode();
        nLEResourceNode2.LJIILJJIL(str3);
        nLEMVExternalAlgorithmResult.LIZJ(nLEResourceNode2);
        nLEMVExternalAlgorithmResult.LJ(i);
        nLETrackMV.LJLJJL(nLEMVExternalAlgorithmResult);
    }
}
