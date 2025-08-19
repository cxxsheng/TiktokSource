package kotlin.jvm.internal;

import X.C1108910er0;
import X.C1108960er5;
import X.C1157290g72;
import X.C856600XcF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.offline.LuckyCatGeckoClient;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes19.dex */
public class ALambdaS7S1310000_25 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S1310000_25 aLambdaS7S1310000_25) {
        Object objCreateFailure;
        try {
            ((GeckoClient) aLambdaS7S1310000_25.l2).checkUpdateMulti(aLambdaS7S1310000_25.s0, (C1157290g72) aLambdaS7S1310000_25.l1);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.off.LuckyCatGeckoClient$tryUpdate$$inlined$run$lambda$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null && aLambdaS7S1310000_25.z4) {
            ((LuckyCatGeckoClient) aLambdaS7S1310000_25.l3).LIZIZ.decrementAndGet();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00aa  */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0er1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS7S1310000_25 r14) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS7S1310000_25.invoke$1(kotlin.jvm.internal.ALambdaS7S1310000_25):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S1310000_25(GeckoClient geckoClient, C1157290g72 c1157290g72, boolean z, LuckyCatGeckoClient luckyCatGeckoClient, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = geckoClient;
        this.l1 = c1157290g72;
        this.z4 = z;
        this.l3 = luckyCatGeckoClient;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S1310000_25(C1108910er0 c1108910er0, String str, C1108960er5 c1108960er5, boolean z, C856600XcF c856600XcF, int i) {
        super(0);
        this.$t = i;
        this.l3 = c1108910er0;
        this.s0 = str;
        this.l1 = c1108960er5;
        this.z4 = z;
        this.l2 = c856600XcF;
    }
}
