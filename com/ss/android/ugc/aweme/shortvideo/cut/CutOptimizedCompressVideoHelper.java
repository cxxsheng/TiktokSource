package com.ss.android.ugc.aweme.shortvideo.cut;

import X.AbstractC717190Rxy;
import X.C0RYX;
import X.C1ANI;
import X.C1ANJ;
import X.C1FEZ;
import X.C2268221DjV;
import Y.ACallableS389S0100000_1;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.editor.ASVEEditor;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEException;
import com.ss.android.vesdk.VEListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS179S0101000_35;
import kotlin.jvm.internal.ALambdaS31S0100001_35;
import kotlin.jvm.internal.ALambdaS33S0000100_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CutOptimizedCompressVideoHelper {
    public ASVEEditor LIZ;

    public final void LIZJ() {
        ASVEEditor aSVEEditor = this.LIZ;
        if (aSVEEditor != null) {
            aSVEEditor.destroy();
        }
    }

    public static void LIZ(Function0 function0) {
        Task.call(new ACallableS389S0100000_1(function0, 18), Task.UI_THREAD_EXECUTOR);
    }

    public final void LIZIZ(List<String> videoPathArray, C1ANJ settings, final VEListener.VEEditorCompileListener vEEditorCompileListener) {
        Intrinsics.checkNotNullParameter(videoPathArray, "videoPathArray");
        Intrinsics.checkNotNullParameter(settings, "settings");
        if (this.LIZ == null) {
            this.LIZ = new ASVEEditor(C1FEZ.LIZLLL());
        }
        ASVEEditor aSVEEditor = this.LIZ;
        ASVEEditor aSVEEditor2 = null;
        if (aSVEEditor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veEditor");
            aSVEEditor = null;
        }
        final String[] strArr = (String[]) videoPathArray.toArray(new String[0]);
        int iLJZL = aSVEEditor.LJZL(new AbstractC717190Rxy(strArr) { // from class: X.0Ry6
            public final String[] LIZ;

            {
                Intrinsics.checkNotNullParameter(strArr, "videoFilePaths");
                this.LIZ = strArr;
            }

            @Override // X.AbstractC717190Rxy
            public final int LIZ(VEEditor editor, boolean z) {
                Intrinsics.checkNotNullParameter(editor, "editor");
                if (z) {
                    editor.stop();
                }
                return editor.init(this.LIZ, null, null, VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL);
            }
        });
        if (iLJZL == 0) {
            int iLIZ = C0RYX.LIZ();
            ASVEEditor aSVEEditor3 = this.LIZ;
            if (aSVEEditor3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                aSVEEditor3 = null;
            }
            if (iLIZ <= 0) {
                iLIZ = 30;
            }
            aSVEEditor3.LJIILIIL(iLIZ);
            ASVEEditor aSVEEditor4 = this.LIZ;
            if (aSVEEditor4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                aSVEEditor4 = null;
            }
            aSVEEditor4.LLIILII(0, 1, 0.5f);
            ASVEEditor aSVEEditor5 = this.LIZ;
            if (aSVEEditor5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                aSVEEditor5 = null;
            }
            aSVEEditor5.LJIJJLI(1);
            ASVEEditor aSVEEditor6 = this.LIZ;
            if (aSVEEditor6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                aSVEEditor6 = null;
            }
            aSVEEditor6.LLILIL(C2268221DjV.LIZ().LJIJJ().getVideoWidth(), C2268221DjV.LIZ().LJIJJ().getVideoHeight());
            ASVEEditor aSVEEditor7 = this.LIZ;
            if (aSVEEditor7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                aSVEEditor7 = null;
            }
            aSVEEditor7.LLFZ(true);
            ASVEEditor aSVEEditor8 = this.LIZ;
            if (aSVEEditor8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                aSVEEditor8 = null;
            }
            int iPrepare = aSVEEditor8.prepare();
            if (iPrepare != 0) {
                LIZ(new ALambdaS179S0101000_35(vEEditorCompileListener, iPrepare, 0));
                return;
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            VEListener.VEEditorCompileListener vEEditorCompileListener2 = new VEListener.VEEditorCompileListener() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper$compile$3
                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                public final void onCompileDone() {
                    CreativeMonitorExperiment.LJII("tool_performance_import_compile", new ALambdaS33S0000100_35(System.currentTimeMillis() - jCurrentTimeMillis, 4));
                    CutOptimizedCompressVideoHelper cutOptimizedCompressVideoHelper = this;
                    ALambdaS866S0100000_35 aLambdaS866S0100000_35 = new ALambdaS866S0100000_35(vEEditorCompileListener, 294);
                    cutOptimizedCompressVideoHelper.getClass();
                    CutOptimizedCompressVideoHelper.LIZ(aLambdaS866S0100000_35);
                }

                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                public final void onCompileProgress(float f) {
                    CutOptimizedCompressVideoHelper cutOptimizedCompressVideoHelper = this;
                    ALambdaS31S0100001_35 aLambdaS31S0100001_35 = new ALambdaS31S0100001_35(vEEditorCompileListener, f, 1);
                    cutOptimizedCompressVideoHelper.getClass();
                    CutOptimizedCompressVideoHelper.LIZ(aLambdaS31S0100001_35);
                }

                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                public final void onCompileError(final int i, final int i2, final float f, final String str) {
                    CutOptimizedCompressVideoHelper cutOptimizedCompressVideoHelper = this;
                    final VEListener.VEEditorCompileListener vEEditorCompileListener3 = vEEditorCompileListener;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper$compile$3$onCompileError$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            VEListener.VEEditorCompileListener vEEditorCompileListener4 = vEEditorCompileListener3;
                            if (vEEditorCompileListener4 != null) {
                                vEEditorCompileListener4.onCompileError(i, i2, f, str);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    cutOptimizedCompressVideoHelper.getClass();
                    CutOptimizedCompressVideoHelper.LIZ(function0);
                }
            };
            ASVEEditor aSVEEditor9 = this.LIZ;
            if (aSVEEditor9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                aSVEEditor9 = null;
            }
            aSVEEditor9.LJIJJLI(1);
            ASVEEditor aSVEEditor10 = this.LIZ;
            if (aSVEEditor10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                aSVEEditor10 = null;
            }
            aSVEEditor10.LLJJIII().setSurfaceReDraw(true);
            List<VideoSegment> list = settings.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(EditPageModelExtension.LJIIIIZZ((VideoSegment) it.next()));
            }
            ASVEEditor aSVEEditor11 = this.LIZ;
            if (aSVEEditor11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                aSVEEditor11 = null;
            }
            C1ANI.LIZ(aSVEEditor11, arrayList);
            try {
                ASVEEditor aSVEEditor12 = this.LIZ;
                if (aSVEEditor12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                } else {
                    aSVEEditor2 = aSVEEditor12;
                }
                aSVEEditor2.LJLLILLLL(settings.LIZIZ, settings.LIZJ, C1ANI.LIZIZ(settings), vEEditorCompileListener2);
                return;
            } catch (VEException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.cut19", "com4", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
                LIZ(new ALambdaS560S0200000_35(vEEditorCompileListener2, e, 59));
                return;
            }
        }
        LIZ(new ALambdaS179S0101000_35(vEEditorCompileListener, iLJZL, 1));
    }
}
