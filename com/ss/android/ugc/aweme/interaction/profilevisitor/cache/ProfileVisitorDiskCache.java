package com.ss.android.ugc.aweme.interaction.profilevisitor.cache;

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
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorFirstListResponse;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ProfileVisitorDiskCache {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(961));
    public static final C1294300jg1 LIZIZ;

    public static ReentrantReadWriteLock LIZJ() {
        return (ReentrantReadWriteLock) LIZ.getValue();
    }

    public static String LIZLLL() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        return curUserId;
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
            ALog.i("ProfileVisitorCache", "try getDiskCacheDir(), but cachePath is empty");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(path);
            sb.append(File.separator);
            sb.append(Md5Utils.hexDigest("profile_visitor_cache"));
            File file = new File(StringBuilderCache.release(sb));
            try {
                c1294300jg1LJIIL = C1294300jg1.LJIIL(file, (int) appContextManager.getVersionCode(), 5242880L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.pro26.ca.pro34", "gdis3lruca", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("discCache init error, filePath = ");
                sb2.append(file.getPath());
                ALog.i("ProfileVisitorCache", StringBuilderCache.release(sb2));
            }
        }
        LIZIZ = c1294300jg1LJIIL;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00b6: MOVE (r9 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:393398), block:B:32:0x00b6 */
    public static ProfileVisitorFirstListResponse LIZIZ() {
        ObjectInputStream objectInputStream;
        Closeable closeable;
        ProfileVisitorFirstListResponse profileVisitorFirstListResponse;
        InputStream inputStream;
        C1294300jg1 c1294300jg1 = LIZIZ;
        Closeable closeable2 = null;
        if (c1294300jg1 == null) {
            return null;
        }
        String strLIZ = LIZ(true);
        try {
            try {
                LIZJ().readLock().lock();
                C1294230jfu c1294230jfuLJI = c1294300jg1.LJI(strLIZ);
                if (c1294230jfuLJI != null && (inputStream = c1294230jfuLJI.a[0]) != null) {
                    objectInputStream = new ObjectInputStream(inputStream);
                    try {
                        Object object = objectInputStream.readObject();
                        if (object instanceof ProfileVisitorFirstListResponse) {
                            profileVisitorFirstListResponse = (ProfileVisitorFirstListResponse) object;
                        } else {
                            profileVisitorFirstListResponse = null;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.pro26.ca.pro34", "gfures11fdis3", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getFullRespFromDisk error, uid = ");
                        sb.append(LIZLLL());
                        sb.append(", e = ");
                        sb.append(e.getMessage());
                        ALog.i("ProfileVisitorCache", StringBuilderCache.release(sb));
                        IOUtils.close(objectInputStream);
                        LIZJ().readLock().unlock();
                        return null;
                    }
                } else {
                    profileVisitorFirstListResponse = null;
                    objectInputStream = null;
                }
                IOUtils.close(objectInputStream);
                LIZJ().readLock().unlock();
                if (profileVisitorFirstListResponse != null) {
                    long j = 60;
                    if (System.currentTimeMillis() > profileVisitorFirstListResponse.getCacheTime() + (((Number) ProfileVisitorDiskCacheExpireSetting.LIZ.getValue()).intValue() * 24 * j * j * 1000)) {
                        return null;
                    }
                    return profileVisitorFirstListResponse;
                }
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                IOUtils.close(closeable2);
                LIZJ().readLock().unlock();
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            objectInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            IOUtils.close(closeable2);
            LIZJ().readLock().unlock();
            throw th;
        }
        return null;
    }

    public static String LIZ(boolean z) {
        String strRelease;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_full_");
            sb.append(LIZLLL());
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_simple_");
            sb2.append(LIZLLL());
            strRelease = StringBuilderCache.release(sb2);
        }
        String strHexDigest = Md5Utils.hexDigest(strRelease);
        Intrinsics.checkNotNullExpressionValue(strHexDigest, "hexDigest(...)");
        return strHexDigest;
    }
}
