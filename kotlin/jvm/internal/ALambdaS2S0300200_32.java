package kotlin.jvm.internal;

import X.InterfaceC1578860r4z;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS2S0300200_32 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0300200_32 aLambdaS2S0300200_32, Object obj) {
        InterfaceC1578860r4z it = (InterfaceC1578860r4z) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.M4(aLambdaS2S0300200_32.j4, aLambdaS2S0300200_32.j3, (Long) aLambdaS2S0300200_32.l1, (Long) aLambdaS2S0300200_32.l2, (Throwable) aLambdaS2S0300200_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0300200_32 aLambdaS2S0300200_32, Object obj) {
        ((ChatChannelManager) aLambdaS2S0300200_32.l2).cl1(new ALambdaS2S0300200_32(aLambdaS2S0300200_32.j4, aLambdaS2S0300200_32.j3, (Long) aLambdaS2S0300200_32.l0, (Long) aLambdaS2S0300200_32.l1, (Throwable) obj, 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0300200_32(long j, long j2, Long l, Long l2, Throwable th, int i) {
        super(1);
        this.$t = i;
        this.j4 = j;
        this.j3 = j2;
        this.l1 = l;
        this.l2 = l2;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0300200_32(ChatChannelManager chatChannelManager, long j, long j2, Long l, Long l2, int i) {
        super(1);
        this.$t = i;
        this.l2 = chatChannelManager;
        this.j4 = j;
        this.j3 = j2;
        this.l0 = l;
        this.l1 = l2;
    }
}
