package kotlin.jvm.internal;

import X.C14W0;
import X.C155P;
import X.C20315014Uf;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ALambdaS29S1101000_41 extends Lambda implements Function1 {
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

    public final C14W0 invoke$0(String str) {
        String str2 = this.s0;
        int i = this.i2;
        Set<String> setEmptySet = ((C20315014Uf) this.l1).LJI;
        if (setEmptySet == null) {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        return new C14W0(false, true, str, str2, i, null, setEmptySet, ((C20315014Uf) this.l1).LJII);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S1101000_41 aLambdaS29S1101000_41, Object obj) {
        return aLambdaS29S1101000_41.invoke$0((String) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S1101000_41 aLambdaS29S1101000_41, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        C155P.LIZIZ("read_address", null, null, false);
        AddressSDK addressSDK = AddressSDK.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch address error id=");
        sb.append(aLambdaS29S1101000_41.s0);
        sb.append(" type=");
        sb.append(aLambdaS29S1101000_41.i2);
        AddressSDK.LJ(StringBuilderCache.release(sb), th, 4);
        Function2 function2 = (Function2) aLambdaS29S1101000_41.l1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("请求失败：");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb2.append(message);
        function2.invoke(null, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S1101000_41(String str, int i, C20315014Uf c20315014Uf, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.l1 = c20315014Uf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS29S1101000_41(String str, String str2, int i, Function2<? super JSONObject, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.s0 = str;
        this.i2 = str2;
        this.l1 = i;
    }
}
