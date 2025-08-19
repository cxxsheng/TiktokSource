package com.ss.android.ugc.aweme.commerce.sdk.image;

import X.C037Q;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class ECHostDynamicOptService implements ActivityStack.OnAppBackGroundListener {
    public static volatile Job f;
    public static volatile boolean g;
    public static volatile long h;
    public static final ECHostDynamicOptService a = new ECHostDynamicOptService();
    public static final Pattern b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("time=([0-9]+(\\.[0-9]+)?)\\s*ms");
    public static Map<String, String[]> c = MapsKt__MapsKt.emptyMap();
    public static Map<String, String> d = MapsKt__MapsKt.emptyMap();
    public static final HashMap<String, String> e = new HashMap<>();
    public static volatile boolean i = true;

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
    }

    public final void LIZIZ() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new ECHostDynamicOptService$init$1(null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        C037Q c037q;
        C037Q c037q2 = ECImageDynamicHostsOptConfigExperiment.LIZ;
        if (ECImageDynamicHostsOptConfigExperiment.LIZIZ && (c037q = (C037Q) ECImageDynamicHostsOptConfigExperiment.LIZJ.getValue()) != null && System.currentTimeMillis() - h > c037q.LIZJ() && !g) {
            g = true;
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add((LegoTask) new ECHostDynamicOptService$commitRefreshHostsRecordTask$1());
            transaction.commit();
        }
    }

    public static String LIZJ(String domain) {
        boolean z;
        Intrinsics.checkNotNullParameter(domain, "domain");
        int i2 = 1;
        if (domain.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && domain.charAt(0) != 'p') {
            return domain;
        }
        String str = e.get(domain);
        if (str != null) {
            return str;
        }
        int length = domain.length();
        while (true) {
            if (i2 < length) {
                if (!Character.isDigit(domain.charAt(i2))) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 != -1) {
            String strSubstring = domain.substring(i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            HashMap<String, String> map = e;
            synchronized (map) {
                map.put(domain, strSubstring);
            }
            return strSubstring;
        }
        return domain;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, java.lang.String[]>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService$getHostsRecord$1
            if (r0 == 0) goto L76
            r4 = r6
            com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService$getHostsRecord$1 r4 = (com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService$getHostsRecord$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L76
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L64
            if (r0 != r1) goto L7d
            java.lang.Object r4 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r3)
        L24:
            X.037Q r3 = (X.C037Q) r3
            if (r3 == 0) goto L2e
            java.util.Map r0 = r3.LJ()
            if (r0 != 0) goto L32
        L2e:
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
        L32:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L3f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object r0 = kotlin.collections.ArraysKt.firstOrNull(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L3f
            r4.getClass()
            java.lang.String r0 = LIZJ(r0)
            r3.put(r0, r1)
            goto L3f
        L64:
            kotlin.ResultKt.throwOnFailure(r3)
            X.037Q r0 = com.ss.android.ugc.aweme.commerce.sdk.image.ECImageDynamicHostsOptConfigExperiment.LIZ
            r4.L$0 = r5
            r4.label = r1
            java.lang.Object r3 = com.ss.android.ugc.aweme.commerce.sdk.image.ECImageDynamicHostsOptConfigExperiment.LIZ(r4)
            if (r3 != r2) goto L74
            return r2
        L74:
            r4 = r5
            goto L24
        L76:
            com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService$getHostsRecord$1 r4 = new com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService$getHostsRecord$1
            r4.<init>(r5, r6)
            goto L12
        L7c:
            return r3
        L7d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
