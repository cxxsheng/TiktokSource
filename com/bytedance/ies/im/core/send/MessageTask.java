package com.bytedance.ies.im.core.send;

import X.C1724660us9;
import X.C1733220v5x;
import X.C1745310vPS;
import X.C1748690vUu;
import X.C20433614qh;
import X.C20437814rN;
import X.C20437914rO;
import X.InterfaceC1709990uUU;
import X.InterfaceC1754480veF;
import android.os.SystemClock;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS30S0600000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MessageTask {
    public static volatile int LJIIZILJ;
    public final int LIZ;
    public String LIZIZ;
    public List<? extends C1733220v5x> LIZJ;
    public Map<String, ? extends List<? extends LocalPropertyItem>> LIZLLL;
    public List<? extends Attachment> LJ;
    public Map<String, String> LJFF;
    public Map<C1733220v5x, ? extends Map<String, String>> LJI;
    public Map<String, String> LJII;
    public C1724660us9 LJIIIIZZ;
    public int LJIIIZ;
    public InterfaceC1754480veF LJIIJ;
    public ReferenceInfo LJIIJJI;
    public boolean LJIIL;
    public final Map<String, String> LJIILIIL;
    public int LJIILJJIL;
    public List<Message> LJIILL;
    public long LJIILLIIL;

    public MessageTask() {
        throw null;
    }

    public final InterfaceC1709990uUU LIZLLL() {
        InterfaceC1754480veF interfaceC1754480veF = this.LJIIJ;
        if (interfaceC1754480veF instanceof InterfaceC1709990uUU) {
            return (InterfaceC1709990uUU) interfaceC1754480veF;
        }
        return null;
    }

    public final String toString() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageTask{");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(this.LIZ);
        sb.append(", ");
        List<? extends C1733220v5x> list = this.LIZJ;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(this.LJIIL);
        sb.append(", ");
        sb.append(this.LJIILJJIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0107 A[PHI: r3
      0x0107: PHI (r3v3 java.util.Map<java.lang.String, java.lang.String>) = (r3v1 java.util.Map<java.lang.String, java.lang.String>), (r3v6 java.util.Map<java.lang.String, java.lang.String>) binds: [B:22:0x00fb, B:25:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.im.core.model.Message> LIZIZ() {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.im.core.send.MessageTask.LIZIZ():java.util.List");
    }

    public static String LJFF(Conversation conversation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Conversation{");
        sb.append(conversation.getConversationId());
        sb.append(", ");
        sb.append(conversation.isTemp());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(final Conversation conversation) {
        if (this.LJIILJJIL >= 2) {
            return;
        }
        this.LJIILJJIL = 2;
        final List<Message> listLIZIZ = LIZIZ();
        for (final Message message : listLIZIZ) {
            int i = this.LJIIIZ;
            if (i < 0 || i > 5) {
                i = 2;
            }
            message.setMsgStatus(i);
            MessageOperatorImpl.LIZIZ.LIZ(message, C1748690vUu.LIZLLL(null, AFLambdaS392S0000000_34.get$arr$(1), 1));
            C20433614qh.LJIIL().runInMainThread(new Runnable() { // from class: X.0veE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1754480veF interfaceC1754480veF = this.a.LJIIJ;
                    if (interfaceC1754480veF != null) {
                        interfaceC1754480veF.LIZLLL(conversation, message);
                    }
                }
            });
        }
        C20433614qh.LJIIL().runInMainThread(new Runnable() { // from class: X.0veB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1754480veF interfaceC1754480veF = this.a.LJIIJ;
                if (interfaceC1754480veF != null) {
                    interfaceC1754480veF.LIZJ(conversation, listLIZIZ);
                }
            }
        });
    }

    public MessageTask(Map map, int i) {
        this.LIZ = i;
        this.LJIIIZ = -1;
        this.LJIILIIL = map == null ? MapsKt__MapsKt.emptyMap() : map;
        this.LJIILJJIL = -1;
    }

    public final void LJ(Conversation conversation, boolean z) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConversationReady: ");
        sb.append(LJFF(conversation));
        sb.append(", ");
        sb.append(this);
        c20437914rO.LIZJ("MsgSender_Task", StringBuilderCache.release(sb));
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (z) {
            C1724660us9 c1724660us9 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(c1724660us9);
            c1724660us9.LJFF = true;
            C1724660us9 c1724660us92 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(c1724660us92);
            c1724660us92.LJI = jUptimeMillis - this.LJIILLIIL;
        } else {
            C1724660us9 c1724660us93 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(c1724660us93);
            c1724660us93.LJFF = false;
            C1724660us9 c1724660us94 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(c1724660us94);
            c1724660us94.LJI = 0L;
        }
        if (this.LJIIL) {
            LIZ(conversation);
            return;
        }
        if (this.LJIILJJIL >= 1) {
            return;
        }
        this.LJIILJJIL = 1;
        List<Message> listLIZIZ = LIZIZ();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Message msg : listLIZIZ) {
            MessageOperatorImpl messageOperatorImpl = MessageOperatorImpl.LIZIZ;
            Map<String, String> map = this.LJIILIIL;
            C1745310vPS c1745310vPS = new C1745310vPS(new ALambdaS30S0600000_34(this, (MessageTask) conversation, (Conversation) msg, (Message) arrayList, listLIZIZ, (List<Message>) linkedHashMap, (Map<Message, IMError>) 0), new ALambdaS30S0600000_34(this, (MessageTask) conversation, (Conversation) msg, (Message) linkedHashMap, (Map<Message, IMError>) listLIZIZ, (List<Message>) arrayList, (List<Message>) 1));
            messageOperatorImpl.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            MessageOperatorImpl.LJIIJJI(msg, map, c1745310vPS, 0, null);
        }
    }

    public final void LIZJ(Conversation conversation, List<Message> list, List<Message> list2, Map<Message, ? extends IMError> map) {
        int i;
        if (list2.size() + map.size() != list.size()) {
            return;
        }
        if (!list2.isEmpty()) {
            i = 2;
        } else {
            i = 3;
        }
        this.LJIILJJIL = i;
        InterfaceC1709990uUU interfaceC1709990uUULIZLLL = LIZLLL();
        if (interfaceC1709990uUULIZLLL != null) {
            interfaceC1709990uUULIZLLL.LJ(conversation, list2, map);
        }
    }
}
