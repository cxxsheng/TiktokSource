package com.bytedance.ies.ugc.aweme.commercialize.splash.init;

import O.O;
import X.C18NF;
import X.C18QQ;
import X.C18QR;
import X.C21288218Cn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.TopViewStorePathAB;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SplashAwemeCacheOptHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(61));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(60));

    public static int LIZIZ() {
        return ((Number) LIZIZ.getValue()).intValue();
    }

    public static File LIZ(String str, String str2) {
        File file;
        File parentFile;
        if (str2 != null) {
            file = new File(str, str2);
        } else {
            file = new File(str);
        }
        if (((Boolean) TopViewStorePathAB.LIZ.getValue()).booleanValue() && (parentFile = file.getParentFile()) != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        if (!file.exists()) {
            try {
                Result.m1866constructorimpl(Boolean.valueOf(file.createNewFile()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ini.spl4", "ensfiexi2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        SplashAdLogger.COMMON.d("SplashAwemeCache", O.C("current file is ", file.getCanonicalPath()));
        return file;
    }

    public static String LIZJ(int i, String str) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append(".json");
                            return StringBuilderCache.release(sb);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("splash_aweme__");
                        sb2.append(((Number) LIZ.getValue()).longValue());
                        sb2.append('_');
                        sb2.append(str);
                        sb2.append("_parcel");
                        return StringBuilderCache.release(sb2);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(((Number) LIZ.getValue()).longValue());
                    sb3.append('_');
                    sb3.append(str);
                    sb3.append(".parcel");
                    return StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("splash_aweme__");
                sb4.append(str);
                sb4.append("_pb");
                return StringBuilderCache.release(sb4);
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str);
            sb5.append(".pb");
            return StringBuilderCache.release(sb5);
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(str);
        sb6.append(".json");
        return StringBuilderCache.release(sb6);
    }

    public static Aweme LIZLLL(String splashId, String parent) {
        Object objCreateFailure;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(splashId, "splashId");
        Intrinsics.checkNotNullParameter(parent, "parent");
        File file = new File(parent, LIZJ(0, splashId));
        if (file.exists()) {
            try {
                StringBuilder sb = new StringBuilder();
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                }
                bufferedReader.close();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Gson gson = GsonProvider.CC.get().getGson();
                System.currentTimeMillis();
                int i = C18QR.LIZ;
                if (i == 2 || i == 100) {
                    if (C18QQ.LIZIZ == null) {
                        synchronized (C18QQ.class) {
                            if (C18QQ.LIZIZ == null) {
                                try {
                                    gson = gson.newBuilder().create();
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.gso7", "optgs", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                C18QQ.LIZIZ = gson;
                            }
                        }
                    }
                    gson = C18QQ.LIZIZ;
                }
                Object objFromJson = gson.fromJson(string, new TypeToken<Map<String, ? extends Aweme>>() { // from class: X.01Sp
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                objCreateFailure = (Map) objFromJson;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.com1.spl.ini.spl4", "reafj", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Map map = (Map) objCreateFailure;
            if (map != null && (aweme = (Aweme) map.get(splashId)) != null) {
                C18NF.LIZLLL(splashId, new C21288218Cn("decode_from", 0));
                SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Read from json file success for splash ");
                sb2.append(splashId);
                splashAdLogger.i("SplashAwemeCache", StringBuilderCache.release(sb2));
                return aweme;
            }
        }
        return null;
    }
}
