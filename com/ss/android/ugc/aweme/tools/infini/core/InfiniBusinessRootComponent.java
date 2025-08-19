package com.ss.android.ugc.aweme.tools.infini.core;

import X.AbstractC1386510m4k;
import X.AbstractC2274651Dts;
import X.C0GKN;
import X.C0GOD;
import X.C0GW1;
import X.C0QN4;
import X.C0SGT;
import X.C0SH7;
import X.C0SKJ;
import X.C0SM6;
import X.C0SPL;
import X.C0TMK;
import X.C0TSE;
import X.C0U7G;
import X.C0U7K;
import X.C0U93;
import X.C0UC9;
import X.C0UCF;
import X.C0UCH;
import X.C0UCM;
import X.C0UD0;
import X.C0UD2;
import X.C0UD3;
import X.C0UD4;
import X.C100T;
import X.C100U;
import X.C100V;
import X.C100W;
import X.C1299204vz;
import X.C1299304w0;
import X.C1373420ljd;
import X.C1373490ljk;
import X.C1373510ljm;
import X.C1380940lvl;
import X.C1394830mIA;
import X.C1396460mKn;
import X.C1400705Tm;
import X.C1831270xe6;
import X.C1831280xe7;
import X.C1G59;
import X.C2268221DjV;
import X.C2269431DlS;
import X.C425600Gfj;
import X.C678370QcS;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C748000TFr;
import X.C760300TlJ;
import X.C762330Toa;
import X.C768780Tyz;
import X.InterfaceC1377290lps;
import X.InterfaceC1379290lt6;
import X.InterfaceC1379980luD;
import X.InterfaceC1379990luE;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC425630Gfm;
import X.InterfaceC425640Gfn;
import X.InterfaceC533860Kpx;
import X.InterfaceC676000QWt;
import X.InterfaceC722570SFw;
import X.InterfaceC722580SFx;
import X.InterfaceC729650Scy;
import X.InterfaceC730020SdZ;
import X.InterfaceC731390Sfm;
import X.InterfaceC736960Sol;
import X.InterfaceC740850Sv2;
import X.InterfaceC741680SwN;
import X.InterfaceC748010TFs;
import X.InterfaceC756950Tfu;
import X.InterfaceC760820Tm9;
import X.InterfaceC762870TpS;
import X.InterfaceC764540Ts9;
import X.InterfaceC764940Tsn;
import X.InterfaceC767530Twy;
import X.InterfaceC769300Tzp;
import X.InterfaceC771270U7e;
import X.InterfaceC772540UCb;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.AttachOption;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.feature.FeatureDSLComponentBuilder;
import com.bytedance.als.ui.Visibility;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.frescomonitor.ToolsFrescoMonitorComponent;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.musicStream.MusicSupportStreamDownload;
import com.ss.android.ugc.aweme.payload.EnableDynamicPayloadBottomBar;
import com.ss.android.ugc.aweme.payload.EnableDynamicPayloadMusic;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.property.CreateEnableImageDynamic;
import com.ss.android.ugc.aweme.property.EditPageSupportSlipGenericTemplateForMultiImage;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.property.RecordMicrophoneOpt;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.YuandanBizData;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.services.composer.flow.FlowEditor;
import com.ss.android.ugc.aweme.shortvideo.edit.EditFrameStageModel;
import com.ss.android.ugc.aweme.shortvideo.edit.MemoriesMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.template.EnableGenericTemplateEdit;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.infini.aitext.InfiniAiTextComponent;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.component.CKTemplateApplyComponent;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarGroupComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarScene;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniCustomBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniNoteBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniNoteNextButtonComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniSkipEditBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.core.config.InfiniOpenConfigComponent;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.InfiniExitStateDialogComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm.OneClickFilmPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.EditOneClickFilmSupportFollowTemplate;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilm;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditScene;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceScene;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.logic.GenericTemplateCoreComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.packsclipschange.PacksClipsChangeLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.OneClickFilmSlideComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.experiment.AlbumOneClickFilmSlideEnable;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutApi;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutScene;
import com.ss.android.ugc.aweme.tools.infini.more.InfiniMoreSettingLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.more.IninfiMoreSettingComponent;
import com.ss.android.ugc.aweme.tools.infini.music.GenericTemplateMusicComponent;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniAnnualActivityComponent;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniAudioPlayAdapterComponent;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniAudioPlayComponent;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniEditMusicStreamLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAudioConfigLogicApi;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAudioConfigLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceScene;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicAnchorComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene;
import com.ss.android.ugc.aweme.tools.infini.mv.LegacyMVCompactComponent;
import com.ss.android.ugc.aweme.tools.infini.pixel.PixTemplateApi;
import com.ss.android.ugc.aweme.tools.infini.pixel.PixelTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlComponentV2;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlComponentV3;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlScene;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlSceneV3;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarComponent;
import com.ss.android.ugc.aweme.tools.infini.renderinfo.InfiniRenderInfoComponent;
import com.ss.android.ugc.aweme.tools.infini.selectframe.download.SelectFrameVideoDownloadComponent;
import com.ss.android.ugc.aweme.tools.infini.selectframe.download.SelectFrameVideoDownloadScene;
import com.ss.android.ugc.aweme.tools.infini.settings.EnableEditPlayControlNewStyle;
import com.ss.android.ugc.aweme.tools.infini.settings.ForceLazyCheckSettings;
import com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniStickerPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelDataComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelMobComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent;
import com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailComponent;
import com.ss.android.ugc.aweme.tools.infini.thumb.InfiniThumbsComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.CreationModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS37S0301000_17;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS95S0400000_17;
import kotlin.jvm.internal.ALambdaS96S0400000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniBusinessRootComponent extends UIGroupLogicComponent<InfiniBusinessRootApi> implements InfiniBusinessRootApi, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final InfiniComposer j;
    public final String k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13205m;
    public final Lazy n;
    public final InterfaceC756950Tfu o;
    public final CreationData p;
    public final C680160QfL q;
    public AlsComponentBuilder r;
    public AbstractC2274651Dts s;

    /* renamed from: t, reason: collision with root package name */
    public final int f13206t;
    public boolean u;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.f13206t;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.k;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InfiniOpenConfigComponent N0() {
        return (InfiniOpenConfigComponent) this.n.getValue();
    }

    public final InterfaceC767530Twy O0() {
        return (InterfaceC767530Twy) this.q.getValue(this, v[2]);
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.l.getValue(this, v[0]);
    }

    @Override // com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi
    public final Pair<Integer, Integer> getRootSize() {
        AbstractC2274651Dts abstractC2274651Dts = this.s;
        Intrinsics.checkNotNull(abstractC2274651Dts);
        View view = abstractC2274651Dts.getView();
        return TuplesKt.to(Integer.valueOf(view.getWidth()), Integer.valueOf(view.getHeight()));
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C2268221DjV.LIZ().LJL().LIZJ("IMEditorInitFlowControl");
        C2268221DjV.LIZ().LJL().LIZJ("IMRedPacketDiyEditorInitFlowControl");
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        this.p.getEditorData().getTimeStamp().recordComponentCreateEnd();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniBusinessRootComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniBusinessRootComponent.class, "openConfigApiTemp", "getOpenConfigApiTemp()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniBusinessRootComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final boolean P0() {
        List<PackComposer> packs;
        List<InterfaceC741680SwN> listLJJIJLIJ = this.o.LJJIJLIJ();
        if (!(listLJJIJLIJ instanceof Collection) || !listLJJIJLIJ.isEmpty()) {
            Iterator<T> it = listLJJIJLIJ.iterator();
            while (it.hasNext()) {
                if (C760300TlJ.LIZIZ(((InterfaceC741680SwN) it.next()).getData())) {
                    return true;
                }
            }
        }
        InfiniComposer infiniComposer = this.j;
        if (infiniComposer != null && (packs = infiniComposer.getPacks()) != null) {
            if ((packs instanceof Collection) && packs.isEmpty()) {
                return false;
            }
            Iterator<T> it2 = packs.iterator();
            while (it2.hasNext()) {
                if (((PackComposer) it2.next()).getText() != null) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        EditFrameStageModel editFrameStageModel;
        C0U93 c0u93LIZLLL;
        EditFrameStageModel editFrameStageModel2;
        FlowConfig flowConfig;
        FlowEditor flowEditor;
        FlowControl initFlowControl;
        AVPerformance.a.step("av_video_infini_edit_first_frame", "Component_Root_onCreate");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.o.getData().getTimeStamp().recordUICreateStart(jCurrentTimeMillis);
        C2268221DjV.LIZ().LJL().registerFlowControlService(new C100U(this.p));
        C2268221DjV.LIZ().LJL().registerFlowControlService(new C100V(this.p));
        C2268221DjV.LIZ().LJL().registerFlowControlService(new C100W(this.p));
        C2268221DjV.LIZ().LJL().registerFlowControlService(new C100T(this.p));
        Creation creation = this.p.getCreation();
        if (creation != null && (flowConfig = creation.getFlowConfig()) != null && (flowEditor = flowConfig.getFlowEditor()) != null && (initFlowControl = flowEditor.getInitFlowControl()) != null && Intrinsics.areEqual(initFlowControl.getEnable(), Boolean.TRUE)) {
            C2268221DjV.LIZ().LJL().LJIIIZ(initFlowControl);
        }
        super.onCreate();
        AlsComponentBuilder alsComponentBuilder = this.r;
        Intrinsics.checkNotNull(alsComponentBuilder);
        for (LifecycleOwner lifecycleOwner : alsComponentBuilder.LIZ.LIZLLL()) {
            if (lifecycleOwner instanceof C0UD2) {
                InfiniComposer infiniComposer = this.j;
                if (infiniComposer != null) {
                    ((C0UD2) lifecycleOwner).LLLIZZ(infiniComposer);
                    Iterator<T> it = this.j.getPacks().iterator();
                    while (it.hasNext()) {
                        ((PackComposer) it.next()).setThePack(null);
                    }
                } else {
                    this.p.getRestoreType();
                    ((C0UD2) lifecycleOwner).j0();
                }
            } else {
                ToolsLogBusiness.InfiniBusinessRoot infiniBusinessRoot = ToolsLogBusiness.InfiniBusinessRoot.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("need deal the scene ");
                sb.append(lifecycleOwner.getClass());
                StringBuilderCache.release(sb);
                C1G59.LJ(infiniBusinessRoot);
            }
        }
        AVPerformance.a.step("av_video_infini_edit_first_frame", "Component_UI_load");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        EditReportModel editReportModel = this.p.getEditReportModel();
        if (editReportModel != null && (editFrameStageModel2 = editReportModel.getEditFrameStageModel()) != null) {
            editFrameStageModel2.setRootAttachComponentDuration(jCurrentTimeMillis2 - jCurrentTimeMillis);
        }
        InterfaceC767530Twy interfaceC767530TwyO0 = O0();
        if (interfaceC767530TwyO0 != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530TwyO0)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.FirstActive);
        }
        EditReportModel editReportModel2 = this.p.getEditReportModel();
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (editReportModel2 != null && (editFrameStageModel = editReportModel2.getEditFrameStageModel()) != null) {
            editFrameStageModel.setRootLoadUIDuration(jCurrentTimeMillis3 - jCurrentTimeMillis2);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi
    public final void enableSaveInstanceState(boolean z) {
        this.u = z;
    }

    @Override // com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi
    public final void saveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (this.u) {
            this.o.LIZ(false);
        }
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        UIGroupLogicComponent.x0(this, AFLambdaS375S0000000_18.get$arr$(195));
        AlsComponentBuilder alsComponentBuilderT0 = UIGroupLogicComponent.t0(this, new ALambdaS491S0200000_18(this, childComponentsContainer, 163));
        this.r = alsComponentBuilderT0;
        this.s = childComponentsContainer;
        AlsDSLKt.LIZLLL(childComponentsContainer).LJI(AFLambdaS395S0000000_37.get$arr$(123));
        List<LogicComponent<?>> listLIZLLL = alsComponentBuilderT0.LIZ.LIZLLL();
        ArrayList arrayList = new ArrayList();
        for (LifecycleOwner lifecycleOwner : listLIZLLL) {
            if ((lifecycleOwner instanceof InterfaceC762870TpS) && (lifecycleOwner instanceof InterfaceC383470Ety)) {
                arrayList.add(new C1373490ljk((InterfaceC383470Ety) lifecycleOwner, (InterfaceC762870TpS) lifecycleOwner, false));
            }
        }
        C1373490ljk[] c1373490ljkArr = (C1373490ljk[]) arrayList.toArray(new C1373490ljk[0]);
        InterfaceC767530Twy interfaceC767530TwyO0 = O0();
        if (interfaceC767530TwyO0 != null) {
            interfaceC767530TwyO0.SE0((C1373490ljk[]) Arrays.copyOf(c1373490ljkArr, c1373490ljkArr.length));
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiIk = ik();
        List<LogicComponent<?>> listLIZLLL2 = alsComponentBuilderT0.LIZ.LIZLLL();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listLIZLLL2) {
            if (obj instanceof C0SKJ) {
                arrayList2.add(obj);
            }
        }
        infiniWindowsPreviewApiIk.jr0(arrayList2);
    }

    public final void I0(AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts) {
        AbstractC2274651Dts abstractC2274651Dts2 = abstractC2274651Dts;
        InfiniBusinessRootComponent infiniBusinessRootComponent = this;
        if (ABManager.getInstance().getBooleanValue(true, "sticker_panel_refactor_ab", 31744, false)) {
            if (infiniBusinessRootComponent.N0().zi()) {
                AbstractC1386510m4k abstractC1386510m4k = alsComponentBuilder.LIZ;
                FeatureDSLComponentBuilder featureDSLComponentBuilder = new FeatureDSLComponentBuilder(abstractC1386510m4k, "sticker_panel", abstractC1386510m4k.LJ().LIZIZ);
                AttachOption attachOption = AttachOption.IMMEDIATE;
                featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, C0SPL.class, C0UD3.class, new ALambdaS491S0200000_18(new C0GW1(), featureDSLComponentBuilder, 143));
                featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, InterfaceC1379990luE.class, StickerPanelMobComponent.class, new ALambdaS491S0200000_18(new C0GW1(), featureDSLComponentBuilder, 144));
                featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, InterfaceC1379290lt6.class, StickerPanelDataComponent.class, new ALambdaS491S0200000_18(new C0GW1(), featureDSLComponentBuilder, 145));
                featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, InterfaceC1379980luD.class, StickerPanelLogicComponent.class, new ALambdaS491S0200000_18(new C0GW1(), featureDSLComponentBuilder, 146));
                featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, C0UD4.class, StickerPanelUIComponent.class, new ALambdaS96S0400000_18(new C0GW1(), featureDSLComponentBuilder, abstractC2274651Dts2, infiniBusinessRootComponent, 13));
            }
        } else if (infiniBusinessRootComponent.N0().zi()) {
            AttachOption attachOption2 = AttachOption.IMMEDIATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register component ");
            sb.append(InfiniStickerPanelComponent.class.getName());
            sb.append(" api ");
            sb.append(C0SPL.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb));
            abstractC2274651Dts2 = abstractC2274651Dts2;
            infiniBusinessRootComponent = infiniBusinessRootComponent;
            alsComponentBuilder.LIZ.LIZ(null, attachOption2, null, C0SPL.class, InfiniStickerPanelComponent.class, new ALambdaS96S0400000_18(new C0GW1(), alsComponentBuilder, abstractC2274651Dts2, infiniBusinessRootComponent, 12));
        }
        if (infiniBusinessRootComponent.N0().getTag()) {
            AttachOption attachOption3 = AttachOption.IMMEDIATE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register component ");
            sb2.append(InfiniTagPanelComponent.class.getName());
            sb2.append(" api ");
            sb2.append(InterfaceC736960Sol.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            abstractC2274651Dts2 = abstractC2274651Dts2;
            alsComponentBuilder.LIZ.LIZ(null, attachOption3, null, InterfaceC736960Sol.class, InfiniTagPanelComponent.class, new ALambdaS37S0301000_17(new C0GW1(), alsComponentBuilder, abstractC2274651Dts2, R.id.e2d, 3));
        }
        Visibility visibility = Visibility.SHOW;
        AttachOption attachOption4 = AttachOption.IMMEDIATE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("register uiGroupComponent ");
        sb3.append(InfiniEditStickerAdaptComponent.class.getName());
        sb3.append(" api ");
        sb3.append(EditStickerAdaptApi.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
        alsComponentBuilder.LIZ.LIZJ(null, attachOption4, null, EditStickerAdaptApi.class, InfiniEditStickerAdaptComponent.class, R.id.e2d, visibility, new ALambdaS240S0300000_17(new C0GW1(), alsComponentBuilder, abstractC2274651Dts2, 70));
    }

    public final void E0(AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts) {
        AttachOption attachOption;
        C692300Qyv c692300QyvHS;
        AttachOption attachOption2;
        CreationModel creationModel;
        BizDataSchemaCompat bizDataSchemaCompat;
        YuandanBizData yuanDanConfig;
        if (EnableEditKitAudio.LIZ()) {
            AttachOption attachOption3 = AttachOption.IMMEDIATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register component ");
            sb.append(InfiniAudioConfigLogicComponent.class.getName());
            sb.append(" api ");
            sb.append(InfiniAudioConfigLogicApi.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb));
            alsComponentBuilder.LIZ.LIZ(null, attachOption3, null, InfiniAudioConfigLogicApi.class, InfiniAudioConfigLogicComponent.class, new ALambdaS490S0200000_17(new C0GW1(), alsComponentBuilder, 170));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register component ");
            sb2.append(InfiniAudioPlayAdapterComponent.class.getName());
            sb2.append(" api ");
            sb2.append(C0SH7.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            alsComponentBuilder.LIZ.LIZ(null, attachOption3, null, C0SH7.class, InfiniAudioPlayAdapterComponent.class, new ALambdaS490S0200000_17(new C0GW1(), alsComponentBuilder, 171));
        } else {
            AttachOption attachOption4 = AttachOption.IMMEDIATE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("register component ");
            sb3.append(InfiniAudioPlayComponent.class.getName());
            sb3.append(" api ");
            sb3.append(C0SH7.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb3));
            alsComponentBuilder.LIZ.LIZ(null, attachOption4, null, C0SH7.class, InfiniAudioPlayComponent.class, new ALambdaS490S0200000_17(new C0GW1(), alsComponentBuilder, 172));
        }
        if (((Boolean) N0().s.getValue()).booleanValue()) {
            AttachOption attachOption5 = AttachOption.IMMEDIATE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("register component ");
            sb4.append(InfiniMusicPreloadComponent.class.getName());
            sb4.append(" api ");
            sb4.append(InfiniMusicPreloadApi.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb4));
            alsComponentBuilder.LIZ.LIZ(null, attachOption5, null, InfiniMusicPreloadApi.class, InfiniMusicPreloadComponent.class, new ALambdaS490S0200000_17(new C0GW1(), alsComponentBuilder, 175));
        }
        AttachOption attachOption6 = AttachOption.IMMEDIATE;
        C2269431DlS.LIZ("register component " + LogicComponent.class.getName() + " api " + C0SM6.class.getName());
        alsComponentBuilder.LIZ.LIZ(null, attachOption6, null, C0SM6.class, LogicComponent.class, new ALambdaS240S0300000_17(new C0GW1(), alsComponentBuilder, this, 64));
        if (MusicSupportStreamDownload.LIZ()) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("register component ");
            sb5.append(InfiniEditMusicStreamLogicComponent.class.getName());
            sb5.append(" api ");
            sb5.append(InterfaceC722580SFx.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb5));
            alsComponentBuilder.LIZ.LIZ(null, attachOption6, null, InterfaceC722580SFx.class, InfiniEditMusicStreamLogicComponent.class, new ALambdaS490S0200000_17(new C0GW1(), alsComponentBuilder, 173));
        }
        if (VolumeAdjustmentOpt.LIZ()) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("register component ");
            sb6.append(GenericTemplateMusicComponent.class.getName());
            sb6.append(" api ");
            sb6.append(C0SGT.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb6));
            alsComponentBuilder.LIZ.LIZ(null, attachOption6, null, C0SGT.class, GenericTemplateMusicComponent.class, new ALambdaS490S0200000_17(new C0GW1(), alsComponentBuilder, 174));
        }
        boolean z = true;
        BizData bizData = null;
        if (!Intrinsics.areEqual(this.p.getEditContextModel().getNeedShowChooseMusicScene(), Boolean.FALSE) || (RecordMicrophoneOpt.LIZ() && this.p.getEditDuetModel().isDuet() && this.p.getEditorData().getAudioData().getMusicId().length() > 0)) {
            if (((Boolean) EnableDynamicPayloadMusic.LIZ.getValue()).booleanValue()) {
                attachOption = AttachOption.LAZY;
                c692300QyvHS = ik().HS();
            } else {
                attachOption = attachOption6;
                c692300QyvHS = null;
            }
            boolean zBooleanValue = ((Boolean) N0().f13219m.getValue()).booleanValue();
            Visibility visibility = Visibility.HIDE;
            if (zBooleanValue) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("register slotUIComponent ");
                sb7.append(InfiniMusicEntranceComponent.class.getName());
                sb7.append(" api ");
                sb7.append(InterfaceC722570SFw.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb7));
                alsComponentBuilder.LIZ.LIZIZ(null, attachOption, c692300QyvHS, InterfaceC722570SFw.class, InfiniMusicEntranceComponent.class, InfiniMusicEntranceScene.class, R.id.e1a, visibility, new ALambdaS240S0300000_17(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 65));
            }
        }
        Visibility visibility2 = Visibility.HIDE;
        if (ForceLazyCheckSettings.LIZ()) {
            attachOption2 = AttachOption.FORCE_LAZY;
        } else {
            attachOption2 = AttachOption.LAZY;
        }
        C2269431DlS.LIZ("register slotUIComponent " + InfiniMusicPanelComponent.class.getName() + " api " + InfiniMusicPanelComponentApi.class.getName());
        alsComponentBuilder.LIZ.LIZIZ(null, attachOption2, null, InfiniMusicPanelComponentApi.class, InfiniMusicPanelComponent.class, InfiniMusicPanelScene.class, R.id.e1b, visibility2, new ALambdaS232S0300000_9(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 70));
        Creation creation = this.p.getCreation();
        if (creation != null) {
            bizData = creation.getBizData();
        }
        if ((!(bizData instanceof BizDataSchemaCompat) || (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) == null || (yuanDanConfig = bizDataSchemaCompat.getYuanDanConfig()) == null || yuanDanConfig.getMemoryType() == null) && ((creationModel = this.p.getEditReportModel().getCreationModel()) == null || creationModel.getMemoryType() == null)) {
            z = false;
        }
        AttachOption attachOption7 = AttachOption.LAZY;
        C692300Qyv c692300QyvPP0 = ik().PP0();
        if (z) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("register component ");
            sb8.append(InfiniAnnualActivityComponent.class.getName());
            sb8.append(" api ");
            sb8.append(InterfaceC730020SdZ.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb8));
            alsComponentBuilder.LIZ.LIZ(null, attachOption7, c692300QyvPP0, InterfaceC730020SdZ.class, InfiniAnnualActivityComponent.class, new ALambdaS490S0200000_17(new C0GW1(), alsComponentBuilder, 176));
        }
        C2269431DlS.LIZ("register component " + InfiniMusicAnchorComponent.class.getName() + " api " + InterfaceC764940Tsn.class.getName());
        alsComponentBuilder.LIZ.LIZ(null, attachOption6, null, InterfaceC764940Tsn.class, InfiniMusicAnchorComponent.class, new ALambdaS491S0200000_18(new C0GW1(), alsComponentBuilder, 139));
        ToolsFrescoMonitorComponent.Companion companion = ToolsFrescoMonitorComponent.Companion;
        ALSComponentFirstFrameMonitor$MonitorScene aLSComponentFirstFrameMonitor$MonitorScene = ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
        ALambdaS868S0100000_37 aLambdaS868S0100000_37 = new ALambdaS868S0100000_37(this, 449);
        companion.getClass();
        ToolsFrescoMonitorComponent.Companion.LIZ(alsComponentBuilder, aLSComponentFirstFrameMonitor$MonitorScene, aLambdaS868S0100000_37);
    }

    public final void D0(AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts) {
        AttachOption attachOption;
        int i;
        int i2;
        C692300Qyv c692300QyvEI = null;
        if (!ToolsUtilKt.LJ(this.p) && EditorPerfOptSwitch.LIZ().getEditGenericTemplateComponentLazyLoadOpt()) {
            if (ForceLazyCheckSettings.LIZ()) {
                attachOption = AttachOption.FORCE_LAZY;
            } else {
                attachOption = AttachOption.LAZY;
            }
            c692300QyvEI = EditorPerfOptSwitch.LIZ().getEditGenericTemplateComponentLazyLoadFastOpt() ? ik().eI() : ik().HS();
        } else {
            attachOption = AttachOption.IMMEDIATE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(PixelTemplateComponent.class.getName());
        sb.append(" api ");
        sb.append(PixTemplateApi.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        alsComponentBuilder.LIZ.LIZ(null, attachOption, c692300QyvEI, PixTemplateApi.class, PixelTemplateComponent.class, new ALambdaS491S0200000_18(new C0GW1(), alsComponentBuilder, 135));
        boolean zLIZ = MixMaterialEditOneClickFilm.LIZ(this.p);
        if (!zLIZ && !AlbumOneClickFilmSlideEnable.LIZ(this.p)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register component ");
            sb2.append(PacksClipsChangeLogicComponent.class.getName());
            sb2.append(" api ");
            sb2.append(C0U7K.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            alsComponentBuilder.LIZ.LIZ(null, attachOption, c692300QyvEI, C0U7K.class, PacksClipsChangeLogicComponent.class, new ALambdaS491S0200000_18(new C0GW1(), alsComponentBuilder, 136));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("register component ");
        sb3.append(CKTemplateApplyComponent.class.getName());
        sb3.append(" api ");
        sb3.append(C0U7G.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
        alsComponentBuilder.LIZ.LIZ(null, attachOption, c692300QyvEI, C0U7G.class, CKTemplateApplyComponent.class, new ALambdaS489S0200000_16(new C0GW1(), alsComponentBuilder, 342));
        if (CreationReviewerExtKt.LLII(this.p) && !CreationReviewerExtKt.LIZIZ(this.p) && !CreationReviewerExtKt.LLLILZJ(this.p) && !EditOneClickFilmSupportFollowTemplate.LIZ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("register component ");
            sb4.append(GenericTemplateCoreComponent.class.getName());
            sb4.append(" api ");
            sb4.append(InterfaceC771270U7e.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb4));
            alsComponentBuilder.LIZ.LIZ(null, attachOption, c692300QyvEI, InterfaceC771270U7e.class, GenericTemplateCoreComponent.class, new ALambdaS491S0200000_18(new C0GW1(), alsComponentBuilder, 137));
            return;
        }
        boolean z = false;
        if (!EditPageSupportSlipGenericTemplateForMultiImage.LIZ(this.p) && !CreationReviewerExtKt.LIZIZ(this.p) && !CreationReviewerExtKt.LLLILZJ(this.p) && !zLIZ) {
            MemoriesMobModel memoriesMobModel = this.p.getEditReportModel().getMemoriesMobModel();
            if (memoriesMobModel != null && Intrinsics.areEqual(memoriesMobModel.getEnterThemeVideoAdjustPage(), Boolean.TRUE)) {
                Visibility visibility = Visibility.HIDE;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("register slotUIComponent ");
                sb5.append(GenericTemplateCutComponent.class.getName());
                sb5.append(" api ");
                sb5.append(GenericTemplateCutApi.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb5));
                alsComponentBuilder.LIZ.LIZIZ(null, attachOption, c692300QyvEI, GenericTemplateCutApi.class, GenericTemplateCutComponent.class, GenericTemplateCutScene.class, R.id.ez8, visibility, new ALambdaS96S0400000_18(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, this, 10));
                return;
            }
            return;
        }
        if (CreationReviewerExtKt.LLLLZLLIL(this.p)) {
            return;
        }
        CreationData creationData = this.p;
        if (creationData != null && Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "moment_memory_moment_feed_page")) {
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("register component ");
        sb6.append(GenericTemplateCoreComponent.class.getName());
        sb6.append(" api ");
        sb6.append(InterfaceC771270U7e.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb6));
        alsComponentBuilder.LIZ.LIZ(null, attachOption, c692300QyvEI, InterfaceC771270U7e.class, GenericTemplateCoreComponent.class, new ALambdaS491S0200000_18(new C0GW1(), alsComponentBuilder, 138));
        boolean zLIZ2 = C1831270xe6.LIZ(this.p);
        boolean zLIZ3 = C1831280xe7.LIZ(this.p);
        Visibility visibility2 = Visibility.HIDE;
        if (zLIZ2) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("register slotUIComponent ");
            sb7.append(OneClickFilmProgressBarComponent.class.getName());
            sb7.append(" api ");
            sb7.append(InterfaceC1377290lps.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb7));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption, c692300QyvEI, InterfaceC1377290lps.class, OneClickFilmProgressBarComponent.class, C1373510ljm.class, R.id.sit, visibility2, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 70));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("register component ");
            sb8.append(OneClickFilmSlideComponent.class.getName());
            sb8.append(" api ");
            sb8.append(C0UD0.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb8));
            alsComponentBuilder.LIZ.LIZ(null, attachOption, c692300QyvEI, C0UD0.class, OneClickFilmSlideComponent.class, new ALambdaS96S0400000_18(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, this, 8));
        }
        if (zLIZ3) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("register component ");
            sb9.append(OneClickFilmPanelComponent.class.getName());
            sb9.append(" api ");
            sb9.append(InterfaceC740850Sv2.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb9));
            alsComponentBuilder.LIZ.LIZ(null, attachOption, c692300QyvEI, InterfaceC740850Sv2.class, OneClickFilmPanelComponent.class, new ALambdaS96S0400000_18(new C0GW1(), alsComponentBuilder, this, abstractC2274651Dts, 9));
        }
        if (!zLIZ2) {
            if (ExtensionKt.LJIIJ()) {
                i2 = R.id.ez_;
            } else {
                i2 = R.id.ez7;
            }
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("register slotUIComponent ");
            sb10.append(GenericTemplateUIComponent.class.getName());
            sb10.append(" api ");
            sb10.append(C0UC9.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb10));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption, c692300QyvEI, C0UC9.class, GenericTemplateUIComponent.class, GenericTemplateRootScene.class, i2, visibility2, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 69));
        }
        boolean zLIZ4 = EnableGenericTemplateEdit.LIZ();
        if (zLIZ2) {
            i = R.id.ez__res_0x7f0a2486;
        } else {
            i = R.id.ez9;
        }
        if (zLIZ4) {
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("register slotUIComponent ");
            sb11.append(GenericTemplateEditComponent.class.getName());
            sb11.append(" api ");
            sb11.append(InterfaceC772540UCb.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb11));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption, c692300QyvEI, InterfaceC772540UCb.class, GenericTemplateEditComponent.class, GenericTemplateEditScene.class, i, visibility2, new ALambdaS239S0300000_16(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 288));
        }
        if ((C0QN4.LIZ() || zLIZ) && !CreationReviewerExtKt.LLLZ(this.p) && !CreationReviewerExtKt.Z(this.p) && CreationReviewerExtKt.LJ(this.p)) {
            z = true;
        }
        Visibility visibility3 = Visibility.SHOW;
        if (z) {
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("register slotUIComponent ");
            sb12.append(GenericTemplateEntranceComponent.class.getName());
            sb12.append(" api ");
            sb12.append(C0UCF.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb12));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption, c692300QyvEI, C0UCF.class, GenericTemplateEntranceComponent.class, GenericTemplateEntranceScene.class, R.id.i7g, visibility3, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 71));
        }
        if (EnableGenericTemplateEdit.LIZ()) {
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("register slotUIComponent ");
            sb13.append(GenericTemplateCutComponent.class.getName());
            sb13.append(" api ");
            sb13.append(GenericTemplateCutApi.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb13));
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption, c692300QyvEI, GenericTemplateCutApi.class, GenericTemplateCutComponent.class, GenericTemplateCutScene.class, R.id.ez8, visibility2, new ALambdaS96S0400000_18(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, this, 11));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r10v11, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r10v12, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r10v13, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r10v14, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r10v2, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r10v3, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r10v4, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r10v5, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r10v6, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r10v7, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r10v8, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r13v10, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r13v11, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r13v14, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r13v15, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r13v16, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r13v2, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r13v21, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r13v3, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r13v4, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r13v5, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r13v7, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r13v9, types: [com.bytedance.als.LiveValue] */
    public final void F0(AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts) {
        AttachOption attachOption;
        C692300Qyv c692300QyvHS;
        String str;
        AttachOption attachOption2;
        C692300Qyv c692300QyvHS2;
        AttachOption attachOption3;
        C692300Qyv c692300QyvHS3;
        AttachOption attachOption4;
        C692300Qyv c692300QyvPP0;
        boolean z;
        AttachOption attachOption5;
        C692300Qyv c692300QyvPP02;
        AttachOption attachOption6;
        C692300Qyv c692300QyvHS4;
        boolean z2;
        AttachOption attachOption7 = AttachOption.IMMEDIATE;
        if (EditorPerfOptSwitch.LIZ().getEditToolbarComponentLazyLoadOpt() && !ToolsUtilKt.LJ(this.p)) {
            if (ForceLazyCheckSettings.LIZ()) {
                attachOption = AttachOption.FORCE_LAZY;
            } else {
                attachOption = AttachOption.LAZY;
            }
            if (EditorPerfOptSwitch.LIZ().getEditToolbarComponentLazyLoadFastOpt()) {
                c692300QyvHS = ik().eI();
            } else {
                c692300QyvHS = ik().HS();
            }
        } else {
            attachOption = attachOption7;
            c692300QyvHS = null;
        }
        if (!CreationReviewerExtKt.LLLZ(this.p) && !C0TMK.LIZJ(this.p) && !C0TMK.LJ(this.p)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register component ");
            sb.append(C1394830mIA.class.getName());
            sb.append(" api ");
            sb.append(C0UCM.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb));
            str = null;
            alsComponentBuilder.LIZ.LIZ(null, attachOption, c692300QyvHS, C0UCM.class, C1394830mIA.class, new ALambdaS95S0400000_17(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, this, 8));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register component ");
            sb2.append(C1394830mIA.class.getName());
            sb2.append(" api ");
            sb2.append(C0UCM.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            str = null;
            alsComponentBuilder.LIZ.LIZ(null, attachOption, c692300QyvHS, C0UCM.class, C1394830mIA.class, new ALambdaS240S0300000_17(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 66));
        }
        if (((Boolean) EnableDynamicPayloadBottomBar.LIZ.getValue()).booleanValue()) {
            attachOption2 = AttachOption.LAZY;
            c692300QyvHS2 = ik().HS();
        } else {
            attachOption2 = attachOption7;
            c692300QyvHS2 = null;
        }
        if (CreationReviewerExtKt.LLLZ(this.p)) {
            Visibility visibility = Visibility.HIDE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("register slotUIComponent ");
            sb3.append(InfiniNoteNextButtonComponent.class.getName());
            sb3.append(" api ");
            sb3.append(C0TSE.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb3));
            alsComponentBuilder.LIZ.LIZIZ(str, attachOption7, str, C0TSE.class, InfiniNoteNextButtonComponent.class, C1299304w0.class, R.id.e1e, visibility, new ALambdaS239S0300000_16(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 289));
        } else if (ABManager.getInstance().getBooleanValue(true, "main_camera_bottom_bar_refactor_edit", 31744, false)) {
            Visibility visibility2 = Visibility.HIDE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("register uiGroupComponent ");
            sb4.append(InfiniBottomBarGroupComponent.class.getName());
            sb4.append(" api ");
            sb4.append(C0TSE.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb4));
            alsComponentBuilder.LIZ.LIZJ(str, attachOption2, c692300QyvHS2, C0TSE.class, InfiniBottomBarGroupComponent.class, R.id.ezs, visibility2, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 78));
        } else if (N0().RU()) {
            Visibility visibility3 = Visibility.HIDE;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("register slotUIComponent ");
            sb5.append(InfiniCustomBottomBarComponent.class.getName());
            sb5.append(" api ");
            sb5.append(C0TSE.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb5));
            alsComponentBuilder.LIZ.LIZIZ(str, attachOption7, str, C0TSE.class, InfiniCustomBottomBarComponent.class, C678370QcS.class, R.id.ezs, visibility3, new ALambdaS239S0300000_16(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 290));
        } else if (CreationReviewerExtKt.j0(this.p)) {
            Visibility visibility4 = Visibility.HIDE;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("register slotUIComponent ");
            sb6.append(InfiniMomentStyleBottomBarComponent.class.getName());
            sb6.append(" api ");
            sb6.append(C0TSE.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb6));
            alsComponentBuilder.LIZ.LIZIZ(str, attachOption7, str, C0TSE.class, InfiniMomentStyleBottomBarComponent.class, C1396460mKn.class, R.id.ezs, visibility4, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 73));
        } else if (CreationReviewerExtKt.i(this.p)) {
            Visibility visibility5 = Visibility.HIDE;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("register slotUIComponent ");
            sb7.append(InfiniSkipEditBottomBarComponent.class.getName());
            sb7.append(" api ");
            sb7.append(C0TSE.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb7));
            alsComponentBuilder.LIZ.LIZIZ(str, attachOption7, str, C0TSE.class, InfiniSkipEditBottomBarComponent.class, C1400705Tm.class, R.id.ezs, visibility5, new ALambdaS239S0300000_16(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 291));
        } else if (CreationReviewerExtKt.LLLZ(this.p)) {
            Visibility visibility6 = Visibility.HIDE;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("register slotUIComponent ");
            sb8.append(InfiniNoteBottomBarComponent.class.getName());
            sb8.append(" api ");
            sb8.append(C0TSE.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb8));
            alsComponentBuilder.LIZ.LIZIZ(str, attachOption7, str, C0TSE.class, InfiniNoteBottomBarComponent.class, C1299204vz.class, R.id.ezs, visibility6, new ALambdaS239S0300000_16(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 292));
        } else {
            Visibility visibility7 = Visibility.HIDE;
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("register slotUIComponent ");
            sb9.append(InfiniBottomBarComponent.class.getName());
            sb9.append(" api ");
            sb9.append(C0TSE.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb9));
            alsComponentBuilder.LIZ.LIZIZ(str, attachOption2, c692300QyvHS2, C0TSE.class, InfiniBottomBarComponent.class, InfiniBottomBarScene.class, R.id.ezs, visibility7, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 74));
        }
        C2269431DlS.LIZ("register component " + InfiniRenderInfoComponent.class.getName() + " api " + InterfaceC760820Tm9.class.getName());
        alsComponentBuilder.LIZ.LIZ(str, attachOption7, str, InterfaceC760820Tm9.class, InfiniRenderInfoComponent.class, new ALambdaS491S0200000_18(new C0GW1(), alsComponentBuilder, 140));
        if (EditorPerfOptSwitch.LIZ().getEditProgressBarComponentLazyLoadOpt()) {
            if (ForceLazyCheckSettings.LIZ()) {
                attachOption3 = AttachOption.FORCE_LAZY;
            } else {
                attachOption3 = AttachOption.LAZY;
            }
            c692300QyvHS3 = ik().HS();
        } else {
            attachOption3 = attachOption7;
            c692300QyvHS3 = null;
        }
        if (((Boolean) N0().f13215J.getValue()).booleanValue() && !CreationReviewerExtKt.LLLZ(this.p)) {
            C2269431DlS.LIZ("register component " + InfiniProgressBarComponent.class.getName() + " api " + InfiniProgressBarApi.class.getName());
            alsComponentBuilder.LIZ.LIZ(str, attachOption3, c692300QyvHS3, InfiniProgressBarApi.class, InfiniProgressBarComponent.class, new ALambdaS240S0300000_17(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 68));
        }
        if (EditorPerfOptSwitch.LIZ().getEditPlayControlComponentLazyLoadOpt()) {
            if (ForceLazyCheckSettings.LIZ()) {
                attachOption4 = AttachOption.FORCE_LAZY;
            } else {
                attachOption4 = AttachOption.LAZY;
            }
            c692300QyvPP0 = ik().PP0();
        } else {
            attachOption4 = attachOption7;
            c692300QyvPP0 = null;
        }
        if (EnableEditPlayControlNewStyle.LIZ()) {
            if (((Boolean) N0().y2.getValue()).booleanValue() && !CreationReviewerExtKt.LLLZ(this.p) && !CreationReviewerExtKt.LLLLZLLIL(this.p)) {
                z2 = true;
            } else {
                z2 = false;
            }
            Visibility visibility8 = Visibility.SHOW;
            if (z2) {
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("register slotUIComponent ");
                sb10.append(InfiniPlayControlComponentV3.class.getName());
                sb10.append(" api ");
                sb10.append(InterfaceC731390Sfm.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb10));
                alsComponentBuilder.LIZ.LIZIZ(str, attachOption4, c692300QyvPP0, InterfaceC731390Sfm.class, InfiniPlayControlComponentV3.class, InfiniPlayControlSceneV3.class, R.id.e1k, visibility8, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 77));
            }
        } else {
            if (((Boolean) N0().y2.getValue()).booleanValue() && !CreationReviewerExtKt.LLLZ(this.p)) {
                z = true;
            } else {
                z = false;
            }
            Visibility visibility9 = Visibility.SHOW;
            if (z) {
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("register slotUIComponent ");
                sb11.append(InfiniPlayControlComponentV2.class.getName());
                sb11.append(" api ");
                sb11.append(InterfaceC731390Sfm.class.getName());
                C2269431DlS.LIZ(StringBuilderCache.release(sb11));
                alsComponentBuilder.LIZ.LIZIZ(str, attachOption4, c692300QyvPP0, InterfaceC731390Sfm.class, InfiniPlayControlComponentV2.class, InfiniPlayControlScene.class, R.id.e1k, visibility9, new ALambdaS240S0300000_17(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 69));
            }
        }
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("register component ");
        sb12.append(C748000TFr.class.getName());
        sb12.append(" api ");
        sb12.append(InterfaceC748010TFs.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb12));
        alsComponentBuilder.LIZ.LIZ(str, attachOption7, str, InterfaceC748010TFs.class, C748000TFr.class, new ALambdaS491S0200000_18(new C0GW1(), alsComponentBuilder, 141));
        if (EditorPerfOptSwitch.LIZ().getEditThumbnailComponentLazyLoadOpt()) {
            if (ForceLazyCheckSettings.LIZ()) {
                attachOption5 = AttachOption.FORCE_LAZY;
            } else {
                attachOption5 = AttachOption.LAZY;
            }
            if (QuickSwitchEditMultiMaterial.LIZ()) {
                c692300QyvPP02 = ik().HS();
            } else {
                c692300QyvPP02 = ik().PP0();
            }
        } else {
            attachOption5 = attachOption7;
            c692300QyvPP02 = null;
        }
        if (!CreationReviewerExtKt.LLLZ(this.p) && ((!CreationReviewerExtKt.LLZLLIL(this.p) || (CreateEnableImageDynamic.LIZ() && Intrinsics.areEqual(this.p.getEditorData().getEnterFrom(), "take_photo"))) && N0().n30() && !CreationReviewerExtKt.j0(this.p) && (AigcRefactorMultiModeEnable.LIZ() || !CreationReviewerExtKt.LLJJI(this.p)))) {
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("register component ");
            sb13.append(InfiniThumbsComponent.class.getName());
            sb13.append(" api ");
            sb13.append(C0UCH.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb13));
            alsComponentBuilder.LIZ.LIZ(str, attachOption5, c692300QyvPP02, C0UCH.class, InfiniThumbsComponent.class, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 72));
        }
        if (EditorPerfOptSwitch.LIZ().getEditNoteThumbnailComponentLazyLoadOpt()) {
            if (ForceLazyCheckSettings.LIZ()) {
                attachOption6 = AttachOption.FORCE_LAZY;
            } else {
                attachOption6 = AttachOption.LAZY;
            }
            c692300QyvHS4 = ik().HS();
        } else {
            attachOption6 = attachOption7;
            c692300QyvHS4 = null;
        }
        if (CreationReviewerExtKt.LLLZ(this.p)) {
            Visibility visibility10 = Visibility.HIDE;
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("register slotUIComponent ");
            sb14.append(InfiniNoteThumbnailComponent.class.getName());
            sb14.append(" api ");
            sb14.append(InterfaceC769300Tzp.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb14));
            alsComponentBuilder.LIZ.LIZIZ(str, attachOption6, c692300QyvHS4, InterfaceC769300Tzp.class, InfiniNoteThumbnailComponent.class, C1380940lvl.class, R.id.e1f, visibility10, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 75));
        }
        if (CreationReviewerExtKt.LLLZ(this.p)) {
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append("register component ");
            sb15.append(InfiniMoreSettingLogicComponent.class.getName());
            sb15.append(" api ");
            sb15.append(InterfaceC425640Gfn.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb15));
            alsComponentBuilder.LIZ.LIZ(str, attachOption7, str, InterfaceC425640Gfn.class, InfiniMoreSettingLogicComponent.class, new ALambdaS491S0200000_18(new C0GW1(), alsComponentBuilder, 142));
        }
        if (CreationReviewerExtKt.LLLZ(this.p)) {
            Visibility visibility11 = Visibility.HIDE;
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append("register slotUIComponent ");
            sb16.append(IninfiMoreSettingComponent.class.getName());
            sb16.append(" api ");
            sb16.append(InterfaceC425630Gfm.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb16));
            alsComponentBuilder.LIZ.LIZIZ(str, attachOption7, str, InterfaceC425630Gfm.class, IninfiMoreSettingComponent.class, C425600Gfj.class, R.id.e2l, visibility11, new ALambdaS232S0300000_9(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 71));
        }
        StringBuilder sb17 = StringBuilderCache.get();
        sb17.append("register component ");
        sb17.append(C762330Toa.class.getName());
        sb17.append(" api ");
        sb17.append(InterfaceC533860Kpx.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb17));
        alsComponentBuilder.LIZ.LIZ(str, attachOption7, str, InterfaceC533860Kpx.class, C762330Toa.class, new ALambdaS240S0300000_17(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 67));
        StringBuilder sb18 = StringBuilderCache.get();
        sb18.append("register component ");
        sb18.append(InfiniExitStateDialogComponent.class.getName());
        sb18.append(" api ");
        sb18.append(C0GOD.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb18));
        alsComponentBuilder.LIZ.LIZ(str, attachOption7, str, C0GOD.class, InfiniExitStateDialogComponent.class, new ALambdaS490S0200000_17(new C0GW1(), alsComponentBuilder, 177));
        if (N0().qO0()) {
            StringBuilder sb19 = StringBuilderCache.get();
            sb19.append("register component ");
            sb19.append(InfiniAiTextComponent.class.getName());
            sb19.append(" api ");
            sb19.append(InterfaceC676000QWt.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb19));
            alsComponentBuilder.LIZ.LIZ(str, attachOption7, str, InterfaceC676000QWt.class, InfiniAiTextComponent.class, new ALambdaS490S0200000_17(new C0GW1(), alsComponentBuilder, 178));
        }
        if (CreationReviewerExtKt.J(this.p)) {
            Visibility visibility12 = Visibility.HIDE;
            C2269431DlS.LIZ("register slotUIComponent " + SelectFrameVideoDownloadComponent.class.getName() + " api " + InterfaceC764540Ts9.class.getName());
            alsComponentBuilder.LIZ.LIZIZ(null, attachOption7, null, InterfaceC764540Ts9.class, SelectFrameVideoDownloadComponent.class, SelectFrameVideoDownloadScene.class, R.id.xoq, visibility12, new ALambdaS241S0300000_18(new C0GW1(), alsComponentBuilder, abstractC2274651Dts, 76));
        }
        if (this.p.getPublishMobData().isUpgradeFromLegacy()) {
            StringBuilder sb20 = StringBuilderCache.get();
            sb20.append("register component ");
            sb20.append(LegacyMVCompactComponent.class.getName());
            sb20.append(" api ");
            sb20.append(C0GKN.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb20));
            alsComponentBuilder.LIZ.LIZ(null, attachOption7, null, C0GKN.class, LegacyMVCompactComponent.class, new ALambdaS482S0200000_9(new C0GW1(), alsComponentBuilder, 177));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniBusinessRootComponent(AbstractC2274651Dts parentGroupScene, ObjectContainer diContainer, InfiniComposer infiniComposer) {
        super(parentGroupScene, diContainer);
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = infiniComposer;
        this.k = "InfiniBusinessRootComponent";
        this.l = C680170QfM.LIZ(this.b, InfiniWindowsPreviewApi.class);
        this.f13205m = C680170QfM.LIZIZ(this.b, InterfaceC729650Scy.class);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(diContainer, this, 63));
        this.o = (InterfaceC756950Tfu) this.b.LJII(null, InterfaceC756950Tfu.class);
        this.p = (CreationData) this.b.LJII(null, CreationData.class);
        this.q = C680170QfM.LIZIZ(this.b, InterfaceC767530Twy.class);
        this.f13206t = R.layout.__res_0x7f0d2e03;
        this.u = true;
    }
}
