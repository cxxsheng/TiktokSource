package kotlin.jvm.internal;

import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.tt.miniapp.page.AppbrandSinglePage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public class ALambdaS21S0010000_11 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0010000_11(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S0010000_11 aLambdaS21S0010000_11, Object obj) {
        AppbrandSinglePage it = (AppbrandSinglePage) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setEnableLift(aLambdaS21S0010000_11.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S0010000_11 aLambdaS21S0010000_11, Object obj) {
        String str;
        ObjectSerializer objectSerializer = (ObjectSerializer) obj;
        Intrinsics.checkNotNullParameter(objectSerializer, "$this$null");
        if (aLambdaS21S0010000_11.z0) {
            str = "mix";
        } else {
            str = "web";
        }
        objectSerializer.key("renderType").value(str);
        return Unit.INSTANCE;
    }
}
