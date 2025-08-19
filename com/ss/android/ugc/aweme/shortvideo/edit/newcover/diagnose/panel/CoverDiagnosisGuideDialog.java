package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel;

import X.C1228704kc;
import android.app.Dialog;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelImpl;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS886S0100000_2;

/* loaded from: classes44.dex */
public final class CoverDiagnosisGuideDialog extends DuxBasicPanel {
    @Override // com.bytedance.dux.panel.DuxBasicPanel, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        DuxBasePanelDialog duxBasePanelDialog;
        super.onStart();
        Dialog dialog = getDialog();
        if ((dialog instanceof DuxBasePanelDialog) && (duxBasePanelDialog = (DuxBasePanelDialog) dialog) != null) {
            duxBasePanelDialog.hideHeader();
        }
        View view = getConfig().LJ;
        if ((view instanceof C1228704kc) && view != null) {
            DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fbv);
            IMLVideoChannelService iMLVideoChannelServiceLJJIL = MLVideoChannelImpl.LJJIL();
            if (iMLVideoChannelServiceLJJIL != null) {
                iMLVideoChannelServiceLJJIL.LJJIFFI(AFLambdaS346S0000000_48.get$arr$(596), new ALambdaS886S0100000_2(duxImageView, 352));
            }
        }
    }
}
