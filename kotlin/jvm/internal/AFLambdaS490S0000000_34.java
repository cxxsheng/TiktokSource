package kotlin.jvm.internal;

import X.C1737530vCu;
import X.C1750130vXE;
import X.C1750190vXK;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.streak.remind.StreakHintManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes29.dex */
public class AFLambdaS490S0000000_34 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(2);
    public final int $t;

    public static AFLambdaS490S0000000_34 get$arr$(int i) {
        AFLambdaS490S0000000_34 aFLambdaS490S0000000_34 = (AFLambdaS490S0000000_34) arr$.get(i);
        if (aFLambdaS490S0000000_34 != null) {
            return aFLambdaS490S0000000_34;
        }
        arr$.compareAndSet(i, null, new AFLambdaS490S0000000_34(i));
        return (AFLambdaS490S0000000_34) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS490S0000000_34(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS490S0000000_34 aFLambdaS490S0000000_34, Object obj, Object obj2, Object obj3) {
        String conversationId;
        ((Number) obj).intValue();
        Message message = (Message) obj2;
        if (message != null && (conversationId = message.getConversationId()) != null && !C1750130vXE.LIZJ(conversationId)) {
            long jLIZJ = C1737530vCu.LIZJ();
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setMyLastSendMessageTimeS(conversationId, jLIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS490S0000000_34 aFLambdaS490S0000000_34, Object obj, Object obj2, Object obj3) {
        List list = (List) obj;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String conversationId = ((Message) it.next()).getConversationId();
                StreakHintManager streakHintManager = StreakHintManager.LIZ;
                Intrinsics.checkNotNull(conversationId);
                streakHintManager.getClass();
                if (StreakHintManager.LIZIZ.contains(conversationId)) {
                    Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                    if (!C1750130vXE.LIZIZ(conversationId)) {
                        long jLIZJ = C1737530vCu.LIZJ();
                        IMKevaConfig.Companion.getClass();
                        C1750190vXK.LIZ().setMyLastReceiveMessageTimeS(conversationId, jLIZJ);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
