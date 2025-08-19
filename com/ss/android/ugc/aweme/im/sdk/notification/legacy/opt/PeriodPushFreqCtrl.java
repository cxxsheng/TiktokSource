package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt;

import X.C0FQE;
import X.C1723450uqC;
import X.InterfaceC2246871CqA;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PeriodPushFreqCtrl implements InterfaceC2246871CqA {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC2246871CqA
    public final void LIZJ() {
        LIZLLL().clear();
    }

    public final Keva LIZLLL() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public final String LJ(Conversation conversation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZ());
        sb.append('_');
        sb.append(this.LIZJ);
        sb.append("_first_push_time_");
        sb.append(conversation.getConversationId());
        return StringBuilderCache.release(sb);
    }

    public final String LJFF(Conversation conversation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZ());
        sb.append('_');
        sb.append(this.LIZJ);
        sb.append("_pushed_count_");
        sb.append(conversation.getConversationId());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2246871CqA
    public final void LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        if (conversationLJII == null) {
            return;
        }
        long j = LIZLLL().getLong(LJ(conversationLJII), 0L);
        int i = 0;
        int i2 = LIZLLL().getInt(LJFF(conversationLJII), 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.LIZ;
        long j3 = (j + j2) - jCurrentTimeMillis;
        if (j3 < 0) {
            LIZLLL().storeLong(LJ(conversationLJII), jCurrentTimeMillis);
        } else {
            j2 = j3;
            i = i2;
        }
        IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePushRecord(");
        sb.append(this.LIZJ);
        sb.append("): [conversationId=");
        sb.append(conversationLJII.getConversationId());
        sb.append(", timeUntilNextPeriod=");
        sb.append(j2);
        sb.append(", pushedCount=");
        int i3 = i + 1;
        sb.append(i3);
        sb.append(']');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        LIZLLL().storeInt(LJFF(conversationLJII), i3);
    }

    @Override // X.InterfaceC2246871CqA
    public final boolean LIZIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        boolean z = true;
        if (conversationLJII == null) {
            return true;
        }
        long j = LIZLLL().getLong(LJ(conversationLJII), 0L);
        int i = LIZLLL().getInt(LJFF(conversationLJII), 0);
        long jCurrentTimeMillis = (j + this.LIZ) - System.currentTimeMillis();
        if (jCurrentTimeMillis >= 0 && i >= this.LIZIZ) {
            z = false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canPush(");
        sb.append(this.LIZJ);
        sb.append("): ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("└─[period=");
        sb2.append(this.LIZ);
        sb2.append(", countLimit=");
        sb2.append(this.LIZIZ);
        sb2.append(", conversationId=");
        sb2.append(conversationLJII.getConversationId());
        sb2.append(", timeUntilNextPeriod=");
        sb2.append(jCurrentTimeMillis);
        sb2.append(", pushedCount=");
        sb2.append(i);
        sb2.append(']');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        return z;
    }

    public PeriodPushFreqCtrl(long j, int i, String recordKeyInfix) {
        Intrinsics.checkNotNullParameter(recordKeyInfix, "recordKeyInfix");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = recordKeyInfix;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(258));
    }
}
