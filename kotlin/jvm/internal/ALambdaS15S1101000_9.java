package kotlin.jvm.internal;

import X.C0GT8;
import X.C2024007pb;
import X.C427770GjE;
import X.C703410Rbk;
import X.C711530Roq;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelMobComponent;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS15S1101000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S1101000_9 aLambdaS15S1101000_9, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS15S1101000_9(aLambdaS15S1101000_9.s0, (TEImageFactory.ImageInfo) aLambdaS15S1101000_9.l1, aLambdaS15S1101000_9.i2, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS15S1101000_9 aLambdaS15S1101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        StickerPanelMobComponent stickerPanelMobComponent = (StickerPanelMobComponent) aLambdaS15S1101000_9.l1;
        creativeMobEvent.appendParam("shoot_way", ((BaseShortVideoContext) stickerPanelMobComponent.d.getValue(stickerPanelMobComponent, StickerPanelMobComponent.k[0])).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("tab_name", aLambdaS15S1101000_9.s0);
        creativeMobEvent.appendParam("impr_position", aLambdaS15S1101000_9.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS15S1101000_9 aLambdaS15S1101000_9, Object obj) {
        C0GT8 setState = (C0GT8) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GT8.LIZ(setState, null, null, false, null, null, new C2024007pb(aLambdaS15S1101000_9.s0, (List) aLambdaS15S1101000_9.l1, Integer.valueOf(aLambdaS15S1101000_9.i2)), 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S1101000_9 aLambdaS15S1101000_9, Object obj) {
        int iLIZ;
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setType(InfiniResourceMode.IMAGE);
        clip.setFileUrl(aLambdaS15S1101000_9.s0);
        clip.setFileUri(aLambdaS15S1101000_9.s0);
        clip.setOriginWidth(((TEImageFactory.ImageInfo) aLambdaS15S1101000_9.l1).getWidth());
        clip.setOriginHeight(((TEImageFactory.ImageInfo) aLambdaS15S1101000_9.l1).getHeight());
        clip.setOriginRotation(((TEImageFactory.ImageInfo) aLambdaS15S1101000_9.l1).getRotation());
        if (aLambdaS15S1101000_9.i2 > 1) {
            iLIZ = (int) (C703410Rbk.LIZ() * 1000);
        } else {
            iLIZ = 5000;
        }
        clip.setDuration(iLIZ);
        clip.setEndTime(clip.getDuration());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS15S1101000_9 aLambdaS15S1101000_9, Object obj) {
        String shootEnterFrom;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("extra_msg", aLambdaS15S1101000_9.s0);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS15S1101000_9.l1));
        creativeMobEvent.appendParam("aweme_type", CreationReviewerExtKt.LJJIJIL((CreationData) aLambdaS15S1101000_9.l1));
        EditReportModel editReportModel = ((CreationData) aLambdaS15S1101000_9.l1).getEditReportModel();
        String enterFrom = null;
        if (editReportModel != null) {
            shootEnterFrom = editReportModel.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootEnterFrom);
        EditReportModel editReportModel2 = ((CreationData) aLambdaS15S1101000_9.l1).getEditReportModel();
        if (editReportModel2 != null) {
            enterFrom = editReportModel2.getEnterFrom();
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("status_code", aLambdaS15S1101000_9.i2);
        UploadFrameMonitorHelper.LIZ(creativeMobEvent, (CreationData) aLambdaS15S1101000_9.l1, "av_extra_text_frame");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS15S1101000_9 aLambdaS15S1101000_9, Object obj) {
        Integer numValueOf;
        List<ImageEditBean> imageAlbumItems;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", aLambdaS15S1101000_9.s0);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("aweme_type", aLambdaS15S1101000_9.i2);
        creativeMobEvent.appendParam("is_self_video", 1);
        ImageAlbumData imageAlbumData = ((VideoPublishEditModel) aLambdaS15S1101000_9.l1).getImageAlbumData();
        if (imageAlbumData != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null) {
            numValueOf = Integer.valueOf(imageAlbumItems.size());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("pic_cnt", numValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS15S1101000_9 aLambdaS15S1101000_9, Object obj) {
        Integer numValueOf;
        List<ImageEditBean> imageAlbumItems;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", aLambdaS15S1101000_9.s0);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("aweme_type", aLambdaS15S1101000_9.i2);
        creativeMobEvent.appendParam("is_self_video", 1);
        ImageAlbumData imageAlbumData = ((VideoPublishEditModel) aLambdaS15S1101000_9.l1).getImageAlbumData();
        if (imageAlbumData != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null) {
            numValueOf = Integer.valueOf(imageAlbumItems.size());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("pic_cnt", numValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS15S1101000_9 aLambdaS15S1101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS15S1101000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS15S1101000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("draft_id", ((VideoPublishEditModel) aLambdaS15S1101000_9.l1).getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS15S1101000_9.l1));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS15S1101000_9.l1));
        creativeMobEvent.appendParam("tab_name", VideoPublishEditModelExtKt.LJJJLZIJ((VideoPublishEditModel) aLambdaS15S1101000_9.l1));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS15S1101000_9.l1));
        creativeMobEvent.appendParam("click_type", aLambdaS15S1101000_9.s0);
        creativeMobEvent.appendParam("is_edited", aLambdaS15S1101000_9.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS15S1101000_9 aLambdaS15S1101000_9, Object obj) {
        String strLJIL;
        Integer numValueOf;
        String shootEnterFrom;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("extra_msg", aLambdaS15S1101000_9.s0);
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS15S1101000_9.l1;
        String enterFrom = null;
        if (videoPublishEditModel != null) {
            strLJIL = VideoPublishEditModelExtKt.LJIL(videoPublishEditModel);
        } else {
            strLJIL = null;
        }
        creativeMobEvent.appendParam("content_type", strLJIL);
        VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) aLambdaS15S1101000_9.l1;
        if (videoPublishEditModel2 != null) {
            numValueOf = Integer.valueOf(VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel2));
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("aweme_type", numValueOf);
        VideoPublishEditModel videoPublishEditModel3 = (VideoPublishEditModel) aLambdaS15S1101000_9.l1;
        if (videoPublishEditModel3 != null && (editReportModel2 = videoPublishEditModel3.getEditReportModel()) != null) {
            shootEnterFrom = editReportModel2.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootEnterFrom);
        VideoPublishEditModel videoPublishEditModel4 = (VideoPublishEditModel) aLambdaS15S1101000_9.l1;
        if (videoPublishEditModel4 != null && (editReportModel = videoPublishEditModel4.getEditReportModel()) != null) {
            enterFrom = editReportModel.getEnterFrom();
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("status_code", aLambdaS15S1101000_9.i2);
        UploadFrameMonitorHelper.LIZ(creativeMobEvent, (VideoPublishEditModel) aLambdaS15S1101000_9.l1, "av_extra_audio_frame");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS15S1101000_9 aLambdaS15S1101000_9, Object obj) {
        String shootEnterFrom;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("extra_msg", aLambdaS15S1101000_9.s0);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS15S1101000_9.l1));
        creativeMobEvent.appendParam("aweme_type", CreationReviewerExtKt.LJJIJIL((CreationData) aLambdaS15S1101000_9.l1));
        EditReportModel editReportModel = ((CreationData) aLambdaS15S1101000_9.l1).getEditReportModel();
        String enterFrom = null;
        if (editReportModel != null) {
            shootEnterFrom = editReportModel.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootEnterFrom);
        EditReportModel editReportModel2 = ((CreationData) aLambdaS15S1101000_9.l1).getEditReportModel();
        if (editReportModel2 != null) {
            enterFrom = editReportModel2.getEnterFrom();
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("status_code", aLambdaS15S1101000_9.i2);
        UploadFrameMonitorHelper.LIZ(creativeMobEvent, (CreationData) aLambdaS15S1101000_9.l1, "av_extra_audio_frame");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS15S1101000_9 aLambdaS15S1101000_9, Object obj) {
        String strLJJIL;
        Integer numValueOf;
        String shootEnterFrom;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("extra_msg", aLambdaS15S1101000_9.s0);
        CreationData creationData = (CreationData) aLambdaS15S1101000_9.l1;
        String enterFrom = null;
        if (creationData != null) {
            strLJJIL = CreationReviewerExtKt.LJJIL(creationData);
        } else {
            strLJJIL = null;
        }
        creativeMobEvent.appendParam("content_type", strLJJIL);
        CreationData creationData2 = (CreationData) aLambdaS15S1101000_9.l1;
        if (creationData2 != null) {
            numValueOf = Integer.valueOf(CreationReviewerExtKt.LJJIJIL(creationData2));
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("aweme_type", numValueOf);
        CreationData creationData3 = (CreationData) aLambdaS15S1101000_9.l1;
        if (creationData3 != null && (editReportModel2 = creationData3.getEditReportModel()) != null) {
            shootEnterFrom = editReportModel2.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootEnterFrom);
        CreationData creationData4 = (CreationData) aLambdaS15S1101000_9.l1;
        if (creationData4 != null && (editReportModel = creationData4.getEditReportModel()) != null) {
            enterFrom = editReportModel.getEnterFrom();
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("status_code", aLambdaS15S1101000_9.i2);
        UploadFrameMonitorHelper.LIZ(creativeMobEvent, (CreationData) aLambdaS15S1101000_9.l1, "av_extra_audio_frame");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS15S1101000_9 aLambdaS15S1101000_9, Object obj) {
        String strLJIL;
        Integer numValueOf;
        String shootEnterFrom;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("extra_msg", aLambdaS15S1101000_9.s0);
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS15S1101000_9.l1;
        String enterFrom = null;
        if (videoPublishEditModel != null) {
            strLJIL = VideoPublishEditModelExtKt.LJIL(videoPublishEditModel);
        } else {
            strLJIL = null;
        }
        creativeMobEvent.appendParam("content_type", strLJIL);
        VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) aLambdaS15S1101000_9.l1;
        if (videoPublishEditModel2 != null) {
            numValueOf = Integer.valueOf(VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel2));
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("aweme_type", numValueOf);
        VideoPublishEditModel videoPublishEditModel3 = (VideoPublishEditModel) aLambdaS15S1101000_9.l1;
        if (videoPublishEditModel3 != null && (editReportModel2 = videoPublishEditModel3.getEditReportModel()) != null) {
            shootEnterFrom = editReportModel2.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootEnterFrom);
        VideoPublishEditModel videoPublishEditModel4 = (VideoPublishEditModel) aLambdaS15S1101000_9.l1;
        if (videoPublishEditModel4 != null && (editReportModel = videoPublishEditModel4.getEditReportModel()) != null) {
            enterFrom = editReportModel.getEnterFrom();
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("status_code", aLambdaS15S1101000_9.i2);
        UploadFrameMonitorHelper.LIZ(creativeMobEvent, (VideoPublishEditModel) aLambdaS15S1101000_9.l1, "av_extra_text_frame");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS15S1101000_9 aLambdaS15S1101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS15S1101000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS15S1101000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", C427770GjE.LIZ((CreationData) aLambdaS15S1101000_9.l1, "content_source"));
        creativeMobEvent.appendParam("content_type", C427770GjE.LIZ((CreationData) aLambdaS15S1101000_9.l1, "content_type"));
        C711530Roq mediaCount = ((CreationData) aLambdaS15S1101000_9.l1).getEditorData().getMediaCount();
        creativeMobEvent.appendParam("pic_cnt", mediaCount.LIZIZ);
        creativeMobEvent.appendParam("video_cnt", mediaCount.LIZ);
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ((CreationData) aLambdaS15S1101000_9.l1));
        creativeMobEvent.appendParam("to_status", aLambdaS15S1101000_9.s0);
        creativeMobEvent.appendParam("video_duration", String.valueOf(aLambdaS15S1101000_9.i2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1101000_9(CreationData creationData, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = creationData;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1101000_9(StickerPanelMobComponent stickerPanelMobComponent, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = stickerPanelMobComponent;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1101000_9(VideoPublishEditModel videoPublishEditModel, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = videoPublishEditModel;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1101000_9(String str, int i, VideoPublishEditModel videoPublishEditModel, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.l1 = videoPublishEditModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S1101000_9(String str, String str2, List<String> list, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = str2;
        this.i2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1101000_9(String str, CreationData creationData, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = creationData;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1101000_9(String str, TEImageFactory.ImageInfo imageInfo, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = imageInfo;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1101000_9(String str, VideoPublishEditModel videoPublishEditModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = videoPublishEditModel;
        this.i2 = i;
    }
}
