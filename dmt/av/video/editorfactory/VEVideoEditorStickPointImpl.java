package dmt.av.video.editorfactory;

import X.C0SRG;
import X.C715310Ruw;
import X.C717110Rxq;
import X.InterfaceC714950RuM;
import android.content.Context;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import dmt.av.video.VEPreviewMusicParams;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VEVideoEditorStickPointImpl extends C717110Rxq {
    public boolean LJJIJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public VEVideoEditorStickPointImpl(VideoEditorConfigure videoEditorConfigure) {
        ScheduledExecutorService scheduledExecutor = ThreadPoolHelper.getScheduledExecutor();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutor, "getScheduledExecutor(...)");
        super(videoEditorConfigure, scheduledExecutor);
        this.LJJIJ = true;
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditorDefaultImpl, dmt.av.video.editorfactory.VEVideoEditor
    public final NLEEditor LJFF(InterfaceC714950RuM params) {
        Intrinsics.checkNotNullParameter(params, "params");
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        C715310Ruw.LIZJ(this, "", new ALambdaS291S0300000_17(nLEEditorLIZ, this, params, 43));
        return nLEEditorLIZ;
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final boolean LJIIJ(VEPreviewMusicParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.l && this.LJJIJ) {
            this.LJJIJ = false;
            super.LJIIJ(params);
        }
        return false;
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditorDefaultImpl, dmt.av.video.editorfactory.VEVideoEditor
    public final int LJJII(Context context, InterfaceC714950RuM params, SurfaceView surfaceView, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJII(context, params, surfaceView, lifecycleOwner);
        return 0;
    }
}
