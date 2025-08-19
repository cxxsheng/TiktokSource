package com.ss.android.ugc.aweme.interfaces;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

/* loaded from: classes3.dex */
public interface IPushProcessLaunch {
    void enableIntercept();

    boolean isIntercept(Context context, Intent intent);

    boolean isIntercept(Context context, Intent intent, ServiceConnection serviceConnection, int i);

    long launchTime();

    void tryStartMainProcessListener();
}
