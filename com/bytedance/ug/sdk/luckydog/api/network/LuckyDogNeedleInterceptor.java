package com.bytedance.ug.sdk.luckydog.api.network;

import X.C1161810gEK;
import X.C151N;
import X.C151U;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyDogNeedleInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) throws NumberFormatException {
        if (chain == null) {
            return null;
        }
        Request request = chain.request();
        if (request != null) {
            SsResponse<?> ssResponseProceed = chain.proceed(request);
            String path = request.getPath();
            String str = C1161810gEK.LIZ;
            if (!TextUtils.isEmpty(path)) {
                try {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(C1161810gEK.LIZ).optJSONArray("settings_needle_path");
                    if (jSONArrayOptJSONArray != null) {
                        int i = 0;
                        while (true) {
                            if (i >= jSONArrayOptJSONArray.length()) {
                                break;
                            }
                            String strOptString = jSONArrayOptJSONArray.optString(i);
                            if (TextUtils.isEmpty(strOptString) || !path.startsWith(strOptString)) {
                                i++;
                            } else {
                                try {
                                    List<Header> listHeaders = ssResponseProceed.headers();
                                    if (listHeaders != null) {
                                        Iterator<Header> it = listHeaders.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            Header next = it.next();
                                            if (next != null && StringsKt__StringsJVMKt.equals("Tt_activity_settings_version", next.getName(), true) && !TextUtils.isEmpty(next.getValue())) {
                                                String value = next.getValue();
                                                Intrinsics.checkExpressionValueIsNotNull(value, "header.value");
                                                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                                                int size = listSplit$default.size();
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 >= size) {
                                                        break;
                                                    }
                                                    if (StringsKt__StringsKt.contains$default((CharSequence) listSplit$default.get(i2), (CharSequence) "merged_settings_version", false, 2, (Object) null)) {
                                                        String str2 = (String) listSplit$default.get(i2);
                                                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) listSplit$default.get(i2), "=", 0, false, 6, (Object) null) + 1;
                                                        if (str2 != null) {
                                                            String strSubstring = str2.substring(iIndexOf$default);
                                                            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                                                            int i3 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strSubstring).toString());
                                                            StringBuilder sb = StringBuilderCache.get();
                                                            sb.append("path = ");
                                                            sb.append(request.getPath());
                                                            sb.append(", new version = ");
                                                            sb.append(i3);
                                                            LuckyDogLogger.i("LuckyDogNeedleInterceptor", StringBuilderCache.release(sb));
                                                            ILuckyDogSettingsService iLuckyDogSettingsService = (ILuckyDogSettingsService) ABServiceManager.get(ILuckyDogSettingsService.class);
                                                            C151U c151u = C151N.LIZ;
                                                            ILuckyDogCommonSettingsService.Channel channel = ILuckyDogCommonSettingsService.Channel.DYNAMIC;
                                                            int iLIZJ = C151N.LIZJ(channel);
                                                            if (i3 > iLIZJ) {
                                                                StringBuilder sb2 = StringBuilderCache.get();
                                                                sb2.append("new version = ");
                                                                sb2.append(i3);
                                                                sb2.append(" > local dynamic version = ");
                                                                sb2.append(iLIZJ);
                                                                LuckyDogLogger.i("LuckyDogNeedleInterceptor", StringBuilderCache.release(sb2));
                                                                if (iLuckyDogSettingsService != null) {
                                                                    iLuckyDogSettingsService.updateSettingIfNeededFromScene(channel, "needle");
                                                                }
                                                            }
                                                            ILuckyDogCommonSettingsService.Channel channel2 = ILuckyDogCommonSettingsService.Channel.STATIC;
                                                            int iLIZJ2 = C151N.LIZJ(channel2);
                                                            if (i3 > iLIZJ2) {
                                                                StringBuilder sb3 = StringBuilderCache.get();
                                                                sb3.append("new version = ");
                                                                sb3.append(i3);
                                                                sb3.append(" > local static version = ");
                                                                sb3.append(iLIZJ2);
                                                                LuckyDogLogger.i("LuckyDogNeedleInterceptor", StringBuilderCache.release(sb3));
                                                                if (iLuckyDogSettingsService != null) {
                                                                    iLuckyDogSettingsService.updateSettingIfNeededFromScene(channel2, "needle");
                                                                    return ssResponseProceed;
                                                                }
                                                            }
                                                        } else {
                                                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                                        }
                                                    } else {
                                                        i2++;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.n.LuckyDogNeedleInterceptor", "int", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("header parse error + ");
                                    sb4.append(e);
                                    sb4.append(".toString()");
                                    LuckyDogLogger.e("LuckyDogNeedleInterceptor", StringBuilderCache.release(sb4));
                                    return ssResponseProceed;
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.api.n.InterceptorUtil", "isMathSettingsNeedlePaths", "java/lang/Exception", ProfileManager.VERSION);
                    LuckyDogLogger.e("InterceptorUtil", "isMathSettingsNeedlePaths," + e2.getMessage());
                }
            }
            return ssResponseProceed;
        }
        return chain.proceed(null);
    }
}
