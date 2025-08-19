package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.bottombar;

import X.C094F;
import X.C1299140jnp;
import X.C1695730u7U;
import X.C20848816bT;
import X.C957103hu;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class PopTimePresenter extends LandscapeSimplePresenter {
    public DuxTextView f;
    public DuxTextView g;
    public int h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopTimePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        int i = C1299140jnp.LIZ;
        this.h = C1299140jnp.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter
    public final void LLJZ(LandscapeFeedItem model) {
        int iLJJIJL;
        C20848816bT c20848816bTLJIILJJIL;
        Intrinsics.checkNotNullParameter(model, "model");
        this.f = (DuxTextView) getQuery().find(R.id.tv_pop_time_total).view();
        this.g = (DuxTextView) getQuery().find(R.id.tv_pop_time_current).view();
        Aweme aweme = LLJLILLLLZIIL().getAweme();
        if (aweme != null) {
            iLJJIJL = C1695730u7U.LJJIJL(aweme);
        } else {
            iLJJIJL = 0;
        }
        this.i = iLJJIJL;
        DuxTextView duxTextView = this.f;
        DuxTextView duxTextView2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeTotal");
            duxTextView = null;
        }
        LLJZIJLIL(duxTextView, this.i);
        DuxTextView duxTextView3 = this.g;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeCurrent");
        } else {
            duxTextView2 = duxTextView3;
        }
        LLJZIJLIL(duxTextView2, 0);
        LLJLLL().i.observe(getQContext().lifecycleOwner(), new C957103hu(new ALambdaS935S0100000_51(this, 226)));
        LLJLLL().b.observe(getQContext().lifecycleOwner(), new C957103hu(new ALambdaS935S0100000_51(this, 227)));
        LLJLLL().c.observe(getQContext().lifecycleOwner(), new C957103hu(new ALambdaS935S0100000_51(this, 228)));
        LLJLLL().L0.observe(getQContext().lifecycleOwner(), new C957103hu(new ALambdaS935S0100000_51(this, 229)));
        LLJLLL().r.observe(getQContext().lifecycleOwner(), new C957103hu(new ALambdaS935S0100000_51(this, 230)));
        C094F viewModel = ICastService.LIZ.getInstance().getViewModel();
        if (viewModel != null && (c20848816bTLJIILJJIL = viewModel.LJIILJJIL()) != null) {
            c20848816bTLJIILJJIL.observe(getQContext().lifecycleOwner(), new C957103hu(new ALambdaS523S0200000_51(model, this, 43)));
        }
    }

    public final void LLJZIJLIL(DuxTextView duxTextView, int i) {
        int i2;
        StringBuilder sb = new StringBuilder();
        int i3 = i / 3600000;
        int i4 = (i / 60000) % 60;
        int i5 = ((i % 3600000) % 60000) / 1000;
        if (i3 > 0) {
            if (i3 > 99) {
                i2 = C1299140jnp.LIZJ;
            } else if (10 <= i3) {
                i2 = C1299140jnp.LIZIZ;
            } else {
                sb.append(0);
                i2 = C1299140jnp.LIZIZ;
            }
            this.h = i2;
            sb.append(i3);
            sb.append(Constants.COLON_SEPARATOR);
        }
        if (i4 >= 10) {
            sb.append(i4);
        } else if (i4 > 0) {
            sb.append(0);
            sb.append(i4);
        } else {
            sb.append("00");
        }
        sb.append(Constants.COLON_SEPARATOR);
        if (i5 >= 10) {
            sb.append(i5);
        } else if (i5 > 0) {
            sb.append(0);
            sb.append(i5);
        } else {
            sb.append("00");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        duxTextView.setText(string);
        int i6 = this.h;
        this.h = C1299140jnp.LIZ;
        if (duxTextView.getMinWidth() != i6) {
            duxTextView.setMinWidth(i6);
        }
    }
}
