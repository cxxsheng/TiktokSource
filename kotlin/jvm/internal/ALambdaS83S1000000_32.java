package kotlin.jvm.internal;

import X.C1614820s0z;
import X.C1640740sgn;
import X.C1649330sue;
import X.C21198317qk;
import X.C21223317um;
import X.C658270Pl8;
import X.InterfaceC1636030sZC;
import com.bytedance.android.live.LiveExpPushHelper;
import com.bytedance.android.live.base.model.push.LivePushInfo;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.revenue.service.interactivity.RevMockMessageSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public class ALambdaS83S1000000_32 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S1000000_32(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS83S1000000_32 aLambdaS83S1000000_32, Object obj) {
        LivePushInfo.Env it = (LivePushInfo.Env) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LiveExpPushHelper.LIZLLL.put(aLambdaS83S1000000_32.s0, Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS83S1000000_32 aLambdaS83S1000000_32, Object obj) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report gift success, traceId = ");
        sb.append(aLambdaS83S1000000_32.s0);
        C21223317um.LIZLLL("GiftSendTimeoutReportPlugin", StringBuilderCache.release(sb));
        C1640740sgn.LJIILIIL(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS83S1000000_32 aLambdaS83S1000000_32, Object obj) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report prop success, traceId = ");
        sb.append(aLambdaS83S1000000_32.s0);
        C21223317um.LIZLLL("GiftSendTimeoutReportPlugin", StringBuilderCache.release(sb));
        C1640740sgn.LJIIIIZZ(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS83S1000000_32 aLambdaS83S1000000_32, Object obj) {
        LivePushInfo.Callback callback = (LivePushInfo.Callback) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        callback.setOnPushClick(new ALambdaS916S0100000_32(booleanRef, 6));
        callback.LJ(new ALambdaS83S1000000_32(aLambdaS83S1000000_32.s0, 0));
        callback.setOnPushDismiss(new ALambdaS969S0100000_32(booleanRef, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS83S1000000_32 aLambdaS83S1000000_32, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject jSONObject = new JSONObject(aLambdaS83S1000000_32.s0);
        boolean zOptBoolean = jSONObject.optBoolean("refresh", false);
        int iOptInt = jSONObject.optInt("maxDelayTime", 300);
        if (zOptBoolean) {
            return Observable.just(new C1614820s0z(iOptInt));
        }
        return Observable.empty();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS83S1000000_32 aLambdaS83S1000000_32, Object obj) {
        ExtraResponse extraResponse = (ExtraResponse) obj;
        ((ISendGiftResult) extraResponse.LIZJ).setComment(aLambdaS83S1000000_32.s0);
        ((InterfaceC1636030sZC) C658270Pl8.LIZ(InterfaceC1636030sZC.class)).w90(RevMockMessageSource.GIFT, (ISendGiftResult) extraResponse.LIZJ);
        C1649330sue.LJII.setValue(null, C1649330sue.LIZ[6], 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS83S1000000_32 aLambdaS83S1000000_32, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        if (!(th instanceof RuntimeException)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report gift fail, traceId = ");
            sb.append(aLambdaS83S1000000_32.s0);
            sb.append(", errmsg = ");
            sb.append(th.getMessage());
            C21223317um.LIZJ(4, "GiftSendTimeoutReportPlugin", StringBuilderCache.release(sb), null);
            C1640740sgn.LJIILIIL(1);
            C21198317qk.LIZ(R.string.__res_0x7f11af09, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS83S1000000_32 aLambdaS83S1000000_32, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        if (!(th instanceof RuntimeException)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report prop fail, traceId = ");
            sb.append(aLambdaS83S1000000_32.s0);
            sb.append(", errmsg = ");
            sb.append(th.getMessage());
            C21223317um.LIZJ(4, "GiftSendTimeoutReportPlugin", StringBuilderCache.release(sb), null);
            C1640740sgn.LJIIIIZZ(1);
            C21198317qk.LIZ(R.string.__res_0x7f11af09, 0);
        }
        return Unit.INSTANCE;
    }
}
