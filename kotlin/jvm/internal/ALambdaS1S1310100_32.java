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
public class ALambdaS1S1310100_32 extends Lambda implements Function1 {
    public final int $t;
    public long j5;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1310100_32 aLambdaS1S1310100_32, Object obj) {
        String str;
        String str2;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        PinType pinType = (PinType) aLambdaS1S1310100_32.l3;
        if (pinType == null) {
            pinType = PinType.Unknown;
        }
        sendEvent.put("pin_type", pinType.getDesc());
        sendEvent.put("comment_id", String.valueOf(aLambdaS1S1310100_32.j5));
        sendEvent.put("comment_content", aLambdaS1S1310100_32.s0);
        if (aLambdaS1S1310100_32.z4) {
            str = "anchor";
        } else {
            str = "admin";
        }
        sendEvent.put("user_type", str);
        if (aLambdaS1S1310100_32.z4) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        sendEvent.put("is_anchor", str2);
        List list = (List) aLambdaS1S1310100_32.l1;
        HighlightItem highlightItem = (HighlightItem) aLambdaS1S1310100_32.l2;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC1595350rVa) it.next()).LJI(highlightItem, sendEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1310100_32 aLambdaS1S1310100_32, Object obj) {
        String str;
        String str2;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        PinType pinType = (PinType) aLambdaS1S1310100_32.l3;
        if (pinType == null) {
            pinType = PinType.Unknown;
        }
        sendEvent.put("pin_type", pinType.getDesc());
        sendEvent.put("comment_id", String.valueOf(aLambdaS1S1310100_32.j5));
        sendEvent.put("comment_content", aLambdaS1S1310100_32.s0);
        if (aLambdaS1S1310100_32.z4) {
            str = "anchor";
        } else {
            str = "admin";
        }
        sendEvent.put("user_type", str);
        if (aLambdaS1S1310100_32.z4) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        sendEvent.put("is_anchor", str2);
        List list = (List) aLambdaS1S1310100_32.l1;
        HighlightItem highlightItem = (HighlightItem) aLambdaS1S1310100_32.l2;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC1595350rVa) it.next()).LJ(highlightItem, sendEvent);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS1S1310100_32) (LINE:117637127) kotlin.jvm.internal.ALambdaS1S1310100_32.s0 java.lang.String, block:B:2:0x0000 */
    public ALambdaS1S1310100_32(PinType pinType, PinType pinType2, long j, String str, boolean z, List<? extends InterfaceC1595350rVa> list, HighlightItem highlightItem) {
        String str2;
        super(1);
        this.$t = highlightItem;
        this.l3 = pinType;
        this.j5 = pinType2;
        this.s0 = str2;
        this.z4 = str;
        this.l1 = z;
        this.l2 = list;
    }
}
