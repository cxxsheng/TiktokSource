package kotlin.jvm.internal;

import X.C1223240hpP;
import X.C1468430oCs;
import com.bytedance.android.live.core.utils.ChannelUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS38S0010000_30 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0010000_30(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S0010000_30 aLambdaS38S0010000_30, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS38S0010000_30.z0) {
            str = "live_take_detail";
        } else {
            str = "live_take_entrance";
        }
        sendEvent.put("event_page", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S0010000_30 aLambdaS38S0010000_30, Object obj) throws JSONException {
        String str;
        JSONObject category = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(category, "$this$category");
        if (aLambdaS38S0010000_30.z0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        category.put("disable_entrance", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS38S0010000_30 aLambdaS38S0010000_30, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS38S0010000_30.z0) {
            str = "live_take_detail";
        } else {
            str = "live_take_entrance";
        }
        sendEvent.put("event_page", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS38S0010000_30 aLambdaS38S0010000_30, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS38S0010000_30.z0) {
            str = "live_take_detail";
        } else {
            str = "live_take_entrance";
        }
        sendEvent.put("event_page", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS38S0010000_30 aLambdaS38S0010000_30, Object obj) throws JSONException {
        String str;
        JSONObject category = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(category, "$this$category");
        if (aLambdaS38S0010000_30.z0) {
            str = "2";
        } else {
            str = ProfileManager.VERSION;
        }
        category.put("entrance_from", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS38S0010000_30 aLambdaS38S0010000_30, Object obj) {
        C1468430oCs params = (C1468430oCs) obj;
        Intrinsics.checkNotNullParameter(params, "$this$params");
        params.LIZ(new ALambdaS38S0010000_30(aLambdaS38S0010000_30.z0, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS38S0010000_30 aLambdaS38S0010000_30, Object obj) throws JSONException {
        JSONObject category = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.put("first_launch", aLambdaS38S0010000_30.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS38S0010000_30 aLambdaS38S0010000_30, Object obj) {
        C1468430oCs params = (C1468430oCs) obj;
        Intrinsics.checkNotNullParameter(params, "$this$params");
        params.LIZ(new ALambdaS38S0010000_30(aLambdaS38S0010000_30.z0, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS38S0010000_30 aLambdaS38S0010000_30, Object obj) throws JSONException {
        JSONObject category = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.put("is_from_cached", aLambdaS38S0010000_30.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS38S0010000_30 aLambdaS38S0010000_30, Object obj) {
        C1468430oCs params = (C1468430oCs) obj;
        Intrinsics.checkNotNullParameter(params, "$this$params");
        params.LIZ(new ALambdaS38S0010000_30(aLambdaS38S0010000_30.z0, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS38S0010000_30 aLambdaS38S0010000_30, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS38S0010000_30.z0) {
            str = "anchor";
        } else {
            str = "user";
        }
        sendEvent.put("user_type", str);
        if (LiveRoomManageAppLogger.LIZJ()) {
            sendEvent.put("live_type", "media");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS38S0010000_30 aLambdaS38S0010000_30, Object obj) {
        boolean z;
        C1223240hpP envInfo = (C1223240hpP) obj;
        Intrinsics.checkNotNullParameter(envInfo, "$this$envInfo");
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null) {
            envInfo.LIZIZ = iMiddleWareHostContext.isBoe();
            if (aLambdaS38S0010000_30.z0) {
                if (ChannelUtils.isPerformanceTest()) {
                    z = true;
                } else {
                    z = false;
                }
                envInfo.LIZ = z;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS38S0010000_30 aLambdaS38S0010000_30, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS38S0010000_30.z0) {
            str = "anchor";
        } else {
            str = "user";
        }
        sendEvent.put("user_type", str);
        if (LiveRoomManageAppLogger.LIZJ()) {
            sendEvent.put("live_type", "media");
        }
        return Unit.INSTANCE;
    }
}
