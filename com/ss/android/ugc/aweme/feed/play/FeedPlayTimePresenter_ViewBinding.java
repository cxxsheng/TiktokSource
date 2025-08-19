package com.ss.android.ugc.aweme.feed.play;

import X.C1653420t1F;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes28.dex */
public class FeedPlayTimePresenter_ViewBinding implements Unbinder {
    public C1653420t1F LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C1653420t1F c1653420t1F = this.LIZ;
        if (c1653420t1F != null) {
            this.LIZ = null;
            c1653420t1F.l = null;
            c1653420t1F.f3544m = null;
            c1653420t1F.n = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public FeedPlayTimePresenter_ViewBinding(C1653420t1F c1653420t1F, View view) {
        this.LIZ = c1653420t1F;
        c1653420t1F.l = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.v_3, "field 'llRightMenu'", LinearLayout.class);
        c1653420t1F.f3544m = (ViewGroup) Utils.findRequiredViewAsType(view, R.id.bh4, "field 'llAwemeIntro'", ViewGroup.class);
        c1653420t1F.n = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.b3i, "field 'mBottomView'", FrameLayout.class);
    }
}
