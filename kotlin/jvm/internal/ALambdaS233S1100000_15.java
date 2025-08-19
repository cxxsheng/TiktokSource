package kotlin.jvm.internal;

import X.C0P2L;
import X.C0P5A;
import X.InterfaceC642470P1u;
import X.InterfaceC642540P2b;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public class ALambdaS233S1100000_15 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS233S1100000_15(InterfaceC642470P1u interfaceC642470P1u, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = interfaceC642470P1u;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS233S1100000_15 aLambdaS233S1100000_15, Object obj, Object obj2) {
        String methodName = (String) obj;
        HashMap hashMap = (HashMap) obj2;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(hashMap, "hashMap");
        InterfaceC642540P2b interfaceC642540P2bLJIILL = ((InterfaceC642470P1u) aLambdaS233S1100000_15.l1).LJIILL();
        if (interfaceC642540P2bLJIILL != null) {
            EventCategory eventCategory = EventCategory.RTC_ROOM_EVENT;
            C0P5A c0p5a = new C0P5A(methodName);
            hashMap.put("eventRoomId", aLambdaS233S1100000_15.s0);
            interfaceC642540P2bLJIILL.LIZJ(new C0P2L(eventCategory, c0p5a, hashMap));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS233S1100000_15 aLambdaS233S1100000_15, Object obj, Object obj2) {
        String methodName = (String) obj;
        HashMap hashMap = (HashMap) obj2;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(hashMap, "hashMap");
        InterfaceC642540P2b interfaceC642540P2bLJIILL = ((InterfaceC642470P1u) aLambdaS233S1100000_15.l1).LJIILL();
        if (interfaceC642540P2bLJIILL != null) {
            EventCategory eventCategory = EventCategory.RTC_ROOM_EVENT_EX;
            C0P5A c0p5a = new C0P5A(methodName);
            hashMap.put("eventRoomId", aLambdaS233S1100000_15.s0);
            interfaceC642540P2bLJIILL.LIZJ(new C0P2L(eventCategory, c0p5a, hashMap));
        }
        return Unit.INSTANCE;
    }
}
