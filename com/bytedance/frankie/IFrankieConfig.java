package com.bytedance.frankie;

import android.app.Application;

/* loaded from: classes47.dex */
public interface IFrankieConfig {
    String executePatchRequest(int i, String str, byte[] bArr, String str2);

    String getAppId();

    Application getApplication();

    String getChannel();

    String getDeviceId();

    String getUpdateVersionCode();

    boolean isMainProcess();
}
