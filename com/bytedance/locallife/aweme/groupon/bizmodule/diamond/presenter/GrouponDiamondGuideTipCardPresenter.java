package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter;

import X.AbstractC986600bfj;
import X.C1466205hp;
import X.C982030bYM;
import X.C983400baZ;
import X.C983410baa;
import X.C983700bb3;
import X.C983970bbU;
import X.C984030bba;
import X.C986590bfi;
import X.C986730bfw;
import X.InterfaceC983990bbW;
import X.InterfaceC985860beX;
import X.InterfaceC987320bgt;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondGuideTipVO;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponDiamondGuideTipCardPresenter extends AbstractC986600bfj implements InterfaceC985860beX {
    public ViewGroup j;
    public C984030bba k;
    public final Lazy l;

    @Override // X.InterfaceC985860beX
    public final View LLLLZ() {
        return null;
    }

    @Override // X.InterfaceC985860beX
    public final View d0() {
        return null;
    }

    @Override // X.InterfaceC985860beX
    public final String getLynxSchema() {
        return null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC985860beX
    public final int getCardType() {
        C983410baa c983410baa;
        DiamondGuideTipVO diamondGuideTipVO;
        C983400baZ c983400baZ = this.f;
        if ((c983400baZ instanceof C983410baa) && (c983410baa = (C983410baa) c983400baZ) != null && (diamondGuideTipVO = c983410baa.LJ) != null) {
            return diamondGuideTipVO.getCardType();
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponDiamondGuideTipCardPresenter(C986730bfw vhContext) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(vhContext, 40));
    }

    @Override // X.AbstractC986600bfj
    public final void LJIIIIZZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r4d);
    }

    @Override // X.AbstractC986600bfj
    public final void LJII(C986590bfi model) {
        DiamondGuideTipVO diamondGuideTipVO;
        ElementGuideBubbleStruct elementGuideBubbleStruct;
        Intrinsics.checkNotNullParameter(model, "model");
        C983400baZ c983400baZ = this.f;
        if (!(c983400baZ instanceof C983410baa)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bind 数据不正确 ");
            sb.append(this.f);
            CrashlyticsWrapper.log(6, "GuideTipCard", StringBuilderCache.release(sb));
            return;
        }
        View viewXk1 = null;
        C983410baa c983410baa = (C983410baa) c983400baZ;
        if (c983410baa != null && (diamondGuideTipVO = c983410baa.LJ) != null) {
            InterfaceC987320bgt interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(this.c.LIZ.getLifecycleOwner());
            if (interfaceC987320bgtLIZ != null) {
                String target = diamondGuideTipVO.getTarget();
                if (target == null) {
                    target = "";
                }
                viewXk1 = interfaceC987320bgtLIZ.xk1(target);
            }
            Context context = this.d;
            if (context != null) {
                ViewGroup viewGroup = this.j;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                }
                C984030bba c984030bba = new C984030bba(this.c.LIZ);
                this.k = c984030bba;
                C1466205hp c1466205hpLJ = c984030bba.LJ(context, diamondGuideTipVO, viewXk1, new C983700bb3(this, diamondGuideTipVO));
                if (c1466205hpLJ != null) {
                    ViewGroup viewGroup2 = this.j;
                    if (viewGroup2 != null) {
                        c1466205hpLJ.getView();
                        viewGroup2.addView(c1466205hpLJ);
                    }
                    C984030bba c984030bba2 = this.k;
                    if (c984030bba2 != null && (elementGuideBubbleStruct = c984030bba2.LIZJ) != null) {
                        InterfaceC983990bbW interfaceC983990bbW = c984030bba2.LIZIZ;
                        if (interfaceC983990bbW != null) {
                            interfaceC983990bbW.LIZ(elementGuideBubbleStruct);
                        }
                        c984030bba2.LJI(elementGuideBubbleStruct, ImpressionData.Type.EXPOSE);
                        C983970bbU.LIZLLL(c984030bba2.LIZ.getPageType(), elementGuideBubbleStruct);
                        C983970bbU.LJI(c984030bba2.LIZ.getPageType(), elementGuideBubbleStruct);
                    }
                }
            }
        }
    }
}
