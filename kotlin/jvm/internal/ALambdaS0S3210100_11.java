package kotlin.jvm.internal;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.appbase.ui.toast.BdpToastService;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteIdData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS0S3210100_11 extends Lambda implements Function0 {
    public final int $t;
    public long j6;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;
    public boolean z5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3210100_11 aLambdaS0S3210100_11) {
        ToastManager toastManager = ((BasicUiService) aLambdaS0S3210100_11.l4).getToastManager();
        BdpAppContext context = ((BasicUiService) aLambdaS0S3210100_11.l4).getContext();
        Context currentActivity = ((BasicUiService) aLambdaS0S3210100_11.l4).getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ((BasicUiService) aLambdaS0S3210100_11.l4).getAppContext().getApplicationContext();
        }
        String str = aLambdaS0S3210100_11.s2;
        long j = aLambdaS0S3210100_11.j6;
        String str2 = aLambdaS0S3210100_11.s0;
        String str3 = aLambdaS0S3210100_11.s1;
        ViewGroup containerView = ((BasicUiService) aLambdaS0S3210100_11.l4).getContainerView();
        boolean z = aLambdaS0S3210100_11.z5;
        final ResultCallback resultCallback = (ResultCallback) aLambdaS0S3210100_11.l3;
        toastManager.showToast(context, currentActivity, str, j, str2, str3, containerView, z, new BdpToastService.CreateToastCallback() { // from class: X.0JVo
            @Override // com.bytedance.bdp.appbase.ui.toast.BdpToastService.CreateToastCallback
            public final void onSucceed() {
                ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onSucceed();
                }
            }

            @Override // com.bytedance.bdp.appbase.ui.toast.BdpToastService.CreateToastCallback
            public final void onSucceed(BdpToast bdpToast) {
                BdpToastService.CreateToastCallback.DefaultImpls.onSucceed(this, bdpToast);
            }

            @Override // com.bytedance.bdp.appbase.ui.toast.BdpToastService.CreateToastCallback
            public final void onFailed(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onFailed(2, message);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3210100_11 aLambdaS0S3210100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_hot_reload_start");
        jSONObject.put("timestamp", aLambdaS0S3210100_11.j6);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("is_first_time_in_lifecycle", aLambdaS0S3210100_11.z5);
        String str = aLambdaS0S3210100_11.s1;
        if (str == null) {
            str = "";
        }
        jSONObject2.put("ignore_reason", str);
        jSONObject2.put("last_delete_reason", aLambdaS0S3210100_11.s0);
        jSONObject.put("params", jSONObject2);
        ((RouteIdData) aLambdaS0S3210100_11.l3).data.put(jSONObject);
        ((PageTimeline) aLambdaS0S3210100_11.l4).flushEvent(aLambdaS0S3210100_11.s2, 500L, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3210100_11(long j, boolean z, String str, String str2, RouteIdData routeIdData, PageTimeline pageTimeline, String str3, int i) {
        super(0);
        this.$t = i;
        this.j6 = j;
        this.z5 = z;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = routeIdData;
        this.l4 = pageTimeline;
        this.s2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3210100_11(BasicUiService basicUiService, String str, long j, String str2, String str3, boolean z, ResultCallback resultCallback, int i) {
        super(0);
        this.$t = i;
        this.l4 = basicUiService;
        this.s2 = str;
        this.j6 = j;
        this.s0 = str2;
        this.s1 = str3;
        this.z5 = z;
        this.l3 = resultCallback;
    }
}
