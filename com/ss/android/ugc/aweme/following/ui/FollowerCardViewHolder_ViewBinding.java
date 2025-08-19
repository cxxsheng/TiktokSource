package com.ss.android.ugc.aweme.following.ui;

import X.AnonymousClass1117;
import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes33.dex */
public class FollowerCardViewHolder_ViewBinding implements Unbinder {
    public AnonymousClass1117 LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        AnonymousClass1117 anonymousClass1117 = this.LIZ;
        if (anonymousClass1117 != null) {
            this.LIZ = null;
            anonymousClass1117.d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public FollowerCardViewHolder_ViewBinding(AnonymousClass1117 anonymousClass1117, View view) {
        this.LIZ = anonymousClass1117;
        anonymousClass1117.d = (TextView) Utils.findRequiredViewAsType(view, R.id._1_s_res_0x7f0ab7b0, "field 'tvFansSum'", TextView.class);
    }
}
