package kotlin.jvm.internal;

import X.InterfaceC1595350rVa;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS0S0310200_32 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public long j5;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0310200_32 aLambdaS0S0310200_32, Object obj) {
        String str;
        String str2;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        PinType pinType = (PinType) aLambdaS0S0310200_32.l2;
        if (pinType == null) {
            pinType = PinType.Unknown;
        }
        sendEvent.put("pin_type", pinType.getDesc());
        sendEvent.put("comment_id", String.valueOf(aLambdaS0S0310200_32.j4));
        if (aLambdaS0S0310200_32.z3) {
            str = "anchor";
        } else {
            str = "admin";
        }
        sendEvent.put("user_type", str);
        if (aLambdaS0S0310200_32.z3) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        sendEvent.put("is_anchor", str2);
        sendEvent.put("duration", String.valueOf(aLambdaS0S0310200_32.j5));
        List list = (List) aLambdaS0S0310200_32.l0;
        HighlightItem highlightItem = (HighlightItem) aLambdaS0S0310200_32.l1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC1595350rVa) it.next()).LJII(highlightItem, sendEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0310200_32 aLambdaS0S0310200_32, Object obj) {
        String str;
        String str2;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        PinType pinType = (PinType) aLambdaS0S0310200_32.l2;
        if (pinType == null) {
            pinType = PinType.Unknown;
        }
        sendEvent.put("pin_type", pinType.getDesc());
        sendEvent.put("comment_id", String.valueOf(aLambdaS0S0310200_32.j4));
        if (aLambdaS0S0310200_32.z3) {
            str = "anchor";
        } else {
            str = "admin";
        }
        sendEvent.put("user_type", str);
        if (aLambdaS0S0310200_32.z3) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        sendEvent.put("is_anchor", str2);
        sendEvent.put("duration", String.valueOf(aLambdaS0S0310200_32.j5));
        List list = (List) aLambdaS0S0310200_32.l0;
        HighlightItem highlightItem = (HighlightItem) aLambdaS0S0310200_32.l1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC1595350rVa) it.next()).LIZJ(highlightItem, sendEvent);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:boolean), (r1 I:kotlin.jvm.internal.ALambdaS0S0310200_32) (LINE:117637127) kotlin.jvm.internal.ALambdaS0S0310200_32.z3 boolean, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x000b: IPUT (r9 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0310200_32) (LINE:117637131) kotlin.jvm.internal.ALambdaS0S0310200_32.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S0310200_32(PinType pinType, PinType pinType2, long j, boolean z, long j2, List<? extends InterfaceC1595350rVa> list, HighlightItem highlightItem) {
        boolean z2;
        Object obj;
        super(1);
        this.$t = highlightItem;
        this.l2 = pinType;
        this.j4 = pinType2;
        this.z3 = z2;
        this.j5 = z ? 1L : 0L;
        this.l0 = obj;
        this.l1 = list;
    }
}
