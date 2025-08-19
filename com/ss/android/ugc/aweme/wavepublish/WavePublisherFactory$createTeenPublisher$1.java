package com.ss.android.ugc.aweme.wavepublish;

import X.C0GHI;
import X.C0T41;
import X.C0T4V;
import X.C0T4W;
import X.C0T50;
import X.C0T5N;
import X.C0T5U;
import X.C0TKQ;
import X.C0TQJ;
import X.C0TTS;
import X.C0TX1;
import X.C0TYO;
import X.C0TZT;
import X.C1G59;
import X.C1I4N;
import X.C1I4T;
import X.C1I4U;
import X.C21448618q1;
import X.C351801Ib;
import X.C620402Nj;
import X.C744970T4a;
import X.C745140T4r;
import X.C745190T4w;
import X.C745200T4x;
import X.C745210T4y;
import X.C745220T4z;
import X.C745530T6e;
import X.C747260TCv;
import X.C748250TGq;
import X.C749730TMi;
import X.C753060TZd;
import X.C756210Tei;
import X.InterfaceC620502Nk;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.bytedance.wave.kit.PerformanceMonitor;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.aweme.wavepublish.normal.UploadSDKCustomReporter;
import com.ss.android.ugc.aweme.wavepublish.wavetools.ALogReporter;
import com.ss.android.ugc.aweme.wavepublish.wavetools.TEAReporter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS594S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class WavePublisherFactory$createTeenPublisher$1 implements C0TQJ {
    public volatile WaveNet LIZ;
    public final C0T5N LIZIZ = new C0T5N();
    public PublishCallback LIZJ;
    public final /* synthetic */ C0TTS LIZLLL;
    public final /* synthetic */ C0T41 LJ;
    public final /* synthetic */ C0T50 LJFF;

    public final WaveNet LIZLLL() {
        WaveNet waveNet = this.LIZ;
        if (waveNet != null) {
            return waveNet;
        }
        Intrinsics.throwUninitializedPropertyAccessException("net");
        return null;
    }

    @Override // X.C0TQJ
    public final void reStart() {
        if (LIZLLL().LIZJ() instanceof C1I4N) {
            LJ();
        }
        LJFF();
    }

    public final void LJFF() {
        if (this.LIZLLL.LIZIZ.getPrePublishType() == 0) {
            C0TKQ.LIZJ(this.LIZLLL, String.valueOf(LIZLLL().hashCode()));
            C0T41 c0t41 = this.LJ;
            BaseShortVideoContext editModel = this.LIZLLL.LIZIZ.getEditModel();
            Intrinsics.checkNotNull(editModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) editModel;
            c0t41.getClass();
            Intrinsics.checkNotNullParameter(videoPublishEditModel, "<set-?>");
            c0t41.LIZ = videoPublishEditModel;
            C0T50 c0t50 = this.LJFF;
            PublishModel publishModel = this.LIZLLL.LIZIZ;
            c0t50.getClass();
            Intrinsics.checkNotNullParameter(publishModel, "<set-?>");
            c0t50.LIZ = publishModel;
            this.LIZIZ.LIZJ();
            RuntimeBehaviorManager.LJIIJ(this.LIZLLL.LIZLLL);
        }
        LIZLLL().LJII();
    }

    public final void LJ() {
        PublishNodeTag publishNodeTag = PublishNodeTag.COMPILE;
        WaveNode waveNode = new WaveNode(publishNodeTag, AFLambdaS316S0000000_18.get$arr$(729));
        PublishNodeTag publishNodeTag2 = PublishNodeTag.AUTH_KEY;
        WaveNode waveNode2 = new WaveNode(publishNodeTag2, AFLambdaS316S0000000_18.get$arr$(728));
        WaveNode waveNode3 = new WaveNode(PublishNodeTag.WAIT_CLICK_PUBLISH, AFLambdaS316S0000000_18.get$arr$(731));
        PublishNodeTag publishNodeTag3 = PublishNodeTag.UPLOAD;
        WaveNode waveNode4 = new WaveNode(publishNodeTag3, new ALambdaS849S0100000_18(this.LJ, 889));
        PublishNodeTag publishNodeTag4 = PublishNodeTag.CREATE_AWEME;
        WaveNode waveNode5 = new WaveNode(publishNodeTag4, AFLambdaS316S0000000_18.get$arr$(730));
        C0T41 c0t41 = this.LJ;
        C0TTS c0tts = this.LIZLLL;
        C0T50 c0t50 = this.LJFF;
        C1I4T c1i4t = new C1I4T("TEEN_PUBLISH", (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNode, waveNode2}, 2));
        VideoPublishEditModel videoPublishEditModel = c0t41.LIZ;
        Workspace workspaceLIZ = C749730TMi.LIZ(videoPublishEditModel);
        if (TextUtils.isEmpty(videoPublishEditModel.mEncodedAudioOutputFile)) {
            C1G59.LJIILIIL(C0GHI.LIZIZ, "WavePublish | pathSafeCheck mEncodedAudioOutputFile");
            videoPublishEditModel.mEncodedAudioOutputFile = workspaceLIZ.KR().getPath();
        }
        if (TextUtils.isEmpty(videoPublishEditModel.mOutputFile)) {
            C1G59.LJIILIIL(C0GHI.LIZIZ, "WavePublish | pathSafeCheck mOutputFile");
            videoPublishEditModel.mOutputFile = workspaceLIZ.NR().getPath();
        }
        if (TextUtils.isEmpty(videoPublishEditModel.mParallelUploadOutputFile)) {
            C1G59.LJIILIIL(C0GHI.LIZIZ, "WavePublish | pathSafeCheck mParallelUploadOutputFile");
            videoPublishEditModel.mParallelUploadOutputFile = workspaceLIZ.Qn().getPath();
        }
        ArrayList arrayList = (ArrayList) c1i4t.LIZ;
        arrayList.add(c0t41);
        arrayList.add(c0tts.LIZIZ);
        arrayList.add(c0t50);
        arrayList.add(this.LIZIZ);
        arrayList.add(new C745140T4r(c0tts.LIZLLL));
        arrayList.add(new C21448618q1(c0t41.LIZ.mParallelUploadOutputFile, c0tts.LIZLLL, false));
        arrayList.add(new C747260TCv());
        PublishTask publishTask = c0tts.LJI;
        Intrinsics.checkNotNull(publishTask);
        c1i4t.LIZJ = new C1I4U(publishTask.c);
        ExecutorService value = WavePublisherFactory.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        c1i4t.LIZLLL = new C1I4U(value);
        c1i4t.LJ = new C1I4U(C0TYO.LIZ());
        WaveNet waveNetLIZ = c1i4t.LIZ();
        Intrinsics.checkNotNullParameter(waveNetLIZ, "<set-?>");
        this.LIZ = waveNetLIZ;
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WavePublish | net:");
        sb.append(LIZLLL().hashCode());
        sb.append(" net init finish");
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        waveNode3.LIZ(waveNode2);
        if (this.LIZLLL.LIZIZ.getPrePublishType() == 1) {
            waveNode4.LIZ(waveNode3);
        } else {
            waveNode4.LIZ(waveNode2);
        }
        waveNode5.LIZ(waveNode, waveNode4);
        WaveNet waveNetLIZLLL = LIZLLL();
        String str = LIZLLL().LJII;
        PublishCallback publishCallback = this.LIZJ;
        PublishCallback publishCallback2 = null;
        if (publishCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            publishCallback = null;
        }
        waveNetLIZLLL.LIZ(new C0TX1(publishNodeTag4, str, publishCallback));
        WaveNet waveNetLIZLLL2 = LIZLLL();
        String str2 = LIZLLL().LJII;
        PublishCallback publishCallback3 = this.LIZJ;
        if (publishCallback3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            publishCallback3 = null;
        }
        waveNetLIZLLL2.LIZ(new C748250TGq(this.LIZLLL, publishCallback3, str2));
        PublishProgressConfig publishProgressConfigLIZ = C753060TZd.LIZ();
        WaveNet waveNetLIZLLL3 = LIZLLL();
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new C756210Tei(publishNodeTag, publishProgressConfigLIZ.getCompile()), new C756210Tei(publishNodeTag2, publishProgressConfigLIZ.getAuthKey()), new C756210Tei(publishNodeTag3, publishProgressConfigLIZ.getUpload()), new C756210Tei(publishNodeTag4, publishProgressConfigLIZ.getCreateAweme()));
        PublishCallback publishCallback4 = this.LIZJ;
        if (publishCallback4 != null) {
            publishCallback2 = publishCallback4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
        }
        waveNetLIZLLL3.LIZ(new C0TZT(arrayListArrayListOf, publishCallback2, new ALambdaS594S0200000_18(this, this.LIZLLL, 7)));
        LIZLLL().LIZ(new PerformanceMonitor(LIZLLL().LJII, String.valueOf(LIZLLL().hashCode()), "wave_publish", CollectionsKt__CollectionsJVMKt.listOf(new C745530T6e(CollectionsKt__CollectionsKt.listOf((Object[]) new C0T5U[]{new C744970T4a(), new C0T4V(), new C0T4W(), new C745190T4w()}), CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC620502Nk[]{new TEAReporter(), new C620402Nj(), new ALogReporter()})))));
        LIZLLL().LIZ(new C745210T4y());
        LIZLLL().LIZ(new UploadSDKCustomReporter());
        LIZLLL().LIZ(new C745220T4z());
    }

    @Override // X.C0TQJ
    public final void LIZ(C745200T4x cancelInfo) {
        Intrinsics.checkNotNullParameter(cancelInfo, "cancelInfo");
        LIZLLL().LIZIZ(cancelInfo);
    }

    @Override // X.C0TQJ
    public final void LIZIZ(C351801Ib info) {
        Intrinsics.checkNotNullParameter(info, "info");
        WaveNet.LJFF(LIZLLL(), info);
    }

    @Override // X.C0TQJ
    public final void LIZJ(PublishCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1G59.LJIILIIL(C0GHI.LIZIZ, "WavePublish | net start");
        this.LIZJ = callback;
        LJ();
        LJFF();
    }

    public WavePublisherFactory$createTeenPublisher$1(C0TTS c0tts, C0T41 c0t41, C0T50 c0t50) {
        this.LIZLLL = c0tts;
        this.LJ = c0t41;
        this.LJFF = c0t50;
    }
}
