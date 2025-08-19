package com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment;

import X.C1315590kEM;
import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes22.dex */
public class TimeUnlockFragment_ViewBinding implements Unbinder {
    public C1315590kEM LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C1315590kEM c1315590kEM = this.LIZ;
        if (c1315590kEM != null) {
            this.LIZ = null;
            c1315590kEM.g = null;
            c1315590kEM.h = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public TimeUnlockFragment_ViewBinding(C1315590kEM c1315590kEM, View view) {
        this.LIZ = c1315590kEM;
        c1315590kEM.g = (TextView) Utils.findOptionalViewAsType(view, R.id.txt_desc, "field 'desc'", TextView.class);
        c1315590kEM.h = (TextView) Utils.findOptionalViewAsType(view, R.id.txt_title, "field 'title'", TextView.class);
    }
}
