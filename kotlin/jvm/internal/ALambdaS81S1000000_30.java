package kotlin.jvm.internal;

import X.C1419050mvE;
import X.C1468430oCs;
import X.C289910BHu;
import X.C941030aUE;
import X.InterfaceC1410460mhN;
import X.InterfaceC1476330oPc;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.model.ShareListResponse;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS81S1000000_30 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S1000000_30(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS81S1000000_30 aLambdaS81S1000000_30, Object obj) {
        InterfaceC1410460mhN it = (InterfaceC1410460mhN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.get(aLambdaS81S1000000_30.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS81S1000000_30 aLambdaS81S1000000_30, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send reach report success, strategy_id: ");
        sb.append(aLambdaS81S1000000_30.s0);
        ALogger.d("NewStartLiveFragmentTag", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS81S1000000_30 aLambdaS81S1000000_30, Object obj) throws JSONException {
        JSONObject category = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.put("location", aLambdaS81S1000000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS81S1000000_30 aLambdaS81S1000000_30, Object obj) {
        C1468430oCs params = (C1468430oCs) obj;
        Intrinsics.checkNotNullParameter(params, "$this$params");
        params.LIZ(new ALambdaS81S1000000_30(aLambdaS81S1000000_30.s0, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS81S1000000_30 aLambdaS81S1000000_30, Object obj) throws JSONException {
        JSONObject category = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.put("method", aLambdaS81S1000000_30.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS81S1000000_30 aLambdaS81S1000000_30, Object obj) {
        C1468430oCs params = (C1468430oCs) obj;
        Intrinsics.checkNotNullParameter(params, "$this$params");
        params.LIZ(new ALambdaS81S1000000_30(aLambdaS81S1000000_30.s0, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS81S1000000_30 aLambdaS81S1000000_30, Object obj) {
        InterfaceC1476330oPc withPanel = (InterfaceC1476330oPc) obj;
        Intrinsics.checkNotNullParameter(withPanel, "$this$withPanel");
        withPanel.setTopRightTheme(!Intrinsics.areEqual(aLambdaS81S1000000_30.s0, "white"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS81S1000000_30 aLambdaS81S1000000_30, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("request_page", "room");
        sendEvent.put("button_type", aLambdaS81S1000000_30.s0);
        sendEvent.put("event_page", "live_take_detail");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS81S1000000_30 aLambdaS81S1000000_30, Object obj) {
        C1419050mvE.LJ = true;
        ShareListResponse shareListResponse = (ShareListResponse) ((C941030aUE) obj).data;
        if (shareListResponse != null) {
            String str = aLambdaS81S1000000_30.s0;
            PluginProperty<String> pluginProperty = C1419050mvE.LIZIZ;
            String json = GsonProtectorUtils.toJson(GsonHelper.get(), shareListResponse);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, json);
            PluginProperty<String> pluginProperty2 = C1419050mvE.LIZJ;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, str);
            C1419050mvE.LIZ.getClass();
            C1419050mvE.LIZIZ(shareListResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS81S1000000_30 aLambdaS81S1000000_30, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(new ByteArrayInputStream(((INetworkService) ServiceManager.LJIIJ(INetworkService.class)).downloadFile(false, UserPublishActiveness.INVALID_VALUE, aLambdaS81S1000000_30.s0, new ArrayList(), null).LIZ().LJ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.n.im.ut.NinePatchUtil$loadNinePatchDrawable$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.stacktrace(6, "NinePatchUtil", e.getStackTrace());
            return null;
        }
    }
}
