package com.bytedance.ies.uikit.toast;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes26.dex */
public class PopupToast {
    public boolean mDestroyed;
    public final Handler mHandler;
    public boolean mHideSystemUI;
    public final Runnable mHideToastTask;
    public ImageView mIcon;
    public boolean mPaused;
    public Dialog mPopup;
    public TextView mText;
    public View mView;

    public void onResume() {
        this.mPaused = false;
    }

    public boolean isDestroyed() {
        return this.mDestroyed;
    }

    public boolean isHideSystemUI() {
        return this.mHideSystemUI;
    }

    private void showToast(View view, int i, int i2, String str, int i3, int i4) {
        if (this.mDestroyed || i3 <= 0) {
            return;
        }
        boolean z = false;
        if (i > 0) {
            this.mIcon.setImageResource(i);
            this.mIcon.setVisibility(0);
            z = true;
        } else {
            this.mIcon.setVisibility(8);
        }
        if (i2 > 0) {
            this.mText.setText(i2);
        } else if (!StringUtils.isEmpty(str)) {
            this.mText.setText(str);
        } else if (!z) {
            return;
        }
        QmiHandler.removeCallbacks2(this.mHandler, this.mHideToastTask);
        hidePopupToast();
        try {
            this.mPopup.getWindow().setGravity(i4);
            if (this.mHideSystemUI) {
                hideSystemUI();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.mPopup);
            this.mHandler.postDelayed(this.mHideToastTask, i3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.uik.toa.pop5", "stoa", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private void hideSystemUI() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.mPopup.getWindow()), 5380);
    }

    public void hidePopupToast() {
        if (this.mDestroyed) {
            return;
        }
        try {
            if (this.mPopup.isShowing()) {
                this.mPopup.dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.uik.toa.pop5", "hipoptoa", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void onDestroy() {
        if (!this.mDestroyed && !this.mPaused) {
            QmiHandler.removeCallbacks2(this.mHandler, this.mHideToastTask);
            hidePopupToast();
            this.mDestroyed = true;
        }
    }

    public void onPause() {
        if (!this.mDestroyed && !this.mPaused) {
            QmiHandler.removeCallbacks2(this.mHandler, this.mHideToastTask);
            hidePopupToast();
            this.mPaused = true;
        }
    }

    public void hideSystemUI(boolean z) {
        this.mHideSystemUI = z;
    }

    public PopupToast(Context context) {
        this(context, -1, -2, 17);
    }

    public void showLongToast(String str) {
        showToast(null, 0, 0, str, 3500, 17);
    }

    public void showToast(String str) {
        showToast(null, 0, 0, str, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 48);
    }

    public void showLongToast(String str, int i) {
        showToast(null, 0, 0, str, 3500, i);
    }

    public void showToast(String str, int i) {
        showToast(null, 0, 0, str, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, i);
    }

    public void showLongToast(int i, String str) {
        showToast(null, i, 0, str, 3500, 17);
    }

    public void showToast(int i, String str) {
        showToast(null, i, 0, str, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 17);
    }

    public void showToast(String str, int i, int i2) {
        showToast(null, 0, 0, str, i, i2);
    }

    public void showToast(int i, String str, int i2) {
        showToast(null, i, 0, str, i2, 17);
    }

    public void showToast(View view, int i, String str) {
        showToast(view, i, 0, str, 1500, 17);
    }

    public void showToast(View view, int i, int i2) {
        showToast(view, i, i2, null, 1500, 17);
    }

    public PopupToast(Context context, int i, int i2, int i3) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "PopupToast_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mHideToastTask = new Runnable() { // from class: com.bytedance.ies.uikit.toast.PopupToast.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PopupToast.this.hidePopupToast();
            }
        };
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.mPopup = new Dialog(context, R.style.__res_0x7f120a1e);
        try {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d29e5, (ViewGroup) null);
            this.mView = viewInflate;
            this.mIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
            this.mText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
            this.mPopup.setContentView(this.mView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(this.mPopup.getWindow(), 8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(this.mPopup.getWindow(), 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(this.mPopup.getWindow(), 16);
            this.mPopup.getWindow().setLayout(i, i2);
            this.mPopup.getWindow().setGravity(i3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.uik.toa.pop5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void showToast(int i, String str, int i2, int i3) {
        showToast(null, i, 0, str, i2, i3);
    }
}
