package com.ss.android.ugc.aweme.teen.host.utils;

import X.C2388961IXb;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes22.dex */
public final class TeenWebMonitor {
    public static int LIZJ;
    public static int LIZLLL;
    public static final LruCache<String, Pair<Byte, String>> LIZ = new LruCache<>(20);
    public static final LruCache<String, Pair<Byte, Boolean>> LIZIZ = new LruCache<>(10);
    public static String LJ = "";

    public static boolean LIZ(String str) {
        List<String> listLIZIZ = C2388961IXb.LIZ().LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LIZIZ(String str) {
        List<String> listLIZJ = C2388961IXb.LIZ().LIZJ();
        if (listLIZJ != null) {
            Iterator<T> it = listLIZJ.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LIZJ(String str) {
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() || !C2388961IXb.LIZ().LIZLLL() || str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(String str, String str2) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new TeenWebMonitor$monitorIllegalWebLoad$1(str, new Throwable(), str2, null), 2, null);
    }
}
