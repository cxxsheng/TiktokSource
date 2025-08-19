package com.bytedance.geckox.policy.probe;

import X.AbstractC1561250qca;
import X.C1560830qbu;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.TypeCastException;
import kotlin.jvm.internal.ALambdaS126S1000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class ProbeInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        String lowerCase;
        String name;
        Request request = chain.request();
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        List<Header> listHeaders = ssResponseProceed.headers();
        if (listHeaders != null) {
            Iterator<Header> it = listHeaders.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Header next = it.next();
                if (next != null && (name = next.getName()) != null) {
                    Locale locale = Locale.ROOT;
                    Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
                    lowerCase = name.toLowerCase(locale);
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                } else {
                    lowerCase = null;
                }
                if (Intrinsics.areEqual(lowerCase, "x-tlb-probe")) {
                    StringBuilder sb = StringBuilderCache.get();
                    Intrinsics.checkExpressionValueIsNotNull(request, "request");
                    sb.append(request.getHost());
                    sb.append(request.getPath());
                    final String strRelease = StringBuilderCache.release(sb);
                    final String value = next.getValue();
                    Intrinsics.checkExpressionValueIsNotNull(value, "h.value");
                    C1560830qbu.LIZ.LIZ.LIZIZ(new AbstractC1561250qca<Object>() { // from class: X.0qax
                        @Override // X.AbstractC1561250qca
                        public final int LIZIZ() {
                            return 7;
                        }

                        @Override // X.AbstractC1561250qca
                        public final void LIZ() {
                            boolean zLIZ;
                            String str;
                            for (String str2 : StringsKt__StringsKt.split$default((CharSequence) value, new String[]{";"}, false, 0, 6, (Object) null)) {
                                String str3 = null;
                                if (StringsKt__StringsJVMKt.startsWith$default(str2, "10001", false, 2, null)) {
                                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, "@", 0, false, 6, (Object) null);
                                    if (iIndexOf$default == -1) {
                                        C1560290qb2.LIZIZ("split_error_0", str2, null);
                                        return;
                                    }
                                    int i = iIndexOf$default + 1;
                                    if (str2 != null) {
                                        String strSubstring = str2.substring(i);
                                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                                        if (Intrinsics.areEqual(C1560290qb2.LIZ, strSubstring)) {
                                            return;
                                        }
                                        C1560290qb2.LIZIZ("receive_probe_change", strSubstring, C1560290qb2.LIZ);
                                        String str4 = C1560290qb2.LIZ;
                                        if (str4 != null) {
                                            int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str4, "@", 0, false, 6, (Object) null);
                                            int iIndexOf$default3 = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, "@", 0, false, 6, (Object) null);
                                            if (iIndexOf$default2 != -1 && iIndexOf$default3 != -1) {
                                                try {
                                                    String strSubstring2 = str4.substring(0, iIndexOf$default2);
                                                    Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                                    try {
                                                        String strSubstring3 = strSubstring.substring(0, iIndexOf$default3);
                                                        Intrinsics.checkExpressionValueIsNotNull(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                                        try {
                                                            if (Long.parseLong(strSubstring2) > Long.parseLong(strSubstring3)) {
                                                                StringBuilder sb2 = StringBuilderCache.get();
                                                                sb2.append(strSubstring2);
                                                                sb2.append('-');
                                                                sb2.append(strSubstring3);
                                                                C1560290qb2.LIZIZ("timestamp_error", strSubstring, StringBuilderCache.release(sb2));
                                                                return;
                                                            }
                                                        } catch (NumberFormatException e) {
                                                            e = e;
                                                            str3 = strSubstring3;
                                                            str = str3;
                                                            str3 = strSubstring2;
                                                            CatcherTrace.reportThrowable(e, "c.b.gec5.pol3.probe.ProbeManager$parseProbe$1", "exe", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                                            C1560290qb2.LIZIZ("catch_error", strSubstring, e.getMessage());
                                                            StringBuilder sb3 = StringBuilderCache.get();
                                                            sb3.append("[gecko probe] number format exception,old probe timestamp:");
                                                            sb3.append(str3);
                                                            sb3.append(',');
                                                            sb3.append("new probe timestamp:");
                                                            sb3.append(str);
                                                            sb3.append(",url:");
                                                            sb3.append(strRelease);
                                                            GeckoLogger.LIZ(StringBuilderCache.release(sb3));
                                                            return;
                                                        }
                                                    } catch (NumberFormatException e2) {
                                                        e = e2;
                                                    }
                                                } catch (NumberFormatException e3) {
                                                    e = e3;
                                                    str = null;
                                                }
                                            } else {
                                                C1560290qb2.LIZIZ("split_error", strSubstring, C1560290qb2.LIZ);
                                                return;
                                            }
                                        }
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("[gecko probe] old probe:");
                                        sb4.append(C1560290qb2.LIZ);
                                        sb4.append(",new probe:");
                                        sb4.append(strSubstring);
                                        sb4.append(",url:");
                                        sb4.append(strRelease);
                                        GeckoLogger.LIZ(StringBuilderCache.release(sb4));
                                        if (StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, "@", 0, false, 6, (Object) null) == -1) {
                                            C1560290qb2.LIZIZ("split_error_1", strSubstring, null);
                                            return;
                                        }
                                        String str5 = (String) StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{"@"}, false, 0, 6, (Object) null).get(1);
                                        int iHashCode = str5.hashCode();
                                        if (iHashCode != 49) {
                                            if (iHashCode != 50 || !str5.equals("2")) {
                                                return;
                                            } else {
                                                zLIZ = C1560290qb2.LIZ(strSubstring, new ALambdaS126S1000000_31(strSubstring, 4));
                                            }
                                        } else if (!str5.equals(ProfileManager.VERSION)) {
                                            return;
                                        } else {
                                            zLIZ = C1560290qb2.LIZ(strSubstring, new ALambdaS126S1000000_31(strSubstring, 3));
                                        }
                                        if (!zLIZ) {
                                            return;
                                        }
                                        C1560290qb2.LIZ = strSubstring;
                                        C1560490qbM c1560490qbM = C1560840qbv.LIZ;
                                        Context context = C1560290qb2.LIZIZ;
                                        if (context == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("context");
                                        }
                                        c1560490qbM.LIZJ(context, "tlb_probe", strSubstring);
                                        return;
                                    }
                                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                }
                            }
                        }
                    }, 0L, 0L);
                    break;
                }
            }
            return ssResponseProceed;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<com.bytedance.retrofit2.client.Header?>");
    }
}
