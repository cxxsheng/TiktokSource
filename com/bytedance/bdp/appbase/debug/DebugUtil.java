package com.bytedance.bdp.appbase.debug;

import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.devtool.DevToolIpcProvider;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.File;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes4.dex */
public class DebugUtil {
    public static final boolean DEBUG;
    public static boolean DEBUGLOG = false;
    public static volatile int LIZ = -1;
    public static BdpDevToolService.DevEnvEntity LIZIZ;

    public static String LIZ(ContentResolver contentResolver, String str) {
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class)) {
            return Settings.Global.getString(contentResolver, str);
        }
        Object[] objArr = {contentResolver, str};
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class, objArr)) {
            return Settings.Global.getString(contentResolver, str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(609208741);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String string = Settings.Global.getString(contentResolver, str);
        heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, string, extraInfo, true);
        return string;
    }

    public static boolean isLocalTest() {
        return false;
    }

    static {
        boolean z;
        boolean z2 = false;
        if (!debug() && !BdpLogger.isLocalTest()) {
            z = false;
        } else {
            z = true;
        }
        DEBUG = z;
        if (debug() || BdpLogger.isLocalTest()) {
            z2 = true;
        }
        DEBUGLOG = z2;
    }

    public static boolean debug() {
        int i;
        boolean z = false;
        if (LIZ == -1) {
            synchronized (DebugUtil.class) {
                if (LIZ != -1) {
                    if (LIZ == 1) {
                        z = true;
                    }
                    return z;
                }
                boolean zLIZJ = LIZJ(BdpBaseApp.getApplication());
                BdpManager.getInst().setDebugMode(zLIZJ);
                if (zLIZJ) {
                    i = 1;
                } else {
                    i = 0;
                }
                LIZ = i;
            }
        }
        if (LIZ != 1) {
            return false;
        }
        return true;
    }

    public static BdpDevToolService.DevEnvEntity getDevEnvEntity() {
        if (LIZIZ == null) {
            LIZIZ = ((DevToolIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(DevToolIpcProvider.class)).getDevEnvEntity();
        }
        return LIZIZ;
    }

    public static HashMap<String, String> getDevRequestHeader() {
        HashMap<String, String> map = new HashMap<>();
        BdpDevToolService.DevEnvEntity devEnvEntity = getDevEnvEntity();
        if (devEnvEntity != null) {
            if (devEnvEntity.isBoe()) {
                map.put("X-USE-BOE", ProfileManager.VERSION);
                map.put("X-TT-ENV", devEnvEntity.getLane());
            } else if (devEnvEntity.isPpe()) {
                map.put("X-USE-PPE", ProfileManager.VERSION);
                map.put("X-TT-ENV", devEnvEntity.getLane());
                return map;
            }
        }
        return map;
    }

    public static boolean LIZIZ(Context context) {
        if (!isLocalTest()) {
            return false;
        }
        if (!KevaSpAopHook.getSharedPreferences(context, "oscar_sp_file", 0).getBoolean("oscar_on", false) && !Objects.equals(LIZ(context.getContentResolver(), "debug.trigger"), "caseai") && !Objects.equals(LIZ(context.getContentResolver(), "trigger"), "caseai")) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Application application) {
        boolean zIsDebugMode = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).isDebugMode();
        BdpManager.getInst().setDebugMode(zIsDebugMode);
        if (zIsDebugMode) {
            return true;
        }
        try {
            File file = new File((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(application) + "/") + "debug.flag");
            if (file.exists()) {
                return checkDebugSign(file.getAbsolutePath());
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.deb.DebugUtil", "shouldDebug", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean checkDebugSign(String str) {
        try {
            PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(IOUtils.readBytes(str)));
            Signature signature = Signature.getInstance("MD5withRSA");
            signature.initSign(privateKeyGeneratePrivate);
            signature.update("hello bdp debug".getBytes());
            byte[] bArrSign = signature.sign();
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKUjAAuFnt+qL1wJkAffJRTrBSAnCf/n4aoLPgpq4BjyWaWzxeXVUwhKadPFjNePa6P5v7jmvZVejvLTq77HlqkCAwEAAQ==", 0)));
            Signature signature2 = Signature.getInstance("MD5withRSA");
            signature2.initVerify(publicKeyGeneratePublic);
            signature2.update("hello bdp debug".getBytes());
            return signature2.verify(bArrSign);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.deb.DebugUtil", "checkDebugSign", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static void logOrThrow(String str, Object... objArr) {
        if (debug() && isLocalTest()) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : objArr) {
                sb.append(" ");
                sb.append(obj);
            }
            String string = sb.toString();
            if (objArr.length > 0 && (objArr[objArr.length - 1] instanceof Throwable)) {
                throw new RuntimeException(string, (Throwable) objArr[objArr.length - 1]);
            }
            throw new RuntimeException(string);
        }
        BdpLogger.e(str, objArr);
    }

    public static void outputError(String str, Object... objArr) {
        if (debug() && isLocalTest()) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : objArr) {
                sb.append(" ");
                sb.append(obj);
            }
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            if (hostApplication != null) {
                ToastManager globalInstance = ToastManager.getGlobalInstance();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("debug info: ");
                sb2.append(sb.toString());
                globalInstance.showToast(hostApplication, StringBuilderCache.release(sb2), 1L, null);
            }
        }
        BdpLogger.e(str, objArr);
    }
}
