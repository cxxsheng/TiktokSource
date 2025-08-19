package com.bytedance.ies.ugc.appcontext;

import X.C0URT;
import X.C0URU;
import X.C1259210ilQ;
import X.C1A36;
import X.C439890H6q;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.hms.kit.awareness.internal.hmscore.AwarenessInBean;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes41.dex */
public final class AppContextManager {
    public static volatile String appName;
    public static volatile String buildTimestamp;
    public static volatile C0URU bussinessVersionInfo;
    public static volatile int clientType;
    public static volatile Application context;
    public static volatile String feedbackAppKey;
    public static volatile String flavor;
    public static volatile boolean isBundle;
    public static volatile boolean isDouyinOS;
    public static volatile boolean isHotsoon;
    public static volatile boolean isPreinstall;
    public static volatile String releaseBuild;
    public static volatile String stringAppName;
    public static volatile Integer stringAppNameResId;
    public static volatile String subChannel;
    public static volatile String tweakedChannel;
    public static volatile C0URT versionInfo;
    public static final AppContextManager INSTANCE = new AppContextManager();
    public static final Lazy STRING_APP_NAME$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(35));
    public static volatile ApiHost apiHost = new ApiHost();
    public static volatile int appId = -1;
    public static volatile String gitBranch = "";
    public static volatile String gitSHA = "";
    public static volatile String gitUsername = "";
    public static volatile String gitUserEmail = "";
    public static volatile String channel = "unknown";
    public static String sigHash = "";
    public static volatile String mainFunction = "";
    public static volatile String buildUniqueTag = "";
    public static volatile String buildUuid = "";
    public static volatile boolean isAllInOneBuild = true;
    public static volatile String isDebugLogFilterEnable = "";

    public static /* synthetic */ void getClientType$annotations() {
    }

    @JvmStatic
    public static final ApiHost getApiHost() {
        return apiHost;
    }

    @JvmStatic
    public static final String getChannelStatic() {
        return channel;
    }

    @JvmStatic
    public static final int getClientTypeStatic() {
        return clientType;
    }

    @JvmStatic
    public static final String getMainFunction() {
        return mainFunction;
    }

    public final int getAppId() {
        return appId;
    }

    public final String getBuildUniqueTag() {
        return buildUniqueTag;
    }

    public final String getBuildUuid() {
        return buildUuid;
    }

    public final String getChannel() {
        return channel;
    }

    public final int getClientType() {
        return clientType;
    }

    public final String getGitBranch() {
        return gitBranch;
    }

    public final String getGitSHA() {
        return gitSHA;
    }

    public final String getGitUserEmail() {
        return gitUserEmail;
    }

    public final String getGitUsername() {
        return gitUsername;
    }

    public final String getTweakedChannel() {
        return tweakedChannel;
    }

    public final boolean isAllInOneBuild() {
        return isAllInOneBuild;
    }

    public final boolean isBundle() {
        return isBundle;
    }

    public final String isDebugLogFilterEnable() {
        return isDebugLogFilterEnable;
    }

    public final boolean isDouyinOS() {
        return isDouyinOS;
    }

    public final boolean isHotsoon() {
        return isHotsoon;
    }

    public final boolean isPreinstall() {
        return isPreinstall;
    }

    public final String getStringAppName() {
        return getSTRING_APP_NAME();
    }

    private final String getSTRING_APP_NAME() {
        return (String) STRING_APP_NAME$delegate.getValue();
    }

    @JvmStatic
    public static final long getUpdateVersionCodeStatic() {
        C0URU c0uru = bussinessVersionInfo;
        if (c0uru == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bussinessVersionInfo");
            c0uru = null;
        }
        return c0uru.LIZJ;
    }

    public final String getAppName() {
        String str = appName;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appName");
            return null;
        }
        return str;
    }

    public final Context getApplicationContext() {
        Application application = context;
        if (application == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            return null;
        }
        return application;
    }

    public final String getBuildTimestamp() {
        String str = buildTimestamp;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buildTimestamp");
            return null;
        }
        return str;
    }

    public final long getBussinessVersionCode() {
        C0URU c0uru = bussinessVersionInfo;
        if (c0uru == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bussinessVersionInfo");
            c0uru = null;
        }
        return c0uru.LIZ;
    }

    public final String getBussinessVersionName() {
        C0URU c0uru = bussinessVersionInfo;
        if (c0uru == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bussinessVersionInfo");
            c0uru = null;
        }
        return c0uru.LIZIZ;
    }

    public final String getFeedbackAppKey() {
        String str = feedbackAppKey;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedbackAppKey");
            return null;
        }
        return str;
    }

    public final String getFlavor() {
        String str = flavor;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flavor");
            return null;
        }
        return str;
    }

    public final String getReleaseBuild() {
        String str = releaseBuild;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("releaseBuild");
            return null;
        }
        return str;
    }

    public final String getSubChannel() {
        String str = subChannel;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return getChannel();
        }
        return str;
    }

    public final long getUpdateVersionCode() {
        C0URU c0uru = bussinessVersionInfo;
        if (c0uru == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bussinessVersionInfo");
            c0uru = null;
        }
        return c0uru.LIZJ;
    }

    public final long getVersionCode() {
        C0URT c0urt = versionInfo;
        if (c0urt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("versionInfo");
            c0urt = null;
        }
        return c0urt.LIZ;
    }

    public final String getVersionName() {
        C0URT c0urt = versionInfo;
        if (c0urt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("versionInfo");
            c0urt = null;
        }
        return c0urt.LIZIZ;
    }

    public final boolean isDouyinLite() {
        if (getClientType() == 3) {
            return true;
        }
        return false;
    }

    public final boolean isHubble() {
        if (getClientType() == 9) {
            return true;
        }
        return false;
    }

    public final boolean isJingXuan() {
        if (getClientType() == 8) {
            return true;
        }
        return false;
    }

    public final boolean isLegou() {
        if (getClientType() == 7) {
            return true;
        }
        return false;
    }

    public final String getSigHash() {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        Signature[] signatureArr;
        if (!TextUtils.isEmpty(sigHash)) {
            return sigHash;
        }
        try {
            Application application = context;
            Application application2 = null;
            if (application == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                application = null;
            }
            PackageManager packageManager = application.getPackageManager();
            Application application3 = context;
            if (application3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            } else {
                application2 = application3;
            }
            packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, application2.getPackageName(), 64);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.app8.AppContextManager", "getSigHash", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null && (signatureArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures) != null && signatureArr.length >= 1) {
            Signature signature = signatureArr[0];
            if (signature == null) {
                return sigHash;
            }
            String strMd5Hex = DigestUtils.md5Hex(signature.toByteArray());
            Intrinsics.checkNotNullExpressionValue(strMd5Hex, "md5Hex(...)");
            sigHash = strMd5Hex;
            return sigHash;
        }
        return sigHash;
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x0172, code lost:
    
        r8 = (java.lang.String[]) new kotlin.text.Regex("_").split(r8, 4).toArray(new java.lang.String[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0186, code lost:
    
        if (r8 == null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x018a, code lost:
    
        if (r8.length < 3) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x018c, code lost:
    
        r2 = r8[2];
     */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x020f: IF  (r9 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:170:? (LINE:524815), block:B:139:0x020f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void internalInit() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 545
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.appcontext.AppContextManager.internalInit():void");
    }

    public final void setIsPreinstall(boolean z) {
        isPreinstall = z;
    }

    @JvmStatic
    public static final void setMainFunction(String mFunction) {
        Intrinsics.checkNotNullParameter(mFunction, "mFunction");
        mainFunction = mFunction;
    }

    public final String getStringByResId(int i) {
        try {
            Application application = context;
            if (application == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                application = null;
            }
            String string = application.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.app8.AppContextManager", "getStringByResId", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public final void init(C1A36 builder) throws IOException {
        boolean z;
        String str;
        String versionName;
        long j;
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Application application = builder.LIZ;
        Application application2 = null;
        if (application == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            application = null;
        }
        context = application;
        stringAppNameResId = builder.LIZJ;
        stringAppName = null;
        String str2 = builder.LIZLLL;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appName");
            str2 = null;
        }
        appName = str2;
        String str3 = builder.LJFF;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flavor");
            str3 = null;
        }
        flavor = str3;
        long j2 = builder.LJI;
        String str4 = builder.LJ;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(AwarenessInBean.VERSION_NAME);
            str4 = null;
        }
        versionInfo = new C0URT(j2, str4);
        String str5 = builder.LJII;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedbackAppKey");
            str5 = null;
        }
        feedbackAppKey = str5;
        clientType = builder.LJIIIZ;
        isBundle = builder.LJIIJ;
        appId = builder.LJIIIIZZ;
        C0URT c0urt = versionInfo;
        if (c0urt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("versionInfo");
            c0urt = null;
        }
        long jIntValue = -1;
        if (!TextUtils.isEmpty(c0urt.LIZIZ) && c0urt.LIZ != 0 && c0urt.LIZ != -1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Application context2 = context;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            Intrinsics.checkNotNullParameter(context2, "context");
            try {
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context2.getPackageManager(), context2.getPackageName(), 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.app8.InternalKt", "readVersionInfoFromPackageManager", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
                versionName = "";
                j = -1;
            } else {
                versionName = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName;
                Intrinsics.checkNotNullExpressionValue(versionName, "versionName");
                j = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
            }
            versionInfo = new C0URT(j, versionName);
        }
        Application context3 = context;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        Intrinsics.checkNotNullParameter(context3, "context");
        AppContextManager appContextManager = INSTANCE;
        String versionName2 = appContextManager.getVersionName();
        long versionCode = appContextManager.getVersionCode();
        try {
            str = (String) C439890H6q.LIZIZ(context3, "SS_VERSION_NAME");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.app8.InternalKt", "readBussinessInfoFromManifest", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (str == null) {
            str = versionName2;
        }
        try {
            versionCode = ((Integer) C439890H6q.LIZIZ(context3, "SS_VERSION_CODE")).intValue();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.app8.InternalKt", "readBussinessInfoFromManifest", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            jIntValue = ((Integer) C439890H6q.LIZIZ(context3, "UPDATE_VERSION_CODE")).intValue();
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.ie.u.app8.InternalKt", "readBussinessInfoFromManifest", "java/lang/Throwable", ProfileManager.VERSION);
        }
        bussinessVersionInfo = new C0URU(versionCode, str, jIntValue);
        isDouyinOS = builder.LJIIJJI;
        isPreinstall = builder.LJIIL;
        isHotsoon = builder.LJIILIIL;
        internalInit();
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Application application3 = builder.LIZ;
        if (application3 != null) {
            application2 = application3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        appMonitor.init(application2);
        appMonitor.setProcessActivityLifecycleFilter(builder.LIZIZ);
    }

    public final String getApkInfoByKey(Context context2, String str) {
        if (context2 != null && str != null) {
            return C1259210ilQ.LIZ(context2, str);
        }
        return "";
    }

    @JvmStatic
    public static final void setHost(String hostI, String hostChannel, String hostDomestic) {
        Intrinsics.checkNotNullParameter(hostI, "hostI");
        Intrinsics.checkNotNullParameter(hostChannel, "hostChannel");
        Intrinsics.checkNotNullParameter(hostDomestic, "hostDomestic");
        ApiHost apiHost2 = apiHost;
        apiHost2.API_HOST_I_SNSSDK = hostI;
        apiHost2.API_HOST_I_CHANNEL = hostChannel;
        apiHost2.API_HOST_DOMESTIC = hostDomestic;
    }
}
