package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.ui;

import X.C1008660cFJ;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes17.dex */
public class MainPageNearByFragment_ViewBinding implements Unbinder {
    public C1008660cFJ LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C1008660cFJ c1008660cFJ = this.LIZ;
        if (c1008660cFJ != null) {
            this.LIZ = null;
            c1008660cFJ.l = null;
            c1008660cFJ.f2791m = null;
            c1008660cFJ.n = null;
            c1008660cFJ.o = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public MainPageNearByFragment_ViewBinding(C1008660cFJ c1008660cFJ, View view) {
        this.LIZ = c1008660cFJ;
        c1008660cFJ.l = (DmtTextView) Utils.findRequiredViewAsType(view, R.id.r20, "field 'nearbyTitle'", DmtTextView.class);
        c1008660cFJ.f2791m = (ImageView) Utils.findRequiredViewAsType(view, R.id.llb, "field 'nearbyTitleExpandImg'", ImageView.class);
        c1008660cFJ.n = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rjx, "field 'titleBarContainer'", RelativeLayout.class);
        c1008660cFJ.o = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.ggv, "field 'container'", FrameLayout.class);
        Utils.findRequiredViewAsType(view, R.id.xgi, "field 'titleBg'", ImageView.class);
    }
}
