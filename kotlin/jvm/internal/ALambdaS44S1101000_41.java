package kotlin.jvm.internal;

import X.C14W0;
import X.C20315014Uf;
import X.InterfaceC534120KqN;
import com.bytedance.ies.im.core.client.MessageModelImpl;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ALambdaS44S1101000_41 extends Lambda implements Function2 {
    public final int $t;
    public int i2;
    public Object l1;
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

    public final C14W0 invoke$0(String str, JSONObject jSONObject) {
        String str2 = this.s0;
        int i = this.i2;
        Set<String> setEmptySet = ((C20315014Uf) this.l1).LJI;
        if (setEmptySet == null) {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        return new C14W0(true, true, str, str2, i, jSONObject, setEmptySet, ((C20315014Uf) this.l1).LJII);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS44S1101000_41 aLambdaS44S1101000_41, Object obj, Object obj2) {
        return aLambdaS44S1101000_41.invoke$0((String) obj, (JSONObject) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS44S1101000_41 aLambdaS44S1101000_41, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        MessageModelImpl messageModelImpl = (MessageModelImpl) aLambdaS44S1101000_41.l1;
        InterfaceC534120KqN interfaceC534120KqN = messageModelImpl.LIZLLL;
        if (interfaceC534120KqN != null) {
            interfaceC534120KqN.initMsgCallbackOnPush(messageModelImpl.LIZIZ, aLambdaS44S1101000_41.s0, zBooleanValue);
        }
        ((MessageModelImpl) aLambdaS44S1101000_41.l1).LJII(aLambdaS44S1101000_41.i2, aLambdaS44S1101000_41.s0, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S1101000_41(MessageModelImpl messageModelImpl, String str, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = messageModelImpl;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S1101000_41(String str, int i, C20315014Uf c20315014Uf, int i2) {
        super(2);
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.l1 = c20315014Uf;
    }
}
