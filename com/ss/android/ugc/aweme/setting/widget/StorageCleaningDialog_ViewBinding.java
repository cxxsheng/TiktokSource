package com.ss.android.ugc.aweme.setting.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes5.dex */
public final class StorageCleaningDialog_ViewBinding implements Unbinder {
    public StorageCleaningDialog LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        StorageCleaningDialog storageCleaningDialog = this.LIZ;
        if (storageCleaningDialog != null) {
            this.LIZ = null;
            storageCleaningDialog.mDoubleColorBallAnimationView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public StorageCleaningDialog_ViewBinding(StorageCleaningDialog storageCleaningDialog, View view) {
        this.LIZ = storageCleaningDialog;
        storageCleaningDialog.mDoubleColorBallAnimationView = (DoubleColorBallAnimationView) Utils.findRequiredViewAsType(view, R.id.ek7, "field 'mDoubleColorBallAnimationView'", DoubleColorBallAnimationView.class);
    }
}
