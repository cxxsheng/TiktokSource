package kotlin.jvm.internal;

import X.C486640Ivz;
import X.InterfaceC492940JEr;
import Y.ACListenerS48S0100000_11;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.diagnose.LogOperator;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.launch.ui.MiniGameLaunchViewServiceImpl;
import com.minigame.merge.miniapp.view.LaunchLoadingView;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.report.analysis.RuntimeContextLogServiceImpl;
import java.net.URL;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS31S1201000_11 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S1201000_11 aLambdaS31S1201000_11) {
        C486640Ivz.LIZJ((BdpAppContext) aLambdaS31S1201000_11.l1, null, null, aLambdaS31S1201000_11.s0, aLambdaS31S1201000_11.i3, (JSONObject) aLambdaS31S1201000_11.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S1201000_11 aLambdaS31S1201000_11) {
        LaunchLoadingView view = ((MiniGameLaunchViewServiceImpl) aLambdaS31S1201000_11.l2).getView();
        if (view != null) {
            String str = aLambdaS31S1201000_11.s0;
            int i = aLambdaS31S1201000_11.i3;
            InterfaceC492940JEr interfaceC492940JEr = (InterfaceC492940JEr) aLambdaS31S1201000_11.l1;
            if (!view.x || i != 0) {
                view.o.setVisibility(i);
                if (str != null) {
                    view.o.setText(str);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view.o, new ACListenerS48S0100000_11(interfaceC492940JEr, 29));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S1201000_11 aLambdaS31S1201000_11) throws JSONException {
        String str;
        URL url = new URL(aLambdaS31S1201000_11.s0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(url.getProtocol());
        sb.append("://");
        sb.append(url.getHost());
        sb.append(url.getPath());
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("phase", "response");
        JSONObject jSONObject2 = new JSONObject();
        BdpResponse bdpResponse = (BdpResponse) aLambdaS31S1201000_11.l1;
        String header = bdpResponse.getHeader("x-tt-logid");
        String str2 = "";
        if (header == null) {
            header = "";
        }
        jSONObject2.put("logId", header);
        String message = bdpResponse.getMessage();
        if (message != null) {
            str2 = message;
        }
        jSONObject2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
        jSONObject.put("data", jSONObject2);
        ArrayList arrayList = new ArrayList();
        int i = aLambdaS31S1201000_11.i3;
        arrayList.add(TuplesKt.to("type", "network"));
        arrayList.add(TuplesKt.to("env", "logic"));
        arrayList.add(TuplesKt.to("name", strRelease));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("native-");
        sb2.append(i);
        arrayList.add(TuplesKt.to("logId", StringBuilderCache.release(sb2)));
        arrayList.add(TuplesKt.to("timestamp", String.valueOf(System.currentTimeMillis())));
        if (((BdpResponse) aLambdaS31S1201000_11.l1).isSuccessful()) {
            str = "info";
        } else {
            str = "error";
        }
        LogOperator operator = ((RuntimeContextLogServiceImpl) aLambdaS31S1201000_11.l2).getOperator();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "value.toString()");
        operator.saveCollectLogs(arrayList, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S1201000_11(String str, BdpResponse bdpResponse, RuntimeContextLogServiceImpl runtimeContextLogServiceImpl, int i, int i2) {
        super(0);
        this.$t = i2;
        this.s0 = str;
        this.l1 = bdpResponse;
        this.l2 = runtimeContextLogServiceImpl;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S1201000_11(MiniGameLaunchViewServiceImpl miniGameLaunchViewServiceImpl, String str, int i, InterfaceC492940JEr interfaceC492940JEr, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = miniGameLaunchViewServiceImpl;
        this.s0 = str;
        this.i3 = i;
        this.l1 = interfaceC492940JEr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S1201000_11(BdpAppContext bdpAppContext, String str, int i, JSONObject jSONObject, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = bdpAppContext;
        this.s0 = str;
        this.i3 = i;
        this.l2 = jSONObject;
    }
}
