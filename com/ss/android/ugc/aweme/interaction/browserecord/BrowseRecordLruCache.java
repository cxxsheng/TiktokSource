package com.ss.android.ugc.aweme.interaction.browserecord;

import O.O;
import X.C1294230jfu;
import X.C1294300jg1;
import android.content.Context;
import android.os.Environment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseListResponse;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BrowseRecordLruCache {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(960));
    public static final C1294300jg1 LIZIZ;

    public static ReentrantReadWriteLock LIZLLL() {
        return (ReentrantReadWriteLock) LIZ.getValue();
    }

    static {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        String path;
        boolean z;
        long j = 1024;
        long jIntValue = ((Number) BrowseRecordDiskCacheLimitSetting.LIZ.getValue()).intValue() * j * j;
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
            ALog.i("BrowseRecordLruCache", "try getDiskCacheDir(), but cachePath is empty");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(path);
            sb.append(File.separator);
            sb.append(Md5Utils.hexDigest("browse_record_cache"));
            File file = new File(StringBuilderCache.release(sb));
            try {
                c1294300jg1LJIIL = C1294300jg1.LJIIL(file, (int) appContextManager.getVersionCode(), jIntValue);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bro3.bro4", "gdis3lruca", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("discCache init error, filePath = ");
                sb2.append(file.getPath());
                ALog.i("BrowseRecordLruCache", StringBuilderCache.release(sb2));
            }
        }
        LIZIZ = c1294300jg1LJIIL;
    }

    public static long LIZ(long j) {
        TimeUnit timeUnit = TimeUnit.DAYS;
        long seconds = timeUnit.toSeconds(30L) - j;
        if (seconds <= 0) {
            seconds = timeUnit.toSeconds(365L);
        }
        return NetworkUtils.getServerTime() + seconds;
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0089: MOVE (r8 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:17170569), block:B:33:0x0089 */
    public static BrowseListResponse LIZJ(String str) throws Throwable {
        C1294300jg1 c1294300jg1;
        ObjectInputStream objectInputStream;
        Closeable closeable;
        BrowseListResponse browseListResponse;
        InputStream inputStream;
        Closeable closeable2 = null;
        if (str == null || (c1294300jg1 = LIZIZ) == null) {
            return null;
        }
        String strLIZIZ = LIZIZ(str, true);
        try {
            try {
                LIZLLL().readLock().lock();
                C1294230jfu c1294230jfuLJI = c1294300jg1.LJI(strLIZIZ);
                if (c1294230jfuLJI != null && (inputStream = c1294230jfuLJI.a[0]) != null) {
                    objectInputStream = new ObjectInputStream(inputStream);
                    try {
                        Object object = objectInputStream.readObject();
                        if (object instanceof BrowseListResponse) {
                            browseListResponse = (BrowseListResponse) object;
                        } else {
                            browseListResponse = null;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bro3.bro4", "gfures11fdis3", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.i("BrowseRecordLruCache", O.C("getFullRespFromDisk error, aid = ", str, ", e = ", e.getMessage()));
                        IOUtils.close(objectInputStream);
                        LIZLLL().readLock().unlock();
                        return null;
                    }
                } else {
                    browseListResponse = null;
                    objectInputStream = null;
                }
                IOUtils.close(objectInputStream);
                LIZLLL().readLock().unlock();
                if (browseListResponse == null || NetworkUtils.getServerTime() >= browseListResponse.getCacheExpireTimeStamp()) {
                    return null;
                }
                return browseListResponse;
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                IOUtils.close(closeable2);
                LIZLLL().readLock().unlock();
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            objectInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            IOUtils.close(closeable2);
            LIZLLL().readLock().unlock();
            throw th;
        }
    }

    public static String LIZIZ(String str, boolean z) {
        String strRelease;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_full_");
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            sb.append(curUserId);
            sb.append('_');
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_simple_");
            String curUserId2 = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
            sb2.append(curUserId2);
            sb2.append('_');
            sb2.append(str);
            strRelease = StringBuilderCache.release(sb2);
        }
        String strHexDigest = Md5Utils.hexDigest(strRelease);
        Intrinsics.checkNotNullExpressionValue(strHexDigest, "hexDigest(...)");
        return strHexDigest;
    }
}
