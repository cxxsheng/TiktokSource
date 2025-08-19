package com.lynx.tasm.behavior.ui.image;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.utils.ContextUtils;
import java.util.HashMap;
import javax.xml.transform.Transformer;

/* loaded from: classes32.dex */
public class ImageUrlRedirectUtils {
    public static String asyncRedirectUrl(LynxContext lynxContext, String str) {
        return redirectUrl(lynxContext, str, true);
    }

    public static String redirectUrl(Context context, String str) {
        return redirectUrl(context, str, false);
    }

    public static String redirectResUrlIfNeed(Context context, String str) {
        if (str.startsWith("res:///")) {
            for (int i = 7; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt < '0' || cCharAt > '9') {
                    int iIndexOf = str.indexOf(46);
                    if (iIndexOf < 0) {
                        iIndexOf = str.length();
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), str.substring(7, iIndexOf), "drawable", context.getPackageName());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("res:///");
                    sb.append(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                    return StringBuilderCache.release(sb);
                }
            }
        }
        return str;
    }

    public static String redirectUrl(Context context, String str, boolean z) {
        ImageInterceptor imageInterceptor;
        String strShouldRedirectImageUrl;
        if ((context instanceof LynxContext) && !TextUtils.isEmpty(str)) {
            LynxContext lynxContext = ContextUtils.toLynxContext(context);
            if (lynxContext == null) {
                LLog.e("ImageUrlRedirectUtils", "redirecting url failed due to no context available");
                return str;
            }
            if (z) {
                imageInterceptor = lynxContext.getAsyncImageInterceptor();
            } else {
                imageInterceptor = lynxContext.imageInterceptor();
            }
            if (imageInterceptor != null && (strShouldRedirectImageUrl = shouldRedirectImageUrl(imageInterceptor, str, lynxContext.getTemplateUrl())) != null) {
                return redirectResUrlIfNeed(lynxContext, strShouldRedirectImageUrl);
            }
            return str;
        }
        return str;
    }

    public static String shouldRedirectImageUrl(ImageInterceptor imageInterceptor, String str, String str2) {
        int iLastIndexOf;
        if (TraceEvent.isTracingStarted()) {
            HashMap map = new HashMap();
            map.put("url", str);
            TraceEvent.beginSection("Interceptor.shouldRedirectImageUrl", map);
        }
        String strShouldRedirectImageUrl = imageInterceptor.shouldRedirectImageUrl(str);
        TraceEvent.endSection("Interceptor.shouldRedirectImageUrl");
        if (strShouldRedirectImageUrl != null) {
            return strShouldRedirectImageUrl;
        }
        if (!TextUtils.isEmpty(str) && str.startsWith("./") && !TextUtils.isEmpty(str2) && (iLastIndexOf = str2.lastIndexOf("/")) > 0) {
            String strSubstring = str2.substring(0, iLastIndexOf);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstring);
            sb.append(str.substring(1));
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("shouldRedirectImageUrl use local image url:");
            sb2.append(strRelease);
            LLog.d("ImageUrlRedirectUtils", StringBuilderCache.release(sb2));
            if (!strRelease.startsWith("http") && !strRelease.startsWith("file://") && !strRelease.startsWith("content://") && !strRelease.startsWith("res://") && !strRelease.startsWith("data:")) {
                if (strRelease.startsWith("assets:///")) {
                    return strRelease.replace("assets:///", "asset:///");
                }
                if (strRelease.startsWith("assets://")) {
                    return strRelease.replace("assets://", "asset:///");
                }
                if (strRelease.startsWith("asset:///")) {
                    return strRelease;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("file://");
                sb3.append(strRelease);
                return StringBuilderCache.release(sb3);
            }
            return strRelease;
        }
        return null;
    }

    public static void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
        LynxContext lynxContext = ContextUtils.toLynxContext(context);
        if (lynxContext == null) {
            LLog.e("ImageUrlRedirectUtils", "load image failed due to no context available");
            return;
        }
        ImageInterceptor imageInterceptor = lynxContext.imageInterceptor();
        if (imageInterceptor != null) {
            imageInterceptor.loadImage(lynxContext, str, str2, f, f2, transformer, completionHandler);
        } else {
            completionHandler.imageLoadCompletion(null, null);
        }
    }
}
