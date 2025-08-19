package com.ss.android.ugc.aweme.wavepublish;

import X.C0T41;
import X.C0T46;
import X.C0T50;
import X.C0T5N;
import X.C0T5U;
import X.C0TIW;
import X.C0TKQ;
import X.C0TQJ;
import X.C0TTS;
import X.C0TX1;
import X.C0TYO;
import X.C0TZT;
import X.C1I4N;
import X.C1I4T;
import X.C1I4U;
import X.C351801Ib;
import X.C620402Nj;
import X.C745030T4g;
import X.C745050T4i;
import X.C745140T4r;
import X.C745190T4w;
import X.C745200T4x;
import X.C745210T4y;
import X.C745220T4z;
import X.C745530T6e;
import X.C747260TCv;
import X.C748250TGq;
import X.C753060TZd;
import X.C756210Tei;
import X.InterfaceC620502Nk;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.bytedance.wave.kit.PerformanceMonitor;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.aweme.wavepublish.normal.PublishBusinessMonitor;
import com.ss.android.ugc.aweme.wavepublish.wavetools.ALogReporter;
import com.ss.android.ugc.aweme.wavepublish.wavetools.TEAReporter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS594S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class WavePublisherFactory$createImageGroupPublisher$1 implements C0TQJ {
    public volatile WaveNet LIZ;
    public PublishCallback LIZIZ;
    public final C0T5N LIZJ = new C0T5N();
    public final /* synthetic */ C0TTS LIZLLL;
    public final /* synthetic */ C0T41 LJ;
    public final /* synthetic */ C0T50 LJFF;

    @Override // X.C0TQJ
    public final void LIZIZ(C351801Ib info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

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
        C0TIW c0tiw = C0TIW.LIZJ;
        c0tiw.LJIIJ("createImageGroupPublisher reStart");
        if (LIZLLL().LIZJ() instanceof C1I4N) {
            c0tiw.LJIIJ("createImageGroupPublisher reStart and initPublisher");
            LJ();
        }
        LJFF();
    }

    public final void LJFF() {
        if (this.LIZLLL.LIZIZ.getPrePublishType() == 0) {
            C0TIW c0tiw = C0TIW.LIZJ;
            c0tiw.LJIIJ("startPublish currentPrePublishType:Publish.TYPE_NORMAL_PUBLISH");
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
            this.LIZJ.LIZJ();
            c0tiw.LJIIJ("startPublish clickPublishWaiter.start(), can allowMergeUpload");
            RuntimeBehaviorManager.LJIIJ(this.LIZLLL.LIZLLL);
        }
        LIZLLL().LJII();
    }

    public final void LJ() {
        WaveNode waveNode = new WaveNode(PublishNodeTag.WAIT_CLICK_PUBLISH, AFLambdaS316S0000000_18.get$arr$(715));
        PublishNodeTag publishNodeTag = PublishNodeTag.COMPILE;
        WaveNode waveNode2 = new WaveNode(publishNodeTag, new ALambdaS849S0100000_18(this.LIZLLL, 885));
        PublishNodeTag publishNodeTag2 = PublishNodeTag.AUTH_KEY;
        WaveNode waveNode3 = new WaveNode(publishNodeTag2, AFLambdaS316S0000000_18.get$arr$(710));
        PublishNodeTag publishNodeTag3 = PublishNodeTag.UPLOAD;
        WaveNode waveNode4 = new WaveNode(publishNodeTag3, new ALambdaS849S0100000_18(this.LIZLLL, 886));
        PublishNodeTag publishNodeTag4 = PublishNodeTag.COVER_CROP_UPLOAD;
        WaveNode waveNode5 = new WaveNode(publishNodeTag4, AFLambdaS316S0000000_18.get$arr$(711));
        PublishNodeTag publishNodeTag5 = PublishNodeTag.COVER_TEXT_UPLOAD;
        WaveNode waveNode6 = new WaveNode(publishNodeTag5, AFLambdaS316S0000000_18.get$arr$(712));
        PublishNodeTag publishNodeTag6 = PublishNodeTag.CREATE_AWEME;
        WaveNode waveNode7 = new WaveNode(publishNodeTag6, AFLambdaS316S0000000_18.get$arr$(713));
        WaveNode waveNode8 = new WaveNode(PublishNodeTag.RED_PACKET_SEND, AFLambdaS305S0000000_9.get$arr$(809));
        WaveNode waveNode9 = new WaveNode(PublishNodeTag.SAVE_IMAGE, AFLambdaS316S0000000_18.get$arr$(714));
        C0TTS c0tts = this.LIZLLL;
        C0T41 c0t41 = this.LJ;
        C0T50 c0t50 = this.LJFF;
        C1I4T c1i4t = new C1I4T("ImageGroupPublishTag", (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNode2, waveNode3}, 2));
        ArrayList arrayList = (ArrayList) c1i4t.LIZ;
        arrayList.add(c0t41);
        arrayList.add(c0tts.LIZIZ);
        arrayList.add(c0t50);
        arrayList.add(new C745140T4r(c0tts.LIZLLL));
        arrayList.add(this.LIZJ);
        arrayList.add(new C747260TCv());
        PublishTask publishTask = c0tts.LJI;
        Intrinsics.checkNotNull(publishTask);
        c1i4t.LIZJ = new C1I4U(publishTask.c);
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        c1i4t.LIZLLL = new C1I4U(iOExecutor);
        Lazy<ExecutorService> lazy = WavePublisherFactory.LIZ;
        c1i4t.LJ = new C1I4U(C0TYO.LIZ());
        WaveNet waveNetLIZ = c1i4t.LIZ();
        Intrinsics.checkNotNullParameter(waveNetLIZ, "<set-?>");
        this.LIZ = waveNetLIZ;
        waveNode.LIZ(waveNode3);
        waveNode9.LIZ(waveNode2, waveNode);
        waveNode5.LIZ(waveNode);
        waveNode6.LIZ(waveNode);
        waveNode8.LIZ(waveNode);
        waveNode7.LIZ(waveNode5, waveNode6, waveNode4, waveNode8);
        if (this.LIZLLL.LIZIZ.getPrePublishType() != 0) {
            waveNode4.LIZ(waveNode3, waveNode2);
        } else {
            waveNode4.LIZ(waveNode2, waveNode);
        }
        WaveNet waveNetLIZLLL = LIZLLL();
        String str = LIZLLL().LJII;
        PublishCallback publishCallback = this.LIZIZ;
        PublishCallback publishCallback2 = null;
        if (publishCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            publishCallback = null;
        }
        waveNetLIZLLL.LIZ(new C0TX1(publishNodeTag6, str, publishCallback));
        WaveNet waveNetLIZLLL2 = LIZLLL();
        String str2 = LIZLLL().LJII;
        PublishCallback publishCallback3 = this.LIZIZ;
        if (publishCallback3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            publishCallback3 = null;
        }
        waveNetLIZLLL2.LIZ(new C748250TGq(null, publishCallback3, str2));
        PublishProgressConfig publishProgressConfigLIZ = C753060TZd.LIZ();
        WaveNet waveNetLIZLLL3 = LIZLLL();
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new C756210Tei(publishNodeTag, publishProgressConfigLIZ.getCompile()), new C756210Tei(publishNodeTag2, publishProgressConfigLIZ.getAuthKey()), new C756210Tei(publishNodeTag3, publishProgressConfigLIZ.getUpload()), new C756210Tei(publishNodeTag4, publishProgressConfigLIZ.getCoverCropUpload()), new C756210Tei(publishNodeTag5, publishProgressConfigLIZ.getCoverTextUpload()), new C756210Tei(publishNodeTag6, publishProgressConfigLIZ.getCreateAweme()));
        PublishCallback publishCallback4 = this.LIZIZ;
        if (publishCallback4 != null) {
            publishCallback2 = publishCallback4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
        }
        waveNetLIZLLL3.LIZ(new C0TZT(arrayListArrayListOf, publishCallback2, new ALambdaS594S0200000_18(this, this.LIZLLL, 5)));
        LIZLLL().LIZ(new PublishBusinessMonitor(LIZLLL().LJII));
        WaveNet waveNetLIZLLL4 = LIZLLL();
        String str3 = LIZLLL().LJII;
        str3.toString();
        waveNetLIZLLL4.LIZ(new PerformanceMonitor(str3, String.valueOf(LIZLLL().hashCode()), "wave_publish", CollectionsKt__CollectionsJVMKt.listOf(new C745530T6e(CollectionsKt__CollectionsKt.listOf((Object[]) new C0T5U[]{new C745050T4i(LIZLLL().LJII), new C745030T4g(), new C745190T4w()}), CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC620502Nk[]{new TEAReporter(), new C620402Nj(), new ALogReporter()})))));
        LIZLLL().LIZ(new C745210T4y());
        LIZLLL().LIZ(new C0T46());
        LIZLLL().LIZ(new C745220T4z());
    }

    @Override // X.C0TQJ
    public final void LIZ(C745200T4x cancelInfo) {
        Intrinsics.checkNotNullParameter(cancelInfo, "cancelInfo");
        LIZLLL().LIZIZ(null);
    }

    @Override // X.C0TQJ
    public final void LIZJ(PublishCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0TIW.LIZJ.LJIIJ("createImageGroupPublisher start");
        this.LIZIZ = callback;
        LJ();
        LJFF();
    }

    public WavePublisherFactory$createImageGroupPublisher$1(C0TTS c0tts, C0T41 c0t41, C0T50 c0t50) {
        this.LIZLLL = c0tts;
        this.LJ = c0t41;
        this.LJFF = c0t50;
    }
}
