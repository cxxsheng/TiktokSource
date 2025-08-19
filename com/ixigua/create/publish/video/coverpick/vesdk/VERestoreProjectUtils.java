package com.ixigua.create.publish.video.coverpick.vesdk;

import X.C0MIA;
import X.C1761130voy;
import X.C1770240w3f;
import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VERestoreProjectUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C0MIA project, C1770240w3f videoEditorManager) {
        int duration;
        C1761130voy c1761130voy;
        VEEditor vEEditor;
        C1761130voy c1761130voy2;
        VEEditor vEEditor2;
        Intrinsics.checkNotNullParameter(project, "project");
        Intrinsics.checkNotNullParameter(videoEditorManager, "videoEditorManager");
        int i = (int) project.LIZLLL;
        if (videoEditorManager.LIZ() && (c1761130voy2 = videoEditorManager.LIZ) != null && c1761130voy2.LIZJ && (vEEditor2 = c1761130voy2.LIZ) != null) {
            duration = vEEditor2.getDuration();
        } else {
            duration = 0;
        }
        if (duration != i) {
            if (videoEditorManager.LIZ() && (c1761130voy = videoEditorManager.LIZ) != null && c1761130voy.LIZJ && (vEEditor = c1761130voy.LIZ) != null) {
                vEEditor.setCanvasMinDuration(i, true);
            }
            videoEditorManager.LIZIZ(AFLambdaS365S0000000_12.get$arr$(119));
            return;
        }
        videoEditorManager.LIZIZ(AFLambdaS365S0000000_12.get$arr$(120));
    }
}
