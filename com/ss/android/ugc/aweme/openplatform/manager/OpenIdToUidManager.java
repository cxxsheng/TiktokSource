package com.ss.android.ugc.aweme.openplatform.manager;

import X.C528120Kgh;
import com.GlobalProxyLancet;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes5.dex */
public final class OpenIdToUidManager {
    public static final Lazy<OpenIdToUidManager> LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS309S0000000_12.get$arr$(338));

    public final Object LIZIZ(String str, List<String> list, Continuation<? super HashMap<String, C528120Kgh>> continuation) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || list.isEmpty()) {
            return null;
        }
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new OpenIdToUidManager$getUidByOpenId$2(list, this, str, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0207 A[LOOP:1: B:69:0x0201->B:71:0x0207, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r16, java.util.Set<java.lang.String> r17, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, X.C528120Kgh>> r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.manager.OpenIdToUidManager.LIZ(java.lang.String, java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
