package kotlin.jvm.internal;

import X.C1576730r1Y;
import X.C1578730r4m;
import X.C1578830r4w;
import X.C1578840r4x;
import X.C1578850r4y;
import X.C1578900r53;
import X.C1579830r6Y;
import X.C266750AQs;
import X.C941030aUE;
import X.C944890aaS;
import X.InterfaceC1579180r5V;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityTraceMonitor;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS10S0100200_32 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public long j2;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0100200_32 aLambdaS10S0100200_32, Object obj) {
        Throwable th = (Throwable) obj;
        String reason = C1578840r4x.LIZ(th);
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("join failed, reason is ");
        sb.append(reason);
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        Boolean bool = C1578830r4w.LIZ;
        long j = aLambdaS10S0100200_32.j2;
        int iLJFF = C1578830r4w.LJFF(th);
        String strLJI = C1578830r4w.LJI(th);
        long jLIZLLL = C1578830r4w.LIZLLL(Long.valueOf(j));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, C1578830r4w.LJ(th));
        C944890aaS c944890aaS = new C944890aaS(iLJFF, strLJI, jLIZLLL, linkedHashMap);
        c944890aaS.LIZ(InteractivityMonitor.Event.ChatChannelJoin);
        Boolean reportTraceEnable = C1578830r4w.LIZ;
        Intrinsics.checkNotNullExpressionValue(reportTraceEnable, "reportTraceEnable");
        if (reportTraceEnable.booleanValue()) {
            c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.ChatChannelJoin);
        }
        ((ChatChannelManager) aLambdaS10S0100200_32.l0).cl1(new ALambdaS58S0100100_32(aLambdaS10S0100200_32.j1, th, 19));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0100200_32 aLambdaS10S0100200_32, Object obj) {
        String string;
        C941030aUE c941030aUE = (C941030aUE) obj;
        ((ChatChannelManager) aLambdaS10S0100200_32.l0).hl1(aLambdaS10S0100200_32.j1, false);
        ChatChannel chatChannelZk1 = ChatChannelManager.Zk1((ChatChannelManager) aLambdaS10S0100200_32.l0, ((C1579830r6Y) c941030aUE.data).LIZ, true, 0L, 12);
        if (chatChannelZk1 != null) {
            long j = aLambdaS10S0100200_32.j2;
            ChatChannelManager chatChannelManager = (ChatChannelManager) aLambdaS10S0100200_32.l0;
            C1578850r4y.LJIIIZ(chatChannelZk1);
            Boolean bool = C1578830r4w.LIZ;
            C1578830r4w.LJIIIZ(chatChannelZk1, c941030aUE.logId, j);
            if (C1576730r1Y.LIZIZ(chatChannelManager.b, chatChannelManager.a)) {
                String strValueOf = String.valueOf(chatChannelZk1.e);
                PropertyOwner<Boolean> propertyOwner = chatChannelZk1.f6596t;
                propertyOwner.getClass();
                boolean zBooleanValue = propertyOwner.c.booleanValue();
                C266750AQs c266750AQs = chatChannelZk1.i;
                if (c266750AQs == null || (string = Long.valueOf(c266750AQs.LIZ).toString()) == null) {
                    string = "0";
                }
                C1578900r53.LIZ("join", false, zBooleanValue, chatChannelZk1.k, strValueOf, string, String.valueOf(chatChannelZk1.a), String.valueOf(chatChannelZk1.f));
            }
            chatChannelManager.cl1(new ALambdaS916S0100000_32((InterfaceC1579180r5V) chatChannelZk1, 572));
            chatChannelManager.g80(chatChannelZk1.a);
            chatChannelManager.kl1();
            C1578730r4m.LJFF();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0100200_32(ChatChannelManager chatChannelManager, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = chatChannelManager;
        this.j1 = j;
        this.j2 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0100200_32(long j, ChatChannelManager chatChannelManager, long j2, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = chatChannelManager;
        this.j1 = j2;
    }
}
