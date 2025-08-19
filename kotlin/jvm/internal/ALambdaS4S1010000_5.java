package kotlin.jvm.internal;

import X.C04YG;
import X.InterfaceC1702306eo;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes51.dex */
public class ALambdaS4S1010000_5 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public boolean z1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1010000_5 aLambdaS4S1010000_5, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS4S1010000_5.z1) {
            str = "anchor";
        } else {
            str = "user";
        }
        sendEvent.put("user_type", str);
        String str2 = aLambdaS4S1010000_5.s0;
        str2.toString();
        sendEvent.put("to_user_id", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1010000_5 aLambdaS4S1010000_5, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS4S1010000_5.z1) {
            str = "anchor";
        } else {
            str = "user";
        }
        sendEvent.put("user_type", str);
        sendEvent.put("request_page", "room");
        sendEvent.put(MiPushMessage.KEY_CONTENT, aLambdaS4S1010000_5.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S1010000_5 aLambdaS4S1010000_5, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS4S1010000_5.z1) {
            str = "anchor";
        } else {
            str = "user";
        }
        sendEvent.put("user_type", str);
        sendEvent.put("request_page", "room");
        sendEvent.put(MiPushMessage.KEY_CONTENT, aLambdaS4S1010000_5.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS4S1010000_5 aLambdaS4S1010000_5, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS4S1010000_5.z1) {
            str = "anchor";
        } else {
            str = "user";
        }
        sendEvent.put("user_type", str);
        sendEvent.put("request_page", "room");
        sendEvent.put("toast_Type", aLambdaS4S1010000_5.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS4S1010000_5 aLambdaS4S1010000_5, Object obj) {
        String str;
        String str2;
        String str3;
        String currentFunctionType;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            str = "anchor";
        } else {
            str = "admin";
        }
        sendEvent.put("user_type", str);
        if (aLambdaS4S1010000_5.z1) {
            str2 = "invite";
        } else {
            str2 = "accept";
        }
        sendEvent.put("btn_type", str2);
        sendEvent.put("audience_id", aLambdaS4S1010000_5.s0);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (currentFunctionType = iInteractService.getCurrentFunctionType()) != null) {
            sendEvent.put("function_type", currentFunctionType);
        }
        String functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
        if (functionType2 != null) {
            sendEvent.put("function_type2", functionType2);
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).chatRoomIsOpen()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        sendEvent.put("pre_status", str3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS4S1010000_5 aLambdaS4S1010000_5, Object obj) {
        String str;
        String str2;
        String str3;
        String currentFunctionType;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            str = "anchor";
        } else {
            str = "admin";
        }
        sendEvent.put("user_type", str);
        if (aLambdaS4S1010000_5.z1) {
            str2 = "invite";
        } else {
            str2 = "accept";
        }
        sendEvent.put("btn_type", str2);
        sendEvent.put("audience_id", aLambdaS4S1010000_5.s0);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (currentFunctionType = iInteractService.getCurrentFunctionType()) != null) {
            sendEvent.put("function_type", currentFunctionType);
        }
        String functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
        if (functionType2 != null) {
            sendEvent.put("function_type2", functionType2);
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).chatRoomIsOpen()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        sendEvent.put("pre_status", str3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1010000_5(boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.s0 = str;
    }
}
