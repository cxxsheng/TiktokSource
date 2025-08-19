package com.bytedance.android.shopping.anchorv3.matchpurchase;

/* loaded from: classes53.dex */
public final class MatchPurchaseHelper {
    public static final MatchPurchaseHelper LIZ = new MatchPurchaseHelper();
    public static String LIZIZ = "";

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[PHI: r0
      0x007e: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:46:0x00ae, B:33:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() {
        /*
            r5 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "combination_optimization"
            if (r0 == 0) goto L66
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L34
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L34
        L26:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
        L2a:
            java.lang.Number r3 = (java.lang.Number) r3
            int r0 = r3.intValue()
            if (r0 == 0) goto L33
            r5 = 1
        L33:
            return r5
        L34:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L52
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L4d
        L4c:
            r0 = r3
        L4d:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L26
        L52:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L26
        L64:
            r0 = r3
            goto L26
        L66:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L80
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L80
        L7e:
            r3 = r0
            goto L2a
        L80:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9e
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L98
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L99
        L98:
            r0 = r3
        L99:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L2a
        L9e:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L7e
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.matchpurchase.MatchPurchaseHelper.LIZ():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x019b A[Catch: Exception -> 0x01a7, TryCatch #1 {Exception -> 0x01a7, blocks: (B:102:0x0195, B:104:0x019b, B:105:0x01a1), top: B:164:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01a1 A[Catch: Exception -> 0x01a7, TRY_LEAVE, TryCatch #1 {Exception -> 0x01a7, blocks: (B:102:0x0195, B:104:0x019b, B:105:0x01a1), top: B:164:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d6 A[Catch: Exception -> 0x0303, TryCatch #6 {Exception -> 0x0303, blocks: (B:112:0x01d0, B:114:0x01d6, B:115:0x01db, B:116:0x01de), top: B:173:0x01d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01de A[Catch: Exception -> 0x0303, TRY_LEAVE, TryCatch #6 {Exception -> 0x0303, blocks: (B:112:0x01d0, B:114:0x01d6, B:115:0x01db, B:116:0x01de), top: B:173:0x01d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f3 A[Catch: Exception -> 0x0301, TryCatch #8 {Exception -> 0x0301, blocks: (B:117:0x01e4, B:119:0x01f3, B:120:0x01f7, B:122:0x0207, B:123:0x020d, B:125:0x021d, B:126:0x0221, B:128:0x022f, B:129:0x0233, B:131:0x0241, B:132:0x0245, B:134:0x0253, B:135:0x0257, B:137:0x0267, B:138:0x026d, B:140:0x027d, B:141:0x0281, B:143:0x0293, B:144:0x029b, B:146:0x02a5, B:147:0x02ad, B:150:0x02bb, B:151:0x02df), top: B:177:0x01e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0207 A[Catch: Exception -> 0x0301, TryCatch #8 {Exception -> 0x0301, blocks: (B:117:0x01e4, B:119:0x01f3, B:120:0x01f7, B:122:0x0207, B:123:0x020d, B:125:0x021d, B:126:0x0221, B:128:0x022f, B:129:0x0233, B:131:0x0241, B:132:0x0245, B:134:0x0253, B:135:0x0257, B:137:0x0267, B:138:0x026d, B:140:0x027d, B:141:0x0281, B:143:0x0293, B:144:0x029b, B:146:0x02a5, B:147:0x02ad, B:150:0x02bb, B:151:0x02df), top: B:177:0x01e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x021d A[Catch: Exception -> 0x0301, TryCatch #8 {Exception -> 0x0301, blocks: (B:117:0x01e4, B:119:0x01f3, B:120:0x01f7, B:122:0x0207, B:123:0x020d, B:125:0x021d, B:126:0x0221, B:128:0x022f, B:129:0x0233, B:131:0x0241, B:132:0x0245, B:134:0x0253, B:135:0x0257, B:137:0x0267, B:138:0x026d, B:140:0x027d, B:141:0x0281, B:143:0x0293, B:144:0x029b, B:146:0x02a5, B:147:0x02ad, B:150:0x02bb, B:151:0x02df), top: B:177:0x01e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x022f A[Catch: Exception -> 0x0301, TryCatch #8 {Exception -> 0x0301, blocks: (B:117:0x01e4, B:119:0x01f3, B:120:0x01f7, B:122:0x0207, B:123:0x020d, B:125:0x021d, B:126:0x0221, B:128:0x022f, B:129:0x0233, B:131:0x0241, B:132:0x0245, B:134:0x0253, B:135:0x0257, B:137:0x0267, B:138:0x026d, B:140:0x027d, B:141:0x0281, B:143:0x0293, B:144:0x029b, B:146:0x02a5, B:147:0x02ad, B:150:0x02bb, B:151:0x02df), top: B:177:0x01e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0241 A[Catch: Exception -> 0x0301, TryCatch #8 {Exception -> 0x0301, blocks: (B:117:0x01e4, B:119:0x01f3, B:120:0x01f7, B:122:0x0207, B:123:0x020d, B:125:0x021d, B:126:0x0221, B:128:0x022f, B:129:0x0233, B:131:0x0241, B:132:0x0245, B:134:0x0253, B:135:0x0257, B:137:0x0267, B:138:0x026d, B:140:0x027d, B:141:0x0281, B:143:0x0293, B:144:0x029b, B:146:0x02a5, B:147:0x02ad, B:150:0x02bb, B:151:0x02df), top: B:177:0x01e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0253 A[Catch: Exception -> 0x0301, TryCatch #8 {Exception -> 0x0301, blocks: (B:117:0x01e4, B:119:0x01f3, B:120:0x01f7, B:122:0x0207, B:123:0x020d, B:125:0x021d, B:126:0x0221, B:128:0x022f, B:129:0x0233, B:131:0x0241, B:132:0x0245, B:134:0x0253, B:135:0x0257, B:137:0x0267, B:138:0x026d, B:140:0x027d, B:141:0x0281, B:143:0x0293, B:144:0x029b, B:146:0x02a5, B:147:0x02ad, B:150:0x02bb, B:151:0x02df), top: B:177:0x01e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0267 A[Catch: Exception -> 0x0301, TryCatch #8 {Exception -> 0x0301, blocks: (B:117:0x01e4, B:119:0x01f3, B:120:0x01f7, B:122:0x0207, B:123:0x020d, B:125:0x021d, B:126:0x0221, B:128:0x022f, B:129:0x0233, B:131:0x0241, B:132:0x0245, B:134:0x0253, B:135:0x0257, B:137:0x0267, B:138:0x026d, B:140:0x027d, B:141:0x0281, B:143:0x0293, B:144:0x029b, B:146:0x02a5, B:147:0x02ad, B:150:0x02bb, B:151:0x02df), top: B:177:0x01e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x027d A[Catch: Exception -> 0x0301, TryCatch #8 {Exception -> 0x0301, blocks: (B:117:0x01e4, B:119:0x01f3, B:120:0x01f7, B:122:0x0207, B:123:0x020d, B:125:0x021d, B:126:0x0221, B:128:0x022f, B:129:0x0233, B:131:0x0241, B:132:0x0245, B:134:0x0253, B:135:0x0257, B:137:0x0267, B:138:0x026d, B:140:0x027d, B:141:0x0281, B:143:0x0293, B:144:0x029b, B:146:0x02a5, B:147:0x02ad, B:150:0x02bb, B:151:0x02df), top: B:177:0x01e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0293 A[Catch: Exception -> 0x0301, TryCatch #8 {Exception -> 0x0301, blocks: (B:117:0x01e4, B:119:0x01f3, B:120:0x01f7, B:122:0x0207, B:123:0x020d, B:125:0x021d, B:126:0x0221, B:128:0x022f, B:129:0x0233, B:131:0x0241, B:132:0x0245, B:134:0x0253, B:135:0x0257, B:137:0x0267, B:138:0x026d, B:140:0x027d, B:141:0x0281, B:143:0x0293, B:144:0x029b, B:146:0x02a5, B:147:0x02ad, B:150:0x02bb, B:151:0x02df), top: B:177:0x01e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02a5 A[Catch: Exception -> 0x0301, TryCatch #8 {Exception -> 0x0301, blocks: (B:117:0x01e4, B:119:0x01f3, B:120:0x01f7, B:122:0x0207, B:123:0x020d, B:125:0x021d, B:126:0x0221, B:128:0x022f, B:129:0x0233, B:131:0x0241, B:132:0x0245, B:134:0x0253, B:135:0x0257, B:137:0x0267, B:138:0x026d, B:140:0x027d, B:141:0x0281, B:143:0x0293, B:144:0x029b, B:146:0x02a5, B:147:0x02ad, B:150:0x02bb, B:151:0x02df), top: B:177:0x01e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02bb A[Catch: Exception -> 0x0301, TRY_ENTER, TryCatch #8 {Exception -> 0x0301, blocks: (B:117:0x01e4, B:119:0x01f3, B:120:0x01f7, B:122:0x0207, B:123:0x020d, B:125:0x021d, B:126:0x0221, B:128:0x022f, B:129:0x0233, B:131:0x0241, B:132:0x0245, B:134:0x0253, B:135:0x0257, B:137:0x0267, B:138:0x026d, B:140:0x027d, B:141:0x0281, B:143:0x0293, B:144:0x029b, B:146:0x02a5, B:147:0x02ad, B:150:0x02bb, B:151:0x02df), top: B:177:0x01e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0157 A[PHI: r0
      0x0157: PHI (r0v84 java.lang.String) = (r0v76 java.lang.String), (r0v76 java.lang.String), (r0v76 java.lang.String), (r0v79 java.lang.String) binds: [B:67:0x0111, B:69:0x011c, B:71:0x0122, B:80:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0160 A[Catch: Exception -> 0x0183, TryCatch #7 {Exception -> 0x0183, blocks: (B:79:0x0146, B:80:0x014e, B:86:0x015a, B:88:0x0160, B:89:0x0165, B:90:0x017d), top: B:175:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017d A[Catch: Exception -> 0x0183, TRY_LEAVE, TryCatch #7 {Exception -> 0x0183, blocks: (B:79:0x0146, B:80:0x014e, B:86:0x015a, B:88:0x0160, B:89:0x0165, B:90:0x017d), top: B:175:0x0146 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final android.content.Context r47, android.net.Uri r48, boolean r49) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.matchpurchase.MatchPurchaseHelper.LIZIZ(android.content.Context, android.net.Uri, boolean):void");
    }
}
