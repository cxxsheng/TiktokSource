package kotlin.jvm.internal;

import X.InterfaceC534120KqN;
import com.bytedance.ies.im.core.client.MessageModelImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes37.dex */
public class ALambdaS240S1100000_41 extends Lambda implements Function2 {
    public final int $t;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS240S1100000_41(MessageModelImpl messageModelImpl, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = messageModelImpl;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS240S1100000_41 aLambdaS240S1100000_41, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        MessageModelImpl messageModelImpl = (MessageModelImpl) aLambdaS240S1100000_41.l1;
        InterfaceC534120KqN interfaceC534120KqN = messageModelImpl.LIZLLL;
        if (interfaceC534120KqN != null) {
            interfaceC534120KqN.initMsgCallbackOnPush(messageModelImpl.LIZIZ, aLambdaS240S1100000_41.s0, zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS240S1100000_41 aLambdaS240S1100000_41, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        MessageModelImpl messageModelImpl = (MessageModelImpl) aLambdaS240S1100000_41.l1;
        InterfaceC534120KqN interfaceC534120KqN = messageModelImpl.LIZLLL;
        if (interfaceC534120KqN != null) {
            interfaceC534120KqN.initMsgCallbackOnPush(messageModelImpl.LIZIZ, aLambdaS240S1100000_41.s0, zBooleanValue);
        }
        return Unit.INSTANCE;
    }
}
