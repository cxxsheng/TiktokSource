package com.ss.android.ugc.aweme.shortvideo.infini.launcher;

import X.C2268221DjV;
import X.C545370LKi;
import X.C761870Tnq;
import X.C761880Tnr;
import X.InterfaceC753170TZo;
import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.experiment.CreationModelExperiment;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.RecordPerfData;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class InfiniGoNextLauncher {
    public final ShortVideoContext LIZ;

    public InfiniGoNextLauncher(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ = shortVideoContext;
    }

    public final void LIZIZ(Activity activity, InfiniComposer infiniComposer, Intent data) {
        String prePage;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
        Intrinsics.checkNotNullParameter(data, "data");
        RecordPerfData recordPerfData = (RecordPerfData) data.getParcelableExtra("extra_record_perf_data");
        if (recordPerfData == null || (prePage = recordPerfData.getPrePage()) == null) {
            prePage = "album";
        }
        boolean booleanExtra = data.getBooleanExtra("extra_from_note_click", false);
        if (CreationModelExperiment.LIZ()) {
            String str = this.LIZ.F;
            C761870Tnq c761870TnqLIZ = C761880Tnr.LIZ();
            Intrinsics.checkNotNull(str);
            c761870TnqLIZ.LIZJ(str, new InfiniGoNextLauncher$launchInfini$1(this, infiniComposer, data, prePage, booleanExtra, null));
            AVPerformance.a.step("av_video_infini_edit_first_frame", "Entrance_launch_activity");
            int intExtra = data.getIntExtra("extra_request_code", -1);
            InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
            infiniComposer.getEnterEditType();
            interfaceC753170TZoLJJIIJ.LJJJIL(activity, str, infiniComposer.getFirstFrameStartTime(), Integer.valueOf(intExtra));
            return;
        }
        CreationData creationDataLIZ = LIZ(infiniComposer, data, prePage, false);
        C545370LKi.LIZ(creationDataLIZ, this.LIZ.U6);
        C545370LKi.LIZIZ(creationDataLIZ, this.LIZ.U6, Boolean.valueOf(booleanExtra));
        ShortVideoContext shortVideoContext = this.LIZ;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        creationDataLIZ.setAlbumLiveStatus(shortVideoContext.l7);
        AVPerformance.a.step("av_video_infini_edit_first_frame", "Entrance_launch_activity");
        C2268221DjV.LIZ().LJJIIJ().LJIILL(activity, infiniComposer, creationDataLIZ, null);
    }

    public final void LIZJ(Activity activity, InfiniComposer infiniComposer, Intent data) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
        Intrinsics.checkNotNullParameter(data, "data");
        String stringExtra = data.getStringExtra("extra_perf_pre_page");
        if (stringExtra == null) {
            stringExtra = "camera_record_photo";
        }
        if (CreationModelExperiment.LIZ()) {
            String str = this.LIZ.F;
            C761870Tnq c761870TnqLIZ = C761880Tnr.LIZ();
            Intrinsics.checkNotNull(str);
            c761870TnqLIZ.LIZJ(str, new InfiniGoNextLauncher$launchInfiniWithoutCreation$1(this, infiniComposer, data, stringExtra, null));
            AVPerformance.a.step("av_video_infini_edit_first_frame", "Entrance_launch_activity");
            C2268221DjV.LIZ().LJJIIJ().LJIILJJIL(activity, str, infiniComposer.getFirstFrameStartTime(), Integer.valueOf(data.getIntExtra("extra_request_code", -1)));
            return;
        }
        CreationData creationDataLIZ = LIZ(infiniComposer, data, stringExtra, false);
        C545370LKi.LIZ(creationDataLIZ, this.LIZ.U6);
        C545370LKi.LIZIZ(creationDataLIZ, this.LIZ.U6, Boolean.FALSE);
        AVPerformance.a.step("av_video_infini_edit_first_frame", "Entrance_launch_activity");
        C2268221DjV.LIZ().LJJIIJ().LJIILL(activity, infiniComposer, creationDataLIZ, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012e A[EDGE_INSN: B:74:0x012e->B:57:0x012e BREAK  A[LOOP:2: B:53:0x011a->B:75:?]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cd A[EDGE_INSN: B:59:0x00cd->B:42:0x00cd BREAK  A[LOOP:1: B:28:0x008e->B:66:0x008e], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.shortvideo.infini.CreationData LIZ(com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r10, android.content.Intent r11, java.lang.String r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.launcher.InfiniGoNextLauncher.LIZ(com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer, android.content.Intent, java.lang.String, boolean):com.ss.android.ugc.aweme.shortvideo.infini.CreationData");
    }
}
