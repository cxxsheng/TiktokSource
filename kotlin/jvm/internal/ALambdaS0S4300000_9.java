package kotlin.jvm.internal;

import X.C1G4J;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S4300000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S4300000_9 aLambdaS0S4300000_9, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tag_type", aLambdaS0S4300000_9.s3);
        creativeMobEvent.appendParam("tag_source", aLambdaS0S4300000_9.s2);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS0S4300000_9.l4).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS0S4300000_9.l4).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS0S4300000_9.l4));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS0S4300000_9.l4));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS0S4300000_9.l4));
        creativeMobEvent.appendParam("pic_cnt", ((VideoPublishEditModel) aLambdaS0S4300000_9.l4).getImageAlbumData().getImageAlbumItems().size());
        Integer num = (Integer) aLambdaS0S4300000_9.l5;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("pic_location", iIntValue + 1);
        creativeMobEvent.appendParam("pic_uri", aLambdaS0S4300000_9.s1);
        C1G4J.LIZ(creativeMobEvent, aLambdaS0S4300000_9.s3, aLambdaS0S4300000_9.s0, (Integer) aLambdaS0S4300000_9.l6, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S4300000_9 aLambdaS0S4300000_9, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tag_type", aLambdaS0S4300000_9.s3);
        creativeMobEvent.appendParam("rec_type", aLambdaS0S4300000_9.s2);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS0S4300000_9.l4).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS0S4300000_9.l4).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS0S4300000_9.l4));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS0S4300000_9.l4));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS0S4300000_9.l4));
        creativeMobEvent.appendParam("pic_cnt", ((VideoPublishEditModel) aLambdaS0S4300000_9.l4).getImageAlbumData().getImageAlbumItems().size());
        Integer num = (Integer) aLambdaS0S4300000_9.l5;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("pic_location", iIntValue + 1);
        creativeMobEvent.appendParam("pic_uri", aLambdaS0S4300000_9.s1);
        C1G4J.LIZ(creativeMobEvent, aLambdaS0S4300000_9.s3, aLambdaS0S4300000_9.s0, (Integer) aLambdaS0S4300000_9.l6, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S4300000_9 aLambdaS0S4300000_9, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tag_type", aLambdaS0S4300000_9.s3);
        creativeMobEvent.appendParam("rec_type", aLambdaS0S4300000_9.s2);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS0S4300000_9.l4).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS0S4300000_9.l4).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS0S4300000_9.l4));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS0S4300000_9.l4));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS0S4300000_9.l4));
        creativeMobEvent.appendParam("pic_cnt", ((VideoPublishEditModel) aLambdaS0S4300000_9.l4).getImageAlbumData().getImageAlbumItems().size());
        Integer num = (Integer) aLambdaS0S4300000_9.l5;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("pic_location", iIntValue + 1);
        creativeMobEvent.appendParam("pic_uri", aLambdaS0S4300000_9.s1);
        C1G4J.LIZ(creativeMobEvent, aLambdaS0S4300000_9.s3, aLambdaS0S4300000_9.s0, (Integer) aLambdaS0S4300000_9.l6, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S4300000_9(String str, String str2, VideoPublishEditModel videoPublishEditModel, Integer num, String str3, String str4, Integer num2, int i) {
        super(1);
        this.$t = i;
        this.s3 = str;
        this.s2 = str2;
        this.l4 = videoPublishEditModel;
        this.l5 = num;
        this.s1 = str3;
        this.s0 = str4;
        this.l6 = num2;
    }
}
