package kotlin.jvm.internal;

import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public class ALambdaS4S2010000_30 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S2010000_30 aLambdaS4S2010000_30, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS4S2010000_30.z2) {
            str = "anchor";
        } else {
            str = "user";
        }
        sendEvent.put("user_type", str);
        String str2 = aLambdaS4S2010000_30.s1;
        str2.toString();
        sendEvent.put("to_user_id", str2);
        sendEvent.put("action_type", aLambdaS4S2010000_30.s0);
        if (LiveRoomManageAppLogger.LIZIZ()) {
            sendEvent.put("live_type", "media");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S2010000_30 aLambdaS4S2010000_30, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS4S2010000_30.z2) {
            str = "anchor";
        } else {
            str = "user";
        }
        sendEvent.put("user_type", str);
        String str2 = aLambdaS4S2010000_30.s1;
        str2.toString();
        sendEvent.put("to_user_id", str2);
        sendEvent.put("request_page", "room");
        sendEvent.put("button_type", aLambdaS4S2010000_30.s0);
        if (LiveRoomManageAppLogger.LIZIZ()) {
            sendEvent.put("live_type", "media");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2010000_30(boolean z, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.s1 = str;
        this.s0 = str2;
    }
}
