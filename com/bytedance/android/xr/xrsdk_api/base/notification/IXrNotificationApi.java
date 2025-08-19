package com.bytedance.android.xr.xrsdk_api.base.notification;

import com.bytedance.android.xr.xrsdk_api.model.VoipMissCallInfo;
import java.util.List;
import kotlin.Deprecated;

/* loaded from: classes31.dex */
public interface IXrNotificationApi {
    void needHideMissCallNotification();

    void onColdStartPullMissCalls(List<VoipMissCallInfo> list);

    void showMissCallNotification(VoipMissCallInfo voipMissCallInfo);

    @Deprecated(message = "use XrHostUtils#showNotification instead")
    void showNotification(NotificationWidget notificationWidget);
}
