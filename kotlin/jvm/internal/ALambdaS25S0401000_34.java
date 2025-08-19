package kotlin.jvm.internal;

import X.AbstractViewOnClickListenerC1702500uIP;
import X.C05I4;
import X.C0MPV;
import X.C0MXR;
import X.C1710570uVQ;
import X.C581680Mkt;
import X.InterfaceC1706810uPM;
import X.InterfaceC1710720uVf;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterFirstFrameHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellComposeAdapter;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class ALambdaS25S0401000_34 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S0401000_34 aLambdaS25S0401000_34) {
        AdapterFirstFrameHelper adapterFirstFrameHelper = (AdapterFirstFrameHelper) aLambdaS25S0401000_34.l3;
        Message message = (Message) aLambdaS25S0401000_34.l1;
        adapterFirstFrameHelper.LIZ(aLambdaS25S0401000_34.i4, message, (List) aLambdaS25S0401000_34.l2, (Function0) aLambdaS25S0401000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS25S0401000_34 aLambdaS25S0401000_34) {
        AdapterFirstFrameHelper adapterFirstFrameHelper = ((CellComposeAdapter) aLambdaS25S0401000_34.l3).j;
        Message message = ((InterfaceC1706810uPM) aLambdaS25S0401000_34.l0).LJIIIIZZ().LIZ;
        int i = aLambdaS25S0401000_34.i4;
        List list = (List) aLambdaS25S0401000_34.l2;
        adapterFirstFrameHelper.LIZIZ(i, message, list, new ALambdaS25S0401000_34((CellComposeAdapter) aLambdaS25S0401000_34.l3, (CellComposeAdapter) aLambdaS25S0401000_34.l0, (InterfaceC1706810uPM) i, (int) aLambdaS25S0401000_34.l1, (C1710570uVQ) list, (List<Object>) 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS25S0401000_34 aLambdaS25S0401000_34) {
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.BIND_PAY_LOAD_STATE, new ALambdaS69S0301000_34(aLambdaS25S0401000_34.i4, (int) aLambdaS25S0401000_34.l1, (List<C581680Mkt<C05I4>>) aLambdaS25S0401000_34.l3, (C1710570uVQ) aLambdaS25S0401000_34.l2, (List<Object>) 9), new ALambdaS844S0100000_13((CellInteract) aLambdaS25S0401000_34.l0, 298));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S0401000_34 aLambdaS25S0401000_34) {
        InterfaceC1710720uVf interfaceC1710720uVf = ((CellComposeAdapter) aLambdaS25S0401000_34.l3).e;
        if (interfaceC1710720uVf != null) {
            interfaceC1710720uVf.LIZ(aLambdaS25S0401000_34.i4, ((CellComposeAdapter) aLambdaS25S0401000_34.l3).getItemCount(), ((InterfaceC1706810uPM) aLambdaS25S0401000_34.l0).LJIIIIZZ().LIZ);
        }
        C1710570uVQ c1710570uVQ = (C1710570uVQ) aLambdaS25S0401000_34.l1;
        C0MXR<?> data = ((InterfaceC1706810uPM) aLambdaS25S0401000_34.l0).LJIIIIZZ();
        c1710570uVQ.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        c1710570uVQ.u = data.LIZ;
        ((C1710570uVQ) aLambdaS25S0401000_34.l1).i2((InterfaceC1706810uPM) aLambdaS25S0401000_34.l0, aLambdaS25S0401000_34.i4, (List) aLambdaS25S0401000_34.l2);
        return (C1710570uVQ) aLambdaS25S0401000_34.l1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS25S0401000_34 aLambdaS25S0401000_34) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position = ");
        sb.append(aLambdaS25S0401000_34.i4);
        C0MPV.LIZ("CellPerf/total/bindContainer/before/bind", StringBuilderCache.release(sb), new ALambdaS123S0201000_34((C1710570uVQ) aLambdaS25S0401000_34.l3, (CellInteract) aLambdaS25S0401000_34.l0, aLambdaS25S0401000_34.i4, 16));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("position = ");
        sb2.append(aLambdaS25S0401000_34.i4);
        C0MPV.LIZ("CellPerf/total/bindState/before/bind", StringBuilderCache.release(sb2), new ALambdaS69S0301000_34((List) aLambdaS25S0401000_34.l1, (List<C581680Mkt<C05I4>>) aLambdaS25S0401000_34.l3, (C1710570uVQ) aLambdaS25S0401000_34.i4, (int) aLambdaS25S0401000_34.l2, (List<Object>) 10));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("position = ");
        sb3.append(aLambdaS25S0401000_34.i4);
        C0MPV.LIZ("CellPerf/bindState/total", StringBuilderCache.release(sb3), new ALambdaS69S0301000_34((List) aLambdaS25S0401000_34.l1, (List<C581680Mkt<C05I4>>) aLambdaS25S0401000_34.l3, (C1710570uVQ) aLambdaS25S0401000_34.i4, (int) aLambdaS25S0401000_34.l2, (List<Object>) 11));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("position = ");
        sb4.append(aLambdaS25S0401000_34.i4);
        C0MPV.LIZ("CellPerf/total/bindState/after/bind", StringBuilderCache.release(sb4), new ALambdaS69S0301000_34((List) aLambdaS25S0401000_34.l1, (List<C581680Mkt<C05I4>>) aLambdaS25S0401000_34.l3, (C1710570uVQ) aLambdaS25S0401000_34.i4, (int) aLambdaS25S0401000_34.l2, (List<Object>) 12));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("position = ");
        sb5.append(aLambdaS25S0401000_34.i4);
        C0MPV.LIZ("CellPerf/total/bindContainer/after/bind", StringBuilderCache.release(sb5), new ALambdaS123S0201000_34((C1710570uVQ) aLambdaS25S0401000_34.l3, (CellInteract) aLambdaS25S0401000_34.l0, aLambdaS25S0401000_34.i4, 17));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0401000_34(CellComposeAdapter cellComposeAdapter, CellComposeAdapter cellComposeAdapter2, InterfaceC1706810uPM interfaceC1706810uPM, int i, C1710570uVQ c1710570uVQ, List<Object> list) {
        super(0);
        this.$t = list;
        this.l3 = cellComposeAdapter;
        this.l0 = cellComposeAdapter2;
        this.i4 = interfaceC1706810uPM;
        this.l1 = i;
        this.l2 = c1710570uVQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0401000_34(CellComposeAdapter cellComposeAdapter, CellComposeAdapter cellComposeAdapter2, InterfaceC1706810uPM interfaceC1706810uPM, int i, List<Object> list, C1710570uVQ c1710570uVQ) {
        super(0);
        this.$t = c1710570uVQ;
        this.l3 = cellComposeAdapter;
        this.l0 = cellComposeAdapter2;
        this.i4 = interfaceC1706810uPM;
        this.l2 = i;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0401000_34(AdapterFirstFrameHelper adapterFirstFrameHelper, AdapterFirstFrameHelper adapterFirstFrameHelper2, Message message, int i, Function0<? extends AbstractViewOnClickListenerC1702500uIP<?>> function0, List<Object> list) {
        super(0);
        this.$t = list;
        this.l3 = adapterFirstFrameHelper;
        this.l1 = adapterFirstFrameHelper2;
        this.i4 = message;
        this.l0 = i;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0401000_34(int i, int i2, List<C581680Mkt<C05I4>> list, C1710570uVQ c1710570uVQ, List<Object> list2, CellInteract cellInteract) {
        super(0);
        this.$t = cellInteract;
        this.i4 = i;
        this.l1 = i2;
        this.l3 = list;
        this.l2 = c1710570uVQ;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S0401000_34(int i, int i2, C1710570uVQ c1710570uVQ, CellInteract cellInteract, List<C581680Mkt<C05I4>> list, List<Object> list2) {
        super(0);
        this.$t = list2;
        this.i4 = i;
        this.l3 = i2;
        this.l0 = c1710570uVQ;
        this.l1 = cellInteract;
        this.l2 = list;
    }
}
