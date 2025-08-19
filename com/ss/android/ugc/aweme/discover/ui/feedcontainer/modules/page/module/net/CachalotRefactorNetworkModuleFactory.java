package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class CachalotRefactorNetworkModuleFactory implements IModule.IFactory {
    public static volatile CachalotRefactorNetworkModuleFactory LIZ;

    public static CachalotRefactorNetworkModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (CachalotRefactorNetworkModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new CachalotRefactorNetworkModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "refactor";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "network";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0015 A[PHI: r2
      0x0015: PHI (r2v5 java.lang.String) = (r2v0 java.lang.String), (r2v6 java.lang.String) binds: [B:10:0x0013, B:8:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0022 A[PHI: r2 r3
      0x0022: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:10:0x0013, B:15:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0022: PHI (r3v4 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:10:0x0013, B:15:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0026 A[PHI: r1 r2 r3
      0x0026: PHI (r1v0 com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType) = 
      (r1v3 com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType)
      (r1v4 com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType)
     binds: [B:17:0x0024, B:15:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r2v1 java.lang.String) = (r2v4 java.lang.String), (r2v5 java.lang.String) binds: [B:17:0x0024, B:15:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r3v1 java.lang.String) = (r3v4 java.lang.String), (r3v5 java.lang.String) binds: [B:17:0x0024, B:15:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0034 A[PHI: r1 r2 r3
      0x0034: PHI (r1v2 com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType) = 
      (r1v0 com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType)
      (r1v3 com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType)
     binds: [B:19:0x002a, B:17:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:19:0x002a, B:17:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r3v3 java.lang.String) = (r3v1 java.lang.String), (r3v4 java.lang.String) binds: [B:19:0x002a, B:17:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule create(java.lang.Object r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NetworkConfig
            if (r0 == 0) goto L36
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NetworkConfig r6 = (com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NetworkConfig) r6
        L6:
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.CachalotRefactorNetworkModule r4 = new com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.CachalotRefactorNetworkModule
            java.lang.String r3 = ""
            if (r6 == 0) goto L12
            java.lang.String r2 = r6.getPath()
            if (r2 != 0) goto L15
        L12:
            r2 = r3
            if (r6 == 0) goto L22
        L15:
            java.lang.String r0 = r6.getStreamPath()
            if (r0 == 0) goto L1c
            r3 = r0
        L1c:
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType r1 = r6.getResponseType()
            if (r1 != 0) goto L26
        L22:
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType r1 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType.COMMON
            if (r6 == 0) goto L34
        L26:
            java.lang.Boolean r0 = r6.getCheckStatusCode()
            if (r0 == 0) goto L34
            boolean r0 = r0.booleanValue()
        L30:
            r4.<init>(r2, r3, r1, r0)
            return r4
        L34:
            r0 = 0
            goto L30
        L36:
            r6 = 0
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.CachalotRefactorNetworkModuleFactory.create(java.lang.Object):com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule");
    }
}
