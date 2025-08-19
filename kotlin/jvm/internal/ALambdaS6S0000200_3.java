package kotlin.jvm.internal;

import X.InterfaceC1786006sJ;
import com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager;
import com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayByteCastManager;
import com.bytedance.android.livesdk.chatroom.ui.RoomTimer;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes34.dex */
public class ALambdaS6S0000200_3 extends Lambda implements Function0 {
    public final int $t;
    public long j0;
    public long j1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS6S0000200_3 aLambdaS6S0000200_3) {
        Lazy lazy = LiveByteCastManager.LIZIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0000200_3 aLambdaS6S0000200_3) {
        return new RoomTimer(aLambdaS6S0000200_3.j1, aLambdaS6S0000200_3.j0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0000200_3 aLambdaS6S0000200_3) {
        return new RoomTimer(aLambdaS6S0000200_3.j1, aLambdaS6S0000200_3.j0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S0000200_3 aLambdaS6S0000200_3) {
        return new RoomTimer(aLambdaS6S0000200_3.j1, aLambdaS6S0000200_3.j0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS6S0000200_3 aLambdaS6S0000200_3) {
        return new RoomTimer(aLambdaS6S0000200_3.j1, aLambdaS6S0000200_3.j0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS6S0000200_3 aLambdaS6S0000200_3) {
        InterfaceC1786006sJ interfaceC1786006sJ;
        WeakReference<InterfaceC1786006sJ> weakReference = ReplayByteCastManager.LJ;
        if (weakReference != null && (interfaceC1786006sJ = weakReference.get()) != null) {
            interfaceC1786006sJ.onPositionChange(aLambdaS6S0000200_3.j1, aLambdaS6S0000200_3.j0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0000200_3(long j, long j2, int i) {
        super(0);
        this.$t = i;
        this.j1 = j;
        this.j0 = j2;
    }
}
