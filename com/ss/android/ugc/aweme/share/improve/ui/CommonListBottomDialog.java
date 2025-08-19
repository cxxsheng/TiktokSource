package com.ss.android.ugc.aweme.share.improve.ui;

import X.AnonymousClass0577;
import X.C1261570ipE;
import X.C818860VxZ;
import X.C823730WCy;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.share.improve.ui.CommonListBottomDialog;

/* loaded from: classes23.dex */
public class CommonListBottomDialog extends Dialog {
    public boolean mAutoDismiss;
    public ListAdapter mListAdapter;
    public ListView mListView;
    public AnonymousClass0577 mOnEventListener;
    public boolean mShowCancel;
    public View mVwCancel;
    public View mVwDivider;

    public void com_ss_android_ugc_aweme_share_improve_ui_CommonListBottomDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_share_improve_ui_CommonListBottomDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_improve_ui_CommonListBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_share_improve_ui_CommonListBottomDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_share_improve_ui_CommonListBottomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_share_improve_ui_CommonListBottomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_share_improve_ui_CommonListBottomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void setOnEventListener(AnonymousClass0577 anonymousClass0577) {
    }

    public void setAutoDismiss(boolean z) {
        this.mAutoDismiss = z;
    }

    public void setListAdapter(ListAdapter listAdapter) {
        this.mListAdapter = listAdapter;
    }

    public void setShowCancel(boolean z) {
        this.mShowCancel = z;
    }

    public CommonListBottomDialog(Context context) {
        super(context, R.style.__res_0x7f120af6);
        this.mShowCancel = true;
        this.mAutoDismiss = true;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_improve_ui_CommonListBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_share_improve_ui_CommonListBottomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CommonListBottomDialog commonListBottomDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commonListBottomDialog, false);
        }
        commonListBottomDialog.com_ss_android_ugc_aweme_share_improve_ui_CommonListBottomDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_share_improve_ui_CommonListBottomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CommonListBottomDialog commonListBottomDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commonListBottomDialog, true);
        }
        commonListBottomDialog.com_ss_android_ugc_aweme_share_improve_ui_CommonListBottomDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_share_improve_ui_CommonListBottomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CommonListBottomDialog commonListBottomDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commonListBottomDialog, false);
        }
        commonListBottomDialog.com_ss_android_ugc_aweme_share_improve_ui_CommonListBottomDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d339e);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            window.setAttributes(attributes);
        }
        ListView listView = (ListView) findViewById(R.id.p_1_res_0x7f0a6c31);
        this.mListView = listView;
        listView.setAdapter(this.mListAdapter);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(this.mListView, new C823730WCy(new AdapterView.OnItemClickListener() { // from class: X.0578
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                this.a.getClass();
                CommonListBottomDialog commonListBottomDialog = this.a;
                if (commonListBottomDialog.mAutoDismiss) {
                    C0X1W.LIZ(commonListBottomDialog);
                }
            }
        }));
        this.mVwCancel = findViewById(R.id._47m_res_0x7f0ac9f9);
        View viewFindViewById = findViewById(R.id._47n_res_0x7f0ac9fa);
        this.mVwDivider = viewFindViewById;
        int i2 = 0;
        if (this.mShowCancel) {
            i = 0;
        } else {
            i = 8;
        }
        viewFindViewById.setVisibility(i);
        View view = this.mVwCancel;
        if (!this.mShowCancel) {
            i2 = 8;
        }
        view.setVisibility(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mVwCancel, new ACListenerS40S0100000_2(this, 3853));
    }
}
