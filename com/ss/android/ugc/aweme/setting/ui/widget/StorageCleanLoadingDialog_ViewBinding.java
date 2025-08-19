package com.ss.android.ugc.aweme.setting.ui.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes5.dex */
public final class StorageCleanLoadingDialog_ViewBinding implements Unbinder {
    public StorageCleanLoadingDialog LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        StorageCleanLoadingDialog storageCleanLoadingDialog = this.LIZ;
        if (storageCleanLoadingDialog != null) {
            this.LIZ = null;
            storageCleanLoadingDialog.mDmtStatusView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public StorageCleanLoadingDialog_ViewBinding(StorageCleanLoadingDialog storageCleanLoadingDialog, View view) {
        this.LIZ = storageCleanLoadingDialog;
        storageCleanLoadingDialog.mDmtStatusView = (DmtStatusView) Utils.findRequiredViewAsType(view, R.id.uje, "field 'mDmtStatusView'", DmtStatusView.class);
    }
}
