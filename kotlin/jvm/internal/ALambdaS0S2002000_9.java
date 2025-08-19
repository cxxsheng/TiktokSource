package kotlin.jvm.internal;

import X.C0GPB;
import X.C432830GrO;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S2002000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S2002000_9 aLambdaS0S2002000_9, Object obj) {
        C0GPB setState = (C0GPB) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GPB.LIZ(setState, null, aLambdaS0S2002000_9.i3, aLambdaS0S2002000_9.i2, false, aLambdaS0S2002000_9.s0, aLambdaS0S2002000_9.s1, 424);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2002000_9 aLambdaS0S2002000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S2002000_9.s1);
        creativeMobEvent.appendParam("aigc_create_way", aLambdaS0S2002000_9.s0);
        creativeMobEvent.appendParam("aigc_role_cnt", aLambdaS0S2002000_9.i2);
        creativeMobEvent.appendParam("album_pic_cnt", aLambdaS0S2002000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2002000_9 aLambdaS0S2002000_9, Object obj) {
        Long lValueOf;
        String sourceUrl;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("error_code", aLambdaS0S2002000_9.i2);
        creativeMobEvent.appendParam("error_msg", aLambdaS0S2002000_9.s1);
        creativeMobEvent.appendParam("cost_time", aLambdaS0S2002000_9.i3);
        NewMvItem newMvItemLIZ = C432830GrO.LIZ();
        String sourceMd5 = null;
        if (newMvItemLIZ != null) {
            lValueOf = Long.valueOf(newMvItemLIZ.getId());
        } else {
            lValueOf = null;
        }
        creativeMobEvent.appendParam("mv_id", String.valueOf(lValueOf));
        NewMvItem newMvItemLIZ2 = C432830GrO.LIZ();
        if (newMvItemLIZ2 == null || (sourceUrl = newMvItemLIZ2.getSourceUrl()) == null) {
            sourceUrl = "";
        }
        creativeMobEvent.appendParam("mv_url", sourceUrl);
        NewMvItem newMvItemLIZ3 = C432830GrO.LIZ();
        if (newMvItemLIZ3 != null) {
            sourceMd5 = newMvItemLIZ3.getSourceMd5();
        }
        creativeMobEvent.appendParam("mv_md5", sourceMd5);
        creativeMobEvent.appendParam("key", aLambdaS0S2002000_9.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2002000_9(int i, String str, int i2, String str2, int i3) {
        super(1);
        this.$t = i3;
        this.i2 = i;
        this.s1 = str;
        this.i3 = i2;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2002000_9(int i, int i2, String str, String str2, int i3) {
        super(1);
        this.$t = i3;
        this.i3 = i;
        this.i2 = i2;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2002000_9(String str, String str2, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.s1 = str;
        this.s0 = str2;
        this.i2 = i;
        this.i3 = i2;
    }
}
