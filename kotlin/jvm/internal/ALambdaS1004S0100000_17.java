package kotlin.jvm.internal;

import X.AbstractC722690SGi;
import X.AbstractC729910SdO;
import X.C0SDU;
import X.C0SID;
import X.C0SIF;
import X.C1776250wDM;
import X.C1DWL;
import X.C1G59;
import X.C676680QZj;
import X.C715290Ruu;
import X.C716170RwK;
import X.C722500SFp;
import X.C722550SFu;
import X.C724810SOm;
import X.C733590SjK;
import X.C733890Sjo;
import X.C737430SpW;
import X.InterfaceC717640Ryh;
import X.InterfaceC719760S5b;
import X.InterfaceC732900SiD;
import Y.AObjectS14S0310000_17;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniAudioPlayComponent;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniPublishMusicPreloadComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene;
import com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleViewComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleViewComponentV2;
import com.ss.android.ugc.gamora.editor.cover.title.RecTitleFragment;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl;
import com.ss.android.ugc.gamora.editor.v2.sticker.info.TextStickerEditorVEImpl;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.vesdk.VEImageCacheManager;
import com.ss.ugc.android.editor.core.listener.ActionType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* loaded from: classes10.dex */
public class ALambdaS1004S0100000_17 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1004S0100000_17(ImagesPublishFragment imagesPublishFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = imagesPublishFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1004S0100000_17(InfiniMusicPreloadComponent infiniMusicPreloadComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = infiniMusicPreloadComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1004S0100000_17(InfiniPublishMusicPreloadComponent infiniPublishMusicPreloadComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = infiniPublishMusicPreloadComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1004S0100000_17(InfiniQuickSaveComponent infiniQuickSaveComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = infiniQuickSaveComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1004S0100000_17(InfiniSubtitleViewComponent infiniSubtitleViewComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = infiniSubtitleViewComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1004S0100000_17(RecTitleFragment recTitleFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = recTitleFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1004S0100000_17(InfoStickerEditorVEImpl infoStickerEditorVEImpl, int i) {
        super(3);
        this.$t = i;
        this.l0 = infoStickerEditorVEImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            case 16:
                return invoke$16(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2, obj3);
            case 18:
                return invoke$18(this, obj, obj2, obj3);
            case 19:
                return invoke$19(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1004S0100000_17(InfiniSubtitleViewComponentV2 infiniSubtitleViewComponentV2, int i) {
        super(3);
        this.$t = i;
        this.l0 = infiniSubtitleViewComponentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1004S0100000_17(ImageEditingRootScene imageEditingRootScene, int i) {
        super(3);
        this.$t = i;
        this.l0 = imageEditingRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1004S0100000_17(TextStickerEditorVEImpl textStickerEditorVEImpl, int i) {
        super(3);
        this.$t = i;
        this.l0 = textStickerEditorVEImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1004S0100000_17(InfiniMusicPanelScene infiniMusicPanelScene, int i) {
        super(3);
        this.$t = i;
        this.l0 = infiniMusicPanelScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1004S0100000_17(InfiniSubtitleSceneV2 infiniSubtitleSceneV2, int i) {
        super(3);
        this.$t = i;
        this.l0 = infiniSubtitleSceneV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1004S0100000_17(InfiniSubtitleScene infiniSubtitleScene, int i) {
        super(3);
        this.$t = i;
        this.l0 = infiniSubtitleScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1004S0100000_17(InfiniAudioPlayComponent infiniAudioPlayComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = infiniAudioPlayComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1004S0100000_17(C733890Sjo c733890Sjo, int i) {
        super(3);
        this.$t = i;
        this.l0 = c733890Sjo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        Function0 nextAction = (Function0) obj3;
        Intrinsics.checkNotNullParameter(nextAction, "nextAction");
        ((ImageEditingRootScene) aLambdaS1004S0100000_17.l0).LLLL(nextAction, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        String stickerUuid = (String) obj2;
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        ((InfoStickerEditorVEImpl) aLambdaS1004S0100000_17.l0).LJIJJ().getEditor().LJJJJZI(stickerUuid, (String) obj3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        ImageEditingRootScene imageEditingRootScene = (ImageEditingRootScene) aLambdaS1004S0100000_17.l0;
        imageEditingRootScene.q = iIntValue;
        imageEditingRootScene.b1 = iIntValue2;
        imageEditingRootScene.g1 = iIntValue3;
        InterfaceC719760S5b interfaceC719760S5bLLLII = imageEditingRootScene.LLLII();
        if (interfaceC719760S5bLLLII != null) {
            interfaceC719760S5bLLLII.resume();
        }
        ((ImageEditingRootScene) aLambdaS1004S0100000_17.l0).G = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        TextTemplateStickerModel model = (TextTemplateStickerModel) obj2;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC732900SiD interfaceC732900SiDLJFF = ((C733890Sjo) aLambdaS1004S0100000_17.l0).LIZ.LJFF();
        interfaceC732900SiDLJFF.LJLJL(model.getUuid(), (String) obj3);
        if (!C724810SOm.LIZ() && !C733590SjK.LIZIZ(model)) {
            interfaceC732900SiDLJFF.LJIIIZ(null, null, ActionType.REMOVE_TEXT_TEMPLATE.getNameId());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        String stickerUuid = (String) obj2;
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfoStickerEditorVEImpl:getStickerRotate] index: ");
        sb.append(iIntValue);
        sb.append(", stickerUuid: ");
        sb.append(stickerUuid);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return Float.valueOf(((InfoStickerEditorVEImpl) aLambdaS1004S0100000_17.l0).LJIJJ().getEditor().LJJLL(stickerUuid, (String) obj3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        String stickerUuid = (String) obj2;
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfoStickerEditorVEImpl:getStickerScale] index: ");
        sb.append(iIntValue);
        sb.append(", stickerUuid: ");
        sb.append(stickerUuid);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return Float.valueOf(((InfoStickerEditorVEImpl) aLambdaS1004S0100000_17.l0).LJIJJ().getEditor().LIZIZ(stickerUuid, (String) obj3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        InterfaceC732900SiD editor;
        TextStickerV2 sticker = (TextStickerV2) obj;
        String stickerUuid = (String) obj2;
        String packUuid = (String) obj3;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        TextStickerEditorVEImpl textStickerEditorVEImpl = (TextStickerEditorVEImpl) aLambdaS1004S0100000_17.l0;
        IEditPageEventsDelegate iEditPageEventsDelegate = (IEditPageEventsDelegate) textStickerEditorVEImpl.b.getValue(textStickerEditorVEImpl, TextStickerEditorVEImpl.g[0]);
        if (iEditPageEventsDelegate != null && (editor = iEditPageEventsDelegate.getEditor()) != null) {
            editor.LJIIIIZZ(sticker.V, sticker.LJJIIZI(), stickerUuid, packUuid);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        AVMusic playMusic = (AVMusic) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        AbstractC722690SGi scenario = (AbstractC722690SGi) obj3;
        Intrinsics.checkNotNullParameter(playMusic, "playMusic");
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        ((InfiniMusicPreloadComponent) aLambdaS1004S0100000_17.l0).B.setValue(C722500SFp.LIZLLL(new C722550SFu(playMusic, zBooleanValue, scenario)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        String musicId = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        String tabName = (String) obj3;
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        ((InfiniMusicPanelScene) aLambdaS1004S0100000_17.l0).getUiActions().LJI.invoke(musicId, Boolean.valueOf(zBooleanValue), tabName);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        InfiniQuickSaveComponent infiniQuickSaveComponent = (InfiniQuickSaveComponent) aLambdaS1004S0100000_17.l0;
        infiniQuickSaveComponent.j = iIntValue;
        infiniQuickSaveComponent.k = true;
        infiniQuickSaveComponent.ik().rV("save_local_panel", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        InfiniQuickSaveComponent infiniQuickSaveComponent = (InfiniQuickSaveComponent) aLambdaS1004S0100000_17.l0;
        infiniQuickSaveComponent.j = iIntValue;
        infiniQuickSaveComponent.k = true;
        infiniQuickSaveComponent.ik().rV("save_local_panel", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        boolean z;
        AbstractC729910SdO abstractC729910SdO;
        INLEMainTrackEditorRuntime mainTrackEditor = (INLEMainTrackEditorRuntime) obj;
        long jLongValue = ((Number) obj2).longValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(mainTrackEditor, "mainTrackEditor");
        if (((InfiniAudioPlayComponent) aLambdaS1004S0100000_17.l0).getCreationData().fromDraft() && CreationReviewerExtKt.LLILLIZIL(((InfiniAudioPlayComponent) aLambdaS1004S0100000_17.l0).getCreationData())) {
            z = true;
        } else {
            z = false;
        }
        if (!CreationReviewerExtKt.LLLLLJLJLL(((InfiniAudioPlayComponent) aLambdaS1004S0100000_17.l0).getCreationData()) && ((InfiniAudioPlayComponent) aLambdaS1004S0100000_17.l0).u0() && !z) {
            if (zBooleanValue) {
                abstractC729910SdO = C0SID.LIZIZ;
            } else {
                abstractC729910SdO = C0SIF.LIZIZ;
            }
            mainTrackEditor.LLIIJLIL(jLongValue, abstractC729910SdO);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        String loadStatus = (String) obj;
        String stage = (String) obj3;
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        Intrinsics.checkNotNullParameter(stage, "stage");
        InfiniSubtitleMobKt.LIZLLL(((InfiniSubtitleViewComponentV2) aLambdaS1004S0100000_17.l0).u0().getLanguage(), loadStatus, (String) obj2, ((InfiniSubtitleViewComponentV2) aLambdaS1004S0100000_17.l0).getCreationData(), ((InterfaceC717640Ryh) ((InfiniSubtitleViewComponentV2) aLambdaS1004S0100000_17.l0).x.getValue()).duration(), stage, Integer.valueOf(((InfiniSubtitleViewComponentV2) aLambdaS1004S0100000_17.l0).u0().u0(((InfiniSubtitleViewComponentV2) aLambdaS1004S0100000_17.l0).u0().A0())), "clip_edit_page");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        AVMusic playMusic = (AVMusic) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        AbstractC722690SGi scenario = (AbstractC722690SGi) obj3;
        Intrinsics.checkNotNullParameter(playMusic, "playMusic");
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        if (EditorPerfOptSwitch.LIZ().getEditPreloadMusicOpt() && !((Boolean) ((InfiniMusicPreloadComponent) aLambdaS1004S0100000_17.l0).D0().HS().getValue()).booleanValue()) {
            InfiniMusicPreloadComponent infiniMusicPreloadComponent = (InfiniMusicPreloadComponent) aLambdaS1004S0100000_17.l0;
            infiniMusicPreloadComponent.D0().HS().observe(infiniMusicPreloadComponent, new AObjectS14S0310000_17((InfiniMusicPreloadComponent) aLambdaS1004S0100000_17.l0, playMusic, zBooleanValue, scenario, 0));
        } else {
            ((InfiniMusicPreloadComponent) aLambdaS1004S0100000_17.l0).P0(playMusic, zBooleanValue, scenario);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        AVMusic playMusic = (AVMusic) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        AbstractC722690SGi scenario = (AbstractC722690SGi) obj3;
        Intrinsics.checkNotNullParameter(playMusic, "playMusic");
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        Map<MusicRecommendControl.MusicSource, AVMusic> map = MusicRecommendControl.LIZ;
        MusicRecommendControl.LIZLLL(MusicRecommendControl.MusicSource.AI, playMusic, null);
        ((InfiniPublishMusicPreloadComponent) aLambdaS1004S0100000_17.l0).o.setValue(C722500SFp.LIZLLL(new C722550SFu(playMusic, zBooleanValue, scenario)));
        MusicServiceV2Impl.LIZJ().LJIJJ().LIZLLL(((InfiniPublishMusicPreloadComponent) aLambdaS1004S0100000_17.l0).s0().getMusicModel().getMusicSelectedFrom(), C1DWL.LIZIZ(playMusic));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        UtteranceWithWords word = (UtteranceWithWords) obj;
        ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(word, "word");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playRange(");
        sb.append(word.getStartTime());
        sb.append(", ");
        sb.append(word.getEndTime());
        sb.append(')');
        C1G59.LIZLLL(c1776250wDM, "SubtitleModule", StringBuilderCache.release(sb));
        InterfaceC717640Ryh interfaceC717640Ryh = ((InfiniSubtitleScene) aLambdaS1004S0100000_17.l0).a;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        interfaceC717640Ryh.LIZ(word.getStartTime() * 1000, word.getEndTime() * 1000);
        ((InfiniSubtitleScene) aLambdaS1004S0100000_17.l0).LLLJL();
        ((InfiniSubtitleScene) aLambdaS1004S0100000_17.l0).LLJJIJIIJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        String loadStatus = (String) obj;
        String stage = (String) obj3;
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        Intrinsics.checkNotNullParameter(stage, "stage");
        InfiniSubtitleMobKt.LIZLLL(((InfiniSubtitleViewComponent) aLambdaS1004S0100000_17.l0).s0().getLanguage(), loadStatus, (String) obj2, ((InfiniSubtitleViewComponent) aLambdaS1004S0100000_17.l0).getCreationData(), ((InterfaceC717640Ryh) ((InfiniSubtitleViewComponent) aLambdaS1004S0100000_17.l0).v.getValue()).duration(), stage, Integer.valueOf(((InfiniSubtitleViewComponent) aLambdaS1004S0100000_17.l0).s0().u0(((InfiniSubtitleViewComponent) aLambdaS1004S0100000_17.l0).s0().A0())), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        UtteranceWithWords word = (UtteranceWithWords) obj;
        UtteranceWithWords utteranceWithWords = (UtteranceWithWords) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(word, "word");
        InterfaceC717640Ryh interfaceC717640Ryh = ((InfiniSubtitleSceneV2) aLambdaS1004S0100000_17.l0).a;
        InterfaceC717640Ryh interfaceC717640Ryh2 = null;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        interfaceC717640Ryh.LIZ(word.getStartTime() * 1000, word.getEndTime() * 1000);
        InterfaceC717640Ryh interfaceC717640Ryh3 = ((InfiniSubtitleSceneV2) aLambdaS1004S0100000_17.l0).a;
        if (interfaceC717640Ryh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
        } else {
            interfaceC717640Ryh2 = interfaceC717640Ryh3;
        }
        C715290Ruu c715290RuuLIZLLL = C715290Ruu.LIZLLL(word.getStartTime() + 30);
        Intrinsics.checkNotNullExpressionValue(c715290RuuLIZLLL, "unskippableSeekTo(...)");
        interfaceC717640Ryh2.LIZIZ(c715290RuuLIZLLL);
        if (C716170RwK.LIZ()) {
            String stickerUUID = word.getStickerUUID();
            if ((stickerUUID == null || stickerUUID.length() == 0) && utteranceWithWords != null) {
                utteranceWithWords.setEndTime(word.getStartTime());
                ((InfiniSubtitleSceneV2) aLambdaS1004S0100000_17.l0).getUiActions().LJJJJLL.invoke(utteranceWithWords);
            }
            ((InfiniSubtitleSceneV2) aLambdaS1004S0100000_17.l0).getUiActions().LJJJJLL.invoke(word);
        }
        if (zBooleanValue) {
            ((InfiniSubtitleSceneV2) aLambdaS1004S0100000_17.l0).LLLJL();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1004S0100000_17 aLambdaS1004S0100000_17, Object obj, Object obj2, Object obj3) {
        ImagesPublishFragment imagesPublishFragment;
        View view;
        ?? EmptyList;
        List<ImageEditBean> imageAlbumItems;
        VideoPublishEditModel model = (VideoPublishEditModel) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(model, "model");
        VideoPublishEditModel videoPublishEditModelBV = ((ImagesPublishFragment) aLambdaS1004S0100000_17.l0).BV();
        ((ImagesPublishFragment) aLambdaS1004S0100000_17.l0).SV(model);
        String creationId = ((ImagesPublishFragment) aLambdaS1004S0100000_17.l0).BV().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        VEImageCacheManager vEImageCacheManagerLJIIIIZZ = C0SDU.LJIIIIZZ(creationId);
        if (vEImageCacheManagerLJIIIIZZ != null) {
            ImageAlbumData imageAlbumData = ((ImagesPublishFragment) aLambdaS1004S0100000_17.l0).BV().getImageAlbumData();
            if (imageAlbumData != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
                for (ImageEditBean imageEditBean : imageAlbumItems) {
                    String originFilePath = imageEditBean.getOriginalImageInfo().getOriginFilePath();
                    if (originFilePath == null) {
                        originFilePath = imageEditBean.getOriginalImageInfo().getOriginPath();
                    }
                    EmptyList.add(originFilePath);
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            vEImageCacheManagerLJIIIIZZ.LIZIZ(C0SDU.LJIIL(EmptyList));
        }
        int i = 0;
        if (zBooleanValue) {
            ImagesPublishFragment imagesPublishFragment2 = (ImagesPublishFragment) aLambdaS1004S0100000_17.l0;
            imagesPublishFragment2.I = true;
            String editPath = imagesPublishFragment2.BV().getImageAlbumData().getImageAlbumItems().get(0).getEditPath();
            List<ImageEditBean> imageAlbumItems2 = videoPublishEditModelBV.getImageAlbumData().getImageAlbumItems();
            ImagesPublishFragment imagesPublishFragment3 = (ImagesPublishFragment) aLambdaS1004S0100000_17.l0;
            for (Object obj4 : imageAlbumItems2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((ImageEditBean) obj4).getEditPath(), editPath)) {
                    imagesPublishFragment3.BV().setVideoCoverPath((String) CollectionsKt___CollectionsKt.getOrNull(imagesPublishFragment3.y1, i));
                }
                i = i2;
            }
            ImagesPublishFragment.XV((ImagesPublishFragment) aLambdaS1004S0100000_17.l0);
        } else {
            ((ImagesPublishFragment) aLambdaS1004S0100000_17.l0).I = false;
            if (C676680QZj.LIZ() && zBooleanValue2 && (view = (imagesPublishFragment = (ImagesPublishFragment) aLambdaS1004S0100000_17.l0).k) != null) {
                imagesPublishFragment.MV(view, true, imagesPublishFragment.BV());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS1004S0100000_17 r65, java.lang.Object r66, java.lang.Object r67, java.lang.Object r68) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1004S0100000_17.invoke$12(kotlin.jvm.internal.ALambdaS1004S0100000_17, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
