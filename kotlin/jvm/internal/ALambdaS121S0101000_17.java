package kotlin.jvm.internal;

import X.C0RJL;
import X.C0S11;
import X.C0S1O;
import X.C0SGV;
import X.C0SHL;
import X.C0SMR;
import X.C1EHE;
import X.C711530Roq;
import X.C712030Rpe;
import X.C712410RqG;
import X.C713820RsX;
import X.C714060Rsv;
import X.C720990S9u;
import X.C721060SAb;
import X.C722850SGy;
import X.C722920SHf;
import X.C723400SJb;
import X.C723430SJe;
import X.C723440SJf;
import X.C739450Ssm;
import X.InterfaceC712530RqS;
import X.InterfaceC723080SHv;
import X.InterfaceC744940T3x;
import android.text.TextUtils;
import android.util.TypedValue;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerInfo;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.manager.VEImageBufferManager;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LaunchMemoriesListConfig;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleEditTypeLayout;
import com.ss.android.ugc.aweme.sticker.text.CoverEffectTextMob;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.TextStickerInputLayoutHelper;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper;
import com.ss.android.ugc.aweme.tools.infini.previewtabs.InfiniPreviewPageTabsComponent;
import com.ss.android.ugc.aweme.tools.infini.previewv2.PreviewType;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.cutmusic.EditMusicCutState;
import com.ss.android.ugc.gamora.editor.cutmusic.EditMusicCutViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.android.editor.components.base.model.SelectedMusicInfo;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.MemoriesBottomUIModule;
import dmt.av.video.editorfactory.VEVideoEditorLivePhotoImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes10.dex */
public class ALambdaS121S0101000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(C720990S9u c720990S9u, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c720990S9u;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(C723440SJf c723440SJf, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c723440SJf;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(InterfaceC744940T3x interfaceC744940T3x, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = interfaceC744940T3x;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(AdvancedEditorActivity advancedEditorActivity, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = advancedEditorActivity;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(StickerItemModel stickerItemModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = stickerItemModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS121S0101000_17(BaseNativeTextInputUIComponent baseNativeTextInputUIComponent, BaseNativeTextInputUIComponent<API_COMPONENT, ACTION> baseNativeTextInputUIComponent2, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseNativeTextInputUIComponent;
        this.i1 = baseNativeTextInputUIComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(VideoPublishEditModel videoPublishEditModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = videoPublishEditModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(EditSubtitleScene editSubtitleScene, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = editSubtitleScene;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(SubtitleEditTypeLayout subtitleEditTypeLayout, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = subtitleEditTypeLayout;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(VideoTextStickerInputLayoutHelper videoTextStickerInputLayoutHelper, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = videoTextStickerInputLayoutHelper;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(InfiniPreviewPageTabsComponent infiniPreviewPageTabsComponent, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = infiniPreviewPageTabsComponent;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(HashTagSticker hashTagSticker, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = hashTagSticker;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(VEVideoEditorLivePhotoImpl vEVideoEditorLivePhotoImpl, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = vEVideoEditorLivePhotoImpl;
        this.i1 = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        LaunchMemoriesListConfig memoriesListConfig = (LaunchMemoriesListConfig) obj;
        Intrinsics.checkNotNullParameter(memoriesListConfig, "$this$memoriesListConfig");
        memoriesListConfig.setInitialIndex(aLambdaS121S0101000_17.i1);
        memoriesListConfig.setPlayerConfig(((MemoriesBottomUIModule) aLambdaS121S0101000_17.l0).LJIIZILJ().getLaunchConfig());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIILIIL = ((CoverEffectTextMob) aLambdaS121S0101000_17.l0).LJIILIIL();
        eventMapBuilderLJIILIIL.appendParam("text_style", aLambdaS121S0101000_17.i1);
        creativeMobEvent.appendParam(eventMapBuilderLJIILIIL.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = TextStickerInputLayoutHelper.LIZ((TextStickerInputLayoutHelper) aLambdaS121S0101000_17.l0);
        eventMapBuilderLIZ.appendParam(MiPushCommandMessage.KEY_RESULT_CODE, aLambdaS121S0101000_17.i1);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = TextStickerInputLayoutHelper.LIZ((TextStickerInputLayoutHelper) aLambdaS121S0101000_17.l0);
        eventMapBuilderLIZ.appendParam(MiPushCommandMessage.KEY_RESULT_CODE, aLambdaS121S0101000_17.i1);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoTextStickerInputLayoutHelper.LIZ((VideoTextStickerInputLayoutHelper) aLambdaS121S0101000_17.l0);
        eventMapBuilderLIZ.appendParam(MiPushCommandMessage.KEY_RESULT_CODE, aLambdaS121S0101000_17.i1);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoTextStickerInputLayoutHelper.LIZ((VideoTextStickerInputLayoutHelper) aLambdaS121S0101000_17.l0);
        eventMapBuilderLIZ.appendParam(MiPushCommandMessage.KEY_RESULT_CODE, aLambdaS121S0101000_17.i1);
        eventMapBuilderLIZ.builder();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        ((C723440SJf) aLambdaS121S0101000_17.l0).LLLLIL(aLambdaS121S0101000_17.i1, 2);
        ((C723440SJf) aLambdaS121S0101000_17.l0).g = aLambdaS121S0101000_17.i1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        C739450Ssm setState = (C739450Ssm) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C739450Ssm.LIZ(setState, (HashTagSticker) aLambdaS121S0101000_17.l0, Boolean.FALSE, null, null, aLambdaS121S0101000_17.i1, false, 44);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        ((C723430SJe) aLambdaS121S0101000_17.l0).LLLLIL(aLambdaS121S0101000_17.i1, 2);
        ((C723430SJe) aLambdaS121S0101000_17.l0).h = aLambdaS121S0101000_17.i1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        ((C723400SJb) aLambdaS121S0101000_17.l0).LLLLIL(aLambdaS121S0101000_17.i1, 2);
        ((C723400SJb) aLambdaS121S0101000_17.l0).n = aLambdaS121S0101000_17.i1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIILIIL = ((CoverEffectTextMob) aLambdaS121S0101000_17.l0).LJIILIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(Integer.toHexString(aLambdaS121S0101000_17.i1));
        eventMapBuilderLJIILIIL.appendParam("color", StringBuilderCache.release(sb));
        creativeMobEvent.appendParam(eventMapBuilderLJIILIIL.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = TextStickerInputLayoutHelper.LIZ((TextStickerInputLayoutHelper) aLambdaS121S0101000_17.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(Integer.toHexString(aLambdaS121S0101000_17.i1));
        eventMapBuilderLIZ.appendParam("color", StringBuilderCache.release(sb));
        eventMapBuilderLIZ.appendParam("is_subtitle", 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = TextStickerInputLayoutHelper.LIZ((TextStickerInputLayoutHelper) aLambdaS121S0101000_17.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(aLambdaS121S0101000_17.i1);
        eventMapBuilderLIZ.appendParam("text_style", StringBuilderCache.release(sb));
        eventMapBuilderLIZ.appendParam("is_subtitle", 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS121S0101000_17.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(Integer.toHexString(aLambdaS121S0101000_17.i1));
        eventMapBuilderLIZ.appendParam("color", StringBuilderCache.release(sb));
        eventMapBuilderLIZ.appendParam("is_subtitle", 1);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS121S0101000_17.l0);
        eventMapBuilderLIZ.appendParam("style", aLambdaS121S0101000_17.i1);
        eventMapBuilderLIZ.appendParam("is_subtitle", 1);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        if (!TextUtils.isEmpty(((StickerItemModel) aLambdaS121S0101000_17.l0).uuid)) {
            C0S11 c0s11LJII = editorPro.LJII();
            String uuid = ((StickerItemModel) aLambdaS121S0101000_17.l0).uuid;
            Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
            BaseStickerParams baseStickerParamsLJIJI = c0s11LJII.LJIJI(uuid);
            if (baseStickerParamsLJIJI != null) {
                int i = aLambdaS121S0101000_17.i1;
                baseStickerParamsLJIJI.LIZLLL = 0L;
                baseStickerParamsLJIJI.LJ = i;
                editorPro.LJII().LJIJJLI(baseStickerParamsLJIJI);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        EditMusicCutState setState = (EditMusicCutState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(C720990S9u.LIZ((C720990S9u) aLambdaS121S0101000_17.l0, aLambdaS121S0101000_17.i1, false, 247), setState.enterFromLyric, setState.enterFromShareMusic, setState.videoLength, setState.enterFromChooseMusicCut, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        EditMusicCutState it = (EditMusicCutState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((EditMusicCutViewModel) aLambdaS121S0101000_17.l0).setState(new ALambdaS32S0001000_17(aLambdaS121S0101000_17.i1, 17));
        C720990S9u musicWaveData = it.getMusicWaveData();
        if (musicWaveData != null) {
            ((EditMusicCutViewModel) aLambdaS121S0101000_17.l0).setState(new ALambdaS121S0101000_17(musicWaveData, aLambdaS121S0101000_17.i1, 25));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        editorPro.LIZIZ.LJIIIIZZ().J0(0L, ((EditSubtitleScene) aLambdaS121S0101000_17.l0).A * 1000);
        editorPro.LIZIZ.LJIIIIZZ().M0(aLambdaS121S0101000_17.i1 * 1000, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "graffiti");
        creativeMobEvent.appendParam("creation_id", ((InterfaceC744940T3x) aLambdaS121S0101000_17.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS121S0101000_17.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", ((InterfaceC744940T3x) aLambdaS121S0101000_17.l0).getContentType());
        creativeMobEvent.appendParam("content_source", ((InterfaceC744940T3x) aLambdaS121S0101000_17.l0).getContentSource());
        creativeMobEvent.appendParam("thickness_value", aLambdaS121S0101000_17.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        SubtitleEditTypeLayout subtitleEditTypeLayout = (SubtitleEditTypeLayout) aLambdaS121S0101000_17.l0;
        String str = subtitleEditTypeLayout.z;
        String str2 = subtitleEditTypeLayout.A;
        EventMapBuilder eventMapBuilderLIZ = C0RJL.LIZ(subtitleEditTypeLayout.D, str, str2, subtitleEditTypeLayout.B, subtitleEditTypeLayout.E, subtitleEditTypeLayout.F);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(Integer.toHexString(aLambdaS121S0101000_17.i1));
        eventMapBuilderLIZ.appendParam("color", StringBuilderCache.release(sb));
        eventMapBuilderLIZ.appendParam("is_subtitle", 1);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        SubtitleEditTypeLayout subtitleEditTypeLayout = (SubtitleEditTypeLayout) aLambdaS121S0101000_17.l0;
        String str = subtitleEditTypeLayout.z;
        String str2 = subtitleEditTypeLayout.A;
        EventMapBuilder eventMapBuilderLIZ = C0RJL.LIZ(subtitleEditTypeLayout.D, str, str2, subtitleEditTypeLayout.B, subtitleEditTypeLayout.E, subtitleEditTypeLayout.F);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(aLambdaS121S0101000_17.i1);
        eventMapBuilderLIZ.appendParam("text_style", StringBuilderCache.release(sb));
        eventMapBuilderLIZ.appendParam("is_subtitle", 1);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        C0S1O c0s1o;
        C713820RsX c713820RsX;
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        C0S11 c0s11LJII = editorPro.LJII();
        String uuid = ((StickerItemModel) aLambdaS121S0101000_17.l0).uuid;
        Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
        BaseStickerParams baseStickerParamsLJIJI = c0s11LJII.LJIJI(uuid);
        if (baseStickerParamsLJIJI != null) {
            if ((baseStickerParamsLJIJI instanceof C713820RsX) && (c713820RsX = (C713820RsX) baseStickerParamsLJIJI) != null) {
                c713820RsX.LJIIZILJ = Integer.valueOf(aLambdaS121S0101000_17.i1);
            }
            if ((baseStickerParamsLJIJI instanceof C0S1O) && (c0s1o = (C0S1O) baseStickerParamsLJIJI) != null) {
                c0s1o.LIZ(aLambdaS121S0101000_17.i1);
            }
            editorPro.LJII().LJIJJLI(baseStickerParamsLJIJI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        int i;
        InterfaceC744940T3x interfaceC744940T3x;
        EditMusicModel editMusicModelLJJIFFI;
        AVChooseMusicResult it = (AVChooseMusicResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic music = it.getMusic();
        if (music != null) {
            C722850SGy.LIZIZ(music);
        }
        SelectedMusicInfo selectedMusicInfoLIZ = C0SGV.LIZ(it);
        AVMusic music2 = it.getMusic();
        if (music2 != null) {
            i = music2.duration;
        } else {
            i = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        NLEEditorContext nLEEditorContext = ((AdvancedEditorActivity) aLambdaS121S0101000_17.l0).k;
        if (nLEEditorContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext = null;
        }
        InterfaceC723080SHv editor = nLEEditorContext.getEditor();
        String title = selectedMusicInfoLIZ.getTitle();
        String path = selectedMusicInfoLIZ.getPath();
        String musicId = selectedMusicInfoLIZ.getMusicId();
        NLEEditorContext nLEEditorContext2 = ((AdvancedEditorActivity) aLambdaS121S0101000_17.l0).k;
        if (nLEEditorContext2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext2 = null;
        }
        editor.LJJJLIIL(new C0SHL(title, path, musicId, C722920SHf.LJIIIIZZ(nLEEditorContext2) * 1000, 0L, 0L, false, it.getMusicStart() * 1000, (it.getMusicStart() + Math.min(aLambdaS121S0101000_17.i1, i)) * 1000, null, 2288), 0, CommitLevel.COMMIT);
        AdvancedEditMobHelperKt.LJIILLIIL(System.currentTimeMillis() - jCurrentTimeMillis);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("music_id = ");
        sb.append(selectedMusicInfoLIZ.getMusicId());
        AdvancedEditMobHelperKt.LJJIL(StringBuilderCache.release(sb));
        C0SMR c0smr = new C0SMR(ActionType.ADD_AUDIO.getNameId());
        NLEEditorContext nLEEditorContext3 = ((AdvancedEditorActivity) aLambdaS121S0101000_17.l0).k;
        if (nLEEditorContext3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext3 = null;
        }
        C722920SHf.LJIIIZ(nLEEditorContext3).LJ(GsonUtil.LIZIZ(c0smr));
        if (it.isFromCutMusic() && (interfaceC744940T3x = ((AdvancedEditorActivity) aLambdaS121S0101000_17.l0).l) != null && (editMusicModelLJJIFFI = interfaceC744940T3x.LJJIFFI()) != null) {
            editMusicModelLJJIFFI.setEditMusicFrom("edit_find_music");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        PreviewType previewType;
        String type;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C711530Roq mediaCount = ((InfiniPreviewPageTabsComponent) aLambdaS121S0101000_17.l0).getCreationData().getEditorData().getMediaCount();
        int i = mediaCount.LIZ;
        int i2 = mediaCount.LIZIZ;
        creativeMobEvent.appendParam("shoot_way", ((InfiniPreviewPageTabsComponent) aLambdaS121S0101000_17.l0).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((InfiniPreviewPageTabsComponent) aLambdaS121S0101000_17.l0).getCreationData().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniPreviewPageTabsComponent) aLambdaS121S0101000_17.l0).getCreationData()));
        creativeMobEvent.appendParam("content_source", ((InfiniPreviewPageTabsComponent) aLambdaS121S0101000_17.l0).getCreationData().getEditReportModel().getContentSource());
        int i3 = 1;
        if (i + i2 <= 1) {
            i3 = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i3);
        if (aLambdaS121S0101000_17.i1 == 0) {
            previewType = PreviewType.SINGLE;
            if (previewType == null) {
                type = null;
            }
            creativeMobEvent.appendParam("to_status", type);
            return Unit.INSTANCE;
        }
        previewType = PreviewType.DOUBLE;
        type = previewType.getType();
        creativeMobEvent.appendParam("to_status", type);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        Integer numValueOf;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        LivePhotoDraftModel livePhotoDraftModel = ((VEVideoEditorLivePhotoImpl) aLambdaS121S0101000_17.l0).LJJIJIIJI;
        Intrinsics.checkNotNull(livePhotoDraftModel);
        livePhotoDraftModel.setMode(aLambdaS121S0101000_17.i1);
        MusicBgmParams musicBgmParamsLJJLI = editorPro.LJFF().LJJLI();
        NLETimeSpaceNode nLETimeSpaceNode = null;
        if (musicBgmParamsLJJLI != null) {
            numValueOf = Integer.valueOf(Math.min(C721060SAb.LIZIZ(musicBgmParamsLJJLI.LIZIZ, null), ((VEVideoEditorLivePhotoImpl) aLambdaS121S0101000_17.l0).LJJIL));
        } else {
            numValueOf = null;
        }
        VEVideoEditorLivePhotoImpl vEVideoEditorLivePhotoImpl = (VEVideoEditorLivePhotoImpl) aLambdaS121S0101000_17.l0;
        LivePhotoDraftModel livePhotoDraftModel2 = vEVideoEditorLivePhotoImpl.LJJIJIIJI;
        Intrinsics.checkNotNull(livePhotoDraftModel2);
        NLETrack nLETrackLJJJJ = vEVideoEditorLivePhotoImpl.LJJJJ(livePhotoDraftModel2, numValueOf);
        NLETrack nLETrackLJJJJZ = editorPro.LIZ.LJIIIZ().LJJJJZ();
        if (nLETrackLJJJJZ != null && (arrayListLJJLIIJ = nLETrackLJJJJZ.LJJLIIJ()) != null) {
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                NLETrackSlot next = it.next();
                NLETrackSlot nLETrackSlot = next;
                Intrinsics.checkNotNull(nLETrackSlot);
                Boolean boolLJIILJJIL = C712030Rpe.LJIILJJIL(nLETrackSlot);
                if (boolLJIILJJIL != null && boolLJIILJJIL.booleanValue()) {
                    nLETimeSpaceNode = next;
                    break;
                }
            }
            nLETimeSpaceNode = nLETimeSpaceNode;
        }
        editorPro.LIZ.LJIIIZ().LJJLIIIJLLLLLLLZ(editorPro.LIZ.LJIIIZ().LJJJLL());
        editorPro.LIZ.LJIIIZ().LJJJI(nLETrackLJJJJ);
        if (nLETimeSpaceNode != null) {
            InterfaceC712530RqS interfaceC712530RqSLIZJ = editorPro.LIZJ();
            C714060Rsv c714060Rsv = new C714060Rsv();
            c714060Rsv.LIZJ = Float.valueOf(nLETimeSpaceNode.LJIIJ());
            c714060Rsv.LIZLLL = Float.valueOf(nLETimeSpaceNode.LJIIL());
            c714060Rsv.LJ = Float.valueOf(nLETimeSpaceNode.LJIILIIL());
            c714060Rsv.LJFF = Float.valueOf(360 - nLETimeSpaceNode.LJIIIZ());
            interfaceC712530RqSLIZJ.LJJII(c714060Rsv);
        } else {
            editorPro.LIZ.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if ((setState.LJJ - aLambdaS121S0101000_17.i1) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) == 0) {
            i = 0;
        } else {
            i = setState.LJJ - aLambdaS121S0101000_17.i1;
        }
        int iMax = Math.max(i, 0);
        if (!((BaseNativeTextInputUIComponent) aLambdaS121S0101000_17.l0).g) {
            i2 = iMax;
        } else {
            i2 = setState.LJJ;
        }
        if (iMax > 0) {
            z = setState.LJIJJLI;
            z2 = setState.LJJI;
            z3 = setState.LJJIJIL;
            z4 = setState.LJJIJL;
        } else {
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, z, i2, z2, null, 0.0f, null, 0, null, 0, 0, false, z3, z4, 0, 0, null, null, null, null, null, null, null, null, null, null, -27262977, 131047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int iMax = setState.LJJ;
        int i = aLambdaS121S0101000_17.i1 + iMax;
        if (!((BaseNativeTextInputUIComponent) aLambdaS121S0101000_17.l0).g) {
            iMax = Math.max(i, 0);
        }
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, iMax, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, new UIEvent(Integer.valueOf(aLambdaS121S0101000_17.i1)), -8388609, 65535);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        int iRoundToInt;
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = setState.LJJ;
        if (i != 0 && !((BaseNativeTextInputUIComponent) aLambdaS121S0101000_17.l0).h) {
            iRoundToInt = i + aLambdaS121S0101000_17.i1;
        } else {
            ((BaseNativeTextInputUIComponent) aLambdaS121S0101000_17.l0).h = false;
            iRoundToInt = aLambdaS121S0101000_17.i1 - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (((BaseNativeTextInputUIComponent) aLambdaS121S0101000_17.l0).g) {
            iRoundToInt = setState.LJJ;
        }
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, true, iRoundToInt, true, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, new UIEvent(Integer.valueOf(aLambdaS121S0101000_17.i1)), -27262977, 65535);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS121S0101000_17 aLambdaS121S0101000_17, Object obj) {
        int i;
        int i2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", ((VideoPublishEditModel) aLambdaS121S0101000_17.l0).getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS121S0101000_17.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("picture_cnt", aLambdaS121S0101000_17.i1);
        MobUtilsKt.LJJIJIL(creativeMobEvent, ((VideoPublishEditModel) aLambdaS121S0101000_17.l0).getCreation());
        List<ImageEditBean> imageAlbumItems = ((VideoPublishEditModel) aLambdaS121S0101000_17.l0).getImageAlbumData().getImageAlbumItems();
        ((VideoPublishEditModel) aLambdaS121S0101000_17.l0).getBeautyModel().getUseBeauty();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (ImageEditBean imageEditBean : imageAlbumItems) {
            ImageStickerInfo stickerInfo = imageEditBean.getStickerInfo();
            Intrinsics.checkNotNullParameter(stickerInfo, "<this>");
            Iterator<ImageStickerItemModel> it = stickerInfo.getStickers().iterator();
            int i7 = 0;
            while (true) {
                i = 1;
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().getType() != 2) {
                    i = 0;
                }
                i7 += i;
            }
            i3 += i7;
            ImageStickerInfo stickerInfo2 = imageEditBean.getStickerInfo();
            Intrinsics.checkNotNullParameter(stickerInfo2, "<this>");
            Iterator<ImageStickerItemModel> it2 = stickerInfo2.getStickers().iterator();
            int i8 = 0;
            while (it2.hasNext()) {
                if (it2.next().getType() == 0) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                i8 += i2;
            }
            i4 += i8;
            if (imageEditBean.getFilterInfo().getFilterId().length() <= 0) {
                i = 0;
            }
            i5 |= i;
            i6 |= imageEditBean.getHdrInfo().getEnableHDRNet() ? 1 : 0;
        }
        creativeMobEvent.appendParam("pic_text_cnt", i3);
        creativeMobEvent.appendParam("pic_sticker_cnt", i4);
        VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
        creativeMobEvent.appendParam("is_pic_filtered", i5);
        creativeMobEvent.appendParam("is_pic_quality_enhanced", i6);
        if (VideoPublishEditModelExt.LJJJJJ((VideoPublishEditModel) aLambdaS121S0101000_17.l0)) {
            creativeMobEvent.appendParam("comment_enter_from", ((VideoPublishEditModel) aLambdaS121S0101000_17.l0).getEditReportModel().getCommentEnterFrom());
            creativeMobEvent.appendParam("comment_enter_method", ((VideoPublishEditModel) aLambdaS121S0101000_17.l0).getEditReportModel().getCommentEnterMethod());
        }
        MobUtilsKt.LJJJI((VideoPublishEditModel) aLambdaS121S0101000_17.l0, creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(int i, MemoriesBottomUIModule memoriesBottomUIModule, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = memoriesBottomUIModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS121S0101000_17(int i, int i2, BaseNativeTextInputUIComponent<API_COMPONENT, ACTION> baseNativeTextInputUIComponent) {
        super(1);
        this.$t = baseNativeTextInputUIComponent;
        this.i1 = i;
        this.l0 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(C723430SJe c723430SJe, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c723430SJe;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(TextStickerInputLayoutHelper textStickerInputLayoutHelper, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = textStickerInputLayoutHelper;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(C723400SJb c723400SJb, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c723400SJb;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(EditMusicCutViewModel editMusicCutViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = editMusicCutViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(CoverEffectTextMob coverEffectTextMob, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = coverEffectTextMob;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0101000_17(CreationData creationData, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = creationData;
        this.i1 = i;
    }
}
