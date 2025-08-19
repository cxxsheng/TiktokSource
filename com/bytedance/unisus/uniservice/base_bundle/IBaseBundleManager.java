package com.bytedance.unisus.uniservice.base_bundle;

import android.content.Context;

/* loaded from: classes4.dex */
public interface IBaseBundleManager {
    void checkUpdate(Context context);

    UnisusBaseBundleBizPair[] getConfigVersion();

    IBaseBundleVersionInfo getCurrentVersionInfo();

    UnisusBaseBundleBizPair[] getLocalExistVersion();

    void init(Context context, boolean z);

    void prepareDebugBaseBundle(Context context);

    BaseBundleModel selectBestBaseBundle(Context context);
}
