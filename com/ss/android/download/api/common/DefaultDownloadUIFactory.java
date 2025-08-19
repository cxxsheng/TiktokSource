package com.ss.android.download.api.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import com.GlobalProxyLancet;
import com.ss.android.download.api.config.DownloadUIFactory;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DownloadAlertDialogInfo;

/* loaded from: classes35.dex */
public class DefaultDownloadUIFactory implements DownloadUIFactory {
    @Override // com.ss.android.download.api.config.DownloadUIFactory
    public Notification buildNotification(NotificationCompat.Builder builder) {
        return null;
    }

    @Override // com.ss.android.download.api.config.DownloadUIFactory
    public Dialog showAlertDialog(DownloadAlertDialogInfo downloadAlertDialogInfo) {
        return showDialog(downloadAlertDialogInfo);
    }

    public static Dialog showDialog(final DownloadAlertDialogInfo downloadAlertDialogInfo) {
        if (downloadAlertDialogInfo == null) {
            return null;
        }
        AlertDialog alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow = GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(downloadAlertDialogInfo.mContext).setTitle(downloadAlertDialogInfo.mTitle).setMessage(downloadAlertDialogInfo.mMessage).setPositiveButton(downloadAlertDialogInfo.mPositiveBtnText, new DialogInterface.OnClickListener() { // from class: com.ss.android.download.api.common.DefaultDownloadUIFactory.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DownloadAlertDialogInfo.OnDialogStatusChangedListener onDialogStatusChangedListener = downloadAlertDialogInfo.mDialogStatusChangedListener;
                if (onDialogStatusChangedListener != null) {
                    onDialogStatusChangedListener.onPositiveBtnClick(dialogInterface);
                }
            }
        }).setNegativeButton(downloadAlertDialogInfo.mNegativeBtnText, new DialogInterface.OnClickListener() { // from class: com.ss.android.download.api.common.DefaultDownloadUIFactory.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DownloadAlertDialogInfo.OnDialogStatusChangedListener onDialogStatusChangedListener = downloadAlertDialogInfo.mDialogStatusChangedListener;
                if (onDialogStatusChangedListener != null) {
                    onDialogStatusChangedListener.onNegativeBtnClick(dialogInterface);
                }
            }
        }));
        alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow.setCanceledOnTouchOutside(downloadAlertDialogInfo.mCancelableOnTouchOutside);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow, new DialogInterface.OnCancelListener() { // from class: com.ss.android.download.api.common.DefaultDownloadUIFactory.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                DownloadAlertDialogInfo.OnDialogStatusChangedListener onDialogStatusChangedListener = downloadAlertDialogInfo.mDialogStatusChangedListener;
                if (onDialogStatusChangedListener != null) {
                    onDialogStatusChangedListener.onCancel(dialogInterface);
                }
            }
        });
        Drawable drawable = downloadAlertDialogInfo.mIcon;
        if (drawable != null) {
            alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow.setIcon(drawable);
        }
        return alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow;
    }

    @Override // com.ss.android.download.api.config.DownloadUIFactory
    public void showToastWithDuration(int i, Context context, DownloadModel downloadModel, String str, Drawable drawable, int i2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str, 0));
    }
}
