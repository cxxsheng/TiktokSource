package kotlin.jvm.internal;

import X.C20433614qh;
import com.bytedance.ies.im.core.send.MessageTask;
import com.bytedance.im.core.internal.link.handler.IIMHandlerCenter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS30S0600000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S0600000_34 aLambdaS30S0600000_34, Object obj) {
        final Message message = (Message) obj;
        IIMHandlerCenter iIMHandlerCenterLJIIL = C20433614qh.LJIIL();
        final MessageTask messageTask = (MessageTask) aLambdaS30S0600000_34.l5;
        final Conversation conversation = (Conversation) aLambdaS30S0600000_34.l0;
        final Message message2 = (Message) aLambdaS30S0600000_34.l2;
        final List list = (List) aLambdaS30S0600000_34.l4;
        final List list2 = (List) aLambdaS30S0600000_34.l3;
        final Map map = (Map) aLambdaS30S0600000_34.l1;
        iIMHandlerCenterLJIIL.runInMainThread(new Runnable() { // from class: X.0ve9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1709990uUU interfaceC1709990uUULIZLLL = messageTask.LIZLLL();
                if (interfaceC1709990uUULIZLLL != null) {
                    interfaceC1709990uUULIZLLL.LIZ(conversation, message2);
                }
                List<Message> list3 = list;
                Message message3 = message;
                if (message3 == null) {
                    message3 = message2;
                }
                list3.add(message3);
                messageTask.LIZJ(conversation, list2, list, map);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S0600000_34 aLambdaS30S0600000_34, Object obj) {
        final IMError iMError = (IMError) obj;
        IIMHandlerCenter iIMHandlerCenterLJIIL = C20433614qh.LJIIL();
        final MessageTask messageTask = (MessageTask) aLambdaS30S0600000_34.l5;
        final Conversation conversation = (Conversation) aLambdaS30S0600000_34.l0;
        final Message message = (Message) aLambdaS30S0600000_34.l2;
        final Map map = (Map) aLambdaS30S0600000_34.l1;
        final List list = (List) aLambdaS30S0600000_34.l3;
        final List list2 = (List) aLambdaS30S0600000_34.l4;
        iIMHandlerCenterLJIIL.runInMainThread(new Runnable() { // from class: X.0ve8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1709990uUU interfaceC1709990uUULIZLLL = messageTask.LIZLLL();
                if (interfaceC1709990uUULIZLLL != null) {
                    interfaceC1709990uUULIZLLL.LIZIZ(conversation, message, iMError);
                }
                Map<Message, IMError> map2 = map;
                Message message2 = message;
                IMError iMError2 = iMError;
                if (iMError2 == null) {
                    iMError2 = IMError.LIZIZ().LIZ;
                    iMError2.LIZJ = "Unknown error";
                }
                map2.put(message2, iMError2);
                messageTask.LIZJ(conversation, list, list2, map);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS30S0600000_34(MessageTask messageTask, MessageTask messageTask2, Conversation conversation, Message message, List<Message> list, List<Message> list2, Map<Message, IMError> map) {
        super(1);
        this.$t = map;
        this.l5 = messageTask;
        this.l0 = messageTask2;
        this.l2 = conversation;
        this.l4 = message;
        this.l3 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS30S0600000_34(MessageTask messageTask, MessageTask messageTask2, Conversation conversation, Message message, Map<Message, IMError> map, List<Message> list, List<Message> list2) {
        super(1);
        this.$t = list2;
        this.l5 = messageTask;
        this.l0 = messageTask2;
        this.l2 = conversation;
        this.l1 = message;
        this.l3 = map;
        this.l4 = list;
    }
}
