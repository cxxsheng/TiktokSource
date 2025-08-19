package kotlin.jvm.internal;

import android.content.Context;
import android.webkit.WebResourceRequest;
import com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes40.dex */
public class ALambdaS24S1500000_44 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S1500000_44 aLambdaS24S1500000_44, Object obj, Object obj2) {
        ((AdLpSecResourceProxy) aLambdaS24S1500000_44.l5).LJJ(new ALambdaS98S0210000_44(aLambdaS24S1500000_44, ((Boolean) obj).booleanValue(), (Map) obj2, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S1500000_44 aLambdaS24S1500000_44, Object obj, Object obj2) {
        ((AdLpSecResourceProxy) aLambdaS24S1500000_44.l5).LJJ(new ALambdaS98S0210000_44(aLambdaS24S1500000_44, ((Boolean) obj).booleanValue(), (Map) obj2, 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S1500000_44(Pair pair, AdLpSecResourceProxy adLpSecResourceProxy, WebResourceRequest webResourceRequest, Pair pair2, Context context, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = pair;
        this.l5 = adLpSecResourceProxy;
        this.l4 = webResourceRequest;
        this.l3 = pair2;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S1500000_44(Pair pair, AdLpSecResourceProxy adLpSecResourceProxy, Pair pair2, Context context, String str, WebResourceRequest webResourceRequest, int i) {
        super(2);
        this.$t = i;
        this.l2 = pair;
        this.l5 = adLpSecResourceProxy;
        this.l3 = pair2;
        this.l1 = context;
        this.s0 = str;
        this.l4 = webResourceRequest;
    }
}
