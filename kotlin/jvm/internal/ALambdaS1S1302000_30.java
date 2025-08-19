package kotlin.jvm.internal;

import X.InterfaceC1415590mpe;
import android.app.Activity;
import com.bytedance.android.live.core.verify.interceptor.MinorInterceptor;
import com.bytedance.android.live.network.response.RequestError;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes25.dex */
public class ALambdaS1S1302000_30 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public int i5;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1302000_30 aLambdaS1S1302000_30) {
        String str;
        MinorInterceptor minorInterceptor = MinorInterceptor.LIZ;
        RequestError requestError = (RequestError) aLambdaS1S1302000_30.l1;
        String str2 = null;
        if (requestError != null) {
            str = requestError.url;
        } else {
            str = null;
        }
        int i = aLambdaS1S1302000_30.i4;
        minorInterceptor.getClass();
        if (MinorInterceptor.LJII(i, str)) {
            Activity activity = (Activity) aLambdaS1S1302000_30.l2;
            RequestError requestError2 = (RequestError) aLambdaS1S1302000_30.l1;
            if (requestError2 != null) {
                str2 = requestError2.url;
            }
            MinorInterceptor.LJI(activity, str2, (InterfaceC1415590mpe) aLambdaS1S1302000_30.l3);
        } else {
            MinorInterceptor.LJFF((Activity) aLambdaS1S1302000_30.l2, aLambdaS1S1302000_30.i5, aLambdaS1S1302000_30.s0, (InterfaceC1415590mpe) aLambdaS1S1302000_30.l3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1302000_30 aLambdaS1S1302000_30) {
        String str;
        MinorInterceptor minorInterceptor = MinorInterceptor.LIZ;
        RequestError requestError = (RequestError) aLambdaS1S1302000_30.l1;
        String str2 = null;
        if (requestError != null) {
            str = requestError.url;
        } else {
            str = null;
        }
        int i = aLambdaS1S1302000_30.i4;
        minorInterceptor.getClass();
        if (MinorInterceptor.LJII(i, str)) {
            Activity activity = (Activity) aLambdaS1S1302000_30.l2;
            RequestError requestError2 = (RequestError) aLambdaS1S1302000_30.l1;
            if (requestError2 != null) {
                str2 = requestError2.url;
            }
            MinorInterceptor.LJI(activity, str2, (InterfaceC1415590mpe) aLambdaS1S1302000_30.l3);
        } else {
            MinorInterceptor.LJFF((Activity) aLambdaS1S1302000_30.l2, aLambdaS1S1302000_30.i5, aLambdaS1S1302000_30.s0, (InterfaceC1415590mpe) aLambdaS1S1302000_30.l3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1302000_30(RequestError requestError, int i, Activity activity, InterfaceC1415590mpe interfaceC1415590mpe, int i2, String str, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = requestError;
        this.i4 = i;
        this.l2 = activity;
        this.l3 = interfaceC1415590mpe;
        this.i5 = i2;
        this.s0 = str;
    }
}
