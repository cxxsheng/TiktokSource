package com.ss.android.ugc.aweme.goldbooster.retain_dialog.impl;

import Y.ACListenerS50S0100000_13;
import Y.ACListenerS541S0100000_13;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster.retain_dialog.NewRpLoginDetainDialogShowHelper;
import com.ss.android.ugc.aweme.goldbooster_api.retain_dialog.IRpRetainDialogStyleService;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IIncentiveCoreEventService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class RpRetainDialogStyleServiceDyliteImpl implements IRpRetainDialogStyleService {
    @Override // com.ss.android.ugc.aweme.goldbooster_api.retain_dialog.IRpRetainDialogStyleService
    public void showNewInterceptDialog(Activity activity, int i) {
        int i2;
        if (activity == null) {
            return;
        }
        NewRpLoginDetainDialogShowHelper.LIZ.getClass();
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
            duxAlertDialogBuilder.title(R.string.__res_0x7f11089b);
            duxAlertDialogBuilder.message(R.string.__res_0x7f110899);
            duxAlertDialogBuilder.forceHideCloseIcon(true);
            duxAlertDialogBuilder.body(new StyleController() { // from class: X.03n8
                @Override // com.bytedance.dux.dialog.alert.StyleController
                public final void attachToDialog(DuxAlertDialog dialog) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                }

                @Override // com.bytedance.dux.dialog.alert.StyleController
                public final void attachToParent(Context context, FrameLayout parent) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    LinearLayout linearLayout = new LinearLayout(parent.getContext());
                    linearLayout.setOrientation(0);
                    linearLayout.setHorizontalGravity(1);
                    linearLayout.addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d03dc, linearLayout, false));
                    parent.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
                }
            });
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f110898, new DialogInterface.OnClickListener() { // from class: X.0LbE
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) throws JSONException {
                    Log.i("NewRpLoginDetainDialogShowHelper", "positiveButton is called.");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("value", "continue");
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("login_tostay_pop_click", jSONObject, "com.ss.android.ugc.aweme.goldbooster.retain_dialog.NewRpLoginDetainDialogShowHelper", "com.ss.android.ugc.aweme.goldbooster.retain_dialog.NewRpLoginDetainDialogShowHelper$showInterceptDialog$dialog$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
                    dialogInterface.dismiss();
                    NewRpLoginDetainDialogShowHelper.LIZ.getClass();
                    NewRpLoginDetainDialogShowHelper.LIZ(false);
                }
            }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f11089a, new ACListenerS541S0100000_13(activity, 23), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.onCancel(new DialogInterface.OnCancelListener() { // from class: X.0LmA
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    Log.i("NewRpLoginDetainDialogShowHelper", "onCancel is called.");
                    NewRpLoginDetainDialogShowHelper.LIZ.getClass();
                    Object value = NewRpLoginDetainDialogShowHelper.LIZIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((IIncentiveCoreEventService) value).notifyBehaviorChange("incentive_system_return");
                    NewRpLoginDetainDialogShowHelper.LIZ(false);
                }
            });
            duxAlertDialogBuilder.cancelable(true);
            DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
            View viewFindViewById = duxAlertDialogBuild.findViewById(R.id.wkr);
            if (viewFindViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS50S0100000_13(duxAlertDialogBuild, 291));
            }
            AppCompatImageView appCompatImageView = (AppCompatImageView) duxAlertDialogBuild.findViewById(R.id.wkr);
            if (appCompatImageView != null) {
                if (i != 1) {
                    if (i != 2) {
                        i2 = R.drawable.__res_0x7f0807bf;
                    } else {
                        i2 = R.drawable.__res_0x7f0807c0;
                    }
                } else {
                    i2 = R.drawable.__res_0x7f0807c1;
                }
                appCompatImageView.setImageResource(i2);
            }
            duxAlertDialogBuild.setCanceledOnTouchOutside(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
            NewRpLoginDetainDialogShowHelper.LIZ(true);
            Log.i("NewRpLoginDetainDialogShowHelper", "dialog is shown.");
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("login_tostay_pop_show", new JSONObject(), "com.ss.android.ugc.aweme.goldbooster.retain_dialog.NewRpLoginDetainDialogShowHelper", "com.ss.android.ugc.aweme.goldbooster.retain_dialog.NewRpLoginDetainDialogShowHelper", "showInterceptDialog", "(Landroid/app/Activity;I)V", "0");
        }
    }
}
