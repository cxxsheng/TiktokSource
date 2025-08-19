package kotlin.jvm.internal;

import X.C289910BHu;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes51.dex */
public class ALambdaS16S0010000_5 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0010000_5(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S0010000_5 aLambdaS16S0010000_5, Object obj) {
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.ANCHOR_LINK_IS_TURN_ON;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS16S0010000_5.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S0010000_5 aLambdaS16S0010000_5, Object obj) {
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.ANCHOR_LINK_ACCEPT_NOT_FOLLOWER_INVITE;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS16S0010000_5.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S0010000_5 aLambdaS16S0010000_5, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS16S0010000_5.z0) {
            str = "anchor";
        } else {
            str = "user";
        }
        sendEvent.put("user_type", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS16S0010000_5 aLambdaS16S0010000_5, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS16S0010000_5.z0) {
            str = "anchor";
        } else {
            str = "user";
        }
        sendEvent.put("user_type", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS16S0010000_5 aLambdaS16S0010000_5, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS16S0010000_5.z0) {
            str = "anchor";
        } else {
            str = "user";
        }
        sendEvent.put("user_type", str);
        sendEvent.put("request_page", "room");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS16S0010000_5 aLambdaS16S0010000_5, Object obj) {
        String str;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        if (aLambdaS16S0010000_5.z0) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        sendEvent.put("if_landscape_mode", str);
        return Unit.INSTANCE;
    }
}
