package com.minigame.merge.miniapp.business.rank;

import X.InterfaceC1230204kr;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RankFailDialog extends DialogFragment {
    public final BdpAppContext bdpContext;
    public InterfaceC1230204kr callBack;
    public final String picBackGroundUrl;

    public final InterfaceC1230204kr getCallBack() {
        return this.callBack;
    }

    public final void setCallBack(InterfaceC1230204kr interfaceC1230204kr) {
        Intrinsics.checkNotNullParameter(interfaceC1230204kr, "<set-?>");
        this.callBack = interfaceC1230204kr;
    }

    public RankFailDialog(BdpAppContext bdpContext, InterfaceC1230204kr callBack) {
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.bdpContext = bdpContext;
        this.callBack = callBack;
        this.picBackGroundUrl = "https://lf6-mg-developer.dailygn.com/obj/minigame-developer-public/static/images/rank_list/mgl_m_rank_list_background.png";
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Window window2;
        Window window3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = null;
        if (dialog != null && (window3 = dialog.getWindow()) != null) {
            attributes = window3.getAttributes();
        }
        if (attributes != null) {
            attributes.width = -2;
            attributes.height = -2;
        }
        if (this.bdpContext.getAppInfo().isLandScape()) {
            if (attributes != null) {
                attributes.width = -2;
                attributes.gravity = 80;
            }
        } else if (attributes != null) {
            attributes.width = -1;
            attributes.gravity = 80;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            window2.setAttributes(attributes);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null) {
            window.setType(1);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qu__res_0x7f0a6fb0), new ACListenerS40S0100000_2(this, 1196));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvd);
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(this.picBackGroundUrl));
        bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0Bk1
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onFail(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onSuccess() {
            }
        });
        bdpLoadImageOptions.into(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.bdpContext.getCurrentActivity(), bdpLoadImageOptions);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qve), new ACListenerS40S0100000_2(this, 1197));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2497, viewGroup, false);
    }
}
