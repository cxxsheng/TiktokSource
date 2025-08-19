package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public class ALambdaS0S3010000_4 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;
    public boolean z3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3010000_4 aLambdaS0S3010000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS0S3010000_4.s1;
        if (str == null) {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("is_note", aLambdaS0S3010000_4.z3 ? 1 : 0);
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S3010000_4.s2);
        creativeMobEvent.appendParam("content_type", aLambdaS0S3010000_4.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3010000_4 aLambdaS0S3010000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS0S3010000_4.s1;
        if (str == null) {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("is_note", aLambdaS0S3010000_4.z3 ? 1 : 0);
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S3010000_4.s2);
        creativeMobEvent.appendParam("content_type", aLambdaS0S3010000_4.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S3010000_4 aLambdaS0S3010000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS0S3010000_4.s1;
        if (str == null) {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("is_note", aLambdaS0S3010000_4.z3 ? 1 : 0);
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S3010000_4.s2);
        creativeMobEvent.appendParam("content_type", aLambdaS0S3010000_4.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S3010000_4 aLambdaS0S3010000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS0S3010000_4.s1;
        if (str == null) {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("is_note", aLambdaS0S3010000_4.z3 ? 1 : 0);
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S3010000_4.s2);
        creativeMobEvent.appendParam("content_type", aLambdaS0S3010000_4.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3010000_4(String str, boolean z, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.z3 = z;
        this.s2 = str2;
        this.s0 = str3;
    }
}
