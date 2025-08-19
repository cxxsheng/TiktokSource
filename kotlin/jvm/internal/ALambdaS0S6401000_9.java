package kotlin.jvm.internal;

import X.C0GJP;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S6401000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i10;
    public Object l6;
    public Object l7;
    public Object l8;
    public Object l9;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;
    public String s5;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S6401000_9 aLambdaS0S6401000_9, Object obj) {
        String strLIZLLL;
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("ai_entrance", aLambdaS0S6401000_9.s0);
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S6401000_9.s5);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S6401000_9.s2);
        Boolean bool = (Boolean) aLambdaS0S6401000_9.l7;
        if (bool != null) {
            bool.booleanValue();
            creativeMobEvent.appendParam("is_create_role", bool.booleanValue() ? 1 : 0);
            if (bool.booleanValue()) {
                creativeMobEvent.appendParam("create_role_rank", C0GJP.LIZJ());
            }
        }
        creativeMobEvent.appendParam("role_id", aLambdaS0S6401000_9.s4);
        List list = (List) aLambdaS0S6401000_9.l8;
        if (list == null || (strLIZLLL = list.toString()) == null) {
            strLIZLLL = C0GJP.LIZLLL();
        }
        creativeMobEvent.appendParam("role_id_list", strLIZLLL);
        creativeMobEvent.appendParam("aigc_generated_mode", aLambdaS0S6401000_9.s1);
        Integer num = (Integer) aLambdaS0S6401000_9.l9;
        if (num != null) {
            creativeMobEvent.appendParam("pic_cnt", num.intValue());
        }
        creativeMobEvent.appendParam("original_prop_id", aLambdaS0S6401000_9.s3);
        if (aLambdaS0S6401000_9.i10 > 0) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_ai_recommend", i);
        Map map = (Map) aLambdaS0S6401000_9.l6;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                creativeMobEvent.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S6401000_9 aLambdaS0S6401000_9, Object obj) {
        String strLIZLLL;
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("ai_entrance", aLambdaS0S6401000_9.s0);
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S6401000_9.s5);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S6401000_9.s2);
        Boolean bool = (Boolean) aLambdaS0S6401000_9.l7;
        if (bool != null) {
            bool.booleanValue();
            creativeMobEvent.appendParam("is_create_role", bool.booleanValue() ? 1 : 0);
            if (bool.booleanValue()) {
                creativeMobEvent.appendParam("create_role_rank", C0GJP.LIZJ());
            }
        }
        creativeMobEvent.appendParam("role_id", aLambdaS0S6401000_9.s4);
        List list = (List) aLambdaS0S6401000_9.l8;
        if (list == null || (strLIZLLL = list.toString()) == null) {
            strLIZLLL = C0GJP.LIZLLL();
        }
        creativeMobEvent.appendParam("role_id_list", strLIZLLL);
        creativeMobEvent.appendParam("aigc_generated_mode", aLambdaS0S6401000_9.s1);
        Integer num = (Integer) aLambdaS0S6401000_9.l9;
        if (num != null) {
            creativeMobEvent.appendParam("pic_cnt", num.intValue());
        }
        creativeMobEvent.appendParam("original_prop_id", aLambdaS0S6401000_9.s3);
        if (aLambdaS0S6401000_9.i10 > 0) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_ai_recommend", i);
        Map map = (Map) aLambdaS0S6401000_9.l6;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                creativeMobEvent.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S6401000_9(String str, String str2, String str3, String str4, Boolean bool, String str5, List<String> list, String str6, Integer num, String str7, int i, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.s0 = str;
        this.s5 = str2;
        this.s2 = str3;
        this.l7 = str4;
        this.s4 = bool;
        this.l8 = str5;
        this.s1 = list;
        this.l9 = str6;
        this.s3 = num;
        this.i10 = str7;
        this.l6 = i;
    }
}
