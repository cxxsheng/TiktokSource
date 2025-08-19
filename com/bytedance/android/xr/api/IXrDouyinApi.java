package com.bytedance.android.xr.api;

import X.AbstractC1820110xM6;
import X.C1824700xTV;
import X.InterfaceC1819890xLk;
import X.InterfaceC1820120xM7;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.xr.xrsdk_api.model.VoipMissCallInfo;

/* loaded from: classes31.dex */
public interface IXrDouyinApi {
    AbstractC1820110xM6 createXrMissCallNotification(C1824700xTV c1824700xTV, long j, boolean z, VoipMissCallInfo voipMissCallInfo, InterfaceC1820120xM7 interfaceC1820120xM7, String str);

    AbstractC1820110xM6 createXrRingNotification(Context context, Intent intent, boolean z, String str, C1824700xTV c1824700xTV, InterfaceC1819890xLk interfaceC1819890xLk, String str2);
}
