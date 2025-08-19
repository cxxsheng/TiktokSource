package kotlin.jvm.internal;

import X.C0GPA;
import X.C500380Jd3;
import X.C677720QbP;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelMobComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS4S2101000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS4S2101000_9 aLambdaS4S2101000_9, Object obj) {
        C0GPA setState = (C0GPA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GPA.LIZ(setState, (AiPortraitModelStruct) aLambdaS4S2101000_9.l2, aLambdaS4S2101000_9.i3, false, aLambdaS4S2101000_9.s0, aLambdaS4S2101000_9.s1, 20);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S2101000_9 aLambdaS4S2101000_9, Object obj) {
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Effect effect = (Effect) aLambdaS4S2101000_9.l2;
        if (effect == null || (effectId = effect.getEffectId()) == null) {
            effectId = "effect_is_null";
        }
        creativeMobEvent.appendParam("effect_id", effectId);
        creativeMobEvent.appendParam("url", aLambdaS4S2101000_9.s1);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS4S2101000_9.s0);
        creativeMobEvent.appendParam("valid", aLambdaS4S2101000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS4S2101000_9 aLambdaS4S2101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("search_keyword", aLambdaS4S2101000_9.s1);
        creativeMobEvent.appendParam("to_user_id", ((User) aLambdaS4S2101000_9.l2).getUid());
        creativeMobEvent.appendParam("impr_id", aLambdaS4S2101000_9.s0);
        creativeMobEvent.appendParam("impr_position", aLambdaS4S2101000_9.i3);
        creativeMobEvent.appendParam("relation_tag", ((User) aLambdaS4S2101000_9.l2).getFollowStatus());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS4S2101000_9 aLambdaS4S2101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS4S2101000_9.s0);
        creativeMobEvent.appendParam("is_delete_status", aLambdaS4S2101000_9.i3);
        creativeMobEvent.appendParam("tab_name", aLambdaS4S2101000_9.s1);
        Integer num = (Integer) aLambdaS4S2101000_9.l2;
        if (num != null) {
            creativeMobEvent.appendParam("role_cnt", num.intValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S2101000_9 aLambdaS4S2101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_note", CreationReviewerExtKt.LLLZ((CreationData) aLambdaS4S2101000_9.l2) ? 1 : 0);
        String str = aLambdaS4S2101000_9.s1;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, str);
        creativeMobEvent.appendParam("position_cnt", aLambdaS4S2101000_9.i3);
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS4S2101000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS4S2101000_9.l2));
        String str2 = aLambdaS4S2101000_9.s0;
        if (str2 == null) {
            str2 = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS4S2101000_9 aLambdaS4S2101000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((CreationData) aLambdaS4S2101000_9.l2).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS4S2101000_9.l2));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS4S2101000_9.l2));
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS4S2101000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((CreationData) aLambdaS4S2101000_9.l2).getEditReportModel().getEnterFrom());
        int i = aLambdaS4S2101000_9.i3;
        if (i != 0) {
            if (i != 2) {
                str = "涂抹消除";
            } else {
                str = "马赛克";
            }
        } else {
            str = "点选消除";
        }
        creativeMobEvent.appendParam("tab_name", str);
        creativeMobEvent.appendParam("failed_reason", aLambdaS4S2101000_9.s0);
        creativeMobEvent.appendParam("eraser_used_type", aLambdaS4S2101000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS4S2101000_9 aLambdaS4S2101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        StickerPanelMobComponent stickerPanelMobComponent = (StickerPanelMobComponent) aLambdaS4S2101000_9.l2;
        creativeMobEvent.appendParam("shoot_way", ((BaseShortVideoContext) stickerPanelMobComponent.d.getValue(stickerPanelMobComponent, StickerPanelMobComponent.k[0])).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("tab_name", aLambdaS4S2101000_9.s1);
        creativeMobEvent.appendParam("impr_position", aLambdaS4S2101000_9.i3);
        creativeMobEvent.appendParam("close_method", aLambdaS4S2101000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S2101000_9 aLambdaS4S2101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS4S2101000_9.l2).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_method", aLambdaS4S2101000_9.s1);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS4S2101000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", aLambdaS4S2101000_9.s0);
        creativeMobEvent.appendParam("content_source", VideoEditPageMobHelper.LJII((VideoPublishEditModel) aLambdaS4S2101000_9.l2));
        MobUtilsKt.LJJIJLIJ((VideoPublishEditModel) aLambdaS4S2101000_9.l2, creativeMobEvent);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS4S2101000_9.l2));
        creativeMobEvent.appendParam("pic_cnt", ((VideoPublishEditModel) aLambdaS4S2101000_9.l2).getImageAlbumData().getImageAlbumItems().size());
        creativeMobEvent.appendParam("pic_location", aLambdaS4S2101000_9.i3 + 1);
        C677720QbP.LIZ(creativeMobEvent, (VideoPublishEditModel) aLambdaS4S2101000_9.l2, "tag");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2101000_9(StickerPanelMobComponent stickerPanelMobComponent, String str, int i, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = stickerPanelMobComponent;
        this.s1 = str;
        this.i3 = i;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2101000_9(CreationData creationData, String str, int i, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = creationData;
        this.s1 = str;
        this.i3 = i;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2101000_9(Effect effect, String str, String str2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = effect;
        this.s1 = str;
        this.s0 = str2;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2101000_9(VideoPublishEditModel videoPublishEditModel, String str, String str2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = videoPublishEditModel;
        this.s1 = str;
        this.s0 = str2;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2101000_9(AiPortraitModelStruct aiPortraitModelStruct, int i, String str, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = aiPortraitModelStruct;
        this.i3 = i;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2101000_9(CreationData creationData, int i, String str, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = creationData;
        this.i3 = i;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2101000_9(String str, User user, String str2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s1 = str;
        this.l2 = user;
        this.s0 = str2;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2101000_9(String str, int i, String str2, Integer num, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i3 = i;
        this.s1 = str2;
        this.l2 = num;
    }
}
