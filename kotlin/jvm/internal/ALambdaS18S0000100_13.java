package kotlin.jvm.internal;

import X.C1750780vYH;
import X.C1838840xqJ;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS18S0000100_13 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0000100_13(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS18S0000100_13 aLambdaS18S0000100_13, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 0);
        creativeMobEvent.appendParam("duration", String.valueOf(aLambdaS18S0000100_13.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S0000100_13 aLambdaS18S0000100_13, Object obj) {
        Conversation it = (Conversation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        if (C1750780vYH.LIZ(it.getLastMessage()) > aLambdaS18S0000100_13.j0 && (!it.isGroupChat() ? it.isSingleChat() : !(C1838840xqJ.LIZIZ.LIZJ().LJIIJ(it) || ConversationExtKt.LLD(it)))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S0000100_13 aLambdaS18S0000100_13, Object obj) {
        Conversation it = (Conversation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        if (C1750780vYH.LIZ(it.getLastMessage()) > aLambdaS18S0000100_13.j0 && (!it.isGroupChat() ? it.isSingleChat() : !(C1838840xqJ.LIZIZ.LIZJ().LJIIJ(it) || ConversationExtKt.LLD(it)))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
