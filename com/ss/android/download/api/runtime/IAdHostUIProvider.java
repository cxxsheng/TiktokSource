package com.ss.android.download.api.runtime;

import android.app.Dialog;
import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DownloadAlertDialogInfo;

/* loaded from: classes35.dex */
public interface IAdHostUIProvider {
    Notification buildNotification(NotificationCompat.Builder builder);

    View createLoadingView(Context context);

    String getSkinName();

    String getSkinType();

    Dialog showDialog(DownloadAlertDialogInfo downloadAlertDialogInfo);

    void showToast(int i, Context context, DownloadModel downloadModel, String str, Drawable drawable, int i2);
}
