package kotlin.jvm.internal;

import X.C0S6P;
import X.C0SA6;
import X.C0SGL;
import X.C0SQG;
import X.C0SSD;
import X.C0T70;
import X.C1395270mIs;
import X.C23659098s;
import X.C427770GjE;
import X.C680150QfK;
import X.C680160QfL;
import X.C709840Rm7;
import X.C712030Rpe;
import X.C712410RqG;
import X.C715960Rvz;
import X.C720990S9u;
import X.C723090SHw;
import X.C725650SRs;
import X.C746740TAv;
import X.InterfaceC383470Ety;
import X.InterfaceC709170Rl2;
import X.InterfaceC744940T3x;
import X.InterfaceC756950Tfu;
import android.text.Editable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.manager.VEImageBufferManager;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.SetNleFrom;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.BottomBarMobHelper;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.StickerMobHelper;
import com.ss.android.ugc.aweme.tools.infini.core.audio.AudioPlayComponent;
import com.ss.android.ugc.aweme.tools.infini.core.audio.PlayMusicTypeNormal;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverMobKt;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.ktv.edit.tuning.KtvTuningViewModel;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.cutmusic.EditMusicCutState;
import com.ss.android.ugc.gamora.editor.cutmusic.EditMusicCutViewModel;
import com.ss.android.ugc.gamora.editor.cutvideo.AdvancedEditComponent;
import com.ss.android.ugc.gamora.editor.differ.EditAwemeDifferLogicComponent;
import com.ss.android.ugc.gamora.editor.music.EditMusicScene;
import com.ss.android.ugc.gamora.editor.subtitle.EditSubtitleState;
import com.ss.android.ugc.gamora.editor.subtitle.EditSubtitleViewModel;
import com.ss.android.ugc.gamora.editor.text.EditTextRootScene;
import com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class ALambdaS87S0110000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(C720990S9u c720990S9u, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c720990S9u;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(InterfaceC744940T3x interfaceC744940T3x, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC744940T3x;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(RecordFlashMobStickerScene recordFlashMobStickerScene, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = recordFlashMobStickerScene;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(VideoPublishEditModel videoPublishEditModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoPublishEditModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(CreationData creationData, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = creationData;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(PublishData publishData, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = publishData;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(EditMusicCutViewModel editMusicCutViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = editMusicCutViewModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(AdvancedEditComponent advancedEditComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = advancedEditComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(EditAwemeDifferLogicComponent editAwemeDifferLogicComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = editAwemeDifferLogicComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(EditMusicScene editMusicScene, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = editMusicScene;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(EditTextRootScene editTextRootScene, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = editTextRootScene;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(EditTitlebarScene editTitlebarScene, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = editTitlebarScene;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(Ref.IntRef intRef, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = intRef;
        this.z1 = z;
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
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        BottomBarMobHelper.LIZ((CreationData) aLambdaS87S0110000_17.l0, creativeMobEvent);
        if (aLambdaS87S0110000_17.z1) {
            str = "sync_on";
        } else {
            str = "sync_off";
        }
        creativeMobEvent.appendParam("sync_mode", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        BottomBarMobHelper.LIZ((CreationData) aLambdaS87S0110000_17.l0, creativeMobEvent);
        if (aLambdaS87S0110000_17.z1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_audio_track_empty", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        StickerMobHelper.LIZ((CreationData) aLambdaS87S0110000_17.l0, creativeMobEvent);
        creativeMobEvent.appendParam("is_text_prop_track_empty", String.valueOf(ObjectExtKt.toInt(aLambdaS87S0110000_17.z1)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        EditMusicCutState it = (EditMusicCutState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C720990S9u musicWaveData = it.getMusicWaveData();
        if (musicWaveData != null) {
            ((EditMusicCutViewModel) aLambdaS87S0110000_17.l0).setState(new ALambdaS87S0110000_17(musicWaveData, aLambdaS87S0110000_17.z1, 20));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJJIJIIJIL = AdvancedEditMobHelperKt.LJJIJIIJIL((InterfaceC744940T3x) aLambdaS87S0110000_17.l0);
        if (aLambdaS87S0110000_17.z1) {
            str = "sync_on";
        } else {
            str = "sync_off";
        }
        eventMapBuilderLJJIJIIJIL.appendParam("sync_mode", str);
        creativeMobEvent.appendParam(eventMapBuilderLJJIJIIJIL.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        BottomBarMobHelper.LIZ((CreationData) aLambdaS87S0110000_17.l0, creativeMobEvent);
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(aLambdaS87S0110000_17.z1), ProfileManager.VERSION);
        if (objLIZ == null) {
            objLIZ = "0";
        }
        creativeMobEvent.appendParam("is_effect_track_empty", (String) objLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(CoverMobKt.LIZLLL((CreationData) aLambdaS87S0110000_17.l0).builder());
        creativeMobEvent.appendParam("enter_from", "cover_editor");
        creativeMobEvent.appendParam("is_cover_edit", aLambdaS87S0110000_17.z1 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        C723090SHw musicInfo;
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AudioPlayComponent audioPlayComponent = (AudioPlayComponent) it;
        if (aLambdaS87S0110000_17.z1) {
            audioPlayComponent.resumeMusic();
            InterfaceC756950Tfu interfaceC756950TfuVd0 = ((UnifyAIGCEditLoadingUIComponent) aLambdaS87S0110000_17.l0).vd0();
            if (interfaceC756950TfuVd0 != null && (musicInfo = interfaceC756950TfuVd0.getMusicInfo()) != null) {
                audioPlayComponent.QB(new C725650SRs(PlayMusicTypeNormal.LIZ, musicInfo, true));
            }
        } else {
            audioPlayComponent.pauseMusic();
            audioPlayComponent.QB(new C725650SRs(PlayMusicTypeNormal.LIZ, null, true));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        EditMusicCutState setState = (EditMusicCutState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(C720990S9u.LIZ((C720990S9u) aLambdaS87S0110000_17.l0, 0, aLambdaS87S0110000_17.z1, 239), setState.enterFromLyric, setState.enterFromShareMusic, setState.videoLength, setState.enterFromChooseMusicCut, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
        creativeMobEvent.appendParam("is_change_tone", aLambdaS87S0110000_17.z1 ? 1 : 0);
        creativeMobEvent.appendParam("save_type", "icon");
        VideoEditPageMobHelper.LIZIZ(creativeMobEvent, (IEditDataDelegate) aLambdaS87S0110000_17.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ((NewCoverMob) aLambdaS87S0110000_17.l0).LIZIZ();
        if (aLambdaS87S0110000_17.z1) {
            str = "open";
        } else {
            str = "close";
        }
        eventMapBuilderLIZIZ.appendParam("button_status", str);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS87S0110000_17.z1) {
            str = "video_edit_page";
        } else {
            str = "video_post_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("enter_method", "publishing");
        C709840Rm7.LIZ(creativeMobEvent, ((C746740TAv) aLambdaS87S0110000_17.l0).LJII);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS87S0110000_17.z1) {
            str = "video_edit_page";
        } else {
            str = "video_post_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("enter_method", "publishing");
        C709840Rm7.LIZ(creativeMobEvent, ((C746740TAv) aLambdaS87S0110000_17.l0).LJII);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "graffiti");
        creativeMobEvent.appendParam("content_type", ((InterfaceC744940T3x) aLambdaS87S0110000_17.l0).getContentType());
        creativeMobEvent.appendParam("content_source", ((InterfaceC744940T3x) aLambdaS87S0110000_17.l0).getContentSource());
        creativeMobEvent.appendParam("creation_id", ((InterfaceC744940T3x) aLambdaS87S0110000_17.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS87S0110000_17.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("is_painted", aLambdaS87S0110000_17.z1 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, new JediIntEvent(((Ref.IntRef) aLambdaS87S0110000_17.l0).element), 0, null, false, 0.0f, null, aLambdaS87S0110000_17.z1, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -4129, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, new JediIntEvent(((Ref.IntRef) aLambdaS87S0110000_17.l0).element), 0, null, false, 0.0f, null, aLambdaS87S0110000_17.z1, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -4129, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventJsonBuilder eventJsonBuilderF0 = ((AdvancedEditComponent) aLambdaS87S0110000_17.l0).F0();
        C0T70.LIZLLL(eventJsonBuilderF0, ((AdvancedEditComponent) aLambdaS87S0110000_17.l0).E0());
        C0T70.LIZLLL(eventJsonBuilderF0, ((AdvancedEditComponent) aLambdaS87S0110000_17.l0).I0());
        if (((AdvancedEditComponent) aLambdaS87S0110000_17.l0).i) {
            str = "sync_on";
        } else {
            str = "sync_off";
        }
        eventJsonBuilderF0.addValuePair("sync_mode", str);
        eventJsonBuilderF0.addValuePair("music_sync_mode", Boolean.valueOf(C0S6P.LIZ(((AdvancedEditComponent) aLambdaS87S0110000_17.l0).T0())));
        eventJsonBuilderF0.addValuePair("music_sync_downloadAlgorithm_result", Boolean.valueOf(aLambdaS87S0110000_17.z1));
        JSONObject jSONObjectBuild = eventJsonBuilderF0.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        creativeMobEvent.appendParam(CreativeMonitorExperiment.LJIILJJIL(jSONObjectBuild));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventJsonBuilder eventJsonBuilderF0 = ((AdvancedEditComponent) aLambdaS87S0110000_17.l0).F0();
        C0T70.LIZLLL(eventJsonBuilderF0, ((AdvancedEditComponent) aLambdaS87S0110000_17.l0).E0());
        C0T70.LIZLLL(eventJsonBuilderF0, ((AdvancedEditComponent) aLambdaS87S0110000_17.l0).I0());
        if (((AdvancedEditComponent) aLambdaS87S0110000_17.l0).i) {
            str = "sync_on";
        } else {
            str = "sync_off";
        }
        eventJsonBuilderF0.addValuePair("sync_mode", str);
        eventJsonBuilderF0.addValuePair("music_sync_mode", Boolean.valueOf(C0S6P.LIZ(((AdvancedEditComponent) aLambdaS87S0110000_17.l0).T0())));
        eventJsonBuilderF0.addValuePair("music_sync_downloadMusic_result", Boolean.valueOf(aLambdaS87S0110000_17.z1));
        JSONObject jSONObjectBuild = eventJsonBuilderF0.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        creativeMobEvent.appendParam(CreativeMonitorExperiment.LJIILJJIL(jSONObjectBuild));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventJsonBuilder eventJsonBuilderF0 = ((AdvancedEditComponent) aLambdaS87S0110000_17.l0).F0();
        C0T70.LIZLLL(eventJsonBuilderF0, ((AdvancedEditComponent) aLambdaS87S0110000_17.l0).E0());
        C0T70.LIZLLL(eventJsonBuilderF0, ((AdvancedEditComponent) aLambdaS87S0110000_17.l0).I0());
        if (((AdvancedEditComponent) aLambdaS87S0110000_17.l0).i) {
            str = "sync_on";
        } else {
            str = "sync_off";
        }
        eventJsonBuilderF0.addValuePair("sync_mode", str);
        eventJsonBuilderF0.addValuePair("music_sync_mode", Boolean.valueOf(C0S6P.LIZ(((AdvancedEditComponent) aLambdaS87S0110000_17.l0).T0())));
        eventJsonBuilderF0.addValuePair("music_sync_downloadAlgorithm_result", Boolean.valueOf(aLambdaS87S0110000_17.z1));
        JSONObject jSONObjectBuild = eventJsonBuilderF0.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        creativeMobEvent.appendParam(CreativeMonitorExperiment.LJIILJJIL(jSONObjectBuild));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventJsonBuilder eventJsonBuilderF0 = ((AdvancedEditComponent) aLambdaS87S0110000_17.l0).F0();
        C0T70.LIZLLL(eventJsonBuilderF0, ((AdvancedEditComponent) aLambdaS87S0110000_17.l0).E0());
        C0T70.LIZLLL(eventJsonBuilderF0, ((AdvancedEditComponent) aLambdaS87S0110000_17.l0).I0());
        if (((AdvancedEditComponent) aLambdaS87S0110000_17.l0).i) {
            str = "sync_on";
        } else {
            str = "sync_off";
        }
        eventJsonBuilderF0.addValuePair("sync_mode", str);
        eventJsonBuilderF0.addValuePair("music_sync_mode", Boolean.valueOf(C0S6P.LIZ(((AdvancedEditComponent) aLambdaS87S0110000_17.l0).T0())));
        eventJsonBuilderF0.addValuePair("music_sync_updateAlgorithm_result", Boolean.valueOf(aLambdaS87S0110000_17.z1));
        JSONObject jSONObjectBuild = eventJsonBuilderF0.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        creativeMobEvent.appendParam(CreativeMonitorExperiment.LJIILJJIL(jSONObjectBuild));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EditAwemeDifferLogicComponent editAwemeDifferLogicComponent = (EditAwemeDifferLogicComponent) aLambdaS87S0110000_17.l0;
        C680150QfK c680150QfK = editAwemeDifferLogicComponent.f;
        KProperty<?>[] kPropertyArr = EditAwemeDifferLogicComponent.j;
        creativeMobEvent.appendParam("creation_id", ((BaseShortVideoContext) c680150QfK.getValue(editAwemeDifferLogicComponent, kPropertyArr[3])).getEditContextModel().getCreationId());
        EditAwemeDifferLogicComponent editAwemeDifferLogicComponent2 = (EditAwemeDifferLogicComponent) aLambdaS87S0110000_17.l0;
        creativeMobEvent.appendParam("music_auto_selected", ((VideoPublishEditModel) editAwemeDifferLogicComponent2.f.getValue(editAwemeDifferLogicComponent2, kPropertyArr[3])).isMusicAutoApplied() ? 1 : 0);
        creativeMobEvent.appendParam("nle_based_result", aLambdaS87S0110000_17.z1 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        if (editorPro.LIZLLL().LJIJJ() || aLambdaS87S0110000_17.z1) {
            C715960Rvz c715960Rvz = (C715960Rvz) aLambdaS87S0110000_17.l0;
            C680160QfL c680160QfL = c715960Rvz.p;
            KProperty<?>[] kPropertyArr = C715960Rvz.u;
            InterfaceC709170Rl2 interfaceC709170Rl2 = (InterfaceC709170Rl2) c680160QfL.getValue(c715960Rvz, kPropertyArr[1]);
            if (interfaceC709170Rl2 != null) {
                interfaceC709170Rl2.hide();
            }
            editorPro.LIZLLL().LJII();
            C715960Rvz c715960Rvz2 = (C715960Rvz) aLambdaS87S0110000_17.l0;
            InterfaceC709170Rl2 interfaceC709170Rl22 = (InterfaceC709170Rl2) c715960Rvz2.p.getValue(c715960Rvz2, kPropertyArr[1]);
            if (interfaceC709170Rl22 != null) {
                interfaceC709170Rl22.C60();
            }
            ((C715960Rvz) aLambdaS87S0110000_17.l0).LJJJJ().mTimeEffect = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((PublishData) aLambdaS87S0110000_17.l0).getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_post_page");
        creativeMobEvent.appendParam("shoot_way", ((PublishData) aLambdaS87S0110000_17.l0).getMobData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((PublishData) aLambdaS87S0110000_17.l0).getMobData().getContentSource());
        creativeMobEvent.appendParam("content_type", ((PublishData) aLambdaS87S0110000_17.l0).getMobData().getContentType());
        if (aLambdaS87S0110000_17.z1) {
            str = "spread";
        } else {
            str = "fold";
        }
        creativeMobEvent.appendParam("action_type", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        SetNleFrom setNleFrom;
        C0SSD setState = (C0SSD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (aLambdaS87S0110000_17.z1) {
            setNleFrom = SetNleFrom.INIT;
        } else {
            setNleFrom = SetNleFrom.UPDATE;
        }
        return C0SSD.LIZ(setState, new C0SQG(setNleFrom, (NLEModel) aLambdaS87S0110000_17.l0), null, null, false, false, false, false, false, false, false, 0, false, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 536870910);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        Effect effect;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        String categoryName;
        InfiniEditEffectData editPageEffectData2;
        SlideGenericTemplateModel slideGenericTemplateModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(CoverMobKt.LIZLLL((CreationData) aLambdaS87S0110000_17.l0).builder());
        creativeMobEvent.appendParam("is_cover_edit", aLambdaS87S0110000_17.z1 ? 1 : 0);
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) ((CreationData) aLambdaS87S0110000_17.l0).getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (effect = slideGenericTemplateModel.getEffect()) != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            CreationData creationData = (CreationData) aLambdaS87S0110000_17.l0;
            creativeMobEvent.appendParam("template_id", genericTemplateModel.getTemplate_id());
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
            if (infiniPackData2 != null && (editPageEffectData2 = infiniPackData2.getEditPageEffectData()) != null && (slideGenericTemplateModel2 = editPageEffectData2.getSlideGenericTemplateModel()) != null) {
                categoryName = slideGenericTemplateModel2.getCategoryName();
            } else {
                categoryName = null;
            }
            creativeMobEvent.appendParam("template_type", categoryName);
            creativeMobEvent.appendParam("template_name", genericTemplateModel.getTitle());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventJsonBuilder eventJsonBuilderLIZJ = C0SA6.LIZJ((VideoPublishEditModel) aLambdaS87S0110000_17.l0, 1, "video_edit_page");
        C0T70.LIZLLL(eventJsonBuilderLIZJ, C0SA6.LIZ(0, ((VideoPublishEditModel) aLambdaS87S0110000_17.l0).getImageAlbumData().getImageAlbumItems().size()));
        C0T70.LIZLLL(eventJsonBuilderLIZJ, C0SA6.LJ(VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS87S0110000_17.l0), UGCMonitor.TYPE_PHOTO));
        eventJsonBuilderLIZJ.addValuePair("music_id", ((VideoPublishEditModel) aLambdaS87S0110000_17.l0).musicId);
        eventJsonBuilderLIZJ.addValuePair("shoot_entrance", C427770GjE.LIZ((VideoPublishEditModel) aLambdaS87S0110000_17.l0, "shoot_entrance"));
        eventJsonBuilderLIZJ.addValuePair("upload_type", "multiple_content");
        if (aLambdaS87S0110000_17.z1) {
            str = "on";
        } else {
            str = "off";
        }
        eventJsonBuilderLIZJ.addValuePair("sync_mode", str);
        eventJsonBuilderLIZJ.addValuePair("content_duration_ms", (Integer) 0);
        eventJsonBuilderLIZJ.addValuePair("local_time_ms", Long.valueOf(System.currentTimeMillis()));
        if (aLambdaS87S0110000_17.z1) {
            str2 = "sync_on";
        } else {
            str2 = "sync_off";
        }
        eventJsonBuilderLIZJ.addValuePair("to_status", str2);
        eventJsonBuilderLIZJ.addValuePair("is_draft", Boolean.valueOf(((VideoPublishEditModel) aLambdaS87S0110000_17.l0).isRealDraft()));
        JSONObject jSONObjectBuild = eventJsonBuilderLIZJ.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        creativeMobEvent.appendParam(CreativeMonitorExperiment.LJIILJJIL(jSONObjectBuild));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        EditMusicScene editMusicScene = (EditMusicScene) aLambdaS87S0110000_17.l0;
        NLEEditor nleEditor = editorPro.LIZ;
        boolean z = aLambdaS87S0110000_17.z1;
        editMusicScene.getClass();
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleEditor.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            if (!nLETrack.LJJLIIIJ()) {
                Intrinsics.checkNotNull(nLETrack);
                if (Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack), "ORIGIN") || Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack), "REVERSE_AUDIO")) {
                }
            }
            arrayList.add(next);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NLETrack nLETrack2 = (NLETrack) it2.next();
            if (nLETrack2.LJJLIIIJ()) {
                nLETrack2.setExtra("is_maintrack_mute", String.valueOf(z));
            }
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayListLJJLIIIJLLLLLLLZ);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) next2).LJJLIIIJILLIZJL()) != null) {
                arrayList3.add(next2);
            }
        }
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            NLETrackSlot nLETrackSlot = (NLETrackSlot) it4.next();
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast != null && z) {
                nLETrackSlot.setExtra("slot_mute_volume", String.valueOf(nLESegmentAudioDynamicCast.getVolume()));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        String str;
        boolean z;
        String str2;
        String str3;
        List<String> mobHashtagList;
        List<String> mobHashtagList2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        VideoPublishEditModel videoPublishEditModel = ((EditTextRootScene) aLambdaS87S0110000_17.l0).b;
        VideoPublishEditModel videoPublishEditModel2 = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        creativeMobEvent.appendParam("shoot_enter_from", videoPublishEditModel.getEditReportModel().getEnterFrom());
        VideoPublishEditModel videoPublishEditModel3 = ((EditTextRootScene) aLambdaS87S0110000_17.l0).b;
        if (videoPublishEditModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel3 = null;
        }
        EditOriginTextModel originTextModel = videoPublishEditModel3.getOriginTextModel();
        if (originTextModel != null && (mobHashtagList = originTextModel.getMobHashtagList()) != null && (!mobHashtagList.isEmpty())) {
            VideoPublishEditModel videoPublishEditModel4 = ((EditTextRootScene) aLambdaS87S0110000_17.l0).b;
            if (videoPublishEditModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel4 = null;
            }
            EditOriginTextModel originTextModel2 = videoPublishEditModel4.getOriginTextModel();
            if (originTextModel2 != null && (mobHashtagList2 = originTextModel2.getMobHashtagList()) != null) {
                str = mobHashtagList2.get(0);
            } else {
                str = null;
            }
        } else {
            str = "";
        }
        creativeMobEvent.appendParam("trending_detail_page_trending_topic", str);
        VideoPublishEditModel videoPublishEditModel5 = ((EditTextRootScene) aLambdaS87S0110000_17.l0).b;
        if (videoPublishEditModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel5 = null;
        }
        EditOriginTextModel originTextModel3 = videoPublishEditModel5.getOriginTextModel();
        if (originTextModel3 != null && originTextModel3.getChangeShowInProfile()) {
            z = true;
        } else {
            z = false;
        }
        String str4 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("is_change", str2);
        VideoPublishEditModel videoPublishEditModel6 = ((EditTextRootScene) aLambdaS87S0110000_17.l0).b;
        if (videoPublishEditModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
        } else {
            videoPublishEditModel2 = videoPublishEditModel6;
        }
        EditOriginTextModel originTextModel4 = videoPublishEditModel2.getOriginTextModel();
        if (originTextModel4 == null || !originTextModel4.getMobLaunchShowInProfileState()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("from_type", str3);
        if (!aLambdaS87S0110000_17.z1) {
            str4 = "0";
        }
        creativeMobEvent.appendParam("to_type", str4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        String str;
        String enterMethod;
        String musicId;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((EditTitlebarScene) aLambdaS87S0110000_17.l0).LLJJL().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((EditTitlebarScene) aLambdaS87S0110000_17.l0).LLJJL().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", VideoEditPageMobHelper.LJIIIIZZ(((EditTitlebarScene) aLambdaS87S0110000_17.l0).LLJJL()));
        KtvRecordParam ktvRecordParam = ((EditTitlebarScene) aLambdaS87S0110000_17.l0).LLJJL().ktvRecordParam;
        if (ktvRecordParam != null && ktvRecordParam.getRecordMode() == 1) {
            str = "audio";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        creativeMobEvent.appendParam("pop_music_type", str);
        KtvRecordParam ktvRecordParam2 = ((EditTitlebarScene) aLambdaS87S0110000_17.l0).LLJJL().ktvRecordParam;
        String id = null;
        if (ktvRecordParam2 != null) {
            enterMethod = ktvRecordParam2.getEnterMethod();
        } else {
            enterMethod = null;
        }
        creativeMobEvent.appendParam("pop_music_method", enterMethod);
        KtvRecordParam ktvRecordParam3 = ((EditTitlebarScene) aLambdaS87S0110000_17.l0).LLJJL().ktvRecordParam;
        if (ktvRecordParam3 != null) {
            musicId = ktvRecordParam3.getMusicId();
        } else {
            musicId = null;
        }
        creativeMobEvent.appendParam("music_id", musicId);
        KtvRecordParam ktvRecordParam4 = ((EditTitlebarScene) aLambdaS87S0110000_17.l0).LLJJL().ktvRecordParam;
        if (ktvRecordParam4 != null) {
            id = ktvRecordParam4.getId();
        }
        creativeMobEvent.appendParam("pop_music_id", id);
        creativeMobEvent.appendParam("content_source", VideoEditPageMobHelper.LJII(((EditTitlebarScene) aLambdaS87S0110000_17.l0).LLJJL()));
        if (aLambdaS87S0110000_17.z1) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        creativeMobEvent.appendParam("to_status", str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$19(kotlin.jvm.internal.ALambdaS87S0110000_17 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS87S0110000_17.invoke$19(kotlin.jvm.internal.ALambdaS87S0110000_17, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        boolean z;
        AppCompatEditText titleEt;
        Editable text;
        CharSequence string;
        String strLLL;
        HashMap<String, String> params;
        FlashMobInfoStruct flashMobInfoStruct;
        InteractStickerStruct interactStickerStructLJIIIZ;
        FlashMobInfoStruct flashMobInfoStruct2;
        DuxTextView titleTv;
        AppCompatEditText titleEt2;
        Editable text2;
        String string2;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FlashMobInteractCommonStickerView flashMobView = ((RecordFlashMobStickerScene) aLambdaS87S0110000_17.l0).LLLFF().getFlashMobView();
        int i = 0;
        if (flashMobView != null && (titleEt2 = flashMobView.getTitleEt()) != null && (text2 = titleEt2.getText()) != null && (string2 = text2.toString()) != null && string2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str = null;
        if (z) {
            FlashMobInteractCommonStickerView flashMobView2 = ((RecordFlashMobStickerScene) aLambdaS87S0110000_17.l0).LLLFF().getFlashMobView();
            if (flashMobView2 != null && (titleTv = flashMobView2.getTitleTv()) != null) {
                string = titleTv.getText();
                if (string != null && string.length() == 0) {
                    interactStickerStructLJIIIZ = ((RecordFlashMobStickerScene) aLambdaS87S0110000_17.l0).getShortVideoContext().LJIIIZ();
                    if (interactStickerStructLJIIIZ != null && (flashMobInfoStruct2 = interactStickerStructLJIIIZ.flashMobInfo) != null) {
                        str = flashMobInfoStruct2.text;
                    }
                    string = str;
                }
            }
            string = null;
        } else {
            FlashMobInteractCommonStickerView flashMobView3 = ((RecordFlashMobStickerScene) aLambdaS87S0110000_17.l0).LLLFF().getFlashMobView();
            if (flashMobView3 != null && (titleEt = flashMobView3.getTitleEt()) != null && (text = titleEt.getText()) != null) {
                string = text.toString();
                if (string != null) {
                    interactStickerStructLJIIIZ = ((RecordFlashMobStickerScene) aLambdaS87S0110000_17.l0).getShortVideoContext().LJIIIZ();
                    if (interactStickerStructLJIIIZ != null) {
                        str = flashMobInfoStruct2.text;
                    }
                    string = str;
                }
            }
            string = null;
        }
        it.appendParam("flash_mob_title", string);
        it.appendParam("flash_mob_invite_num", ((RecordFlashMobStickerScene) aLambdaS87S0110000_17.l0).LLLILZ().k.size());
        it.appendParam("shoot_enter_from", ((RecordFlashMobStickerScene) aLambdaS87S0110000_17.l0).getShortVideoContext().getEditReportModel().getShootEnterFrom());
        InteractStickerStruct interactStickerStructLJIIIZ2 = ((RecordFlashMobStickerScene) aLambdaS87S0110000_17.l0).getShortVideoContext().LJIIIZ();
        if (interactStickerStructLJIIIZ2 != null && (flashMobInfoStruct = interactStickerStructLJIIIZ2.flashMobInfo) != null) {
            i = flashMobInfoStruct.type;
        }
        it.appendParam("flash_mob_type", i);
        InteractStickerStruct interactStickerStructLJIIIZ3 = ((RecordFlashMobStickerScene) aLambdaS87S0110000_17.l0).getShortVideoContext().LJIIIZ();
        if (interactStickerStructLJIIIZ3 == null || (params = interactStickerStructLJIIIZ3.getParams()) == null || (strLLL = params.get("flash_mob_title_from")) == null) {
            strLLL = ((RecordFlashMobStickerScene) aLambdaS87S0110000_17.l0).LLL();
        }
        it.appendParam("flash_mob_title_from", strLLL);
        it.appendParam("is_title_merged", aLambdaS87S0110000_17.z1 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS87S0110000_17 aLambdaS87S0110000_17, Object obj) {
        List<UtteranceWithWords> recognizeSuccess;
        EditSubtitleState it = (EditSubtitleState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = aLambdaS87S0110000_17.z1;
        VideoPublishEditModel mModel = ((EditSubtitleScene) aLambdaS87S0110000_17.l0).LLLILZJ();
        String language = it.getLanguage();
        if (!aLambdaS87S0110000_17.z1) {
            recognizeSuccess = it.getTranslateSuccess();
        } else {
            recognizeSuccess = it.getRecognizeSuccess();
        }
        Iterator<T> it2 = recognizeSuccess.iterator();
        int length = 0;
        while (it2.hasNext()) {
            length += ((UtteranceWithWords) it2.next()).getText().length();
        }
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        CreativeMonitorExperiment.LJII("subtitle_to_mandarin_click", new ALambdaS4S1111000_17(mModel, language, length, z, 1));
        if (aLambdaS87S0110000_17.z1) {
            if (!it.getTranslateSuccess().isEmpty()) {
                C1395270mIs.LIZJ(300L, new ALambdaS542S0200000_17((EditSubtitleScene) aLambdaS87S0110000_17.l0, it, 28));
            } else if (SubtitleExtentionsKt.LIZ.length() > 0) {
                ((EditSubtitleScene) aLambdaS87S0110000_17.l0).showLoading(true);
                EditSubtitleViewModel editSubtitleViewModelLLLJL = ((EditSubtitleScene) aLambdaS87S0110000_17.l0).LLLJL();
                String taskId = SubtitleExtentionsKt.LIZ;
                editSubtitleViewModelLLLJL.getClass();
                Intrinsics.checkNotNullParameter(taskId, "taskId");
                editSubtitleViewModelLLLJL.a.LIZJ(taskId, true);
            } else {
                ((EditSubtitleScene) aLambdaS87S0110000_17.l0).showLoading(true);
                ((EditSubtitleScene) aLambdaS87S0110000_17.l0).LLLJL().a.LIZIZ(true);
            }
        } else if (!it.getRecognizeSuccess().isEmpty()) {
            C1395270mIs.LIZJ(300L, new ALambdaS542S0200000_17((EditSubtitleScene) aLambdaS87S0110000_17.l0, it, 29));
        } else if (SubtitleExtentionsKt.LIZ.length() > 0) {
            ((EditSubtitleScene) aLambdaS87S0110000_17.l0).showLoading(true);
            EditSubtitleViewModel editSubtitleViewModelLLLJL2 = ((EditSubtitleScene) aLambdaS87S0110000_17.l0).LLLJL();
            String taskId2 = SubtitleExtentionsKt.LIZ;
            editSubtitleViewModelLLLJL2.getClass();
            Intrinsics.checkNotNullParameter(taskId2, "taskId");
            editSubtitleViewModelLLLJL2.a.LIZJ(taskId2, false);
        } else {
            ((EditSubtitleScene) aLambdaS87S0110000_17.l0).showLoading(true);
            ((EditSubtitleScene) aLambdaS87S0110000_17.l0).LLLJL().a.LIZIZ(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(boolean z, C746740TAv c746740TAv, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = c746740TAv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(boolean z, EditSubtitleScene editSubtitleScene, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = editSubtitleScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(boolean z, C715960Rvz c715960Rvz, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = c715960Rvz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(boolean z, NLEModel nLEModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = nLEModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(boolean z, IEditDataDelegate iEditDataDelegate, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = iEditDataDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(boolean z, UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = unifyAIGCEditLoadingUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(NewCoverMob newCoverMob, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = newCoverMob;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S0110000_17(KtvTuningViewModel ktvTuningViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvTuningViewModel;
        this.z1 = z;
    }
}
