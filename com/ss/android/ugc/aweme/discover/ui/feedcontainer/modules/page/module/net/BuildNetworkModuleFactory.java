package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class BuildNetworkModuleFactory implements IModule.IFactory {
    public static volatile BuildNetworkModuleFactory LIZ;

    public static BuildNetworkModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (BuildNetworkModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new BuildNetworkModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "network";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        final NetworkConfig networkConfig;
        String path;
        String streamPath = null;
        if (obj instanceof NetworkConfig) {
            networkConfig = (NetworkConfig) obj;
        } else {
            networkConfig = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[create] path:");
        if (networkConfig != null) {
            path = networkConfig.getPath();
        } else {
            path = null;
        }
        sb.append(path);
        sb.append(" stream_path:");
        if (networkConfig != null) {
            streamPath = networkConfig.getStreamPath();
        }
        sb.append(streamPath);
        StringBuilderCache.release(sb);
        return new CachalotApiNetworkModule(networkConfig) { // from class: X.02sn
            /* JADX WARN: Illegal instructions before constructor call */
            /* JADX WARN: Removed duplicated region for block: B:13:0x001a A[PHI: r2 r3
              0x001a: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:7:0x000b, B:12:0x0018] A[DONT_GENERATE, DONT_INLINE]
              0x001a: PHI (r3v4 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:7:0x000b, B:12:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:15:0x001e A[PHI: r1 r2 r3
              0x001e: PHI (r1v0 com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType) = 
              (r1v3 com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType)
              (r1v4 com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType)
             binds: [B:14:0x001c, B:12:0x0018] A[DONT_GENERATE, DONT_INLINE]
              0x001e: PHI (r2v1 java.lang.String) = (r2v4 java.lang.String), (r2v5 java.lang.String) binds: [B:14:0x001c, B:12:0x0018] A[DONT_GENERATE, DONT_INLINE]
              0x001e: PHI (r3v1 java.lang.String) = (r3v4 java.lang.String), (r3v5 java.lang.String) binds: [B:14:0x001c, B:12:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:20:0x002c A[PHI: r1 r2 r3
              0x002c: PHI (r1v2 com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType) = 
              (r1v0 com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType)
              (r1v3 com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType)
             binds: [B:16:0x0022, B:14:0x001c] A[DONT_GENERATE, DONT_INLINE]
              0x002c: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:16:0x0022, B:14:0x001c] A[DONT_GENERATE, DONT_INLINE]
              0x002c: PHI (r3v3 java.lang.String) = (r3v1 java.lang.String), (r3v4 java.lang.String) binds: [B:16:0x0022, B:14:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r2
              0x000d: PHI (r2v5 java.lang.String) = (r2v0 java.lang.String), (r2v6 java.lang.String) binds: [B:7:0x000b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
            {
                /*
                    r4 = this;
                    java.lang.String r3 = ""
                    if (r5 == 0) goto La
                    java.lang.String r2 = r5.getPath()
                    if (r2 != 0) goto Ld
                La:
                    r2 = r3
                    if (r5 == 0) goto L1a
                Ld:
                    java.lang.String r0 = r5.getStreamPath()
                    if (r0 == 0) goto L14
                    r3 = r0
                L14:
                    com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType r1 = r5.getResponseType()
                    if (r1 != 0) goto L1e
                L1a:
                    com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType r1 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType.COMMON
                    if (r5 == 0) goto L2c
                L1e:
                    java.lang.Boolean r0 = r5.getCheckStatusCode()
                    if (r0 == 0) goto L2c
                    boolean r0 = r0.booleanValue()
                L28:
                    r4.<init>(r2, r3, r1, r0)
                    return
                L2c:
                    r0 = 0
                    goto L28
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C769802sn.<init>(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NetworkConfig):void");
            }
        };
    }
}
