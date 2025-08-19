package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog;

import X.C1866710yZG;
import X.C2326308xG;
import X.C555440Ljf;
import Y.ACListenerS16S0200000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model.WechatPanelData;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class WechatWorkGuestGuideDialogFragment extends ImHintDialogFragment {
    public static final C2326308xG Companion = new C2326308xG();
    public DuxImageView close;
    public DuxTextView confirmBtn;
    public ConstraintLayout containerView;
    public View divider;
    public WechatPanelData panelData;
    public String schema;
    public DuxTextView subTitle;
    public DuxTextView title;
    public DuxImageView topBgIv;
    public RemoteImageView userAvatar;
    public ConstraintLayout userContainer;
    public DuxTextView userHint;
    public DuxTextView userName;
    public RemoteImageView wechatIcon;
    public DuxTextView wechatName;

    @JvmStatic
    public static final void showDialog(WechatPanelData wechatPanelData, String str) {
        Companion.getClass();
        C2326308xG.LIZ(wechatPanelData, str);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/chat/feature/b2c/wechat/dialog/WechatWorkGuestGuideDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "WechatWorkGuestGuideDialogFragment";
    }

    public final WechatPanelData getPanelData() {
        return this.panelData;
    }

    public final String getSchema() {
        return this.schema;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        C1866710yZG.onEventV3("action_bar_wechat_enter_close");
    }

    private final void bindData() {
        String cardAvatarUrl;
        String cardBottomIconUrl;
        String panelSubTitle;
        String panelTitle;
        String cardBottomText;
        String cardCompanyName;
        String cardStaffName;
        C555440Ljf c555440Ljf = new C555440Ljf(this.userAvatar);
        c555440Ljf.LIZ("cause_WechatWorkGuestGuideDialog");
        WechatPanelData wechatPanelData = this.panelData;
        String panelButtonText = null;
        if (wechatPanelData != null) {
            cardAvatarUrl = wechatPanelData.getCardAvatarUrl();
        } else {
            cardAvatarUrl = null;
        }
        c555440Ljf.LIZ.LIZLLL = cardAvatarUrl;
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.cornersRadius(UExKt.dp(6));
        CircleOptions circleOptionsBuild = builder.build();
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJ = circleOptionsBuild;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        DuxTextView duxTextView = this.userName;
        if (duxTextView != null) {
            WechatPanelData wechatPanelData2 = this.panelData;
            if (wechatPanelData2 != null) {
                cardStaffName = wechatPanelData2.getCardStaffName();
            } else {
                cardStaffName = null;
            }
            duxTextView.setText(cardStaffName);
        }
        DuxTextView duxTextView2 = this.userHint;
        if (duxTextView2 != null) {
            WechatPanelData wechatPanelData3 = this.panelData;
            if (wechatPanelData3 != null) {
                cardCompanyName = wechatPanelData3.getCardCompanyName();
            } else {
                cardCompanyName = null;
            }
            duxTextView2.setText(cardCompanyName);
        }
        C555440Ljf c555440Ljf2 = new C555440Ljf(this.wechatIcon);
        c555440Ljf2.LIZ("cause_WechatWorkGuestGuideDialog");
        WechatPanelData wechatPanelData4 = this.panelData;
        if (wechatPanelData4 != null) {
            cardBottomIconUrl = wechatPanelData4.getCardBottomIconUrl();
        } else {
            cardBottomIconUrl = null;
        }
        FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
        frescoLoadParams2.LIZLLL = cardBottomIconUrl;
        ImFrescoHelper.loadFresco(frescoLoadParams2);
        DuxTextView duxTextView3 = this.wechatName;
        if (duxTextView3 != null) {
            WechatPanelData wechatPanelData5 = this.panelData;
            if (wechatPanelData5 != null) {
                cardBottomText = wechatPanelData5.getCardBottomText();
            } else {
                cardBottomText = null;
            }
            duxTextView3.setText(cardBottomText);
        }
        DuxTextView duxTextView4 = this.title;
        if (duxTextView4 != null) {
            WechatPanelData wechatPanelData6 = this.panelData;
            if (wechatPanelData6 != null) {
                panelTitle = wechatPanelData6.getPanelTitle();
            } else {
                panelTitle = null;
            }
            duxTextView4.setText(panelTitle);
        }
        DuxTextView duxTextView5 = this.subTitle;
        if (duxTextView5 != null) {
            WechatPanelData wechatPanelData7 = this.panelData;
            if (wechatPanelData7 != null) {
                panelSubTitle = wechatPanelData7.getPanelSubTitle();
            } else {
                panelSubTitle = null;
            }
            duxTextView5.setText(panelSubTitle);
        }
        DuxTextView duxTextView6 = this.confirmBtn;
        if (duxTextView6 != null) {
            WechatPanelData wechatPanelData8 = this.panelData;
            if (wechatPanelData8 != null) {
                panelButtonText = wechatPanelData8.getPanelButtonText();
            }
            duxTextView6.setText(panelButtonText);
        }
        DuxTextView duxTextView7 = this.confirmBtn;
        if (duxTextView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView7, new ACListenerS16S0200000_2(duxTextView7, this, 618));
        }
        DuxImageView duxImageView = this.close;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(duxImageView, this, 619));
        }
    }

    public final void setPanelData(WechatPanelData wechatPanelData) {
        this.panelData = wechatPanelData;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (TiktokSkinHelper.isNightMode()) {
            ConstraintLayout constraintLayout = this.containerView;
            if (constraintLayout != null) {
                constraintLayout.setBackground(ResUtilKt.getDrawable(R.drawable.im_wechat_guide_dialog_bg_night));
            }
        } else {
            ConstraintLayout constraintLayout2 = this.containerView;
            if (constraintLayout2 != null) {
                constraintLayout2.setBackground(ResUtilKt.getDrawable(R.drawable.im_wechat_guide_dialog_bg));
            }
        }
        bindData();
        C1866710yZG.onEventV3("action_bar_wechat_enter_show");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1b72, viewGroup, false);
        this.containerView = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.root_view);
        this.topBgIv = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0w5_res_0x7f0aaf1b);
        this.userContainer = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._30j_res_0x7f0ac28c);
        this.userAvatar = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.user_avatar);
        this.userName = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.user_name);
        this.userHint = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._30__res_0x7f0ac2a9);
        this.wechatIcon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4_z_res_0x7f0aca80);
        this.wechatName = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4_4_res_0x7f0aca85);
        this.divider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.divider);
        this.title = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
        this.subTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uvg);
        this.confirmBtn = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.c_b);
        this.close = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
