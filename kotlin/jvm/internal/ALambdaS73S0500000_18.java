package kotlin.jvm.internal;

import X.AbstractC745520T6d;
import X.C0T4Y;
import X.C0T5O;
import X.C0T5U;
import X.InterfaceC428000Gjb;
import android.app.Activity;
import android.view.View;
import com.bytedance.wave.kit.PerformanceMonitor;
import com.ss.android.ugc.aweme.autoretry.CancelPublishDialog;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public class ALambdaS73S0500000_18 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS73S0500000_18 aLambdaS73S0500000_18, Object obj, Object obj2) {
        C0T5U resolver = (C0T5U) obj;
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter((C0T4Y) obj2, "<anonymous parameter 1>");
        resolver.onOtherEvent(aLambdaS73S0500000_18.l3, (C0T5O) aLambdaS73S0500000_18.l2, (AbstractC745520T6d) aLambdaS73S0500000_18.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS73S0500000_18 aLambdaS73S0500000_18, Object obj, Object obj2) {
        InterfaceC428000Gjb interfaceC428000Gjb = (InterfaceC428000Gjb) obj;
        Intrinsics.checkNotNullParameter((View) obj2, "<unused var>");
        ((CancelPublishDialog) aLambdaS73S0500000_18.l4).onOptionClicked((Activity) aLambdaS73S0500000_18.l0, (CancelPublishDialog.Option) aLambdaS73S0500000_18.l2, (BaseShortVideoContext) aLambdaS73S0500000_18.l3);
        ((Ref.BooleanRef) aLambdaS73S0500000_18.l1).element = true;
        if (interfaceC428000Gjb != null) {
            interfaceC428000Gjb.dismiss();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S0500000_18(PerformanceMonitor performanceMonitor, Object obj, Map map, C0T5O c0t5o, AbstractC745520T6d abstractC745520T6d, int i) {
        super(2);
        this.$t = i;
        this.l4 = performanceMonitor;
        this.l3 = obj;
        this.l0 = map;
        this.l2 = c0t5o;
        this.l1 = abstractC745520T6d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S0500000_18(CancelPublishDialog cancelPublishDialog, Activity activity, CancelPublishDialog.Option option, BaseShortVideoContext baseShortVideoContext, Ref.BooleanRef booleanRef, int i) {
        super(2);
        this.$t = i;
        this.l4 = cancelPublishDialog;
        this.l0 = activity;
        this.l2 = option;
        this.l3 = baseShortVideoContext;
        this.l1 = booleanRef;
    }
}
