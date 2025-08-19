package kotlin.jvm.internal;

import X.C0GYJ;
import X.C701690RXo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.manager.VEImageBufferManager;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS12S1110000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S1110000_9 aLambdaS12S1110000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((C0GYJ) aLambdaS12S1110000_9.l1).LIZLLL());
        creativeMobEvent.appendParam("template_id", ((C0GYJ) aLambdaS12S1110000_9.l1).LIZJ().LJFF());
        creativeMobEvent.appendParam("status_msg", aLambdaS12S1110000_9.s0);
        creativeMobEvent.appendParam("is_in_white_list", Boolean.valueOf(aLambdaS12S1110000_9.z2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS12S1110000_9 aLambdaS12S1110000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_post_page");
        creativeMobEvent.appendParam("shoot_way", ((EditReportModel) aLambdaS12S1110000_9.l1).getShootWay());
        creativeMobEvent.appendParam("content_type", ((EditReportModel) aLambdaS12S1110000_9.l1).getContentType());
        creativeMobEvent.appendParam("content_source", ((EditReportModel) aLambdaS12S1110000_9.l1).getContentSource());
        creativeMobEvent.appendParam("creation_id", aLambdaS12S1110000_9.s0);
        creativeMobEvent.appendParam("has_content", aLambdaS12S1110000_9.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS12S1110000_9 aLambdaS12S1110000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_post_page");
        creativeMobEvent.appendParam("shoot_way", ((EditReportModel) aLambdaS12S1110000_9.l1).getShootWay());
        creativeMobEvent.appendParam("content_type", ((EditReportModel) aLambdaS12S1110000_9.l1).getContentType());
        creativeMobEvent.appendParam("content_source", ((EditReportModel) aLambdaS12S1110000_9.l1).getContentSource());
        creativeMobEvent.appendParam("creation_id", aLambdaS12S1110000_9.s0);
        creativeMobEvent.appendParam("has_content", aLambdaS12S1110000_9.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S1110000_9 aLambdaS12S1110000_9, Object obj) {
        String musicId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[6];
        VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
        pairArr[0] = TuplesKt.to("update_status", String.valueOf(aLambdaS12S1110000_9.z2 ? 1 : 0));
        pairArr[1] = TuplesKt.to("action_type", "save");
        String creationId = ((VideoPublishEditModel) aLambdaS12S1110000_9.l1).getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        pairArr[2] = TuplesKt.to("comment_id", creationId);
        pairArr[3] = TuplesKt.to("pic_count", String.valueOf(((VideoPublishEditModel) aLambdaS12S1110000_9.l1).getImageAlbumData().getImageAlbumItems().size()));
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic == null || (musicId = aVMusic.getMusicId()) == null) {
            musicId = "";
        }
        pairArr[4] = TuplesKt.to("music_id", musicId);
        String str2 = aLambdaS12S1110000_9.s0;
        if (str2 != null) {
            str = str2;
        }
        pairArr[5] = TuplesKt.to("error_msg", str);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS12S1110000_9 aLambdaS12S1110000_9, Object obj) {
        String shootWay;
        String str;
        String creationId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", !aLambdaS12S1110000_9.z2 ? 1 : 0);
        EditReportModel editReportModel = ((CreationData) aLambdaS12S1110000_9.l1).getEditReportModel();
        String str2 = "";
        if (editReportModel == null || (shootWay = editReportModel.getShootWay()) == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        String strLJJIL = CreationReviewerExtKt.LJJIL((CreationData) aLambdaS12S1110000_9.l1);
        if (strLJJIL == null) {
            strLJJIL = "";
        }
        creativeMobEvent.appendParam("content_type", strLJJIL);
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS12S1110000_9.l1));
        EditContextModel editContextModel = ((CreationData) aLambdaS12S1110000_9.l1).getEditContextModel();
        if (editContextModel != null && (creationId = editContextModel.getCreationId()) != null) {
            str2 = creationId;
        }
        creativeMobEvent.appendParam("creation_id", str2);
        creativeMobEvent.appendParam("draft_type", CreationReviewerExtKt.LJJJJI((CreationData) aLambdaS12S1110000_9.l1));
        String str3 = "0";
        if (((CreationData) aLambdaS12S1110000_9.l1).fromDraft()) {
            str = ProfileManager.VERSION;
        } else if (!((CreationData) aLambdaS12S1110000_9.l1).fromDraft()) {
            str = "0";
        } else {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        creativeMobEvent.appendParam("is_from_draft", str);
        if (((CreationData) aLambdaS12S1110000_9.l1).realFromDraft()) {
            str3 = ProfileManager.VERSION;
        } else if (((CreationData) aLambdaS12S1110000_9.l1).realFromDraft()) {
            str3 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        creativeMobEvent.appendParam("is_real_from_draft", str3);
        creativeMobEvent.appendParam("failed_reason", aLambdaS12S1110000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS12S1110000_9 aLambdaS12S1110000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ((VideoPublishEditModel) aLambdaS12S1110000_9.l1);
        int iIntValue = pairLJJLIIIJ.getFirst().intValue();
        int iIntValue2 = pairLJJLIIIJ.getSecond().intValue();
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS12S1110000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", aLambdaS12S1110000_9.s0);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS12S1110000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("shoot_entrance", ((VideoPublishEditModel) aLambdaS12S1110000_9.l1).getEditReportModel().getStoryShootEntrance());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS12S1110000_9.l1));
        creativeMobEvent.appendParam("content_source", ((VideoPublishEditModel) aLambdaS12S1110000_9.l1).getEditReportModel().getContentSource());
        int i = 1;
        if (iIntValue + iIntValue2 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("photo_source", ((VideoPublishEditModel) aLambdaS12S1110000_9.l1).getEditReportModel().getPhotoSource());
        if (aLambdaS12S1110000_9.z2) {
            creativeMobEvent.appendParam("is_adjusted", ((VideoPublishEditModel) aLambdaS12S1110000_9.l1).getHasCoverChanged() ? 1 : 0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1110000_9(boolean z, VideoPublishEditModel videoPublishEditModel, String str, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = videoPublishEditModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1110000_9(boolean z, CreationData creationData, String str, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = creationData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1110000_9(EditReportModel editReportModel, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = editReportModel;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1110000_9(C0GYJ c0gyj, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0gyj;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1110000_9(VideoPublishEditModel videoPublishEditModel, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoPublishEditModel;
        this.s0 = str;
        this.z2 = z;
    }
}
