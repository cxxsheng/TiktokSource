package com.ss.android.ugc.aweme.following.ui.filter;

import android.view.View;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FollowingListFiltersDelegate {
    public final View LIZ;
    public View LIZIZ;
    public final Lazy LIZJ;

    public final RecyclerView LIZIZ() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final View LIZ() {
        View viewInflate;
        if (this.LIZIZ == null) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.ioy);
            if (viewStub != null) {
                viewInflate = viewStub.inflate();
            } else {
                viewInflate = null;
            }
            this.LIZIZ = viewInflate;
        }
        View view = this.LIZIZ;
        Intrinsics.checkNotNull(view);
        return view;
    }

    public FollowingListFiltersDelegate(View viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.LIZ = viewStub;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 329));
    }
}
