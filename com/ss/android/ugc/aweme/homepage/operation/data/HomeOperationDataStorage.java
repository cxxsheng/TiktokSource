package com.ss.android.ugc.aweme.homepage.operation.data;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HomeOperationDataStorage {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("home_operation_data", 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(137));

    public static String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("user_config_");
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "0";
        }
        sb.append(curUserId);
        sb.append('_');
        sb.append(key);
        String string = keva.getString(StringBuilderCache.release(sb), null);
        if (!StringExtKt.isNotNullOrEmpty(string) || string == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("device_config_");
            sb2.append(key);
            string = keva.getString(StringBuilderCache.release(sb2), null);
            if (!StringExtKt.isNotNullOrEmpty(string) || string == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("default_config_");
                sb3.append(key);
                String string2 = keva.getString(StringBuilderCache.release(sb3), null);
                if (!StringExtKt.isNotNullOrEmpty(string2)) {
                    return null;
                }
                return string2;
            }
        }
        return string;
    }
}
