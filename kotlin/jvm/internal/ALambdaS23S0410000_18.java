package kotlin.jvm.internal;

import X.C1395270mIs;
import X.C1G59;
import X.InterfaceC741680SwN;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public class ALambdaS23S0410000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S0410000_18 aLambdaS23S0410000_18) {
        C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "stopLive() seek done");
        C1395270mIs.LIZLLL(0L, new ALambdaS23S0410000_18((InfiniWindowsPreviewComponent) aLambdaS23S0410000_18.l3, (InterfaceC741680SwN) aLambdaS23S0410000_18.l0, (Ref.BooleanRef) aLambdaS23S0410000_18.l2, (InfiniWindow) aLambdaS23S0410000_18.l1, aLambdaS23S0410000_18.z4, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S0410000_18 aLambdaS23S0410000_18) {
        if (((InfiniWindowsPreviewComponent) aLambdaS23S0410000_18.l3).x0((InterfaceC741680SwN) aLambdaS23S0410000_18.l0) != InfiniWindowsPreviewApi.LivePlayState.ToStopAnim && ((InfiniWindowsPreviewComponent) aLambdaS23S0410000_18.l3).x0((InterfaceC741680SwN) aLambdaS23S0410000_18.l0) != InfiniWindowsPreviewApi.LivePlayState.ToStop) {
            ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopLive() cancel cause livePlayState = ");
            sb.append(((InfiniWindowsPreviewComponent) aLambdaS23S0410000_18.l3).x0((InterfaceC741680SwN) aLambdaS23S0410000_18.l0));
            C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        } else {
            ((InterfaceC741680SwN) aLambdaS23S0410000_18.l0).getEditor().LJIJJ.invoke().LJIIJ().play();
            Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS23S0410000_18.l2;
            InfiniWindowsPreviewComponent.Q0((InfiniWindowsPreviewComponent) aLambdaS23S0410000_18.l3, (InterfaceC741680SwN) aLambdaS23S0410000_18.l0, booleanRef, (InfiniWindow) aLambdaS23S0410000_18.l1, aLambdaS23S0410000_18.z4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0410000_18(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, InterfaceC741680SwN interfaceC741680SwN, Ref.BooleanRef booleanRef, InfiniWindow infiniWindow, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l3 = infiniWindowsPreviewComponent;
        this.l0 = interfaceC741680SwN;
        this.l2 = booleanRef;
        this.l1 = infiniWindow;
        this.z4 = z;
    }
}
