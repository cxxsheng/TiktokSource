package com.bytedance.bmf_mods_lite.helper;

import X.C2304751F3e;
import X.C2304761F3f;
import X.C459740Hth;
import X.C461620Hwj;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS49S0000100_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class JniDownloadHelperWrapper {
    public static final JniDownloadHelperWrapper INSTANCE = new JniDownloadHelperWrapper();

    public final native void nCallbackResult(long j, int i, String str);

    @JvmStatic
    public static final int downloadVqscoreModel(long j, String str, String str2, String str3, String str4, String str5) {
        String str6;
        c cVar = c.LIZ;
        ALambdaS49S0000100_50 aLambdaS49S0000100_50 = new ALambdaS49S0000100_50(j, 1);
        cVar.getClass();
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str5) && str != null) {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "downloadDir.absolutePath");
                if (!C459740Hth.LIZIZ(absolutePath)) {
                    Intrinsics.checkNotNull(str2);
                    Intrinsics.checkNotNull(str3);
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("host", str2), TuplesKt.to("accessKey", str3));
                    if (str4 != null && str4.length() > 0) {
                        mapMutableMapOf.put("deviceId", str4);
                    }
                    StringBuilder sb = new StringBuilder();
                    com.bytedance.bmf_mods_lite.downloader.custom.b bVar = new com.bytedance.bmf_mods_lite.downloader.custom.b();
                    if (str5 != null) {
                        str6 = str5;
                    } else {
                        str6 = "";
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str5);
                    sb2.append("_dir");
                    bVar.LIZ(str6, StringBuilderCache.release(sb2), sb, mapMutableMapOf, file, new b(aLambdaS49S0000100_50, sb));
                    return 200010;
                }
                return -100020;
            }
            return -100020;
        }
        return -100020;
    }

    @JvmStatic
    public static final int downloadAesBoostModel(long j, String str, String str2, String str3, String str4, String str5, int[] iArr) throws IOException {
        Object objCreateFailure;
        c cVar = c.LIZ;
        ALambdaS49S0000100_50 aLambdaS49S0000100_50 = new ALambdaS49S0000100_50(j, 0);
        cVar.getClass();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str5)) {
            if (iArr != null && iArr.length == 0) {
                return -100020;
            }
            Intrinsics.checkNotNull(str);
            File file = new File(str);
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "downloadDir.absolutePath");
            if (C459740Hth.LIZIZ(absolutePath)) {
                return -100020;
            }
            try {
                C2304751F3e c2304751F3e = new C2304751F3e();
                ((HashMap) c2304751F3e.LIZ).put("host", str2);
                ((HashMap) c2304751F3e.LIZ).put("accessKey", str3);
                ((HashMap) c2304751F3e.LIZ).put("deviceId", str4);
                c2304751F3e.LIZJ = iArr;
                c2304751F3e.LIZIZ = str5;
                objCreateFailure = c2304751F3e.LIZ();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.h.dow38", "downloadAesBoostModel", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DownloadHelper downloadAesBoostModel error, ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                C461620Hwj.LIZIZ(StringBuilderCache.release(sb));
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            C2304761F3f c2304761F3f = (C2304761F3f) objCreateFailure;
            if (c2304761F3f == null) {
                return -100020;
            }
            StringBuilder sb2 = new StringBuilder();
            com.bytedance.bmf_mods_lite.downloader.custom.b bVar = new com.bytedance.bmf_mods_lite.downloader.custom.b();
            int[] iArr2 = c2304761F3f.LIZJ;
            Intrinsics.checkNotNullExpressionValue(iArr2, "config.groupIds");
            ArrayList arrayList = new ArrayList(iArr2.length);
            for (int i : iArr2) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(c2304761F3f.LIZIZ);
                sb3.append('_');
                sb3.append(i);
                arrayList.add(StringBuilderCache.release(sb3));
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(c2304761F3f.LIZIZ);
                sb4.append("_dir");
                String strRelease = StringBuilderCache.release(sb4);
                Map<String, String> map = c2304761F3f.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "config.paramMap");
                bVar.LIZIZ((String[]) array, strRelease, sb2, map, file, new a(aLambdaS49S0000100_50, sb2));
                return 200010;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        return -100020;
    }
}
