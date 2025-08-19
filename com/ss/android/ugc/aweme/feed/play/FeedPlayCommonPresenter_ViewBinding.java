package com.ss.android.ugc.aweme.feed.play;

import X.C1656400t63;
import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;

/* loaded from: classes13.dex */
public class FeedPlayCommonPresenter_ViewBinding implements Unbinder {
    public C1656400t63 LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        if (this.LIZ != null) {
            this.LIZ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public FeedPlayCommonPresenter_ViewBinding(C1656400t63 c1656400t63, View view) {
        this.LIZ = c1656400t63;
        Utils.findRequiredViewAsType(view, R.id.jm, "field 'mWidgetContainer'", PenetrateTouchRelativeLayout.class);
        c1656400t63.getClass();
    }
}
