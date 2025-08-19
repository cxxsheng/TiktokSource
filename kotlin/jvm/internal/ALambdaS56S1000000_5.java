package kotlin.jvm.internal;

import X.C0CB7;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes51.dex */
public class ALambdaS56S1000000_5 extends Lambda implements Function1 {
    public final int $t;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S1000000_5(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS56S1000000_5 aLambdaS56S1000000_5, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(((MusicPanel) it.getFirst()).getMusic().LJIILJJIL(), aLambdaS56S1000000_5.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS56S1000000_5 aLambdaS56S1000000_5, Object obj) {
        String token = aLambdaS56S1000000_5.s0;
        Intrinsics.checkNotNullParameter(token, "token");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("token", token);
        C0CB7.LJLJJL("notify_join_rtc_success", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS56S1000000_5 aLambdaS56S1000000_5, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put(MiPushMessage.KEY_CONTENT, aLambdaS56S1000000_5.s0);
        return Unit.INSTANCE;
    }
}
