package com.ss.android.ugc.aweme.wavepublish.infini;

import X.AbstractC753970Tb6;
import X.C0T46;
import X.C0T50;
import X.C0T5N;
import X.C0T5U;
import X.C0T6I;
import X.C0T75;
import X.C0T85;
import X.C0TKQ;
import X.C0TQH;
import X.C0TQJ;
import X.C0TTS;
import X.C0TX1;
import X.C0TYO;
import X.C0TZT;
import X.C0TZU;
import X.C0TZV;
import X.C0TZX;
import X.C0TZY;
import X.C0TZZ;
import X.C1I4N;
import X.C1I4T;
import X.C1I4U;
import X.C2268221DjV;
import X.C351801Ib;
import X.C744950T3y;
import X.C745030T4g;
import X.C745040T4h;
import X.C745050T4i;
import X.C745140T4r;
import X.C745190T4w;
import X.C745200T4x;
import X.C745210T4y;
import X.C745220T4z;
import X.C745530T6e;
import X.C746210T8u;
import X.C747260TCv;
import X.C748260TGr;
import X.C751810TUi;
import X.C753050TZc;
import X.C753060TZd;
import X.C753070TZe;
import X.C753980Tb7;
import X.C756210Tei;
import X.InterfaceC620502Nk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.bytedance.wave.kit.PerformanceMonitor;
import com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileNodeTag;
import com.ss.android.ugc.aweme.property.CreationXBizExpr;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$MixedMaterialsAutoClearCachePlanSwitch;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$MixedMaterialsAutoClearCacheSpanSwitch;
import com.ss.android.ugc.aweme.publish.MixedMaterialsMultiFilesParallelUploadExperiments;
import com.ss.android.ugc.aweme.publish.MixedMaterialsMultiFilesParallelUploadTimeoutExperiments;
import com.ss.android.ugc.aweme.publish.UtilFunsKt;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.android.ugc.aweme.wavepublish.PublishProgressConfig;
import com.ss.android.ugc.aweme.wavepublish.WavePublisherFactory;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.ToolsSaveLocalDependTaskOpt;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.EmptyTask;
import com.ss.android.ugc.aweme.wavepublish.normal.CreationXBizMixedMaterialsMonitor;
import com.ss.android.ugc.aweme.wavepublish.normal.PublishBusinessMonitor;
import com.ss.android.ugc.aweme.wavepublish.wavetools.ALogReporter;
import com.ss.android.ugc.aweme.wavepublish.wavetools.TEAReporter;
import com.ss.ugc.aweme.creative.PublishSafeModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniMixedMaterialsPublisher implements C0TQJ {
    public final C0TTS LIZ;
    public final C744950T3y LIZIZ;
    public final C0T50 LIZJ;
    public WaveNet LIZLLL;
    public PublishCallback LJ;
    public final C0TZU LJFF;
    public final C0TZX LJI;
    public final C0T6I LJII;
    public final C0TZV LJIIIIZZ;
    public final C0T5N LJIIIZ;
    public final boolean LJIIJ;
    public final C751810TUi LJIIJJI;

    @Override // X.C0TQJ
    public final void reStart() {
        this.LJIIJJI.LIZIZ("restart");
        WaveNet waveNet = this.LIZLLL;
        if (waveNet == null || (waveNet.LIZJ() instanceof C1I4N)) {
            this.LJIIJJI.LIZIZ("recreate");
            this.LIZLLL = LIZLLL();
        }
        WaveNet waveNet2 = this.LIZLLL;
        Intrinsics.checkNotNull(waveNet2);
        LJFF(waveNet2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WaveNet LIZLLL() {
        boolean z;
        int i;
        Executor executor;
        WaveNode waveNode = new WaveNode(PublishNodeTag.AUTO_CLEAR_CACHE, AFLambdaS316S0000000_18.get$arr$(748));
        WaveNode waveNode2 = new WaveNode(PublishNodeTag.SORT_PACKS, AFLambdaS316S0000000_18.get$arr$(752));
        waveNode2.LIZ(waveNode);
        WaveNode waveNode3 = new WaveNode(PublishNodeTag.AUTH_KEY, AFLambdaS316S0000000_18.get$arr$(747));
        waveNode3.LIZ(waveNode2);
        WaveNode waveNode4 = new WaveNode(PublishNodeTag.PRE_UPLOAD_IMAGE_COMPILE_TASK, new ALambdaS849S0100000_18(this, 909));
        waveNode4.LIZ(waveNode3);
        WaveNode waveNode5 = new WaveNode(PublishNodeTag.PRE_UPLOAD_IMAGE_UPLOAD_TASK, new ALambdaS849S0100000_18(this, 910));
        waveNode5.LIZ(waveNode4);
        WaveNode waveNode6 = new WaveNode(PublishNodeTag.PRE_UPLOAD_VIDEO_COMPILE_TASK, new ALambdaS849S0100000_18(this, 913));
        List<C0T85<InfiniPackData, InfiniPackSyntheticData>> listLIZIZ = this.LJFF.LIZIZ(this.LJI.LIZLLL);
        if (!(listLIZIZ instanceof Collection) || !listLIZIZ.isEmpty()) {
            Iterator<T> it = listLIZIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((InfiniPackData) ((C0T85) it.next()).LIZIZ).getEditedData().getHasEdited()) {
                    waveNode3 = waveNode4;
                    break;
                }
            }
        }
        waveNode6.LIZ(waveNode3);
        WaveNode waveNode7 = new WaveNode(PublishNodeTag.PRE_UPLOAD_VIDEO_UPLOAD_TASK, new ALambdaS849S0100000_18(this, 914));
        if (!this.LJI.LJII) {
            waveNode3 = waveNode6;
        }
        waveNode7.LIZ(waveNode3);
        WaveNode waveNode8 = new WaveNode(PublishNodeTag.PRE_UPLOAD_LOW_VERSION_COMPILE_TASK, new ALambdaS849S0100000_18(this, 911));
        waveNode8.LIZ(waveNode6);
        WaveNode waveNode9 = new WaveNode(PublishNodeTag.PRE_UPLOAD_LOW_VERSION_UPLOAD_TASK, new ALambdaS849S0100000_18(this, 912));
        waveNode9.LIZ(waveNode8);
        WaveNode waveNodeLIZ = EmptyTask.Companion.LIZ();
        waveNodeLIZ.LIZ(waveNode5, waveNode7, waveNode9);
        WaveNode waveNode10 = new C753050TZc(waveNodeLIZ).LIZ;
        WaveNode waveNode11 = new WaveNode(PublishNodeTag.NORMAL_IMAGE_COMPILE_TASK, new ALambdaS849S0100000_18(this, 903));
        waveNode11.LIZ(waveNode10);
        WaveNode waveNode12 = new WaveNode(PublishNodeTag.NORMAL_VIDEO_COMPILE_TASK, new ALambdaS849S0100000_18(this, 905));
        List<C0T85<InfiniPackData, InfiniPackSyntheticData>> listLIZIZ2 = this.LJFF.LIZIZ(this.LJI.LJ);
        if ((listLIZIZ2 instanceof Collection) && listLIZIZ2.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it2 = listLIZIZ2.iterator();
            while (it2.hasNext()) {
                if (((InfiniPackData) ((C0T85) it2.next()).LIZIZ).getEditedData().getHasEdited()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        WaveNode[] waveNodeArr = new WaveNode[1];
        if (z) {
            waveNode10 = waveNode11;
        }
        waveNodeArr[0] = waveNode10;
        waveNode12.LIZ(waveNodeArr);
        WaveNode waveNode13 = new WaveNode(PublishNodeTag.NORMAL_LOW_VERSION_COMPILE_TASK, new ALambdaS849S0100000_18(this, 904));
        waveNode13.LIZ(waveNode12);
        WaveNode waveNodeLIZ2 = EmptyTask.Companion.LIZ();
        waveNodeLIZ2.LIZ(waveNode11, waveNode12, waveNode13);
        WaveNode waveNode14 = new C753050TZc(waveNodeLIZ2).LIZ;
        WaveNode waveNode15 = new WaveNode(PublishNodeTag.WAIT_CLICK_PUBLISH, AFLambdaS316S0000000_18.get$arr$(753));
        waveNode15.LIZ(waveNode14);
        WaveNode waveNode16 = new WaveNode(PublishNodeTag.NORMAL_IMAGE_UPLOAD_TASK, new ALambdaS849S0100000_18(this, 906));
        waveNode16.LIZ(waveNode15);
        WaveNode waveNode17 = new WaveNode(PublishNodeTag.NORMAL_VIDEO_UPLOAD_TASK, new ALambdaS849S0100000_18(this, 908));
        waveNode17.LIZ(waveNode15);
        WaveNode waveNode18 = new WaveNode(PublishNodeTag.NORMAL_LOW_VERSION_UPLOAD_TASK, new ALambdaS849S0100000_18(this, 907));
        waveNode18.LIZ(waveNode15);
        WaveNode waveNodeLIZ3 = EmptyTask.Companion.LIZ();
        waveNodeLIZ3.LIZ(waveNode16, waveNode17, waveNode18);
        WaveNode waveNode19 = new C753050TZc(waveNodeLIZ3).LIZ;
        PublishNodeTag publishNodeTag = PublishNodeTag.COVER_CROP_UPLOAD;
        WaveNode waveNode20 = new WaveNode(publishNodeTag, AFLambdaS316S0000000_18.get$arr$(755));
        waveNode20.LIZ(waveNode15);
        PublishNodeTag publishNodeTag2 = PublishNodeTag.COVER_TEXT_UPLOAD;
        WaveNode waveNode21 = new WaveNode(publishNodeTag2, AFLambdaS316S0000000_18.get$arr$(757));
        waveNode21.LIZ(waveNode15);
        WaveNode waveNode22 = new WaveNode(PublishNodeTag.COVER_EDIT_UPLOAD, AFLambdaS316S0000000_18.get$arr$(756));
        waveNode22.LIZ(waveNode15);
        WaveNode waveNode23 = new WaveNode(PublishNodeTag.COVER_UPGRADE_UPLOAD, AFLambdaS316S0000000_18.get$arr$(758));
        waveNode23.LIZ(waveNode15);
        if (CreationReviewerExtKt.LLZZZIL(this.LIZIZ.LIZ) && !C746210T8u.LIZ()) {
            new WaveNode(PublishNodeTag.SAVE_IMAGE, AFLambdaS305S0000000_9.get$arr$(811)).LIZ(waveNode15);
        }
        WaveNode waveNode24 = new WaveNode(PublishNodeTag.RED_PACKET_SEND, AFLambdaS316S0000000_18.get$arr$(759));
        waveNode24.LIZ(waveNode15);
        WaveNode waveNode25 = new WaveNode(PublishNodeTag.AI_CREATION_CUSTOMIZED, AFLambdaS316S0000000_18.get$arr$(754));
        waveNode25.LIZ(waveNode15);
        WaveNode waveNodeLIZ4 = EmptyTask.Companion.LIZ();
        waveNodeLIZ4.LIZ(waveNode20, waveNode21, waveNode22, waveNode23, waveNode24, waveNode25);
        WaveNode waveNode26 = new C753050TZc(waveNodeLIZ4).LIZ;
        if (C746210T8u.LIZ() && (!CreationReviewerExtKt.g(this.LIZIZ.LIZ) || CreationReviewerExtKt.a(this.LIZIZ.LIZ) || CreationReviewerExtKt.LLLLLLZZ(this.LIZIZ.LIZ) || CreationReviewerExtKt.k0(this.LIZIZ.LIZ))) {
            WaveNode waveNode27 = new WaveNode(AsyncCompileNodeTag.SAVE_LOCAL, AFLambdaS316S0000000_18.get$arr$(751));
            WaveNode[] waveNodeArr2 = new WaveNode[2];
            waveNodeArr2[0] = waveNode15;
            if (((Boolean) ToolsSaveLocalDependTaskOpt.LIZ.getValue()).booleanValue()) {
                waveNode14 = waveNode19;
            }
            waveNodeArr2[1] = waveNode14;
            waveNode27.LIZ(waveNodeArr2);
        }
        if (!this.LJIIJ) {
            i = 1;
            new WaveNode(PublishNodeTag.CREATE_AWEME, AFLambdaS316S0000000_18.get$arr$(749)).LIZ(waveNode19, waveNode26);
        } else {
            i = 1;
            new WaveNode(PublishNodeTag.EDIT_AWEME, AFLambdaS316S0000000_18.get$arr$(750)).LIZ(waveNode19, waveNode26);
        }
        WaveNode[] waveNodeArr3 = new WaveNode[i];
        waveNodeArr3[0] = waveNode;
        C1I4T c1i4t = new C1I4T("MixedMaterialsPublisher", (WaveNode[]) Arrays.copyOf(waveNodeArr3, i));
        ArrayList arrayList = (ArrayList) c1i4t.LIZ;
        arrayList.add(this.LIZIZ);
        arrayList.add(this.LIZ.LIZIZ);
        arrayList.add(this.LIZJ);
        arrayList.add(new C745140T4r(this.LIZ.LIZLLL));
        arrayList.add(new C753070TZe(0));
        arrayList.add(this.LJIIIZ);
        arrayList.add(this.LJFF);
        arrayList.add(this.LJI);
        arrayList.add(this.LJIIIIZZ);
        arrayList.add(new C747260TCv());
        arrayList.add(this.LJII);
        PublishTask publishTask = this.LIZ.LJI;
        if (publishTask != null && (executor = publishTask.c) != null) {
            c1i4t.LIZJ = new C1I4U(executor);
        }
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        c1i4t.LIZLLL = new C1I4U(iOExecutor);
        Lazy<ExecutorService> lazy = WavePublisherFactory.LIZ;
        c1i4t.LJ = new C1I4U(C0TYO.LIZ());
        WaveNet waveNetLIZ = c1i4t.LIZ();
        if (CreationXBizExpr.LIZ()) {
            waveNetLIZ.LIZ(new CreationXBizMixedMaterialsMonitor(waveNetLIZ.LJII));
        }
        if (!this.LJIIJ) {
            PublishNodeTag publishNodeTag3 = PublishNodeTag.CREATE_AWEME;
            waveNetLIZ.LIZ(new C0TX1(publishNodeTag3, waveNetLIZ.LJII, this.LJ));
            waveNetLIZ.LIZ(new C748260TGr(this.LIZ, this.LJ, waveNetLIZ.LJII));
            PublishProgressConfig publishProgressConfigLIZ = C753060TZd.LIZ();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new C756210Tei(PublishNodeTag.AUTH_KEY, publishProgressConfigLIZ.getAuthKey()));
            arrayList2.addAll(LJ(publishProgressConfigLIZ.getCompile(), publishProgressConfigLIZ.getUpload()));
            arrayList2.add(new C756210Tei(publishNodeTag, publishProgressConfigLIZ.getCoverCropUpload()));
            arrayList2.add(new C756210Tei(publishNodeTag2, publishProgressConfigLIZ.getCoverTextUpload()));
            arrayList2.add(new C756210Tei(publishNodeTag3, publishProgressConfigLIZ.getCreateAweme()));
            waveNetLIZ.LIZ(new C0TZT(arrayList2, this.LJ, new ALambdaS955S0100000_18(this, 49)));
            waveNetLIZ.LIZ(new PublishBusinessMonitor(waveNetLIZ.LJII));
            waveNetLIZ.LIZ(new PerformanceMonitor(waveNetLIZ.LJII, String.valueOf(waveNetLIZ.hashCode()), "wave_publish", CollectionsKt__CollectionsJVMKt.listOf(new C745530T6e(CollectionsKt__CollectionsKt.listOf((Object[]) new C0T5U[]{new C745050T4i(waveNetLIZ.LJII), new C745030T4g(), new C745040T4h(), new C745190T4w()}), CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC620502Nk[]{new TEAReporter(), new ALogReporter()})))));
            waveNetLIZ.LIZ(new C745210T4y());
            waveNetLIZ.LIZ(new C0T46());
            waveNetLIZ.LIZ(new C745220T4z());
        } else {
            PublishCallback publishCallback = this.LJ;
            if (publishCallback != null) {
                waveNetLIZ.LIZ(new C0T75(waveNetLIZ.LJII, publishCallback));
                PublishProgressConfig publishProgressConfigLIZ2 = C753060TZd.LIZ();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new C756210Tei(PublishNodeTag.AUTH_KEY, publishProgressConfigLIZ2.getAuthKey()));
                arrayList3.addAll(LJ(publishProgressConfigLIZ2.getCompile(), publishProgressConfigLIZ2.getUpload()));
                arrayList3.add(new C756210Tei(publishNodeTag, publishProgressConfigLIZ2.getCoverCropUpload()));
                arrayList3.add(new C756210Tei(publishNodeTag2, publishProgressConfigLIZ2.getCoverTextUpload()));
                arrayList3.add(new C756210Tei(PublishNodeTag.CREATE_AWEME, publishProgressConfigLIZ2.getCreateAweme()));
                waveNetLIZ.LIZ(new C0TZT(arrayList3, this.LJ, new ALambdaS955S0100000_18(this, 50)));
                return waveNetLIZ;
            }
        }
        return waveNetLIZ;
    }

    @Override // X.C0TQJ
    public final void LIZ(C745200T4x cancelInfo) {
        Intrinsics.checkNotNullParameter(cancelInfo, "cancelInfo");
        this.LJIIJJI.LIZIZ("cancel");
        WaveNet waveNet = this.LIZLLL;
        if (waveNet != null) {
            waveNet.LIZIZ(null);
        }
    }

    @Override // X.C0TQJ
    public final void LIZJ(PublishCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIIJJI.LIZIZ("start");
        this.LJ = callback;
        WaveNet waveNetLIZLLL = LIZLLL();
        this.LIZLLL = waveNetLIZLLL;
        Intrinsics.checkNotNull(waveNetLIZLLL);
        LJFF(waveNetLIZLLL);
    }

    @Override // X.C0TQJ
    public final void LIZIZ(C351801Ib info) {
        Intrinsics.checkNotNullParameter(info, "info");
        C751810TUi c751810TUi = this.LJIIJJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMsg(");
        sb.append(info);
        sb.append(')');
        c751810TUi.LIZIZ(StringBuilderCache.release(sb));
        WaveNet waveNet = this.LIZLLL;
        if (waveNet != null) {
            WaveNet.LJFF(waveNet, info);
        }
    }

    public final void LJFF(WaveNet waveNet) {
        InfiniPackData infiniPackData;
        if (this.LIZ.LIZIZ.getPrePublishType() == 0) {
            C0TKQ.LIZJ(this.LIZ, String.valueOf(waveNet.hashCode()));
            C744950T3y c744950T3y = this.LIZIZ;
            BaseShortVideoContext editModel = this.LIZ.LIZIZ.getEditModel();
            Intrinsics.checkNotNull(editModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.CreationData");
            CreationData creationData = (CreationData) editModel;
            for (InfiniPackData infiniPackData2 : creationData.getEditorData().getPackData()) {
                C0TZU c0tzu = this.LJFF;
                String targetUUID = infiniPackData2.getUuid();
                synchronized (c0tzu) {
                    Intrinsics.checkNotNullParameter(targetUUID, "targetUUID");
                    Object obj = ((HashMap) c0tzu.LIZJ).get(targetUUID);
                    Intrinsics.checkNotNull(obj);
                    infiniPackData = (InfiniPackData) obj;
                }
                infiniPackData2.setSyntheticData(infiniPackData.getSyntheticData());
                infiniPackData2.getStickerData().setInfoStickerModel(this.LJFF.LIZLLL(infiniPackData2.getUuid()).getStickerData().getInfoStickerModel());
            }
            CreationData creationData2 = this.LIZIZ.LIZ;
            PublishSafeModel publishSafeModel = creationData.getPublishSafeModel();
            Intrinsics.checkNotNullExpressionValue(publishSafeModel, "getPublishSafeModel(...)");
            PublishSafeModel publishSafeModel2 = creationData2.getPublishSafeModel();
            Intrinsics.checkNotNullExpressionValue(publishSafeModel2, "getPublishSafeModel(...)");
            UtilFunsKt.LIZ(publishSafeModel, publishSafeModel2);
            creationData.getEditReportModel().setVideoQualityParams(creationData2.getEditReportModel().getVideoQualityParams());
            c744950T3y.getClass();
            c744950T3y.LIZ = creationData;
            C0T50 c0t50 = this.LIZJ;
            PublishModel publishModel = this.LIZ.LIZIZ;
            c0t50.getClass();
            Intrinsics.checkNotNullParameter(publishModel, "<set-?>");
            c0t50.LIZ = publishModel;
            C0T6I c0t6i = this.LJII;
            C0TQH c0tqh = this.LIZ.LIZ;
            c0t6i.getClass();
            Intrinsics.checkNotNullParameter(c0tqh, "<set-?>");
            c0t6i.LIZ = c0tqh;
            this.LJIIIZ.LIZJ();
        }
        waveNet.LJII();
    }

    public final List<C756210Tei> LJ(int i, int i2) {
        C0TZX c0tzx = this.LJI;
        int i3 = c0tzx.LIZLLL.LIZJ;
        int i4 = c0tzx.LJFF.LIZJ;
        int i5 = c0tzx.LJ.LIZJ;
        int i6 = c0tzx.LJI.LIZJ;
        float f = i3 + i4 + i4 + i5 + i6 + i6;
        float f2 = i / f;
        int i7 = (int) (i3 * f2);
        int i8 = (int) (i4 * f2);
        int i9 = (int) (i4 * f2);
        int i10 = (int) (i5 * f2);
        int i11 = (int) (f2 * i6);
        int iMax = Math.max(((((i - i7) - i8) - i9) - i10) - i11, 0);
        float f3 = i2 / f;
        int i12 = (int) (r4.LIZLLL.LIZJ * f3);
        int i13 = this.LJI.LJFF.LIZJ;
        int i14 = (int) (i13 * f3);
        int i15 = (int) (i13 * f3);
        int i16 = (int) (r4.LJ.LIZJ * f3);
        int i17 = (int) (f3 * r4.LJI.LIZJ);
        int iMax2 = Math.max(((((i2 - i12) - i14) - i15) - i16) - i17, 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C756210Tei(PublishNodeTag.PRE_UPLOAD_IMAGE_COMPILE_TASK, i7));
        arrayList.add(new C756210Tei(PublishNodeTag.PRE_UPLOAD_VIDEO_COMPILE_TASK, i8));
        arrayList.add(new C756210Tei(PublishNodeTag.PRE_UPLOAD_LOW_VERSION_COMPILE_TASK, i9));
        arrayList.add(new C756210Tei(PublishNodeTag.PRE_UPLOAD_IMAGE_UPLOAD_TASK, i12));
        arrayList.add(new C756210Tei(PublishNodeTag.PRE_UPLOAD_VIDEO_UPLOAD_TASK, i14));
        arrayList.add(new C756210Tei(PublishNodeTag.PRE_UPLOAD_LOW_VERSION_UPLOAD_TASK, i15));
        arrayList.add(new C756210Tei(PublishNodeTag.NORMAL_IMAGE_COMPILE_TASK, i10));
        arrayList.add(new C756210Tei(PublishNodeTag.NORMAL_VIDEO_COMPILE_TASK, i11));
        arrayList.add(new C756210Tei(PublishNodeTag.NORMAL_LOW_VERSION_COMPILE_TASK, iMax));
        arrayList.add(new C756210Tei(PublishNodeTag.NORMAL_IMAGE_UPLOAD_TASK, i16));
        arrayList.add(new C756210Tei(PublishNodeTag.NORMAL_VIDEO_UPLOAD_TASK, i17));
        arrayList.add(new C756210Tei(PublishNodeTag.NORMAL_LOW_VERSION_UPLOAD_TASK, iMax2));
        return arrayList;
    }

    public InfiniMixedMaterialsPublisher(C0TTS record, C744950T3y creationDataContainer, C0T50 publishModelContainer) {
        boolean z;
        int size;
        int iLIZ;
        int iLIZIZ;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(creationDataContainer, "creationDataContainer");
        Intrinsics.checkNotNullParameter(publishModelContainer, "publishModelContainer");
        this.LIZ = record;
        this.LIZIZ = creationDataContainer;
        this.LIZJ = publishModelContainer;
        C0TZU c0tzu = new C0TZU(creationDataContainer.LIZ.getEditorData().getPackData());
        this.LJFF = c0tzu;
        if (record.LIZIZ.getPrePublishType() != 1) {
            z = true;
        } else {
            z = false;
        }
        AbstractC753970Tb6 abstractC753970Tb6LIZ = C753980Tb7.LIZ(true);
        synchronized (c0tzu) {
            size = c0tzu.LIZIZ.size();
        }
        if (z) {
            iLIZ = abstractC753970Tb6LIZ.LIZ();
        } else {
            iLIZ = 0;
        }
        int iMin = Math.min(size, iLIZ);
        int preUploadEncryptionMode = C2268221DjV.LIZ().LJIJJLI().getPreUploadEncryptionMode(0);
        int iLJ = c0tzu.LJ();
        if (z && preUploadEncryptionMode > 0) {
            iLIZIZ = abstractC753970Tb6LIZ.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        int iMin2 = Math.min(iLJ, iLIZIZ);
        C0TZX c0tzx = new C0TZX(record.LIZIZ.getPrePublishType(), preUploadEncryptionMode, new C0TZZ(0, iMin), new C0TZZ(iMin, c0tzu.LIZ()), new C0TZZ(0, iMin2), new C0TZZ(iMin2, c0tzu.LJ()), (Integer) MixedMaterialsMultiFilesParallelUploadExperiments.LIZ.getValue(), ((Number) MixedMaterialsMultiFilesParallelUploadTimeoutExperiments.LIZ.getValue()).intValue(), ((Number) InfiniPublishExpOptExperiments$MixedMaterialsAutoClearCachePlanSwitch.LIZ.getValue()).intValue(), ((Number) InfiniPublishExpOptExperiments$MixedMaterialsAutoClearCacheSpanSwitch.LIZ.getValue()).intValue());
        this.LJI = c0tzx;
        this.LJII = new C0T6I(record.LIZ);
        CreationData creationData = creationDataContainer.LIZ;
        String str = record.LIZLLL;
        Integer num = c0tzx.LJIIIZ;
        if (num != null && num.intValue() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJIIIIZZ = new C0TZV(new C0TZY(creationData, c0tzx.LJIIJ, z2, str));
        this.LJIIIZ = new C0T5N();
        this.LJIIJ = CreationReviewerExtKt.Z(creationDataContainer.LIZ);
        C751810TUi c751810TUi = new C751810TUi("Net");
        this.LJIIJJI = c751810TUi;
        c751810TUi.LIZIZ(c0tzx.toString());
        AbstractC753970Tb6 abstractC753970Tb6LIZ2 = C753980Tb7.LIZ(c0tzx.LJIIIIZZ);
        if (c0tzx.LIZLLL.LIZJ <= abstractC753970Tb6LIZ2.LIZ()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (c0tzx.LJFF.LIZJ <= abstractC753970Tb6LIZ2.LIZIZ()) {
                return;
            }
            "Check failed.".toString();
            throw new IllegalStateException("Check failed.");
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }
}
