package com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter;

import X.C0ME3;
import X.C14MT;
import Y.ASListenerS28S0100000_40;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes36.dex */
public final class TopDividerPresenter extends C14MT {
    public static final int j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final C0ME3 g;
    public View h;
    public RecyclerView i;

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJLIL() {
        this.h = LLJL(R.id.divider);
        this.i = (RecyclerView) LLJL(R.id.cyz);
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJJL() {
        this.g.y31().LJIIIZ(new ALambdaS924S0100000_40(this, 17));
        RecyclerView recyclerView = this.i;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(new ASListenerS28S0100000_40(this, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopDividerPresenter(PageContext pageContext, C0ME3 c2Context) {
        super(pageContext);
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.g = c2Context;
    }
}
