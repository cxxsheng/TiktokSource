package com.bytedance.android.window.shop.product.presenter.others;

import X.AbstractC609120No3;
import X.C321390Cc2;
import X.C608970Nno;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowProductCardLiveHotPlayBackElementPresenter extends AbstractC609120No3<WindowV2ProductItemVO> {
    public C608970Nno g;
    public final Lazy h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowProductCardLiveHotPlayBackElementPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 816));
    }

    @Override // X.AbstractC609120No3
    public final void LLJJL(WindowV2ProductItemVO windowV2ProductItemVO) {
        C608970Nno c608970Nno;
        if ((windowV2ProductItemVO instanceof C608970Nno) && (c608970Nno = (C608970Nno) windowV2ProductItemVO) != null) {
            this.g = c608970Nno;
            if (c608970Nno.S == null) {
                ((View) this.h.getValue()).setVisibility(8);
            } else {
                ((View) this.h.getValue()).setVisibility(0);
            }
            C321390Cc2.LIZIZ((View) this.h.getValue(), null, "bind_store_product_card", new ALambdaS898S0100000_14(this, 492));
        }
    }
}
