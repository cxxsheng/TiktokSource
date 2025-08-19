package kotlin.jvm.internal;

import X.C0R30;
import X.C0SGH;
import X.C0SGL;
import X.C0SOA;
import X.C0T2Q;
import X.C0T3S;
import X.C0U9W;
import X.C1EHE;
import X.C23659098s;
import X.C693630R2o;
import X.C693740R2z;
import X.C725070SPm;
import androidx.core.view.MotionEventCompat;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.ui_component.UI;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.text.EditTextStickerViewState;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerState;
import com.ss.android.ugc.aweme.sticker.text.StoryTextStickerViewState;
import com.ss.android.ugc.aweme.sticker.text2.edit.DTextStickerEditStateV2;
import com.ss.android.ugc.gamora.editor.cutvideo.EditCutVideoState;
import com.ss.android.ugc.gamora.editor.image.bean.ImageEditingRootState;
import com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerState;
import com.ss.android.ugc.gamora.editor.subtitle.EditSubtitleState;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerStateV2;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerEditState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS27S0010000_17 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0010000_17(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        ImageEditingRootState setState = (ImageEditingRootState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS27S0010000_17.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        StoryTextStickerViewState setState = (StoryTextStickerViewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS27S0010000_17.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        RecordFlashMobStickerState setState = (RecordFlashMobStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.enterEditPanel, setState.initJoinMode, new JediBooleanEvent(aLambdaS27S0010000_17.z0), setState.createFlashMobById);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("event_type", "click");
        creativeMobEvent.appendParam("enter_method", "gridview_more_button");
        creativeMobEvent.appendParam("close_status", aLambdaS27S0010000_17.z0 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        EditCutVideoState setState = (EditCutVideoState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.restoreMusicSync, new C693630R2o<>(Boolean.valueOf(aLambdaS27S0010000_17.z0)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        FlashMobStickerEditState setState = (FlashMobStickerEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.clickEntrance, setState.showDynamicTipsView, setState.cancelEditAutoRead, new JediBooleanEvent(aLambdaS27S0010000_17.z0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS27S0010000_17.z0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_reedit", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        DTextStickerEditStateV2 setState = (DTextStickerEditStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.enterEditPanel, setState.updateSticker, setState.enterTextMentionEditPanel, new JediBooleanEvent(aLambdaS27S0010000_17.z0), setState.exitEditPanel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        C725070SPm setState = (C725070SPm) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C725070SPm.LIZ(setState, null, null, null, aLambdaS27S0010000_17.z0, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        C0U9W setState = (C0U9W) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9W.LIZ(setState, 0, Boolean.valueOf(aLambdaS27S0010000_17.z0), null, null, null, null, null, 125);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        C0T2Q setState = (C0T2Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T2Q.LIZ(setState, null, null, null, null, null, null, null, null, null, null, null, new C693630R2o(Boolean.valueOf(aLambdaS27S0010000_17.z0)), new C693630R2o(Boolean.valueOf(aLambdaS27S0010000_17.z0)), 2047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T3S.LIZ(setState, null, new C693630R2o(Boolean.valueOf(aLambdaS27S0010000_17.z0)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108861);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T3S.LIZ(setState, null, null, null, null, null, null, null, Boolean.valueOf(aLambdaS27S0010000_17.z0), null, null, null, null, null, null, null, null, null, null, null, null, null, 67108607);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T3S.LIZ(setState, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new C693630R2o(Boolean.valueOf(aLambdaS27S0010000_17.z0)), null, null, null, null, null, 66846719);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        EditLyricStickerState setState = (EditLyricStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.curColor, setState.curLyricEffect, setState.deleteLyric, setState.saveAudioTime, setState.cleanLyricSticker, setState.lyricSticker, setState.defaultColor, setState.cleanSelected, setState.clickCutMusic, setState.startChooseMusicEvent, new JediBooleanEvent(aLambdaS27S0010000_17.z0), setState.show, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        EditSubtitleState setState = (EditSubtitleState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.showExitUi, setState.showRetryUi, setState.requestUploadAuthKeyState, setState.uploadState, setState.submitState, setState.removeSubtitleEvent, setState.recognizeSuccess, setState.translateSuccess, aLambdaS27S0010000_17.z0, setState.isUsingMandarin, setState.language);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        EditSubtitleState setState = (EditSubtitleState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.showExitUi, setState.showRetryUi, setState.requestUploadAuthKeyState, setState.uploadState, setState.submitState, setState.removeSubtitleEvent, setState.recognizeSuccess, setState.translateSuccess, setState.canTranslateIntoMandarin, aLambdaS27S0010000_17.z0, setState.language);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        EditSubtitleState setState = (EditSubtitleState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.showExitUi, setState.showRetryUi, aLambdaS27S0010000_17.z0, setState.uploadState, setState.submitState, setState.removeSubtitleEvent, setState.recognizeSuccess, setState.translateSuccess, setState.canTranslateIntoMandarin, setState.isUsingMandarin, setState.language);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        EditSubtitleState setState = (EditSubtitleState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.showExitUi, setState.showRetryUi, setState.requestUploadAuthKeyState, setState.uploadState, aLambdaS27S0010000_17.z0, setState.removeSubtitleEvent, setState.recognizeSuccess, setState.translateSuccess, setState.canTranslateIntoMandarin, setState.isUsingMandarin, setState.language);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        EditSubtitleState setState = (EditSubtitleState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.showExitUi, setState.showRetryUi, setState.requestUploadAuthKeyState, aLambdaS27S0010000_17.z0, setState.submitState, setState.removeSubtitleEvent, setState.recognizeSuccess, setState.translateSuccess, setState.canTranslateIntoMandarin, setState.isUsingMandarin, setState.language);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        EditStickerStateV2 setStateImmediate = (EditStickerStateV2) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(aLambdaS27S0010000_17.z0), new C0R30());
        C693740R2z c693740R2z = new C693740R2z();
        if (objLIZ == null) {
            objLIZ = c693740R2z;
        }
        return setStateImmediate.copy((UI) objLIZ, setStateImmediate.onInit, setStateImmediate.onStickerChooseEvent, setStateImmediate.showTextSticker, setStateImmediate.restoreSticker, setStateImmediate.showAdvEditorTextSticker, setStateImmediate.enableTimeLineForTemplate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        EditStickerStateV2 setState = (EditStickerStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.onInit, setState.onStickerChooseEvent, setState.showTextSticker, setState.restoreSticker, setState.showAdvEditorTextSticker, new C693630R2o<>(Boolean.valueOf(aLambdaS27S0010000_17.z0)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        C0SOA setState = (C0SOA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        UIEvent uIEvent = new UIEvent(Boolean.valueOf(aLambdaS27S0010000_17.z0));
        boolean z = setState.LIZ;
        UIEvent<Unit> uIEvent2 = setState.LIZIZ;
        UIEvent<Unit> uIEvent3 = setState.LIZJ;
        setState.getClass();
        return new C0SOA(z, uIEvent2, uIEvent3, uIEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, !aLambdaS27S0010000_17.z0 ? 1 : 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -65, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, aLambdaS27S0010000_17.z0, null, false, 0, false, null, false, null, false, false, false, false, false, null, -131073, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, C0SGH.LIZ(setState.LIZIZ, aLambdaS27S0010000_17.z0, null, false, 67092479), 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -3, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, aLambdaS27S0010000_17.z0, 0, false, null, false, null, false, false, false, false, false, null, -524289, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, aLambdaS27S0010000_17.z0, null, false, 0, false, null, false, null, false, false, false, false, false, null, -131073, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, C0SGH.LIZ(setState.LIZIZ, aLambdaS27S0010000_17.z0, null, false, 67092479), 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -3, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        float f;
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS27S0010000_17.z0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, z, f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -769, 131071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, new C693630R2o(Boolean.valueOf(aLambdaS27S0010000_17.z0)), false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -1048577, 131071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        float f;
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS27S0010000_17.z0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        return C1EHE.LIZ(setState, null, z, f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -7, 131071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S0010000_17 aLambdaS27S0010000_17, Object obj) {
        EditTextStickerViewState setState = (EditTextStickerViewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS27S0010000_17.z0, setState.sticker2Top, setState.dismissHitText, setState.addSticker, setState.guideListener, setState.reloadStickerEvent, setState.restoreReadTextEvent, setState.textStickerListener, setState.changeToTopListener, setState.textStickerEditListener, setState.timeClickListener, setState.readTextClickListener, setState.textStickerMob, setState.targetCanvasSize, setState.showInputView, setState.removeAllStickerEvent, setState.updateLayoutSizeEvent, setState.guideViewVisibility, setState.resetGuideViewVisibilityEvent, setState.initTextStickerData, setState.mediaWidth, setState.mediaHeight, setState.updateTextStickerTime, setState.initTextStickerDataList);
    }
}
