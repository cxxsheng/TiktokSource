package kotlin.jvm.internal;

import com.bytedance.caijing.sdk.biz.ccm.api.CJCcmApiService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.ttcjpaysdk.code.fkm.CJFkm;
import com.bytedance.ttcjpaysdk.code.fkm.api.CJFkmService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public class ALambdaS0S2000300_39 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public long j3;
    public long j4;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2000300_39 aLambdaS0S2000300_39) {
        CJCcmApiService cJCcmApiService = (CJCcmApiService) CJServiceManager.INSTANCE.getService(CJCcmApiService.class);
        if (cJCcmApiService != null) {
            cJCcmApiService.onReceiveByteSyncEvent(aLambdaS0S2000300_39.s0, aLambdaS0S2000300_39.j3, aLambdaS0S2000300_39.j4, aLambdaS0S2000300_39.j2, aLambdaS0S2000300_39.s1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2000300_39 aLambdaS0S2000300_39) {
        CJFkm.INSTANCE.getClass();
        CJFkmService cJFkmService = (CJFkmService) CJFkm.LIZJ.getValue();
        if (cJFkmService != null) {
            cJFkmService.onReceiveByteSyncEvent(aLambdaS0S2000300_39.s0, aLambdaS0S2000300_39.j3, aLambdaS0S2000300_39.j4, aLambdaS0S2000300_39.j2, aLambdaS0S2000300_39.s1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2000300_39(String str, long j, long j2, long j3, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.j3 = j;
        this.j4 = j2;
        this.j2 = j3;
        this.s1 = str2;
    }
}
