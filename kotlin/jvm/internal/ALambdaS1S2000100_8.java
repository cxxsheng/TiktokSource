package kotlin.jvm.internal;

import X.C398700FdR;
import X.InterfaceC393770FPg;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public class ALambdaS1S2000100_8 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S2000100_8 aLambdaS1S2000100_8, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        List<InterfaceC393770FPg> list = C398700FdR.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS1S2000100_8.j2;
        C398700FdR.LIZ("im/mix_photo_sync/", "notice", true, aLambdaS1S2000100_8.s0, Integer.valueOf(baseResponse.error_code), Integer.valueOf(baseResponse.status_code), Long.valueOf(jCurrentTimeMillis), aLambdaS1S2000100_8.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S2000100_8 aLambdaS1S2000100_8, Object obj) {
        Object rawResponse;
        BaseResponse baseResponse;
        Integer numValueOf;
        ApiServerException apiServerException;
        Throwable th = (Throwable) obj;
        Integer numValueOf2 = null;
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            rawResponse = apiServerException.getRawResponse();
        } else {
            rawResponse = null;
        }
        if (rawResponse instanceof BaseResponse) {
            baseResponse = (BaseResponse) rawResponse;
        } else {
            baseResponse = null;
        }
        List<InterfaceC393770FPg> list = C398700FdR.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS1S2000100_8.j2;
        if (baseResponse != null) {
            numValueOf = Integer.valueOf(baseResponse.error_code);
            numValueOf2 = Integer.valueOf(baseResponse.status_code);
        } else {
            numValueOf = null;
        }
        C398700FdR.LIZ("im/mix_photo_sync/", "notice", false, aLambdaS1S2000100_8.s0, numValueOf, numValueOf2, Long.valueOf(jCurrentTimeMillis), aLambdaS1S2000100_8.s1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2000100_8(long j, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.s0 = str;
        this.s1 = str2;
    }
}
