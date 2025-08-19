package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S3001000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public String s0;
    public String s1;
    public String s2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3001000_9 aLambdaS0S3001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S3001000_9.s1);
        creativeMobEvent.appendParam("tab_name", aLambdaS0S3001000_9.s2);
        creativeMobEvent.appendParam("impr_position", aLambdaS0S3001000_9.i3);
        creativeMobEvent.appendParam("close_method", aLambdaS0S3001000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3001000_9 aLambdaS0S3001000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        int i = aLambdaS0S3001000_9.i3;
        if (i != 0) {
            if (i != 1) {
                str = "quit";
            } else {
                str = "agree";
            }
        } else {
            str = "disagree";
        }
        creativeMobEvent.appendParam("click_content", str);
        creativeMobEvent.appendParam("enter_method", aLambdaS0S3001000_9.s2);
        creativeMobEvent.appendParam("ai_entrance", aLambdaS0S3001000_9.s0);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S3001000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S3001000_9 aLambdaS0S3001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S3001000_9.s2);
        creativeMobEvent.appendParam("aigc_create_way", aLambdaS0S3001000_9.s0);
        creativeMobEvent.appendParam("original_prop_id", aLambdaS0S3001000_9.s1);
        creativeMobEvent.appendParam("impr_position", aLambdaS0S3001000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S3001000_9 aLambdaS0S3001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S3001000_9.s2);
        creativeMobEvent.appendParam("aigc_create_way", aLambdaS0S3001000_9.s0);
        creativeMobEvent.appendParam("role_type", aLambdaS0S3001000_9.s1);
        creativeMobEvent.appendParam("show_position", aLambdaS0S3001000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS0S3001000_9 aLambdaS0S3001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S3001000_9.s2);
        creativeMobEvent.appendParam("aigc_create_way", aLambdaS0S3001000_9.s0);
        creativeMobEvent.appendParam("role_type", aLambdaS0S3001000_9.s1);
        creativeMobEvent.appendParam("show_position", aLambdaS0S3001000_9.i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3001000_9(int i, String str, String str2, String str3, int i2) {
        super(1);
        this.$t = i2;
        this.i3 = i;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3001000_9(String str, String str2, int i, String str3, int i2) {
        super(1);
        this.$t = i2;
        this.s1 = str;
        this.s2 = str2;
        this.i3 = i;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3001000_9(String str, String str2, String str3, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.i3 = i;
    }
}
