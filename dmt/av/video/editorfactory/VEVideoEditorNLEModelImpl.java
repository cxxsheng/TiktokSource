package dmt.av.video.editorfactory;

import X.C0SRG;
import X.C715310Ruw;
import X.InterfaceC714950RuM;
import android.content.Context;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VEVideoEditorNLEModelImpl extends VEVideoEditor {
    public VEVideoEditorNLEModelImpl(VideoEditorConfigure videoEditorConfigure) {
        super(videoEditorConfigure, ThreadPoolHelper.getScheduledExecutor());
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final NLEEditor LJFF(InterfaceC714950RuM params) {
        Intrinsics.checkNotNullParameter(params, "params");
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        C715310Ruw.LIZJ(this, "", new ALambdaS291S0300000_17(params, this, nLEEditorLIZ, 42));
        return nLEEditorLIZ;
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final int LJJII(Context context, InterfaceC714950RuM params, SurfaceView surfaceView, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJII(context, params, surfaceView, lifecycleOwner);
        return 0;
    }
}
