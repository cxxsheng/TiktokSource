package com.ss.android.ugc.effectmanager;

import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;

/* loaded from: classes30.dex */
public class DownloadableModelSupportResourceFinder {
    public long getCommonResourceFinder() {
        return AlgorithmResourceManager.getInstance().getResourceFinder().getCommonResourceFinder();
    }

    public long getNativeResourceFinder() {
        return AlgorithmResourceManager.getInstance().getResourceFinder().getNativeResourceFinder();
    }

    public static String findResourceUri(String str, String str2) {
        return AlgorithmResourceManager.getInstance().getResourceFinder().realFindResourceUri(0, str, str2);
    }
}
