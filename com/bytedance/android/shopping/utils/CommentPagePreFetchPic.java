package com.bytedance.android.shopping.utils;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class CommentPagePreFetchPic {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CommentPagePreFetchPic$isPicPreFetch$2) new Function0<Boolean>() { // from class: com.bytedance.android.shopping.utils.CommentPagePreFetchPic$isPicPreFetch$2
        /* JADX WARN: Removed duplicated region for block: B:35:0x0082 A[PHI: r0
          0x0082: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:47:0x00b2, B:34:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.lang.Boolean invoke() {
            /*
                r6 = this;
                r5 = 0
                java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
                boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
                r4 = 1
                java.lang.String r2 = "ec_community_comment_pic_pre_fetch"
                if (r0 == 0) goto L6a
                com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
                java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
                java.lang.Object r0 = r1.getService(r0)
                com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
                if (r0 == 0) goto L38
                com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
                if (r0 == 0) goto L38
                java.lang.Object r0 = r0.getRawValue(r2)
                if (r0 == 0) goto L38
            L26:
                java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            L2a:
                java.lang.Number r3 = (java.lang.Number) r3
                int r0 = r3.intValue()
                if (r0 <= 0) goto L33
                r5 = 1
            L33:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                return r0
            L38:
                boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
                if (r0 == 0) goto L56
                com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
                java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
                java.lang.Object r0 = r1.getService(r0)
                com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
                if (r0 == 0) goto L50
                java.lang.Object r0 = r0.getValue(r2, r3, r4)
                if (r0 != 0) goto L51
            L50:
                r0 = r3
            L51:
                java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
                goto L26
            L56:
                com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
                java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
                java.lang.Object r0 = r1.getService(r0)
                com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
                if (r0 == 0) goto L68
                java.lang.Object r0 = r0.getValue(r2, r3, r4)
                if (r0 != 0) goto L26
            L68:
                r0 = r3
                goto L26
            L6a:
                com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
                java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
                java.lang.Object r0 = r1.getService(r0)
                com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
                if (r0 == 0) goto L84
                com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
                if (r0 == 0) goto L84
                java.lang.Object r0 = r0.getRawValue(r2)
                if (r0 == 0) goto L84
            L82:
                r3 = r0
                goto L2a
            L84:
                boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
                if (r0 == 0) goto La2
                com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
                java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
                java.lang.Object r0 = r1.getService(r0)
                com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
                if (r0 == 0) goto L9c
                java.lang.Object r0 = r0.getValue(r2, r3, r4)
                if (r0 != 0) goto L9d
            L9c:
                r0 = r3
            L9d:
                java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
                goto L2a
            La2:
                com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
                java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
                java.lang.Object r0 = r1.getService(r0)
                com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
                if (r0 == 0) goto L2a
                java.lang.Object r0 = r0.getValue(r2, r3, r4)
                if (r0 != 0) goto L82
                goto L2a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.utils.CommentPagePreFetchPic$isPicPreFetch$2.invoke():java.lang.Object");
        }
    });
    public static int LIZIZ = 1;
    public static boolean LIZJ;

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
