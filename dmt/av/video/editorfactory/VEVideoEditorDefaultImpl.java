package dmt.av.video.editorfactory;

import X.C0SRG;
import X.C715310Ruw;
import X.C717020Rxh;
import X.C717100Rxp;
import X.InterfaceC714950RuM;
import X.InterfaceC717120Rxr;
import android.content.Context;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VEEditor;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS136S0400000_17;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class VEVideoEditorDefaultImpl extends VEVideoEditor {
    public final Lazy LJJIIZI;

    public C717100Rxp LJJIZ() {
        C717100Rxp c717100Rxp = new C717100Rxp();
        ((ArrayList) c717100Rxp.LIZ).add(new InterfaceC717120Rxr() { // from class: X.0Rxm
            @Override // X.InterfaceC717120Rxr
            public final AbstractC717190Rxy LIZIZ(InterfaceC714950RuM params) {
                ROTATE_DEGREE rotate_degree;
                Intrinsics.checkNotNullParameter(params, "params");
                ROTATE_DEGREE[] rotate_degreeArr = null;
                if (params.getVTrimIn() == null || params.getVTrimOut() == null) {
                    return null;
                }
                int[] rotateArray = params.getRotateArray();
                if (rotateArray != null) {
                    int length = rotateArray.length;
                    rotate_degreeArr = new ROTATE_DEGREE[length];
                    for (int i = 0; i < length; i++) {
                        int i2 = (rotateArray[i] + 360) % 360;
                        if (i2 != 90) {
                            if (i2 != 180) {
                                if (i2 != 270) {
                                    rotate_degree = ROTATE_DEGREE.ROTATE_NONE;
                                } else {
                                    rotate_degree = ROTATE_DEGREE.ROTATE_270;
                                }
                            } else {
                                rotate_degree = ROTATE_DEGREE.ROTATE_180;
                            }
                        } else {
                            rotate_degree = ROTATE_DEGREE.ROTATE_90;
                        }
                        rotate_degreeArr[i] = rotate_degree;
                    }
                }
                C717080Rxn c717080Rxn = new C717080Rxn(params.getVideoPaths());
                c717080Rxn.LIZIZ = params.getVTrimIn();
                c717080Rxn.LIZJ = params.getVTrimOut();
                c717080Rxn.LJ = params.getAudioPaths();
                c717080Rxn.LJFF = params.getSpeedArray();
                c717080Rxn.LJI = rotate_degreeArr;
                c717080Rxn.LIZIZ(VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL);
                return c717080Rxn;
            }

            @Override // X.InterfaceC717120Rxr
            public final C717020Rxh LIZ(InterfaceC714950RuM params, NLEEditor empty) {
                ROTATE_DEGREE[] rotate_degreeArr;
                ROTATE_DEGREE rotate_degree;
                Intrinsics.checkNotNullParameter(empty, "empty");
                Intrinsics.checkNotNullParameter(params, "params");
                int[] rotateArray = params.getRotateArray();
                if (rotateArray != null) {
                    int length = rotateArray.length;
                    rotate_degreeArr = new ROTATE_DEGREE[length];
                    for (int i = 0; i < length; i++) {
                        int i2 = (rotateArray[i] + 360) % 360;
                        if (i2 != 90) {
                            if (i2 != 180) {
                                if (i2 != 270) {
                                    rotate_degree = ROTATE_DEGREE.ROTATE_NONE;
                                } else {
                                    rotate_degree = ROTATE_DEGREE.ROTATE_270;
                                }
                            } else {
                                rotate_degree = ROTATE_DEGREE.ROTATE_180;
                            }
                        } else {
                            rotate_degree = ROTATE_DEGREE.ROTATE_90;
                        }
                        rotate_degreeArr[i] = rotate_degree;
                    }
                } else {
                    rotate_degreeArr = null;
                }
                C717080Rxn c717080Rxn = new C717080Rxn(params.getVideoPaths());
                c717080Rxn.LIZIZ = params.getVTrimIn();
                c717080Rxn.LIZJ = params.getVTrimOut();
                c717080Rxn.LJ = params.getAudioPaths();
                c717080Rxn.LJFF = params.getSpeedArray();
                c717080Rxn.LJI = rotate_degreeArr;
                c717080Rxn.LIZIZ(VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL);
                return C717030Rxi.LIZ(c717080Rxn, empty);
            }
        });
        return c717100Rxp;
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public NLEEditor LJFF(InterfaceC714950RuM params) {
        Intrinsics.checkNotNullParameter(params, "params");
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        C715310Ruw.LIZJ(this, "", new ALambdaS291S0300000_17(nLEEditorLIZ, this, params, 37));
        return nLEEditorLIZ;
    }

    public VEVideoEditorDefaultImpl(VideoEditorConfigure videoEditorConfigure, ScheduledExecutorService scheduledExecutorService) {
        super(videoEditorConfigure, scheduledExecutorService);
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1415));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, X.0Rxh] */
    public final C717020Rxh LJJIL(InterfaceC714950RuM params, NLEEditor empty) {
        Intrinsics.checkNotNullParameter(empty, "empty");
        Intrinsics.checkNotNullParameter(params, "params");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new C717020Rxh();
        C715310Ruw.LIZJ(this, "", new ALambdaS136S0400000_17(objectRef, (Ref.ObjectRef<C717020Rxh>) this, (VEVideoEditorDefaultImpl) empty, (NLEEditor) params, (InterfaceC714950RuM) 7));
        return (C717020Rxh) objectRef.element;
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public int LJJII(Context context, InterfaceC714950RuM params, SurfaceView surfaceView, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJII(context, params, surfaceView, lifecycleOwner);
        return 0;
    }
}
