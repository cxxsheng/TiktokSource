package com.bytedance.ies.android.rifle.initializer.web;

import X.C1515010pQ0;
import X.C1543400q9n;
import X.C1544470qBW;
import X.C1544500qBZ;
import X.C1545410qD2;
import X.C1548480qHz;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.rifle.settings.RifleAdSettingManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPOutputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class RiflePassBackWebInfoHandler {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final String LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final AtomicInteger LJFF;
    public static final RiflePassBackWebInfoHandler LJI;

    public static Map LIZJ() {
        Lazy lazy = LIZLLL;
        KProperty[] kPropertyArr = LIZ;
        return (Map) lazy.getValue();
    }

    public static String LJ() {
        String strLJII;
        RifleAdSettingManager.LIZLLL.getClass();
        C1544470qBW c1544470qBWLIZ = C1515010pQ0.LIZ().LIZ();
        if (c1544470qBWLIZ == null || (strLJII = c1544470qBWLIZ.LJII()) == null) {
            return null;
        }
        int length = strLJII.length() / 4;
        CharSequence charSequenceSubSequence = strLJII.subSequence(0, length);
        StringBuilder sb = new StringBuilder();
        String strSubstring = strLJII.substring(length);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring);
        sb.append(charSequenceSubSequence);
        return sb.toString();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RiflePassBackWebInfoHandler.class), "handler", "getHandler()Landroid/os/Handler;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RiflePassBackWebInfoHandler.class), "dataMap", "getDataMap()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RiflePassBackWebInfoHandler.class), "headerMap", "getHeaderMap()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl3);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        LJI = new RiflePassBackWebInfoHandler();
        LIZIZ = RiflePassBackWebInfoHandler.class.getSimpleName();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(135));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(134));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(136));
        LJFF = new AtomicInteger(0);
    }

    public static byte[] LIZIZ(String str) throws Throwable {
        boolean z;
        GZIPOutputStream gZIPOutputStream;
        Charset charsetForName;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        GZIPOutputStream gZIPOutputStream2 = null;
        if (z) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            gZIPOutputStream = gZIPOutputStream2;
        }
        try {
            charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(charsetName)");
        } catch (IOException e2) {
            e = e2;
            gZIPOutputStream2 = gZIPOutputStream;
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.web.RiflePassBackWebInfoHandler", "com3", "java/io/IOException", ProfileManager.VERSION);
            e.getMessage();
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            if (gZIPOutputStream != null) {
                gZIPOutputStream.close();
            }
            throw th;
        }
        if (str != null) {
            byte[] bytes = str.getBytes(charsetForName);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            gZIPOutputStream.write(bytes);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    public static boolean LIZ(C1548480qHz c1548480qHz, C1543400q9n c1543400q9n) {
        Context applicationContext;
        int iLJIIIIZZ;
        if ((c1548480qHz instanceof C1548480qHz) && (c1543400q9n instanceof C1545410qD2)) {
            if (((C1545410qD2) c1543400q9n).LJJIZ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enableWebReport");
            }
            if (!(!Intrinsics.areEqual(r1.getValue(), Boolean.TRUE))) {
                RifleAdSettingManager.LIZLLL.getClass();
                C1544470qBW c1544470qBWLIZ = C1515010pQ0.LIZ().LIZ();
                if (c1544470qBWLIZ != null && (iLJIIIIZZ = c1544470qBWLIZ.LJIIIIZZ()) > 0 && LJFF.get() >= iLJIIIIZZ) {
                    return false;
                }
                IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                if (iHostContextDepend != null) {
                    applicationContext = iHostContextDepend.getApplicationContext();
                } else {
                    applicationContext = null;
                }
                C1544470qBW c1544470qBWLIZ2 = C1515010pQ0.LIZ().LIZ();
                if (c1544470qBWLIZ2 != null && c1544470qBWLIZ2.LJIILJJIL() && (applicationContext == null || NetworkUtils.getNetworkType(applicationContext) != NetworkUtils.NetworkType.WIFI)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static void LIZLLL(Uri uri, C1548480qHz c1548480qHz, C1545410qD2 c1545410qD2) {
        if (!LIZ(c1548480qHz, c1545410qD2)) {
            return;
        }
        String queryParameter = uri.getQueryParameter("url");
        String queryParameter2 = uri.getQueryParameter("html");
        if (!TextUtils.isEmpty(queryParameter) && !TextUtils.isEmpty(queryParameter2)) {
            if (queryParameter == null) {
                Intrinsics.throwNpe();
            }
            if (queryParameter2 == null) {
                Intrinsics.throwNpe();
            } else {
                LIZJ().put(queryParameter, StringsKt__StringsKt.removeSurrounding(queryParameter2, (CharSequence) "\""));
            }
        }
    }
}
