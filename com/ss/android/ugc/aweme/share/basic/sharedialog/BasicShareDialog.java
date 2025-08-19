package com.ss.android.ugc.aweme.share.basic.sharedialog;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.Window;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes23.dex */
public abstract class BasicShareDialog<T extends Activity> extends Dialog {
    public T mActivity;
    public FragmentManager mFragmentManager;
    public boolean mIsViewValid;

    public void com_ss_android_ugc_aweme_share_basic_sharedialog_BasicShareDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_share_basic_sharedialog_BasicShareDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_basic_sharedialog_BasicShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public abstract int getContentViewResLayoutId();

    public int getWindowAnimationResId() {
        return R.style.__res_0x7f120923;
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_share_basic_sharedialog_BasicShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public void initViews() {
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_share_basic_sharedialog_BasicShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_share_basic_sharedialog_BasicShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void onBackClick() {
        dismiss();
    }

    public void com_ss_android_ugc_aweme_share_basic_sharedialog_BasicShareDialog__onStop$___twin___() {
        super.onStop();
        this.mIsViewValid = false;
    }

    public void onTouchOutside() {
        if (isShowing()) {
            cancel();
        }
    }

    public void setupWindow() {
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(getWindowAnimationResId());
            window.setLayout(-1, -1);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_basic_sharedialog_BasicShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_share_basic_sharedialog_BasicShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BasicShareDialog basicShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(basicShareDialog, false);
        }
        basicShareDialog.com_ss_android_ugc_aweme_share_basic_sharedialog_BasicShareDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_share_basic_sharedialog_BasicShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BasicShareDialog basicShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(basicShareDialog, true);
        }
        basicShareDialog.com_ss_android_ugc_aweme_share_basic_sharedialog_BasicShareDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_share_basic_sharedialog_BasicShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BasicShareDialog basicShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(basicShareDialog, false);
        }
        basicShareDialog.com_ss_android_ugc_aweme_share_basic_sharedialog_BasicShareDialog__onStop$___twin___();
    }

    public BasicShareDialog(T t2) {
        super(t2, R.style.__res_0x7f120af1);
        this.mActivity = t2;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getContentViewResLayoutId());
        new BasicShareDialog_ViewBinding(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
        setupWindow();
        initViews();
        this.mIsViewValid = true;
    }

    public BasicShareDialog(T t2, FragmentManager fragmentManager) {
        this(t2, fragmentManager, R.style.__res_0x7f120af1);
        this.mActivity = t2;
    }

    public BasicShareDialog(T t2, FragmentManager fragmentManager, int i) {
        super(t2, i);
        this.mActivity = t2;
        this.mFragmentManager = fragmentManager;
    }
}
