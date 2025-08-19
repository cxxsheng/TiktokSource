package com.ss.android.ugc.aweme.record;

import X.AbstractC1386510m4k;
import X.AbstractC716790RxK;
import X.C0GRI;
import X.C0GU8;
import X.C0GW1;
import X.C0GYT;
import X.C0L8U;
import X.C0QPB;
import X.C0QPF;
import X.C0QRK;
import X.C0QRM;
import X.C0R03;
import X.C0R04;
import X.C0R1F;
import X.C0RBW;
import X.C0RBX;
import X.C0RCA;
import X.C0RE4;
import X.C0RGR;
import X.C0RHM;
import X.C0RHN;
import X.C0S0P;
import X.C1339120kqJ;
import X.C1368900lcL;
import X.C1369710lde;
import X.C1385580m3F;
import X.C1826370xWC;
import X.C1G59;
import X.C2252381Cz3;
import X.C2269431DlS;
import X.C2274301DtJ;
import X.C418830GNq;
import X.C681310QhC;
import X.C681990QiI;
import X.C682140QiX;
import X.C682340Qir;
import X.C684780Qmn;
import X.C684930Qn2;
import X.C685860QoX;
import X.C686960QqJ;
import X.C688840QtL;
import X.C689110Qtm;
import X.C689640Qud;
import X.C689820Quv;
import X.C692300Qyv;
import X.C695660RAj;
import X.C701330RWe;
import X.C716760RxH;
import X.InterfaceC1825350xUY;
import X.InterfaceC1825450xUi;
import X.InterfaceC424010GdA;
import X.InterfaceC425300GfF;
import X.InterfaceC675710QVq;
import X.InterfaceC681350QhG;
import X.InterfaceC681950QiE;
import X.InterfaceC682730QjU;
import X.InterfaceC683150QkA;
import X.InterfaceC683220QkH;
import X.InterfaceC683350QkU;
import X.InterfaceC683370QkW;
import X.InterfaceC683460Qkf;
import X.InterfaceC684770Qmm;
import X.InterfaceC684790Qmo;
import X.InterfaceC685190QnS;
import X.InterfaceC685240QnX;
import X.InterfaceC685630QoA;
import X.InterfaceC685800QoR;
import X.InterfaceC685810QoS;
import X.InterfaceC686260QpB;
import X.InterfaceC686370QpM;
import X.InterfaceC686410QpQ;
import X.InterfaceC686460QpV;
import X.InterfaceC686500QpZ;
import X.InterfaceC686520Qpb;
import X.InterfaceC686840Qq7;
import X.InterfaceC686860Qq9;
import X.InterfaceC687580QrJ;
import X.InterfaceC687590QrK;
import X.InterfaceC687790Qre;
import X.InterfaceC688380Qsb;
import X.InterfaceC688390Qsc;
import X.InterfaceC688630Qt0;
import X.InterfaceC688730QtA;
import X.InterfaceC688860QtN;
import X.InterfaceC689670Qug;
import X.InterfaceC690700QwL;
import X.InterfaceC690730QwO;
import X.InterfaceC690800QwV;
import X.InterfaceC690840QwZ;
import X.InterfaceC690920Qwh;
import X.InterfaceC691100Qwz;
import X.InterfaceC692690QzY;
import X.InterfaceC693610R2m;
import X.InterfaceC700250RSa;
import X.InterfaceC706950RhS;
import X.InterfaceTextureViewSurfaceTextureListenerC695690RAm;
import android.content.Context;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bytekn.foundation.logger.Log;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.feature.FeatureDSLComponentBuilder;
import com.bytedance.als.ui.Visibility;
import com.bytedance.creativex.recorder.filter.api.root.FilterRootComponent;
import com.bytedance.creativex.recorder.filter.panel.FilterPanelViewModel;
import com.bytedance.creativex.recorder.filter.swipe.FilterSwipeLogicComponent;
import com.bytedance.creativex.recorder.sticker.panel.RecordStickerPanelViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.creationtool.StickerArbiterKt;
import com.ss.android.ugc.aweme.effect.EnableRecordSlideComponentRefactor;
import com.ss.android.ugc.aweme.image.ImageAlbumUseTemplateAnchor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent;
import com.ss.android.ugc.aweme.orientation.RecordIconsRotateAnimComponent;
import com.ss.android.ugc.aweme.property.LoraPortraitSupportManage;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.property.RecordPageSelectFilterPromptBugfix;
import com.ss.android.ugc.aweme.property.RecordTemplateVideoPreviewEnable;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.record.SolidRecordPageFactory;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMusic;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab;
import com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHd;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shootmode.CameraShootModeKt;
import com.ss.android.ugc.aweme.shortvideo.DuetSwitchMainContext;
import com.ss.android.ugc.aweme.shortvideo.RecordingOperationPanel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyComponent;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyPanelComponent;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountDownComponent;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.AwemeRecordFlowControlComponent;
import com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordFollowingShootComponent;
import com.ss.android.ugc.aweme.shortvideo.gesture.RecordGestureOptimizeExperiment;
import com.ss.android.ugc.aweme.shortvideo.gesture.RecordToolsGestureOptiLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabRootComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.NewQuickShootTopTabUIComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.MainRecordActivityDelegateComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.SupportRecordComponentsLoadOnDemand;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.TakePhotoModeComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.component.RecordPermissionComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.zoom.RecordZoomComponent;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.panel.AwemeStickerPanelUiComponent;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.aweme.sticker.root.StickerRootComponent;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.sticker.slideslip.StickerViewIndependentOfSlideSlipComponent;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideEffectComponent;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideLogicComponent;
import com.ss.android.ugc.aweme.sticker.types.slowmotion.SlowMotionStickerGuideComponent;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerCategoryTabView;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel;
import com.ss.android.ugc.aweme.story.newinteract.RecordHandsFreeComponent;
import com.ss.android.ugc.aweme.story.quickshoot.QuickShootControlProgressComponent;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationComponent;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIComponent;
import com.ss.android.ugc.gamora.recorder.choosemusic.StoryBaseRecordChooseMusicComponent;
import com.ss.android.ugc.gamora.recorder.choosemusic.groupedfeatureapi.RecordMusicRootComponent;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicComponent;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarScene;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotComponent;
import com.ss.android.ugc.gamora.recorder.earback.EarBackLogicComponent;
import com.ss.android.ugc.gamora.recorder.exit.RecordExitComponent;
import com.ss.android.ugc.gamora.recorder.musicpanel.RecordMusicPanelComponent;
import com.ss.android.ugc.gamora.recorder.note.NoteCreationComponent;
import com.ss.android.ugc.gamora.recorder.panelrecord.RecordOnStickerPanelComponent;
import com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent;
import com.ss.android.ugc.gamora.recorder.progress.root.RecordControlProgressRootComponent;
import com.ss.android.ugc.gamora.recorder.setting.RecordSettingLogicComponent;
import com.ss.android.ugc.gamora.recorder.speed.RecordSpeedComponent;
import com.ss.android.ugc.gamora.recorder.sticker.support.StickerSupportLogicComponent;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarComponent;
import com.ss.android.ugc.gamora.recorder.toolbar.root.RecordToolbarRootComponent;
import com.ss.android.ugc.gamora.recorder.volumekeyrecord.VolumeKeyRecordLogicComponent;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS28S0500000_16;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SolidRecordPageFactory implements InterfaceC689670Qug {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(427));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(425));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(426));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v8, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r21v9, types: [com.bytedance.als.LiveValue] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v23, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v26, types: [X.0m4k] */
    /* JADX WARN: Type inference failed for: r5v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v43, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v44, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v47, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v48, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v53, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v57, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v46, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v47, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v50, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v23, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v27, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v30, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v31, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v34, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v36, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.util.ArrayList] */
    @Override // X.InterfaceC689670Qug
    public final void LIZJ(AlsComponentBuilder builder, C689640Qud parentScene, ShortVideoContext shortVideoContext, C692300Qyv c692300Qyv) {
        ?? EmptyList;
        ?? EmptyList2;
        ?? EmptyList3;
        ?? EmptyList4;
        ?? EmptyList5;
        ?? EmptyList6;
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        CameraShootMode cameraShootModeFindCameraShootModeByLabel;
        ?? EmptyList7;
        ?? EmptyList8;
        ?? EmptyList9;
        ?? EmptyList10;
        ?? EmptyList11;
        ?? EmptyList12;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "SolidRecordPageFactory", "create start");
        AttachOption attachOption = LJ(null);
        AttachOption attachOption2 = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(MainRecordActivityDelegateComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC683150QkA.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        builder.LIZ.LIZ(null, attachOption2, null, InterfaceC683150QkA.class, MainRecordActivityDelegateComponent.class, new ALambdaS489S0200000_16(new C0GW1(), builder, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        AbstractC1386510m4k abstractC1386510m4k = builder.LIZ;
        FeatureDSLComponentBuilder featureDSLComponentBuilder = new FeatureDSLComponentBuilder(abstractC1386510m4k, "toolbar", abstractC1386510m4k.LJ().LIZIZ);
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption2, null, InterfaceC686860Qq9.class, RecordToolbarRootComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder, 151));
        if (Intrinsics.areEqual(shortVideoContext.getEditReportModel().getShootWay(), "avatar_setting")) {
            featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption2, null, C0QRM.class, C0QRK.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder, parentScene, 132));
        }
        featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption2, null, InterfaceC690920Qwh.class, OptimizedRecordToolbarComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder, parentScene, 131));
        if (C0RE4.LJIIL(shortVideoContext, C686960QqJ.LIZ(shortVideoContext))) {
            String strLJJJLIIL = C701330RWe.LJJJLIIL(shortVideoContext);
            if (strLJJJLIIL == null) {
                strLJJJLIIL = "";
            }
            C684930Qn2 c684930Qn2LJ = C2252381Cz3.LIZIZ.LIZIZ().LJ();
            String simpleName = RecordSettingLogicComponent.class.getSimpleName();
            List<String> listLIZJ = c684930Qn2LJ.LIZJ();
            if (listLIZJ == null) {
                EmptyList11 = CollectionsKt__CollectionsKt.emptyList();
            } else {
                EmptyList11 = new ArrayList();
                for (Object obj : listLIZJ) {
                    if (obj != null) {
                        EmptyList11.add(obj);
                    }
                }
            }
            List<String> listLIZ = c684930Qn2LJ.LIZ();
            if (listLIZ == null) {
                EmptyList12 = CollectionsKt__CollectionsKt.emptyList();
            } else {
                EmptyList12 = new ArrayList();
                for (Object obj2 : listLIZ) {
                    if (obj2 != null) {
                        EmptyList12.add(obj2);
                    }
                }
            }
            if (c684930Qn2LJ.LIZIZ() && ((EmptyList11.isEmpty() || EmptyList11.contains(strLJJJLIIL)) && (EmptyList12.isEmpty() || !EmptyList12.contains(simpleName)))) {
                featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), LJ(c692300Qyv), c692300Qyv, InterfaceC693610R2m.class, RecordSettingLogicComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder, parentScene, 133));
            } else {
                featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOption, null, InterfaceC693610R2m.class, RecordSettingLogicComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder, parentScene, 134));
            }
        }
        if (AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) {
            String strLJJJLIIL2 = C701330RWe.LJJJLIIL(shortVideoContext);
            if (strLJJJLIIL2 == null) {
                strLJJJLIIL2 = "";
            }
            C684930Qn2 c684930Qn2LJ2 = C2252381Cz3.LIZIZ.LIZIZ().LJ();
            String simpleName2 = LoraPortraitManagerUIComponent.class.getSimpleName();
            List<String> listLIZJ2 = c684930Qn2LJ2.LIZJ();
            if (listLIZJ2 == null) {
                EmptyList7 = CollectionsKt__CollectionsKt.emptyList();
            } else {
                EmptyList7 = new ArrayList();
                for (Object obj3 : listLIZJ2) {
                    if (obj3 != null) {
                        EmptyList7.add(obj3);
                    }
                }
            }
            List<String> listLIZ2 = c684930Qn2LJ2.LIZ();
            if (listLIZ2 == null) {
                EmptyList8 = CollectionsKt__CollectionsKt.emptyList();
            } else {
                EmptyList8 = new ArrayList();
                for (Object obj4 : listLIZ2) {
                    if (obj4 != null) {
                        EmptyList8.add(obj4);
                    }
                }
            }
            if (c684930Qn2LJ2.LIZIZ() && ((EmptyList7.isEmpty() || EmptyList7.contains(strLJJJLIIL2)) && (EmptyList8.isEmpty() || !EmptyList8.contains(simpleName2)))) {
                boolean zLIZ = LoraPortraitSupportManage.LIZ();
                AttachOption attachOptionLJ = LJ(c692300Qyv);
                if (zLIZ) {
                    C2269431DlS.LIZ("register component " + LoraPortraitManagerUIComponent.class.getName() + " api " + C0GRI.class.getName());
                    builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, C0GRI.class, LoraPortraitManagerUIComponent.class, new ALambdaS232S0300000_9(new C0GW1(), builder, parentScene, 20));
                }
            } else if (LoraPortraitSupportManage.LIZ()) {
                AttachOption attachOption3 = AttachOption.IMMEDIATE;
                C2269431DlS.LIZ("register component " + LoraPortraitManagerUIComponent.class.getName() + " api " + C0GRI.class.getName());
                builder.LIZ.LIZ(null, attachOption3, null, C0GRI.class, LoraPortraitManagerUIComponent.class, new ALambdaS232S0300000_9(new C0GW1(), builder, parentScene, 21));
            }
            String strLJJJLIIL3 = C701330RWe.LJJJLIIL(shortVideoContext);
            if (strLJJJLIIL3 == null) {
                strLJJJLIIL3 = "";
            }
            C684930Qn2 c684930Qn2LJ3 = C2252381Cz3.LIZIZ.LIZIZ().LJ();
            String simpleName3 = AICreationComponent.class.getSimpleName();
            List<String> listLIZJ3 = c684930Qn2LJ3.LIZJ();
            if (listLIZJ3 == null) {
                EmptyList9 = CollectionsKt__CollectionsKt.emptyList();
            } else {
                EmptyList9 = new ArrayList();
                for (Object obj5 : listLIZJ3) {
                    if (obj5 != null) {
                        EmptyList9.add(obj5);
                    }
                }
            }
            List<String> listLIZ3 = c684930Qn2LJ3.LIZ();
            if (listLIZ3 == null) {
                EmptyList10 = CollectionsKt__CollectionsKt.emptyList();
            } else {
                EmptyList10 = new ArrayList();
                for (Object obj6 : listLIZ3) {
                    if (obj6 != null) {
                        EmptyList10.add(obj6);
                    }
                }
            }
            if (c684930Qn2LJ3.LIZIZ() && ((EmptyList9.isEmpty() || EmptyList9.contains(strLJJJLIIL3)) && (EmptyList10.isEmpty() || !EmptyList10.contains(simpleName3)))) {
                AttachOption attachOptionLJ2 = LJ(c692300Qyv);
                C2269431DlS.LIZ("register component " + AICreationComponent.class.getName() + " api " + InterfaceC424010GdA.class.getName());
                builder.LIZ.LIZ(null, attachOptionLJ2, c692300Qyv, InterfaceC424010GdA.class, AICreationComponent.class, new ALambdaS482S0200000_9(new C0GW1(), builder, 60));
            } else {
                AttachOption attachOption4 = AttachOption.IMMEDIATE;
                C2269431DlS.LIZ("register component " + AICreationComponent.class.getName() + " api " + InterfaceC424010GdA.class.getName());
                builder.LIZ.LIZ(null, attachOption4, null, InterfaceC424010GdA.class, AICreationComponent.class, new ALambdaS482S0200000_9(new C0GW1(), builder, 61));
            }
        }
        CreativePermissionManager.LJJIIJ();
        AttachOption attachOption5 = AttachOption.IMMEDIATE;
        String str = null;
        C2269431DlS.LIZ("register component " + RecordPermissionComponent.class.getName() + " api " + InterfaceC682730QjU.class.getName());
        builder.LIZ.LIZ(null, attachOption5, null, InterfaceC682730QjU.class, RecordPermissionComponent.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 130));
        AbstractC1386510m4k abstractC1386510m4k2 = builder.LIZ;
        FeatureDSLComponentBuilder featureDSLComponentBuilder2 = new FeatureDSLComponentBuilder(abstractC1386510m4k2, "record_control_progress", abstractC1386510m4k2.LJ().LIZIZ);
        featureDSLComponentBuilder2.getAlsLogicContainer().LIZ(featureDSLComponentBuilder2.getFeatureName(), attachOption5, null, InterfaceC690730QwO.class, RecordControlProgressRootComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder2, 152));
        if (RecordCameraFlowRefactor.LIZ()) {
            featureDSLComponentBuilder2.getAlsLogicContainer().LIZ(featureDSLComponentBuilder2.getFeatureName(), attachOption5, null, C0R1F.class, AllInOneRecordControlProgressComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder2, parentScene, 135));
        }
        if (!RecordCameraFlowRefactor.LIZ()) {
            featureDSLComponentBuilder2.getAlsLogicContainer().LIZ(featureDSLComponentBuilder2.getFeatureName(), attachOption5, null, C0R1F.class, QuickShootControlProgressComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder2, parentScene, 136));
        }
        String strLJJJLIIL4 = C701330RWe.LJJJLIIL(shortVideoContext);
        if (strLJJJLIIL4 == null) {
            strLJJJLIIL4 = "";
        }
        C684930Qn2 c684930Qn2LJ4 = C2252381Cz3.LIZIZ.LIZIZ().LJ();
        String simpleName4 = VolumeKeyRecordLogicComponent.class.getSimpleName();
        List<String> listLIZJ4 = c684930Qn2LJ4.LIZJ();
        if (listLIZJ4 == null) {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            EmptyList = new ArrayList();
            for (Object obj7 : listLIZJ4) {
                if (obj7 != null) {
                    EmptyList.add(obj7);
                }
            }
        }
        List<String> listLIZ4 = c684930Qn2LJ4.LIZ();
        if (listLIZ4 == null) {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        } else {
            EmptyList2 = new ArrayList();
            for (Object obj8 : listLIZ4) {
                if (obj8 != null) {
                    EmptyList2.add(obj8);
                }
            }
        }
        if (c684930Qn2LJ4.LIZIZ() && ((EmptyList.isEmpty() || EmptyList.contains(strLJJJLIIL4)) && (EmptyList2.isEmpty() || !EmptyList2.contains(simpleName4)))) {
            featureDSLComponentBuilder2.getAlsLogicContainer().LIZ(featureDSLComponentBuilder2.getFeatureName(), LJ(c692300Qyv), c692300Qyv, InterfaceC690700QwL.class, VolumeKeyRecordLogicComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder2, 153));
        } else {
            featureDSLComponentBuilder2.getAlsLogicContainer().LIZ(featureDSLComponentBuilder2.getFeatureName(), attachOption, null, InterfaceC690700QwL.class, VolumeKeyRecordLogicComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder2, 154));
        }
        C685860QoX.LIZJ(attachOption, builder, parentScene, shortVideoContext);
        if (!C701330RWe.LJIIZILJ(shortVideoContext)) {
            AICreationModel aICreationModelLJI = C701330RWe.LJI(shortVideoContext);
            if (aICreationModelLJI == null || !aICreationModelLJI.isAICreationProp() || !C701330RWe.LJJJLL(shortVideoContext)) {
                C685860QoX.LIZIZ(attachOption, builder, parentScene, shortVideoContext);
            }
        } else {
            Intrinsics.checkNotNullParameter(attachOption, "attachOption");
            FeatureCameraTab featureCameraTabLJIIJ = C701330RWe.LJIIJ(shortVideoContext);
            if (featureCameraTabLJIIJ != null) {
                ToolsLogUtil.i(C1339120kqJ.LIZIZ, "tab_config", "register bottom component");
                String landingModeId = featureCameraTabLJIIJ.getLandingModeId();
                if (landingModeId != null && (cameraShootModeFindCameraShootModeByLabel = CameraShootModeKt.findCameraShootModeByLabel(landingModeId)) != null) {
                    CameraShootMode cameraShootMode = shortVideoContext.C2;
                    AbstractC1386510m4k abstractC1386510m4k3 = builder.LIZ;
                    FeatureDSLComponentBuilder featureDSLComponentBuilder3 = new FeatureDSLComponentBuilder(abstractC1386510m4k3, "new_bottom_tab", abstractC1386510m4k3.LJ().LIZIZ);
                    featureDSLComponentBuilder3.getAlsLogicContainer().LIZ(featureDSLComponentBuilder3.getFeatureName(), attachOption, null, InterfaceC685800QoR.class, NewBottomTabRootComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder3, 231));
                    featureDSLComponentBuilder3.getAlsLogicContainer().LIZ(featureDSLComponentBuilder3.getFeatureName(), attachOption, null, InterfaceC687580QrJ.class, NewBottomTabComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder3, parentScene, 211));
                    featureDSLComponentBuilder3.getAlsLogicContainer().LIZ(featureDSLComponentBuilder3.getFeatureName(), attachOption, null, InterfaceC687590QrK.class, NewQuickShootTopTabUIComponent.class, new ALambdaS28S0500000_16(new C0GW1(), featureDSLComponentBuilder3, parentScene, cameraShootModeFindCameraShootModeByLabel, cameraShootMode, 8));
                }
            }
        }
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            Visibility visibility = Visibility.SHOW;
            AttachOption attachOption6 = AttachOption.IMMEDIATE;
            C2269431DlS.LIZ("register slotUIComponent " + RecordDockBarSlotComponent.class.getName() + " api " + InterfaceC684770Qmm.class.getName());
            builder.LIZ.LIZIZ(null, attachOption6, null, InterfaceC684770Qmm.class, RecordDockBarSlotComponent.class, RecordDockBarScene.class, R.id.voi, visibility, new ALambdaS28S0500000_16(new C0GW1(), builder, parentScene, shortVideoContext, this, 3));
        } else {
            AttachOption attachOption7 = AttachOption.IMMEDIATE;
            C2269431DlS.LIZ("register component " + C682140QiX.class.getName() + " api " + InterfaceC688380Qsb.class.getName());
            builder.LIZ.LIZ(null, attachOption7, null, InterfaceC688380Qsb.class, C682140QiX.class, new ALambdaS28S0500000_16(new C0GW1(), builder, parentScene, this, shortVideoContext, 2));
        }
        if (((Boolean) RecordIconsRotateAnimComponent.RecordSupportLandscapeEnable.LIZ.getValue()).booleanValue() && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && Intrinsics.areEqual(feature.getRotateContent(), Boolean.TRUE)) {
            AttachOption attachOption8 = AttachOption.IMMEDIATE;
            C2269431DlS.LIZ("register component " + RecordIconsRotateAnimComponent.class.getName() + " api " + InterfaceC686370QpM.class.getName());
            builder.LIZ.LIZ(null, attachOption8, null, InterfaceC686370QpM.class, RecordIconsRotateAnimComponent.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 149));
        }
        if (C0RE4.LJIILL(shortVideoContext)) {
            AttachOption attachOption9 = AttachOption.IMMEDIATE;
            C2269431DlS.LIZ("register component " + RecordRatioComponentV2.class.getName() + " api " + RecordRatioApiComponent.class.getName());
            builder.LIZ.LIZ(null, attachOption9, null, RecordRatioApiComponent.class, RecordRatioComponentV2.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 150));
        }
        String strLJJJLIIL5 = C701330RWe.LJJJLIIL(shortVideoContext);
        if (strLJJJLIIL5 == null) {
            strLJJJLIIL5 = "";
        }
        C684930Qn2 c684930Qn2LJ5 = C2252381Cz3.LIZIZ.LIZIZ().LJ();
        String simpleName5 = RecordZoomComponent.class.getSimpleName();
        List<String> listLIZJ5 = c684930Qn2LJ5.LIZJ();
        if (listLIZJ5 == null) {
            EmptyList3 = CollectionsKt__CollectionsKt.emptyList();
        } else {
            EmptyList3 = new ArrayList();
            for (Object obj9 : listLIZJ5) {
                if (obj9 != null) {
                    EmptyList3.add(obj9);
                }
            }
        }
        List<String> listLIZ5 = c684930Qn2LJ5.LIZ();
        if (listLIZ5 == null) {
            EmptyList4 = CollectionsKt__CollectionsKt.emptyList();
        } else {
            EmptyList4 = new ArrayList();
            for (Object obj10 : listLIZ5) {
                if (obj10 != null) {
                    EmptyList4.add(obj10);
                }
            }
        }
        if (c684930Qn2LJ5.LIZIZ() && ((EmptyList3.isEmpty() || EmptyList3.contains(strLJJJLIIL5)) && (EmptyList4.isEmpty() || !EmptyList4.contains(simpleName5)))) {
            boolean zLJIILLIIL = C0RE4.LJIILLIIL(shortVideoContext);
            AttachOption attachOptionLJ3 = LJ(c692300Qyv);
            if (zLJIILLIIL) {
                C2269431DlS.LIZ("register component " + RecordZoomComponent.class.getName() + " api " + InterfaceC685630QoA.class.getName());
                str = null;
                builder.LIZ.LIZ(null, attachOptionLJ3, c692300Qyv, InterfaceC685630QoA.class, RecordZoomComponent.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 137));
            }
        } else if (C0RE4.LJIILLIIL(shortVideoContext)) {
            AttachOption attachOption10 = AttachOption.IMMEDIATE;
            C2269431DlS.LIZ("register component " + RecordZoomComponent.class.getName() + " api " + InterfaceC685630QoA.class.getName());
            builder.LIZ.LIZ(null, attachOption10, null, InterfaceC685630QoA.class, RecordZoomComponent.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 138));
        }
        if (ToolsRecordTakePhotoHd.LIZ()) {
            AttachOption attachOption11 = AttachOption.IMMEDIATE;
            C2269431DlS.LIZ("register component " + TakePhotoModeComponent.class.getName() + " api " + InterfaceC691100Qwz.class.getName());
            builder.LIZ.LIZ(str, attachOption11, str, InterfaceC691100Qwz.class, TakePhotoModeComponent.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 148));
        }
        String strLJJJLIIL6 = C701330RWe.LJJJLIIL(shortVideoContext);
        if (strLJJJLIIL6 == null) {
            strLJJJLIIL6 = "";
        }
        C684930Qn2 c684930Qn2LJ6 = C2252381Cz3.LIZIZ.LIZIZ().LJ();
        String simpleName6 = NoteCreationComponent.class.getSimpleName();
        List<String> listLIZJ6 = c684930Qn2LJ6.LIZJ();
        if (listLIZJ6 == null) {
            EmptyList5 = CollectionsKt__CollectionsKt.emptyList();
        } else {
            EmptyList5 = new ArrayList();
            for (Object obj11 : listLIZJ6) {
                if (obj11 != null) {
                    EmptyList5.add(obj11);
                }
            }
        }
        List<String> listLIZ6 = c684930Qn2LJ6.LIZ();
        if (listLIZ6 == null) {
            EmptyList6 = CollectionsKt__CollectionsKt.emptyList();
        } else {
            EmptyList6 = new ArrayList();
            for (Object obj12 : listLIZ6) {
                if (obj12 != null) {
                    EmptyList6.add(obj12);
                }
            }
        }
        if ((!c684930Qn2LJ6.LIZIZ() || ((!EmptyList5.isEmpty() && !EmptyList5.contains(strLJJJLIIL6)) || (!EmptyList6.isEmpty() && EmptyList6.contains(simpleName6)))) && ImageAlbumUseTemplateAnchor.getEnable()) {
            AttachOption attachOption12 = AttachOption.IMMEDIATE;
            C2269431DlS.LIZ("register component " + NoteCreationComponent.class.getName() + " api " + InterfaceC425300GfF.class.getName());
            builder.LIZ.LIZ(str, attachOption12, str, InterfaceC425300GfF.class, NoteCreationComponent.class, new ALambdaS482S0200000_9(new C0GW1(), builder, 62));
        }
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "SolidRecordPageFactory", "create done");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v23, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.List] */
    @Override // X.InterfaceC689670Qug
    public final void LIZIZ(AlsComponentBuilder builder, C689640Qud parentScene, ShortVideoContext shortVideoContext, Bundle bundle, C692300Qyv c692300Qyv) {
        String str;
        boolean zLJIIJJI;
        ?? EmptyList;
        ?? EmptyList2;
        DuetSwitchMainContext duetSwitchMainContext;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        List<String> customTag;
        ISolidRecordPageFactoryFlavorService iSolidRecordPageFactoryFlavorServiceLIZIZ;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature;
        FeatureCameraMusic music;
        EnableMode enable;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "SolidRecordPageFactory", "createLazy start");
        AttachOption attachOptionLJ = LJ(c692300Qyv);
        if (RecordGestureOptimizeExperiment.LIZ(shortVideoContext)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register component ");
            sb.append(RecordToolsGestureOptiLogicComponent.class.getName());
            sb.append(" api ");
            sb.append(C0R03.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb));
            str = null;
            builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, C0R03.class, RecordToolsGestureOptiLogicComponent.class, new ALambdaS94S0400000_16(new C0GW1(), builder, parentScene, shortVideoContext, 16));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register component ");
            sb2.append(C0RCA.class.getName());
            sb2.append(" api ");
            sb2.append(C0R03.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            str = null;
            builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, C0R03.class, C0RCA.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 141));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("register component ");
        sb3.append(C681310QhC.class.getName());
        sb3.append(" api ");
        sb3.append(InterfaceC681350QhG.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
        builder.LIZ.LIZ(str, attachOptionLJ, c692300Qyv, InterfaceC681350QhG.class, C681310QhC.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 142));
        if (C0RE4.LJIILJJIL(shortVideoContext, true)) {
            AbstractC1386510m4k abstractC1386510m4k = builder.LIZ;
            FeatureDSLComponentBuilder featureDSLComponentBuilder = new FeatureDSLComponentBuilder(abstractC1386510m4k, "beauty", abstractC1386510m4k.LJ().LIZIZ);
            featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOptionLJ, c692300Qyv, InterfaceC688860QtN.class, C688840QtL.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder, 158));
            featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOptionLJ, c692300Qyv, InterfaceC690840QwZ.class, CKRecordBeautyComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder, shortVideoContext, 152));
            featureDSLComponentBuilder.getAlsLogicContainer().LIZ(featureDSLComponentBuilder.getFeatureName(), attachOptionLJ, c692300Qyv, InterfaceC686500QpZ.class, CKRecordBeautyPanelComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder, parentScene, 153));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("register component ");
        sb4.append(RecordExitComponent.class.getName());
        sb4.append(" api ");
        sb4.append(InterfaceC683350QkU.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb4));
        builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, InterfaceC683350QkU.class, RecordExitComponent.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 143));
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig2 = creation.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature = pageCamera2.getFeature()) != null && (music = feature.getMusic()) != null && (enable = music.getEnable()) != null) {
            zLJIIJJI = C0RE4.LJIIJJI(enable, true);
        } else {
            zLJIIJJI = !C0RE4.LIZ(shortVideoContext.U6);
        }
        if (zLJIIJJI) {
            AbstractC1386510m4k abstractC1386510m4k2 = builder.LIZ;
            FeatureDSLComponentBuilder featureDSLComponentBuilder2 = new FeatureDSLComponentBuilder(abstractC1386510m4k2, "music", abstractC1386510m4k2.LJ().LIZIZ);
            featureDSLComponentBuilder2.getAlsLogicContainer().LIZ(featureDSLComponentBuilder2.getFeatureName(), attachOptionLJ, c692300Qyv, InterfaceC685810QoS.class, RecordMusicRootComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder2, 159));
            featureDSLComponentBuilder2.getAlsLogicContainer().LIZ(featureDSLComponentBuilder2.getFeatureName(), attachOptionLJ, c692300Qyv, C0RGR.class, StoryBaseRecordChooseMusicComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder2, parentScene, 154));
            featureDSLComponentBuilder2.getAlsLogicContainer().LIZ(featureDSLComponentBuilder2.getFeatureName(), attachOptionLJ, c692300Qyv, InterfaceC686520Qpb.class, RecommendMusicComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder2, BalanceExecutionNormalLow.ID));
            featureDSLComponentBuilder2.getAlsLogicContainer().LIZ(featureDSLComponentBuilder2.getFeatureName(), attachOptionLJ, c692300Qyv, InterfaceC683460Qkf.class, RecordMusicPanelComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder2, parentScene, 155));
        }
        if (C0RE4.LJJIII(shortVideoContext)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("register component ");
            sb5.append(RecordSpeedComponent.class.getName());
            sb5.append(" api ");
            sb5.append(InterfaceC685240QnX.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb5));
            builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, InterfaceC685240QnX.class, RecordSpeedComponent.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 146));
        }
        if (C0RE4.LJIJJ(shortVideoContext, true)) {
            AbstractC1386510m4k abstractC1386510m4k3 = builder.LIZ;
            FeatureDSLComponentBuilder featureDSLComponentBuilder3 = new FeatureDSLComponentBuilder(abstractC1386510m4k3, "sticker", abstractC1386510m4k3.LJ().LIZIZ);
            AttachOption attachOptionLIZ = C689820Quv.LIZ(shortVideoContext, attachOptionLJ);
            AttachOption attachOption = AttachOption.IMMEDIATE;
            if (attachOptionLIZ != attachOption || c692300Qyv == null) {
                attachOptionLIZ = attachOptionLJ;
            }
            featureDSLComponentBuilder3.getAlsLogicContainer().LIZ(featureDSLComponentBuilder3.getFeatureName(), attachOptionLIZ, c692300Qyv, InterfaceC688630Qt0.class, StickerRootComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder3, 161));
            featureDSLComponentBuilder3.getAlsLogicContainer().LIZ(featureDSLComponentBuilder3.getFeatureName(), attachOptionLIZ, c692300Qyv, RecordStickerPanelViewModel.class, AwemeStickerPanelUiComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder3, parentScene, 156));
            featureDSLComponentBuilder3.getAlsLogicContainer().LIZ(featureDSLComponentBuilder3.getFeatureName(), attachOptionLIZ, c692300Qyv, InterfaceC686410QpQ.class, SlowMotionStickerGuideComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder3, parentScene, 157));
            featureDSLComponentBuilder3.getAlsLogicContainer().LIZ(featureDSLComponentBuilder3.getFeatureName(), attachOptionLIZ, c692300Qyv, InterfaceC683220QkH.class, StickerSupportLogicComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder3, 162));
            boolean zLJIJJLI = C0RE4.LJIJJLI(shortVideoContext);
            if (EnableRecordSlideComponentRefactor.LIZ()) {
                if (zLJIJJLI) {
                    featureDSLComponentBuilder3.getAlsLogicContainer().LIZ(featureDSLComponentBuilder3.getFeatureName(), attachOptionLIZ, c692300Qyv, InterfaceC706950RhS.class, RecordSlideLogicComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder3, 163));
                    featureDSLComponentBuilder3.getAlsLogicContainer().LIZ(featureDSLComponentBuilder3.getFeatureName(), attachOptionLIZ, c692300Qyv, C0RHN.class, RecordSlideEffectComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder3, parentScene, 158));
                }
            } else if (zLJIJJLI) {
                featureDSLComponentBuilder3.getAlsLogicContainer().LIZ(featureDSLComponentBuilder3.getFeatureName(), attachOptionLIZ, c692300Qyv, C0RHM.class, SlideSlipBottomStickerComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder3, parentScene, 159));
            }
            if (!zLJIJJLI) {
                featureDSLComponentBuilder3.getAlsLogicContainer().LIZ(featureDSLComponentBuilder3.getFeatureName(), attachOption, null, InterfaceC675710QVq.class, StickerViewIndependentOfSlideSlipComponent.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder3, parentScene, BalanceExecutionNormalLow.ID));
            }
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("register component ");
        sb6.append(RecordHandsFreeComponent.class.getName());
        sb6.append(" api ");
        sb6.append(C0R04.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb6));
        builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, C0R04.class, RecordHandsFreeComponent.class, new ALambdaS94S0400000_16(new C0GW1(), builder, parentScene, shortVideoContext, 17));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("register component ");
        sb7.append(C684780Qmn.class.getName());
        sb7.append(" api ");
        sb7.append(InterfaceC684790Qmo.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb7));
        builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, InterfaceC684790Qmo.class, C684780Qmn.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 144));
        AbstractC1386510m4k abstractC1386510m4k4 = builder.LIZ;
        FeatureDSLComponentBuilder featureDSLComponentBuilder4 = new FeatureDSLComponentBuilder(abstractC1386510m4k4, "filter", abstractC1386510m4k4.LJ().LIZIZ);
        String strLJJJLIIL = C701330RWe.LJJJLIIL(shortVideoContext);
        if (strLJJJLIIL == null) {
            strLJJJLIIL = "";
        }
        C684930Qn2 c684930Qn2LJ = C2252381Cz3.LIZIZ.LIZIZ().LJ();
        String simpleName = FilterRootComponent.class.getSimpleName();
        List<String> listLIZJ = c684930Qn2LJ.LIZJ();
        if (listLIZJ == null) {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            EmptyList = new ArrayList();
            for (Object obj : listLIZJ) {
                if (obj != null) {
                    EmptyList.add(obj);
                }
            }
        }
        List<String> listLIZ = c684930Qn2LJ.LIZ();
        if (listLIZ == null) {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        } else {
            EmptyList2 = new ArrayList();
            for (Object obj2 : listLIZ) {
                if (obj2 != null) {
                    EmptyList2.add(obj2);
                }
            }
        }
        if (c684930Qn2LJ.LIZIZ() && ((EmptyList.isEmpty() || EmptyList.contains(strLJJJLIIL)) && (EmptyList2.isEmpty() || !EmptyList2.contains(simpleName)))) {
            featureDSLComponentBuilder4.getAlsLogicContainer().LIZ(featureDSLComponentBuilder4.getFeatureName(), LJ(c692300Qyv), c692300Qyv, InterfaceC686840Qq7.class, FilterRootComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder4, 164));
        } else {
            featureDSLComponentBuilder4.getAlsLogicContainer().LIZ(featureDSLComponentBuilder4.getFeatureName(), AttachOption.IMMEDIATE, null, InterfaceC686840Qq7.class, FilterRootComponent.class, new ALambdaS489S0200000_16(new C0GW1(), featureDSLComponentBuilder4, 165));
        }
        if (C0RE4.LJIL(shortVideoContext)) {
            featureDSLComponentBuilder4.getAlsLogicContainer().LIZ(featureDSLComponentBuilder4.getFeatureName(), attachOptionLJ, c692300Qyv, FilterPanelViewModel.class, C1368900lcL.class, new ALambdaS94S0400000_16(new C0GW1(), featureDSLComponentBuilder4, parentScene, shortVideoContext, 18));
        }
        if (C0RE4.LJJ(shortVideoContext)) {
            featureDSLComponentBuilder4.getAlsLogicContainer().LIZ(featureDSLComponentBuilder4.getFeatureName(), attachOptionLJ, c692300Qyv, InterfaceC687790Qre.class, FilterSwipeLogicComponent.class, new ALambdaS94S0400000_16(new C0GW1(), featureDSLComponentBuilder4, parentScene, shortVideoContext, 19));
        }
        if (((Boolean) RecordPageSelectFilterPromptBugfix.LIZ.getValue()).booleanValue() && !C0RE4.LJJ(shortVideoContext)) {
            featureDSLComponentBuilder4.getAlsLogicContainer().LIZ(featureDSLComponentBuilder4.getFeatureName(), attachOptionLJ, c692300Qyv, InterfaceC686260QpB.class, C689110Qtm.class, new ALambdaS239S0300000_16(new C0GW1(), featureDSLComponentBuilder4, parentScene, 161));
        }
        if (C0L8U.LIZ()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISolidRecordPageFactoryFlavorService.class, false);
            if (serviceFromMap != null) {
                iSolidRecordPageFactoryFlavorServiceLIZIZ = (ISolidRecordPageFactoryFlavorService) serviceFromMap;
            } else {
                iSolidRecordPageFactoryFlavorServiceLIZIZ = DefaultRecordPageFactoryFlavorService.LIZIZ();
            }
            iSolidRecordPageFactoryFlavorServiceLIZIZ.LIZ();
        }
        if (C0RE4.LJIIZILJ(shortVideoContext)) {
            C2269431DlS.LIZ("register component " + CountDownComponent.class.getName() + " api " + InterfaceC692690QzY.class.getName());
            builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, InterfaceC692690QzY.class, CountDownComponent.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        }
        if (C0RE4.LJIILIIL(shortVideoContext)) {
            C2269431DlS.LIZ("register component " + C681990QiI.class.getName() + " api " + InterfaceC681950QiE.class.getName());
            builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, InterfaceC681950QiE.class, C681990QiI.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 148));
        }
        C2269431DlS.LIZ("register component " + EarBackLogicComponent.class.getName() + " api " + InterfaceC685190QnS.class.getName());
        builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, InterfaceC685190QnS.class, EarBackLogicComponent.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 156));
        C2269431DlS.LIZ("register component " + C682340Qir.class.getName() + " api " + C0GU8.class.getName());
        builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, C0GU8.class, C682340Qir.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 145));
        C2269431DlS.LIZ("register component " + C0RBW.class.getName() + " api " + C0RBX.class.getName());
        builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, C0RBX.class, C0RBW.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 139));
        C2269431DlS.LIZ("register component " + C418830GNq.class.getName() + " api " + C0GYT.class.getName());
        builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, C0GYT.class, C418830GNq.class, new ALambdaS232S0300000_9(new C0GW1(), builder, parentScene, 22));
        C2269431DlS.LIZ("register component " + C1385580m3F.class.getName() + " api " + InterfaceC686460QpV.class.getName());
        builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, InterfaceC686460QpV.class, C1385580m3F.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 140));
        if (StickerArbiterKt.LIZIZ(shortVideoContext)) {
            C2269431DlS.LIZ("register component " + RecordOnStickerPanelComponent.class.getName() + " api " + InterfaceC688390Qsc.class.getName());
            builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, InterfaceC688390Qsc.class, RecordOnStickerPanelComponent.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 149));
        }
        Creation creation2 = shortVideoContext.U6;
        if (creation2 != null && (featureConfig = creation2.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (customTag = pageCamera.getCustomTag()) != null) {
            List list = (List) this.LIZIZ.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list) {
                if (customTag.contains(((C0QPB) obj3).getTag())) {
                    arrayList.add(obj3);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C0QPB) it.next()).LIZ(attachOptionLJ, c692300Qyv, builder, parentScene, shortVideoContext);
                attachOptionLJ = attachOptionLJ;
            }
        }
        if (RecordTemplateVideoPreviewEnable.LIZ() && shortVideoContext.h7 != null && !shortVideoContext.b.k && !shortVideoContext.LJLLLL() && ((duetSwitchMainContext = shortVideoContext.p4) == null || !duetSwitchMainContext.a)) {
            Context contextRequireApplicationContext = parentScene.requireApplicationContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireApplicationContext, "requireApplicationContext(...)");
            if (NetworkUtils.isNetworkAvailable(contextRequireApplicationContext) && C695660RAj.LIZIZ(shortVideoContext)) {
                C2269431DlS.LIZ("register component " + RecordFollowingShootComponent.class.getName() + " api " + InterfaceTextureViewSurfaceTextureListenerC695690RAm.class.getName());
                builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, InterfaceTextureViewSurfaceTextureListenerC695690RAm.class, RecordFollowingShootComponent.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 150));
            }
        }
        if (C0RE4.LJJIFFI(shortVideoContext)) {
            C2269431DlS.LIZ("register component " + AwemeLivePhotoComponent.class.getName() + " api " + InterfaceC688730QtA.class.getName());
            builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, InterfaceC688730QtA.class, AwemeLivePhotoComponent.class, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 151));
        }
        if (RecordCameraFlowRefactor.LIZJ()) {
            C2269431DlS.LIZ("register component " + AwemeRecordFlowControlComponent.class.getName() + " api " + InterfaceC690800QwV.class.getName());
            builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, InterfaceC690800QwV.class, AwemeRecordFlowControlComponent.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 157));
        }
        C2269431DlS.LIZ("register component " + C0QPF.class.getName() + " api " + InterfaceC683370QkW.class.getName());
        builder.LIZ.LIZ(null, attachOptionLJ, c692300Qyv, InterfaceC683370QkW.class, C0QPF.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 155));
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "SolidRecordPageFactory", "createLazy done");
    }

    public final AttachOption LJ(C692300Qyv c692300Qyv) {
        if (SupportRecordComponentsLoadOnDemand.LIZ() && c692300Qyv != null) {
            return AttachOption.LAZY;
        }
        return AttachOption.IMMEDIATE;
    }

    @Override // X.InterfaceC689670Qug
    public final void LIZ(C2274301DtJ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.LIZIZ = true;
        config.LIZ = SupportRecordComponentsLoadOnDemand.LIZ();
        config.LIZJ = Boolean.FALSE.booleanValue();
    }

    @Override // X.InterfaceC689670Qug
    public final void LIZLLL(C716760RxH builder, final C689640Qud parentScene, final ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullExpressionValue(builder.LIZLLL(C0S0P.class, null, new AbstractC716790RxK<C0S0P>() { // from class: X.0Qpk
            @Override // X.AbstractC716790RxK
            public final C0S0P LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return C697650RIa.LIZ(SceneExtensionsKt.LJ(parentScene));
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(builder.LIZLLL(IRecordingOperationPanel.class, null, new AbstractC716790RxK<IRecordingOperationPanel>() { // from class: X.0Qpo
            @Override // X.AbstractC716790RxK
            public final IRecordingOperationPanel LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return new RecordingOperationPanel(container, parentScene);
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(builder.LIZLLL(C1826370xWC.class, null, new AbstractC716790RxK<C1826370xWC>() { // from class: X.0Qpm
            @Override // X.AbstractC716790RxK
            public final C1826370xWC LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return StickerArbiterKt.LIZ((FragmentActivity) container.LJII(null, FragmentActivity.class), (InterfaceC687550QrG) container.LJII(null, InterfaceC687550QrG.class), container, shortVideoContext);
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(builder.LIZLLL(InterfaceC1825450xUi.class, null, new AbstractC716790RxK<InterfaceC1825450xUi>() { // from class: X.0RGz
            @Override // X.AbstractC716790RxK
            public final InterfaceC1825450xUi LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                LifecycleOwner lifecycleOwner = (LifecycleOwner) container.LJII(null, LifecycleOwner.class);
                InterfaceC700130RRo interfaceC700130RRoB = ((IStickerModule) container.LJII(null, C0RHL.class)).B();
                InterfaceC691960QyN interfaceC691960QyNZ = ((IStickerModule) container.LJII(null, C0RHL.class)).z();
                Object objLJII = container.LJII(null, C0GDR.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                return new SearchStickerViewModel(lifecycleOwner, interfaceC700130RRoB, interfaceC691960QyNZ, new C1370200leR((C0GDR) objLJII), ((InterfaceC697230RGk) container.LJII(null, C0RHL.class)).Kf(), true, false, null);
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(builder.LIZLLL(InterfaceC700250RSa.class, null, new AbstractC716790RxK<InterfaceC700250RSa>() { // from class: X.0Qq2
            @Override // X.AbstractC716790RxK
            public final InterfaceC700250RSa LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return new C0RGU((LifecycleOwner) container.LJII(null, LifecycleOwner.class), ((IStickerModule) container.LJII(null, C0RHL.class)).B(), (C689270Qu2) this.LIZIZ.LIZ.getValue());
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(builder.LIZLLL(InterfaceC1825350xUY.class, null, new AbstractC716790RxK<InterfaceC1825350xUY<C1369710lde, Fragment>>() { // from class: X.0RHC
            @Override // X.AbstractC716790RxK
            public final InterfaceC1825350xUY<C1369710lde, Fragment> LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("container singleton: ");
                sb.append(container);
                log.d("xmq12333", StringBuilderCache.release(sb));
                C0RHG c0rhg = new C0RHG(AFLambdaS371S0000000_16.get$arr$(149));
                c0rhg.LIZ("sticker_category:favorite", new C1823360xRL((LifecycleOwner) container.LJII(null, LifecycleOwner.class), (InterfaceC288860BDt) container.LJII(null, InterfaceC288860BDt.class), ((IStickerModule) container.LJII(null, C0RHL.class)).B(), (C0G7D) container.LJIILIIL(null, C0G7D.class), (C0R3E) container.LJII(null, C0R3E.class)));
                FragmentActivity fragmentActivity = (FragmentActivity) container.LJII(null, FragmentActivity.class);
                LifecycleOwner lifecycleOwnerLJIIIIZZ = C0R66.LJIIIIZZ(container, (ComponentActivity) container.LJII(null, FragmentActivity.class));
                InterfaceC1825450xUi interfaceC1825450xUi = (InterfaceC1825450xUi) container.LJII(null, InterfaceC1825450xUi.class);
                SolidRecordPageFactory solidRecordPageFactory = this.LIZIZ;
                solidRecordPageFactory.getClass();
                c0rhg.LIZ("sticker_category:search", new SearchStickerCategoryTabView(fragmentActivity, lifecycleOwnerLJIIIIZZ, interfaceC1825450xUi, new C0RSW(((IStickerModule) container.LJII(null, C0RHL.class)).B(), ((IStickerModule) container.LJII(null, C0RHL.class)).z(), (IStickerMob) container.LJII(null, IStickerMob.class), (C689270Qu2) solidRecordPageFactory.LIZ.getValue(), new C1370200leR((C0GDR) container.LJII(null, C0GDR.class)), ((C1826370xWC) container.LJII(null, C1826370xWC.class)).LJIIL), (C1826370xWC) container.LJII(null, C1826370xWC.class), new ALambdaS847S0100000_16(container, 411)));
                return c0rhg;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
    }
}
