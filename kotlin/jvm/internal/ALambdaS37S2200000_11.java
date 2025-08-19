package kotlin.jvm.internal;

import X.C491620J9p;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteIdData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS37S2200000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S2200000_11 aLambdaS37S2200000_11) {
        AwemeMainIpcProvider awemeMainIpcProvider = (AwemeMainIpcProvider) aLambdaS37S2200000_11.l2;
        String str = aLambdaS37S2200000_11.s0;
        awemeMainIpcProvider.cacheShareScreenshotContent(str, aLambdaS37S2200000_11.s1, C491620J9p.LIZ(((C491620J9p) aLambdaS37S2200000_11.l3).LIZ, str), new IpcBaseCallback<Bundle>() { // from class: com.minigame.merge.miniapp.business.share.ScreenshotShareHelper$onCaptureScreen$2$1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str2, Bundle bundle) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("statusCode=");
                sb.append(i);
                sb.append(", message=");
                sb.append(str2);
                sb.append(", result=");
                sb.append(bundle);
                BdpLogger.i("ScreenshotShareHelper", StringBuilderCache.release(sb));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S2200000_11 aLambdaS37S2200000_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_page_restart");
        jSONObject.put("timestamp", System.currentTimeMillis());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("restart_reason", aLambdaS37S2200000_11.s0);
        jSONObject.put("params", jSONObject2);
        ((RouteIdData) aLambdaS37S2200000_11.l2).data.put(jSONObject);
        ((PageTimeline) aLambdaS37S2200000_11.l3).flushEvent(aLambdaS37S2200000_11.s1, 500L, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S2200000_11(AwemeMainIpcProvider awemeMainIpcProvider, String str, String str2, C491620J9p c491620J9p, int i) {
        super(0);
        this.$t = i;
        this.l2 = awemeMainIpcProvider;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = c491620J9p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S2200000_11(String str, RouteIdData routeIdData, PageTimeline pageTimeline, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = routeIdData;
        this.l3 = pageTimeline;
        this.s1 = str2;
    }
}
