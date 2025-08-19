package kotlin.jvm.internal;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.NewShootTogetherHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public class ALambdaS0S2410000_13 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public boolean z6;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2410000_13 aLambdaS0S2410000_13, Object obj) {
        Function0 it = (Function0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS0S2410000_13.z6) {
            NewShootTogetherHelper.LIZLLL((Message) aLambdaS0S2410000_13.l4, (NewShootTogetherContent) aLambdaS0S2410000_13.l2, aLambdaS0S2410000_13.s0, aLambdaS0S2410000_13.s1, "remain_friends");
            Function0 function0 = (Function0) aLambdaS0S2410000_13.l5;
            if (function0 != null) {
                function0.invoke();
            }
            it.invoke();
        } else {
            NewShootTogetherHelper.LIZLLL((Message) aLambdaS0S2410000_13.l4, (NewShootTogetherContent) aLambdaS0S2410000_13.l2, aLambdaS0S2410000_13.s0, aLambdaS0S2410000_13.s1, "participate");
            Function2 function2 = (Function2) aLambdaS0S2410000_13.l3;
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, it);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2410000_13 aLambdaS0S2410000_13, Object obj) {
        Function0 it = (Function0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS0S2410000_13.z6) {
            NewShootTogetherHelper.LIZLLL((Message) aLambdaS0S2410000_13.l4, (NewShootTogetherContent) aLambdaS0S2410000_13.l2, aLambdaS0S2410000_13.s0, aLambdaS0S2410000_13.s1, "remain_friends");
            Function2 function2 = (Function2) aLambdaS0S2410000_13.l3;
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, it);
            }
        } else {
            NewShootTogetherHelper.LIZLLL((Message) aLambdaS0S2410000_13.l4, (NewShootTogetherContent) aLambdaS0S2410000_13.l2, aLambdaS0S2410000_13.s0, aLambdaS0S2410000_13.s1, "participate");
            Function0 function0 = (Function0) aLambdaS0S2410000_13.l5;
            if (function0 != null) {
                function0.invoke();
            }
            it.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S2410000_13(boolean z, boolean z2, Message message, NewShootTogetherContent newShootTogetherContent, String str, String str2, Function2<? super Boolean, ? super Function0<Unit>, Unit> function2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.z6 = z;
        this.l4 = z2;
        this.l2 = message;
        this.s0 = newShootTogetherContent;
        this.s1 = str;
        this.l3 = str2;
        this.l5 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S2410000_13(boolean z, boolean z2, Message message, NewShootTogetherContent newShootTogetherContent, String str, String str2, Function0<Unit> function0, Function2<? super Boolean, ? super Function0<Unit>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.z6 = z;
        this.l4 = z2;
        this.l2 = message;
        this.s0 = newShootTogetherContent;
        this.s1 = str;
        this.l5 = str2;
        this.l3 = function0;
    }
}
