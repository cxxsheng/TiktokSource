package com.bytedance.squirtle.security.config;

import X.C1239070iEw;
import X.C5768026p;
import X.InterfaceC1239080iEx;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public final class SecDomainHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SecDomainHelper$getFamilyDomains$2) new Function0<List<? extends String>>() { // from class: com.bytedance.squirtle.security.config.SecDomainHelper$getFamilyDomains$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll((List) SecDomainHelper.LIZIZ.getValue());
            linkedHashSet.addAll((List) SecDomainHelper.LIZJ.getValue());
            return CollectionsKt___CollectionsKt.toList(linkedHashSet);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SecDomainHelper$getShareCookies$2) new Function0<List<String>>() { // from class: com.bytedance.squirtle.security.config.SecDomainHelper$getShareCookies$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<String> invoke() {
            List listLIZ;
            ArrayList arrayList = new ArrayList();
            InterfaceC1239080iEx interfaceC1239080iEx = C1239070iEw.LIZ;
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            Object obj = C1239070iEw.LIZJ.get("#local_share_cookies#");
            if (obj != null && (obj instanceof List)) {
                listEmptyList = (List) obj;
            } else {
                InterfaceC1239080iEx interfaceC1239080iEx2 = C1239070iEw.LIZ;
                if (interfaceC1239080iEx2 != null && (listLIZ = interfaceC1239080iEx2.LIZ(listEmptyList)) != null) {
                    listEmptyList = listLIZ;
                }
            }
            if (!listEmptyList.isEmpty()) {
                for (Object obj2 : listEmptyList) {
                    if (obj2 instanceof String) {
                        arrayList.add(obj2);
                    }
                }
            }
            return arrayList;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((SecDomainHelper$getCloudSecDomain$2) new Function0<List<String>>() { // from class: com.bytedance.squirtle.security.config.SecDomainHelper$getCloudSecDomain$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<String> invoke() {
            ArrayList arrayList = new ArrayList();
            InterfaceC1239080iEx interfaceC1239080iEx = C1239070iEw.LIZ;
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) new Function0<C5768026p>() { // from class: com.bytedance.squirtle.security.config.SecDomainHelper$getCloudSecDomain$2.1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ C5768026p invoke() {
                    return new C5768026p(-1L, CollectionsKt__CollectionsKt.emptyList());
                }
            };
            Object objLIZIZ = C1239070iEw.LIZIZ(C5768026p.class, "sec_bdomain");
            if (objLIZIZ == null) {
                objLIZIZ = anonymousClass1.invoke();
            }
            List<String> listLIZ = ((C5768026p) objLIZIZ).LIZ();
            if (!listLIZ.isEmpty()) {
                arrayList.addAll(listLIZ);
            }
            return arrayList;
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static float LIZ(java.lang.String r10) {
        /*
            r9 = -1010171904(0xffffffffc3ca0000, float:-404.0)
            r5 = 0
            if (r10 == 0) goto L95
            int r0 = r10.length()     // Catch: java.lang.Throwable -> L9f
            r7 = 0
            if (r0 == 0) goto L95
            kotlin.Lazy r1 = com.bytedance.squirtle.security.config.SecDomainHelper.LIZJ     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r0 = r1.getValue()     // Catch: java.lang.Throwable -> L9f
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L9f
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L9f
            if (r0 != 0) goto L1c
            r8 = 1
            goto L1d
        L1c:
            r8 = 0
        L1d:
            java.lang.Object r0 = r1.getValue()     // Catch: java.lang.Throwable -> L9f
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L9f
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L9f
        L27:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L9f
            r6 = 2
            if (r0 == 0) goto L46
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L9f
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L9f
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r10, r0, r7, r6, r5)     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L27
        L3b:
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.Throwable -> L9f
            if (r1 == 0) goto L4a
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L4a
            goto L48
        L46:
            r1 = r5
            goto L3b
        L48:
            r4 = 1
            goto L4b
        L4a:
            r4 = 0
        L4b:
            kotlin.Lazy r1 = com.bytedance.squirtle.security.config.SecDomainHelper.LIZIZ     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r0 = r1.getValue()     // Catch: java.lang.Throwable -> L9f
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L9f
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L9f
            if (r0 != 0) goto L5b
            r3 = 1
            goto L5c
        L5b:
            r3 = 0
        L5c:
            java.lang.Object r0 = r1.getValue()     // Catch: java.lang.Throwable -> L9f
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L9f
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L9f
        L66:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L84
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L9f
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L9f
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r10, r0, r7, r6, r5)     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L66
        L79:
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.Throwable -> L9f
            if (r1 == 0) goto L86
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L9f
            if (r0 != 0) goto L93
            goto L86
        L84:
            r1 = r5
            goto L79
        L86:
            if (r4 != 0) goto L93
            if (r8 == 0) goto L8e
            r0 = 1061997773(0x3f4ccccd, float:0.8)
            goto L97
        L8e:
            if (r3 == 0) goto L95
            r0 = 1056964608(0x3f000000, float:0.5)
            goto L97
        L93:
            r0 = 0
            goto L97
        L95:
            r0 = -1010171904(0xffffffffc3ca0000, float:-404.0)
        L97:
            java.lang.Float r1 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Throwable -> L9f
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L9f
            goto Lb2
        L9f:
            r4 = move-exception
            java.lang.String r3 = "c.b.squirtle.sec.con1.SecDomainHelper"
            java.lang.String r2 = "evaluateThirdWebScore"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        Lb2:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto Lb9
            r5 = r1
        Lb9:
            java.lang.Float r5 = (java.lang.Float) r5
            if (r5 == 0) goto Lc1
            float r9 = r5.floatValue()
        Lc1:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.squirtle.security.config.SecDomainHelper.LIZ(java.lang.String):float");
    }

    public static boolean LIZIZ(String str, boolean z) {
        Object objCreateFailure;
        Object next;
        Object obj = null;
        if (str != null) {
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.con1.SecDomainHelper", "isThirdWebWithDefault", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (str.length() != 0) {
                Lazy lazy = LIZ;
                if (((List) lazy.getValue()).isEmpty()) {
                    return z;
                }
                Iterator it = ((List) lazy.getValue()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (StringsKt__StringsJVMKt.endsWith$default(str, (String) next, false, 2, null)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                objCreateFailure = Boolean.valueOf(TextUtils.isEmpty((String) next));
                Result.m1866constructorimpl(objCreateFailure);
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    return bool.booleanValue();
                }
                return z;
            }
        }
        return z;
    }
}
