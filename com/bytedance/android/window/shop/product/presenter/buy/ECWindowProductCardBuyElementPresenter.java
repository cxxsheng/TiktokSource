package com.bytedance.android.window.shop.product.presenter.buy;

import X.AbstractC609120No3;
import X.C357840Dtj;
import X.C608970Nno;
import X.C609010Nns;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowProductCardBuyElementPresenter extends AbstractC609120No3<WindowV2ProductItemVO> {
    public final Lazy g;
    public final Lazy h;

    public final TextView LLJLIL() {
        return (TextView) this.g.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowProductCardBuyElementPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 797));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 798));
    }

    @Override // X.AbstractC609120No3
    public final void LLJJL(WindowV2ProductItemVO windowV2ProductItemVO) {
        C609010Nns c609010Nns;
        if ((windowV2ProductItemVO instanceof C608970Nno) && windowV2ProductItemVO != null) {
            this.h.getValue();
            Long l = windowV2ProductItemVO.c;
            if (l != null) {
                if (SourceType.Companion.isThirdParty(l.longValue()) || ((c609010Nns = windowV2ProductItemVO.z) != null && Intrinsics.areEqual(c609010Nns.LIZ, Boolean.TRUE))) {
                    LLJLIL().setMinWidth(C357840Dtj.LIZIZ(70));
                    TextView textViewLLJLIL = LLJLIL();
                    ViewGroup.LayoutParams layoutParams = LLJLIL().getLayoutParams();
                    layoutParams.width = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textViewLLJLIL, layoutParams);
                    return;
                }
                LLJLIL().setMinWidth(C357840Dtj.LIZIZ(70));
                TextView textViewLLJLIL2 = LLJLIL();
                ViewGroup.LayoutParams layoutParams2 = LLJLIL().getLayoutParams();
                layoutParams2.width = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textViewLLJLIL2, layoutParams2);
            }
        }
    }
}
