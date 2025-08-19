package kotlin.jvm.internal;

import X.C1G4K;
import X.C679170Qdk;
import X.C739690StA;
import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.album.model.ChooseMediaState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyBuriedInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.ThemeMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.gamora.editor.music.EditMusicScene;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public class ALambdaS18S1101000_16 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1101000_16(String str, CreationData creationData, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = creationData;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1101000_16(String str, EditMusicScene editMusicScene, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = editMusicScene;
        this.i2 = i;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S1101000_16 aLambdaS18S1101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJI = ImageAdjustMobClick.LJI(aLambdaS18S1101000_16.i2, (VideoPublishEditModel) aLambdaS18S1101000_16.l1);
        eventMapBuilderLJI.appendParam("original_ratio", aLambdaS18S1101000_16.s0);
        creativeMobEvent.appendParam(eventMapBuilderLJI.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S1101000_16 aLambdaS18S1101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJII = ImageAdjustMobClick.LJII((CreationData) aLambdaS18S1101000_16.l1, aLambdaS18S1101000_16.i2);
        eventMapBuilderLJII.appendParam("original_ratio", aLambdaS18S1101000_16.s0);
        creativeMobEvent.appendParam(eventMapBuilderLJII.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS18S1101000_16 aLambdaS18S1101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("beautify_used", aLambdaS18S1101000_16.i2);
        creativeMobEvent.appendParam("is_composer", ((ComposerBeautyBuriedInfo) aLambdaS18S1101000_16.l1).getModeChosen());
        creativeMobEvent.appendParam("beautify_info", aLambdaS18S1101000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS18S1101000_16 aLambdaS18S1101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ThemeMobHelper.LIZIZ((ShortVideoContext) aLambdaS18S1101000_16.l1);
        eventMapBuilderLIZIZ.appendParam("order", aLambdaS18S1101000_16.i2);
        eventMapBuilderLIZIZ.appendParam("concept_name", aLambdaS18S1101000_16.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS18S1101000_16 aLambdaS18S1101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ThemeMobHelper.LIZIZ((ShortVideoContext) aLambdaS18S1101000_16.l1);
        eventMapBuilderLIZIZ.appendParam("order", aLambdaS18S1101000_16.i2);
        eventMapBuilderLIZIZ.appendParam("concept_name", aLambdaS18S1101000_16.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS18S1101000_16 aLambdaS18S1101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((C679170Qdk) aLambdaS18S1101000_16.l1).LIZIZ.F);
        creativeMobEvent.appendParam("shoot_way", ((C679170Qdk) aLambdaS18S1101000_16.l1).LIZIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("prop_id", aLambdaS18S1101000_16.s0);
        creativeMobEvent.appendParam("is_default_prop_used", aLambdaS18S1101000_16.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS18S1101000_16 aLambdaS18S1101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("volume_bar", aLambdaS18S1101000_16.s0);
        creativeMobEvent.appendParam("shoot_way", ((EditMusicScene) aLambdaS18S1101000_16.l1).LLJLIL().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((EditMusicScene) aLambdaS18S1101000_16.l1).LLJLIL().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(((EditMusicScene) aLambdaS18S1101000_16.l1).LLJLIL()));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(((EditMusicScene) aLambdaS18S1101000_16.l1).LLJLIL()));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL(((EditMusicScene) aLambdaS18S1101000_16.l1).LLJLIL()));
        creativeMobEvent.appendParam("volume_cnt", aLambdaS18S1101000_16.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS18S1101000_16 aLambdaS18S1101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = StickPointMobEventHelper.LIZ();
        eventMapBuilderLIZ.appendParam("content_source", "upload");
        eventMapBuilderLIZ.appendParam("content_type", "sound_sync");
        eventMapBuilderLIZ.appendParam("music_id", ((AVMusic) aLambdaS18S1101000_16.l1).getMusicId());
        eventMapBuilderLIZ.appendParam("music_show_rank", aLambdaS18S1101000_16.i2 + 1);
        eventMapBuilderLIZ.appendParam("music_rec_type", "");
        eventMapBuilderLIZ.appendParam("tab_name", aLambdaS18S1101000_16.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS18S1101000_16 aLambdaS18S1101000_16, Object obj) {
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", aLambdaS18S1101000_16.s0);
        C1G4K.LIZ((CreationData) aLambdaS18S1101000_16.l1, creativeMobEvent);
        EditReportModel editReportModel = ((CreationData) aLambdaS18S1101000_16.l1).getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        MobUtilsKt.LJJIJL(creativeMobEvent, editReportModel, CreationReviewerExtKt.LJJIL((CreationData) aLambdaS18S1101000_16.l1));
        if (((CreationData) aLambdaS18S1101000_16.l1).getEditorData().getPackData().size() > 1) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("pic_location", aLambdaS18S1101000_16.i2 + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS18S1101000_16 aLambdaS18S1101000_16, Object obj) {
        ChooseMediaState setState = (ChooseMediaState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectMediaState, setState.unSelectMediaState, setState.previewMediaState, setState.changeLivePhotoState, setState.changeSlotLivePhotoState, setState.openedChooseMediaPage, setState.photoMediaList, setState.videoMediaList, setState.allMediaList, setState.getPreviewNextBtnState().copy(aLambdaS18S1101000_16.s0, ((Ref.BooleanRef) aLambdaS18S1101000_16.l1).element, aLambdaS18S1101000_16.i2), setState.previewNextBtnClickState, setState.previewNextBtnMediaState, setState.previewDockerState, setState.previewDockerInitMediaList, setState.previewDockerAddMediaState, setState.previewDockerDelMediaState, setState.previewDockerSwapState, setState.previewSwapState, setState.previewSmartBtnState, setState.previewSmartBtnClickState, setState.mixVideoSelectState, setState.previewSmartBtnMediaState, setState.permissionState, setState.firstFrameState, setState.showDialogState, setState.previewNoteBtnMediaState, setState.previewNoteBtnClickState, setState.unSelectMultipleMediaState, setState.previewDockerDelMultipleMediaState, setState.editMediaModelState, setState.originPicState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS18S1101000_16 aLambdaS18S1101000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS18S1101000_16.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS18S1101000_16.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS18S1101000_16.l1));
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS18S1101000_16.l1));
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS18S1101000_16.l1));
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS18S1101000_16.l1));
        creativeMobEvent.appendParam("music_selected_from", ((VideoPublishEditModel) aLambdaS18S1101000_16.l1).getMusicOrigin());
        C739690StA.LIZIZ((VideoPublishEditModel) aLambdaS18S1101000_16.l1, creativeMobEvent);
        creativeMobEvent.appendParam("volume_track", aLambdaS18S1101000_16.s0);
        creativeMobEvent.appendParam("volume_cnt", aLambdaS18S1101000_16.i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1101000_16(int i, ComposerBeautyBuriedInfo composerBeautyBuriedInfo, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = composerBeautyBuriedInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1101000_16(CreationData creationData, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = creationData;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1101000_16(VideoPublishEditModel videoPublishEditModel, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = videoPublishEditModel;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1101000_16(AVMusic aVMusic, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = aVMusic;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1101000_16(ShortVideoContext shortVideoContext, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = shortVideoContext;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1101000_16(C679170Qdk c679170Qdk, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c679170Qdk;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1101000_16(VideoPublishEditModel videoPublishEditModel, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = videoPublishEditModel;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1101000_16(String str, Ref.BooleanRef booleanRef, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = booleanRef;
        this.i2 = i;
    }
}
