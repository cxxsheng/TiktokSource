package com.ss.android.ugc.aweme.profile.ui;

import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC1328270kYo;
import X.InterfaceC817150Vuo;
import Y.ACListenerS65S0100000_28;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;

/* loaded from: classes22.dex */
public class SchoolShowRangeDialog extends Dialog {
    public InterfaceC1328270kYo mListener;
    public CommonItemView mMine;
    public CommonItemView mPublic;
    public CommonItemView mSchoolMate;
    public int mShowRange;
    public TextTitleBar mTitle;

    public void com_ss_android_ugc_aweme_profile_ui_SchoolShowRangeDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_profile_ui_SchoolShowRangeDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_SchoolShowRangeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_profile_ui_SchoolShowRangeDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_profile_ui_SchoolShowRangeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_profile_ui_SchoolShowRangeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_profile_ui_SchoolShowRangeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private void initEvent() {
        this.mTitle.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0kYn
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.onBackPressed();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mPublic, new ACListenerS65S0100000_28(this, 68));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mSchoolMate, new ACListenerS65S0100000_28(this, 69));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mMine, new ACListenerS65S0100000_28(this, 70));
    }

    public void setPickListener(InterfaceC1328270kYo interfaceC1328270kYo) {
        this.mListener = interfaceC1328270kYo;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_SchoolShowRangeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_profile_ui_SchoolShowRangeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SchoolShowRangeDialog schoolShowRangeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(schoolShowRangeDialog, false);
        }
        schoolShowRangeDialog.com_ss_android_ugc_aweme_profile_ui_SchoolShowRangeDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_profile_ui_SchoolShowRangeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SchoolShowRangeDialog schoolShowRangeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(schoolShowRangeDialog, true);
        }
        schoolShowRangeDialog.com_ss_android_ugc_aweme_profile_ui_SchoolShowRangeDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_profile_ui_SchoolShowRangeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SchoolShowRangeDialog schoolShowRangeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(schoolShowRangeDialog, false);
        }
        schoolShowRangeDialog.com_ss_android_ugc_aweme_profile_ui_SchoolShowRangeDialog__onStop$___twin___();
    }

    private void initView(View view) {
        boolean z;
        boolean z2;
        setContentView(view);
        this.mTitle = (TextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar);
        this.mPublic = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x___res_0x7f0a9ece);
        this.mSchoolMate = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yaa);
        this.mMine = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x_1_res_0x7f0a9ec5);
        TextTitleBar textTitleBar = this.mTitle;
        ProfileLargeFontModeUtil.LIZ.getClass();
        boolean z3 = false;
        textTitleBar.setTitleSize(0, ProfileLargeFontModeUtil.LJIIZILJ(17));
        ImageView backBtn = this.mTitle.getBackBtn();
        if (backBtn != null) {
            double dLJIJI = (ProfileLargeFontModeUtil.LJIJI() * 24.0f) + 20.0f;
            PandaViewUtils.LJIILL(backBtn, UnitUtils.dp2px(dLJIJI));
            PandaViewUtils.LJIILIIL(backBtn, UnitUtils.dp2px(dLJIJI));
        }
        PandaViewUtils.LIZ(this.mPublic);
        PandaViewUtils.LIZ(this.mSchoolMate);
        PandaViewUtils.LIZ(this.mMine);
        CommonItemView commonItemView = this.mPublic;
        if (this.mShowRange == 1) {
            z = true;
        } else {
            z = false;
        }
        setChecked(commonItemView, z);
        CommonItemView commonItemView2 = this.mSchoolMate;
        if (this.mShowRange == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        setChecked(commonItemView2, z2);
        CommonItemView commonItemView3 = this.mMine;
        if (this.mShowRange == 3) {
            z3 = true;
        }
        setChecked(commonItemView3, z3);
    }

    public void setChecked(CommonItemView commonItemView, boolean z) {
        if (z) {
            commonItemView.setRightIconRes(R.drawable.__res_0x7f085031);
        } else {
            commonItemView.setRightIconRes(0);
        }
    }

    public SchoolShowRangeDialog(Context context, int i) {
        super(context, R.style.__res_0x7f120a4a);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2aca, (ViewGroup) null);
        this.mShowRange = (i > 3 || i < 1) ? 1 : i;
        initView(viewInflate);
        initEvent();
    }

    public static void show(Context context, InterfaceC1328270kYo interfaceC1328270kYo, int i) {
        SchoolShowRangeDialog schoolShowRangeDialog = new SchoolShowRangeDialog(context, i);
        schoolShowRangeDialog.setPickListener(interfaceC1328270kYo);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(schoolShowRangeDialog);
    }
}
