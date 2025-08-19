package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover;

import X.C0LLV;
import X.C0TMB;
import X.C0TXK;
import X.C2268221DjV;
import X.C703410Rbk;
import X.C756160Ted;
import X.C760020Tkr;
import X.InterfaceC760050Tku;
import X.InterfaceC760270TlG;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateInfoGCC;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AlbumAutoFilmCCGModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostThemeCCGModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideEffectMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.TemplateMusicInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.AIImageExpandData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdjustData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditorData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniBeautyData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditStateData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEraseData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackBrushData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSecurityData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniSmartBeautyData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAiCommonData;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAiEnhanceData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPacType;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackFrameMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.creative.InfiniFilterData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS185S1100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent$onAddCameraMedias$1", f = "ImagesPublishCoverComponent.kt", i = {0}, l = {973}, m = "invokeSuspend", n = {"creationData"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class ImagesPublishCoverComponent$onAddCameraMedias$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Intent $data;
    public Object L$0;
    public int label;
    public final /* synthetic */ ImagesPublishCoverComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagesPublishCoverComponent$onAddCameraMedias$1(ImagesPublishCoverComponent imagesPublishCoverComponent, Intent intent, Continuation<? super ImagesPublishCoverComponent$onAddCameraMedias$1> continuation) {
        super(2, continuation);
        this.this$0 = imagesPublishCoverComponent;
        this.$data = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImagesPublishCoverComponent$onAddCameraMedias$1(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CreationData creationDataA1;
        boolean z;
        int iLIZ;
        InfiniResourceMode infiniResourceMode;
        InfiniPackMode infiniPackMode;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                creationDataA1 = (CreationData) this.L$0;
                ResultKt.throwOnFailure(objWithContext);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            creationDataA1 = this.this$0.a1();
            this.this$0.Z0();
            String stringExtra = this.$data.getStringExtra("album_camera_media_path");
            if (this.$data.getIntExtra("album_camera_media_type", InfiniResourceMode.NONE.ordinal()) == InfiniResourceMode.VIDEO.ordinal()) {
                z = true;
            } else {
                z = false;
            }
            C2268221DjV.LIZ().LJIJ();
            CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS185S1100000_9(creationDataA1, stringExtra, 6));
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            ImagesPublishCoverComponent$onAddCameraMedias$1$metaInfo$1 imagesPublishCoverComponent$onAddCameraMedias$1$metaInfo$1 = new ImagesPublishCoverComponent$onAddCameraMedias$1$metaInfo$1(this.this$0, stringExtra, z, null);
            this.L$0 = creationDataA1;
            this.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, imagesPublishCoverComponent$onAddCameraMedias$1$metaInfo$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C756160Ted c756160Ted = (C756160Ted) objWithContext;
        if (c756160Ted == null) {
            return Unit.INSTANCE;
        }
        this.this$0.H = true;
        if (c756160Ted.LJIIL) {
            iLIZ = (int) (C703410Rbk.LIZ() * 1000);
            infiniResourceMode = InfiniResourceMode.IMAGE;
        } else {
            iLIZ = c756160Ted.LJFF;
            infiniResourceMode = InfiniResourceMode.VIDEO;
        }
        if (infiniResourceMode == InfiniResourceMode.VIDEO) {
            infiniPackMode = InfiniPackMode.SINGLE_VIDEO;
        } else {
            infiniPackMode = InfiniPackMode.SINGLE_IMAGE;
        }
        ClipComposer clipComposer = new ClipComposer();
        clipComposer.setFileUri(c756160Ted.LJIILLIIL);
        clipComposer.setFileUrl(c756160Ted.LJIILLIIL);
        clipComposer.setFileAbsolutePath(c756160Ted.LJIILLIIL);
        clipComposer.setType(infiniResourceMode);
        clipComposer.setDuration(iLIZ);
        clipComposer.setEndTime(iLIZ);
        clipComposer.setOriginWidth(c756160Ted.LIZ);
        clipComposer.setOriginHeight(c756160Ted.LIZIZ);
        clipComposer.setOriginMimeType(c756160Ted.LJIILIIL);
        clipComposer.setOriginFileSize(c756160Ted.LIZJ);
        clipComposer.setOriginCodeId(c756160Ted.LJIIIIZZ);
        clipComposer.setOriginFps(c756160Ted.LJII);
        clipComposer.setOriginBitrate(c756160Ted.LJI);
        clipComposer.setOriginRotation(c756160Ted.LIZLLL);
        clipComposer.setHDR(c756160Ted.LJIIJJI);
        PackComposer packComposer = new PackComposer();
        packComposer.setType(infiniPackMode);
        packComposer.addClip(clipComposer);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        InfiniPackData infiniPackData = new InfiniPackData(string, new InfiniClipOriginalData(InfiniResourceMode.NONE, InfiniResourceFrom.NONE, 1.0f, 10000, -1, -1, 0L, null, null, 0, -1, -1, -1, -1, "", false, false, false, -1, "", "", false, null, -1, -1, null, null, -1L, null, null, false, 0L, null, null, null, new ArrayList(), null, false), InfiniPackDataKt.LIZIZ(packComposer), new ArrayList(), null, null, null, new InfiniPackCoverModel(null, false, null, false, -1, "", "", false, new ArrayList(), new ArrayList(), false), null, new ArrayList(), new InfiniFilterData(CollectionsKt__CollectionsKt.emptyList()), new InfiniAdvanceEditEffectData(new ArrayList()), null, new ArrayList(), new InfiniPackSyntheticData(1080, 1920, 1080, 1920, false, 0, 0, 0, null, 0, false, false, -1, new UploadData.Image("", "", 0, 0, -1, null, null), new UploadData.Video("", "", 0, 0, -1, null, new UploadData.Image("", "", 0, 0, -1, null, null), 0, false, 0, 0, 0, 0), null), InfiniResourceMode.NONE, packComposer.getType(), InfiniPackFrameMode.NONE, new InfiniPackStickerData(new ArrayList(), 0, null, new InteractStickerData(new CopyOnWriteArrayList()), new GrootStickerModel(), null, null, new ArrayList(), null), new InfiniAdvanceEditorData(null, null), null, null, new InfiniAdjustData(1.0f, 0.0f, 0.0f, 0), null, new InfiniEditStateData(false, false, false, false, false, false, false, false, false, false, false, false, false, false), null, new InfiniEditEffectData(new EditPageSlideEffectMobModel("", "", "", "", "", "", null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null), "", "", new StickerInfo(), new SlideImageTemplateModel(null, null, null, false, null, null, null, null, null), new SlideGenericTemplateModel(null, null, null, false, false, false, null, null, null, null, null, false, -1, null, null, null, null, null, null, null, null, new MvMobModel(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null), null, null, null, GenericTemplateSubType.Normal, false, null, new TemplateMusicInfo(null, 0.0f), false, null, null, new AigcTemplateInfoGCC(null, null)), new SlideEffectMusicModel(false, false, null, false, 1.0f, null), new EditImageTemplateModel("", null, false, null, null), new AlbumAutoFilmCCGModel(false, "", null, null, false), new GeneralPostThemeCCGModel(false, "general_post", null, null, null), null, null, null, null, false, new DynamicTemplateInfo(null, 0L, -1L, null, false)), new InfiniBeautyData(new ArrayList(), false), null, null, null, null, new InfiniPackSecurityData(null, null, null), new InfiniPackBrushData(-1.0f, -1.0f, 0), new InfiniSmartBeautyData(false, false, null), new AIImageExpandData(0, null, null, null), InfiniPacType.NORMAL, null, null, new InfiniEraseData(false, false, false, false, false, "", "", "", null), new InfiniAiEnhanceData(1, -1.0f, null, null, null, null, null, null), new InfiniAiCommonData(new LinkedList(), new LinkedList(), "", "", 0.0f), null, null, null);
        if (!CreationReviewerExtKt.LLLZ(creationDataA1)) {
            Pair<Integer, Integer> pairLIZIZ = C0LLV.LIZIZ();
            Pair pair = TuplesKt.to(Boxing.boxInt(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getRotatedWidth()), Boxing.boxInt(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getRotatedHeight()));
            infiniPackData.getSyntheticData().setCanvasWidthOnSurface(pairLIZIZ.getFirst().intValue());
            infiniPackData.getSyntheticData().setCanvasHeightOnSurface(RangesKt___RangesKt.coerceAtMost((int) ((((Number) pair.getSecond()).intValue() / ((Number) pair.getFirst()).intValue()) * pairLIZIZ.getFirst().floatValue()), pairLIZIZ.getSecond().intValue()));
            infiniPackData.getSyntheticData().setOriginalWidthOnSurface(((Number) pair.getFirst()).intValue());
            infiniPackData.getSyntheticData().setOriginalHeightOnSurface(((Number) pair.getSecond()).intValue());
            infiniPackData.getSyntheticData().setUseCanvasSize(true);
            infiniPackData.getSyntheticData().setExportSizeType(1);
        }
        C2268221DjV.LIZ().LJJIIJ().LJIL(packComposer, infiniPackData);
        ImagesPublishCoverComponent.s0(this.this$0.w, 1, infiniPackData);
        ArrayList arrayList = new ArrayList(creationDataA1.getEditorData().getPackData());
        arrayList.add(infiniPackData);
        int i2 = 0;
        for (Object obj2 : creationDataA1.getEditorData().getPackData()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InfiniPackData infiniPackData2 = (InfiniPackData) obj2;
            if (InfiniPackDataReviewerExtKt.LJJLIIIJ(infiniPackData2)) {
                arrayList.add(i2, infiniPackData2);
            }
            i2 = i3;
        }
        creationDataA1.getEditorData().syncPackData(arrayList);
        if (this.this$0.H) {
            C2268221DjV.LIZ().LJIIL().LIZ(creationDataA1);
            C0TMB c0tmbP0 = this.this$0.P0();
            if (c0tmbP0 != null) {
                c0tmbP0.fz0();
            }
        }
        HashMap<String, List<String>> map = C0TXK.LIZ;
        C0TXK.LIZIZ(creationDataA1, CollectionsKt__CollectionsKt.mutableListOf(packComposer));
        this.this$0.Q0(creationDataA1);
        InterfaceC760050Tku interfaceC760050TkuD0 = this.this$0.D0();
        if (interfaceC760050TkuD0 != null) {
            interfaceC760050TkuD0.Hl();
        }
        this.this$0.U0();
        ImagesPublishCoverComponent imagesPublishCoverComponent = this.this$0;
        if (imagesPublishCoverComponent.I) {
            ImagesPublishCoverScene imagesPublishCoverSceneN0 = imagesPublishCoverComponent.N0();
            final ImagesPublishCoverComponent imagesPublishCoverComponent2 = this.this$0;
            SceneExtensionsKt.LIZLLL(imagesPublishCoverSceneN0, new Runnable() { // from class: X.0Tki
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0TMB c0tmbP02 = imagesPublishCoverComponent2.P0();
                    if (c0tmbP02 != null) {
                        c0tmbP02.GX0(new C758990TjC(0));
                    }
                }
            }, 50L);
        }
        this.this$0.B0().LIZLLL(this.this$0.F0(), C760020Tkr.LIZ);
        DraftAndPublishApi draftAndPublishApiA0 = this.this$0.A0();
        if (draftAndPublishApiA0 != null) {
            draftAndPublishApiA0.WX0();
        }
        ImagesPublishCoverComponent imagesPublishCoverComponent3 = this.this$0;
        InterfaceC760270TlG interfaceC760270TlG = (InterfaceC760270TlG) imagesPublishCoverComponent3.g.getValue(imagesPublishCoverComponent3, ImagesPublishCoverComponent.f12598J[5]);
        if (interfaceC760270TlG != null) {
            interfaceC760270TlG.u51();
        }
        return Unit.INSTANCE;
    }
}
