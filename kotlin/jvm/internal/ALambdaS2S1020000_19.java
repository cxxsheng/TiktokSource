package kotlin.jvm.internal;

import X.C812910Vny;
import com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class ALambdaS2S1020000_19 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public boolean z1;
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

    public final void invoke$0(long j) throws JSONException {
        TicketGuardEventHelper.LJIILL(true, null, j / 1000000, j, this.s0, this.z2, this.z1);
    }

    public final void invoke$1(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ree hmac 失败, isStandardizedHmac=");
        sb.append(this.z2);
        sb.append(", ");
        sb.append(str);
        C812910Vny.LIZ("ReeKeyHelper", StringBuilderCache.release(sb));
        TicketGuardEventHelper.LJIILL(false, str, 0L, 0L, this.s0, this.z2, this.z1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1020000_19 aLambdaS2S1020000_19, Object obj) {
        aLambdaS2S1020000_19.invoke$1((String) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1020000_19 aLambdaS2S1020000_19, Object obj) throws JSONException {
        aLambdaS2S1020000_19.invoke$0(((Number) obj).longValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1020000_19(boolean z, String str, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.s0 = str;
        this.z1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1020000_19(String str, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.z1 = z2;
    }
}
