package com.ss.android.ugc.aweme.follow_shoot;

import android.content.Context;
import android.view.Window;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class BaseToolsDetailPanelDialog extends DuxBasePanelDialog {
    public final void cancelAnimation() {
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.__res_0x7f1202dd);
        }
    }

    @Override // com.bytedance.dux.panel.BottomSheetDialog
    public boolean isFoldBreakPointAdapt() {
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return super.isFoldBreakPointAdapt();
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseToolsDetailPanelDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
