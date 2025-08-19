package com.ss.android.ugc.aweme.profile.ui;

import X.C05D2;
import X.C05D3;
import X.C1261570ipE;
import X.C1327770kY0;
import X.C818860VxZ;
import X.InterfaceC1327780kY1;
import X.InterfaceC817150Vuo;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes22.dex */
public class CollegePickDialog extends Dialog implements C05D2 {
    public C05D3 mAdapter;
    public List<String> mData;
    public InterfaceC1327780kY1 mListener;
    public RecyclerView mRecyclerView;
    public TextTitleBar mTextTitleBar;

    public void com_ss_android_ugc_aweme_profile_ui_CollegePickDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_profile_ui_CollegePickDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_CollegePickDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_profile_ui_CollegePickDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_profile_ui_CollegePickDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_profile_ui_CollegePickDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_profile_ui_CollegePickDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private void initData() {
        this.mAdapter.setData(this.mData);
        this.mAdapter.x = this;
    }

    private void initEvent() {
        TextTitleBar textTitleBar = this.mTextTitleBar;
        if (textTitleBar != null) {
            textTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0kXz
                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                    this.a.dismiss();
                }

                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                    this.a.declareCollege();
                }
            });
        }
    }

    public void declareCollege() {
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(0);
        }
        Intent intent = new Intent();
        intent.setData(Uri.parse("https://aweme.snssdk.com/falcon/college_declare?hide_nav_bar=1"));
        AppBaseUtils.LIZJ(getContext(), intent);
    }

    private void adapterForLargeFontMode() {
        TextTitleBar textTitleBar = this.mTextTitleBar;
        if (textTitleBar != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            textTitleBar.setEndTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
            this.mTextTitleBar.setTitleSize(0, ProfileLargeFontModeUtil.LJIIZILJ(17));
            ImageView backBtn = this.mTextTitleBar.getBackBtn();
            if (backBtn != null) {
                double dLJIJI = (ProfileLargeFontModeUtil.LJIJI() * 24.0f) + 20.0f;
                PandaViewUtils.LJIILL(backBtn, UnitUtils.dp2px(dLJIJI));
                PandaViewUtils.LJIILIIL(backBtn, UnitUtils.dp2px(dLJIJI));
            }
        }
    }

    public void setPickListener(InterfaceC1327780kY1 interfaceC1327780kY1) {
        this.mListener = interfaceC1327780kY1;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_CollegePickDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_profile_ui_CollegePickDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CollegePickDialog collegePickDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(collegePickDialog, false);
        }
        collegePickDialog.com_ss_android_ugc_aweme_profile_ui_CollegePickDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_profile_ui_CollegePickDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CollegePickDialog collegePickDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(collegePickDialog, true);
        }
        collegePickDialog.com_ss_android_ugc_aweme_profile_ui_CollegePickDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_profile_ui_CollegePickDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CollegePickDialog collegePickDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(collegePickDialog, false);
        }
        collegePickDialog.com_ss_android_ugc_aweme_profile_ui_CollegePickDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        Window window;
        super.onWindowFocusChanged(z);
        if (z && (window = getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f120a2e);
        }
    }

    private void initView(View view) {
        setContentView(view);
        this.mTextTitleBar = (TextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tcl);
        this.mRecyclerView = recyclerView;
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(getContext()));
        C05D3 c05d3 = new C05D3();
        this.mAdapter = c05d3;
        this.mRecyclerView.setAdapter(c05d3);
        adapterForLargeFontMode();
    }

    public CollegePickDialog(Context context, List<String> list) {
        super(context, R.style.__res_0x7f120a4a);
        this.mData = new ArrayList();
        if (!CollectionUtils.isEmpty(list)) {
            this.mData.addAll(list);
        }
        initView(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2a59, (ViewGroup) null));
        initEvent();
        initData();
    }

    @Override // X.C05D2
    public void onItemClick(View view, String str) {
        InterfaceC1327780kY1 interfaceC1327780kY1 = this.mListener;
        if (interfaceC1327780kY1 != null) {
            C1327770kY0 c1327770kY0 = (C1327770kY0) interfaceC1327780kY1;
            c1327770kY0.getClass();
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(c1327770kY0.LIZ.mNewCollegeName, str)) {
                ProfileSetSchoolFragment profileSetSchoolFragment = c1327770kY0.LIZ;
                profileSetSchoolFragment.mNewCollegeName = str;
                profileSetSchoolFragment.setText(profileSetSchoolFragment.mCollegeText, str);
                c1327770kY0.LIZ.updateSaveState();
            }
        }
        dismiss();
    }

    public static void show(Context context, List<String> list, InterfaceC1327780kY1 interfaceC1327780kY1) {
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        CollegePickDialog collegePickDialog = new CollegePickDialog(context, list);
        collegePickDialog.setPickListener(interfaceC1327780kY1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(collegePickDialog);
    }
}
