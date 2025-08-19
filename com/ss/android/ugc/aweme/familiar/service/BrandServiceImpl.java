package com.ss.android.ugc.aweme.familiar.service;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class BrandServiceImpl implements IBrandService {
    public static volatile BrandServiceImpl LIZ;

    public static BrandServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (BrandServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new BrandServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IBrandService
    public final String getString(int i) {
        return getString(i, (Map<String, String>) null);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IBrandService
    public final String getString(String str) {
        return getString(str, (Map<String, String>) null);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IBrandService
    public final String getString(int i, Map<String, String> map) {
        return getString(AppContextManager.INSTANCE.getApplicationContext().getString(i), map);
    }

    public static String LIZIZ(Map map, Map.Entry entry) {
        String str;
        if (Intrinsics.areEqual(entry.getKey(), "{social_brand}") && !MomentService.INSTANCE.LJFF()) {
            if (map != null && (str = (String) map.get(entry.getKey())) != null && (!StringsKt__StringsKt.isBlank(str))) {
                return str;
            }
            BrandService.INSTANCE.getClass();
            String str2 = BrandService.LIZJ.get(entry.getKey());
            if (str2 != null && (true ^ StringsKt__StringsKt.isBlank(str2))) {
                return str2;
            }
            return (String) entry.getValue();
        }
        return (String) entry.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    @Override // com.ss.android.ugc.aweme.familiar.service.IBrandService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getString(java.lang.String r13, java.util.Map<java.lang.String, java.lang.String> r14) {
        /*
            r12 = this;
            r6 = r13
            r9 = 0
            if (r6 == 0) goto L74
            int r0 = r6.length()
            if (r0 == 0) goto L74
            r0 = 0
        Lb:
            if (r0 == 0) goto L10
            java.lang.String r6 = ""
        Lf:
            return r6
        L10:
            X.1DdC r0 = X.C2264311DdC.LIZIZ
            X.0tfY r0 = r0.LJIIJJI()
            com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData r0 = r0.get()
            r11 = 0
            if (r0 == 0) goto L6c
            java.util.Map r1 = r0.getSocialBrandMapping()
            if (r1 == 0) goto L6c
            java.lang.String r0 = "{social_brand}"
            boolean r0 = r1.containsKey(r0)
            if (r0 != 0) goto L2c
            r1 = r11
        L2c:
            if (r1 == 0) goto L6c
        L2e:
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r5 = r0.iterator()
        L36:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lf
            java.lang.Object r2 = r5.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r1 = r2.getKey()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r6, r1, r9, r0, r11)
            if (r0 == 0) goto L36
            java.lang.Object r7 = r2.getKey()     // Catch: java.lang.Exception -> L5f
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L5f
            java.lang.String r8 = LIZIZ(r14, r2)     // Catch: java.lang.Exception -> L5f
            r10 = 4
            java.lang.String r6 = kotlin.text.StringsKt.replace$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L5f
            goto L36
        L5f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.fa.se.BrandServiceImpl"
            java.lang.String r0 = "tryReplaceHolderToBrand"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            goto L36
        L6c:
            com.ss.android.ugc.aweme.familiar.service.BrandService r0 = com.ss.android.ugc.aweme.familiar.service.BrandService.INSTANCE
            r0.getClass()
            java.util.Map<java.lang.String, java.lang.String> r1 = com.ss.android.ugc.aweme.familiar.service.BrandService.LIZJ
            goto L2e
        L74:
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.service.BrandServiceImpl.getString(java.lang.String, java.util.Map):java.lang.String");
    }
}
