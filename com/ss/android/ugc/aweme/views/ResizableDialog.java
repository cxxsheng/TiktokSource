package com.ss.android.ugc.aweme.views;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes23.dex */
public class ResizableDialog extends Dialog {
    public static final int PADDING_DIALOG = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 20.0f);
    public int mHeight;
    public int mWidth;

    private int getFullHeightStrategy() {
        return -1;
    }

    private int getFullWidthStrategy() {
        return -1;
    }

    private int getWrapHeightStrategy() {
        return -2;
    }

    private int getWrapWidthStrategy() {
        return -2;
    }

    public void com_ss_android_ugc_aweme_views_ResizableDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_views_ResizableDialog__onStop$___twin___() {
        super.onStop();
    }

    public void customerWidthAndHeight() {
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_views_ResizableDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_views_ResizableDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_views_ResizableDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private int getDefaultHeightStrategy() {
        return UIUtils.getScreenHeight(getContext()) - (PADDING_DIALOG * 4);
    }

    private int getDefaultWidthStrategy() {
        return UIUtils.getScreenWidth(getContext()) - (PADDING_DIALOG * 2);
    }

    public void com_ss_android_ugc_aweme_views_ResizableDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_views_ResizableDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        if (getWindow() == null) {
            return;
        }
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().setLayout(this.mWidth, this.mHeight);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_views_ResizableDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_views_ResizableDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ResizableDialog resizableDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(resizableDialog, false);
        }
        resizableDialog.com_ss_android_ugc_aweme_views_ResizableDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_views_ResizableDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ResizableDialog resizableDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(resizableDialog, true);
        }
        resizableDialog.com_ss_android_ugc_aweme_views_ResizableDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_views_ResizableDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ResizableDialog resizableDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(resizableDialog, false);
        }
        resizableDialog.com_ss_android_ugc_aweme_views_ResizableDialog__onStop$___twin___();
    }

    public ResizableDialog(Context context, int i, boolean z, boolean z2) {
        this(context, i, z, z2, false);
    }

    public ResizableDialog(Context context, int i, int i2, int i3) {
        super(context, R.style.__res_0x7f12092f);
        this.mWidth = UIUtils.getScreenWidth(getContext()) - (i2 * 2);
        this.mHeight = UIUtils.getScreenHeight(getContext()) - (i3 * 2);
        requestWindowFeature(1);
        customerWidthAndHeight();
    }

    public ResizableDialog(Context context, int i, boolean z, boolean z2, boolean z3) {
        int defaultWidthStrategy;
        int defaultHeightStrategy;
        super(context, i);
        requestWindowFeature(1);
        if (z3) {
            defaultWidthStrategy = getWrapWidthStrategy();
        } else if (z) {
            defaultWidthStrategy = getFullWidthStrategy();
        } else {
            defaultWidthStrategy = getDefaultWidthStrategy();
        }
        this.mWidth = defaultWidthStrategy;
        if (z) {
            defaultHeightStrategy = getFullHeightStrategy();
        } else if (z2) {
            defaultHeightStrategy = getWrapHeightStrategy();
        } else {
            defaultHeightStrategy = getDefaultHeightStrategy();
        }
        this.mHeight = defaultHeightStrategy;
        customerWidthAndHeight();
    }
}
