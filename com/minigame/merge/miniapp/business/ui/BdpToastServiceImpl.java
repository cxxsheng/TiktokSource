package com.minigame.merge.miniapp.business.ui;

import android.app.Activity;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.appbase.ui.toast.BdpToastService;
import com.bytedance.bdp.appbase.ui.toast.ToastView;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IToastView;

/* loaded from: classes43.dex */
public class BdpToastServiceImpl extends BdpToastService {
    public BdpToastServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    @Override // com.bytedance.bdp.appbase.ui.toast.BdpToastService
    public void makeText(Activity activity, final CharSequence charSequence, final long j, String str, String str2, final BdpToastService.CreateToastCallback createToastCallback) {
        final IToastView iToastViewCreateToastView = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).createToastView(activity);
        if (iToastViewCreateToastView == null) {
            iToastViewCreateToastView = new ToastView(activity);
        }
        BdpToast bdpToast = new BdpToast(activity, iToastViewCreateToastView);
        BdpToastService.CreateToastCallback createToastCallback2 = new BdpToastService.CreateToastCallback() { // from class: X.1CEN
            @Override // com.bytedance.bdp.appbase.ui.toast.BdpToastService.CreateToastCallback
            public final void onSucceed() {
            }

            @Override // com.bytedance.bdp.appbase.ui.toast.BdpToastService.CreateToastCallback
            public final void onFailed(String str3) {
                createToastCallback.onFailed(str3);
            }

            @Override // com.bytedance.bdp.appbase.ui.toast.BdpToastService.CreateToastCallback
            public final void onSucceed(BdpToast bdpToast2) {
                bdpToast2.setDuration(j);
                if (iToastViewCreateToastView.getIconVisibility()) {
                    bdpToast2.setText(CharacterUtils.trimString((String) charSequence, 16, false, "..."));
                } else {
                    bdpToast2.setText(charSequence);
                }
                createToastCallback.onSucceed(bdpToast2);
            }
        };
        bdpToast.setIcon(str);
        createToastCallback2.onSucceed(bdpToast);
    }
}
