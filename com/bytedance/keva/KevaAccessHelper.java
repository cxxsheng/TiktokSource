package com.bytedance.keva;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class KevaAccessHelper {
    public static final KevaAccessHelper INSTANCE = new KevaAccessHelper();

    @JvmStatic
    public static final void syncInit(String repoName, int i) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Keva repoSync = Keva.getRepoSync(repoName, i);
        if (repoSync instanceof KevaProxyImpl) {
            repoSync = ((KevaProxyImpl) repoSync).getRepo();
        }
        if (repoSync instanceof KevaImpl) {
            ((KevaImpl) repoSync).init(false);
        }
    }
}
