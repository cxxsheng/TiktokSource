package com.ss.android.ugc.aweme.wavepublish;

import X.C0T41;
import X.C0T50;
import X.C0T5N;
import X.C0T5U;
import X.C0T75;
import X.C0TEQ;
import X.C0TIW;
import X.C0TKQ;
import X.C0TQJ;
import X.C0TTS;
import X.C0TTZ;
import X.C0TYO;
import X.C0TZS;
import X.C0TZT;
import X.C1I41;
import X.C1I4T;
import X.C1I4U;
import X.C2381321I3r;
import X.C351801Ib;
import X.C620402Nj;
import X.C744950T3y;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.wave.core.WaveInternalException;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNetKt;
import com.bytedance.wave.core.WaveNode;
import com.bytedance.wave.kit.PerformanceMonitor;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.android.ugc.aweme.wavepublish.infini.InfiniEditAwemePublisher;
import com.ss.android.ugc.aweme.wavepublish.infini.InfiniMixedMaterialsPublisher;
import com.ss.android.ugc.aweme.wavepublish.normal.PublishBusinessMonitor;
import com.ss.android.ugc.aweme.wavepublish.normal.UploadSDKCustomReporter;
import com.ss.android.ugc.aweme.wavepublish.wavetools.ALogReporter;
import com.ss.android.ugc.aweme.wavepublish.wavetools.TEAReporter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS194S1100000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS594S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class WavePublisherFactory implements C0TTZ {
    public static final Lazy<ExecutorService> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(709));
    public static final Lazy<ExecutorService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(708));

    @Override // X.C0TTZ
    public final C0TQJ LIZ(final C0TTS record, String publishId) {
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        C2381321I3r.LIZ = new C1I41() { // from class: X.0R9C
            @Override // X.C1I41
            public final void log(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1G59.LJIILIIL(C0GHI.LIZIZ, msg);
            }

            @Override // X.C1I41
            public final void LIZ(WaveInternalException e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1G59.LJI(C0GHI.LIZIZ, e.getMsg());
                String msg = e.getMsg();
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(e, msg);
            }
        };
        if (record.LIZIZ.getEditModel() instanceof CreationData) {
            BaseShortVideoContext editModel = record.LIZIZ.getEditModel();
            Intrinsics.checkNotNull(editModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.CreationData");
            CreationData creationData = (CreationData) editModel;
            C744950T3y c744950T3y = new C744950T3y(creationData);
            C0T50 c0t50 = new C0T50(record.LIZIZ);
            if (CreationReviewerExtKt.Z(creationData)) {
                return new InfiniMixedMaterialsPublisher(record, c744950T3y, c0t50);
            }
            if (creationData.getPublishMobData().isEditAwemeAfterPublish()) {
                return new InfiniEditAwemePublisher(record, c744950T3y, c0t50);
            }
            if (CreationReviewerExtKt.k0(creationData)) {
                return new InfiniMixedMaterialsPublisher(record, c744950T3y, c0t50);
            }
            if (C0TYO.LIZIZ(creationData)) {
                return new C0TZS(record, c744950T3y, c0t50);
            }
            return new InfiniMixedMaterialsPublisher(record, c744950T3y, c0t50);
        }
        BaseShortVideoContext editModel2 = record.LIZIZ.getEditModel();
        Intrinsics.checkNotNull(editModel2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
        final C0T41 c0t41 = new C0T41((VideoPublishEditModel) editModel2);
        final C0T50 c0t502 = new C0T50(record.LIZIZ);
        VideoPublishEditModel videoPublishEditModel = c0t41.LIZ;
        if (videoPublishEditModel.isFromTeenPublish) {
            C0TIW c0tiw = C0TIW.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createTeenPublisher record:");
            sb.append(record);
            c0tiw.LJIIJ(StringBuilderCache.release(sb));
            return new WavePublisherFactory$createTeenPublisher$1(record, c0t41, c0t502);
        }
        if (videoPublishEditModel.isFromAppletPublish.booleanValue()) {
            C0TIW c0tiw2 = C0TIW.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createXiGuaPublisher record:");
            sb2.append(record);
            c0tiw2.LJIIJ(StringBuilderCache.release(sb2));
            return new C0TQJ() { // from class: com.ss.android.ugc.aweme.wavepublish.WavePublisherFactory$createXiGuaPublisher$1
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
                    PublishNodeTag publishNodeTag = PublishNodeTag.AUTH_KEY;
                    WaveNode waveNode = new WaveNode(publishNodeTag, AFLambdaS316S0000000_18.get$arr$(732));
                    PublishNodeTag publishNodeTag2 = PublishNodeTag.UPLOAD;
                    WaveNode waveNode2 = new WaveNode(publishNodeTag2, new ALambdaS194S1100000_18("XiGuaPublishTag", c0t41, 19));
                    PublishNodeTag publishNodeTag3 = PublishNodeTag.COVER_CROP_UPLOAD;
                    WaveNode waveNode3 = new WaveNode(publishNodeTag3, AFLambdaS316S0000000_18.get$arr$(733));
                    PublishNodeTag publishNodeTag4 = PublishNodeTag.CREATE_AWEME;
                    WaveNode waveNode4 = new WaveNode(publishNodeTag4, AFLambdaS316S0000000_18.get$arr$(734));
                    C0TTS c0tts = record;
                    C0T41 c0t412 = c0t41;
                    C0T50 c0t503 = c0t502;
                    C1I4T c1i4t = new C1I4T("XiGuaPublishTag", (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNode}, 1));
                    ArrayList arrayList = (ArrayList) c1i4t.LIZ;
                    arrayList.add(c0t412);
                    arrayList.add(c0tts.LIZIZ);
                    arrayList.add(c0t503);
                    arrayList.add(new C745140T4r(c0tts.LIZLLL));
                    C0T5N c0t5n = new C0T5N();
                    c0t5n.LIZJ();
                    arrayList.add(c0t5n);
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
                    waveNode2.LIZ(waveNode);
                    waveNode3.LIZ(waveNode);
                    waveNode4.LIZ(waveNode2, waveNode3);
                    WaveNetKt.LIZ(waveNetLIZ, new ALambdaS491S0200000_18(callback, record, 272));
                    waveNetLIZ.LIZ(new C748250TGq(null, callback, waveNetLIZ.LJII));
                    PublishProgressConfig publishProgressConfigLIZ = C753060TZd.LIZ();
                    waveNetLIZ.LIZ(new C0TZT(CollectionsKt__CollectionsKt.arrayListOf(new C756210Tei(publishNodeTag, publishProgressConfigLIZ.getAuthKeyXiGua()), new C756210Tei(publishNodeTag2, publishProgressConfigLIZ.getUpload()), new C756210Tei(publishNodeTag3, publishProgressConfigLIZ.getCoverCropUpload()), new C756210Tei(publishNodeTag4, publishProgressConfigLIZ.getCreateAweme())), callback, new ALambdaS594S0200000_18(callback, record, 8)));
                    waveNetLIZ.LIZ(new PublishBusinessMonitor(waveNetLIZ.LJII));
                    String str = waveNetLIZ.LJII;
                    str.toString();
                    waveNetLIZ.LIZ(new PerformanceMonitor(str, String.valueOf(waveNetLIZ.hashCode()), "wave_publish", CollectionsKt__CollectionsJVMKt.listOf(new C745530T6e(CollectionsKt__CollectionsKt.listOf((Object[]) new C0T5U[]{new C745050T4i(waveNetLIZ.LJII), new C745190T4w()}), CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC620502Nk[]{new TEAReporter(), new C620402Nj(), new ALogReporter()})))));
                    waveNetLIZ.LIZ(new C745210T4y());
                    waveNetLIZ.LIZ(new UploadSDKCustomReporter());
                    waveNetLIZ.LIZ(new C745220T4z());
                    C0TKQ.LIZJ(record, String.valueOf(waveNetLIZ.hashCode()));
                    waveNetLIZ.LJII();
                }
            };
        }
        if (record.LIZIZ.getPublishType() == 10) {
            C0TIW c0tiw3 = C0TIW.LIZJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("createImageGroupPublisher record:");
            sb3.append(record);
            c0tiw3.LJIIJ(StringBuilderCache.release(sb3));
            return new WavePublisherFactory$createImageGroupPublisher$1(record, c0t41, c0t502);
        }
        if (record.LIZIZ.getPublishType() == 11) {
            C0TIW c0tiw4 = C0TIW.LIZJ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("createEditAwemePublisher record:");
            sb4.append(record);
            c0tiw4.LJIIJ(StringBuilderCache.release(sb4));
            return new C0TQJ() { // from class: com.ss.android.ugc.aweme.wavepublish.edit.EditAwemeExtKt$createEditAwemePublisher$1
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
                    WaveNode waveNode = new WaveNode(PublishNodeTag.AUTH_KEY, AFLambdaS316S0000000_18.get$arr$(735));
                    WaveNode waveNode2 = new WaveNode(PublishNodeTag.COVER_CROP_UPLOAD, AFLambdaS316S0000000_18.get$arr$(736));
                    WaveNode waveNode3 = new WaveNode(PublishNodeTag.COVER_TEXT_UPLOAD, AFLambdaS316S0000000_18.get$arr$(738));
                    WaveNode waveNode4 = new WaveNode(PublishNodeTag.COVER_EDIT_UPLOAD, AFLambdaS316S0000000_18.get$arr$(737));
                    WaveNode waveNode5 = new WaveNode(PublishNodeTag.EDIT_AWEME, AFLambdaS316S0000000_18.get$arr$(739));
                    C0TTS c0tts = record;
                    C0T41 c0t412 = c0t41;
                    C0T50 c0t503 = c0t502;
                    C1I4T c1i4t = new C1I4T("EditAwemePublishTag", (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNode}, 1));
                    ArrayList arrayList = (ArrayList) c1i4t.LIZ;
                    arrayList.add(c0t412);
                    arrayList.add(new C0TEQ(c0t412.LIZ).LIZ());
                    arrayList.add(c0tts.LIZIZ);
                    arrayList.add(new C745140T4r(c0tts.LIZLLL));
                    arrayList.add(c0t503);
                    C0T5N c0t5n = new C0T5N();
                    c0t5n.LIZJ();
                    arrayList.add(c0t5n);
                    PublishTask publishTask = c0tts.LJI;
                    Intrinsics.checkNotNull(publishTask);
                    c1i4t.LIZJ = new C1I4U(publishTask.c);
                    ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                    Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
                    c1i4t.LIZLLL = new C1I4U(iOExecutor);
                    WaveNet waveNetLIZ = c1i4t.LIZ();
                    waveNode2.LIZ(waveNode);
                    waveNode3.LIZ(waveNode);
                    waveNode4.LIZ(waveNode);
                    waveNode5.LIZ(waveNode3, waveNode2, waveNode4);
                    waveNetLIZ.LIZ(new C0T75(waveNetLIZ.LJII, callback));
                    waveNetLIZ.LJII();
                }
            };
        }
        C0TIW c0tiw5 = C0TIW.LIZJ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("createNormalPublisher record:");
        sb5.append(record);
        c0tiw5.LJIIJ(StringBuilderCache.release(sb5));
        return new WavePublisherFactory$createNormalPublisher$1(record, c0t41, c0t502);
    }
}
