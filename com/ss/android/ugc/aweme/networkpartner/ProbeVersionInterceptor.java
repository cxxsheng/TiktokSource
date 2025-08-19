package com.ss.android.ugc.aweme.networkpartner;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeActivitySettingsManager;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.utils.PolarisKevaHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class ProbeVersionInterceptor implements Interceptor {
    public static int a = -1;

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        String value;
        int iIntValue;
        int i;
        Intrinsics.checkNotNullParameter(chain, "chain");
        SsResponse<?> ssResponseProceed = chain.proceed(chain.request());
        List<Header> listHeaders = ssResponseProceed.headers();
        Intrinsics.checkNotNull(listHeaders, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.retrofit2.client.Header>");
        Iterator<Header> it = listHeaders.iterator();
        while (true) {
            String name = null;
            if (!it.hasNext()) {
                break;
            }
            Header next = it.next();
            if (next != null) {
                name = next.getName();
            }
            if ("tt_activity_settings_version".equals(name)) {
                if (next != null && (value = next.getValue()) != null) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    HashMap map = new HashMap();
                    Iterator it2 = listSplit$default.iterator();
                    while (it2.hasNext()) {
                        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it2.next(), new String[]{"="}, false, 0, 6, (Object) null);
                        if (listSplit$default2.size() == 2 && ((CharSequence) listSplit$default2.get(0)).length() > 0 && ((CharSequence) listSplit$default2.get(1)).length() > 0) {
                            map.put(StringsKt__StringsKt.trim((CharSequence) listSplit$default2.get(0)).toString(), StringsKt__StringsKt.trim((CharSequence) listSplit$default2.get(1)).toString());
                        }
                    }
                    String str = (String) map.get("activity_lite_conf_settings_version");
                    if (str != null) {
                        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                        if (intOrNull != null) {
                            iIntValue = intOrNull.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        a = iIntValue;
                        int iLIZ = PolarisKevaHelper.LIZ("activity_lite_conf_settings_version", -1);
                        if (iLIZ == -1) {
                            PolarisKevaHelper.LIZJ("activity_lite_conf_settings_version", a);
                        } else if (iLIZ != -1 && (i = a) != -1 && iLIZ < i) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("try fetch，current version is ");
                            sb.append(a);
                            sb.append(",preversion is ");
                            sb.append(iLIZ);
                            ALog.i("ProbeVersionInterceptor", StringBuilderCache.release(sb));
                            DowngradeActivitySettingsManager.LIZIZ().fetch();
                            GoldBoosterDowngradeImpl.LIZ().inactivationContainer();
                        }
                    }
                    Intrinsics.checkNotNull(ssResponseProceed);
                    return ssResponseProceed;
                }
            }
        }
        Intrinsics.checkNotNull(ssResponseProceed);
        return ssResponseProceed;
    }
}
