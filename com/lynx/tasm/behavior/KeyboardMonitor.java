package com.lynx.tasm.behavior;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.lynx.tasm.base.LLog;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes14.dex */
public class KeyboardMonitor extends Dialog {
    public static final String TAG = "KeyboardMonitor";

    public void com_lynx_tasm_behavior_KeyboardMonitor__hide$___twin___() {
        super.hide();
    }

    public void com_lynx_tasm_behavior_KeyboardMonitor__onStart$___twin___() {
        INVOKESPECIAL_com_lynx_tasm_behavior_KeyboardMonitor_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_lynx_tasm_behavior_KeyboardMonitor__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_lynx_tasm_behavior_KeyboardMonitor_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_lynx_tasm_behavior_KeyboardMonitor_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_lynx_tasm_behavior_KeyboardMonitor_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public View getDecorView() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
    }

    public void start() {
        if (!isShowing()) {
            try {
                if (!getActivity(getContext()).isFinishing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
                }
            } catch (WindowManager.BadTokenException e) {
                LLog.w(TAG, e.toString());
            } catch (RuntimeException e2) {
                LLog.w(TAG, e2.toString());
            }
        }
    }

    public void stop() {
        if (isShowing()) {
            try {
                dismiss();
            } catch (WindowManager.BadTokenException e) {
                LLog.w(TAG, e.toString());
            } catch (RuntimeException e2) {
                LLog.w(TAG, e2.toString());
            }
        }
    }

    public int getDefaultMonitorBottom() throws Resources.NotFoundException {
        int dimensionPixelSize;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = getWindow().getWindowManager().getDefaultDisplay();
        Point point = new Point();
        Point point2 = new Point();
        defaultDisplay.getCurrentSizeRange(point, point2);
        defaultDisplay.getMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        int rotation = defaultDisplay.getRotation();
        if (rotation != 0 && rotation != 2) {
            return i;
        }
        int i2 = point2.y;
        if (i2 < i) {
            i = i2;
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getContext().getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = getContext().getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        return i + dimensionPixelSize;
    }

    public KeyboardMonitor(Context context) {
        super(context);
    }

    public static void INVOKESPECIAL_com_lynx_tasm_behavior_KeyboardMonitor_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_lynx_tasm_behavior_KeyboardMonitor_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(KeyboardMonitor keyboardMonitor) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(keyboardMonitor, false);
        }
        keyboardMonitor.com_lynx_tasm_behavior_KeyboardMonitor__hide$___twin___();
    }

    public static void com_lynx_tasm_behavior_KeyboardMonitor_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(KeyboardMonitor keyboardMonitor) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(keyboardMonitor, true);
        }
        keyboardMonitor.com_lynx_tasm_behavior_KeyboardMonitor__onStart$___twin___();
    }

    public static void com_lynx_tasm_behavior_KeyboardMonitor_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(KeyboardMonitor keyboardMonitor) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(keyboardMonitor, false);
        }
        keyboardMonitor.com_lynx_tasm_behavior_KeyboardMonitor__onStop$___twin___();
    }

    public void addOnGlobalLayoutListener(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver(), onGlobalLayoutListener);
    }

    public void removeOnGlobalLayoutListener(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver(), onGlobalLayoutListener);
    }

    public static Activity getActivity(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return getActivity(((ContextWrapper) context).getBaseContext());
        }
        throw new IllegalArgumentException();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setGravity(3);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().setLayout(2, -1);
        getWindow().setSoftInputMode(16);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 32);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 131072);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 1024);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 256);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 134217728);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(getDecorView(), 0);
        getDecorView().setOutlineProvider(null);
        getDecorView().setElevation(0.0f);
        getDecorView().setTranslationZ(0.0f);
    }
}
