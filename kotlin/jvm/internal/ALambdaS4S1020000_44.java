package kotlin.jvm.internal;

import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes40.dex */
public class ALambdaS4S1020000_44 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public boolean z1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1020000_44 aLambdaS4S1020000_44, Object obj) {
        ILiveRoomController performSubControllers = (ILiveRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.LJ(aLambdaS4S1020000_44.s0, aLambdaS4S1020000_44.z1, aLambdaS4S1020000_44.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1020000_44 aLambdaS4S1020000_44, Object obj) {
        ILiveRoomController performSubControllers = (ILiveRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onSpecificBehaviorUnload(aLambdaS4S1020000_44.s0, aLambdaS4S1020000_44.z1, aLambdaS4S1020000_44.z2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1020000_44(String str, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z1 = z;
        this.z2 = z2;
    }
}
