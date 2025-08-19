package kotlin.jvm.internal;

import X.C572240MPr;
import android.content.res.Resources;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS4S0220000_13 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0220000_13 aLambdaS4S0220000_13, Object obj) {
        String strLIZLLL;
        Function1 function1;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && (strLIZLLL = IMUserExtKt.LIZLLL(iMUser, (Conversation) aLambdaS4S0220000_13.l1, aLambdaS4S0220000_13.z2, aLambdaS4S0220000_13.z3)) != null && (function1 = (Function1) aLambdaS4S0220000_13.l0) != null) {
            function1.invoke(strLIZLLL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0220000_13 aLambdaS4S0220000_13, Object obj) throws Resources.NotFoundException {
        long jLongValue;
        IMMember iMMember = (IMMember) obj;
        int size = ((HashMap) aLambdaS4S0220000_13.l1).size();
        HashMap map = (HashMap) aLambdaS4S0220000_13.l1;
        Long l = (Long) map.get(map.keySet().iterator().next());
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        C572240MPr.LIZ(iMMember, size, jLongValue, aLambdaS4S0220000_13.z3, aLambdaS4S0220000_13.z2, (Conversation) aLambdaS4S0220000_13.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0220000_13(Conversation conversation, Conversation conversation2, boolean z, boolean z2, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = conversation;
        this.z2 = conversation2;
        this.z3 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0220000_13(HashMap map, HashMap<Long, Long> map2, boolean z, boolean z2, Conversation conversation) {
        super(1);
        this.$t = conversation;
        this.l1 = map;
        this.z3 = map2;
        this.z2 = z;
        this.l0 = z2;
    }
}
