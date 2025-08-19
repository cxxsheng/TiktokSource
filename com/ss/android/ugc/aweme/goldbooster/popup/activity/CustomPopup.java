package com.ss.android.ugc.aweme.goldbooster.popup.activity;

import X.C0WJ2;
import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC1145050fnI;
import android.app.Dialog;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.DialogCloseWay;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class CustomPopup extends Dialog implements InterfaceC1145050fnI {
    public final IGoldBoosterDialog mIGoldBoosterDialog;

    public void com_ss_android_ugc_aweme_goldbooster_popup_activity_CustomPopup__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_goldbooster_popup_activity_CustomPopup__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_popup_activity_CustomPopup_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_goldbooster_popup_activity_CustomPopup__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_goldbooster_popup_activity_CustomPopup_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_goldbooster_popup_activity_CustomPopup_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_goldbooster_popup_activity_CustomPopup_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        C0WJ2 currentDialogInfo = this.mIGoldBoosterDialog.getCurrentDialogInfo();
        if (currentDialogInfo != null) {
            this.mIGoldBoosterDialog.mobCloseEvent(DialogCloseWay.BACK, currentDialogInfo);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_popup_activity_CustomPopup_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_goldbooster_popup_activity_CustomPopup_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CustomPopup customPopup) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(customPopup, false);
        }
        customPopup.com_ss_android_ugc_aweme_goldbooster_popup_activity_CustomPopup__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_goldbooster_popup_activity_CustomPopup_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CustomPopup customPopup) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(customPopup, true);
        }
        customPopup.com_ss_android_ugc_aweme_goldbooster_popup_activity_CustomPopup__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_goldbooster_popup_activity_CustomPopup_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CustomPopup customPopup) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(customPopup, false);
        }
        customPopup.com_ss_android_ugc_aweme_goldbooster_popup_activity_CustomPopup__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomPopup(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mIGoldBoosterDialog = GoldBoosterDialogDowngradeImpl.LIZ();
    }

    @Override // X.InterfaceC1145050fnI
    public void dismiss(DismissReason reason) {
        C0WJ2 currentDialogInfo;
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismiss reason = ");
        sb.append(reason.getCode());
        ALog.d("popup_v2", StringBuilderCache.release(sb));
        if (reason.getCode() == DismissReason.CountdownEnd.getCode() && (currentDialogInfo = this.mIGoldBoosterDialog.getCurrentDialogInfo()) != null) {
            this.mIGoldBoosterDialog.mobCloseEvent(DialogCloseWay.COUNT_DOWN_END, currentDialogInfo);
        }
        super.dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomPopup(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mIGoldBoosterDialog = GoldBoosterDialogDowngradeImpl.LIZ();
    }
}
