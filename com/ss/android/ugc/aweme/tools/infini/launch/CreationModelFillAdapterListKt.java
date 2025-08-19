package com.ss.android.ugc.aweme.tools.infini.launch;

import X.AbstractC701860RYf;
import X.AbstractC701870RYg;
import X.AbstractC701880RYh;
import X.AbstractC702580RaP;
import X.C708890Rka;
import X.InterfaceC418260GLl;
import X.InterfaceC545290LKa;
import android.content.Intent;
import android.text.TextUtils;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editmodel.ImagesSecurityData;
import com.ss.android.ugc.aweme.familiar.EditNextBtnConfig;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.familiar.LayoutVersion;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.familiar.SaveBtnConfig;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasInteractContextV2;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.im.extension.FunctionExtensionKt;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.ActionHook;
import com.ss.android.ugc.aweme.services.social.composer.slabs.NextBtnConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.QuickPublishConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.SaveConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.ToolbarConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.UiConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import com.ss.android.ugc.aweme.shortvideo.edit.EditFrameStageModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniMiniAppModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPerformanceMonitorModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPublishMobData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniScanModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniSecurityData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniThirdPartyShareData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniUiConfigData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.model.POIExtraModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.model.EditScanModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.shortvideo.model.HotSpotModel;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordScene;
import com.ss.android.ugc.aweme.shortvideo.model.TTSAndVCRefIDsModel;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.LiveShareInfoStruct;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.publish.BindAweme;
import com.ss.ugc.aweme.creation.publish.FrameTimeModel;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import com.ss.ugc.aweme.creative.AudioAlgorithmModel;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.CanvasParam;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import com.ss.ugc.aweme.creative.DyLiteParams;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.RecordBeautyModel;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.creative.RecordModel;
import com.ss.ugc.aweme.creative.RecordPropModel;
import com.ss.ugc.aweme.creative.RedPacketModel;
import com.ss.ugc.aweme.creative.ReportModel;
import com.ss.ugc.aweme.creative.ShareContentType;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.ss.ugc.aweme.creative.ShareToStoryType;
import com.ss.ugc.aweme.creative.ShootModel;
import com.ss.ugc.aweme.creative.SmartScanModel;
import com.ss.ugc.aweme.creative.TemplateParams;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.social.SocialData;
import dmt.av.video.SingleImageCoverBitmapData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS23S0000100_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty0;

/* loaded from: classes11.dex */
public final class CreationModelFillAdapterListKt {
    public static final List<InterfaceC545290LKa> LIZ(final CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        final CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$1 creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$1 = new CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$1(creationData);
        final CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$2 creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$2 = new CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$2(creationData);
        final MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$3
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getEditChallengeModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setEditChallengeModel((EditChallengeModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$4
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getPassThroughData();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setPassThroughData((InfiniPassThroughData) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$5
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getRedPacketModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setRedPacketModel((RedPacketModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl4 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$6
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getShootModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setShootModel((InfiniShootModel) obj);
            }
        };
        final CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$7 creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$7 = new CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$7(creationData);
        final MutablePropertyReference0Impl mutablePropertyReference0Impl5 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$8
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getMainBusinessContext();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setMainBusinessContext((MainBusinessContext) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl6 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$9
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((BaseShortVideoContext) this.receiver).nearbyModel;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((BaseShortVideoContext) this.receiver).nearbyModel = (NearbyModel) obj;
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl7 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$10
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getBeautyModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setBeautyModel((BeautyModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl8 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$11
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((BaseShortVideoContext) this.receiver).publishExternalModel;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((BaseShortVideoContext) this.receiver).publishExternalModel = (PublishExternalModel) obj;
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl9 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$12
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getPoiExtraModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setPoiExtraModel((POIExtraModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl10 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$13
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getHotSpotModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setHotSpotModel((HotSpotModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl11 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$14
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getThirdPartyShare();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setThirdPartyShare((InfiniThirdPartyShareData) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl12 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$15
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getDyLiteParams();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setDyLiteParams((DyLiteParams) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl13 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$16
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getMiniAppModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setMiniAppModel((InfiniMiniAppModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl14 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$17
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getCommentVideoModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setCommentVideoModel((CommentVideoModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl15 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$18
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getCreation();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setCreation((Creation) obj);
            }
        };
        final EditReportModel editReportModel = creationData.getEditReportModel();
        final MutablePropertyReference0Impl mutablePropertyReference0Impl16 = new MutablePropertyReference0Impl(editReportModel) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$19
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((ReportModel) this.receiver).getCreationModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((ReportModel) this.receiver).setCreationModel((CreationModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl17 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$20
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getUiConfigData();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setUiConfigData((InfiniUiConfigData) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl18 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$21
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getScanModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setScanModel((InfiniScanModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl19 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$22
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getPublishMobData();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setPublishMobData((InfiniPublishMobData) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl20 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$23
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getShareToStoryModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setShareToStoryModel((ShareToStoryModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl21 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$24
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getCreation();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setCreation((Creation) obj);
            }
        };
        final CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$25 creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$25 = new CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$25(new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$26
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getLiveModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setLiveModel((LiveModel) obj);
            }
        });
        final CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$27 creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$27 = new CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$27(creationData);
        final CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$28 creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$28 = new CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$28(creationData);
        final CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$29 creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$29 = new CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$29(creationData);
        final CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$30 creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$30 = new CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$30(creationData);
        final CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$31 creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$31 = new CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$31(creationData);
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new AbstractC702580RaP<EditReportModel>(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$1) { // from class: X.0Raa
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((FunctionReferenceImpl) creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$1);
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$1, "creationPropertySetter");
            }

            @Override // X.AbstractC702580RaP
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                EditReportModel editReportModel2;
                HashMap<String, String> params;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                if (intent != null) {
                    editReportModel2 = C702680RaZ.LJ(intent);
                    C702680RaZ.LIZ(intent, editReportModel2);
                } else {
                    editReportModel2 = new EditReportModel();
                }
                if (intent != null) {
                    String stringExtra = intent.getStringExtra("content_type");
                    if (stringExtra != null) {
                        editReportModel2.setContentType(stringExtra);
                    }
                    String stringExtra2 = intent.getStringExtra("shoot_way");
                    if (stringExtra2 != null) {
                        editReportModel2.setShootWay(stringExtra2);
                    }
                    String stringExtra3 = intent.getStringExtra("enter_from");
                    if (stringExtra3 != null) {
                        editReportModel2.setEnterFrom(stringExtra3);
                    }
                    String stringExtra4 = intent.getStringExtra("content_source");
                    if (stringExtra4 != null) {
                        editReportModel2.setContentSource(stringExtra4);
                    }
                    String stringExtra5 = intent.getStringExtra("shoot_enter_from");
                    if (stringExtra5 != null) {
                        editReportModel2.setShootEnterFrom(stringExtra5);
                    }
                    String stringExtra6 = intent.getStringExtra("content_type");
                    if (stringExtra6 != null) {
                        editReportModel2.setContentType(stringExtra6);
                    }
                    String stringExtra7 = intent.getStringExtra("shoot_enter_method");
                    if (stringExtra7 != null) {
                        editReportModel2.setEnterMethod(stringExtra7);
                    }
                    Serializable serializableExtra = intent.getSerializableExtra("pass_through_mob_params");
                    if (serializableExtra != null) {
                        if (TypeIntrinsics.isMutableMap(serializableExtra)) {
                            for (Map.Entry entry : ((Map) serializableExtra).entrySet()) {
                                Object key = entry.getKey();
                                Object value = entry.getValue();
                                if (key != null && value != null) {
                                    editReportModel2.getPassthoughMobParams().put(String.valueOf(key), String.valueOf(value));
                                }
                            }
                        } else {
                            Log.INSTANCE.d(FunctionExtensionKt.getTAG(this), "transform PASS_THROUGH_MOB_PARAMS failed.");
                        }
                    }
                    String stringExtra8 = intent.getStringExtra("flash_mob_title_from");
                    if (stringExtra8 != null) {
                        editReportModel2.setFlashMobTitleFrom(stringExtra8);
                        InteractStickerStruct flashMobStruct = editReportModel2.getFlashMobStruct();
                        if (flashMobStruct != null && (params = flashMobStruct.getParams()) != null) {
                            params.put("flash_mob_title_from", stringExtra8);
                        }
                    }
                }
                return editReportModel2;
            }
        }, new AbstractC702580RaP<EditContextModel>(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$2) { // from class: X.0RaO
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((FunctionReferenceImpl) creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$2);
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$2, "creationPropertySetter");
            }

            @Override // X.AbstractC702580RaP
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                EditContextModel editContextModel;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                EditContextModel editContextModel2 = new EditContextModel();
                if (intent != null) {
                    Serializable serializableExtra = intent.getSerializableExtra("EXTRA_EDIT_CONTEXT_MODEL");
                    if ((serializableExtra instanceof EditContextModel) && (editContextModel = (EditContextModel) serializableExtra) != null) {
                        editContextModel2 = editContextModel;
                    }
                    if (intent.hasExtra("creation_id")) {
                        editContextModel2.setCreationId(intent.getStringExtra("creation_id"));
                    }
                    if (intent.hasExtra("edit_page_button_style")) {
                        editContextModel2.setEditPageBottomButtonStyle(intent.getIntExtra("edit_page_button_style", 0));
                    }
                    if (intent.hasExtra("open_edit_thumbnail")) {
                        editContextModel2.setEditingThumbnailOpen(intent.getBooleanExtra("open_edit_thumbnail", false));
                    }
                    if (intent.hasExtra("disable_add_thumbnail")) {
                        editContextModel2.setDisableAddThumbnail(Boolean.valueOf(intent.getBooleanExtra("disable_add_thumbnail", false)));
                    }
                    if (intent.hasExtra("shoot_mode")) {
                        editContextModel2.setShootMode(intent.getIntExtra("shoot_mode", editContextModel2.getShootMode()));
                    }
                    editContextModel2.setCurrentZoomValue(Float.valueOf(intent.getFloatExtra("extra_current_zoom_value", -1.0f)));
                    if (intent.getStringExtra("key_share_from_key") != null) {
                        editContextModel2.setNeedShowChooseMusicScene(Boolean.valueOf(intent.getBooleanExtra("key_show_music_choose_scene", false)));
                    }
                    if ("music_share".equals(intent.getStringExtra("key_share_from_key"))) {
                        editContextModel2.setNeedShowChooseMusicScene(Boolean.TRUE);
                    }
                }
                return editContextModel2;
            }
        }, new AbstractC701880RYh<EditChallengeModel>(mutablePropertyReference0Impl) { // from class: X.0RYC
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                EditChallengeModel editChallengeModel = new EditChallengeModel();
                if (intent != null) {
                    C0RYN.LIZIZ(null, intent, editChallengeModel);
                }
                return editChallengeModel;
            }
        }, new AbstractC701880RYh<InfiniPassThroughData>(mutablePropertyReference0Impl2) { // from class: X.0RY0
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl2);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl2, "creationPropertySetter");
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00f6  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00f9  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00fc  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00ff  */
            @Override // X.AbstractC701880RYh
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZIZ(android.content.Intent r43, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r44) {
                /*
                    Method dump skipped, instructions count: 296
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0RY0.LIZIZ(android.content.Intent, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer):java.lang.Object");
            }
        }, new AbstractC701880RYh<RedPacketModel>(mutablePropertyReference0Impl3) { // from class: X.0TNi
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl3);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl3, "creationPropertySetter");
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                RedPacketModel redPacketModel = new RedPacketModel(null, null);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                return redPacketModel;
            }
        }, new AbstractC701880RYh<InfiniShootModel>(mutablePropertyReference0Impl4) { // from class: X.0TNN
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl4);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl4, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                String stringExtra;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                InfiniShootModel infiniShootModel = new InfiniShootModel(new ShootModel(new ArrayList(), null, 0, null, null, new ArrayList(), null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null), "", new ExtraMentionUserModel(), null, null, 0, null, false, false, null, null, false, null, 0, 0, -1.0f, null, false, null, 0, false, null, null, null, null, null);
                boolean booleanExtra = false;
                if (intent != null) {
                    booleanExtra = intent.getBooleanExtra("extra_is_simple_shoot_mode", false);
                }
                infiniShootModel.setSimpleShootMode(booleanExtra);
                String str = "";
                if (intent == null || (stringExtra = intent.getStringExtra("shoot_previous_page")) == null) {
                    stringExtra = "";
                }
                infiniShootModel.setShootPreviousPage(stringExtra);
                if (intent != null && intent.hasExtra("extra_mention_uid") && intent.hasExtra("extra_mention_user_name")) {
                    ExtraMentionUserModel mentionUserModel = infiniShootModel.getMentionUserModel();
                    if (mentionUserModel == null) {
                        mentionUserModel = new ExtraMentionUserModel();
                    }
                    String stringExtra2 = intent.getStringExtra("extra_mention_uid");
                    if (stringExtra2 == null) {
                        stringExtra2 = "";
                    }
                    String stringExtra3 = intent.getStringExtra("extra_mention_user_name");
                    if (stringExtra3 != null) {
                        str = stringExtra3;
                    }
                    mentionUserModel.addMentionUser(stringExtra2, str);
                    infiniShootModel.setMentionUserModel(mentionUserModel);
                }
                return infiniShootModel;
            }
        }, new InterfaceC545290LKa(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$7, mutablePropertyReference0Impl5) { // from class: X.0TNb
            public final KFunction<Unit> LIZ;
            public final KMutableProperty0<MainBusinessContext> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$7, "mainBusinessDataSetter");
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl5, "mainBusinessContextSetter");
                this.LIZ = creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$7;
                this.LIZIZ = mutablePropertyReference0Impl5;
            }

            @Override // X.InterfaceC545290LKa
            public final void LIZ(Intent intent, InfiniComposer infiniComposer) {
                Boolean boolValueOf;
                Boolean boolValueOf2;
                Boolean boolValueOf3;
                Serializable serializableExtra;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Serializable serializableExtra2 = null;
                if (intent != null) {
                    boolValueOf = Boolean.valueOf(intent.hasExtra("extra_share_context"));
                } else {
                    boolValueOf = null;
                }
                if (C759160TjT.LIZLLL(boolValueOf)) {
                    if (intent != null) {
                        serializableExtra = intent.getSerializableExtra("extra_share_context");
                    } else {
                        serializableExtra = null;
                    }
                    ShareContext shareContext = (ShareContext) serializableExtra;
                    if (shareContext != null) {
                        MainBusinessContext mainBusinessContext = new MainBusinessContext();
                        mainBusinessContext.setShareContext(shareContext);
                        this.LIZIZ.set(mainBusinessContext);
                    }
                }
                if (intent != null) {
                    boolValueOf2 = Boolean.valueOf(intent.hasExtra("extra_interact_area"));
                } else {
                    boolValueOf2 = null;
                }
                if (C759160TjT.LIZLLL(boolValueOf2)) {
                    if (intent != null) {
                        boolValueOf3 = Boolean.valueOf(intent.getBooleanExtra("extra_interact_area_silent_publish", false));
                    } else {
                        boolValueOf3 = null;
                    }
                    if (C759160TjT.LIZLLL(boolValueOf3)) {
                        MainBusinessContext mainBusinessContext2 = this.LIZIZ.get();
                        InteractTrackPage interactTrackPage = InteractTrackPage.TRACK_PAGE_EDIT;
                        List listLIZLLL = C0TMS.LIZLLL(mainBusinessContext2, interactTrackPage);
                        if (listLIZLLL == null) {
                            listLIZLLL = new ArrayList();
                        }
                        if (intent != null) {
                            serializableExtra2 = intent.getSerializableExtra("extra_interact_area");
                        }
                        List listEmptyList = (List) serializableExtra2;
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        listLIZLLL.addAll(listEmptyList);
                        ((Function1) this.LIZ).invoke(C0TMS.LJIJI(this.LIZIZ.get(), listLIZLLL, interactTrackPage));
                    }
                }
            }
        }, new AbstractC701880RYh<NearbyModel>(mutablePropertyReference0Impl6) { // from class: X.0TNW
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl6);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl6, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                return new NearbyModel(null, null, null, null, null, null, false, null, null, new LinkedHashMap(), null, null);
            }
        }, new AbstractC701880RYh<BeautyModel>(mutablePropertyReference0Impl7) { // from class: X.0RY9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl7);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl7, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                return new BeautyModel(null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, new ArrayList(), 0, 0, -1, new ArrayList(), null);
            }
        }, new AbstractC701880RYh<PublishExternalModel>(mutablePropertyReference0Impl8) { // from class: X.0TNX
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl8);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl8, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                return new PublishExternalModel(null, null, null, null, null, null, null, 0, null, null, false, null, null, null, 0, 0, null, null, null, false, false, null);
            }
        }, new AbstractC701880RYh<POIExtraModel>(mutablePropertyReference0Impl9) { // from class: X.0TNY
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl9);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl9, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                return new POIExtraModel(null, null, null, null, null);
            }
        }, new AbstractC701880RYh<HotSpotModel>(mutablePropertyReference0Impl10) { // from class: X.0TNV
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl10);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl10, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                return new HotSpotModel();
            }
        }, new AbstractC701880RYh<InfiniThirdPartyShareData>(mutablePropertyReference0Impl11) { // from class: X.0TNP
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl11);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl11, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                InfiniThirdPartyShareData infiniThirdPartyShareData = new InfiniThirdPartyShareData(false, null, null, null);
                Serializable serializableExtra = null;
                if (intent != null) {
                    boolValueOf = Boolean.valueOf(intent.hasExtra("extra_share_context"));
                } else {
                    boolValueOf = null;
                }
                if (C759160TjT.LIZLLL(boolValueOf)) {
                    if (intent != null) {
                        serializableExtra = intent.getSerializableExtra("extra_share_context");
                    }
                    ShareContext shareContext = (ShareContext) serializableExtra;
                    if (shareContext != null) {
                        if (shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_PUBLISH) {
                            infiniThirdPartyShareData.setFromShareLink(true);
                        }
                        infiniThirdPartyShareData.setShareLinkAppName(shareContext.mAppName);
                        infiniThirdPartyShareData.setShareContext(shareContext);
                    }
                }
                return infiniThirdPartyShareData;
            }
        }, new AbstractC701880RYh<DyLiteParams>(mutablePropertyReference0Impl12) { // from class: X.0RY8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl12);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl12, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = null;
                }
                return callScope.getCallResult().value;
            }
        }, new AbstractC701880RYh<InfiniMiniAppModel>(mutablePropertyReference0Impl13) { // from class: X.0TNT
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl13);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl13, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                return new InfiniMiniAppModel(null, null, 0, null);
            }
        }, new AbstractC701880RYh<CommentVideoModel>(mutablePropertyReference0Impl14) { // from class: X.0RYk
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl14);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl14, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                return null;
            }
        }, new AbstractC701880RYh<Creation>(mutablePropertyReference0Impl15) { // from class: X.0Rj5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl15);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl15, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                if (intent != null && intent.hasExtra("creation")) {
                    Serializable serializableExtra = intent.getSerializableExtra("creation");
                    Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.composer.common.Creation");
                    return serializableExtra;
                }
                return null;
            }
        }, new AbstractC701880RYh<CreationModel>(mutablePropertyReference0Impl16) { // from class: X.0Rj4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl16);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl16, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                if (intent != null && intent.hasExtra("creation")) {
                    Serializable serializableExtra = intent.getSerializableExtra("creation");
                    Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.composer.common.Creation");
                    return C0RE4.LJJIIZ((Creation) serializableExtra);
                }
                return null;
            }
        }, new AbstractC701880RYh<InfiniUiConfigData>(mutablePropertyReference0Impl17) { // from class: X.1IUP
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl17);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl17, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                VideoComposer oldEditor;
                UiConfig uiConfig;
                Integer visibility;
                String text;
                Integer visibility2;
                Integer visibility3;
                String text2;
                ArrayList<Integer> disableList;
                ActionHook actionHook;
                Function2<Object, Object, Unit> hook;
                ActionHook actionHook2;
                Function2<Object, Object, Unit> hook2;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                ArrayList<String> allowList = null;
                EditUiConfig uiConfig2 = null;
                InfiniUiConfigData infiniUiConfigData = new InfiniUiConfigData(null);
                if (intent != null) {
                    if (intent.hasExtra("creation")) {
                        Serializable serializableExtra = intent.getSerializableExtra("creation");
                        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.composer.common.Creation");
                        Creation creation = (Creation) serializableExtra;
                        if (creation.getEditor() != null) {
                            EditComposerCompat editor = creation.getEditor();
                            if (editor != null) {
                                uiConfig2 = editor.getUiConfig();
                            }
                            C1IUR.LIZ(infiniUiConfigData, uiConfig2);
                        } else if (creation.getOldEditor() != null && (oldEditor = creation.getOldEditor()) != null && (uiConfig = oldEditor.getUiConfig()) != null) {
                            EditNextBtnConfig editNextBtnConfig = new EditNextBtnConfig();
                            NextBtnConfig nextBtnConfig = uiConfig.getNextBtnConfig();
                            if (nextBtnConfig != null) {
                                visibility = nextBtnConfig.getVisibility();
                            } else {
                                visibility = null;
                            }
                            editNextBtnConfig.setVisibility(visibility);
                            NextBtnConfig nextBtnConfig2 = uiConfig.getNextBtnConfig();
                            if (nextBtnConfig2 != null) {
                                text = nextBtnConfig2.getText();
                            } else {
                                text = null;
                            }
                            editNextBtnConfig.setText(text);
                            NextBtnConfig nextBtnConfig3 = uiConfig.getNextBtnConfig();
                            if (nextBtnConfig3 != null && (actionHook2 = nextBtnConfig3.getActionHook()) != null && (hook2 = actionHook2.getHook()) != null) {
                                editNextBtnConfig.actionHook(hook2);
                            }
                            infiniUiConfigData.setNextBtnConfig(editNextBtnConfig);
                            SaveBtnConfig saveBtnConfig = new SaveBtnConfig();
                            SaveConfig saveConfig = uiConfig.getSaveConfig();
                            if (saveConfig != null) {
                                visibility2 = saveConfig.getVisibility();
                            } else {
                                visibility2 = null;
                            }
                            saveBtnConfig.setVisibility(visibility2);
                            infiniUiConfigData.setSaveBtnConfig(saveBtnConfig);
                            QuickPublishBtnConfig quickPublishBtnConfig = new QuickPublishBtnConfig();
                            QuickPublishConfig quickPublishConfig = uiConfig.getQuickPublishConfig();
                            if (quickPublishConfig != null) {
                                visibility3 = quickPublishConfig.getVisibility();
                            } else {
                                visibility3 = null;
                            }
                            quickPublishBtnConfig.setVisibility(visibility3);
                            QuickPublishConfig quickPublishConfig2 = uiConfig.getQuickPublishConfig();
                            if (quickPublishConfig2 != null) {
                                text2 = quickPublishConfig2.getText();
                            } else {
                                text2 = null;
                            }
                            quickPublishBtnConfig.setText(text2);
                            QuickPublishConfig quickPublishConfig3 = uiConfig.getQuickPublishConfig();
                            if (quickPublishConfig3 != null && (actionHook = quickPublishConfig3.getActionHook()) != null && (hook = actionHook.getHook()) != null) {
                                quickPublishBtnConfig.actionHook(hook);
                            }
                            infiniUiConfigData.setQuickPublishBtnConfig(quickPublishBtnConfig);
                            infiniUiConfigData.setDropDraftOnExit(uiConfig.getDropDraftOnExit());
                            infiniUiConfigData.setEnableMusicSelection(uiConfig.getEnableMusicSelection());
                            ToolbarConfig toolbarConfig = uiConfig.getToolbarConfig();
                            if (toolbarConfig != null && (disableList = toolbarConfig.getDisableList()) != null) {
                                infiniUiConfigData.setDisableToolbarList(disableList);
                            }
                            ToolbarConfig toolbarConfig2 = uiConfig.getToolbarConfig();
                            if (toolbarConfig2 != null) {
                                allowList = toolbarConfig2.getAllowList();
                            }
                            infiniUiConfigData.setAllowList(allowList);
                        }
                    }
                    if (intent.hasExtra("extra_ui_config")) {
                        Serializable serializableExtra2 = intent.getSerializableExtra("extra_ui_config");
                        Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.EditUiConfig");
                        C1IUR.LIZ(infiniUiConfigData, (EditUiConfig) serializableExtra2);
                    }
                }
                return infiniUiConfigData;
            }
        }, new AbstractC701880RYh<InfiniScanModel>(mutablePropertyReference0Impl18) { // from class: X.0TON
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl18);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl18, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                SmartScanModel smartScanModel = new SmartScanModel(false);
                if (intent != null && intent.hasExtra("smart_scan_camera_recognition")) {
                    smartScanModel.setSmartScan(intent.getBooleanExtra("smart_scan_camera_recognition", false));
                }
                EditScanModel editScanModel = new EditScanModel();
                if (intent != null) {
                    if (intent.hasExtra("scan_reality_id")) {
                        editScanModel.setScanId(intent.getStringExtra("scan_reality_id"));
                    }
                    if (intent.hasExtra("scan_picture_tos_id")) {
                        editScanModel.setSrcImageTosId(intent.getStringExtra("scan_picture_tos_id"));
                    }
                    if (intent.hasExtra("scan_reality_crops")) {
                        editScanModel.setScanCrops(intent.getParcelableArrayListExtra("scan_reality_crops"));
                    }
                }
                return new InfiniScanModel(smartScanModel, null, editScanModel);
            }
        }, new AbstractC701880RYh<InfiniPublishMobData>(mutablePropertyReference0Impl19) { // from class: X.0TNR
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl19);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl19, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Map<String, String> map;
                Object objFromJson;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                InfiniPublishMobData infiniPublishMobData = new InfiniPublishMobData(0, false, false, false, false, 0, false, false, new UploadSpeedInfo(-6L, "", -6L, -6L, -1), null, false, 0, false, null, null, null);
                if (intent != null) {
                    try {
                        objFromJson = CreativeNetworkFactory.LIZLLL().fromJson(intent.getStringExtra("publish_track_json"), Map.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.lau.ada.com13.inf85", "ccrepro1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (TypeIntrinsics.isMutableMap(objFromJson)) {
                        map = (Map) objFromJson;
                    } else {
                        map = null;
                    }
                    infiniPublishMobData.setPublishTrackJson(map);
                }
                return infiniPublishMobData;
            }
        }, new AbstractC701880RYh<ShareToStoryModel>(mutablePropertyReference0Impl20) { // from class: X.0TTf
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl20);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl20, "creationPropertySetter");
            }

            @Override // X.AbstractC701880RYh
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Serializable serializableExtra;
                String stringExtra;
                Integer numValueOf;
                Integer numValueOf2;
                Boolean boolValueOf;
                VideoShareInfoStruct videoShareInfo;
                LayoutVersion layoutVersion;
                LayoutVersion layoutVersion2;
                LayoutVersion layoutVersion3;
                String customLayout;
                String canvasNewStyleArray;
                String canvasNewStyleNick;
                String canvasNewStyleTitle;
                ShareContentType shareContentType;
                String str;
                HashMap map;
                CanvasInteractContextV2 interactContextV2;
                VideoShareInfoStruct videoShareInfo2;
                CanvasFilterParam canvasFilterParam;
                String customLayout2;
                CanvasInteractContextV2 interactContextV22;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                String str2 = null;
                if (intent != null) {
                    serializableExtra = intent.getSerializableExtra("extra_photo_canvas_data");
                    stringExtra = intent.getStringExtra("content_type");
                } else {
                    serializableExtra = null;
                    stringExtra = null;
                }
                if (!(serializableExtra instanceof CanvasVideoData) || !Intrinsics.areEqual(stringExtra, "share")) {
                    return null;
                }
                ShareToStoryModel shareToStoryModel = new ShareToStoryModel(ShareToStoryType.NONE, ShareContentType.VIDEO, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                CanvasVideoData canvasVideoData = (CanvasVideoData) serializableExtra;
                CanvasExtra extra = canvasVideoData.getExtra();
                if (extra != null) {
                    numValueOf = Integer.valueOf(extra.getWidth());
                } else {
                    numValueOf = null;
                }
                shareToStoryModel.setOriginWidth(numValueOf);
                CanvasExtra extra2 = canvasVideoData.getExtra();
                if (extra2 != null) {
                    numValueOf2 = Integer.valueOf(extra2.getHeight());
                } else {
                    numValueOf2 = null;
                }
                shareToStoryModel.setOriginHeight(numValueOf2);
                CanvasExtra extra3 = canvasVideoData.getExtra();
                if (extra3 != null) {
                    boolValueOf = Boolean.valueOf(extra3.getEnableInteract());
                } else {
                    boolValueOf = Boolean.FALSE;
                }
                shareToStoryModel.setEnableInteract(boolValueOf);
                CanvasExtra extra4 = canvasVideoData.getExtra();
                if (extra4 != null && (interactContextV22 = extra4.getInteractContextV2()) != null) {
                    videoShareInfo = interactContextV22.getVideoShareInfo();
                } else {
                    videoShareInfo = null;
                }
                shareToStoryModel.setVideoShareInfoStruct(videoShareInfo);
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InfiniComposerShareToStoryModelFillAdapter.  layoutVersion = ");
                CanvasExtra extra5 = canvasVideoData.getExtra();
                if (extra5 != null) {
                    layoutVersion = extra5.getLayoutVersion();
                } else {
                    layoutVersion = null;
                }
                sb.append(layoutVersion);
                C1G59.LJIILJJIL(c1776250wDM, "ShareStoryDynamicLayout", StringBuilderCache.release(sb));
                CanvasExtra extra6 = canvasVideoData.getExtra();
                if (extra6 != null) {
                    layoutVersion2 = extra6.getLayoutVersion();
                } else {
                    layoutVersion2 = null;
                }
                if (layoutVersion2 == LayoutVersion.CUSTOM_LAYOUT) {
                    CanvasExtra extra7 = canvasVideoData.getExtra();
                    if (extra7 != null) {
                        customLayout2 = extra7.getCustomLayout();
                    } else {
                        customLayout2 = null;
                    }
                    shareToStoryModel.setCustomLayout(customLayout2);
                } else {
                    CanvasExtra extra8 = canvasVideoData.getExtra();
                    if (extra8 != null) {
                        layoutVersion3 = extra8.getLayoutVersion();
                    } else {
                        layoutVersion3 = null;
                    }
                    if (layoutVersion3 == LayoutVersion.DYNAMIC_LAYOUT) {
                        CanvasExtra extra9 = canvasVideoData.getExtra();
                        if (extra9 != null) {
                            customLayout = extra9.getCustomLayout();
                        } else {
                            customLayout = null;
                        }
                        shareToStoryModel.setDynamicLayout(customLayout);
                    }
                }
                List<CanvasFilterParam> transformInfo = canvasVideoData.getTransformInfo();
                if (transformInfo != null && (canvasFilterParam = (CanvasFilterParam) CollectionsKt___CollectionsKt.firstOrNull((List) transformInfo)) != null) {
                    shareToStoryModel.setAnimPath(canvasFilterParam.getAnimPath());
                    shareToStoryModel.setEffectId(canvasFilterParam.getEffectId());
                    shareToStoryModel.setAnimationJson(canvasFilterParam.getAnimJsonParam());
                    shareToStoryModel.setAnimStartTime(Integer.valueOf(canvasFilterParam.getAnimStartTime()));
                    shareToStoryModel.setAnimEndTime(Integer.valueOf(canvasFilterParam.getAnimEndTime()));
                    shareToStoryModel.setCanvasParam(new CanvasParam(Float.valueOf(canvasFilterParam.getScaleFactor()), Float.valueOf(canvasFilterParam.getTransX()), Float.valueOf(canvasFilterParam.getTransY()), Float.valueOf(canvasFilterParam.getDegree())));
                }
                CanvasExtra extra10 = canvasVideoData.getExtra();
                if (extra10 != null) {
                    canvasNewStyleArray = extra10.getCanvasNewStyleArray();
                } else {
                    canvasNewStyleArray = null;
                }
                shareToStoryModel.setCanvasNewStyleArray(canvasNewStyleArray);
                CanvasExtra extra11 = canvasVideoData.getExtra();
                if (extra11 != null) {
                    canvasNewStyleNick = extra11.getCanvasNewStyleNick();
                } else {
                    canvasNewStyleNick = null;
                }
                shareToStoryModel.setTitle1(canvasNewStyleNick);
                CanvasExtra extra12 = canvasVideoData.getExtra();
                if (extra12 != null) {
                    canvasNewStyleTitle = extra12.getCanvasNewStyleTitle();
                } else {
                    canvasNewStyleTitle = null;
                }
                shareToStoryModel.setTitle2(canvasNewStyleTitle);
                CanvasExtra extra13 = canvasVideoData.getExtra();
                if (extra13 != null && extra13.getSocialExpressType() == 11) {
                    shareContentType = ShareContentType.IMAGE;
                } else {
                    shareContentType = ShareContentType.VIDEO;
                }
                shareToStoryModel.setShareContentType(shareContentType);
                try {
                    CanvasExtra extra14 = ((CanvasVideoData) serializableExtra).getExtra();
                    if (extra14 != null && (interactContextV2 = extra14.getInteractContextV2()) != null && (videoShareInfo2 = interactContextV2.getVideoShareInfo()) != null) {
                        str = videoShareInfo2.extra;
                    } else {
                        str = null;
                    }
                    Object objFromJson = GsonUtil.fromJson(str, (Class<Object>) HashMap.class);
                    if ((objFromJson instanceof HashMap) && (map = (HashMap) objFromJson) != null) {
                        str2 = (String) map.get("open_platform_client_key");
                    }
                    shareToStoryModel.setOpenPlatformKey(str2);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.lau.ada.com13.inf86", "ccrepro1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (intent != null) {
                    String stringExtra2 = intent.getStringExtra("key_remote_video_scene");
                    if (stringExtra2 != null) {
                        shareToStoryModel.setRemoteVideoScene(stringExtra2);
                    }
                    shareToStoryModel.setOwnVideo(Boolean.valueOf(intent.getBooleanExtra("is_own_video", false)));
                    String stringExtra3 = intent.getStringExtra("key_origin_video_resource_id");
                    if (stringExtra3 != null) {
                        shareToStoryModel.setOriginVideoResourceId(stringExtra3);
                    }
                    String stringExtra4 = intent.getStringExtra("key_remote_video_scene");
                    if (stringExtra4 != null) {
                        shareToStoryModel.setRemoteVideoScene(stringExtra4);
                    }
                    String stringExtra5 = intent.getStringExtra("key_share_music_id");
                    if (stringExtra5 != null) {
                        shareToStoryModel.setShareMusicId(stringExtra5);
                    }
                    String stringExtra6 = intent.getStringExtra("key_share_from_key");
                    if (stringExtra6 != null) {
                        if (Intrinsics.areEqual(stringExtra6, ProfileManager.VERSION)) {
                            shareToStoryModel.setShareType(ShareToStoryType.FEED_SHARE);
                        } else if (Intrinsics.areEqual(stringExtra6, "music_share")) {
                            shareToStoryModel.setShareType(ShareToStoryType.MUSIC_SHARE);
                        } else {
                            shareToStoryModel.setShareType(ShareToStoryType.OTHER_SHARE);
                        }
                    }
                    shareToStoryModel.setQuickShareToEditPage(Boolean.valueOf(intent.getBooleanExtra("key_is_quick_share_to_story_to_edit_page", false)));
                    shareToStoryModel.setQuickShareToStoryPublish(Boolean.valueOf(intent.getBooleanExtra("key_is_quick_share_to_story_publish", false)));
                    String stringExtra7 = intent.getStringExtra("key_first_quick_share_to_story_creation_id");
                    if (stringExtra7 != null) {
                        shareToStoryModel.setPreCreationId(stringExtra7);
                    }
                    String stringExtra8 = intent.getStringExtra("key_api_download_url");
                    if (stringExtra8 != null) {
                        shareToStoryModel.setApiDownloadUrl(stringExtra8);
                    }
                }
                if (intent.hasExtra("key_is_quick_share_video")) {
                    shareToStoryModel.setShareOriginVideo(Boolean.valueOf(intent.getBooleanExtra("key_is_quick_share_video", false)));
                }
                String stringExtra9 = intent.getStringExtra("key_repost_bg_start_color");
                if (stringExtra9 != null) {
                    shareToStoryModel.setBgStartColor(stringExtra9);
                }
                String stringExtra10 = intent.getStringExtra("key_repost_bg_end_color");
                if (stringExtra10 != null) {
                    shareToStoryModel.setBgEndColor(stringExtra10);
                }
                String stringExtra11 = intent.getStringExtra("key_quick_share_origin_aweme_id");
                if (stringExtra11 != null) {
                    shareToStoryModel.setOriginAwemeId(stringExtra11);
                }
                return shareToStoryModel;
            }
        }, new InterfaceC545290LKa(mutablePropertyReference0Impl21) { // from class: X.0TQ6
            public final KMutableProperty0<Creation> LIZ;

            {
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl21, "creationGetter");
                this.LIZ = mutablePropertyReference0Impl21;
            }

            @Override // X.InterfaceC545290LKa
            public final void LIZ(Intent intent, InfiniComposer infiniComposer) {
                PublishComposer publish;
                BindAweme bindAweme;
                List<FrameTimeModel> timeModels;
                Creation creation;
                PublishComposer publish2;
                BindAweme bindAweme2;
                Object next;
                Long timeInVideo;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Creation creation2 = this.LIZ.get();
                if (creation2 != null && (publish = creation2.getPublish()) != null && (bindAweme = publish.getBindAweme()) != null && (timeModels = bindAweme.getTimeModels()) != null && (creation = this.LIZ.get()) != null && (publish2 = creation.getPublish()) != null && (bindAweme2 = publish2.getBindAweme()) != null && bindAweme2.getVideoUrl() != null) {
                    List<PackComposer> packs = infiniComposer.getPacks();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packs, 10));
                    int i = 0;
                    for (Object obj : packs) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        PackComposer packComposer = (PackComposer) obj;
                        Iterator<T> it = timeModels.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                Integer index = ((FrameTimeModel) next).getIndex();
                                if (index != null && index.intValue() == i) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        FrameTimeModel frameTimeModel = (FrameTimeModel) next;
                        if (frameTimeModel != null && (timeInVideo = frameTimeModel.getTimeInVideo()) != null) {
                            packComposer.videoTransNoteComposer(new ALambdaS23S0000100_18(timeInVideo.longValue(), 3));
                        }
                        arrayList.add(Unit.INSTANCE);
                        i = i2;
                    }
                }
            }
        }, new AbstractC702580RaP<LiveModel>(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$25, creationData) { // from class: X.0TNq
            public final CreationData LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((FunctionReferenceImpl) creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$25);
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$25, "creationPropertySetter");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZIZ = creationData;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
            @Override // X.AbstractC702580RaP
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZIZ(android.content.Intent r5, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r6) {
                /*
                    r4 = this;
                    java.lang.String r0 = "infiniComposer"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r2 = "live_publish_model"
                    if (r5 == 0) goto L52
                    boolean r1 = r5.hasExtra(r2)
                    r0 = 1
                    if (r1 != r0) goto L52
                    java.io.Serializable r3 = r5.getSerializableExtra(r2)
                    boolean r0 = r3 instanceof com.ss.ugc.aweme.live.LiveModel
                    if (r0 == 0) goto L52
                    com.ss.ugc.aweme.live.LiveModel r3 = (com.ss.ugc.aweme.live.LiveModel) r3
                L1a:
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LIZIZ
                    r0.setLiveModel(r3)
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LIZIZ
                    X.C750090TNs.LIZ(r0)
                    if (r3 == 0) goto L51
                    java.lang.String r0 = r3.getPublicMissionParam()
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto L51
                    java.lang.String r2 = r3.getPublicMissionParam()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LIZIZ
                    com.ss.ugc.aweme.creative.PublishModel r1 = r0.getPublishModel()
                    java.lang.String r0 = "getPublishModel(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    X.C757470Tgk.LIZJ(r2, r1)
                    java.lang.String r1 = r3.getPublicMissionParam()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LIZIZ
                    X.C757470Tgk.LIZ(r0, r1)
                L51:
                    return r3
                L52:
                    r3 = 0
                    goto L1a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C750070TNq.LIZIZ(android.content.Intent, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer):java.lang.Object");
            }
        }, new AbstractC702580RaP<SocialData>(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$27) { // from class: X.0TNh
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((FunctionReferenceImpl) creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$27);
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$27, "creationPropertySetter");
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0037 A[PHI: r2
              0x0037: PHI (r2v2 com.ss.ugc.aweme.social.SocialData) = (r2v0 com.ss.ugc.aweme.social.SocialData), (r2v4 com.ss.ugc.aweme.social.SocialData) binds: [B:7:0x001e, B:5:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.AbstractC702580RaP
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZIZ(android.content.Intent r12, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r13) {
                /*
                    r11 = this;
                    java.lang.String r0 = "infiniComposer"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    if (r12 == 0) goto L11
                    java.lang.String r0 = "extra_social_data"
                    android.os.Parcelable r2 = r12.getParcelableExtra(r0)
                    com.ss.ugc.aweme.social.SocialData r2 = (com.ss.ugc.aweme.social.SocialData) r2
                    if (r2 != 0) goto L37
                L11:
                    com.ss.ugc.aweme.social.SocialData r2 = new com.ss.ugc.aweme.social.SocialData
                    r3 = 0
                    r5 = 0
                    r4 = r3
                    r6 = r3
                    r7 = r3
                    r8 = r3
                    r9 = r3
                    r10 = r3
                    r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                    if (r12 != 0) goto L37
                    r1 = 0
                L21:
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData
                    if (r0 == 0) goto L34
                    com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData r1 = (com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData) r1
                    com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra r0 = r1.getExtra()
                    if (r0 == 0) goto L35
                    int r0 = r0.getSocialExpressType()
                L31:
                    r2.setExtraSocialExpressType(r0)
                L34:
                    return r2
                L35:
                    r0 = 0
                    goto L31
                L37:
                    java.lang.String r0 = "extra_photo_canvas_data"
                    java.io.Serializable r1 = r12.getSerializableExtra(r0)
                    goto L21
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C749980TNh.LIZIZ(android.content.Intent, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer):java.lang.Object");
            }
        }, new AbstractC702580RaP<PublishModel>(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$28) { // from class: X.0RaS
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((FunctionReferenceImpl) creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$28);
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$28, "creationPropertySetter");
            }

            @Override // X.AbstractC702580RaP
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                PublishModel publishModel = new PublishModel(null, 0.0f, null, null, null, false, null, 0.0f, 0.0f, null, new ArrayList(), null, null, false, false, 0, 0, null, null, new ArrayList(), new ArrayList(), false, null, null, null, null, new ArrayList(), null, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), false, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                PublishModel publishModel2 = null;
                if (intent != null) {
                    publishModel2 = (PublishModel) intent.getParcelableExtra("extra_publish_model");
                }
                if ((publishModel2 instanceof PublishModel) && publishModel2 != null) {
                    publishModel = publishModel2;
                }
                if (intent != null) {
                    publishModel.setCategoryDa(intent.getIntExtra("extra_category_da", 0));
                }
                return publishModel;
            }
        }, new AbstractC702580RaP<EditPermissionModel>(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$29) { // from class: X.0RaR
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((FunctionReferenceImpl) creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$29);
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$29, "creationPropertySetter");
            }

            @Override // X.AbstractC702580RaP
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                return new EditPermissionModel();
            }
        }, new AbstractC702580RaP<CommerceModel>(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$30) { // from class: X.0RaU
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((FunctionReferenceImpl) creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$30);
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$30, "creationPropertySetter");
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x0093, code lost:
            
                if (r1 != null) goto L21;
             */
            @Override // X.AbstractC702580RaP
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZIZ(android.content.Intent r39, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r40) {
                /*
                    r38 = this;
                    java.lang.String r0 = "infiniComposer"
                    r1 = r40
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    r3 = 0
                    r4 = r39
                    if (r4 == 0) goto L12
                    com.ss.ugc.aweme.commerce.CommerceModel r0 = X.C702680RaZ.LIZLLL(r4)
                    if (r0 != 0) goto L50
                L12:
                    com.ss.ugc.aweme.commerce.CommerceModel r5 = new com.ss.ugc.aweme.commerce.CommerceModel
                    r6 = 0
                    r10 = 0
                    r25 = 0
                    java.util.ArrayList r31 = new java.util.ArrayList
                    r31.<init>()
                    r7 = r6
                    r8 = r6
                    r9 = r6
                    r12 = r6
                    r13 = r6
                    r14 = r6
                    r15 = r6
                    r16 = r6
                    r17 = r6
                    r18 = r6
                    r19 = r6
                    r20 = r6
                    r21 = r6
                    r22 = r6
                    r23 = r6
                    r24 = r6
                    r26 = r6
                    r27 = r25
                    r28 = r6
                    r29 = r6
                    r30 = r6
                    r32 = r25
                    r33 = r25
                    r34 = r6
                    r35 = r6
                    r36 = r6
                    r37 = r6
                    r5.<init>(r6, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
                L50:
                    java.lang.String r1 = "extra_share_context"
                    if (r4 == 0) goto L98
                    boolean r0 = r4.hasExtra(r1)
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                L5c:
                    boolean r0 = X.C759160TjT.LIZLLL(r0)
                    if (r0 == 0) goto L9a
                    if (r4 == 0) goto L96
                    java.io.Serializable r5 = r4.getSerializableExtra(r1)
                L68:
                    com.ss.android.ugc.aweme.common.BaseShareContext r5 = (com.ss.android.ugc.aweme.common.BaseShareContext) r5
                    if (r5 == 0) goto L9a
                    X.0Tsv r0 = X.C2268221DjV.LIZ()
                    X.0JWz r1 = r0.getCommerceService()
                    java.lang.String r0 = r5.mMicroAppInfo
                    com.ss.ugc.aweme.commerce.CommerceModel r1 = r1.microAppModelConvert2CommerceData(r0)
                    java.lang.String r0 = r5.mAnchorInfo
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto L93
                    if (r1 != 0) goto L95
                    X.0Tsv r0 = X.C2268221DjV.LIZ()
                    X.0JWz r2 = r0.getCommerceService()
                    java.lang.String r1 = r5.mAnchorInfo
                    r0 = 4
                    com.ss.ugc.aweme.commerce.CommerceModel r1 = r2.setCommerceDataSource(r1, r0)
                L93:
                    if (r1 == 0) goto L9a
                L95:
                    return r1
                L96:
                    r5 = r3
                    goto L68
                L98:
                    r0 = r3
                    goto L5c
                L9a:
                    java.lang.String r1 = "EXTRA_PUBLISH_COMMERCE_MODEL"
                    if (r4 == 0) goto Lb8
                    boolean r0 = r4.hasExtra(r1)
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                La6:
                    boolean r0 = X.C759160TjT.LIZLLL(r0)
                    if (r0 == 0) goto Lb7
                    if (r4 == 0) goto Lb2
                    java.io.Serializable r3 = r4.getSerializableExtra(r1)
                Lb2:
                    java.lang.String r0 = "null cannot be cast to non-null type com.ss.ugc.aweme.commerce.CommerceModel"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
                Lb7:
                    return r3
                Lb8:
                    r0 = r3
                    goto La6
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C702630RaU.LIZIZ(android.content.Intent, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer):java.lang.Object");
            }
        }, new AbstractC702580RaP<EditShareModel>(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$31) { // from class: X.0RaQ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((FunctionReferenceImpl) creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$31);
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$31, "creationPropertySetter");
            }

            @Override // X.AbstractC702580RaP
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                if (intent != null) {
                    return C702560RaN.LJIJ(intent);
                }
                return new EditShareModel();
            }
        });
        final InfiniProjectStickerData projectStickerData = creationData.getEditorData().getProjectStickerData();
        final InfiniSecurityData safeData = creationData.getSafeData();
        final MutablePropertyReference0Impl mutablePropertyReference0Impl22 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getMainBusinessContext();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setMainBusinessContext((MainBusinessContext) obj);
            }
        };
        final CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$2 creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$2 = new CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$2(creationData);
        final CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$3 creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$3 = new CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$3(creationData);
        ArrayList arrayListArrayListOf2 = CollectionsKt__CollectionsKt.arrayListOf(new InterfaceC545290LKa(projectStickerData) { // from class: X.0T00
            public final InfiniProjectStickerData LIZ;

            {
                Intrinsics.checkNotNullParameter(projectStickerData, "projectStickerData");
                this.LIZ = projectStickerData;
            }

            /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
            @Override // X.InterfaceC545290LKa
            public final void LIZ(Intent intent, InfiniComposer infiniComposer) {
                Serializable serializableExtra;
                InteractStickerStruct interactStickerStruct;
                String stringExtra;
                String stringExtra2;
                String stringExtra3;
                String stringExtra4;
                Boolean boolValueOf;
                Serializable serializableExtra2;
                InteractStickerStruct interactStickerStruct2;
                Serializable serializableExtra3;
                FlashMobExtraData flashMobExtraData;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                InfiniProjectStickerData infiniProjectStickerData = this.LIZ;
                Serializable serializableExtra4 = null;
                if (intent != null) {
                    serializableExtra = intent.getSerializableExtra("live_notice_struct");
                } else {
                    serializableExtra = null;
                }
                if (serializableExtra instanceof InteractStickerStruct) {
                    interactStickerStruct = (InteractStickerStruct) serializableExtra;
                } else {
                    interactStickerStruct = null;
                }
                infiniProjectStickerData.setLiveNoticeStruct(interactStickerStruct);
                if (C0L8U.LIZ()) {
                    if (intent != null) {
                        serializableExtra2 = intent.getSerializableExtra("flash_mob_struct");
                    } else {
                        serializableExtra2 = null;
                    }
                    if (serializableExtra2 instanceof InteractStickerStruct) {
                        interactStickerStruct2 = (InteractStickerStruct) serializableExtra2;
                    } else {
                        interactStickerStruct2 = null;
                    }
                    infiniProjectStickerData.setFlashMobStickerStruct(interactStickerStruct2);
                    if (intent != null) {
                        serializableExtra3 = intent.getSerializableExtra("flash_mob_extra_data");
                    } else {
                        serializableExtra3 = null;
                    }
                    if (serializableExtra3 instanceof FlashMobExtraData) {
                        flashMobExtraData = (FlashMobExtraData) serializableExtra3;
                    } else {
                        flashMobExtraData = null;
                    }
                    infiniProjectStickerData.setFlashMobExtraData(flashMobExtraData);
                }
                if (intent != null) {
                    stringExtra = intent.getStringExtra("sticker_id");
                } else {
                    stringExtra = null;
                }
                infiniProjectStickerData.setMStickerID(stringExtra);
                if (intent != null) {
                    stringExtra2 = intent.getStringExtra("to_user_id");
                } else {
                    stringExtra2 = null;
                }
                infiniProjectStickerData.setImStoryToUserId(stringExtra2);
                if (intent != null) {
                    stringExtra3 = intent.getStringExtra("im_to_user_nick_name");
                } else {
                    stringExtra3 = null;
                }
                infiniProjectStickerData.setImStoryToUserNickname(stringExtra3);
                if (intent == null || (stringExtra4 = intent.getStringExtra("auto_add_text")) == null) {
                    stringExtra4 = "";
                }
                infiniProjectStickerData.setAutoAddText(stringExtra4);
                if (intent != null) {
                    boolValueOf = Boolean.valueOf(intent.hasExtra("extra_interact_area"));
                } else {
                    boolValueOf = null;
                }
                if (C759160TjT.LIZLLL(boolValueOf)) {
                    if (intent != null) {
                        serializableExtra4 = intent.getSerializableExtra("extra_interact_area");
                    }
                    List<? extends InteractStickerStruct> listEmptyList = (List) serializableExtra4;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    infiniProjectStickerData.setExtraInteractArea(listEmptyList);
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                if (intent != null) {
                    Long lValueOf = Long.valueOf(intent.getLongExtra("key_room_id", -1001L));
                    boolean booleanExtra = false;
                    if (intent != null) {
                        booleanExtra = intent.getBooleanExtra("is_first_living", false);
                    }
                    if (lValueOf != null && lValueOf.longValue() != -1001) {
                        InteractStickerStruct interactStickerStruct3 = new InteractStickerStruct();
                        interactStickerStruct3.setType(25);
                        LiveShareInfoStruct liveShareInfoStruct = new LiveShareInfoStruct();
                        liveShareInfoStruct.roomId = lValueOf.longValue();
                        if (booleanExtra) {
                            liveShareInfoStruct.status = 1000;
                        }
                        interactStickerStruct3.liveShareInfo = liveShareInfoStruct;
                        infiniProjectStickerData.setLiveTagStruct(interactStickerStruct3);
                    }
                }
            }
        }, new C708890Rka(creationData.getEditorData().getAudioData()), new InterfaceC545290LKa(safeData) { // from class: X.0LL9
            public final InfiniSecurityData LIZ;

            {
                Intrinsics.checkNotNullParameter(safeData, "safeData");
                this.LIZ = safeData;
            }

            @Override // X.InterfaceC545290LKa
            public final void LIZ(Intent intent, InfiniComposer infiniComposer) {
                ImagesSecurityData imagesSecurityData;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                if (intent == null) {
                    return;
                }
                Serializable serializableExtra = intent.getSerializableExtra("extra_infini_composer_security_data");
                List<String> extraUploadFrames = null;
                if ((serializableExtra instanceof ImagesSecurityData) && (imagesSecurityData = (ImagesSecurityData) serializableExtra) != null) {
                    this.LIZ.setImagesExtraUploadFrames(imagesSecurityData.getImagesExtraUploadFrames());
                    this.LIZ.setImagesExtraUploadText(imagesSecurityData.getImagesExtraUploadText());
                }
                Serializable serializableExtra2 = intent.getSerializableExtra("extra_photo_canvas_data");
                if (serializableExtra2 != null && (serializableExtra2 instanceof CanvasVideoData)) {
                    InfiniSecurityData infiniSecurityData = this.LIZ;
                    CanvasExtra extra = ((CanvasVideoData) serializableExtra2).getExtra();
                    if (extra != null) {
                        extraUploadFrames = extra.getExtraUploadFrames();
                    }
                    infiniSecurityData.setImagesExtraUploadFrames(extraUploadFrames);
                }
                if (intent.hasExtra("need_upload_audio_frames")) {
                    this.LIZ.setNeedUploadAudioFrame(intent.getBooleanExtra("need_upload_audio_frames", false));
                }
            }
        }, new InterfaceC545290LKa(mutablePropertyReference0Impl22, creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$2, creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$3) { // from class: X.0RaM
            public final KMutableProperty0<MainBusinessContext> LIZ;
            public final KFunction<EditContextModel> LIZIZ;
            public final KFunction<EditReportModel> LIZJ;

            @Override // X.InterfaceC545290LKa
            public final void LIZ(Intent intent, InfiniComposer infiniComposer) {
                MainBusinessContext mainBusinessContext;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                try {
                    KMutableProperty0<MainBusinessContext> kMutableProperty0 = this.LIZ;
                    if (kMutableProperty0 != null) {
                        mainBusinessContext = kMutableProperty0.get();
                    } else {
                        mainBusinessContext = null;
                    }
                    C0RYK.LIZ(mainBusinessContext, (EditContextModel) ((Function0) this.LIZIZ).invoke(), (EditReportModel) ((Function0) this.LIZJ).invoke());
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.lau.ada.com13.inf117", "fil1credmod", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }

            {
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$2, "editContextModel");
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$3, "editReportModel");
                this.LIZ = mutablePropertyReference0Impl22;
                this.LIZIZ = creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$2;
                this.LIZJ = creationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$3;
            }
        });
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(arrayListArrayListOf);
        arrayList.addAll(arrayListArrayListOf2);
        return arrayList;
    }

    public static final List<InterfaceC418260GLl> LIZIZ(final CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        final CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$1 creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$1 = new CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$1(creationData);
        final CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$2 creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$2 = new CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$2(creationData);
        final MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$3
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getEditChallengeModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setEditChallengeModel((EditChallengeModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$4
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getPassThroughData();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setPassThroughData((InfiniPassThroughData) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$5
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getRedPacketModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setRedPacketModel((RedPacketModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl4 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$6
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getShootModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setShootModel((InfiniShootModel) obj);
            }
        };
        final CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$7 creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$7 = new CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$7(creationData);
        final MutablePropertyReference0Impl mutablePropertyReference0Impl5 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$8
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getMainBusinessContext();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setMainBusinessContext((MainBusinessContext) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl6 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$9
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getPublishMobData();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setPublishMobData((InfiniPublishMobData) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl7 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$10
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((BaseShortVideoContext) this.receiver).nearbyModel;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((BaseShortVideoContext) this.receiver).nearbyModel = (NearbyModel) obj;
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl8 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$11
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getBeautyModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setBeautyModel((BeautyModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl9 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$12
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getRecordBeautyModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setRecordBeautyModel((RecordBeautyModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl10 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$13
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getRecordPropModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setRecordPropModel((RecordPropModel) obj);
            }
        };
        final CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$14 creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$14 = new CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$14(creationData);
        final MutablePropertyReference0Impl mutablePropertyReference0Impl11 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$15
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((BaseShortVideoContext) this.receiver).arTextList;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((BaseShortVideoContext) this.receiver).arTextList = (ArrayList) obj;
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl12 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$16
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getScanModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setScanModel((InfiniScanModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl13 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$17
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getSafeData();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setSafeData((InfiniSecurityData) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl14 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$18
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((BaseShortVideoContext) this.receiver).messageBubbleTexts;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((BaseShortVideoContext) this.receiver).messageBubbleTexts = (ArrayList) obj;
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl15 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$19
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getPoiExtraModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setPoiExtraModel((POIExtraModel) obj);
            }
        };
        final CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$20 creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$20 = new CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$20(creationData);
        final MutablePropertyReference0Impl mutablePropertyReference0Impl16 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$21
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getHotSpotModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setHotSpotModel((HotSpotModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl17 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$22
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getThirdPartyShare();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setThirdPartyShare((InfiniThirdPartyShareData) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl18 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$23
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getDyLiteParams();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setDyLiteParams((DyLiteParams) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl19 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$24
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getMiniAppModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setMiniAppModel((InfiniMiniAppModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl20 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$25
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getCommentVideoModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setCommentVideoModel((CommentVideoModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl21 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$26
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getCreation();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setCreation((Creation) obj);
            }
        };
        final EditReportModel editReportModel = creationData.getEditReportModel();
        final MutablePropertyReference0Impl mutablePropertyReference0Impl22 = new MutablePropertyReference0Impl(editReportModel) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$27
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((ReportModel) this.receiver).getCreationModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((ReportModel) this.receiver).setCreationModel((CreationModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl23 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$28
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getTtsAndVCRefIDsModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setTtsAndVCRefIDsModel((TTSAndVCRefIDsModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl24 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$29
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getAudioAlgorithmModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setAudioAlgorithmModel((AudioAlgorithmModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl25 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$30
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getLivePhotoModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setLivePhotoModel((LivePhotoDraftModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl26 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$31
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getInfiniPerformanceMonitorModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setInfiniPerformanceMonitorModel((InfiniPerformanceMonitorModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl27 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$32
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getEditDuetModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setEditDuetModel((EditDuetModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl28 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$33
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getAdvanceEditorModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setAdvanceEditorModel((AdvanceEditorModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl29 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$34
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getOriginTextModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setOriginTextModel((EditOriginTextModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl30 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$35
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getRecordInspireModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setRecordInspireModel((RecordInspireModel) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl31 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$36
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getDemonstrationContent();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setDemonstrationContent((DemonstrationContent) obj);
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl32 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$37
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getLiveModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setLiveModel((LiveModel) obj);
            }
        };
        final CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$38 creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$38 = new CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$38(creationData);
        final MutablePropertyReference0Impl mutablePropertyReference0Impl33 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$39
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((BaseShortVideoContext) this.receiver).publishExternalModel;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((BaseShortVideoContext) this.receiver).publishExternalModel = (PublishExternalModel) obj;
            }
        };
        final CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$40 creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$40 = new CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$40(creationData);
        final CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$41 creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$41 = new CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$41(creationData);
        final CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$42 creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$42 = new CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$42(creationData);
        final MutablePropertyReference0Impl mutablePropertyReference0Impl34 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$43
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((BaseShortVideoContext) this.receiver).nationalTaskId;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((BaseShortVideoContext) this.receiver).nationalTaskId = (String) obj;
            }
        };
        final MutablePropertyReference0Impl mutablePropertyReference0Impl35 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$44
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((BaseShortVideoContext) this.receiver).tagId;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((BaseShortVideoContext) this.receiver).tagId = (String) obj;
            }
        };
        final CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$45 creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$45 = new CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$45(creationData);
        final CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$46 creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$46 = new CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$46(creationData);
        final MutablePropertyReference0Impl mutablePropertyReference0Impl36 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$47
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((BaseShortVideoContext) this.receiver).ugData;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((BaseShortVideoContext) this.receiver).ugData = (String) obj;
            }
        };
        final String str = "ug_data_in_tools_line";
        final MutablePropertyReference0Impl mutablePropertyReference0Impl37 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$48
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((BaseShortVideoContext) this.receiver).poiData;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((BaseShortVideoContext) this.receiver).poiData = (String) obj;
            }
        };
        final String str2 = "poi_data_in_tools_line";
        final MutablePropertyReference0Impl mutablePropertyReference0Impl38 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$49
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((BaseShortVideoContext) this.receiver).techData;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((BaseShortVideoContext) this.receiver).techData = (String) obj;
            }
        };
        final String str3 = "tech_data_in_tools_line";
        final MutablePropertyReference0Impl mutablePropertyReference0Impl39 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$50
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((BaseShortVideoContext) this.receiver).globalData;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((BaseShortVideoContext) this.receiver).globalData = (String) obj;
            }
        };
        final String str4 = "global_data_in_tools_line";
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new AbstractC701860RYf<EditReportModel>(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$1) { // from class: X.0RaY
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((FunctionReferenceImpl) creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$1);
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$1, "creationPropertySetter");
            }

            @Override // X.AbstractC701860RYf
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                String photoSource;
                BizData bizData;
                BizDataSchemaCompat bizDataSchemaCompat;
                Map<String, Map<String, String>> composerMob;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                EditReportModel editReportModel2 = shortVideoContext.getEditReportModel();
                if (shortVideoContext.t6) {
                    photoSource = "multi_photo_tab";
                } else {
                    photoSource = shortVideoContext.getEditReportModel().getPhotoSource();
                }
                editReportModel2.setPhotoSource(photoSource);
                String str5 = shortVideoContext.D6;
                Intrinsics.checkNotNullExpressionValue(str5, "getMaterialSource(...)");
                editReportModel2.setMaterialSource(str5);
                editReportModel2.setContentSource(shortVideoContext.getEditReportModel().getContentSource());
                TemplateParams templateParams = new TemplateParams(null, null, null, null);
                templateParams.setAiUploadFromGroupId(C1289670jYY.LIZIZ());
                templateParams.setAiUploadLastGroupId(C0RJG.LIZ);
                templateParams.setAiUploadFromTemplateId(C1289670jYY.LIZIZ);
                editReportModel2.setTemplateParams(templateParams);
                editReportModel2.setEditFrameStageModel(new EditFrameStageModel());
                editReportModel2.setPreviousTab(C1289670jYY.LJ);
                editReportModel2.setVideoQualityParams(shortVideoContext.getEditReportModel().getVideoQualityParams());
                if (Intrinsics.areEqual(shortVideoContext.getEditReportModel().getContentSource(), "upload") && intent != null) {
                    intent.hasExtra("sticker_id");
                }
                if (Intrinsics.areEqual(editReportModel2.getContentSource(), "upload") && infiniComposer.getPacks().size() == 1 && infiniComposer.getPacks().get(0).getType() == InfiniPackMode.MULTI) {
                    editReportModel2.setContentType("sound_sync");
                }
                if (intent != null) {
                    Intrinsics.checkNotNull(editReportModel2);
                    C702680RaZ.LIZ(intent, editReportModel2);
                }
                Map<String, Map<String, String>> presetTrackParamsForEvents = editReportModel2.getPresetTrackParamsForEvents();
                if (presetTrackParamsForEvents == null || presetTrackParamsForEvents.isEmpty()) {
                    Creation creation = shortVideoContext.U6;
                    Map<String, Map<String, String>> mutableMap = null;
                    if (creation != null) {
                        bizData = creation.getBizData();
                    } else {
                        bizData = null;
                    }
                    if ((bizData instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null && (composerMob = bizDataSchemaCompat.getComposerMob()) != null) {
                        mutableMap = MapsKt__MapsKt.toMutableMap(composerMob);
                    }
                    editReportModel2.setPresetTrackParamsForEvents(mutableMap);
                }
                Intrinsics.checkNotNull(editReportModel2);
                return editReportModel2;
            }
        }, new AbstractC701860RYf<EditContextModel>(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$2) { // from class: X.0RYc
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((FunctionReferenceImpl) creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$2);
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$2, "creationPropertySetter");
            }

            /* JADX WARN: Removed duplicated region for block: B:48:0x0140  */
            @Override // X.AbstractC701860RYf
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZIZ(android.content.Intent r4, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r5, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r6) {
                /*
                    Method dump skipped, instructions count: 422
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C701830RYc.LIZIZ(android.content.Intent, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext):java.lang.Object");
            }
        }, new AbstractC701870RYg<EditChallengeModel>(mutablePropertyReference0Impl) { // from class: X.0RYB
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                EditChallengeModel editChallengeModel;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                Serializable serializableExtra = null;
                if (intent != null) {
                    serializableExtra = intent.getSerializableExtra("extra_edit_challenge_model");
                }
                if (!(serializableExtra instanceof EditChallengeModel) || (editChallengeModel = (EditChallengeModel) serializableExtra) == null) {
                    editChallengeModel = new EditChallengeModel();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(C701500RWv.LIZ(shortVideoContext));
                    arrayList.addAll(C701500RWv.LIZJ(shortVideoContext));
                    editChallengeModel.setChallengeList(arrayList);
                    editChallengeModel.setChallengeFromChallengePage(C701500RWv.LIZIZ(shortVideoContext));
                    editChallengeModel.setChallengeCenter(shortVideoContext.P0);
                }
                ChallengeCenter challengeCenter = editChallengeModel.getChallengeCenter();
                if (challengeCenter != null && challengeCenter == shortVideoContext.P0) {
                    editChallengeModel.setChallengeCenter(challengeCenter.deepCopyNew());
                }
                if (intent != null) {
                    C0RYN.LIZIZ(shortVideoContext, intent, editChallengeModel);
                }
                return editChallengeModel;
            }
        }, new AbstractC701870RYg<InfiniPassThroughData>(mutablePropertyReference0Impl2) { // from class: X.0RXy
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl2);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl2, "creationPropertySetter");
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00b3  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00bf  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00da  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00e9  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0123  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x0126  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0129  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x012e  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x0131  */
            @Override // X.AbstractC701870RYg
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZIZ(android.content.Intent r45, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r46, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r47) {
                /*
                    Method dump skipped, instructions count: 357
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C701790RXy.LIZIZ(android.content.Intent, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext):java.lang.Object");
            }
        }, new AbstractC701870RYg<RedPacketModel>(mutablePropertyReference0Impl3) { // from class: X.0TNl
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl3);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl3, "creationPropertySetter");
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                RedPacketModel redPacketModel = new RedPacketModel(null, null);
                redPacketModel.setRedPacketInfo(shortVideoContext.d7);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                return redPacketModel;
            }
        }, new AbstractC701870RYg<InfiniShootModel>(mutablePropertyReference0Impl4) { // from class: X.0TNM
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl4);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl4, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                int intExtra;
                ArrayList<String> arrayList;
                Boolean boolValueOf;
                String stringExtra;
                ArrayList<Integer> arrayList2;
                String stringExtra2;
                String stringExtra3;
                String stringExtra4;
                MultiEditVideoStatusRecordData multiEditVideoStatusRecordData;
                boolean booleanExtra;
                String stringExtra5;
                SingleImageCoverBitmapData singleImageCoverBitmapData;
                String stringExtra6;
                List<ClipComposer> clips;
                ClipComposer clipComposer;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                String stringExtra7 = null;
                String stringExtra8 = null;
                InfiniShootModel infiniShootModel = new InfiniShootModel(new ShootModel(new ArrayList(), null, 0, null, null, new ArrayList(), null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null), "", new ExtraMentionUserModel(), null, null, 0, null, false, false, null, null, false, null, 0, 0, -1.0f, null, false, null, 0, false, null, null, null, null, null);
                ShootModel draftShootModel = infiniShootModel.getDraftShootModel();
                draftShootModel.setVideoSegmentsdesc(C701490RWu.LIZIZ(shortVideoContext.LIZLLL()));
                int intExtra2 = 0;
                if (intent != null) {
                    intExtra = intent.getIntExtra("camera", 0);
                } else {
                    intExtra = 0;
                }
                draftShootModel.setLastCameraPosition(intExtra);
                if (intent == null || (arrayList = intent.getStringArrayListExtra("extra_camera_lens_info")) == null) {
                    arrayList = new ArrayList<>();
                }
                draftShootModel.setCameraLensInfo(arrayList);
                if (intent != null) {
                    boolValueOf = Boolean.valueOf(intent.getBooleanExtra("support_retake", true));
                } else {
                    boolValueOf = Boolean.FALSE;
                }
                draftShootModel.setSupportRetake(boolValueOf);
                String stringExtra9 = null;
                if (intent != null) {
                    stringExtra = intent.getStringExtra("picture_source");
                } else {
                    stringExtra = null;
                }
                draftShootModel.setPic2videoSource(stringExtra);
                if (intent == null || (arrayList2 = intent.getIntegerArrayListExtra("extra_countdown_mode")) == null) {
                    arrayList2 = new ArrayList<>();
                }
                draftShootModel.setCountDownModes(arrayList2);
                if (intent != null) {
                    stringExtra2 = intent.getStringExtra("filter_lables");
                } else {
                    stringExtra2 = null;
                }
                draftShootModel.setCurFilerLabels(stringExtra2);
                if (intent != null) {
                    stringExtra3 = intent.getStringExtra("filter_ids");
                } else {
                    stringExtra3 = null;
                }
                draftShootModel.setCurFilterIds(stringExtra3);
                if (intent != null) {
                    stringExtra4 = intent.getStringExtra("extra_aweme_speed");
                } else {
                    stringExtra4 = null;
                }
                draftShootModel.setVideoSpeed(stringExtra4);
                if (intent != null) {
                    stringExtra7 = intent.getStringExtra("extra_av_camera_ids");
                }
                draftShootModel.setCameraIds(stringExtra7);
                String str5 = shortVideoContext.F;
                String str6 = C1FEY.LIZ;
                infiniShootModel.setShootInfiniPath(C2268221DjV.LIZ().LJJIJL().LIZIZ(str5, DraftResourceType.INFINI_RECORD));
                infiniShootModel.setMentionUserModel(shortVideoContext.v4);
                infiniShootModel.setCameraShootMode(shortVideoContext.y2);
                infiniShootModel.setHardEncode(shortVideoContext.b.f);
                if (intent != null) {
                    multiEditVideoStatusRecordData = (MultiEditVideoStatusRecordData) intent.getParcelableExtra("extra_multi_edit_video_data");
                } else {
                    multiEditVideoStatusRecordData = null;
                }
                infiniShootModel.setMultiEditVideoRecordData(multiEditVideoStatusRecordData);
                if (intent != null) {
                    booleanExtra = intent.getBooleanExtra("extra_is_simple_shoot_mode", false);
                } else {
                    booleanExtra = false;
                }
                infiniShootModel.setSimpleShootMode(booleanExtra);
                if (intent == null || (stringExtra5 = intent.getStringExtra("shoot_previous_page")) == null) {
                    stringExtra5 = "";
                }
                infiniShootModel.setShootPreviousPage(stringExtra5);
                infiniShootModel.setPhotoMvMusic(shortVideoContext.v1);
                infiniShootModel.setAspectRatioContext(shortVideoContext.l5);
                infiniShootModel.setMDurationMode(shortVideoContext.b.x);
                PackComposer packComposer = (PackComposer) CollectionsKt___CollectionsKt.firstOrNull((List) infiniComposer.getPacks());
                if (packComposer != null && (clips = packComposer.getClips()) != null && (clipComposer = (ClipComposer) CollectionsKt___CollectionsKt.firstOrNull((List) clips)) != null && clipComposer.getFrom() == InfiniResourceFrom.SHOOT) {
                    infiniShootModel.setRatio(clipComposer.getRatio());
                }
                infiniShootModel.setAudioTrack(shortVideoContext.c);
                infiniShootModel.setShootMode(shortVideoContext.x2);
                if (intent != null) {
                    intExtra2 = intent.getIntExtra("extra_record_video_selected_filter_index", 0);
                }
                infiniShootModel.setRecordVideoSelectedFilterIndex(intExtra2);
                float floatExtra = -1.0f;
                if (intent != null) {
                    floatExtra = intent.getFloatExtra("extra_record_video_selected_filter_intensity", -1.0f);
                }
                infiniShootModel.setRecordVideoSelectedFilterIntensity(floatExtra);
                infiniShootModel.setCountDownModes(shortVideoContext.K4);
                infiniShootModel.setOriginUsedMusic(shortVideoContext.v6);
                if (intent != null) {
                    singleImageCoverBitmapData = (SingleImageCoverBitmapData) intent.getParcelableExtra("key_choose_media_item_cover_bitmap_data");
                } else {
                    singleImageCoverBitmapData = null;
                }
                infiniShootModel.setFakePreviewData(singleImageCoverBitmapData);
                if (intent != null) {
                    stringExtra6 = intent.getStringExtra("dynamic_record_activity_info");
                } else {
                    stringExtra6 = null;
                }
                infiniShootModel.setDynamicRecordActivityInfo(stringExtra6);
                if (intent != null) {
                    stringExtra8 = intent.getStringExtra("dynamic_record_activity_id");
                }
                infiniShootModel.setDynamicRecordActivityId(stringExtra8);
                if (intent != null) {
                    stringExtra9 = intent.getStringExtra("dynamic_record_schema_mode_id");
                }
                infiniShootModel.setDynamicRecordSchemaModeId(stringExtra9);
                return infiniShootModel;
            }
        }, new InterfaceC418260GLl(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$7, mutablePropertyReference0Impl5) { // from class: X.0TNa
            public final KFunction<Unit> LIZ;
            public final KMutableProperty0<MainBusinessContext> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$7, "mainBusinessDataSetter");
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl5, "mainBusinessContextSetter");
                this.LIZ = creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$7;
                this.LIZIZ = mutablePropertyReference0Impl5;
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0044 A[PHI: r0
              0x0044: PHI (r0v5 com.ss.android.ugc.aweme.common.ShareContext) = (r0v4 com.ss.android.ugc.aweme.common.ShareContext), (r0v9 com.ss.android.ugc.aweme.common.ShareContext) binds: [B:15:0x0038, B:19:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC418260GLl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.content.Intent r7, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r8, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r9) {
                /*
                    r6 = this;
                    java.lang.String r0 = "infiniComposer"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "shortVideoContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    r4 = 0
                    if (r7 == 0) goto Lbe
                    java.lang.String r0 = "main_business_data_in_tools_line"
                    java.lang.String r1 = r7.getStringExtra(r0)
                L13:
                    boolean r0 = android.text.TextUtils.isEmpty(r1)
                    if (r0 != 0) goto L20
                    kotlin.reflect.KFunction<kotlin.Unit> r0 = r6.LIZ
                    kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
                    r0.invoke(r1)
                L20:
                    com.ss.android.ugc.aweme.common.ShareContext r0 = r9.f12355O
                    java.lang.String r1 = "extra_share_context"
                    if (r0 != 0) goto L36
                    if (r7 == 0) goto Lbb
                    boolean r0 = r7.hasExtra(r1)
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                L30:
                    boolean r0 = X.C759160TjT.LIZLLL(r0)
                    if (r0 == 0) goto L51
                L36:
                    com.ss.android.ugc.aweme.common.ShareContext r0 = r9.f12355O
                    if (r0 != 0) goto L44
                    if (r7 == 0) goto Lb9
                    java.io.Serializable r0 = r7.getSerializableExtra(r1)
                L40:
                    com.ss.android.ugc.aweme.common.ShareContext r0 = (com.ss.android.ugc.aweme.common.ShareContext) r0
                    if (r0 == 0) goto L51
                L44:
                    com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext r1 = new com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext
                    r1.<init>()
                    r1.setShareContext(r0)
                    kotlin.reflect.KMutableProperty0<com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext> r0 = r6.LIZIZ
                    r0.set(r1)
                L51:
                    java.lang.String r5 = "extra_interact_area"
                    if (r7 == 0) goto Lb7
                    boolean r0 = r7.hasExtra(r5)
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                L5d:
                    boolean r0 = X.C759160TjT.LIZLLL(r0)
                    if (r0 == 0) goto Lb4
                    r3 = 0
                    if (r7 == 0) goto Lb5
                    java.lang.String r0 = "extra_interact_area_silent_publish"
                    boolean r0 = r7.getBooleanExtra(r0, r3)
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                L70:
                    boolean r0 = X.C759160TjT.LIZLLL(r0)
                    if (r0 == 0) goto Lb4
                    kotlin.reflect.KMutableProperty0<com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext> r0 = r6.LIZIZ
                    java.lang.Object r1 = r0.get()
                    com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext r1 = (com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext) r1
                    r0 = 1
                    com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage[] r0 = new com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage[r0]
                    com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage r2 = com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage.TRACK_PAGE_EDIT
                    r0[r3] = r2
                    java.util.List r1 = X.C0TMS.LIZLLL(r1, r0)
                    if (r1 != 0) goto L90
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                L90:
                    if (r7 == 0) goto L96
                    java.io.Serializable r4 = r7.getSerializableExtra(r5)
                L96:
                    java.util.List r4 = (java.util.List) r4
                    if (r4 != 0) goto L9e
                    java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
                L9e:
                    r1.addAll(r4)
                    kotlin.reflect.KMutableProperty0<com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext> r0 = r6.LIZIZ
                    java.lang.Object r0 = r0.get()
                    com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext r0 = (com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext) r0
                    java.lang.String r1 = X.C0TMS.LJIJI(r0, r1, r2)
                    kotlin.reflect.KFunction<kotlin.Unit> r0 = r6.LIZ
                    kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
                    r0.invoke(r1)
                Lb4:
                    return
                Lb5:
                    r0 = r4
                    goto L70
                Lb7:
                    r0 = r4
                    goto L5d
                Lb9:
                    r0 = r4
                    goto L40
                Lbb:
                    r0 = r4
                    goto L30
                Lbe:
                    r1 = r4
                    goto L13
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C749910TNa.LIZ(android.content.Intent, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext):void");
            }
        }, new AbstractC701870RYg<InfiniPublishMobData>(mutablePropertyReference0Impl6) { // from class: X.0TNQ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl6);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl6, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                return new InfiniPublishMobData(0, false, false, false, false, 0, false, false, new UploadSpeedInfo(-6L, "", -6L, -6L, -1), null, false, shortVideoContext.z4, false, null, null, null);
            }
        }, new AbstractC701870RYg<NearbyModel>(mutablePropertyReference0Impl7) { // from class: X.0RYR
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl7);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl7, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                return shortVideoContext.k5;
            }
        }, new InterfaceC418260GLl(mutablePropertyReference0Impl8, mutablePropertyReference0Impl9) { // from class: X.0RXl
            public final KMutableProperty0<BeautyModel> LIZ;
            public final KMutableProperty0<RecordBeautyModel> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl8, "deprecatedBeautySetter");
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl9, "recordBeautySetter");
                this.LIZ = mutablePropertyReference0Impl8;
                this.LIZIZ = mutablePropertyReference0Impl9;
            }

            @Override // X.InterfaceC418260GLl
            public final void LIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Serializable serializableExtra;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                KMutableProperty0<BeautyModel> kMutableProperty0 = this.LIZ;
                ShortVideoSegments shortVideoSegmentsLIZLLL = shortVideoContext.LIZLLL();
                Intrinsics.checkNotNullExpressionValue(shortVideoSegmentsLIZLLL, "getAllShootingSegments(...)");
                kMutableProperty0.set(C701620RXh.LIZ(shortVideoContext, shortVideoSegmentsLIZLLL));
                KMutableProperty0<RecordBeautyModel> kMutableProperty02 = this.LIZIZ;
                ShortVideoSegments shortVideoSegmentsLIZLLL2 = shortVideoContext.LIZLLL();
                RecordBeautyModel recordBeautyModel = new RecordBeautyModel(0, null, null);
                recordBeautyModel.setBeautyModelType(((Number) com.ss.android.ugc.aweme.property.BeautyModel.LIZ.getValue()).intValue());
                recordBeautyModel.setBeautySegmentInfo(shortVideoContext.T2);
                BeautyModel beautyModel = null;
                if (intent != null) {
                    serializableExtra = intent.getSerializableExtra("extra_edit_beauty_model");
                } else {
                    serializableExtra = null;
                }
                if (serializableExtra instanceof BeautyModel) {
                    beautyModel = (BeautyModel) serializableExtra;
                }
                recordBeautyModel.setOldBeautyModel(beautyModel);
                if (recordBeautyModel.getOldBeautyModel() == null && shortVideoSegmentsLIZLLL2 != null) {
                    BeautyModel beautyModel2 = new BeautyModel(null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, new ArrayList(), 0, 0, -1, new ArrayList(), null);
                    beautyModel2.setFaceBeauty(com.ss.android.ugc.aweme.property.BeautyModel.LIZ());
                    ArrayList<BeautyMetadata> arrayListLIZIZ = RecordScene.LIZIZ(shortVideoSegmentsLIZLLL2);
                    Intrinsics.checkNotNullExpressionValue(arrayListLIZIZ, "getBeautyMetadatas(...)");
                    beautyModel2.setBeautyMetaData(arrayListLIZIZ);
                    beautyModel2.setBeautyType(shortVideoContext.b.H);
                    recordBeautyModel.setOldBeautyModel(beautyModel2);
                }
                kMutableProperty02.set(recordBeautyModel);
            }
        }, new InterfaceC418260GLl(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$14, mutablePropertyReference0Impl10, mutablePropertyReference0Impl11) { // from class: X.0RYD
            public final KMutableProperty0<RecordPropModel> LIZ;
            public final KFunction<Unit> LIZIZ;
            public final KMutableProperty0<ArrayList<String>> LIZJ;

            {
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl10, "recordPropModelSetter");
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$14, "propInfoSetter");
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl11, "arTextListSetter");
                this.LIZ = mutablePropertyReference0Impl10;
                this.LIZIZ = creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$14;
                this.LIZJ = mutablePropertyReference0Impl11;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x00ac  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00ec  */
            @Override // X.InterfaceC418260GLl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.content.Intent r27, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r28, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r29) {
                /*
                    Method dump skipped, instructions count: 287
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0RYD.LIZ(android.content.Intent, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext):void");
            }
        }, new AbstractC701870RYg<InfiniScanModel>(mutablePropertyReference0Impl12) { // from class: X.0TOO
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl12);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl12, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                String stringExtra;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                InfiniScanModel infiniScanModel = new InfiniScanModel(new SmartScanModel(false), null, new EditScanModel());
                infiniScanModel.setScanParams(shortVideoContext.Z5);
                infiniScanModel.getSmartScanModel().setSmartScan(shortVideoContext.c6);
                if (intent != null && (stringExtra = intent.getStringExtra("extra_scan_object_data")) != null) {
                    Object objLIZ = C2325508x8.LIZ(stringExtra, EditScanModel.class);
                    Intrinsics.checkNotNullExpressionValue(objLIZ, "fromJson(...)");
                    infiniScanModel.setEditScanModel((EditScanModel) objLIZ);
                }
                return infiniScanModel;
            }
        }, new InterfaceC418260GLl(mutablePropertyReference0Impl13, mutablePropertyReference0Impl14) { // from class: X.0TOH
            public final KMutableProperty0<InfiniSecurityData> LIZ;
            public final KMutableProperty0<ArrayList<String>> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl13, "safeDataSetter");
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl14, "messageBubbleTextsSetter");
                this.LIZ = mutablePropertyReference0Impl13;
                this.LIZIZ = mutablePropertyReference0Impl14;
            }

            @Override // X.InterfaceC418260GLl
            public final void LIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                boolean booleanExtra;
                Serializable serializableExtra;
                List<String> extraUploadFrames;
                List<VideoImageExtractBean> extraUploadMedia;
                CanvasExtra extra;
                CanvasExtra extra2;
                CanvasExtra extra3;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                KMutableProperty0<InfiniSecurityData> kMutableProperty0 = this.LIZ;
                InfiniSecurityData infiniSecurityData = new InfiniSecurityData(null, null, null, null, false, null, null, null, null, null, false);
                infiniSecurityData.setCreationParamsConfig(shortVideoContext.H);
                infiniSecurityData.setExtractFramesModel(shortVideoContext.b.B);
                if (intent != null) {
                    booleanExtra = intent.getBooleanExtra("need_upload_audio_frames", false);
                } else {
                    booleanExtra = false;
                }
                infiniSecurityData.setNeedUploadAudioFrame(booleanExtra);
                infiniSecurityData.setBackgroundVideo(shortVideoContext.b.u);
                Map<Integer, List<String>> extraUploadText = null;
                if (intent != null) {
                    serializableExtra = intent.getSerializableExtra("extra_photo_canvas_data");
                } else {
                    serializableExtra = null;
                }
                CanvasVideoData canvasVideoData = (CanvasVideoData) serializableExtra;
                if (canvasVideoData != null && (extra3 = canvasVideoData.getExtra()) != null) {
                    extraUploadFrames = extra3.getExtraUploadFrames();
                } else {
                    extraUploadFrames = null;
                }
                infiniSecurityData.setExtraUploadFrames(extraUploadFrames);
                if (canvasVideoData != null && (extra2 = canvasVideoData.getExtra()) != null) {
                    extraUploadMedia = extra2.getExtraUploadMedia();
                } else {
                    extraUploadMedia = null;
                }
                infiniSecurityData.setExtraUploadMedia(extraUploadMedia);
                if (canvasVideoData != null && (extra = canvasVideoData.getExtra()) != null) {
                    extraUploadText = extra.getExtraUploadText();
                }
                infiniSecurityData.setExtraUploadText(extraUploadText);
                kMutableProperty0.set(infiniSecurityData);
                ArrayList<String> arrayList = shortVideoContext.C4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    this.LIZIZ.set(arrayList);
                }
            }
        }, new InterfaceC418260GLl(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$20, mutablePropertyReference0Impl15) { // from class: X.0TNZ
            public final KMutableProperty0<POIExtraModel> LIZ;
            public final KFunction<Unit> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl15, "poiExtraSetter");
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$20, "poiModelSetter");
                this.LIZ = mutablePropertyReference0Impl15;
                this.LIZIZ = creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$20;
            }

            @Override // X.InterfaceC418260GLl
            public final void LIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                KMutableProperty0<POIExtraModel> kMutableProperty0 = this.LIZ;
                POIExtraModel pOIExtraModel = new POIExtraModel(null, null, null, null, null);
                pOIExtraModel.setPoiDataString(shortVideoContext.Q);
                kMutableProperty0.set(pOIExtraModel);
                ((Function1) this.LIZIZ).invoke(shortVideoContext.P);
            }
        }, new AbstractC701870RYg<HotSpotModel>(mutablePropertyReference0Impl16) { // from class: X.0TNU
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl16);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl16, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                HotSpotModel hotSpotModel = new HotSpotModel();
                hotSpotModel.setContributionHotSpot(shortVideoContext.Z4);
                return hotSpotModel;
            }
        }, new AbstractC701870RYg<InfiniThirdPartyShareData>(mutablePropertyReference0Impl17) { // from class: X.0TNO
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl17);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl17, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                InfiniThirdPartyShareData infiniThirdPartyShareData = new InfiniThirdPartyShareData(false, null, null, null);
                Serializable serializableExtra = null;
                if (intent != null) {
                    boolValueOf = Boolean.valueOf(intent.hasExtra("extra_share_context"));
                } else {
                    boolValueOf = null;
                }
                if (C759160TjT.LIZLLL(boolValueOf)) {
                    if (intent != null) {
                        serializableExtra = intent.getSerializableExtra("extra_share_context");
                    }
                    ShareContext shareContext = (ShareContext) serializableExtra;
                    if (shareContext != null) {
                        if (shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_PUBLISH) {
                            infiniThirdPartyShareData.setFromShareLink(true);
                        }
                        infiniThirdPartyShareData.setShareLinkAppName(shareContext.mAppName);
                        infiniThirdPartyShareData.setShareContext(shareContext);
                    }
                }
                return infiniThirdPartyShareData;
            }
        }, new AbstractC701870RYg<DyLiteParams>(mutablePropertyReference0Impl18) { // from class: X.0RY7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl18);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl18, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = null;
                }
                return callScope.getCallResult().value;
            }
        }, new AbstractC701870RYg<InfiniMiniAppModel>(mutablePropertyReference0Impl19) { // from class: X.0TNS
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl19);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl19, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                InfiniMiniAppModel infiniMiniAppModel = new InfiniMiniAppModel(null, null, 0, null);
                infiniMiniAppModel.setMicroAppModel(shortVideoContext.k4);
                return infiniMiniAppModel;
            }
        }, new AbstractC701870RYg<CommentVideoModel>(mutablePropertyReference0Impl20) { // from class: X.0RYQ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl20);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl20, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                return shortVideoContext.s;
            }
        }, new AbstractC701870RYg<Creation>(mutablePropertyReference0Impl21) { // from class: X.0RYy
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl21);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl21, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                return shortVideoContext.U6;
            }
        }, new AbstractC701870RYg<CreationModel>(mutablePropertyReference0Impl22) { // from class: X.0Rj3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl22);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl22, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                return C0RE4.LJJIIZ(shortVideoContext.U6);
            }
        }, new AbstractC701870RYg<TTSAndVCRefIDsModel>(mutablePropertyReference0Impl23) { // from class: X.0TPo
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl23);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl23, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                TTSAndVCRefIDsModel tTSAndVCRefIDsModel = new TTSAndVCRefIDsModel(null, null, null, null);
                tTSAndVCRefIDsModel.setTtsVoiceIDs(shortVideoContext.Z6);
                tTSAndVCRefIDsModel.setTtsVoiceRefIDs(shortVideoContext.a7);
                tTSAndVCRefIDsModel.setVcVoiceIDs(shortVideoContext.b7);
                tTSAndVCRefIDsModel.setVcVoiceRefIDs(shortVideoContext.c7);
                return tTSAndVCRefIDsModel;
            }
        }, new AbstractC701870RYg<AudioAlgorithmModel>(mutablePropertyReference0Impl24) { // from class: X.0RYY
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl24);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl24, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                return C701330RWe.LIZJ(shortVideoContext);
            }
        }, new AbstractC701870RYg<LivePhotoDraftModel>(mutablePropertyReference0Impl25) { // from class: X.0TOn
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl25);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl25, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                LivePhotoModel livePhotoModelLJIIJJI = shortVideoContext.LJIIJJI();
                Intrinsics.checkNotNullExpressionValue(livePhotoModelLJIIJJI, "getLivePhotoModel(...)");
                return C0TWZ.LIZ(livePhotoModelLJIIJJI);
            }
        }, new AbstractC701870RYg<InfiniPerformanceMonitorModel>(mutablePropertyReference0Impl26) { // from class: X.0RXz
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl26);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl26, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Serializable serializableExtra;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                if (intent != null) {
                    serializableExtra = intent.getSerializableExtra("InfiniPerformanceMonitorModel");
                } else {
                    serializableExtra = null;
                }
                if (!(serializableExtra instanceof InfiniPerformanceMonitorModel)) {
                    return null;
                }
                return serializableExtra;
            }
        }, new AbstractC701870RYg<EditDuetModel>(mutablePropertyReference0Impl27) { // from class: X.0Rc5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl27);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl27, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                return C0TO8.LIZIZ(shortVideoContext);
            }
        }, new AbstractC701870RYg<AdvanceEditorModel>(mutablePropertyReference0Impl28) { // from class: X.0TNt
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl28);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl28, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                AdvanceEditorModel advanceEditorModel = new AdvanceEditorModel(false, null, false, new ArrayList(), false, new ArrayList(), new ArrayList(), false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                boolean booleanExtra = false;
                if (intent != null) {
                    booleanExtra = intent.getBooleanExtra("extra_retake_from_advanced", false);
                }
                advanceEditorModel.setReshootIsFromAdvancedEdit(booleanExtra);
                return advanceEditorModel;
            }
        }, new AbstractC701870RYg<EditOriginTextModel>(mutablePropertyReference0Impl29) { // from class: X.0TNo
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl29);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl29, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                shortVideoContext.getClass();
                return null;
            }
        }, new AbstractC701870RYg<RecordInspireModel>(mutablePropertyReference0Impl30) { // from class: X.0RY1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl30);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl30, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                RecordInspireModel recordInspireModel = shortVideoContext.M6;
                if (recordInspireModel == null) {
                    if (intent != null) {
                        return intent.getParcelableExtra("extra_record_inspire_model");
                    }
                    return null;
                }
                return recordInspireModel;
            }
        }, new AbstractC701870RYg<DemonstrationContent>(mutablePropertyReference0Impl31) { // from class: X.0RY5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl31);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl31, "creationPropertySetter");
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                return shortVideoContext.h7;
            }
        }, new AbstractC701870RYg<LiveModel>(mutablePropertyReference0Impl32, creationData) { // from class: X.0TNr
            public final CreationData LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl32);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl32, "creationPropertySetter");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZIZ = creationData;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
            @Override // X.AbstractC701870RYg
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZIZ(android.content.Intent r5, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r6, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r7) {
                /*
                    r4 = this;
                    java.lang.String r0 = "infiniComposer"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "shortVideoContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r2 = "live_publish_model"
                    if (r5 == 0) goto L57
                    boolean r1 = r5.hasExtra(r2)
                    r0 = 1
                    if (r1 != r0) goto L57
                    java.io.Serializable r3 = r5.getSerializableExtra(r2)
                    boolean r0 = r3 instanceof com.ss.ugc.aweme.live.LiveModel
                    if (r0 == 0) goto L57
                    com.ss.ugc.aweme.live.LiveModel r3 = (com.ss.ugc.aweme.live.LiveModel) r3
                L1f:
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LIZIZ
                    r0.setLiveModel(r3)
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LIZIZ
                    X.C750090TNs.LIZ(r0)
                    if (r3 == 0) goto L56
                    java.lang.String r0 = r3.getPublicMissionParam()
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto L56
                    java.lang.String r2 = r3.getPublicMissionParam()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LIZIZ
                    com.ss.ugc.aweme.creative.PublishModel r1 = r0.getPublishModel()
                    java.lang.String r0 = "getPublishModel(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    X.C757470Tgk.LIZJ(r2, r1)
                    java.lang.String r1 = r3.getPublicMissionParam()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LIZIZ
                    X.C757470Tgk.LIZ(r0, r1)
                L56:
                    return r3
                L57:
                    r3 = 0
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C750080TNr.LIZIZ(android.content.Intent, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext):java.lang.Object");
            }
        }, new InterfaceC418260GLl(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$38) { // from class: X.0RYE
            public final KFunction<Unit> LIZ;

            {
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$38, "socialDataSetter");
                this.LIZ = creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$38;
            }

            @Override // X.InterfaceC418260GLl
            public final void LIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                ((Function1) this.LIZ).invoke(shortVideoContext.getSocialData());
            }
        }, new InterfaceC418260GLl(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$40, mutablePropertyReference0Impl33) { // from class: X.0RYj
            public final KMutableProperty0<PublishExternalModel> LIZ;
            public final KFunction<Unit> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl33, "publishExternalModelSetter");
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$40, "publishModelSetter");
                this.LIZ = mutablePropertyReference0Impl33;
                this.LIZIZ = creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$40;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v4, types: [android.os.Parcelable] */
            @Override // X.InterfaceC418260GLl
            public final void LIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                this.LIZ.set(shortVideoContext.j5);
                PublishModel publishModel = shortVideoContext.getPublishModel();
                Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
                PublishModel publishModelLIZIZ = new C755540Tdd(publishModel).LIZIZ(shortVideoContext);
                PublishModel parcelableExtra = null;
                if (intent != null) {
                    parcelableExtra = intent.getParcelableExtra("extra_publish_model");
                }
                if ((parcelableExtra instanceof PublishModel) && parcelableExtra != null) {
                    publishModelLIZIZ = parcelableExtra;
                }
                ((Function1) this.LIZIZ).invoke(publishModelLIZIZ);
            }
        }, new AbstractC701860RYf<EditPermissionModel>(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$41) { // from class: X.0RYe
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((FunctionReferenceImpl) creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$41);
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$41, "creationPropertySetter");
            }

            @Override // X.AbstractC701860RYf
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                return C701620RXh.LIZLLL(shortVideoContext);
            }
        }, new InterfaceC418260GLl(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$42, mutablePropertyReference0Impl34, mutablePropertyReference0Impl35) { // from class: X.0RaV
            public final KFunction<Unit> LIZ;
            public final KMutableProperty0<String> LIZIZ;
            public final KMutableProperty0<String> LIZJ;

            {
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$42, "commerceModelSetter");
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl34, "nationalTaskIdSetter");
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl35, "tagIdSetter");
                this.LIZ = creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$42;
                this.LIZIZ = mutablePropertyReference0Impl34;
                this.LIZJ = mutablePropertyReference0Impl35;
            }

            @Override // X.InterfaceC418260GLl
            public final void LIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                Function1 function1 = (Function1) this.LIZ;
                CommerceModel commerceModel = shortVideoContext.L0;
                ShareContext shareContextLIZ = C0RYN.LIZ(intent, shortVideoContext);
                if (shareContextLIZ != null) {
                    CommerceModel commerceModelMicroAppModelConvert2CommerceData = C2268221DjV.LIZ().getCommerceService().microAppModelConvert2CommerceData(shareContextLIZ.mMicroAppInfo);
                    if (!TextUtils.isEmpty(shareContextLIZ.mAnchorInfo)) {
                        if (commerceModelMicroAppModelConvert2CommerceData == null) {
                            commerceModelMicroAppModelConvert2CommerceData = C2268221DjV.LIZ().getCommerceService().setCommerceDataSource(shareContextLIZ.mAnchorInfo, 4);
                            if (commerceModelMicroAppModelConvert2CommerceData != null) {
                            }
                        }
                        commerceModel = commerceModelMicroAppModelConvert2CommerceData;
                    } else if (commerceModelMicroAppModelConvert2CommerceData != null) {
                        commerceModel = commerceModelMicroAppModelConvert2CommerceData;
                    }
                }
                function1.invoke(commerceModel);
                this.LIZIZ.set(shortVideoContext.V1);
                this.LIZJ.set(shortVideoContext.v2);
            }
        }, new AbstractC701860RYf<EditShareModel>(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$45) { // from class: X.0RYi
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((FunctionReferenceImpl) creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$45);
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$45, "creationPropertySetter");
            }

            @Override // X.AbstractC701860RYf
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                if (intent != null) {
                    return C702560RaN.LJIJ(intent);
                }
                return new EditShareModel();
            }
        }, new AbstractC701860RYf<RecordModel>(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$46) { // from class: X.0RYd
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((FunctionReferenceImpl) creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$46);
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$46, "creationPropertySetter");
            }

            @Override // X.AbstractC701860RYf
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                RecordModel recordModelLJIJJ = shortVideoContext.LJIJJ();
                Intrinsics.checkNotNullExpressionValue(recordModelLJIJJ, "getRecordModel(...)");
                return recordModelLJIJJ;
            }
        }, new AbstractC701870RYg<String>(mutablePropertyReference0Impl36, str) { // from class: X.0Rbb
            public final String LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl36);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl36, "creationPropertySetter");
                Intrinsics.checkNotNullParameter(str, "intentKey");
                this.LIZIZ = str;
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                if (intent != null) {
                    return intent.getStringExtra(this.LIZIZ);
                }
                return null;
            }
        }, new AbstractC701870RYg<String>(mutablePropertyReference0Impl37, str2) { // from class: X.0Rbb
            public final String LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl37);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl37, "creationPropertySetter");
                Intrinsics.checkNotNullParameter(str2, "intentKey");
                this.LIZIZ = str2;
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                if (intent != null) {
                    return intent.getStringExtra(this.LIZIZ);
                }
                return null;
            }
        }, new AbstractC701870RYg<String>(mutablePropertyReference0Impl38, str3) { // from class: X.0Rbb
            public final String LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl38);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl38, "creationPropertySetter");
                Intrinsics.checkNotNullParameter(str3, "intentKey");
                this.LIZIZ = str3;
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                if (intent != null) {
                    return intent.getStringExtra(this.LIZIZ);
                }
                return null;
            }
        }, new AbstractC701870RYg<String>(mutablePropertyReference0Impl39, str4) { // from class: X.0Rbb
            public final String LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mutablePropertyReference0Impl39);
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl39, "creationPropertySetter");
                Intrinsics.checkNotNullParameter(str4, "intentKey");
                this.LIZIZ = str4;
            }

            @Override // X.AbstractC701870RYg
            public final Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                if (intent != null) {
                    return intent.getStringExtra(this.LIZIZ);
                }
                return null;
            }
        });
        final InfiniProjectStickerData projectStickerData = creationData.getEditorData().getProjectStickerData();
        final MutablePropertyReference0Impl mutablePropertyReference0Impl40 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$projectFieldList$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((BaseShortVideoContext) this.receiver).questionInfoModel;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((BaseShortVideoContext) this.receiver).questionInfoModel = (QuestionInfoModel) obj;
            }
        };
        final InfiniAudioModel audioData = creationData.getEditorData().getAudioData();
        final MutablePropertyReference0Impl mutablePropertyReference0Impl41 = new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$projectFieldList$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getMainBusinessContext();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setMainBusinessContext((MainBusinessContext) obj);
            }
        };
        final CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$projectFieldList$3 creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$projectFieldList$3 = new CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$projectFieldList$3(creationData);
        final CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$projectFieldList$4 creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$projectFieldList$4 = new CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$projectFieldList$4(creationData);
        ArrayList arrayListArrayListOf2 = CollectionsKt__CollectionsKt.arrayListOf(new InterfaceC418260GLl(projectStickerData, mutablePropertyReference0Impl40) { // from class: X.0T01
            public final InfiniProjectStickerData LIZ;
            public final KMutableProperty0<QuestionInfoModel> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(projectStickerData, "projectStickerData");
                Intrinsics.checkNotNullParameter(mutablePropertyReference0Impl40, "questionInfoSetter");
                this.LIZ = projectStickerData;
                this.LIZIZ = mutablePropertyReference0Impl40;
            }

            /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
            @Override // X.InterfaceC418260GLl
            public final void LIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Serializable serializableExtra;
                InteractStickerStruct interactStickerStruct;
                ShortVideoContext shortVideoContext2;
                String stringExtra;
                String stringExtra2;
                String stringExtra3;
                String stringExtra4;
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                InfiniProjectStickerData infiniProjectStickerData = this.LIZ;
                Serializable serializableExtra2 = null;
                if (intent != null) {
                    serializableExtra = intent.getSerializableExtra("live_notice_struct");
                } else {
                    serializableExtra = null;
                }
                if (!(serializableExtra instanceof InteractStickerStruct) || (interactStickerStruct = (InteractStickerStruct) serializableExtra) == null) {
                    if (intent != null && (shortVideoContext2 = (ShortVideoContext) intent.getParcelableExtra("key_short_video_context")) != null) {
                        interactStickerStruct = shortVideoContext2.v;
                    } else {
                        interactStickerStruct = null;
                    }
                    if (!(interactStickerStruct instanceof InteractStickerStruct)) {
                        interactStickerStruct = null;
                    }
                }
                infiniProjectStickerData.setLiveNoticeStruct(interactStickerStruct);
                if (intent != null) {
                    stringExtra = intent.getStringExtra("sticker_id");
                } else {
                    stringExtra = null;
                }
                infiniProjectStickerData.setMStickerID(stringExtra);
                if (intent != null) {
                    stringExtra2 = intent.getStringExtra("to_user_id");
                } else {
                    stringExtra2 = null;
                }
                infiniProjectStickerData.setImStoryToUserId(stringExtra2);
                if (intent != null) {
                    stringExtra3 = intent.getStringExtra("im_to_user_nick_name");
                } else {
                    stringExtra3 = null;
                }
                infiniProjectStickerData.setImStoryToUserNickname(stringExtra3);
                if (intent == null || (stringExtra4 = intent.getStringExtra("auto_add_text")) == null) {
                    stringExtra4 = "";
                }
                infiniProjectStickerData.setAutoAddText(stringExtra4);
                if (intent != null) {
                    boolValueOf = Boolean.valueOf(intent.hasExtra("extra_interact_area"));
                } else {
                    boolValueOf = null;
                }
                if (C759160TjT.LIZLLL(boolValueOf)) {
                    if (intent != null) {
                        serializableExtra2 = intent.getSerializableExtra("extra_interact_area");
                    }
                    List<? extends InteractStickerStruct> listEmptyList = (List) serializableExtra2;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    infiniProjectStickerData.setExtraInteractArea(listEmptyList);
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                if (intent != null) {
                    Long lValueOf = Long.valueOf(intent.getLongExtra("key_room_id", -1001L));
                    boolean booleanExtra = false;
                    if (intent != null) {
                        booleanExtra = intent.getBooleanExtra("is_first_living", false);
                    }
                    if (lValueOf != null && lValueOf.longValue() != -1001) {
                        InteractStickerStruct interactStickerStruct2 = new InteractStickerStruct();
                        interactStickerStruct2.setType(25);
                        LiveShareInfoStruct liveShareInfoStruct = new LiveShareInfoStruct();
                        liveShareInfoStruct.roomId = lValueOf.longValue();
                        if (booleanExtra) {
                            liveShareInfoStruct.status = 1000;
                        }
                        interactStickerStruct2.liveShareInfo = liveShareInfoStruct;
                        this.LIZ.setLiveTagStruct(interactStickerStruct2);
                    }
                }
                this.LIZIZ.set(shortVideoContext.f12359t);
            }
        }, new InterfaceC418260GLl(audioData) { // from class: X.0RkZ
            public final InfiniAudioModel LIZ;

            {
                Intrinsics.checkNotNullParameter(audioData, "audioData");
                this.LIZ = audioData;
            }

            @Override // X.InterfaceC418260GLl
            public final void LIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                Audio audio;
                String str5;
                String mid;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                InfiniAudioModel infiniAudioModel = this.LIZ;
                ShortVideoSegments shortVideoSegmentsLIZLLL = shortVideoContext.LIZLLL();
                Intrinsics.checkNotNullExpressionValue(shortVideoSegmentsLIZLLL, "getAllShootingSegments(...)");
                EditMusicModel editMusicModelLIZJ = C701620RXh.LIZJ(shortVideoContext, shortVideoSegmentsLIZLLL);
                Audio audio2 = infiniComposer.getAudio();
                if (audio2 != null) {
                    editMusicModelLIZJ.setFirstStickerMusicIds(audio2.getFirstStickerMusicIds());
                    editMusicModelLIZJ.setMMusicRecType(audio2.getMusicRecType());
                    editMusicModelLIZJ.setSelectedFrom(audio2.getSelectedFrom());
                    editMusicModelLIZJ.setPresetMusicSource(audio2.getPresetMusicSource());
                    editMusicModelLIZJ.setImportMusicId(audio2.getImportMusicId());
                    if (shortVideoContext.p != null && shortVideoContext.q != null) {
                        AVMusic preparedMusic = audio2.getPreparedMusic();
                        if (preparedMusic != null) {
                            str5 = preparedMusic.mid;
                        } else {
                            str5 = null;
                        }
                        Music music = shortVideoContext.q;
                        if (music != null) {
                            mid = music.getMid();
                        } else {
                            mid = null;
                        }
                        if (Intrinsics.areEqual(str5, mid) && !Intrinsics.areEqual(audio2.getSelectedFrom(), "edit_page_auto_load")) {
                            editMusicModelLIZJ.setSingleSongMusic(shortVideoContext.p);
                            editMusicModelLIZJ.setSingleSongMergedMusic(shortVideoContext.q);
                        }
                    }
                }
                Creation creation = shortVideoContext.U6;
                if (creation != null && creation.getInfiniEditor() != null) {
                    new C708890Rka(this.LIZ).LIZ(intent, infiniComposer);
                    if (intent != null && intent.getStringExtra("extra_async_load_music_id") != null && (audio = infiniComposer.getAudio()) != null) {
                        audio.setPreparedMusic(null);
                    }
                }
                infiniAudioModel.restoreFromDraft(editMusicModelLIZJ);
            }
        }, new InterfaceC418260GLl(mutablePropertyReference0Impl41, creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$projectFieldList$3, creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$projectFieldList$4) { // from class: X.0RaL
            public final KMutableProperty0<MainBusinessContext> LIZ;
            public final KFunction<EditContextModel> LIZIZ;
            public final KFunction<EditReportModel> LIZJ;

            {
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$projectFieldList$3, "editContextModel");
                Intrinsics.checkNotNullParameter(creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$projectFieldList$4, "editReportModel");
                this.LIZ = mutablePropertyReference0Impl41;
                this.LIZIZ = creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$projectFieldList$3;
                this.LIZJ = creationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$projectFieldList$4;
            }

            @Override // X.InterfaceC418260GLl
            public final void LIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
                MainBusinessContext mainBusinessContext;
                Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                try {
                    KMutableProperty0<MainBusinessContext> kMutableProperty0 = this.LIZ;
                    if (kMutableProperty0 != null) {
                        mainBusinessContext = kMutableProperty0.get();
                    } else {
                        mainBusinessContext = null;
                    }
                    C0RYK.LIZ(mainBusinessContext, (EditContextModel) ((Function0) this.LIZIZ).invoke(), (EditReportModel) ((Function0) this.LIZJ).invoke());
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.lau.ada.inf146", "fil1credmod", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(arrayListArrayListOf);
        arrayList.addAll(arrayListArrayListOf2);
        return arrayList;
    }
}
