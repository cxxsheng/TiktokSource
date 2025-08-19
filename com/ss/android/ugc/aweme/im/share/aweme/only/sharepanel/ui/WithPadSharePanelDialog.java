package com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui;

import X.C1089860eMH;
import X.C1273204rn;
import X.C1DE8;
import X.C2256591DDy;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class WithPadSharePanelDialog extends SharePanelDialog implements C1DE8 {
    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // X.C1DE8
    public PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return null;
        }
        return getSharePanelConfig().LJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WithPadSharePanelDialog(Fragment fragment, C1089860eMH sharePanelConfig, Context inContext, int i) {
        super(fragment, sharePanelConfig, inContext, i);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(sharePanelConfig, "sharePanelConfig");
        Intrinsics.checkNotNullParameter(inContext, "inContext");
    }
}
