package com.ss.android.ugc.aweme.familiar.friends_story.util;

import X.C1294300jg1;
import android.content.Context;
import android.os.Environment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.bean.InteractiveInfo;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class Story2DiskCache {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(803));
    public static final C1294300jg1 LIZIZ;
    public static final Map<String, InteractiveInfo> LIZJ;

    public static ReentrantReadWriteLock LIZIZ() {
        return (ReentrantReadWriteLock) LIZ.getValue();
    }

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_story2_interactive_");
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        sb.append(curUserId);
        String strHexDigest = Md5Utils.hexDigest(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(strHexDigest, "hexDigest(...)");
        return strHexDigest;
    }

    static {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        String path;
        boolean z;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        if (Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState()) || !Environment.isExternalStorageRemovable() ? (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(applicationContext)) == null || (path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath()) == null : (path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext).getPath()) == null) {
            path = "";
        }
        if (path.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        C1294300jg1 c1294300jg1LJIIL = null;
        if (z) {
            ALog.i("Story2DiskCache", "try getDiskCacheDir(), but cachePath is empty");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(path);
            sb.append(File.separator);
            sb.append(Md5Utils.hexDigest("story2_disk_cache"));
            File file = new File(StringBuilderCache.release(sb));
            try {
                c1294300jg1LJIIL = C1294300jg1.LJIIL(file, (int) appContextManager.getVersionCode(), 5242880L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.uti.sto9", "gdis3lruca", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("discCache init error, filePath = ");
                sb2.append(file.getPath());
                ALog.i("Story2DiskCache", StringBuilderCache.release(sb2));
            }
        }
        LIZIZ = c1294300jg1LJIIL;
        LIZJ = new LinkedHashMap();
    }
}
