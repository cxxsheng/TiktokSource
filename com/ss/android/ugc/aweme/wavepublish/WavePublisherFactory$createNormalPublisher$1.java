package com.ss.android.ugc.aweme.wavepublish;

import X.C0GHI;
import X.C0T41;
import X.C0T44;
import X.C0T46;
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
import X.C745080T4l;
import X.C745090T4m;
import X.C745120T4p;
import X.C745130T4q;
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
import X.C753160TZn;
import X.C756210Tei;
import X.InterfaceC620502Nk;
import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNetKt;
import com.bytedance.wave.core.WaveNode;
import com.bytedance.wave.kit.PerformanceMonitor;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.aweme.wavepublish.cloudcompile.CloudCompileManager;
import com.ss.android.ugc.aweme.wavepublish.normal.CompileBusinessMonitor;
import com.ss.android.ugc.aweme.wavepublish.normal.OldPublishPerformanceTea;
import com.ss.android.ugc.aweme.wavepublish.normal.PublishBusinessMonitor;
import com.ss.android.ugc.aweme.wavepublish.normal.UploadBusinessMonitor;
import com.ss.android.ugc.aweme.wavepublish.normal.UploadSDKCustomReporter;
import com.ss.android.ugc.aweme.wavepublish.wavetools.ALogReporter;
import com.ss.android.ugc.aweme.wavepublish.wavetools.TEAReporter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS594S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class WavePublisherFactory$createNormalPublisher$1 implements C0TQJ {
    public volatile WaveNet LIZ;
    public final C0T5N LIZIZ = new C0T5N();
    public PublishCallback LIZJ;
    public volatile CloudCompileManager LIZLLL;
    public final /* synthetic */ C0TTS LJ;
    public final /* synthetic */ C0T41 LJFF;
    public final /* synthetic */ C0T50 LJI;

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
        if (this.LJ.LIZIZ.getPrePublishType() == 0) {
            C0TKQ.LIZJ(this.LJ, String.valueOf(LIZLLL().hashCode()));
            C0T41 c0t41 = this.LJFF;
            BaseShortVideoContext editModel = this.LJ.LIZIZ.getEditModel();
            Intrinsics.checkNotNull(editModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) editModel;
            c0t41.getClass();
            Intrinsics.checkNotNullParameter(videoPublishEditModel, "<set-?>");
            c0t41.LIZ = videoPublishEditModel;
            C0T50 c0t50 = this.LJI;
            PublishModel publishModel = this.LJ.LIZIZ;
            c0t50.getClass();
            Intrinsics.checkNotNullParameter(publishModel, "<set-?>");
            c0t50.LIZ = publishModel;
            this.LIZIZ.LIZJ();
            RuntimeBehaviorManager.LJIIJ(this.LJ.LIZLLL);
        }
        LIZLLL().LJII();
    }

    public final void LJ() {
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WavePublish | createNormalPublisher ");
        sb.append(this.LJ);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        WaveNode waveNode = new WaveNode(PublishNodeTag.REMOTE_AUTH, AFLambdaS316S0000000_18.get$arr$(725));
        PublishNodeTag publishNodeTag = PublishNodeTag.COMPILE;
        WaveNode waveNode2 = new WaveNode(publishNodeTag, AFLambdaS316S0000000_18.get$arr$(717));
        WaveNode waveNode3 = new WaveNode(PublishNodeTag.WAIT_CLICK_PUBLISH, AFLambdaS316S0000000_18.get$arr$(727));
        PublishNodeTag publishNodeTag2 = PublishNodeTag.UPLOAD;
        WaveNode waveNode4 = new WaveNode(publishNodeTag2, new ALambdaS849S0100000_18(this.LJFF, 888));
        PublishNodeTag publishNodeTag3 = PublishNodeTag.AUTH_KEY;
        WaveNode waveNode5 = new WaveNode(publishNodeTag3, AFLambdaS316S0000000_18.get$arr$(716));
        PublishNodeTag publishNodeTag4 = PublishNodeTag.COVER_CROP_UPLOAD;
        WaveNode waveNode6 = new WaveNode(publishNodeTag4, AFLambdaS316S0000000_18.get$arr$(718));
        PublishNodeTag publishNodeTag5 = PublishNodeTag.COVER_TEXT_UPLOAD;
        WaveNode waveNode7 = new WaveNode(publishNodeTag5, AFLambdaS316S0000000_18.get$arr$(721));
        WaveNode waveNode8 = new WaveNode(PublishNodeTag.COVER_XIGUA_UPLOAD, AFLambdaS316S0000000_18.get$arr$(722));
        PublishNodeTag publishNodeTag6 = PublishNodeTag.COVER_EDIT_UPLOAD;
        WaveNode waveNode9 = new WaveNode(publishNodeTag6, AFLambdaS316S0000000_18.get$arr$(719));
        WaveNode waveNode10 = new WaveNode(PublishNodeTag.COVER_NON_COMPILE_UPLOAD, AFLambdaS316S0000000_18.get$arr$(OpenOptimizeTakePhotoMaxW.OPTION_W));
        PublishNodeTag publishNodeTag7 = PublishNodeTag.CREATE_AWEME;
        WaveNode waveNode11 = new WaveNode(publishNodeTag7, AFLambdaS316S0000000_18.get$arr$(723));
        WaveNode waveNode12 = new WaveNode(PublishNodeTag.RED_PACKET_SEND, AFLambdaS305S0000000_9.get$arr$(810));
        WaveNode waveNode13 = new WaveNode(PublishNodeTag.SCAN_IMAGE_UPLOAD, AFLambdaS316S0000000_18.get$arr$(726));
        WaveNode waveNode14 = new WaveNode(PublishNodeTag.PAYMENT_COVER_UPLOAD_TASK, AFLambdaS316S0000000_18.get$arr$(724));
        VideoPublishEditModel editModel = this.LJFF.LIZ;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.LIZLLL = new CloudCompileManager(editModel);
        C0T41 c0t41 = this.LJFF;
        C0TTS c0tts = this.LJ;
        C0T50 c0t50 = this.LJI;
        C1I4T c1i4t = new C1I4T("PUBLISH", (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNode, waveNode5}, 2));
        VideoPublishEditModel videoPublishEditModel = c0t41.LIZ;
        Workspace workspaceLIZ = C749730TMi.LIZ(videoPublishEditModel);
        if (TextUtils.isEmpty(videoPublishEditModel.mEncodedAudioOutputFile)) {
            C1G59.LJIILIIL(c0ghi, "WavePublish | pathSafeCheck mEncodedAudioOutputFile");
            videoPublishEditModel.mEncodedAudioOutputFile = workspaceLIZ.KR().getPath();
        }
        if (TextUtils.isEmpty(videoPublishEditModel.mOutputFile)) {
            C1G59.LJIILIIL(c0ghi, "WavePublish | pathSafeCheck mOutputFile");
            videoPublishEditModel.mOutputFile = workspaceLIZ.NR().getPath();
        }
        if (TextUtils.isEmpty(videoPublishEditModel.mParallelUploadOutputFile)) {
            C1G59.LJIILIIL(c0ghi, "WavePublish | pathSafeCheck mParallelUploadOutputFile");
            videoPublishEditModel.mParallelUploadOutputFile = workspaceLIZ.Qn().getPath();
        }
        ArrayList arrayList = (ArrayList) c1i4t.LIZ;
        arrayList.add(c0t41);
        arrayList.add(c0tts.LIZIZ);
        arrayList.add(c0t50);
        arrayList.add(this.LIZIZ);
        arrayList.add(new C745140T4r(c0tts.LIZLLL));
        arrayList.add(new C21448618q1(c0t41.LIZ.mParallelUploadOutputFile, c0tts.LIZLLL, false));
        CloudCompileManager cloudCompileManager = this.LIZLLL;
        PublishCallback publishCallback = null;
        if (cloudCompileManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cloudCompileManager");
            cloudCompileManager = null;
        }
        arrayList.add(cloudCompileManager);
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
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("WavePublish | net:");
        sb2.append(LIZLLL().hashCode());
        sb2.append(" net init finish");
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb2));
        waveNode3.LIZ(waveNode5);
        waveNode2.LIZ(waveNode);
        waveNode13.LIZ(waveNode5);
        if (this.LJ.LIZIZ.getPrePublishType() == 1) {
            waveNode4.LIZ(waveNode3);
        } else {
            waveNode4.LIZ(waveNode5, waveNode);
        }
        waveNode6.LIZ(waveNode3);
        waveNode7.LIZ(waveNode3);
        waveNode8.LIZ(waveNode3);
        waveNode9.LIZ(waveNode3);
        waveNode12.LIZ(waveNode3);
        waveNode14.LIZ(waveNode3);
        waveNode10.LIZ(waveNode3);
        waveNode11.LIZ(waveNode6, waveNode7, waveNode8, waveNode9, waveNode10, waveNode2, waveNode4, waveNode12, waveNode13, waveNode14);
        WaveNet waveNetLIZLLL = LIZLLL();
        String str = LIZLLL().LJII;
        PublishCallback publishCallback2 = this.LIZJ;
        if (publishCallback2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            publishCallback2 = null;
        }
        waveNetLIZLLL.LIZ(new C0TX1(publishNodeTag7, str, publishCallback2));
        WaveNet waveNetLIZLLL2 = LIZLLL();
        String str2 = LIZLLL().LJII;
        PublishCallback publishCallback3 = this.LIZJ;
        if (publishCallback3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            publishCallback3 = null;
        }
        waveNetLIZLLL2.LIZ(new C748250TGq(this.LJ, publishCallback3, str2));
        PublishProgressConfig publishProgressConfigLIZ = C753060TZd.LIZ();
        WaveNet waveNetLIZLLL3 = LIZLLL();
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new C756210Tei(publishNodeTag, publishProgressConfigLIZ.getCompile()), new C756210Tei(publishNodeTag3, publishProgressConfigLIZ.getAuthKey()), new C756210Tei(publishNodeTag2, publishProgressConfigLIZ.getUpload()), new C756210Tei(publishNodeTag4, publishProgressConfigLIZ.getCoverCropUpload()), new C756210Tei(publishNodeTag5, publishProgressConfigLIZ.getCoverTextUpload()), new C756210Tei(publishNodeTag6, publishProgressConfigLIZ.getCoverEditUpload()), new C756210Tei(publishNodeTag7, publishProgressConfigLIZ.getCreateAweme()));
        PublishCallback publishCallback4 = this.LIZJ;
        if (publishCallback4 != null) {
            publishCallback = publishCallback4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
        }
        waveNetLIZLLL3.LIZ(new C0TZT(arrayListArrayListOf, publishCallback, new ALambdaS594S0200000_18(this, this.LJ, 6)));
        WaveNet waveNetLIZLLL4 = LIZLLL();
        String str3 = LIZLLL().LJII;
        str3.toString();
        waveNetLIZLLL4.LIZ(new PerformanceMonitor(str3, String.valueOf(LIZLLL().hashCode()), "wave_publish", CollectionsKt__CollectionsJVMKt.listOf(new C745530T6e(CollectionsKt__CollectionsKt.listOf((Object[]) new C0T5U[]{new C744970T4a(), new C0T4V(), new C0T4W(), new C745190T4w()}), CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC620502Nk[]{new TEAReporter(), new C620402Nj(), new ALogReporter()})))));
        if (SettingsManager.getInstance().getBooleanValue("tool_enable_wave_publish_add_old_monitor", true)) {
            WaveNetKt.LIZ(LIZLLL(), new ALambdaS902S0100000_18(this, 926));
            LIZLLL().LIZ(new C745130T4q());
            LIZLLL().LIZ(new C745120T4p());
            LIZLLL().LIZ(new C0T46());
            LIZLLL().LIZ(new C745090T4m());
            LIZLLL().LIZ(new C745080T4l());
            LIZLLL().LIZ(new OldPublishPerformanceTea());
            LIZLLL().LIZ(new CompileBusinessMonitor());
            LIZLLL().LIZ(new UploadBusinessMonitor());
            LIZLLL().LIZ(new PublishBusinessMonitor(LIZLLL().LJII));
        }
        LIZLLL().LIZ(new C745210T4y());
        LIZLLL().LIZ(new UploadSDKCustomReporter());
        new ALambdaS849S0100000_18(this, 887);
        C753160TZn.LIZ();
        LIZLLL().LIZ(new C0T44());
        LIZLLL().LIZ(new C745220T4z());
    }

    @Override // X.C0TQJ
    public final void LIZIZ(C351801Ib info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (this.LIZ != null) {
            WaveNet.LJFF(LIZLLL(), info);
        }
    }

    @Override // X.C0TQJ
    public final void LIZJ(PublishCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1G59.LJIILIIL(C0GHI.LIZIZ, "WavePublish | net start");
        this.LIZJ = callback;
        LJ();
        LJFF();
    }

    @Override // X.C0TQJ
    public final void LIZ(C745200T4x cancelInfo) {
        Intrinsics.checkNotNullParameter(cancelInfo, "cancelInfo");
        if (this.LIZLLL != null) {
            CloudCompileManager cloudCompileManager = this.LIZLLL;
            if (cloudCompileManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cloudCompileManager");
                cloudCompileManager = null;
            }
            cloudCompileManager.LJIIIIZZ();
        }
        if (this.LIZ != null) {
            LIZLLL().LIZIZ(cancelInfo);
        }
    }

    public WavePublisherFactory$createNormalPublisher$1(C0TTS c0tts, C0T41 c0t41, C0T50 c0t50) {
        this.LJ = c0tts;
        this.LJFF = c0t41;
        this.LJI = c0t50;
    }
}
