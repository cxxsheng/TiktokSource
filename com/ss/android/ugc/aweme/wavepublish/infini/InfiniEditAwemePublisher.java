package com.ss.android.ugc.aweme.wavepublish.infini;

import X.C0T50;
import X.C0T5N;
import X.C0T75;
import X.C0TQJ;
import X.C0TTS;
import X.C1I4T;
import X.C1I4U;
import X.C351801Ib;
import X.C744950T3y;
import X.C745140T4r;
import X.C745200T4x;
import X.C753070TZe;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.setting.OriginCoverUploadExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniEditAwemePublisher implements C0TQJ {
    public final C0TTS LIZ;
    public final C744950T3y LIZIZ;
    public final C0T50 LIZJ;

    @Override // X.C0TQJ
    public final void LIZ(C745200T4x cancelInfo) {
        Intrinsics.checkNotNullParameter(cancelInfo, "cancelInfo");
    }

    @Override // X.C0TQJ
    public final void LIZIZ(C351801Ib info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // X.C0TQJ
    public final void reStart() {
    }

    @Override // X.C0TQJ
    public final void LIZJ(PublishCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        WaveNode waveNode = new WaveNode(PublishNodeTag.AUTH_KEY, AFLambdaS316S0000000_18.get$arr$(741));
        WaveNode waveNode2 = new WaveNode(PublishNodeTag.COVER_CROP_UPLOAD, AFLambdaS316S0000000_18.get$arr$(742));
        WaveNode waveNode3 = new WaveNode(PublishNodeTag.COVER_TEXT_UPLOAD, AFLambdaS316S0000000_18.get$arr$(745));
        WaveNode waveNode4 = new WaveNode(PublishNodeTag.COVER_EDIT_UPLOAD, AFLambdaS316S0000000_18.get$arr$(743));
        WaveNode waveNode5 = new WaveNode(PublishNodeTag.COVER_ORIGIN_UPLOAD, AFLambdaS316S0000000_18.get$arr$(744));
        WaveNode waveNode6 = new WaveNode(PublishNodeTag.EDIT_AWEME, AFLambdaS316S0000000_18.get$arr$(746));
        C1I4T c1i4t = new C1I4T("InfiniEditAwemePublishTag", (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNode}, 1));
        ArrayList arrayList = (ArrayList) c1i4t.LIZ;
        arrayList.add(new C753070TZe(0));
        arrayList.add(this.LIZIZ);
        arrayList.add(this.LIZ.LIZIZ);
        arrayList.add(new C745140T4r(this.LIZ.LIZLLL));
        arrayList.add(this.LIZJ);
        C0T5N c0t5n = new C0T5N();
        c0t5n.LIZJ();
        arrayList.add(c0t5n);
        PublishTask publishTask = this.LIZ.LJI;
        Intrinsics.checkNotNull(publishTask);
        c1i4t.LIZJ = new C1I4U(publishTask.c);
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        c1i4t.LIZLLL = new C1I4U(iOExecutor);
        WaveNet waveNetLIZ = c1i4t.LIZ();
        waveNode2.LIZ(waveNode);
        waveNode3.LIZ(waveNode);
        waveNode4.LIZ(waveNode);
        if (OriginCoverUploadExperiment.INSTANCE.enable()) {
            waveNode5.LIZ(waveNode);
            waveNode6.LIZ(waveNode3, waveNode2, waveNode4, waveNode5);
        } else {
            waveNode6.LIZ(waveNode3, waveNode2, waveNode4);
        }
        waveNetLIZ.LIZ(new C0T75(waveNetLIZ.LJII, callback));
        waveNetLIZ.LJII();
    }

    public InfiniEditAwemePublisher(C0TTS record, C744950T3y creationDataContainer, C0T50 publishModelContainer) {
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(creationDataContainer, "creationDataContainer");
        Intrinsics.checkNotNullParameter(publishModelContainer, "publishModelContainer");
        this.LIZ = record;
        this.LIZIZ = creationDataContainer;
        this.LIZJ = publishModelContainer;
    }
}
