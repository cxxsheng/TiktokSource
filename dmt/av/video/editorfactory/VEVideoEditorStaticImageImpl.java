package dmt.av.video.editorfactory;

import X.C0SRG;
import X.C715310Ruw;
import X.InterfaceC714950RuM;
import android.content.Context;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "除了换头像发日常、新人发日常外，没有现存入口使用了，只剩草稿存量")
/* loaded from: classes10.dex */
public final class VEVideoEditorStaticImageImpl extends VEVideoEditor {
    public VEVideoEditorStaticImageImpl(VideoEditorConfigure videoEditorConfigure) {
        super(videoEditorConfigure, ThreadPoolHelper.getScheduledExecutor());
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final NLEEditor LJFF(InterfaceC714950RuM iParams) {
        Intrinsics.checkNotNullParameter(iParams, "iParams");
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        C715310Ruw.LIZJ(this, "", new ALambdaS542S0200000_17(iParams, nLEEditorLIZ, 143));
        return nLEEditorLIZ;
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final int LJJII(Context context, InterfaceC714950RuM params, SurfaceView surfaceView, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJII(context, params, surfaceView, lifecycleOwner);
        return 0;
    }
}
