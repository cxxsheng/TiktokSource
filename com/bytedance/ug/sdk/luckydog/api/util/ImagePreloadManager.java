package com.bytedance.ug.sdk.luckydog.api.util;

import O.O;
import X.C150U;
import X.C150V;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public class ImagePreloadManager implements WeakHandler.IHandler {
    public static volatile ImagePreloadManager d;
    public static final String e;
    public final WeakHandler a;
    public final Map<String, String> b;
    public final Map<String, String> c;

    public interface Callback {
        void onError();

        void onSuccess(String str);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    public static ImagePreloadManager getInstance() {
        if (d == null) {
            synchronized (ImagePreloadManager.class) {
                if (d == null) {
                    d = new ImagePreloadManager();
                }
            }
        }
        return d;
    }

    public ImagePreloadManager() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "ImagePreloadManager_<init>_mHandler");
        this.a = weakHandler;
        this.b = new HashMap();
        this.c = new ConcurrentHashMap();
    }

    static {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        String str;
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (luckyDogApiConfigManager.getAppContext() == null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = null;
        } else {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(luckyDogApiConfigManager.getAppContext());
        }
        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "luckydog_native_pic");
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getAbsolutePath());
        if (file.getAbsolutePath().charAt(file.getAbsolutePath().length() - 1) == '/') {
            str = "";
        } else {
            str = "/";
        }
        sb.append(str);
        e = StringBuilderCache.release(sb);
    }

    public final String LIZ(String str) {
        Uri uri;
        if (!TextUtils.isEmpty(str)) {
            try {
                uri = Uri.parse(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.uti.ImagePreloadManager", "getUriByString", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        } else {
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.authority("luckydog.snssdk.com");
        builderBuildUpon.scheme("https");
        return DigestUtils.md5Hex(builderBuildUpon.toString());
    }

    public static Uri LIZIZ(File file) {
        if (file.exists() && file.length() > 0) {
            return Uri.fromFile(file);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getUriByFile file.length() = ");
        sb.append(file.length());
        sb.append(" file.exists() ");
        sb.append(file.exists());
        LuckyDogLogger.i("ImagePreloadManager", StringBuilderCache.release(sb));
        LuckyDogLogger.i("ImagePreloadManager", "getUriByFile file == null");
        return null;
    }

    public Uri tryGetConvertedUri(String str) {
        String strC;
        String strLIZ = LIZ(str);
        if (!TextUtils.isEmpty(strLIZ)) {
            if (((HashMap) this.b).containsKey(strLIZ)) {
                strC = (String) ((HashMap) this.b).get(strLIZ);
            } else {
                new StringBuilder();
                strC = O.C(e, strLIZ);
            }
            if (!TextUtils.isEmpty(strC)) {
                try {
                    File file = new File(strC);
                    if (file.isFile()) {
                        return LIZIZ(file);
                    }
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.uti.ImagePreloadManager", "tryGetConvertedUri", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public void downloadImage(String str, Callback callback) {
        LuckyDogApiConfigManager.INSTANCE.execute(new C150U(this, str, callback));
    }

    public void fetchImage(String str, boolean z, Callback callback) {
        LuckyDogApiConfigManager.INSTANCE.execute(new C150V(this, z, str, callback));
    }
}
