package com.ss.android.ugc.aweme.tools.infini.serviceimpl;

import X.AbstractC2274651Dts;
import X.C0GJR;
import X.C0GJT;
import X.C0GJY;
import X.C0SFV;
import X.C0SIZ;
import X.C0T5L;
import X.C0T5T;
import X.C0TDB;
import X.C0TEH;
import X.C0TOG;
import X.C0TSO;
import X.C0TWZ;
import X.C1776250wDM;
import X.C1FTD;
import X.C1G59;
import X.C20726415wp;
import X.C2268221DjV;
import X.C2273661DsH;
import X.C2276561Dwx;
import X.C500380Jd3;
import X.C535410KsS;
import X.C717970RzE;
import X.C722060SDx;
import X.C723090SHw;
import X.C745360T5n;
import X.C747190TCo;
import X.C748930TJg;
import X.C748950TJi;
import X.C749170TKe;
import X.C753190TZq;
import X.C756900Tfp;
import X.C760450TlY;
import X.C761960Tnz;
import X.InterfaceC418260GLl;
import X.InterfaceC545290LKa;
import X.InterfaceC709770Rm0;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC744940T3x;
import X.InterfaceC753170TZo;
import Y.ACallableS405S0100000_18;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLELivePhotoType;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.newmoment.NewMomentEnterEditParam;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.privacy.publish.UpdateAdvanceWhenPermissionAdjustToPublish;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.RecordMicrophoneOpt;
import com.ss.android.ugc.aweme.property.ToolsVqMobUpdate;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.selectframe.InfiniSelectFrameEditParams;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequestKt;
import com.ss.android.ugc.aweme.setting.EnableVideoOldDraftToInfiniEdit;
import com.ss.android.ugc.aweme.setting.performance.PublishPrivacyParamsOpt;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverEditResUtils;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.StartPublishPageFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.intentdata.OldIntentData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.toolbar.ToolbarSceneV3;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarScene;
import com.ss.android.ugc.aweme.tools.infini.compile.InfiniComposerCompileHelper;
import com.ss.android.ugc.aweme.tools.infini.core.AddBaseEditGroupScene;
import com.ss.android.ugc.aweme.tools.infini.core.CreationInfiniEditActivity;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniPackDelegateOld;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniPreviewPageScene;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniPreviewPageV2Scene;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniProjectDelegateNew;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniProjectLegacyKt;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.aweme.tools.infini.core.project.EditKitProjectOptimized;
import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.tools.infini.datadiff.InfiniDataDiffServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.imageadjust.InfiniImageAdjustScene;
import com.ss.android.ugc.aweme.tools.infini.launch.CreationModelFillAdapterListKt;
import com.ss.android.ugc.aweme.tools.infini.moment.change.InfiniMomentEditActivity;
import com.ss.android.ugc.aweme.tools.infini.moment.change.InfiniMomentEditParams;
import com.ss.android.ugc.aweme.tools.infini.music.change.InfiniChangeMusicActivity;
import com.ss.android.ugc.aweme.tools.infini.music.change.InfiniChangeMusicParams;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceScene;
import com.ss.android.ugc.aweme.tools.infini.previewv2.PublishSupportPreviewV2;
import com.ss.android.ugc.aweme.tools.infini.selectframe.InfiniSelectFrameActivity;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.utils.EditLayoutViewIds;
import com.ss.android.ugc.aweme.tools.infini.utils.EditNitaView;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS0S1400100_9;
import kotlin.jvm.internal.ALambdaS21S0000100_16;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.ALambdaS9S0101100_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes11.dex */
public final class CreativeInfiniServiceImpl implements InterfaceC753170TZo {
    @Override // X.InterfaceC753170TZo
    public final boolean LJJ() {
        return RecordMicrophoneOpt.LIZ();
    }

    @Override // X.InterfaceC753170TZo
    public final Pair<Integer, Integer> LJJIFFI() {
        return C2276561Dwx.LIZJ(false);
    }

    @Override // X.InterfaceC753170TZo
    public final Map<Integer, String> LJJIIZ() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2e11), InfiniImageAdjustScene.class.toString()), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2e0b), InfiniBottomBarScene.class.toString()), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2e10), C761960Tnz.class.toString()), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2e0e), InfiniMusicEntranceScene.class.toString()), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d02b8), "ToolBarItemViewV3"), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d034d), ToolbarSceneV3.class.toString()));
    }

    @Override // X.InterfaceC753170TZo
    public final void addNitaView() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Nita nita = Nita.INSTANCE;
        int iLIZ = EditLayoutViewIds.LIZ("scene_infini_edit_root");
        nita.getClass();
        if (!Nita.LJIIJJI(iLIZ, null, "EditNitaViewTag")) {
            Nita.LJ(null, "EditNitaViewTag");
            Nita.LJIIZILJ("EditNitaViewTag");
            nita.addNitaView(new EditNitaView());
            nita.preCreateView("EditNitaViewTag", 1, null);
            ToolsLogUtil.i(C1776250wDM.LIZIZ, "EditNitaViewInflater", "preCreateNitaView");
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preCreateNitaView duration=");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        ToolsLogUtil.i(c1776250wDM, "EditNitaViewInflater", StringBuilderCache.release(sb));
    }

    public static void LJJJJIZL(long j) {
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_edit_first_frame", new ALambdaS21S0000100_16(j, 25));
    }

    @Override // X.InterfaceC753170TZo
    public final InfiniDataDiffServiceImpl LJIIJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        return new InfiniDataDiffServiceImpl(creationData);
    }

    @Override // X.InterfaceC753170TZo
    public final List<InterfaceC545290LKa> LJIJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        return CreationModelFillAdapterListKt.LIZ(creationData);
    }

    @Override // X.InterfaceC753170TZo
    public final boolean LJJII(InfiniPackData pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        return StringExtKt.isNotNullOrEmpty(CoverExtKt.LJIIIZ(pack));
    }

    @Override // X.InterfaceC753170TZo
    public final List<InterfaceC418260GLl> LJJIIJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        return CreationModelFillAdapterListKt.LIZIZ(creationData);
    }

    @Override // X.InterfaceC753170TZo
    public final File getPublishFileDirPathWithCover(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return NewCoverEditResUtils.LJFF(creationId);
    }

    @Override // X.InterfaceC753170TZo
    public final String LJIILLIIL(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIZILJ(creationId).getAbsolutePath());
        sb.append(File.separator);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC753170TZo
    public final File LJIIZILJ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return C2268221DjV.LIZ().LJJIJL().LIZ(creationId, DraftResourceType.NATIVE_TEXT);
    }

    @Override // X.InterfaceC753170TZo
    public final File LJJIJIIJI(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return C2268221DjV.LIZ().LJJIJL().LIZ(creationId, DraftResourceType.ROOT);
    }

    @Override // X.InterfaceC753170TZo
    public final String LJJIZ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJJIJIIJI(creationId).getAbsolutePath());
        sb.append(File.separator);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC753170TZo
    public final String LIZJ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJJIJL().LIZ(creationId, DraftResourceType.INFINI_SAVE_LOCAL).getAbsolutePath());
        sb.append(File.separator);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC753170TZo
    public final String LJII(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJJIJL().LIZ(creationId, DraftResourceType.INFINI_PREVIEW).getAbsolutePath());
        sb.append(File.separator);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC753170TZo
    public final String LJIIL(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJJIJL().LIZ(creationId, DraftResourceType.INFINI_PUBLISH).getAbsolutePath());
        sb.append(File.separator);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0SIZ] */
    @Override // X.InterfaceC753170TZo
    public final C0SIZ LJJIIZI(InfiniPackData infiniPackData) {
        InterfaceC741680SwN infiniPackDelegateOld;
        Intrinsics.checkNotNullParameter(infiniPackData, "infiniPackData");
        if (EditKitProjectOptimized.LIZ()) {
            C760450TlY c760450TlYLIZIZ = InfiniProjectLegacyKt.LIZIZ();
            int i = InfiniProjectDelegateNew.LIZIZ;
            InfiniProjectDelegateNew.Companion.LIZ();
            infiniPackDelegateOld = new InfiniPack(c760450TlYLIZIZ, infiniPackData, null).LIZLLL;
        } else {
            infiniPackDelegateOld = new InfiniPackDelegateOld(infiniPackData, null);
        }
        return new C0SFV(infiniPackDelegateOld) { // from class: X.0SIZ
            public final InterfaceC741680SwN LIZ;

            @Override // X.C0SFV
            public final int getCanvasVideoHeight() {
                return this.LIZ.getData().getSyntheticData().getCanvasHeightOnSurface();
            }

            @Override // X.C0SFV
            public final int getCanvasVideoWidth() {
                return this.LIZ.getData().getSyntheticData().getCanvasWidthOnSurface();
            }

            @Override // X.C0SFV
            public final int getCompileVideoHeight() {
                return this.LIZ.getData().getSyntheticData().getPreviewDrawHeight();
            }

            @Override // X.C0SFV
            public final int getCompileVideoWidth() {
                return this.LIZ.getData().getSyntheticData().getPreviewDrawWidth();
            }

            {
                Intrinsics.checkNotNullParameter(infiniPackDelegateOld, "infiniPack");
                this.LIZ = infiniPackDelegateOld;
            }

            @Override // X.C0SFV
            public final int getSourceVideoHeight(boolean z) {
                if (z) {
                    return this.LIZ.getData().getSyntheticData().getPreviewDrawHeight();
                }
                return this.LIZ.getData().getSyntheticData().getOriginalHeightOnSurface();
            }

            @Override // X.C0SFV
            public final int getSourceVideoWidth(boolean z) {
                if (z) {
                    return this.LIZ.getData().getSyntheticData().getPreviewDrawWidth();
                }
                return this.LIZ.getData().getSyntheticData().getOriginalWidthOnSurface();
            }

            @Override // X.C0SFV
            public final void updateCompiledSize(boolean z, boolean z2) {
                this.LIZ.LIZ(false);
            }
        };
    }

    @Override // X.InterfaceC753170TZo
    public final String LJJJ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJJIJL().LIZ(creationId, DraftResourceType.INFINI_CONCURRENT_UPLOAD).getAbsolutePath());
        sb.append(File.separator);
        return StringBuilderCache.release(sb);
    }

    public static void LJJJJ(CreationData creationData) {
        String shootWay;
        EditPermissionModel editPermissionModel;
        C747190TCo publishAdvanceSettingManagerProxy;
        C747190TCo publishAdvanceSettingManagerProxy2;
        int iLIZ;
        EditReportModel editReportModel;
        Lazy lazy = PublishPrivacyParamsOpt.LIZ;
        if (creationData != null && (editReportModel = creationData.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        if (PublishPrivacyParamsOpt.LIZ(shootWay)) {
            if (creationData != null) {
                if (C0TEH.LIZ(creationData)) {
                    AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.DRAFT_LAUNCH_CHECK_AND_ADJUST;
                    String creationId = creationData.getEditContextModel().getCreationId();
                    if (creationId == null) {
                        creationId = C500380Jd3.LIZ();
                    }
                    C745360T5n c745360T5n = new C745360T5n(awemePermissionDependScene, creationId);
                    EditPermissionModel editPermissionModel2 = creationData.getEditPermissionModel();
                    Intrinsics.checkNotNullExpressionValue(editPermissionModel2, "getEditPermissionModel(...)");
                    int iLJ = C748930TJg.LJ(c745360T5n, editPermissionModel2);
                    Integer numLJFF = C748930TJg.LJFF(c745360T5n, creationData.getQuickStoryModel());
                    if (numLJFF == null || iLJ != numLJFF.intValue()) {
                        AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.DRAFT_LAUNCH_CHECK;
                        String creationId2 = creationData.getEditContextModel().getCreationId();
                        if (creationId2 == null) {
                            creationId2 = C500380Jd3.LIZ();
                        }
                        C1FTD c1ftd = new C1FTD(awemePermissionModifierTag, creationId2, C535410KsS.LIZ("draft_launch_check_and_adjust"));
                        C748950TJi c748950TJi = C748950TJi.LIZIZ;
                        Integer numLJFF2 = C748930TJg.LJFF(c745360T5n, creationData.getQuickStoryModel());
                        EditPermissionModel editPermissionModel3 = creationData.getEditPermissionModel();
                        Intrinsics.checkNotNullExpressionValue(editPermissionModel3, "getEditPermissionModel(...)");
                        c748950TJi.LJFF(c1ftd, numLJFF2, Integer.valueOf(C748930TJg.LJ(c745360T5n, editPermissionModel3)), creationData.getEditReportModel().getShootWay());
                        Integer numLJFF3 = C748930TJg.LJFF(c745360T5n, creationData.getQuickStoryModel());
                        if (numLJFF3 != null) {
                            iLIZ = numLJFF3.intValue();
                        } else {
                            iLIZ = C0TSO.LIZ(false);
                        }
                        EditPermissionModel editPermissionModel4 = creationData.getEditPermissionModel();
                        Intrinsics.checkNotNullExpressionValue(editPermissionModel4, "getEditPermissionModel(...)");
                        C748930TJg.LJIIJ(iLIZ, c1ftd, editPermissionModel4);
                        C748930TJg.LJIIJJI(iLIZ, c1ftd, creationData.getQuickStoryModel());
                        EditPermissionModel editPermissionModel5 = creationData.getEditPermissionModel();
                        Intrinsics.checkNotNullExpressionValue(editPermissionModel5, "getEditPermissionModel(...)");
                        C748930TJg.LJI(c1ftd, editPermissionModel5, C748930TJg.LIZJ(c745360T5n, creationData.getQuickStoryModel()));
                        return;
                    }
                    return;
                }
                EditPermissionModel editPermissionModel6 = creationData.getEditPermissionModel();
                Intrinsics.checkNotNullExpressionValue(editPermissionModel6, "getEditPermissionModel(...)");
                if (!PrivacyPermissionService.LIZIZ.LJJJJIZL(Integer.valueOf(C0TDB.LIZJ(editPermissionModel6, AwemePermissionDependScene.PERMISSION_TYPE_JUDGE, C0TDB.LJIILIIL(creationData)))) || !Intrinsics.areEqual(creationData.getQuickStoryModel().is24Story(), Boolean.TRUE)) {
                    return;
                }
                EditPermissionModel editPermissionModel7 = creationData.getEditPermissionModel();
                if (editPermissionModel7 != null) {
                    AwemePermissionModifierTag awemePermissionModifierTag2 = AwemePermissionModifierTag.DRAFT_LAUNCH_CHECK;
                    String creationId3 = creationData.getEditContextModel().getCreationId();
                    if (creationId3 == null) {
                        creationId3 = C500380Jd3.LIZ();
                    }
                    C0TDB.LJIIL(new C1FTD(awemePermissionModifierTag2, creationId3, null), editPermissionModel7);
                }
                if (((Boolean) UpdateAdvanceWhenPermissionAdjustToPublish.LIZ.getValue()).booleanValue() && (publishAdvanceSettingManagerProxy2 = PrivacyPermissionService.LIZIZ.getPublishAdvanceSettingManagerProxy()) != null) {
                    publishAdvanceSettingManagerProxy2.LIZLLL(creationData);
                }
                C1G59.LJIILIIL(C20726415wp.LIZIZ, "adjustPermission_paramsOpt: adjust permission to public and clean advance");
                return;
            }
            return;
        }
        if (creationData != null) {
            EditPermissionModel editPermissionModel8 = creationData.getEditPermissionModel();
            Intrinsics.checkNotNullExpressionValue(editPermissionModel8, "getEditPermissionModel(...)");
            if (PrivacyPermissionService.LIZIZ.LJJJJL(Integer.valueOf(C0TDB.LIZJ(editPermissionModel8, AwemePermissionDependScene.PERMISSION_TYPE_JUDGE, C0TDB.LJIILIIL(creationData))))) {
                EditPermissionModel editPermissionModel9 = creationData.getEditPermissionModel();
                if (editPermissionModel9 != null) {
                    AwemePermissionModifierTag awemePermissionModifierTag3 = AwemePermissionModifierTag.DRAFT_LAUNCH_CHECK;
                    String creationId4 = creationData.getEditContextModel().getCreationId();
                    if (creationId4 == null) {
                        creationId4 = C500380Jd3.LIZ();
                    }
                    C0TDB.LJIIL(new C1FTD(awemePermissionModifierTag3, creationId4, null), editPermissionModel9);
                }
                if (((Boolean) UpdateAdvanceWhenPermissionAdjustToPublish.LIZ.getValue()).booleanValue() && (publishAdvanceSettingManagerProxy = PrivacyPermissionService.LIZIZ.getPublishAdvanceSettingManagerProxy()) != null) {
                    publishAdvanceSettingManagerProxy.LIZLLL(creationData);
                }
                C1G59.LJIILIIL(C20726415wp.LIZIZ, "adjustPermission: adjust permission to public and clean advance");
                return;
            }
        }
        if (!((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().isDataFriendsDailyPermissionIllegal(creationData) || creationData == null || (editPermissionModel = creationData.getEditPermissionModel()) == null) {
            return;
        }
        AwemePermissionModifierTag awemePermissionModifierTag4 = AwemePermissionModifierTag.DRAFT_LAUNCH_CHECK;
        String creationId5 = creationData.getEditContextModel().getCreationId();
        if (creationId5 == null) {
            creationId5 = C500380Jd3.LIZ();
        }
        C0TDB.LJIIJJI(new C1FTD(awemePermissionModifierTag4, creationId5, null), editPermissionModel);
    }

    @Override // X.InterfaceC753170TZo
    public final List LJIIIZ(CreationData creationData, AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        return C0TOG.LIZ(creationData, awemeDraft);
    }

    @Override // X.InterfaceC753170TZo
    public final boolean LJIILIIL(InterfaceC744940T3x dataProvider, CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        return C749170TKe.LIZ(dataProvider, creationData);
    }

    @Override // X.InterfaceC753170TZo
    public final InfiniComposerCompileHelper LJIJJLI(InfiniComposer infiniComposer, List usedAssetIDs) {
        Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
        Intrinsics.checkNotNullParameter(usedAssetIDs, "usedAssetIDs");
        return new InfiniComposerCompileHelper(infiniComposer, usedAssetIDs);
    }

    @Override // X.InterfaceC753170TZo
    public final InterfaceC744940T3x LJJIJ(CreationData creationData, int i) {
        return C2268221DjV.LIZ().LJIIJJI().LJIIZILJ(creationData, i);
    }

    @Override // X.InterfaceC753170TZo
    public final InterfaceC744940T3x LJJJI(VideoPublishEditModel videoPublishEditModel, CreationData creationData) {
        return C2268221DjV.LIZ().LJIIJJI().LIZIZ(videoPublishEditModel, creationData);
    }

    @Override // X.InterfaceC753170TZo
    public final File LJI(String creationId, DraftResourceType draftResourceType) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(draftResourceType, "draftResourceType");
        return C2268221DjV.LIZ().LJJIJL().LIZ(creationId, draftResourceType);
    }

    @Override // X.InterfaceC753170TZo
    public final boolean LJIIIIZZ(Activity activity, AbstractC2274651Dts abstractC2274651Dts) {
        if (C2268221DjV.LIZ().LJJLJLI().LIZ(activity, abstractC2274651Dts)) {
            return true;
        }
        return activity instanceof InfiniEditActivity;
    }

    @Override // X.InterfaceC753170TZo
    public final void LJIL(PackComposer packComposer, InfiniPackData packData) {
        Intrinsics.checkNotNullParameter(packComposer, "packComposer");
        Intrinsics.checkNotNullParameter(packData, "packData");
        if (EditKitProjectOptimized.LIZ()) {
            C760450TlY c760450TlYLIZIZ = InfiniProjectLegacyKt.LIZIZ();
            int i = InfiniProjectDelegateNew.LIZIZ;
            InfiniProjectDelegateNew.Companion.LIZ();
            InfiniPack infiniPack = new InfiniPack(c760450TlYLIZIZ, packData, null);
            infiniPack.LJJJI(packComposer, C2276561Dwx.LIZIZ(infiniPack.LIZJ));
            return;
        }
        InfiniPackDelegateOld infiniPackDelegateOld = new InfiniPackDelegateOld(packData, null);
        infiniPackDelegateOld.LJJJI(packComposer, C2276561Dwx.LIZIZ(infiniPackDelegateOld.LIZ));
    }

    @Override // X.InterfaceC753170TZo
    public final String LJJIJIL(String creationId, DraftResourceType draftResourceType) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(draftResourceType, "draftResourceType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJI(creationId, draftResourceType).getAbsolutePath());
        sb.append(File.separator);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC753170TZo
    public final String LJIJI(InfiniPackData pack, boolean z) {
        boolean z2;
        Long lValueOf;
        NLETrack nLETrackLJJJLL;
        NLETrackSlot next;
        NLEResType nLEResTypeLJIIIIZZ;
        boolean z3;
        NLEResourceAV aVFile;
        NLEResType nLEResTypeLJIIIIZZ2;
        boolean z4;
        NLEResourceAV aVFile2;
        NLEResType nLEResTypeLJIIIIZZ3;
        boolean z5;
        boolean z6;
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (InfiniPackDataReviewerExtKt.LJJJLZIJ(pack) && !InfiniPackDataReviewerExtKt.LJJLIIIJJI(pack)) {
            String nleString = pack.getNleString();
            if (nleString != null && nleString.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                NLEEditor nLEEditor = new NLEEditor();
                nLEEditor.LJIILIIL(pack.getNleString());
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                NLETrack nLETrackLJJJLL2 = nLEEditor.LJIIIZ().LJJJLL();
                NLETrackSlot nLETrackSlot = null;
                if (nLETrackLJJJLL2 != null) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJJLL2.LJJLIIIJLLLLLLLZ();
                    if (arrayListLJJLIIIJLLLLLLLZ != null) {
                        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
                        int i = 0;
                        int i2 = 0;
                        while (it.hasNext()) {
                            NLETrackSlot next2 = it.next();
                            NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next2.LJJLIIIJILLIZJL());
                            if (nLESegmentVideoDynamicCast != null) {
                                NLEResourceAV aVFile3 = nLESegmentVideoDynamicCast.getAVFile();
                                if (aVFile3 != null) {
                                    nLEResTypeLJIIIIZZ3 = aVFile3.LJIIIIZZ();
                                } else {
                                    nLEResTypeLJIIIIZZ3 = null;
                                }
                                if (nLEResTypeLJIIIIZZ3 == NLEResType.VIDEO) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (nLEResTypeLJIIIIZZ3 == NLEResType.IMAGE) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (z5) {
                                    i++;
                                }
                                if (z6) {
                                    i2++;
                                }
                                if (z5) {
                                    next2.LJLIIIL(NLELivePhotoType.LIVE_UNKOWN);
                                }
                                if (z5 && i > 1) {
                                    Intrinsics.checkNotNull(next2);
                                    linkedHashSet.add(next2);
                                }
                                if (z6 && i2 > 1) {
                                    Intrinsics.checkNotNull(next2);
                                    linkedHashSet.add(next2);
                                }
                            }
                        }
                    }
                    nLETrackLJJJLL2.LJLJJI();
                }
                CoverClipParams pickFrameInfo = pack.getCoverModel().getPickFrameInfo();
                if (pickFrameInfo != null) {
                    lValueOf = Long.valueOf(pickFrameInfo.getPreviewCoverStartTimeInMilliseconds());
                } else {
                    lValueOf = null;
                }
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[modifyNLEStringForChooseCove] coverTime:");
                sb.append(lValueOf);
                sb.append(" isSlides:");
                sb.append(z);
                StringBuilderCache.release(sb);
                C1G59.LJFF(c1776250wDM, "LivePhotoUtils");
                if (z && lValueOf != null && (nLETrackLJJJLL = nLEEditor.LJIIIZ().LJJJLL()) != null) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = nLETrackLJJJLL.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                    Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            NLESegmentVideo nLESegmentVideoDynamicCast2 = NLESegmentVideo.dynamicCast((NLENode) next.LJJLIIIJILLIZJL());
                            if (nLESegmentVideoDynamicCast2 != null && (aVFile2 = nLESegmentVideoDynamicCast2.getAVFile()) != null) {
                                nLEResTypeLJIIIIZZ2 = aVFile2.LJIIIIZZ();
                            } else {
                                nLEResTypeLJIIIIZZ2 = null;
                            }
                            if (nLEResTypeLJIIIIZZ2 == NLEResType.IMAGE) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    NLETrackSlot nLETrackSlot2 = next;
                    if (nLETrackSlot2 != null) {
                        if (lValueOf.longValue() >= nLETrackSlot2.LJIIJJI() / 1000) {
                            nLETrackSlot2.setEnable(true);
                            NLESegmentVideo nLESegmentVideoDynamicCast3 = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot2.LJJLIIIJILLIZJL());
                            long timeClipEnd = (nLESegmentVideoDynamicCast3.getTimeClipEnd() - nLESegmentVideoDynamicCast3.getTimeClipStart()) / 3;
                            nLETrackSlot2.LJJIJLIJ(0L);
                            nLESegmentVideoDynamicCast3.setTimeClipEnd(nLESegmentVideoDynamicCast3.getTimeClipStart() + timeClipEnd);
                            nLETrackSlot2.LJJIII(nLETrackSlot2.LJIIJJI() + timeClipEnd);
                            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ3 = nLETrackLJJJLL.LJJLIIIJLLLLLLLZ();
                            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ3, "getSlots(...)");
                            Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ3.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                NLETrackSlot next3 = it3.next();
                                NLESegmentVideo nLESegmentVideoDynamicCast4 = NLESegmentVideo.dynamicCast((NLENode) next3.LJJLIIIJILLIZJL());
                                if (nLESegmentVideoDynamicCast4 != null && (aVFile = nLESegmentVideoDynamicCast4.getAVFile()) != null) {
                                    nLEResTypeLJIIIIZZ = aVFile.LJIIIIZZ();
                                } else {
                                    nLEResTypeLJIIIIZZ = null;
                                }
                                if (nLEResTypeLJIIIIZZ == NLEResType.VIDEO) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    nLETrackSlot = next3;
                                    break;
                                }
                            }
                            NLETrackSlot nLETrackSlot3 = nLETrackSlot;
                            if (nLETrackSlot3 != null) {
                                nLETrackSlot3.LJJIJLIJ(nLETrackSlot2.LIZIZ());
                                nLETrackSlot3.LJJIII(nLETrackSlot3.LJIIJJI() + nLETrackSlot3.getDuration());
                            }
                        }
                    }
                    nLETrackLJJJLL.LJLJJI();
                }
                nLEEditor.LIZJ();
                nLEEditor.LJFF();
                try {
                    String strLJIIZILJ = nLEEditor.LJIIZILJ();
                    Intrinsics.checkNotNull(strLJIIZILJ);
                    return strLJIIZILJ;
                } finally {
                    nLEEditor.LIZLLL();
                }
            }
        }
        String nleString2 = pack.getNleString();
        if (nleString2 == null) {
            return "";
        }
        return nleString2;
    }

    @Override // X.InterfaceC753170TZo
    public final InfiniEditTextPanelComponent LJFF(int i, ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        return new InfiniEditTextPanelComponent(diContainer, parentScene);
    }

    @Override // X.InterfaceC753170TZo
    public final void LJJIJLIJ(Activity activity, InfiniComposer composer, CreationData creationData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(composer, "composer");
        LIZIZ(activity, composer, creationData);
    }

    @Override // X.InterfaceC753170TZo
    @Deprecated(message = "接口废弃", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.shortvideo.navigation.CameraClientNavigator.openEditPage", imports = {}))
    public final void LIZIZ(Activity activity, InfiniComposer composer, CreationData creationData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(composer, "composer");
        C756900Tfp.LIZ().LJIILLIIL(new C753190TZq(activity, creationData, composer, null, null, false, 120));
    }

    @Override // X.InterfaceC753170TZo
    public final void LJJI(Activity activity, InfiniComposer composer, VideoQualityParams videoQualityParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(videoQualityParams, "videoQualityParams");
        LJIILL(activity, composer, null, videoQualityParams);
    }

    public static final void LJJJJI(AwemeDraft awemeDraft, int i, long j) {
        if (EnableVideoOldDraftToInfiniEdit.INSTANCE.isEnable()) {
            if (awemeDraft != null && awemeDraft.LLJILLL()) {
            }
            CreativeMonitorExperiment.LJII("tools_legacy_draft_upgrade_infini", new ALambdaS9S0101100_9(awemeDraft, i, j, 1));
        } else if (awemeDraft == null) {
            return;
        }
        if (awemeDraft.LLJILLL() || !awemeDraft.LLJILJILJ()) {
            return;
        }
        CreativeMonitorExperiment.LJII("tools_legacy_draft_upgrade_infini", new ALambdaS9S0101100_9(awemeDraft, i, j, 1));
    }

    @Override // X.InterfaceC753170TZo
    public final void LJJIIJZLJL(Activity activity, InfiniComposer composer, CreationData creationData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(composer, "composer");
        creationData.setFromDraft(false);
        creationData.getUiConfigData().setShowRetainPopup(Boolean.FALSE);
        InfiniChangeMusicParams infiniChangeMusicParams = new InfiniChangeMusicParams(creationData, composer);
        Intent intent = new Intent(activity, (Class<?>) InfiniChangeMusicActivity.class);
        intent.putExtra("key_params", infiniChangeMusicParams);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIIIZZ(activity, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
        activity.overridePendingTransition(0, 0);
    }

    @Override // X.InterfaceC753170TZo
    public final void LIZ(Context context, CreationData creationData, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intent intent = new Intent(context, (Class<?>) InfiniEditActivity.class);
        if (!((Activity) context).isFinishing()) {
            intent.putExtra("creation_id", creationData.getEditContextModel().getCreationId());
            intent.putExtra("creation_data", (Parcelable) creationData);
            if (EnableLargeTransaction.LIZ()) {
                if (i != -1) {
                    LargeTransaction.LIZ.getClass();
                    LargeTransaction.LJIIJ(i, (Activity) context, intent, false);
                } else {
                    LargeTransaction.LIZ.getClass();
                    LargeTransaction.LJIIIIZZ(context, intent, false);
                }
            } else if (i != -1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intent, i);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
            ((Activity) context).overridePendingTransition(0, 0);
        }
    }

    @Override // X.InterfaceC753170TZo
    public final void LJJIJIIJIL(Activity activity, InfiniSelectFrameEditParams params, Integer num) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intent intent = new Intent(activity, (Class<?>) InfiniSelectFrameActivity.class);
        intent.putExtra("key_params", params);
        if (EnableLargeTransaction.LIZ()) {
            if (num != null) {
                LargeTransaction largeTransaction = LargeTransaction.LIZ;
                int iIntValue = num.intValue();
                largeTransaction.getClass();
                LargeTransaction.LJIIJ(iIntValue, activity, intent, false);
                return;
            }
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIIIZZ(activity, intent, false);
            return;
        }
        if (num != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, num.intValue());
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
    }

    @Override // X.InterfaceC753170TZo
    public final void LIZLLL(FragmentActivity activity, NewMomentEnterEditParam param, ShortVideoContext shortVideoContext) {
        String str;
        EditReportModel editReportModel;
        String str2;
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        String filePath = param.getFilePath();
        if (filePath == null) {
            return;
        }
        FeatureConfig featureConfig = CreationDslKt.featureConfig(new ALambdaS922S0100000_38(param, 952));
        CreationData creationData = new CreationData();
        creationData.setFeatureConfig(featureConfig);
        EditContextModel editContextModel = creationData.getEditContextModel();
        if (shortVideoContext != null) {
            str = shortVideoContext.F;
        } else {
            str = null;
        }
        editContextModel.setCreationId(str);
        if (shortVideoContext != null) {
            editReportModel = shortVideoContext.getEditReportModel();
        } else {
            editReportModel = null;
        }
        creationData.setEditReportModel(editReportModel);
        creationData.getEditReportModel().setShootWay("close_friends_moment");
        creationData.getEditReportModel().setFlashMobStruct(null);
        creationData.getEditReportModel().setFlashMobExtraData(null);
        EditReportModel editReportModel2 = creationData.getEditReportModel();
        NewMomentEnterEditParam momentModel = creationData.getMomentModel();
        if (momentModel != null && momentModel.isFromUpload()) {
            str2 = "upload";
        } else {
            str2 = "shoot";
        }
        editReportModel2.setContentSource(str2);
        InfiniShootModel shootModel = creationData.getShootModel();
        if (shortVideoContext != null) {
            i = shortVideoContext.x2;
        } else {
            i = 26;
        }
        shootModel.setShootMode(i);
        creationData.getEditReportModel().setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack("//studio/create/?shoot_way=close_friends_moment&initial_tab=photo_m"));
        creationData.setMomentModel(param);
        InfiniMomentEditParams infiniMomentEditParams = new InfiniMomentEditParams(creationData, CreationDslKt.infini(new ALambdaS94S1200000_12(activity, filePath, param, 46)));
        Task.callInBackground(new ACallableS405S0100000_18(shortVideoContext, 0));
        Intent intent = new Intent(activity, (Class<?>) InfiniMomentEditActivity.class);
        intent.putExtra("key_params", infiniMomentEditParams);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIIIZZ(activity, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
        activity.overridePendingTransition(0, 0);
    }

    @Override // X.InterfaceC753170TZo
    @Deprecated(message = "接口废弃", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.shortvideo.navigation.CameraClientNavigator.openEditPage", imports = {}))
    public final void LJIILL(Activity activity, InfiniComposer composer, CreationData creationData, VideoQualityParams videoQualityParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(composer, "composer");
        C756900Tfp.LIZ().LJIILLIIL(new C753190TZq(activity, creationData, composer, videoQualityParams, null, false, 104));
    }

    @Override // X.InterfaceC753170TZo
    @Deprecated(message = "数据模型统一的调用api，暂时实验已经关闭了，后续再探索")
    public final void LJIILJJIL(Activity activity, String creationId, long j, Integer num) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intent intent = new Intent(activity, (Class<?>) InfiniEditActivity.class);
        intent.putExtra("creation_model_creation_id", creationId);
        if (num != null && num.intValue() != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, num.intValue());
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
        activity.overridePendingTransition(0, 0);
        LJJJJIZL(j);
    }

    @Override // X.InterfaceC753170TZo
    @Deprecated(message = "数据模型统一的调用api，暂时实验已经关闭了，后续再探索")
    public final void LJJJIL(Activity activity, String creationId, long j, Integer num) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intent intent = new Intent(activity, (Class<?>) InfiniEditActivity.class);
        intent.putExtra("creation_model_creation_id", creationId);
        if (num != null && num.intValue() != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, num.intValue());
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
        activity.overridePendingTransition(0, 0);
        LJJJJIZL(j);
    }

    @Override // X.InterfaceC753170TZo
    public final void LJIJJ(Activity activity, InfiniComposer infiniComposer, CreationData creationData, StartPublishPageFrom from) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(from, "from");
        C0T5T.LJ(new ALambdaS543S0200000_18(creationData, infiniComposer, 81));
        InfiniProjectLegacyKt.LIZ(creationData, null).LJIILLIIL(infiniComposer, C2276561Dwx.LIZIZ(creationData));
        CreationReviewerExtKt.c0(infiniComposer, creationData);
        C2268221DjV.LIZ().LJIIL().LIZ(creationData);
        String editorPrePage = creationData.getEditorData().getEditorPrePage();
        CreationDataPublishData creationDataPublishDataLIZIZ = C722060SDx.LIZIZ(creationData, null, null, 3);
        OldIntentData oldIntentDataLIZ = C0T5L.LIZ();
        if (editorPrePage == null) {
            editorPrePage = "album";
        }
        C756900Tfp.LIZ().LJJ(activity, new PublishPageParams(creationDataPublishDataLIZIZ, OldIntentData.LIZ(oldIntentDataLIZ, editorPrePage), from, false), 12349, null);
    }

    @Override // X.InterfaceC753170TZo
    public final void LJJIL(Activity activity, String creationId, long j, Integer num) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (((Boolean) AddBaseEditGroupScene.LIZ.getValue()).booleanValue()) {
            Intent intentLIZ = C717970RzE.LIZ(activity, InfiniScenario.CAMERA_POSITION_EDIT_PAGE, null);
            intentLIZ.putExtra("creation_model_creation_id", creationId);
            if (num != null && num.intValue() != -1) {
                C717970RzE.LIZJ(activity, num.intValue(), intentLIZ);
            } else {
                C717970RzE.LIZIZ(activity, intentLIZ);
            }
            activity.overridePendingTransition(0, 0);
            LJJJJIZL(j);
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) CreationInfiniEditActivity.class);
        intent.putExtra("creation_model_creation_id", creationId);
        if (num != null && num.intValue() != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, num.intValue());
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
        activity.overridePendingTransition(0, 0);
        LJJJJIZL(j);
    }

    @Override // X.InterfaceC753170TZo
    public final void LJIIJJI(Activity activity, InfiniComposer composer, CreationData creationData, VideoQualityParams videoQualityParams) {
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(composer, "composer");
        C0T5T.LJ(new ALambdaS292S0300000_18(creationData, videoQualityParams, composer, 66));
        if (((Boolean) AddBaseEditGroupScene.LIZ.getValue()).booleanValue()) {
            Intent intentLIZ = C717970RzE.LIZ(activity, InfiniScenario.CAMERA_POSITION_EDIT_PAGE, null);
            intentLIZ.putExtra("creation_data", (Parcelable) creationData);
            creationData.setFromDraft(false);
            intentLIZ.putExtra("infini_composer", composer);
            if (ToolsVqMobUpdate.LIZ()) {
                if (!(videoQualityParams instanceof Parcelable)) {
                    videoQualityParams = null;
                }
                intentLIZ.putExtra("infini_video_quality_params", (Parcelable) videoQualityParams);
            }
            InfiniPassThroughData passThroughData = creationData.getPassThroughData();
            if (passThroughData != null && (numValueOf2 = Integer.valueOf(passThroughData.getRequestCode())) != null && numValueOf2.intValue() != -1) {
                C717970RzE.LIZJ(activity, numValueOf2.intValue(), intentLIZ);
            } else {
                C717970RzE.LIZIZ(activity, intentLIZ);
            }
            activity.overridePendingTransition(0, 0);
            LJJJJIZL(composer.getFirstFrameStartTime());
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) CreationInfiniEditActivity.class);
        intent.putExtra("creation_data", (Parcelable) creationData);
        creationData.setFromDraft(false);
        intent.putExtra("infini_composer", composer);
        if (ToolsVqMobUpdate.LIZ()) {
            if (!(videoQualityParams instanceof Parcelable)) {
                videoQualityParams = null;
            }
            intent.putExtra("infini_video_quality_params", (Parcelable) videoQualityParams);
        }
        InfiniPassThroughData passThroughData2 = creationData.getPassThroughData();
        if (passThroughData2 != null && (numValueOf = Integer.valueOf(passThroughData2.getRequestCode())) != null && numValueOf.intValue() != -1) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            int iIntValue = numValueOf.intValue();
            boolean editBigIntentOpt = EditorPerfOptSwitch.LIZ().getEditBigIntentOpt();
            largeTransaction.getClass();
            LargeTransaction.LJIIJ(iIntValue, activity, intent, editBigIntentOpt);
        } else {
            LargeTransaction largeTransaction2 = LargeTransaction.LIZ;
            boolean editBigIntentOpt2 = EditorPerfOptSwitch.LIZ().getEditBigIntentOpt();
            largeTransaction2.getClass();
            LargeTransaction.LJIIIIZZ(activity, intent, editBigIntentOpt2);
        }
        activity.overridePendingTransition(0, 0);
        LJJJJIZL(composer.getFirstFrameStartTime());
    }

    @Override // X.InterfaceC753170TZo
    public final boolean LJJIII(Context context, AwemeDraft awemeDraft, DraftLoadFrom from, String enterMethod) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (awemeDraft == null) {
            LJJJJI(awemeDraft, 1, jCurrentTimeMillis);
            return false;
        }
        C0GJR c0gjr = new C0GJR(context, awemeDraft, RestoreRequestKt.restore(new ALambdaS893S0100000_9(from, 992)));
        C0GJT c0gjtLIZ = C0GJY.LIZ(c0gjr);
        if (c0gjtLIZ == null) {
            LJJJJI(awemeDraft, 2, jCurrentTimeMillis);
            return false;
        }
        if ((awemeDraft.LJJIJIL() == 1053 || awemeDraft.LJJIJIL() == 1056) && !AwemeDraftExtension.LJIILL(awemeDraft)) {
            z = true;
        } else {
            z = false;
        }
        C748950TJi c748950TJi = C748950TJi.LIZIZ;
        String strLJJIII = awemeDraft.LJJIII();
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
        c748950TJi.LJIILIIL(strLJJIII);
        if ((!ABManager.getInstance().getBooleanValue(true, "creative_infini_draft_workflow_opt", 31744, false) || z) && !Intrinsics.areEqual(enterMethod, "re_edit_after_publish")) {
            C2268221DjV.LIZ().LJIJI().LJI(awemeDraft, from, new ALambdaS0S1400100_9(enterMethod, this, from, c0gjtLIZ, awemeDraft, jCurrentTimeMillis, 0));
            return true;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new CreativeInfiniServiceImpl$launchFromDraft$2(awemeDraft, from, enterMethod, c0gjr, this, c0gjtLIZ, jCurrentTimeMillis, context, null), 3, null);
        return true;
    }

    @Override // X.InterfaceC753170TZo
    public final String LJJIJL(InfiniPackData pack, String musicPath, boolean z, CreationData creationData) {
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        LivePhotoDraftModel livePhotoModel;
        long jCoerceAtMost;
        InterfaceC732090Sgu interfaceC732090Sgu;
        InfiniProjectData editorData;
        InfiniAudioModel audioData;
        C723090SHw musicInfo;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(musicPath, "musicPath");
        C20726415wp c20726415wp = C20726415wp.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needResetDuration = ");
        sb.append(z);
        C1G59.LIZLLL(c20726415wp, "generateNLEStringWithMusic", StringBuilderCache.release(sb));
        Object obj = null;
        if (VEUtils.getAudioFileInfo(musicPath) == null) {
            C1G59.LJII(c20726415wp, "generateNLEStringWithMusic", "Invalid audio file path");
            return null;
        }
        NLEEditor nLEEditor = new NLEEditor();
        nLEEditor.LJIILIIL(pack.getNleString());
        PackEditor packEditor = new PackEditor(nLEEditor);
        if (creationData != null && (editorData = creationData.getEditorData()) != null && (audioData = editorData.getAudioData()) != null && (musicInfo = audioData.getMusicInfo()) != null) {
            infiniMusicPlayInfo = musicInfo.LIZJ;
        } else {
            infiniMusicPlayInfo = null;
        }
        MusicParams musicParams = new MusicParams();
        musicParams.LIZJ = musicPath;
        musicParams.LJIIIZ = 1.0f;
        if (infiniMusicPlayInfo != null) {
            long j = infiniMusicPlayInfo.LIZ;
            musicParams.LJFF = j;
            musicParams.LJI = j + infiniMusicPlayInfo.LIZIZ;
        } else {
            musicParams.LJFF = 0L;
            musicParams.LJI = r1.duration;
        }
        musicParams.LJIL = true;
        musicParams.LJII = 0L;
        musicParams.LJIIIIZZ = -2L;
        packEditor.LJIIJJI().LJLJL(musicParams, false);
        if (z && infiniMusicPlayInfo != null) {
            packEditor.LJIJI();
            if (creationData != null) {
                livePhotoModel = creationData.getLivePhotoModel();
            } else {
                livePhotoModel = null;
            }
            if ((!C0TWZ.LIZJ(livePhotoModel) && !InfiniPackDataReviewerExtKt.LJJJJLL(pack)) || InfiniPackDataReviewerExtKt.LJJLI(pack)) {
                if (InfiniPackDataReviewerExtKt.LJJI(pack)) {
                    jCoerceAtMost = InfiniPackDataReviewerExtKt.LJ(pack);
                    if (jCoerceAtMost < 30000) {
                        long j2 = infiniMusicPlayInfo.LIZIZ;
                        if (j2 >= 30000 || jCoerceAtMost <= j2) {
                            jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(j2, 30000L);
                        }
                    }
                } else {
                    jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(infiniMusicPlayInfo.LIZIZ, 30000L);
                }
                if (InfiniPackDataReviewerExtKt.LJJLI(pack)) {
                    Iterator<T> it = packEditor.LJIIJ().LLJ().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((InterfaceC732090Sgu) next).getResourceInfo().getSecond().intValue() == 1) {
                            obj = next;
                            break;
                        }
                    }
                    interfaceC732090Sgu = (InterfaceC732090Sgu) obj;
                } else {
                    interfaceC732090Sgu = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.firstOrNull((List) packEditor.LJIIJ().LLJ());
                }
                if (interfaceC732090Sgu != null) {
                    interfaceC732090Sgu.LJJIJIIJIL(jCoerceAtMost, "generateNLEStringWithMusic");
                }
            }
        }
        packEditor.LIZ.LIZJ();
        packEditor.LIZ.LJFF();
        return packEditor.LIZ.LJIIZILJ();
    }

    @Override // X.InterfaceC753170TZo
    public final C2273661DsH LJ(Activity activity, final CreationData creationData, final String str, final String str2, final String str3, final String str4, final boolean z, final ReeditData reeditData, final String str5, final String str6) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if ((reeditData != null && !reeditData.j && (CreationReviewerExtKt.LLLJ(creationData) || CreationReviewerExtKt.LLLLZLLIL(creationData))) || !PublishSupportPreviewV2.LIZ()) {
            C2273661DsH c2273661DsH = new C2273661DsH(activity, InfiniPreviewPageScene.class);
            c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0Ryp
                @Override // X.InterfaceC709770Rm0
                public final Scene LIZ(ClassLoader classLoader, String str7, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                    Intrinsics.checkNotNullParameter(str7, "<unused var>");
                    return new InfiniPreviewPageScene(new C0S08(creationData, str, str2, str3, str4, z, reeditData, str5, str6));
                }
            };
            Intrinsics.checkNotNull(c2273661DsH);
            return c2273661DsH;
        }
        C2273661DsH c2273661DsH2 = new C2273661DsH(activity, InfiniPreviewPageV2Scene.class);
        c2273661DsH2.LJ = new InterfaceC709770Rm0() { // from class: X.0Rz0
            @Override // X.InterfaceC709770Rm0
            public final Scene LIZ(ClassLoader classLoader, String str7, Bundle bundle) {
                Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                Intrinsics.checkNotNullParameter(str7, "<unused var>");
                return new InfiniPreviewPageV2Scene(new C0S08(creationData, str, str2, str3, str4, z, reeditData, str5, str6));
            }
        };
        Intrinsics.checkNotNull(c2273661DsH2);
        return c2273661DsH2;
    }
}
