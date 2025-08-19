package com.bytedance.ies.ugc.aweme.commercialize.splash.init;

import X.AnonymousClass0172;
import X.C18TH;
import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdLocalUrlOptExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class SplashVideoCache {
    public final String LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final Map<String, Object> LIZ() {
        return (Map) this.LJ.getValue();
    }

    public SplashVideoCache(String awesomeSplashDirPath) {
        Intrinsics.checkNotNullParameter(awesomeSplashDirPath, "awesomeSplashDirPath");
        this.LIZ = awesomeSplashDirPath;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(142));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(141));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 32));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(32));
    }

    public final C18TH LIZJ(String str) {
        String[] stringArray = ((Keva) this.LIZJ.getValue()).getStringArray(str, null);
        if (stringArray == null || stringArray.length == 0) {
            return null;
        }
        String str2 = "";
        String str3 = "";
        String str4 = "";
        for (String str5 : stringArray) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str5, new String[]{" "}, false, 0, 6, (Object) null);
            String str6 = (String) listSplit$default.get(0);
            String str7 = (String) listSplit$default.get(1);
            int iHashCode = str6.hashCode();
            if (iHashCode != -1316467858) {
                if (iHashCode != 96572) {
                    if (iHashCode == 116076 && str6.equals("uri")) {
                        str3 = str7;
                    }
                } else if (str6.equals("aid")) {
                    str2 = str7;
                }
            } else if (str6.equals("file_name")) {
                str4 = str7;
            }
        }
        return new C18TH(str2, str3, str4);
    }

    public final boolean LIZLLL(String splashId) {
        Intrinsics.checkNotNullParameter(splashId, "splashId");
        C18TH c18thLIZJ = LIZJ(splashId);
        if (c18thLIZJ == null) {
            SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoInfo is null: ");
            sb.append(splashId);
            splashAdLogger.i("SplashVideoCache", StringBuilderCache.release(sb));
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZ);
        sb2.append(c18thLIZJ.LIZJ);
        boolean zExists = new File(StringBuilderCache.release(sb2)).exists();
        if (!zExists) {
            SplashAdLogger splashAdLogger2 = SplashAdLogger.PICK;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("file not exist: ");
            sb3.append(c18thLIZJ.LIZJ);
            splashAdLogger2.i("SplashVideoCache", StringBuilderCache.release(sb3));
        }
        return zExists;
    }

    public final void LJ(String str, String str2, String str3, String str4) {
        Keva keva = (Keva) this.LIZJ.getValue();
        C18TH c18th = new C18TH(str2, str3, str4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aid ");
        sb.append(c18th.LIZ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("uri ");
        sb2.append(c18th.LIZIZ);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("file_name ");
        sb3.append(c18th.LIZJ);
        keva.storeStringArray(str, new String[]{StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3)});
        if (this.LIZLLL) {
            LIZ().put(str2, str3);
        }
    }

    public final String LIZIZ(String str, String str2, String str3, boolean z) {
        String strRelease;
        Object obj;
        String strRelease2;
        if (((Boolean) SplashAdLocalUrlOptExperiment.LIZ.getValue()).booleanValue()) {
            if (str != null && str.length() != 0) {
                if (!LIZ().containsKey(str)) {
                    SplashAdLogger.PICK.d("SplashVideoCache", "getSplashAdVideoLocalUrlOpt: not topview");
                } else {
                    if (!AnonymousClass0172.LIZ() && str2 != null && str2.length() != 0) {
                        Object obj2 = LIZ().get(str);
                        if (!Intrinsics.areEqual(obj2, str2) && !Intrinsics.areEqual(obj2, str3)) {
                            SplashAdLogger.PICK.d("SplashVideoCache", "getSplashAdVideoLocalUrlOpt: uri not match");
                            return null;
                        }
                    }
                    String str4 = (String) ((ConcurrentHashMap) this.LJFF.getValue()).get(str);
                    if (str4 != null && str4.length() != 0) {
                        SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getSplashAdVideoLocalUrlOpt: cachedVideoPath: ");
                        sb.append(str4);
                        splashAdLogger.i("SplashVideoCache", StringBuilderCache.release(sb));
                        return str4;
                    }
                    if (z) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.LIZ);
                        sb2.append(str);
                        sb2.append("ENC");
                        strRelease2 = StringBuilderCache.release(sb2);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.LIZ);
                        sb3.append(str);
                        strRelease2 = StringBuilderCache.release(sb3);
                    }
                    if (new File(strRelease2).exists()) {
                        SplashAdLogger splashAdLogger2 = SplashAdLogger.PICK;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("getSplashAdVideoLocalUrl() called with: videoSourceId = [");
                        sb4.append(str);
                        sb4.append("] videoPath = ");
                        sb4.append(strRelease2);
                        splashAdLogger2.i("SplashVideoCache", StringBuilderCache.release(sb4));
                        ((ConcurrentHashMap) this.LJFF.getValue()).put(str, strRelease2);
                        return strRelease2;
                    }
                }
            }
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!AnonymousClass0172.LIZ() && str2 != null && str2.length() != 0 && (obj = LIZ().get(str)) != null && !Intrinsics.areEqual(obj, str2) && !Intrinsics.areEqual(obj, str3)) {
            SplashAdLogger.PICK.d("SplashVideoCache", "getSplashAdVideoLocalUrl: uri not match");
            return null;
        }
        if (z) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(this.LIZ);
            sb5.append(str);
            sb5.append("ENC");
            strRelease = StringBuilderCache.release(sb5);
        } else {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(this.LIZ);
            sb6.append(str);
            strRelease = StringBuilderCache.release(sb6);
        }
        if (!new File(strRelease).exists()) {
            return null;
        }
        SplashAdLogger splashAdLogger3 = SplashAdLogger.PICK;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("getSplashAdVideoLocalUrl() called with: videoSourceId = [");
        sb7.append(str);
        sb7.append("] videoPath = ");
        sb7.append(strRelease);
        splashAdLogger3.d("SplashVideoCache", StringBuilderCache.release(sb7));
        return strRelease;
    }
}
