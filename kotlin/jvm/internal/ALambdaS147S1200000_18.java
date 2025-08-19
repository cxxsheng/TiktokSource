package kotlin.jvm.internal;

import X.C058N;
import X.C091M;
import X.C0SRG;
import X.C0T5T;
import X.C0T8B;
import X.C0T8H;
import X.C0TQG;
import X.C0TQM;
import X.C0TQU;
import X.C1267390iyc;
import X.C2274291DtI;
import X.C426490GhA;
import X.C429090GlM;
import X.C500380Jd3;
import X.C679730Qee;
import X.C732700Sht;
import X.C752050TVg;
import X.C752090TVk;
import X.C756030TeQ;
import X.C756070TeU;
import X.C756080TeV;
import X.C756610TfM;
import X.C761010TmS;
import X.C761100Tmb;
import X.InterfaceC741680SwN;
import android.graphics.Rect;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.cutsame.util.VEUtils;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.port.internal.Task;
import com.ss.android.ugc.aweme.property.SaveLocalProgressDurationFactor;
import com.ss.android.ugc.aweme.property.VideoQualityDowngradeChangelog;
import com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask;
import com.ss.android.ugc.aweme.services.share_story.layout.Align;
import com.ss.android.ugc.aweme.services.share_story.layout.Constraints;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.View;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.draft.security.events.FileInfoKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.RefreshTrackPlayTimeOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.im.ui.SaveLocalProgressDialogForNoteInEditPage;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniHandleDataAndMobComponent;
import com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent;
import com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent$saveToLocalUseTask$1;
import com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent$saveToLocalUseTask$2;
import com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent$saveToLocalUseTask$3;
import com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent$saveToLocalUseTask$4;
import com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent$saveToLocalUseTask$5;
import com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent$startLoadingProgress$1;
import com.ss.android.ugc.aweme.tools.infini.quicksave.mob.InfiniSaveLocalMobHelper;
import com.ss.android.ugc.aweme.tools.infini.renderinfo.InfiniRenderInfoComponent;
import com.ss.android.ugc.aweme.tools.infini.xbiz.CreationXBizEditComponent;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.videoquality.publish.da.InfiniImageQualityMobUtil;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityChangelogReport;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.LiveShareInfoStruct;
import com.ss.ugc.aweme.creative.EditStagePreviewParams;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.PublishStageSettingParams;
import com.ss.ugc.aweme.creative.PublishStageVideoSceneParams;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import io.reactivex.SingleEmitter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes11.dex */
public class ALambdaS147S1200000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1200000_18(InfiniRenderInfoComponent infiniRenderInfoComponent, String str, PreviewRenderInfo previewRenderInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniRenderInfoComponent;
        this.s0 = str;
        this.l1 = previewRenderInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1200000_18(String str, CreationData creationData, InfiniPackData infiniPackData, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = creationData;
        this.l2 = infiniPackData;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS147S1200000_18 aLambdaS147S1200000_18) {
        ((SingleEmitter) aLambdaS147S1200000_18.l1).onSuccess(C752050TVg.LIZ(aLambdaS147S1200000_18.s0, ((C426490GhA) aLambdaS147S1200000_18.l2).LIZJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS147S1200000_18 aLambdaS147S1200000_18) {
        CreativeMonitorExperiment.LJII("image_album_quality", new ALambdaS100S1200000_18((CreationData) aLambdaS147S1200000_18.l1, (CreationData) aLambdaS147S1200000_18.l2, (List<InfiniPackData>) aLambdaS147S1200000_18.s0, (String) 9));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS147S1200000_18 aLambdaS147S1200000_18) {
        Job job = ((InfiniHandleDataAndMobComponent) aLambdaS147S1200000_18.l2).j;
        if (job != null && !job.isCancelled()) {
            C752090TVk c752090TVk = (C752090TVk) aLambdaS147S1200000_18.l1;
            c752090TVk.LIZ.LJIIIZ(c752090TVk.LIZIZ, aLambdaS147S1200000_18.s0, RenderBuz.DRAFT);
        }
        ((C752090TVk) aLambdaS147S1200000_18.l1).LIZ.LJJ();
        ((InfiniHandleDataAndMobComponent) aLambdaS147S1200000_18.l2).f13413m.LJI(Unit.INSTANCE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS147S1200000_18 aLambdaS147S1200000_18) {
        if (VideoQualityDowngradeChangelog.LIZ() && ((PreviewRenderInfo) aLambdaS147S1200000_18.l1).getBuzFrom().getOp() != RenderOp.ADD) {
            InterfaceC741680SwN interfaceC741680SwNS0 = ((InfiniRenderInfoComponent) aLambdaS147S1200000_18.l2).s0(aLambdaS147S1200000_18.s0);
            if (interfaceC741680SwNS0 == null) {
                ToolsLogUtil.i(C756610TfM.LIZIZ, "renderInfoLog currentPack is null");
            } else {
                CreationData creationData = ((InfiniRenderInfoComponent) aLambdaS147S1200000_18.l2).getCreationData();
                if (creationData != null) {
                    VideoQualityChangelogReport.LIZLLL(creationData, interfaceC741680SwNS0.getData(), (PreviewRenderInfo) aLambdaS147S1200000_18.l1);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS147S1200000_18 aLambdaS147S1200000_18) {
        String creationId = ((CreationXBizEditComponent) aLambdaS147S1200000_18.l2).s0().getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        C0TQM c0tqmLJIIL = C0TQG.LJIIL(((CreationXBizEditComponent) aLambdaS147S1200000_18.l2).s0().getCreationData());
        List<C0TQU> listLJFF = C0TQG.LJFF(((CreationXBizEditComponent) aLambdaS147S1200000_18.l2).getCreationData(), false, false);
        final String str = aLambdaS147S1200000_18.s0;
        final Integer numValueOf = Integer.valueOf(((RefreshTrackPlayTimeOperation) ((BaseOperation) aLambdaS147S1200000_18.l1)).LIZLLL);
        return new C0T8B(creationId, c0tqmLJIIL, listLJFF, new C0T8H(str, numValueOf) { // from class: X.0T8E

            @SerializedName("pack_id")
            public final String LIZJ;

            @SerializedName("duration")
            public final Integer LIZLLL;

            {
                super("change_duration", Boolean.TRUE);
                this.LIZJ = str;
                this.LIZLLL = numValueOf;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS147S1200000_18 aLambdaS147S1200000_18) {
        if (FileInfoKt.LIZLLL(aLambdaS147S1200000_18.s0)) {
            ((Ref.ObjectRef) aLambdaS147S1200000_18.l2).element = FormatExtensionKtKt.toJSONString(MapsKt__MapsKt.mapOf(TuplesKt.to("suffix", FileAdapterUtils.LJIILIIL(aLambdaS147S1200000_18.s0, true)), TuplesKt.to("size", Long.valueOf(FileAdapterUtils.LJFF(aLambdaS147S1200000_18.s0))), TuplesKt.to("width", ((C761100Tmb) aLambdaS147S1200000_18.l1).LJ()), TuplesKt.to("height", ((C761100Tmb) aLambdaS147S1200000_18.l1).LJ()), TuplesKt.to("duration", ((C761100Tmb) aLambdaS147S1200000_18.l1).LIZ()), TuplesKt.to("file_type", ((C761100Tmb) aLambdaS147S1200000_18.l1).LIZIZ())));
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS147S1200000_18 aLambdaS147S1200000_18) {
        Object next;
        ToolsLogUtil.i(C732700Sht.LIZIZ, "record renderInfo");
        if (((InfiniRenderInfoComponent) aLambdaS147S1200000_18.l2).getCreationData() != null) {
            InfiniRenderInfoComponent infiniRenderInfoComponent = (InfiniRenderInfoComponent) aLambdaS147S1200000_18.l2;
            String str = aLambdaS147S1200000_18.s0;
            PreviewRenderInfo previewRenderInfo = (PreviewRenderInfo) aLambdaS147S1200000_18.l1;
            InterfaceC741680SwN interfaceC741680SwNS0 = infiniRenderInfoComponent.s0(str);
            if (interfaceC741680SwNS0 != null) {
                if (!VideoQualityDowngradeChangelog.LIZ()) {
                    ExecutorService executorService = VideoQualityWatchDog.LIZ;
                    CreationData creationData = infiniRenderInfoComponent.getCreationData();
                    Intrinsics.checkNotNull(creationData);
                    VideoQualityWatchDog.LJIIZILJ(creationData, interfaceC741680SwNS0.getData(), previewRenderInfo);
                }
                ExecutorService executorService2 = VideoQualityWatchDog.LIZ;
                CreationData creationData2 = infiniRenderInfoComponent.getCreationData();
                Intrinsics.checkNotNull(creationData2);
                InfiniPackData pack = interfaceC741680SwNS0.getData();
                Rect rectK20 = infiniRenderInfoComponent.u0().k20();
                Intrinsics.checkNotNullParameter(creationData2, "creationData");
                Intrinsics.checkNotNullParameter(pack, "pack");
                List<EditStagePreviewParams> editPreviewParamsList = VideoQualityWatchDog.LJIIJ(creationData2).getEditPreviewParamsList();
                if (editPreviewParamsList == null) {
                    editPreviewParamsList = new ArrayList<>();
                }
                String uuid = pack.getUuid();
                Iterator<T> it = editPreviewParamsList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((EditStagePreviewParams) next).getPackUuid(), uuid)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                EditStagePreviewParams editStagePreviewParams = (EditStagePreviewParams) next;
                if (editStagePreviewParams != null) {
                    VideoQualityWatchDog.LJIJJLI(editStagePreviewParams, pack, rectK20);
                } else {
                    EditStagePreviewParams editStagePreviewParams2 = new EditStagePreviewParams(new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, null);
                    VideoQualityWatchDog.LJIJJLI(editStagePreviewParams2, pack, rectK20);
                    editPreviewParamsList.add(editStagePreviewParams2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS147S1200000_18 aLambdaS147S1200000_18) {
        boolean zLJIIIZ;
        boolean zLJIJJ;
        String uuid;
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        CreationData creationData = (CreationData) aLambdaS147S1200000_18.l1;
        List<InfiniPackData> packs = creationData.getEditorData().getPackData();
        final String path = aLambdaS147S1200000_18.s0;
        NLEVideoEncodeSettings nLEVideoEncodeSettings = ((InfiniEditSceneSaveAllPackToVideoTask) aLambdaS147S1200000_18.l2).w;
        Intrinsics.checkNotNullParameter(packs, "packs");
        Intrinsics.checkNotNullParameter(path, "path");
        String uuid2 = null;
        if (nLEVideoEncodeSettings != null) {
            List<PublishStageSettingParams> publishSettingList = VideoQualityWatchDog.LJIIJ(creationData).getPublishSettingList();
            PublishStageSettingParams publishStageSettingParams = new PublishStageSettingParams(false, false, 0, false, null, null, null, null, null, null, 0L, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0, 0, false, null, 0L, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0, 0, new ArrayList(), null, null);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = packs.iterator();
            while (it.hasNext()) {
                List<InfiniClipOriginalData> originDataList = ((InfiniPackData) it.next()).getOriginDataList();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
                Iterator<T> it2 = originDataList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((InfiniClipOriginalData) it2.next()).getOriginResourcePath());
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
            }
            publishStageSettingParams.setMaterialIdList(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packs);
            if (infiniPackData != null) {
                uuid = infiniPackData.getUuid();
            } else {
                uuid = null;
            }
            publishStageSettingParams.setPackUuid(uuid);
            VideoQualityWatchDog.LIZIZ(publishStageSettingParams, creationData, nLEVideoEncodeSettings);
            publishSettingList.add(publishStageSettingParams);
        }
        List listLJFF = VideoQualityWatchDog.LJFF(creationData);
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = packs.iterator();
        while (it3.hasNext()) {
            List<InfiniClipOriginalData> originDataList2 = ((InfiniPackData) it3.next()).getOriginDataList();
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList2, 10));
            Iterator<T> it4 = originDataList2.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((InfiniClipOriginalData) it4.next()).getOriginResourcePath());
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, arrayList4);
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
        boolean z = false;
        if (nLEVideoEncodeSettings != null) {
            zLJIIIZ = nLEVideoEncodeSettings.LJIIIZ();
            zLJIJJ = nLEVideoEncodeSettings.LJIJJ();
        } else {
            zLJIIIZ = false;
            zLJIJJ = false;
        }
        InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packs);
        if (infiniPackData2 != null) {
            uuid2 = infiniPackData2.getUuid();
        }
        if (nLEVideoEncodeSettings != null) {
            z = true;
        }
        final PublishStageVideoSceneParams publishStageVideoSceneParams = new PublishStageVideoSceneParams(false, zLJIIIZ, 0, zLJIJJ, null, null, null, null, null, null, 0L, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0, 0, false, null, 0L, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0, 0, null, null, null, null, null, null, mutableList, null, uuid2, Boolean.valueOf(z), null, null, null, null, null, Boolean.TRUE, null, null);
        VideoQualityWatchDog.LJIILJJIL(new Runnable() { // from class: X.0Tbk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strInVideo = path;
                PublishStageVideoSceneParams publishStageVideoSceneParams2 = publishStageVideoSceneParams;
                try {
                    VEUtils.LIZ.getClass();
                    Intrinsics.checkNotNullParameter(strInVideo, "strInVideo");
                    VEUtils.VEVideoFileInfo videoFileInfo = com.ss.android.vesdk.VEUtils.getVideoFileInfo(strInVideo);
                    if (videoFileInfo != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(videoFileInfo.width);
                        sb.append('*');
                        sb.append(videoFileInfo.height);
                        publishStageVideoSceneParams2.setFileResolution(StringBuilderCache.release(sb));
                        publishStageVideoSceneParams2.setFileBitrate(String.valueOf(videoFileInfo.bitrate));
                        publishStageVideoSceneParams2.setFileSize(Long.valueOf(C1898770zOy.LIZ(strInVideo, true).length() / 1024));
                        publishStageVideoSceneParams2.setHdr(Boolean.valueOf(videoFileInfo.bHDR));
                        publishStageVideoSceneParams2.setColorSpace(String.valueOf(videoFileInfo.Color_Space));
                        publishStageVideoSceneParams2.setBitDepth(Integer.valueOf(videoFileInfo.bitDepth));
                        publishStageVideoSceneParams2.setFileFps(String.valueOf(videoFileInfo.fps));
                        publishStageVideoSceneParams2.setFileDuration(Long.valueOf(videoFileInfo.duration));
                        publishStageVideoSceneParams2.setCodecType(String.valueOf(videoFileInfo.codec));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vid11.wat8.VideoQualityWatchDog$watchEditSaveLocalVideoResultForMultiPack$2$2$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        listLJFF.add(publishStageVideoSceneParams);
        CreationData creationData2 = (CreationData) aLambdaS147S1200000_18.l1;
        InfiniImageQualityMobUtil.LJIIIIZZ(creationData2, creationData2.getEditorData().getPackData());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS147S1200000_18 aLambdaS147S1200000_18) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLETrack nLETrack;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLETrackSlot nLETrackSlot;
        ArrayList<NLEVideoAnimation> arrayListLJJLIL;
        NLEVideoAnimation nLEVideoAnimation;
        NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL;
        String strLIZ;
        NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL2;
        Constraints constraints;
        Align top;
        LiveShareInfoStruct liveShareInfoStruct;
        String str;
        NLEModel nLEModelLJIIIZ;
        ArrayList<NLETrack> arrayListLJJLIIIJL2;
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        nLEEditorLIZ.LJIILIIL(aLambdaS147S1200000_18.s0);
        InteractStickerStruct liveTagStruct = ((CreationData) aLambdaS147S1200000_18.l1).getEditorData().getProjectStickerData().getLiveTagStruct();
        if (liveTagStruct != null && (liveShareInfoStruct = liveTagStruct.liveShareInfo) != null && (str = liveShareInfoStruct.uuid) != null && (nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ()) != null && (arrayListLJJLIIIJL2 = nLEModelLJIIIZ.LJJLIIIJL()) != null) {
            Iterator<NLETrack> it = arrayListLJJLIIIJL2.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = next.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                if (!(arrayListLJJLIIIJLLLLLLLZ2 instanceof Collection) || !arrayListLJJLIIIJLLLLLLLZ2.isEmpty()) {
                    Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(it2.next().getUUID(), str)) {
                            nLEEditorLIZ.LJIIIZ().LJJLIIIJLLLLLLLZ(next);
                            nLEEditorLIZ.LIZJ();
                        }
                    }
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        NLEModel nLEModelLJIIIZ2 = nLEEditorLIZ.LJIIIZ();
        if (nLEModelLJIIIZ2 != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ2.LJJLIIIJL()) != null && (!arrayListLJJLIIIJL.isEmpty()) && (nLETrack = (NLETrack) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJL)) != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ()) != null && (!arrayListLJJLIIIJLLLLLLLZ.isEmpty()) && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJLLLLLLLZ)) != null && (arrayListLJJLIL = nLETrackSlot.LJJLIL()) != null && (!arrayListLJJLIL.isEmpty()) && (nLEVideoAnimation = (NLEVideoAnimation) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIL)) != null && (nLESegmentVideoAnimationLJJJIL = nLEVideoAnimation.LJJJIL()) != null && (strLIZ = nLESegmentVideoAnimationLJJJIL.LIZ()) != null && strLIZ.length() != 0) {
            String strLIZ2 = C1267390iyc.LIZ(strLIZ);
            Intrinsics.checkNotNull(strLIZ2);
            DynamicLayout dynamicLayout = SerializerUtilKt.toDynamicLayout(strLIZ2);
            if (dynamicLayout != null && (Intrinsics.areEqual(dynamicLayout.getPageID(), "feedSharePostscriptEnhanced") || Intrinsics.areEqual(dynamicLayout.getPageID(), "liveSharePostscriptEnhanced"))) {
                dynamicLayout.setPageID("");
                View viewFindViewById = DynamicLayoutExtKt.findViewById(dynamicLayout, "placeholderContainer");
                if (viewFindViewById != null && (constraints = viewFindViewById.getConstraints()) != null && (top = constraints.getTop()) != null) {
                    top.setOffset(Float.valueOf(-100.0f));
                }
                NLEVideoAnimation nLEVideoAnimation2 = (NLEVideoAnimation) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIL);
                if (nLEVideoAnimation2 != null && (nLESegmentVideoAnimationLJJJIL2 = nLEVideoAnimation2.LJJJIL()) != null) {
                    nLESegmentVideoAnimationLJJJIL2.LJ(SerializerUtilKt.serialize(dynamicLayout));
                }
            }
        }
        nLEEditorLIZ.LIZJ();
        nLEEditorLIZ.LJFF();
        nLEEditorLIZ.LJIJ(0L, 0L);
        ((InfiniPackData) aLambdaS147S1200000_18.l2).setNleString(nLEEditorLIZ.LJIIZILJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS147S1200000_18 aLambdaS147S1200000_18) {
        C0T5T.LJ(new ALambdaS849S0100000_18((C679730Qee) aLambdaS147S1200000_18.l1, 747));
        final InfiniQuickSaveComponent infiniQuickSaveComponent = (InfiniQuickSaveComponent) aLambdaS147S1200000_18.l2;
        C679730Qee c679730Qee = (C679730Qee) aLambdaS147S1200000_18.l1;
        infiniQuickSaveComponent.getClass();
        Keva keva = C761010TmS.LIZ;
        C761010TmS.LIZ(c679730Qee.LIZIZ, "save_local");
        SaveLocalModel saveLocalModel = c679730Qee.LIZIZ.getSaveLocalModel();
        if (saveLocalModel != null) {
            saveLocalModel.setEndCheckPermissionTime(Long.valueOf(System.currentTimeMillis()));
        }
        PublishModel publishModel = c679730Qee.LIZIZ.getPublishModel();
        if (publishModel != null) {
            publishModel.setEditPageSaveLocal(true);
        }
        long startEditActivityTime = c679730Qee.LIZIZ.getEditorData().getTimeStamp().getStartEditActivityTime();
        SaveLocalModel saveLocalModel2 = c679730Qee.LIZIZ.getSaveLocalModel();
        if (saveLocalModel2 != null) {
            saveLocalModel2.setStartLoadingTime(Long.valueOf(System.currentTimeMillis()));
        }
        infiniQuickSaveComponent.f13452t.postValue(Boolean.TRUE);
        if (C756070TeU.LIZ()) {
            Iterator<T> it = c679730Qee.LIZJ.iterator();
            long playDuration = 0;
            int i = 0;
            while (it.hasNext()) {
                int i2 = C756030TeQ.LIZJ[((InterfaceC741680SwN) it.next()).getMode().ordinal()];
                if (i2 != 1 && i2 != 2) {
                    i++;
                } else {
                    playDuration += (long) (r4.getPlayDuration() * 0.8d);
                }
            }
            long jMax = (long) (Math.max(playDuration + (i * LivePhotoEditExperiments.DEFAULT), 1500L) * (((Number) SaveLocalProgressDurationFactor.LIZ.getValue()).floatValue() + 1.0f));
            Job job = infiniQuickSaveComponent.o;
            if (job == null || !job.isActive()) {
                infiniQuickSaveComponent.o = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniQuickSaveComponent$startLoadingProgress$1(infiniQuickSaveComponent, jMax, null), 3, null);
            }
            if (CreationReviewerExtKt.LLLZ(c679730Qee.LIZIZ) || CreationReviewerExtKt.LLLLZLLIL(c679730Qee.LIZIZ)) {
                SaveLocalProgressDialogForNoteInEditPage saveLocalProgressDialogForNoteInEditPage = new SaveLocalProgressDialogForNoteInEditPage(C2274291DtI.LJ(infiniQuickSaveComponent), R.style.__res_0x7f120512);
                infiniQuickSaveComponent.r = saveLocalProgressDialogForNoteInEditPage;
                saveLocalProgressDialogForNoteInEditPage.setCloseListener(new C058N() { // from class: X.0TeS
                    @Override // X.C058N
                    public final void onClose() {
                        Task<CreationData, String> task = infiniQuickSaveComponent.q;
                        if (task != null) {
                            task.cancel();
                        }
                        InfiniQuickSaveComponent infiniQuickSaveComponent2 = infiniQuickSaveComponent;
                        infiniQuickSaveComponent2.q = null;
                        SaveLocalProgressDialogForNoteInEditPage saveLocalProgressDialogForNoteInEditPage2 = infiniQuickSaveComponent2.r;
                        if (saveLocalProgressDialogForNoteInEditPage2 != null) {
                            int i3 = (int) infiniQuickSaveComponent2.p;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append((int) infiniQuickSaveComponent.p);
                            sb.append('%');
                            saveLocalProgressDialogForNoteInEditPage2.finishLoading(i3, StringBuilderCache.release(sb), null);
                        }
                        infiniQuickSaveComponent.r = null;
                    }
                });
                SaveLocalProgressDialogForNoteInEditPage saveLocalProgressDialogForNoteInEditPage2 = infiniQuickSaveComponent.r;
                if (saveLocalProgressDialogForNoteInEditPage2 != null) {
                    saveLocalProgressDialogForNoteInEditPage2.startLoading(1, "1%");
                }
                infiniQuickSaveComponent.u.observe(infiniQuickSaveComponent, new C091M(new ALambdaS902S0100000_18(infiniQuickSaveComponent, 740)));
            }
        }
        InfiniSaveLocalMobHelper.LIZJ(infiniQuickSaveComponent.getCreationData());
        C756080TeV.LIZJ.LIZ("infini ---> start saveToLocalUseTask");
        String creationId = c679730Qee.LIZIZ.getEditContextModel().getCreationId();
        if (TextUtils.isEmpty(creationId)) {
            infiniQuickSaveComponent.z0(startEditActivityTime, "");
        } else {
            FlowKt.launchIn(FlowKt.m3542catch(FlowKt.onCompletion(FlowKt.onEach(FlowKt.onCompletion(FlowKt.flow(new InfiniQuickSaveComponent$saveToLocalUseTask$1(infiniQuickSaveComponent, c679730Qee, null)), new InfiniQuickSaveComponent$saveToLocalUseTask$2(null)), new InfiniQuickSaveComponent$saveToLocalUseTask$3(null)), new InfiniQuickSaveComponent$saveToLocalUseTask$4(c679730Qee, infiniQuickSaveComponent, creationId, startEditActivityTime, null)), new InfiniQuickSaveComponent$saveToLocalUseTask$5(null)), CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1200000_18(InfiniHandleDataAndMobComponent infiniHandleDataAndMobComponent, C752090TVk c752090TVk, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniHandleDataAndMobComponent;
        this.l1 = c752090TVk;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1200000_18(CreationData creationData, String str, InfiniEditSceneSaveAllPackToVideoTask infiniEditSceneSaveAllPackToVideoTask, int i) {
        super(0);
        this.$t = i;
        this.l1 = creationData;
        this.s0 = str;
        this.l2 = infiniEditSceneSaveAllPackToVideoTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1200000_18(PreviewRenderInfo previewRenderInfo, InfiniRenderInfoComponent infiniRenderInfoComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = previewRenderInfo;
        this.l2 = infiniRenderInfoComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS147S1200000_18(SingleEmitter singleEmitter, SingleEmitter<C429090GlM> singleEmitter2, C426490GhA c426490GhA, String str) {
        super(0);
        this.$t = str;
        this.l1 = singleEmitter;
        this.l2 = singleEmitter2;
        this.s0 = c426490GhA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1200000_18(InfiniQuickSaveComponent infiniQuickSaveComponent, C679730Qee c679730Qee, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniQuickSaveComponent;
        this.l1 = c679730Qee;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S1200000_18(CreationXBizEditComponent creationXBizEditComponent, String str, BaseOperation baseOperation, int i) {
        super(0);
        this.$t = i;
        this.l2 = creationXBizEditComponent;
        this.s0 = str;
        this.l1 = baseOperation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS147S1200000_18(CreationData creationData, CreationData creationData2, List<InfiniPackData> list, String str) {
        super(0);
        this.$t = str;
        this.l1 = creationData;
        this.l2 = creationData2;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS147S1200000_18(String str, String str2, Ref.ObjectRef<String> objectRef, C761100Tmb c761100Tmb) {
        super(0);
        this.$t = c761100Tmb;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = objectRef;
    }
}
