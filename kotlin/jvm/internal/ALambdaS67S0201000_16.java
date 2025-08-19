package kotlin.jvm.internal;

import X.AbstractC678180Qc9;
import X.C08VT;
import X.C0SYF;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC678110Qc2;
import X.InterfaceC680880QgV;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterUIComponent;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS67S0201000_16 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS67S0201000_16 aLambdaS67S0201000_16, Object obj) {
        InterfaceC678110Qc2 interfaceC678110Qc2 = (InterfaceC678110Qc2) aLambdaS67S0201000_16.l1;
        Intrinsics.checkNotNull(interfaceC678110Qc2);
        interfaceC678110Qc2.LJJZZIII(false, aLambdaS67S0201000_16.i2, null, (AbstractC678180Qc9) aLambdaS67S0201000_16.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS67S0201000_16 aLambdaS67S0201000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C694510R5y c694510R5yHB0 = ((InterfaceC680880QgV) it).HB0();
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS67S0201000_16.l0;
        final Scene scene = (Scene) aLambdaS67S0201000_16.l1;
        final int i = aLambdaS67S0201000_16.i2;
        c694510R5yHB0.observe(lifecycleOwner, new C08VT() { // from class: X.08ey
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj2) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                Pair pair = (Pair) obj2;
                int iIntValue = ((Number) pair.getFirst()).intValue();
                int iIntValue2 = ((Number) pair.getSecond()).intValue();
                View viewFindViewById = scene.findViewById(i);
                if (viewFindViewById != null) {
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.topMargin = iIntValue + iIntValue2 + C1501905na.LIZIZ(92);
                    }
                    viewFindViewById.requestLayout();
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS67S0201000_16 aLambdaS67S0201000_16, Object obj) {
        String name;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InfiniFilterUIComponent) aLambdaS67S0201000_16.l1).getCreationData().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InfiniFilterUIComponent) aLambdaS67S0201000_16.l1).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", "clip_edit_page");
        creativeMobEvent.appendParam("filter_name", ((FilterBean) aLambdaS67S0201000_16.l0).getName());
        creativeMobEvent.appendParam("filter_id", ((FilterBean) aLambdaS67S0201000_16.l0).getId());
        EffectCategoryResponse effectCategoryResponseLIZ = C0SYF.LIZ((FilterBean) aLambdaS67S0201000_16.l0, ((InfiniFilterUIComponent) aLambdaS67S0201000_16.l1).N0().LJIIL());
        if (effectCategoryResponseLIZ == null || (name = effectCategoryResponseLIZ.getName()) == null) {
            name = "";
        }
        creativeMobEvent.appendParam("tab_name", name);
        creativeMobEvent.appendParam("filter_vlaue", aLambdaS67S0201000_16.i2);
        ((InfiniFilterUIComponent) aLambdaS67S0201000_16.l1).s0(creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S0201000_16(LifecycleOwner lifecycleOwner, Scene scene, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = lifecycleOwner;
        this.l1 = scene;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S0201000_16(InfiniFilterUIComponent infiniFilterUIComponent, FilterBean filterBean, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = infiniFilterUIComponent;
        this.l0 = filterBean;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S0201000_16(InterfaceC678110Qc2 interfaceC678110Qc2, int i, AbstractC678180Qc9 abstractC678180Qc9, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = interfaceC678110Qc2;
        this.i2 = i;
        this.l0 = abstractC678180Qc9;
    }
}
