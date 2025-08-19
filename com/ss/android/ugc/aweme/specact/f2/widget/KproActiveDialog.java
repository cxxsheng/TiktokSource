package com.ss.android.ugc.aweme.specact.f2.widget;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class KproActiveDialog {

    public final class KDialog extends Dialog {
        public final /* synthetic */ KproActiveDialog this$0;

        public void com_ss_android_ugc_aweme_specact_f2_widget_KproActiveDialog$KDialog__hide$___twin___() {
            super.hide();
        }

        public void com_ss_android_ugc_aweme_specact_f2_widget_KproActiveDialog$KDialog__onStart$___twin___() {
            INVOKESPECIAL_com_ss_android_ugc_aweme_specact_f2_widget_KproActiveDialog$KDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        }

        public void com_ss_android_ugc_aweme_specact_f2_widget_KproActiveDialog$KDialog__onStop$___twin___() {
            super.onStop();
        }

        @Override // android.app.Dialog
        public void hide() {
            com_ss_android_ugc_aweme_specact_f2_widget_KproActiveDialog$KDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
        }

        @Override // android.app.Dialog
        public void onStart() {
            com_ss_android_ugc_aweme_specact_f2_widget_KproActiveDialog$KDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
        }

        @Override // android.app.Dialog
        public void onStop() {
            com_ss_android_ugc_aweme_specact_f2_widget_KproActiveDialog$KDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
        }

        private final void setTranslucentStatus() {
            Window window = getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                window.setType(1999);
                window.setStatusBarColor(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, 0);
            }
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            throw null;
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_specact_f2_widget_KproActiveDialog$KDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(dialog);
            }
            super.onStart();
        }

        public static void com_ss_android_ugc_aweme_specact_f2_widget_KproActiveDialog$KDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(KDialog kDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(kDialog, false);
            }
            kDialog.com_ss_android_ugc_aweme_specact_f2_widget_KproActiveDialog$KDialog__hide$___twin___();
        }

        public static void com_ss_android_ugc_aweme_specact_f2_widget_KproActiveDialog$KDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(KDialog kDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(kDialog, true);
            }
            kDialog.com_ss_android_ugc_aweme_specact_f2_widget_KproActiveDialog$KDialog__onStart$___twin___();
        }

        public static void com_ss_android_ugc_aweme_specact_f2_widget_KproActiveDialog$KDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(KDialog kDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(kDialog, false);
            }
            kDialog.com_ss_android_ugc_aweme_specact_f2_widget_KproActiveDialog$KDialog__onStop$___twin___();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KDialog(KproActiveDialog kproActiveDialog, Context context) {
            super(context, R.style.__res_0x7f120698);
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }
}
