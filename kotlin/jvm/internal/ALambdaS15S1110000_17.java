package kotlin.jvm.internal;

import X.C0T70;
import X.C0TEN;
import X.C718210Rzc;
import X.C738590SrO;
import X.InterfaceC744940T3x;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleMobExtKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleWorker;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleWorkerComponent;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creative.AISearchCoverModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS15S1110000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1110000_17(VideoPublishEditModel videoPublishEditModel, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoPublishEditModel;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1110000_17(EditInfoStickerConfigure editInfoStickerConfigure, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = editInfoStickerConfigure;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1110000_17(CreationData creationData, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = creationData;
        this.s0 = str;
        this.z2 = z;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S1110000_17 aLambdaS15S1110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AdvancedEditMobHelperKt.LIZJ((CreationData) aLambdaS15S1110000_17.l1, creativeMobEvent);
        creativeMobEvent.appendParam("enter_from", aLambdaS15S1110000_17.s0);
        if (Intrinsics.areEqual(aLambdaS15S1110000_17.s0, "clip_edit_page")) {
            creativeMobEvent.appendParam("is_segmented_edit", aLambdaS15S1110000_17.z2 ? 1 : 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS15S1110000_17 aLambdaS15S1110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS15S1110000_17.l1);
        String str = aLambdaS15S1110000_17.s0;
        C0T70.LIZIZ(eventMapBuilderLIZ, "enter_from", str, StringExtKt.isNotNullOrEmpty(str));
        eventMapBuilderLIZ.appendParam("is_batch_edit_panel", aLambdaS15S1110000_17.z2 ? 1 : 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS15S1110000_17 aLambdaS15S1110000_17, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = aLambdaS15S1110000_17.s0;
        if (str == null) {
            ((InfiniSubtitleWorkerComponent) aLambdaS15S1110000_17.l1).z0(zBooleanValue);
        } else {
            ((InfiniSubtitleWorkerComponent) aLambdaS15S1110000_17.l1).A0(str, zBooleanValue);
            ((InfiniSubtitleWorkerComponent) aLambdaS15S1110000_17.l1).f13525m = true;
            C738590SrO.LIZJ.LJIIJ("request subtitle - retry - timeout(240000) runnable");
            final InfiniSubtitleWorkerComponent infiniSubtitleWorkerComponent = (InfiniSubtitleWorkerComponent) aLambdaS15S1110000_17.l1;
            TransmitHandler transmitHandler = infiniSubtitleWorkerComponent.i;
            final String str2 = aLambdaS15S1110000_17.s0;
            final boolean z = aLambdaS15S1110000_17.z2;
            transmitHandler.postDelayed(new Runnable() { // from class: X.0SrJ
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    Boolean bool;
                    String str3;
                    C692300Qyv c692300QyvY6;
                    InfiniSubtitleWorkerComponent infiniSubtitleWorkerComponent2 = infiniSubtitleWorkerComponent;
                    infiniSubtitleWorkerComponent2.f13525m = false;
                    if (infiniSubtitleWorkerComponent2.k.isEmpty()) {
                        infiniSubtitleWorkerComponent.B0(str2, z);
                        CreationData creationData = infiniSubtitleWorkerComponent.getCreationData();
                        int iD0 = infiniSubtitleWorkerComponent.D0();
                        Integer numValueOf = Integer.valueOf(infiniSubtitleWorkerComponent.t0().u0(infiniSubtitleWorkerComponent.t0().A0()));
                        C0SPH c0sphS0 = infiniSubtitleWorkerComponent.s0();
                        if (c0sphS0 != null && (c692300QyvY6 = c0sphS0.Y6()) != null) {
                            bool = (Boolean) c692300QyvY6.getValue();
                        } else {
                            bool = null;
                        }
                        if (C759160TjT.LIZLLL(bool)) {
                            str3 = "clip_edit_page";
                        } else {
                            str3 = null;
                        }
                        InfiniSubtitleMobKt.LIZLLL(null, "exceed", "", creationData, iD0, "", numValueOf, str3);
                        InfiniSubtitleMobKt.LJJIJIIJIL(infiniSubtitleWorkerComponent.getCreationData(), false, null, z, null);
                    }
                }
            }, 240000L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS15S1110000_17 aLambdaS15S1110000_17, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = aLambdaS15S1110000_17.s0;
        if (str == null) {
            ((SubtitleWorker) aLambdaS15S1110000_17.l1).LIZ(zBooleanValue);
        } else {
            ((SubtitleWorker) aLambdaS15S1110000_17.l1).LIZJ(str, zBooleanValue);
            final SubtitleWorker subtitleWorker = (SubtitleWorker) aLambdaS15S1110000_17.l1;
            TransmitHandler transmitHandler = subtitleWorker.k;
            final String str2 = aLambdaS15S1110000_17.s0;
            final boolean z = aLambdaS15S1110000_17.z2;
            transmitHandler.postDelayed(new Runnable() { // from class: X.0Sr7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (subtitleWorker.f12555m.isEmpty()) {
                        subtitleWorker.LJIIIIZZ(str2, z);
                        SubtitleMobExtKt.LIZIZ(null, "overtime", "", subtitleWorker.LJ(), subtitleWorker.c, "");
                        SubtitleMobExtKt.LIZLLL(subtitleWorker.LJ(), false, null, z, null);
                    }
                }
            }, 60000L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS15S1110000_17 aLambdaS15S1110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("publish_action_trace_id", aLambdaS15S1110000_17.s0);
        creativeMobEvent.appendParam("is_enter_cover", aLambdaS15S1110000_17.z2 ? 1 : 0);
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS15S1110000_17.l1));
        creativeMobEvent.appendParam("publish_content_type", VideoPublishEditModelExtKt.LJJJJIZL((VideoPublishEditModel) aLambdaS15S1110000_17.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS15S1110000_17 aLambdaS15S1110000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS15S1110000_17.l1);
        if (aLambdaS15S1110000_17.z2) {
            str = "clip_edit_page";
        } else {
            str = "video_edit_page";
        }
        eventMapBuilderLIZ.appendParam("enter_from", str);
        eventMapBuilderLIZ.appendParam("recognition_status", aLambdaS15S1110000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS15S1110000_17 aLambdaS15S1110000_17, Object obj) {
        String mid;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS15S1110000_17.l1);
        eventMapBuilderLIZ.appendParam("enter_from", "video_edit_page");
        eventMapBuilderLIZ.appendParam("language", aLambdaS15S1110000_17.s0);
        Music music = ((CreationData) aLambdaS15S1110000_17.l1).getEditorData().getAudioData().getMusicModel().getMusic();
        if (music != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        eventMapBuilderLIZ.appendParam("music_id", mid);
        eventMapBuilderLIZ.appendParam("music_selected_from", ((CreationData) aLambdaS15S1110000_17.l1).getEditorData().getAudioData().getMusicModel().getMusicSelectedFrom());
        eventMapBuilderLIZ.appendParam("is_from_music_entrance", aLambdaS15S1110000_17.z2 ? 1 : 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS15S1110000_17 aLambdaS15S1110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((EditInfoStickerConfigure) aLambdaS15S1110000_17.l1).LIZJ);
        creativeMobEvent.appendParam("creation_id", ((EditInfoStickerConfigure) aLambdaS15S1110000_17.l1).LIZ);
        creativeMobEvent.appendParam("content_type", ((EditInfoStickerConfigure) aLambdaS15S1110000_17.l1).LIZLLL);
        creativeMobEvent.appendParam("content_source", ((EditInfoStickerConfigure) aLambdaS15S1110000_17.l1).LJFF);
        creativeMobEvent.appendParam("prop_id", aLambdaS15S1110000_17.s0);
        creativeMobEvent.appendParam("is_diy_prop", aLambdaS15S1110000_17.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS15S1110000_17 aLambdaS15S1110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_id", aLambdaS15S1110000_17.s0);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((EditInfoStickerConfigure) aLambdaS15S1110000_17.l1).LIZJ);
        creativeMobEvent.appendParam("creation_id", ((EditInfoStickerConfigure) aLambdaS15S1110000_17.l1).LIZ);
        creativeMobEvent.appendParam("content_type", ((EditInfoStickerConfigure) aLambdaS15S1110000_17.l1).LIZLLL);
        creativeMobEvent.appendParam("content_source", ((EditInfoStickerConfigure) aLambdaS15S1110000_17.l1).LJFF);
        creativeMobEvent.appendParam("is_diy_prop", aLambdaS15S1110000_17.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS15S1110000_17 aLambdaS15S1110000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((EditInfoStickerConfigure) aLambdaS15S1110000_17.l1).LIZ);
        creativeMobEvent.appendParam("shoot_way", ((EditInfoStickerConfigure) aLambdaS15S1110000_17.l1).LIZJ);
        creativeMobEvent.appendParam("content_type", ((EditInfoStickerConfigure) aLambdaS15S1110000_17.l1).LIZLLL);
        creativeMobEvent.appendParam("content_source", ((EditInfoStickerConfigure) aLambdaS15S1110000_17.l1).LJFF);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        if (((EditInfoStickerConfigure) aLambdaS15S1110000_17.l1).LJIJ) {
            str = "text_mode";
        } else {
            str = "general_mode";
        }
        creativeMobEvent.appendParam("text_type", str);
        creativeMobEvent.appendParam("is_multi_content", ((EditInfoStickerConfigure) aLambdaS15S1110000_17.l1).LJ);
        creativeMobEvent.appendParam("is_diy_prop", aLambdaS15S1110000_17.z2 ? 1 : 0);
        creativeMobEvent.appendParam("sticker_type", aLambdaS15S1110000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS15S1110000_17 aLambdaS15S1110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_success", ObjectExtKt.toInt(aLambdaS15S1110000_17.z2));
        creativeMobEvent.appendParam("error_msg", aLambdaS15S1110000_17.s0);
        creativeMobEvent.appendParam("content_type", ((InterfaceC744940T3x) aLambdaS15S1110000_17.l1).getContentType());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS15S1110000_17.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((InterfaceC744940T3x) aLambdaS15S1110000_17.l1).getContentSource());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S1110000_17 aLambdaS15S1110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS15S1110000_17.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS15S1110000_17.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_method", aLambdaS15S1110000_17.s0);
        creativeMobEvent.appendParam("content_source", VideoEditPageMobHelper.LJII((VideoPublishEditModel) aLambdaS15S1110000_17.l1));
        creativeMobEvent.appendParam("content_type", VideoEditPageMobHelper.LJIIIIZZ((VideoPublishEditModel) aLambdaS15S1110000_17.l1));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS15S1110000_17.l1));
        creativeMobEvent.appendParam("music_id", ((VideoPublishEditModel) aLambdaS15S1110000_17.l1).getPublishMusicId());
        creativeMobEvent.appendParam("music_selected_from", ((VideoPublishEditModel) aLambdaS15S1110000_17.l1).getEditMusicModel().getMusicSelectedFrom());
        creativeMobEvent.appendParam("is_from_music_entrance", aLambdaS15S1110000_17.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS15S1110000_17 aLambdaS15S1110000_17, Object obj) {
        int i;
        String str;
        String str2;
        String str3;
        AISearchCoverModel aiSearchCoverModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair<Integer, Integer> pairLJIILJJIL = C0TEN.LJIILJJIL((PublishData) aLambdaS15S1110000_17.l1);
        int iIntValue = pairLJIILJJIL.getFirst().intValue();
        int iIntValue2 = pairLJIILJJIL.getSecond().intValue();
        creativeMobEvent.appendParam("creation_id", ((PublishData) aLambdaS15S1110000_17.l1).getCreationId());
        creativeMobEvent.appendParam("enter_from", aLambdaS15S1110000_17.s0);
        creativeMobEvent.appendParam("shoot_way", ((PublishData) aLambdaS15S1110000_17.l1).getMobData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("shoot_entrance", ((PublishData) aLambdaS15S1110000_17.l1).getMobData().getEditReportModel().getStoryShootEntrance());
        creativeMobEvent.appendParam("content_type", ((PublishData) aLambdaS15S1110000_17.l1).getMobData().getContentType());
        creativeMobEvent.appendParam("content_source", ((PublishData) aLambdaS15S1110000_17.l1).getMobData().getContentSource());
        creativeMobEvent.appendParam("enter_method", "click_cover");
        if (iIntValue + iIntValue2 > 1) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("photo_source", ((PublishData) aLambdaS15S1110000_17.l1).getMobData().getEditReportModel().getPhotoSource());
        if (aLambdaS15S1110000_17.z2) {
            str = "cover_choose";
        } else {
            str = "cover_edit";
        }
        creativeMobEvent.appendParam("click_btn_type", str);
        creativeMobEvent.appendParam("publish_content_type", ((PublishData) aLambdaS15S1110000_17.l1).getMobData().getContentType());
        C0T70.LIZ(1, creativeMobEvent, "is_infini", C718210Rzc.LIZIZ((PublishData) aLambdaS15S1110000_17.l1));
        PublishData publishData = (PublishData) aLambdaS15S1110000_17.l1;
        if (publishData instanceof CreationDataPublishData) {
            CoverImgModel coverImgModel = ((CreationDataPublishData) publishData).getCreationData().getPublishModel().getCoverImgModel();
            if (coverImgModel == null || (aiSearchCoverModel = coverImgModel.getAiSearchCoverModel()) == null || !Intrinsics.areEqual(aiSearchCoverModel.getHasAllResources(), Boolean.TRUE)) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            creativeMobEvent.appendParam("is_ai_cover", str3);
        }
        if (C0TEN.LJIILL((PublishData) aLambdaS15S1110000_17.l1)) {
            creativeMobEvent.appendParam("is_again_edit", ProfileManager.VERSION);
        } else {
            creativeMobEvent.appendParam("is_again_edit", "0");
        }
        if (((PublishData) aLambdaS15S1110000_17.l1).getPublishModel().isCoverImageEdited()) {
            str2 = "edit";
        } else {
            str2 = "add";
        }
        creativeMobEvent.appendParam("action_type", str2);
        creativeMobEvent.appendParam("is_note", C718210Rzc.LIZJ((PublishData) aLambdaS15S1110000_17.l1) ? 1 : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1110000_17(String str, boolean z, VideoPublishEditModel videoPublishEditModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = videoPublishEditModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1110000_17(EditInfoStickerConfigure editInfoStickerConfigure, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = editInfoStickerConfigure;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1110000_17(CreationData creationData, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = creationData;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1110000_17(boolean z, String str, InterfaceC744940T3x interfaceC744940T3x, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.s0 = str;
        this.l1 = interfaceC744940T3x;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1110000_17(String str, SubtitleWorker subtitleWorker, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = subtitleWorker;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1110000_17(String str, InfiniSubtitleWorkerComponent infiniSubtitleWorkerComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = infiniSubtitleWorkerComponent;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1110000_17(String str, EditInfoStickerConfigure editInfoStickerConfigure, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = editInfoStickerConfigure;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1110000_17(PublishData publishData, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = publishData;
        this.s0 = str;
        this.z2 = z;
    }
}
