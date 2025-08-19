package com.ss.android.ugc.aweme.update.dialog.ui;

import android.os.Bundle;
import android.view.View;
import com.bytedance.dux.panel.DuxBasicPanel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class BottomUpdateDialogPanel extends DuxBasicPanel {
    public Runnable showListener;

    public final Runnable getShowListener() {
        return this.showListener;
    }

    public final void setShowListener(Runnable runnable) {
        this.showListener = runnable;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Runnable runnable = this.showListener;
        if (runnable != null) {
            runnable.run();
        }
    }
}
