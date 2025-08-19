package com.ss.android.ugc.aweme.bullet;

import android.app.Dialog;
import android.os.Bundle;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TranscodeInfoPanel extends DuxBasicPanel {
    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.bytedance.dux.panel.DuxBasePanelDialog");
        ((DuxBasePanelDialog) dialogOnCreateDialog).removeMinHeight();
        return dialogOnCreateDialog;
    }
}
