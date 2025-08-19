package com.ss.android.ugc.aweme.shareplatform.ui;

import X.C1069070dok;
import X.C1086920eHX;
import X.C1DE8;
import X.C2256591DDy;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShareDialogPanelWithPad extends CommonShareDialogPanel implements C1DE8 {
    @Override // com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel
    public String getBtm() {
        return "a1128.b90453";
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel
    public String getSence() {
        return "ShareDialogPanelWithPad";
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel, X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f0618ee, false, null, null, false, true, false, true, false, false, 3934);
    }

    @Override // X.C1DE8
    public PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
        SharePanelModel sharePanelModel;
        C1086920eHX c1086920eHXLJIIJ;
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return null;
        }
        C1069070dok panelModel = getPanelModel();
        if (!(panelModel instanceof SharePanelModel) || (sharePanelModel = (SharePanelModel) panelModel) == null || (c1086920eHXLJIIJ = sharePanelModel.LJIIJ()) == null) {
            return null;
        }
        return c1086920eHXLJIIJ.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel, X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View view;
        View viewFindViewById = findViewById(R.id.x5b);
        if (viewFindViewById != null) {
            Object parent = viewFindViewById.getParent();
            if ((parent instanceof View) && (view = (View) parent) != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(0, 0, 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareDialogPanelWithPad(Context inContext, Fragment fragment, int i) {
        super(inContext, fragment, i, false);
        Intrinsics.checkNotNullParameter(inContext, "inContext");
    }
}
