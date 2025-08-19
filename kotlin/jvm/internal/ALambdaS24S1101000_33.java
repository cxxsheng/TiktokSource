package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.aggregation.repository.MixFeedRepository;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AdModelServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class ALambdaS24S1101000_33 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S1101000_33 aLambdaS24S1101000_33, Object obj) throws JSONException {
        AdModelServiceImpl adModelServiceImpl = AdModelServiceImpl.LIZ;
        AdModelServiceImpl.LIZIZ((JSONObject) obj, aLambdaS24S1101000_33.i2, aLambdaS24S1101000_33.s0, (Function1) aLambdaS24S1101000_33.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS24S1101000_33 r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS24S1101000_33.invoke$0(kotlin.jvm.internal.ALambdaS24S1101000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S1101000_33(MixFeedRepository mixFeedRepository, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = mixFeedRepository;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S1101000_33(int i, int i2, String str, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.i2 = i;
        this.s0 = i2;
        this.l1 = str;
    }
}
