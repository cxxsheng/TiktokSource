package com.ss.android.ugc.aweme.compliance.protection.widgets;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes5.dex */
public class DmtStatusViewDialog_ViewBinding implements Unbinder {
    public DmtStatusViewDialog LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        DmtStatusViewDialog dmtStatusViewDialog = this.LIZ;
        if (dmtStatusViewDialog != null) {
            this.LIZ = null;
            dmtStatusViewDialog.mDmtStatusView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public DmtStatusViewDialog_ViewBinding(DmtStatusViewDialog dmtStatusViewDialog, View view) {
        this.LIZ = dmtStatusViewDialog;
        dmtStatusViewDialog.mDmtStatusView = (DmtStatusView) Utils.findRequiredViewAsType(view, R.id.uje, "field 'mDmtStatusView'", DmtStatusView.class);
    }
}
