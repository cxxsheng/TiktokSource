package com.ss.android.ugc.core.fastloader;

import X.C20292914Ls;
import X.C2335981GPh;
import android.content.Context;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.core.fastloader.preload.IPreloadManager;
import com.ss.android.ugc.core.fastloader.preload.PreloadManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class FastLoaderManager {
    public static final FastLoaderManager INSTANCE = new FastLoaderManager();

    public final Context getContext() {
        return null;
    }

    public final IPreloadManager getPreloadManager() {
        IPreloadManager.LIZ.getClass();
        return PreloadManager.LJII;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1GPh] */
    public static C2335981GPh LIZ(final C20292914Ls c20292914Ls) {
        if (c20292914Ls == null) {
            c20292914Ls = new C20292914Ls();
        }
        return new Interceptor(c20292914Ls) { // from class: X.1GPh
            public final C20292914Ls a;

            {
                Intrinsics.checkNotNullParameter(c20292914Ls, "usePreloadDataConfig");
                this.a = c20292914Ls;
            }

            /* JADX WARN: Code restructure failed: missing block: B:69:0x01ad, code lost:
            
                r6 = new kotlin.Pair(com.ss.android.ugc.core.fastloader.preload.CacheStatus.WAIT_REQUEST_END, com.ss.android.ugc.core.fastloader.preload.PreloadManager.LIZJ(r0, r4));
             */
            @Override // com.bytedance.retrofit2.intercept.Interceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.bytedance.retrofit2.SsResponse<?> intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r14) throws java.lang.Exception {
                /*
                    Method dump skipped, instructions count: 606
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2335981GPh.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
            }
        };
    }
}
