package com.ss.android.ugc.aweme.feed.play;

import X.C1666750tMk;
import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;

/* loaded from: classes13.dex */
public class FeedPlayCommercialPresenter_ViewBinding implements Unbinder {
    public C1666750tMk LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        if (this.LIZ != null) {
            this.LIZ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public FeedPlayCommercialPresenter_ViewBinding(C1666750tMk c1666750tMk, View view) {
        this.LIZ = c1666750tMk;
        Utils.findRequiredViewAsType(view, R.id.jm, "field 'mWidgetContainer'", PenetrateTouchRelativeLayout.class);
        c1666750tMk.getClass();
        c1666750tMk.l = Utils.findRequiredView(view, R.id.j8a, "field 'mGradualBottomView'");
        c1666750tMk.f3602m = Utils.findRequiredView(view, R.id.p___res_0x7f0a6c65, "field 'lynxTopLabelFrame'");
    }
}
