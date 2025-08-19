package kotlin.jvm.internal;

import X.C929680aBv;
import X.InterfaceC1415590mpe;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.core.verify.interceptor.MinorInterceptor;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.livesdk.recharge.model.RechargeVerifyTraceStep;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public class ALambdaS1S3301000_30 extends Lambda implements Function0 {
    public final int $t;
    public int i6;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S3301000_30 aLambdaS1S3301000_30) {
        String str;
        boolean z;
        String str2;
        MinorInterceptor minorInterceptor = MinorInterceptor.LIZ;
        RequestError requestError = (RequestError) aLambdaS1S3301000_30.l3;
        String str3 = null;
        if (requestError != null) {
            str = requestError.url;
        } else {
            str = null;
        }
        int i = aLambdaS1S3301000_30.i6;
        minorInterceptor.getClass();
        if (MinorInterceptor.LJII(i, str)) {
            RechargeVerifyTraceStep rechargeVerifyTraceStep = RechargeVerifyTraceStep.STEP_RECHARGE_VERIFY_CONFLICT_OPT;
            int i2 = aLambdaS1S3301000_30.i6;
            String str4 = aLambdaS1S3301000_30.s1;
            String str5 = aLambdaS1S3301000_30.s0;
            RequestError requestError2 = (RequestError) aLambdaS1S3301000_30.l3;
            if (requestError2 != null) {
                str2 = requestError2.url;
            } else {
                str2 = null;
            }
            C929680aBv.LIZ(rechargeVerifyTraceStep, i2, str4, str5, str2, MapsKt__MapsKt.emptyMap());
            Activity activity = (Activity) ((Ref.ObjectRef) aLambdaS1S3301000_30.l4).element;
            RequestError requestError3 = (RequestError) aLambdaS1S3301000_30.l3;
            if (requestError3 != null) {
                str3 = requestError3.url;
            }
            MinorInterceptor.LJI(activity, str3, (InterfaceC1415590mpe) aLambdaS1S3301000_30.l5);
        } else {
            String str6 = aLambdaS1S3301000_30.s1;
            String str7 = aLambdaS1S3301000_30.s0;
            if (aLambdaS1S3301000_30.i6 == 42202) {
                z = true;
            } else {
                z = false;
            }
            MinorInterceptor.LIZ(str6, str7, z, (Context) ((Ref.ObjectRef) aLambdaS1S3301000_30.l4).element, (InterfaceC1415590mpe) aLambdaS1S3301000_30.l5);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S3301000_30 aLambdaS1S3301000_30) {
        String str;
        boolean z;
        String str2;
        MinorInterceptor minorInterceptor = MinorInterceptor.LIZ;
        RequestError requestError = (RequestError) aLambdaS1S3301000_30.l3;
        String str3 = null;
        if (requestError != null) {
            str = requestError.url;
        } else {
            str = null;
        }
        int i = aLambdaS1S3301000_30.i6;
        minorInterceptor.getClass();
        if (MinorInterceptor.LJII(i, str)) {
            RechargeVerifyTraceStep rechargeVerifyTraceStep = RechargeVerifyTraceStep.STEP_RECHARGE_VERIFY_CONFLICT_OPT;
            int i2 = aLambdaS1S3301000_30.i6;
            String str4 = aLambdaS1S3301000_30.s1;
            String str5 = aLambdaS1S3301000_30.s0;
            RequestError requestError2 = (RequestError) aLambdaS1S3301000_30.l3;
            if (requestError2 != null) {
                str2 = requestError2.url;
            } else {
                str2 = null;
            }
            C929680aBv.LIZ(rechargeVerifyTraceStep, i2, str4, str5, str2, MapsKt__MapsKt.emptyMap());
            Activity activity = (Activity) ((Ref.ObjectRef) aLambdaS1S3301000_30.l4).element;
            RequestError requestError3 = (RequestError) aLambdaS1S3301000_30.l3;
            if (requestError3 != null) {
                str3 = requestError3.url;
            }
            MinorInterceptor.LJI(activity, str3, (InterfaceC1415590mpe) aLambdaS1S3301000_30.l5);
        } else {
            String str6 = aLambdaS1S3301000_30.s1;
            String str7 = aLambdaS1S3301000_30.s0;
            if (aLambdaS1S3301000_30.i6 == 42202) {
                z = true;
            } else {
                z = false;
            }
            MinorInterceptor.LIZ(str6, str7, z, (Context) ((Ref.ObjectRef) aLambdaS1S3301000_30.l4).element, (InterfaceC1415590mpe) aLambdaS1S3301000_30.l5);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S3301000_30(RequestError requestError, RequestError requestError2, int i, String str, String str2, Ref.ObjectRef<Activity> objectRef, InterfaceC1415590mpe interfaceC1415590mpe, String str3) {
        super(0);
        this.$t = str3;
        this.l3 = requestError;
        this.i6 = requestError2;
        this.s1 = i;
        this.s0 = str;
        this.l4 = str2;
        this.l5 = objectRef;
        this.s2 = interfaceC1415590mpe;
    }
}
