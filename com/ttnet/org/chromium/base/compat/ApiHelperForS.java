package com.ttnet.org.chromium.base.compat;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.PictureInPictureParams;
import android.app.Service;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.view.Display;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextLinks;
import android.view.textclassifier.TextSelection;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ttnet.org.chromium.base.ApiCompatibilityUtils;
import com.ttnet.org.chromium.base.ContextUtils;
import com.ttnet.org.chromium.base.Log;

/* loaded from: classes3.dex */
public final class ApiHelperForS {
    public static int getPendingIntentMutableFlag() {
        return a.PARSE_IS_REMOVABLE_PREINSTALLED_APK;
    }

    public static boolean hasBluetoothConnectPermission() {
        if (ApiCompatibilityUtils.checkPermission(ContextUtils.getApplicationContext(), "android.permission.BLUETOOTH_CONNECT", Process.myPid(), Process.myUid()) == 0) {
            return true;
        }
        return false;
    }

    public static TextClassification getTextClassification(TextSelection textSelection) {
        return textSelection.getTextClassification();
    }

    public static TextLinks getTextLinks(ClipData.Item item) {
        return item.getTextLinks();
    }

    public static boolean isStyleText(ClipDescription clipDescription) {
        return clipDescription.isStyledText();
    }

    public static boolean isGetClassificationStatusIsComplete(ClipDescription clipDescription) {
        if (clipDescription.getClassificationStatus() == 3) {
            return true;
        }
        return false;
    }

    public static void setAutoEnterEnabled(PictureInPictureParams.Builder builder, boolean z) {
        builder.setAutoEnterEnabled(z);
    }

    public static float getConfidenceScore(ClipDescription clipDescription, String str) {
        return clipDescription.getConfidenceScore(str);
    }

    public static TextSelection.Request.Builder setIncludeTextClassification(TextSelection.Request.Builder builder, boolean z) {
        return builder.setIncludeTextClassification(z);
    }

    public static Context createWindowContext(Context context, Display display, int i, Bundle bundle) {
        return context.createWindowContext(display, i, bundle);
    }

    public static void startForeground(Service service, int i, Notification notification, int i2) {
        try {
            service.startForeground(i, notification, i2);
        } catch (ForegroundServiceStartNotAllowedException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot run service as foreground: ");
            sb.append(e);
            sb.append(" for notification channel ");
            sb.append(notification.getChannelId());
            sb.append(" notification id ");
            sb.append(i);
            Log.e("ApiHelperForS", StringBuilderCache.release(sb), new Object[0]);
        }
    }
}
