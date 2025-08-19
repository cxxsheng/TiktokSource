package com.bytedance.bdp.bdpbase.core;

/* loaded from: classes.dex */
public interface BdpPluginStateListener {
    void onFailed(BdpError bdpError);

    void onSucceed(boolean z, long j);
}
