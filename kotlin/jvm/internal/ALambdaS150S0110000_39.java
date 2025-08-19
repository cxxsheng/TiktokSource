package kotlin.jvm.internal;

import android.content.Intent;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.android.ttcjpaysdk.base.service.CJOuterPayCallback;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.pageshow.PageShowLog;
import com.bytedance.caijing.sdk.biz.outerpay.CJOuterPay;
import com.bytedance.caijing.sdk.biz.outerpay.api.CJOuterPayApiService;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.cjpay.DyPayRooterActivityProxy;
import com.ss.android.ugc.aweme.cjpay.ORooterActivityProxy;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS150S0110000_39 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS150S0110000_39 aLambdaS150S0110000_39) throws JSONException {
        PageShowLog pageShowLog = PageShowLog.LIZLLL;
        PageInfo pageInfo = (PageInfo) aLambdaS150S0110000_39.l0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isBack", aLambdaS150S0110000_39.z1);
        return PageShowLog.LJ(pageShowLog, pageInfo, jSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS150S0110000_39 aLambdaS150S0110000_39) throws JSONException {
        PageShowLog pageShowLog = PageShowLog.LIZLLL;
        PageInfo pageInfo = (PageInfo) aLambdaS150S0110000_39.l0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isBack", aLambdaS150S0110000_39.z1);
        return PageShowLog.LJ(pageShowLog, pageInfo, jSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS150S0110000_39 aLambdaS150S0110000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save | success : ");
        sb.append(aLambdaS150S0110000_39.z1);
        sb.append(" | ");
        sb.append((PlaySessionV3) aLambdaS150S0110000_39.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS150S0110000_39 aLambdaS150S0110000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reissue btm_enter_page showId=");
        sb.append(((PageInfo) aLambdaS150S0110000_39.l0).getPageShowId());
        sb.append(" contains=");
        sb.append(aLambdaS150S0110000_39.z1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS150S0110000_39 aLambdaS150S0110000_39) {
        CJHelper.LIZJ().i("DyPayRooterActivity", "invoke startPay()");
        CJOuterPay cJOuterPay = CJOuterPay.LIZ;
        AppCompatActivity appCompatActivity = ((DyPayRooterActivityProxy) aLambdaS150S0110000_39.l0).LIZ;
        Intent intent = appCompatActivity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        ViewGroup viewGroup = (ViewGroup) ((DyPayRooterActivityProxy) aLambdaS150S0110000_39.l0).LIZJ.getValue();
        boolean z = aLambdaS150S0110000_39.z1;
        cJOuterPay.getClass();
        CJOuterPay.LIZJ(appCompatActivity, intent, viewGroup, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS150S0110000_39 aLambdaS150S0110000_39) {
        CJHelper.LIZJ().i("ORooterActivityProxy", "invoke startPay()");
        ORooterActivityProxy oRooterActivityProxy = (ORooterActivityProxy) aLambdaS150S0110000_39.l0;
        CJOuterPay cJOuterPay = CJOuterPay.LIZ;
        AppCompatActivity appCompatActivity = oRooterActivityProxy.LIZ;
        Intent intent = appCompatActivity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        ViewGroup viewGroup = (ViewGroup) ((ORooterActivityProxy) aLambdaS150S0110000_39.l0).LIZIZ.getValue();
        boolean z = aLambdaS150S0110000_39.z1;
        final ORooterActivityProxy oRooterActivityProxy2 = (ORooterActivityProxy) aLambdaS150S0110000_39.l0;
        CJOuterPayCallback cJOuterPayCallback = new CJOuterPayCallback() { // from class: X.0wcB
            @Override // com.android.ttcjpaysdk.base.service.CJOuterPayCallback
            public final void onPayResult(String result) {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(result, "result");
                try {
                    jSONObject = new JSONObject(result);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.ORooterActivityProxy$startPay$startPay$1$1", "onPayResult", "java/lang/Exception", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
                AppCompatActivity appCompatActivity2 = oRooterActivityProxy2.LIZ;
                Intent intent2 = new Intent();
                intent2.putExtra(MiPushCommandMessage.KEY_RESULT_CODE, jSONObject.optString("code"));
                intent2.putExtra("errorMsg", jSONObject.optString("msg"));
                intent2.putExtra("errorMsg", jSONObject.optString(MiPushMessage.KEY_EXTRA));
                appCompatActivity2.setResult(-1, intent2);
                oRooterActivityProxy2.LIZ.finish();
            }
        };
        cJOuterPay.getClass();
        ((ALogService) CJOuterPay.LIZIZ.getValue()).d("CJOuterPay", "startOuterDyPay start");
        oRooterActivityProxy.LJ = ((CJOuterPayApiService) CJServiceManager.INSTANCE.getServiceNonNull(CJOuterPayApiService.class)).startOuterDyPay(appCompatActivity, intent, viewGroup, z, cJOuterPayCallback);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S0110000_39(DyPayRooterActivityProxy dyPayRooterActivityProxy, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = dyPayRooterActivityProxy;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S0110000_39(ORooterActivityProxy oRooterActivityProxy, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = oRooterActivityProxy;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S0110000_39(PageInfo pageInfo, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = pageInfo;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S0110000_39(boolean z, PlaySessionV3 playSessionV3, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = playSessionV3;
    }
}
