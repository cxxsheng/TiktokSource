package kotlin.jvm.internal;

import X.C687130Qqa;
import android.view.View;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitorAddParamHelperKt;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAbstractSlidesMusicBeatStrategy;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniPhotosMusicBeatStrategy;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniPublishPhotosMusicBeatStrategy;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS14S1110000_16 extends Lambda implements Function1 {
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
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S1110000_16 aLambdaS14S1110000_16, Object obj) {
        Integer numValueOf;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("trace", aLambdaS14S1110000_16.s0);
        creativeMobEvent.appendParam("is_sync", Boolean.valueOf(aLambdaS14S1110000_16.z2));
        ShortVideoContext shortVideoContext = ((AwemeRecordControlComponent) aLambdaS14S1110000_16.l1).getShortVideoContext();
        if (shortVideoContext != null) {
            numValueOf = Integer.valueOf(shortVideoContext.x2);
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("shoot_mode", numValueOf);
        PerfStepMonitorAddParamHelperKt.LJFF(creativeMobEvent, ((AwemeRecordControlComponent) aLambdaS14S1110000_16.l1).getShortVideoContext());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS14S1110000_16 aLambdaS14S1110000_16, Object obj) {
        C687130Qqa setState = (C687130Qqa) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C687130Qqa.LIZ(setState, null, null, null, null, new UIEvent(new Triple(aLambdaS14S1110000_16.s0, Boolean.valueOf(aLambdaS14S1110000_16.z2), (View) aLambdaS14S1110000_16.l1)), MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS14S1110000_16 aLambdaS14S1110000_16, Object obj) {
        C687130Qqa setState = (C687130Qqa) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C687130Qqa.LIZ(setState, null, new UIEvent(new Triple(aLambdaS14S1110000_16.s0, Boolean.valueOf(aLambdaS14S1110000_16.z2), (View) aLambdaS14S1110000_16.l1)), null, null, null, 991);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S1110000_16 aLambdaS14S1110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tab_name", aLambdaS14S1110000_16.s0);
        if (aLambdaS14S1110000_16.z2) {
            str = "outer";
        } else {
            str = "inner";
        }
        creativeMobEvent.appendParam("change_type", str);
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS14S1110000_16.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((ShortVideoContext) aLambdaS14S1110000_16.l1).getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("enter_method", ((ShortVideoContext) aLambdaS14S1110000_16.l1).getEditReportModel().getEnterMethod());
        creativeMobEvent.appendParam("shoot_enter_from", ((ShortVideoContext) aLambdaS14S1110000_16.l1).getEditReportModel().getShootEnterFrom());
        creativeMobEvent.appendParam("shoot_enter_method", ((ShortVideoContext) aLambdaS14S1110000_16.l1).getEditReportModel().getShootEnterMethod());
        creativeMobEvent.appendParam("shoot_entrance", ((ShortVideoContext) aLambdaS14S1110000_16.l1).getEditReportModel().getShootEntrance());
        creativeMobEvent.appendParam("plus_icon_type", ((ShortVideoContext) aLambdaS14S1110000_16.l1).d5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS14S1110000_16 aLambdaS14S1110000_16, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((InfiniAbstractSlidesMusicBeatStrategy) aLambdaS14S1110000_16.l1).LIZLLL.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((InfiniAbstractSlidesMusicBeatStrategy) aLambdaS14S1110000_16.l1).LIZLLL.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniAbstractSlidesMusicBeatStrategy) aLambdaS14S1110000_16.l1).LIZLLL));
        creativeMobEvent.appendParam("is_multi_content", 1);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniAbstractSlidesMusicBeatStrategy) aLambdaS14S1110000_16.l1).LIZLLL));
        creativeMobEvent.appendParam("pic_cnt", ((InfiniAbstractSlidesMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJII.getData().getPackData().size());
        creativeMobEvent.appendParam("music_id", ((InfiniAbstractSlidesMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJII.getData().getAudioData().getMusicId());
        creativeMobEvent.appendParam("shoot_entrance", ((InfiniAbstractSlidesMusicBeatStrategy) aLambdaS14S1110000_16.l1).LIZLLL.getEditReportModel().getStoryShootEntrance());
        creativeMobEvent.appendParam("upload_type", "multiple_content");
        if (aLambdaS14S1110000_16.z2) {
            str = "on";
        } else {
            str = "off";
        }
        creativeMobEvent.appendParam("sync_mode", str);
        creativeMobEvent.appendParam("content_duration_ms", 0);
        creativeMobEvent.appendParam("local_time_ms", System.currentTimeMillis());
        if (aLambdaS14S1110000_16.z2) {
            str2 = "sync_on";
        } else {
            str2 = "sync_off";
        }
        creativeMobEvent.appendParam("to_status", str2);
        creativeMobEvent.appendParam("is_draft", Boolean.valueOf(((InfiniAbstractSlidesMusicBeatStrategy) aLambdaS14S1110000_16.l1).LIZLLL.fromDraft()));
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS14S1110000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS14S1110000_16 aLambdaS14S1110000_16, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((InfiniPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJI.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((InfiniPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJI.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJI));
        creativeMobEvent.appendParam("is_multi_content", 1);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJI));
        creativeMobEvent.appendParam("mix_type", UGCMonitor.TYPE_PHOTO);
        creativeMobEvent.appendParam("pic_cnt", ((InfiniPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJIIIZ.getData().getPackData().size());
        creativeMobEvent.appendParam("music_id", ((InfiniPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJIIIZ.getData().getAudioData().getMusicId());
        creativeMobEvent.appendParam("shoot_entrance", ((InfiniPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJI.getEditReportModel().getStoryShootEntrance());
        creativeMobEvent.appendParam("upload_type", "multiple_content");
        if (aLambdaS14S1110000_16.z2) {
            str = "on";
        } else {
            str = "off";
        }
        creativeMobEvent.appendParam("sync_mode", str);
        creativeMobEvent.appendParam("content_duration_ms", 0);
        creativeMobEvent.appendParam("local_time_ms", System.currentTimeMillis());
        if (aLambdaS14S1110000_16.z2) {
            str2 = "sync_on";
        } else {
            str2 = "sync_off";
        }
        creativeMobEvent.appendParam("to_status", str2);
        creativeMobEvent.appendParam("is_draft", Boolean.valueOf(((InfiniPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJI.fromDraft()));
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS14S1110000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS14S1110000_16 aLambdaS14S1110000_16, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((InfiniPublishPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LIZLLL.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((InfiniPublishPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LIZLLL.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniPublishPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LIZLLL));
        creativeMobEvent.appendParam("is_multi_content", 1);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniPublishPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LIZLLL));
        creativeMobEvent.appendParam("mix_type", UGCMonitor.TYPE_PHOTO);
        creativeMobEvent.appendParam("pic_cnt", ((InfiniPublishPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LIZLLL.getEditorData().getPackData().size());
        creativeMobEvent.appendParam("music_id", ((InfiniPublishPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LIZLLL.getEditorData().getAudioData().getMusicId());
        creativeMobEvent.appendParam("shoot_entrance", ((InfiniPublishPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LIZLLL.getEditReportModel().getStoryShootEntrance());
        creativeMobEvent.appendParam("upload_type", "multiple_content");
        if (aLambdaS14S1110000_16.z2) {
            str = "on";
        } else {
            str = "off";
        }
        creativeMobEvent.appendParam("sync_mode", str);
        creativeMobEvent.appendParam("content_duration_ms", 0);
        creativeMobEvent.appendParam("local_time_ms", System.currentTimeMillis());
        if (aLambdaS14S1110000_16.z2) {
            str2 = "sync_on";
        } else {
            str2 = "sync_off";
        }
        creativeMobEvent.appendParam("to_status", str2);
        creativeMobEvent.appendParam("is_draft", Boolean.valueOf(((InfiniPublishPhotosMusicBeatStrategy) aLambdaS14S1110000_16.l1).LIZLLL.fromDraft()));
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS14S1110000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS14S1110000_16 aLambdaS14S1110000_16, Object obj) {
        String musicId;
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((InfiniStableMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((InfiniStableMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJ.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniStableMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJ));
        creativeMobEvent.appendParam("is_multi_content", 1);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniStableMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJ));
        AVMusic music = ((InfiniStableMusicBeatStrategy) aLambdaS14S1110000_16.l1).LIZLLL.getMusic();
        if (music != null) {
            musicId = music.getMusicId();
        } else {
            musicId = null;
        }
        creativeMobEvent.appendParam("music_id", musicId);
        creativeMobEvent.appendParam("shoot_entrance", ((InfiniStableMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJ.getEditReportModel().getStoryShootEntrance());
        creativeMobEvent.appendParam("upload_type", "multiple_content");
        if (aLambdaS14S1110000_16.z2) {
            str = "on";
        } else {
            str = "off";
        }
        creativeMobEvent.appendParam("sync_mode", str);
        creativeMobEvent.appendParam("content_duration_ms", 0);
        creativeMobEvent.appendParam("local_time_ms", System.currentTimeMillis());
        if (aLambdaS14S1110000_16.z2) {
            str2 = "sync_on";
        } else {
            str2 = "sync_off";
        }
        creativeMobEvent.appendParam("to_status", str2);
        creativeMobEvent.appendParam("is_draft", Boolean.valueOf(((InfiniStableMusicBeatStrategy) aLambdaS14S1110000_16.l1).LJ.fromDraft()));
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS14S1110000_16.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1110000_16(InfiniPhotosMusicBeatStrategy infiniPhotosMusicBeatStrategy, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniPhotosMusicBeatStrategy;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1110000_16(String str, boolean z, ShortVideoContext shortVideoContext, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = shortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1110000_16(InfiniPublishPhotosMusicBeatStrategy infiniPublishPhotosMusicBeatStrategy, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniPublishPhotosMusicBeatStrategy;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1110000_16(String str, boolean z, View view, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1110000_16(InfiniAbstractSlidesMusicBeatStrategy infiniAbstractSlidesMusicBeatStrategy, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniAbstractSlidesMusicBeatStrategy;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1110000_16(InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniStableMusicBeatStrategy;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1110000_16(String str, boolean z, AwemeRecordControlComponent awemeRecordControlComponent, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = awemeRecordControlComponent;
    }
}
