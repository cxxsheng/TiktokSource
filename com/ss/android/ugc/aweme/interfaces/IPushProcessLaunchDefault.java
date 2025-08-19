package com.ss.android.ugc.aweme.interfaces;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

/* loaded from: classes3.dex */
public final class IPushProcessLaunchDefault implements IPushProcessLaunch {
    @Override // com.ss.android.ugc.aweme.interfaces.IPushProcessLaunch
    public void enableIntercept() {
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPushProcessLaunch
    public boolean isIntercept(Context context, Intent intent) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPushProcessLaunch
    public boolean isIntercept(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPushProcessLaunch
    public long launchTime() {
        return -1L;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPushProcessLaunch
    public void tryStartMainProcessListener() {
    }
}
