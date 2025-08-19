package kotlin.jvm.internal;

import X.C1289670jYY;
import X.C701690RXo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData;
import com.ss.android.ugc.aweme.album.model.ChooseMediaState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS4S0112000_16 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0112000_16 aLambdaS4S0112000_16, Object obj) {
        ChooseMediaState setState = (ChooseMediaState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.selectMediaState, setState.unSelectMediaState, setState.previewMediaState, setState.changeLivePhotoState, setState.changeSlotLivePhotoState, setState.openedChooseMediaPage, setState.photoMediaList, setState.videoMediaList, setState.allMediaList, setState.previewNextBtnState, setState.previewNextBtnClickState, setState.previewNextBtnMediaState, setState.getPreviewDockerState().copy(aLambdaS4S0112000_16.i3, aLambdaS4S0112000_16.i2, (ArrayList) aLambdaS4S0112000_16.l0, aLambdaS4S0112000_16.z1), setState.previewDockerInitMediaList, setState.previewDockerAddMediaState, setState.previewDockerDelMediaState, setState.previewDockerSwapState, setState.previewSwapState, setState.previewSmartBtnState, setState.previewSmartBtnClickState, setState.mixVideoSelectState, setState.previewSmartBtnMediaState, setState.permissionState, setState.firstFrameState, setState.showDialogState, setState.previewNoteBtnMediaState, setState.previewNoteBtnClickState, setState.unSelectMultipleMediaState, setState.previewDockerDelMultipleMediaState, setState.editMediaModelState, setState.originPicState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0112000_16 aLambdaS4S0112000_16, Object obj) {
        String enterFrom;
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (ArraysKt___ArraysKt.contains(new String[]{"comment_album_panel", "comment_picture", "comment_publish_card", "comment_shoot_page", "comment_shoot_page_upload"}, ((VideoPublishEditModel) aLambdaS4S0112000_16.l0).getEditReportModel().getEnterFrom())) {
            enterFrom = ((VideoPublishEditModel) aLambdaS4S0112000_16.l0).getEditReportModel().getEnterFrom();
        } else {
            enterFrom = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS4S0112000_16.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS4S0112000_16.l0));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS4S0112000_16.l0));
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS4S0112000_16.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("pic_cnt", aLambdaS4S0112000_16.i2);
        creativeMobEvent.appendParam("pic_location", aLambdaS4S0112000_16.i3);
        if (aLambdaS4S0112000_16.z1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_auto", str);
        MobUtilsKt.LJJIJIL(creativeMobEvent, ((VideoPublishEditModel) aLambdaS4S0112000_16.l0).getCreation());
        if (VideoPublishEditModelExt.LJJJJJ((VideoPublishEditModel) aLambdaS4S0112000_16.l0)) {
            creativeMobEvent.appendParam("comment_enter_from", ((VideoPublishEditModel) aLambdaS4S0112000_16.l0).getEditReportModel().getCommentEnterFrom());
            creativeMobEvent.appendParam("comment_enter_method", ((VideoPublishEditModel) aLambdaS4S0112000_16.l0).getEditReportModel().getCommentEnterMethod());
        }
        MobUtilsKt.LJJJI((VideoPublishEditModel) aLambdaS4S0112000_16.l0, creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S0112000_16 aLambdaS4S0112000_16, Object obj) {
        String str;
        String musicId;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS4S0112000_16.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", VideoEditPageMobHelper.LJII((VideoPublishEditModel) aLambdaS4S0112000_16.l0));
        creativeMobEvent.appendParam("content_type", VideoEditPageMobHelper.LJIIIIZZ((VideoPublishEditModel) aLambdaS4S0112000_16.l0));
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS4S0112000_16.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", VideoEditPageMobHelper.LJIIJ((VideoPublishEditModel) aLambdaS4S0112000_16.l0));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS4S0112000_16.l0));
        if (aLambdaS4S0112000_16.z1) {
            str = "success";
        } else {
            str = "fail";
        }
        creativeMobEvent.appendParam("if_upload_frame", str);
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic == null || (musicId = aVMusic.getMusicId()) == null) {
            musicId = "";
        }
        creativeMobEvent.appendParam("music_id", musicId);
        creativeMobEvent.appendParam("is_merge_show", aLambdaS4S0112000_16.i3);
        creativeMobEvent.appendParam("is_merge_include", aLambdaS4S0112000_16.i2);
        if (VideoPublishEditModelExtKt.LJJLIIIJILLIZJL((VideoPublishEditModel) aLambdaS4S0112000_16.l0)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        creativeMobEvent.appendParam("merge_status", str2);
        MobUtilsKt.LJJIJLIJ((VideoPublishEditModel) aLambdaS4S0112000_16.l0, creativeMobEvent);
        creativeMobEvent.appendParam("from_group_id", C1289670jYY.LIZIZ());
        creativeMobEvent.appendParamIfNotNull("from_clip_id", ((VideoPublishEditModel) aLambdaS4S0112000_16.l0).getEditReportModel().getCoreTrackParams().get("from_clip_id"));
        creativeMobEvent.appendParamIfNotNull("from_material_id", ((VideoPublishEditModel) aLambdaS4S0112000_16.l0).getEditReportModel().getCoreTrackParams().get("from_material_id"));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0112000_16(VideoPublishEditModel videoPublishEditModel, int i, int i2, boolean z, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = videoPublishEditModel;
        this.i2 = i;
        this.i3 = i2;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0112000_16(VideoPublishEditModel videoPublishEditModel, boolean z, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = videoPublishEditModel;
        this.z1 = z;
        this.i3 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0112000_16(int i, int i2, int i3, ArrayList<CutSameVideoImageExtraData> arrayList, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.i3 = i;
        this.i2 = i2;
        this.l0 = i3;
        this.z1 = arrayList;
    }
}
