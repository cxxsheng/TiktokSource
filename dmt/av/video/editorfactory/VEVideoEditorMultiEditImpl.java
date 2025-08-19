package dmt.av.video.editorfactory;

import X.C0SRG;
import X.C715310Ruw;
import X.InterfaceC714950RuM;
import android.content.Context;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VESize;
import dmt.av.video.VEPreviewMusicParams;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VEVideoEditorMultiEditImpl extends VEVideoEditor {
    public static final /* synthetic */ int LJJIIZI = 0;

    public VEVideoEditorMultiEditImpl(VideoEditorConfigure videoEditorConfigure) {
        super(videoEditorConfigure, ThreadPoolHelper.getScheduledExecutor());
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final boolean LJIIJ(VEPreviewMusicParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJIIJ(params);
        return false;
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final NLEEditor LJFF(InterfaceC714950RuM iParams) {
        Intrinsics.checkNotNullParameter(iParams, "iParams");
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        C715310Ruw.LIZJ(this, "", new ALambdaS291S0300000_17(iParams, this, nLEEditorLIZ, 38));
        return nLEEditorLIZ;
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final void LJJIJIL(SurfaceView surfaceView) {
        if (surfaceView == null) {
            return;
        }
        SurfaceHolder holder = surfaceView.getHolder();
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0S0i
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder2) {
                Intrinsics.checkNotNullParameter(holder2, "holder");
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder holder2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Intrinsics.checkNotNullParameter(holder2, "holder");
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder2, int i, int i2, int i3) {
                boolean z;
                Intrinsics.checkNotNullParameter(holder2, "holder");
                VESize vESizeLJJJJLL = this.a.LJIJI().LJJJJLL(i2, i3);
                int i4 = vESizeLJJJJLL.width;
                int i5 = vESizeLJJJJLL.height;
                C718540S0j.LJI = i2;
                C718540S0j.LJII = i3;
                C718540S0j.LJIIIIZZ = i4;
                C718540S0j.LJIIIZ = i5;
                C0S1H c0s1hLJIJI = this.a.LJIJI();
                c0s1hLJIJI.LLIFFJFJJ(VEEditor.SCALE_MODE.SCALE_MODE_CENTER_INSIDE_WITH_2DENGINE);
                if (C718540S0j.LJFF > 0 && C718540S0j.LJ > 0) {
                    c0s1hLJIJI.LLILLL(C718540S0j.LJ, C718540S0j.LJFF);
                }
                C0S1H c0s1hLJIJI2 = this.a.LJIJI();
                if (C718540S0j.LJI > 0 && C718540S0j.LJII > 0 && C718540S0j.LJIIIIZZ > 0 && C718540S0j.LJIIIZ > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (C718540S0j.LIZLLL > 0 && C718540S0j.LIZJ > 0 && C718540S0j.LIZ > 0 && C718540S0j.LIZIZ > 0 && z) {
                    c0s1hLJIJI2.LJJIIZ(C718540S0j.LIZJ / C718540S0j.LJIIIIZZ, C718540S0j.LIZLLL / C718540S0j.LJIIIZ, 0.0f, -(((C718540S0j.LJI / 2) - (C718540S0j.LIZJ / 2)) - C718540S0j.LIZ), ((C718540S0j.LJII / 2) - (C718540S0j.LIZLLL / 2)) - C718540S0j.LIZIZ);
                }
            }
        };
        CallbackContextCarrier.captureAndSet(callback);
        holder.addCallback(callback);
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final int LJJII(Context context, InterfaceC714950RuM params, SurfaceView surfaceView, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJII(context, params, surfaceView, lifecycleOwner);
        return 0;
    }
}
