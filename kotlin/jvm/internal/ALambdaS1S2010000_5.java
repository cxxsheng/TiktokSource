package kotlin.jvm.internal;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes51.dex */
public class ALambdaS1S2010000_5 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S2010000_5 aLambdaS1S2010000_5, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS1S2010000_5.z2) {
            str = "anchor";
        } else {
            str = "user";
        }
        sendEvent.put("user_type", str);
        sendEvent.put("to_user_id", aLambdaS1S2010000_5.s1);
        sendEvent.put("button_type", aLambdaS1S2010000_5.s0);
        sendEvent.put("request_page", "room");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S2010000_5 aLambdaS1S2010000_5, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS1S2010000_5.z2) {
            str = "anchor";
        } else {
            str = "user";
        }
        sendEvent.put("user_type", str);
        String str2 = aLambdaS1S2010000_5.s1;
        str2.toString();
        sendEvent.put("to_user_id", str2);
        sendEvent.put("button_type", aLambdaS1S2010000_5.s0);
        sendEvent.put("request_page", "room");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S2010000_5 aLambdaS1S2010000_5, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS1S2010000_5.z2) {
            str = "anchor";
        } else {
            str = "user";
        }
        sendEvent.put("user_type", str);
        String str2 = aLambdaS1S2010000_5.s1;
        str2.toString();
        sendEvent.put("to_user_id", str2);
        sendEvent.put("action_type", aLambdaS1S2010000_5.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S2010000_5 aLambdaS1S2010000_5, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS1S2010000_5.z2) {
            str = "anchor";
        } else {
            str = "user";
        }
        sendEvent.put("user_type", str);
        String str2 = aLambdaS1S2010000_5.s1;
        str2.toString();
        sendEvent.put("to_user_id", str2);
        sendEvent.put("action_type", aLambdaS1S2010000_5.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2010000_5(boolean z, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.s1 = str;
        this.s0 = str2;
    }
}
