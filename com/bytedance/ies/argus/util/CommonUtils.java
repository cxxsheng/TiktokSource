package com.bytedance.ies.argus.util;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.Deferred;

/* loaded from: classes3.dex */
public final class CommonUtils {
    public static final CommonUtils LIZ = new CommonUtils();

    public static String LIZIZ(String str) {
        if (str != null) {
            try {
                Uri uri = Uri.parse(str);
                if (uri != null) {
                    return uri.getHost();
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ar.uti.CommonUtils", "getHostByUrl", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static String LJFF(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) url, '?', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return url;
        }
        String strSubstring = url.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static boolean LJII(Deferred deferred) {
        Intrinsics.checkNotNullParameter(deferred, "<this>");
        return ((Boolean) BuildersKt__BuildersKt.runBlocking$default(null, new CommonUtils$safelyAwait$1(deferred, null), 1, null)).booleanValue();
    }

    public static void LJIIIIZZ(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ((Boolean) BuildersKt__BuildersKt.runBlocking$default(null, new CommonUtils$safelyAwaitAll$1(list, null), 1, null)).booleanValue();
    }

    public static String LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (!Intrinsics.areEqual(uri.getScheme(), "http") && !Intrinsics.areEqual(uri.getScheme(), "https")) {
            String strLJI = LJI(uri, "a_surl");
            if (strLJI == null) {
                String strLJI2 = LJI(uri, "surl");
                if (strLJI2 == null) {
                    return LJI(uri, "url");
                }
                return strLJI2;
            }
            return strLJI;
        }
        return uri.toString();
    }

    public static String LIZJ(Object obj) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(obj, "obj");
        try {
            objCreateFailure = String.valueOf(System.identityHashCode(obj));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.ar.uti.CommonUtils", "getObjectId", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    public static String LIZLLL(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) domain, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() > 2) {
            return CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.drop(listSplit$default, 1), ".", null, null, 0, null, null, 62, null);
        }
        return null;
    }

    public static String LJIIIZ(String str) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] digest = messageDigest.digest(bytes);
            Intrinsics.checkNotNullExpressionValue(digest, "digest");
            return ArraysKt___ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) AFLambdaS363S0000000_10.get$arr$(17), 30, (Object) null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.uti.CommonUtils", "toMD5", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LJI(Uri uri, String key) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return uri.getQueryParameter(key);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.ar.uti.CommonUtils", "safgqpar1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LJ(String str, String reg) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(reg, "reg");
        try {
            objCreateFailure = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(reg).matcher(str).find());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.ar.uti.CommonUtils", "matchReg", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.FALSE;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }
}
