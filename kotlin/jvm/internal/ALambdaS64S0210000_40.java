package kotlin.jvm.internal;

import X.C145D;
import X.C928510aA2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longvideoplus.ad.ability.data.MLVideoMidAdDataAbility;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public class ALambdaS64S0210000_40 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS64S0210000_40 aLambdaS64S0210000_40, Object obj) {
        Throwable th = (Throwable) obj;
        String str = ((MLVideoMidAdDataAbility) aLambdaS64S0210000_40.l1).LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestAds, request failed, error: ");
        sb.append(th.getMessage());
        ALog.e(str, StringBuilderCache.release(sb));
        C145D c145d = ((MLVideoMidAdDataAbility) aLambdaS64S0210000_40.l1).LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request failed, error: ");
        sb2.append(th.getMessage());
        c145d.LIZ(StringBuilderCache.release(sb2));
        boolean z = aLambdaS64S0210000_40.z2;
        Aweme aweme = (Aweme) aLambdaS64S0210000_40.l0;
        String message = th.getMessage();
        if (message == null) {
            message = "request failed";
        }
        C928510aA2.LIZIZ(0, z, aweme, null, false, message, "");
        ((MLVideoMidAdDataAbility) aLambdaS64S0210000_40.l1).LJFF = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS64S0210000_40 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS64S0210000_40.invoke$0(kotlin.jvm.internal.ALambdaS64S0210000_40, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0210000_40(MLVideoMidAdDataAbility mLVideoMidAdDataAbility, boolean z, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = mLVideoMidAdDataAbility;
        this.z2 = z;
        this.l0 = aweme;
    }
}
