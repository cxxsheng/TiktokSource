package com.bytedance.bdp.app.miniapp.industrysdk;

import X.C471880IVr;
import X.C471890IVs;
import X.C472120IWp;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.meta.impl.pkg.AtomicFileCounter;
import com.bytedance.bdp.appbase.network.client.BdpOkClient;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.util.ChannelUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppIndustrySdkManager {
    public static final MiniAppIndustrySdkManager LIZ = new MiniAppIndustrySdkManager();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final String LIZLLL;
    public static final long LJ;
    public static final Object LJFF;
    public static final Object LJI;
    public static volatile IndustrySdkDao LJII;
    public static final Object LJIIIIZZ;
    public static final Object LJIIIZ;

    @JvmStatic
    public static final Chain<IndustrySdkDao> LJIIZILJ() {
        IndustrySdkDao industrySdkDao = LJII;
        if (industrySdkDao != null) {
            return Chain.Companion.simple(industrySdkDao);
        }
        Chain<Boolean> chainLoadSettingInPeriod = MiniAppSettingsHelper.loadSettingInPeriod(60L);
        chainLoadSettingInPeriod.runOnAsync();
        Object obj = LJIIIIZZ;
        chainLoadSettingInPeriod.lock(obj);
        Chain<N> map = chainLoadSettingInPeriod.map(AFLambdaS424S0000000_11.get$arr$(24));
        map.unlock(obj);
        return map.map(AFLambdaS424S0000000_11.get$arr$(25));
    }

    @JvmStatic
    public static final IndustrySdkDao getCurIndustrySdkDao() {
        IndustrySdkDao industrySdkDao = LJII;
        if (industrySdkDao != null) {
            return industrySdkDao;
        }
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        LJIILJJIL(application);
        synchronized (LJIIIIZZ) {
            IndustrySdkDao industrySdkDao2 = LJII;
            if (industrySdkDao2 != null) {
                return industrySdkDao2;
            }
            MiniAppSettingsHelper.getSettingTime();
            System.currentTimeMillis();
            IndustrySdkDao industrySdkDaoLJIIIZ = LJIIIZ(application);
            if (industrySdkDaoLJIIIZ == null) {
                industrySdkDaoLJIIIZ = LJII(application);
            }
            BdpPool.execute(new ALambdaS842S0100000_11(industrySdkDaoLJIIIZ, 67));
            LJII = industrySdkDaoLJIIIZ;
            return industrySdkDaoLJIIIZ;
        }
    }

    static {
        String strLIZLLL = LIZLLL("01910301");
        LIZLLL = strLIZLLL;
        LJ = AppConfigParser.LIZIZ(strLIZLLL);
        LJFF = new Object();
        LJI = new Object();
        LJIIIIZZ = new Object();
        LJIIIZ = new Object();
    }

    @JvmStatic
    public static final boolean LJIILL(String str) {
        if (str == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.startsWith$default(str, "bdp_industry_sdk", false, 2, null);
    }

    @JvmStatic
    public static final File LJIIIIZZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(LJIJJ(context), "debug");
    }

    @JvmStatic
    public static final File LJIIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(LJIJJ(context), LiveAudienceAvatarConfig.DEFAULT);
    }

    @JvmStatic
    public static final File LJIILIIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "bdp/industrysdk_tmp"), String.valueOf(Process.myPid()));
    }

    @JvmStatic
    public static final File LJIJJ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ctx), "bdp/industrysdk");
    }

    @JvmStatic
    public static final IndustrySdkDao LJII(Context context) {
        synchronized (LJFF) {
            IndustrySdkDao industrySdkDaoLJIIJJI = LJIIJJI(context);
            if (industrySdkDaoLJIIJJI != null) {
                return industrySdkDaoLJIIJJI;
            }
            IndustrySdkDao industrySdkDao = new IndustrySdkDao(context, LIZLLL, C471890IVs.LIZ);
            if (LJ(context, industrySdkDao)) {
                new AtomicFileCounter(LJIIJ(context), "latest_version_code").set(industrySdkDao.LIZJ);
            }
            return industrySdkDao;
        }
    }

    @JvmStatic
    public static final void LJIILJJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AtomicBoolean atomicBoolean = LIZJ;
        if (!atomicBoolean.compareAndSet(false, true) || !ProcessUtil.isMainProcess(context)) {
            return;
        }
        synchronized (atomicBoolean) {
            LIZ.getClass();
            LJIJI(context);
            LIZIZ(context);
            LIZJ(context);
        }
    }

    @JvmStatic
    public static final boolean LJIILLIIL(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 4) {
            return false;
        }
        try {
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                Long.parseLong((String) it.next());
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ind2.min9", "isveval", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final void LIZJ(Context ctx) {
        BdpLogger.i("MiniAppIndustrySdkManager", "clearUselessTempDirs");
        if (!(!ProcessManager.isAppXProcessExist())) {
            BdpLogger.i("MiniAppIndustrySdkManager", "clearUselessTempDirs micro process is exist.");
            return;
        }
        final String strValueOf = String.valueOf(Process.myPid());
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        File[] fileArrListFiles = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(ctx), "bdp/industrysdk_tmp").listFiles(new FileFilter() { // from class: X.0IWs
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                if (file.isDirectory() && !Intrinsics.areEqual(file.getName(), strValueOf)) {
                    return true;
                }
                return false;
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete temp dir: ");
                sb.append(file);
                BdpLogger.i("MiniAppIndustrySdkManager", StringBuilderCache.release(sb));
                IOUtils.delete(file);
            }
        }
    }

    @JvmStatic
    public static final String LIZLLL(String str) throws NumberFormatException {
        long j = Long.parseLong(str);
        if (j >= 1000000) {
            long j2 = 100;
            String[] strArr = {String.valueOf(j / 1000000), String.valueOf((j / 10000) % j2), String.valueOf((j / j2) % j2), String.valueOf(j % j2)};
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strArr[0]);
            sb.append('.');
            sb.append(strArr[1]);
            sb.append('.');
            sb.append(strArr[2]);
            sb.append('.');
            sb.append(strArr[3]);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("convertBuiltInVerToVersion builtInVersion: ");
        sb2.append(str);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    @JvmStatic
    public static final IndustrySdkDao LJIIIZ(Context context) {
        boolean z;
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            z = false;
        } else {
            z = true;
        }
        IndustrySdkDao industrySdkDao = null;
        if (!z) {
            return null;
        }
        File[] fileArrListFiles = LJIIIIZZ(context).listFiles(new FileFilter() { // from class: X.0IWu
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return file.isDirectory();
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                String version = file.getName();
                Intrinsics.checkNotNullExpressionValue(version, "version");
                if (LJIILLIIL(version)) {
                    IndustrySdkDao industrySdkDao2 = new IndustrySdkDao(context, version, C471880IVr.LIZ);
                    if (industrySdkDao == null || industrySdkDao2.LIZJ > industrySdkDao.LIZJ) {
                        industrySdkDao = industrySdkDao2;
                    }
                }
            }
        }
        return industrySdkDao;
    }

    @JvmStatic
    public static final IndustrySdkDao LJIIJJI(Context context) {
        String strLIZLLL;
        long j = new AtomicFileCounter(LJIIJ(context), "latest_version_code").get();
        if (j > 0 && j >= LJ) {
            try {
                strLIZLLL = LIZLLL(String.valueOf(j));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ind2.min9", "gnorlatveind2sd", "java/lang/Throwable", ProfileManager.VERSION);
                strLIZLLL = "";
            }
            if (LJIILLIIL(strLIZLLL)) {
                IndustrySdkDao industrySdkDao = new IndustrySdkDao(context, strLIZLLL, C471890IVs.LIZ);
                try {
                    industrySdkDao.LIZJ();
                    return industrySdkDao;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.ind2.min9", "gnorlatveind2sd", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("MiniAppIndustrySdkManager", "getNormalLatestVersionIndustrySdk initSdkConfig failed", th2);
                    IOUtils.delete(industrySdkDao.LIZ());
                    return null;
                }
            }
            return LJIIL(context);
        }
        return LJIIL(context);
    }

    @JvmStatic
    public static final IndustrySdkDao LJIIL(Context context) {
        File[] fileArrListFiles = LJIIJ(context).listFiles(new FileFilter() { // from class: X.0IWv
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return file.isDirectory();
            }
        });
        if (fileArrListFiles != null) {
            IndustrySdkDao industrySdkDao = null;
            for (File file : fileArrListFiles) {
                String version = file.getName();
                Intrinsics.checkNotNullExpressionValue(version, "version");
                if (LJIILLIIL(version)) {
                    IndustrySdkDao industrySdkDao2 = new IndustrySdkDao(context, version, C471890IVs.LIZ);
                    if (industrySdkDao == null || industrySdkDao2.LIZJ > industrySdkDao.LIZJ) {
                        try {
                            industrySdkDao2.LIZJ();
                            industrySdkDao = industrySdkDao2;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ind2.min9", "gnormaxveind2sd", "java/lang/Throwable", ProfileManager.VERSION);
                            BdpLogger.e("MiniAppIndustrySdkManager", "getNormalMaxVersionIndustrySdk initSdkConfig failed", th);
                            IOUtils.delete(industrySdkDao2.LIZ());
                        }
                    }
                }
            }
            if (industrySdkDao != null && industrySdkDao.LIZJ >= LJ) {
                return industrySdkDao;
            }
        }
        return null;
    }

    @JvmStatic
    public static final Chain LJIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LIZIZ.compareAndSet(false, true)) {
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        LJIILJJIL(context);
        return MiniAppSettingsHelper.loadSettingInPeriod(60L).join(new ALambdaS948S0100000_11(context, 91)).join(new ALambdaS948S0100000_11(context, 92)).map(AFLambdaS424S0000000_11.get$arr$(26));
    }

    @JvmStatic
    public static final void LIZIZ(Context context) {
        File[] fileArrListFiles;
        IndustrySdkDao industrySdkDao;
        if (!(!ProcessManager.isAppXProcessExist())) {
            BdpLogger.i("MiniAppIndustrySdkManager", "clearNormalIndustrySdk micro process is exist.");
            return;
        }
        BdpLogger.i("MiniAppIndustrySdkManager", "clearNormalIndustrySdk start");
        IndustrySdkDao industrySdkDaoLJIIJJI = LJIIJJI(context);
        if (industrySdkDaoLJIIJJI != null && (fileArrListFiles = LJIIJ(context).listFiles(new FileFilter() { // from class: X.0IWt
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return file.isDirectory();
            }
        })) != null) {
            for (File file : fileArrListFiles) {
                String version = file.getName();
                Intrinsics.checkNotNullExpressionValue(version, "version");
                if (!LJIILLIIL(version)) {
                    IOUtils.delete(file);
                }
                IndustrySdkDao industrySdkDao2 = new IndustrySdkDao(context, version, C471890IVs.LIZ);
                if (industrySdkDaoLJIIJJI.LIZJ != industrySdkDao2.LIZJ && ((industrySdkDao = LJII) == null || industrySdkDao.LIZJ != industrySdkDao2.LIZJ)) {
                    BdpLogger.i("MiniAppIndustrySdkManager", "clearNormalIndustrySdk delete", industrySdkDao2.LIZ().getAbsolutePath());
                    IOUtils.delete(industrySdkDao2.LIZ());
                }
            }
        }
    }

    public static void LJIJI(Context context) {
        boolean z;
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            BdpLogger.i("MiniAppIndustrySdkManager", "skip prepareDebugIndustrySdk, not debuggable");
            return;
        }
        IOUtils.delete(LJIIIIZZ(context));
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "industrysdk/bundle.zip");
        if (!file.exists()) {
            BdpLogger.i("MiniAppIndustrySdkManager", "skip pushedIndustrySdkFile, file not exist");
            return;
        }
        BdpLogger.i("MiniAppIndustrySdkManager", "found pushed base bundle file, try unzip it");
        File fileLJIILIIL = LJIILIIL(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pushed_");
        sb.append(System.nanoTime());
        sb.append(".dir");
        File file2 = new File(fileLJIILIIL, StringBuilderCache.release(sb));
        try {
            IOUtils.unZipFolder(file.getAbsolutePath(), file2.getAbsolutePath());
            File file3 = new File(file2, "__dev__");
            String builtInVersion = IOUtils.readString(new File(file3, "basebundlecheck").getAbsolutePath(), "utf-8");
            Intrinsics.checkNotNullExpressionValue(builtInVersion, "builtInVersion");
            File fileLIZ = new IndustrySdkDao(context, LIZLLL(builtInVersion), C471880IVr.LIZ).LIZ();
            fileLIZ.mkdirs();
            if (!file3.renameTo(fileLIZ)) {
                BdpLogger.e("MiniAppIndustrySdkManager", "prepareDebugIndustrySdk rename from temp dir fail, destDir:", fileLIZ.getAbsolutePath(), " tempDevDir:", file3.getAbsolutePath());
            }
            IOUtils.delete(file2);
            BdpLogger.e("MiniAppIndustrySdkManager", "prepareDebugIndustrySdk unZip success!");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ind2.min9", "pre2deind2sd", "java/lang/Throwable", ProfileManager.VERSION);
            IOUtils.delete(file2);
            BdpLogger.e("MiniAppIndustrySdkManager", "prepareDebugIndustrySdk unZip failed", th);
        }
    }

    @JvmStatic
    public static final Chain<Boolean> LJFF(Context context, Uri testUri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(testUri, "testUri");
        String queryParameter = testUri.getQueryParameter("latestSDKUrl");
        if (queryParameter == null) {
            return Chain.Companion.simple(Boolean.FALSE);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        return chainCreate.map(new ALambdaS230S1100000_11(context, queryParameter, 7));
    }

    @JvmStatic
    public static final boolean LJ(Context context, IndustrySdkDao industrySdkDao) {
        File fileLJIILIIL = LJIILIIL(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZLLL);
        sb.append('_');
        sb.append(System.nanoTime());
        sb.append(".zip");
        File file = new File(fileLJIILIIL, StringBuilderCache.release(sb));
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        IOUtils.copyAssets(context, "__industry__.zip", file.getAbsolutePath());
        if (!file.exists()) {
            BdpLogger.e("MiniAppIndustrySdkManager", "copyBuiltInSdkToNormal copy asset file failed!!");
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(file.getName());
        sb2.append(".dir");
        File file2 = new File(fileLJIILIIL, StringBuilderCache.release(sb2));
        try {
            IOUtils.unZipFolder(file.getAbsolutePath(), file2.getAbsolutePath());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            File file3 = new File(file2, "__dev__");
            File fileLIZ = industrySdkDao.LIZ();
            fileLIZ.mkdirs();
            boolean z = !file3.renameTo(fileLIZ);
            if (!z) {
                BdpLogger.e("MiniAppIndustrySdkManager", "copyBuiltInSdkToNormal rename from temp dir fail, destDir:", fileLIZ.getAbsolutePath(), " tempDevDir:", file3.getAbsolutePath());
            }
            IOUtils.delete(file2);
            return z;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ind2.min9", "copbui4insdtnor", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("MiniAppIndustrySdkManager", "copyBuiltInSdkToNormal unZip failed", th);
                return false;
            } finally {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.BufferedInputStream, java.io.Closeable, java.io.InputStream] */
    @JvmStatic
    public static final boolean LJI(File file, String str) throws IOException {
        BufferedOutputStream bufferedOutputStream;
        BdpLogger.i("MiniAppIndustrySdkManager", "downloadSdk start");
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            OkHttpClient.Builder builderNewBuilder = BdpOkClient.getInternalClient().newBuilder();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            builderNewBuilder.connectTimeout(ImSdkSlowDbOpCostLimitSettings.DEFAULT, timeUnit);
            builderNewBuilder.writeTimeout(ImSdkSlowDbOpCostLimitSettings.DEFAULT, timeUnit);
            builderNewBuilder.readTimeout(ImSdkSlowDbOpCostLimitSettings.DEFAULT, timeUnit);
            OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
            Request.Builder builder = new Request.Builder();
            builder.url(str);
            Response responseExecute = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build.newCall(builder.build()).execute();
            if (!responseExecute.isSuccessful()) {
                BdpLogger.e("MiniAppIndustrySdkManager", "downloadSdk zip file failed net code:", Integer.valueOf(responseExecute.code()), " msg:", Integer.valueOf(responseExecute.code()));
                IOUtils.close((Closeable) null);
                IOUtils.close((Closeable) null);
                return false;
            }
            ResponseBody responseBodyBody = responseExecute.body();
            if (responseBodyBody == null) {
                IOUtils.close((Closeable) null);
                IOUtils.close((Closeable) null);
                return false;
            }
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            ?? bufferedInputStream = new BufferedInputStream(responseBodyBody.byteStream());
            try {
                BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(new FileOutputStream(file.getAbsolutePath()));
                try {
                    IOUtils.copy(bufferedInputStream, bufferedOutputStream3);
                    bufferedOutputStream3.flush();
                    IOUtils.close((Closeable) bufferedInputStream);
                    IOUtils.close(bufferedOutputStream3);
                    return true;
                } catch (Throwable th) {
                    th = th;
                    bufferedOutputStream2 = bufferedOutputStream3;
                    bufferedOutputStream = bufferedOutputStream2;
                    bufferedOutputStream2 = bufferedInputStream;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ind2.min9", "dowsd", "java/lang/Throwable", ProfileManager.VERSION);
                        BdpLogger.e("MiniAppIndustrySdkManager", "downloadSdk zip file or save failed:", th);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        return false;
                    } finally {
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.flush();
                        }
                        IOUtils.close(bufferedOutputStream2);
                        IOUtils.close(bufferedOutputStream);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream = null;
        }
    }

    @JvmStatic
    public static final IndustrySdkDao LIZ(Context context, IndustrySdkDao industrySdkDao) {
        Boolean boolValueOf;
        String lowerCase;
        String lowerCase2;
        BdpLogger.i("MiniAppIndustrySdkManager", "check update");
        JSONObject settingsNonNull = MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_INDUSTRY_SDK_CONFIG});
        C472120IWp c472120IWp = new C472120IWp(settingsNonNull);
        if (c472120IWp.LJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkUpdate failed, settings config is invalid:");
            sb.append(settingsNonNull);
            BdpLogger.e("MiniAppIndustrySdkManager", StringBuilderCache.release(sb));
            return null;
        }
        long j = industrySdkDao.LIZJ;
        long j2 = c472120IWp.LIZLLL;
        if (j != j2) {
            long j3 = LJ;
            if (j3 <= j2) {
                if (j3 == j2) {
                    String str = LIZLLL;
                    BdpLogger.i("MiniAppIndustrySdkManager", "checkUpdate used builtIn versionCode", str);
                    IndustrySdkDao industrySdkDao2 = new IndustrySdkDao(context, str, C471890IVs.LIZ);
                    LJ(context, industrySdkDao2);
                    new AtomicFileCounter(LJIIJ(context), "latest_version_code").set(industrySdkDao2.LIZJ);
                    return industrySdkDao2;
                }
                BdpLogger.i("MiniAppIndustrySdkManager", "checkUpdate download sdkInfo", c472120IWp.LIZIZ);
                BdpLogger.i("MiniAppIndustrySdkManager", "downloadNormalSdk start:", c472120IWp.LIZIZ);
                File fileLJIILIIL = LJIILIIL(context);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c472120IWp.LIZIZ);
                sb2.append('_');
                sb2.append(System.nanoTime());
                sb2.append(".zip");
                File file = new File(fileLJIILIIL, StringBuilderCache.release(sb2));
                if (!LJI(file, c472120IWp.LIZ)) {
                    BdpLogger.i("MiniAppIndustrySdkManager", "downloadNormalSdk failed");
                } else {
                    String str2 = c472120IWp.LIZJ;
                    try {
                        String strFileMd5 = IOUtils.fileMd5(file);
                        Intrinsics.checkNotNullExpressionValue(strFileMd5, "fileMd5(tmpFile)");
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                        lowerCase = str2.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        Locale locale2 = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault()");
                        lowerCase2 = strFileMd5.toLowerCase(locale2);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ind2.min9", "fiver", "java/lang/Throwable", ProfileManager.VERSION);
                        Object[] objArr = new Object[8];
                        objArr[0] = " tmpFile exist:";
                        objArr[1] = Boolean.valueOf(file.exists());
                        objArr[2] = ";tmpFile parent exist:";
                        File parentFile = file.getParentFile();
                        if (parentFile != null) {
                            boolValueOf = Boolean.valueOf(parentFile.exists());
                        } else {
                            boolValueOf = null;
                        }
                        objArr[3] = boolValueOf;
                        objArr[4] = ";length:";
                        objArr[5] = Long.valueOf(file.length());
                        objArr[6] = ";fileVerify err:";
                        objArr[7] = th;
                        BdpLogger.i("MiniAppIndustrySdkManager", objArr);
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default(lowerCase2, lowerCase, false, 2, null) && lowerCase.length() >= 7) {
                        File fileLJIILIIL2 = LJIILIIL(context);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(file.getName());
                        sb3.append(".dir");
                        File file2 = new File(fileLJIILIIL2, StringBuilderCache.release(sb3));
                        try {
                            IOUtils.unZipFolder(file.getAbsolutePath(), file2.getAbsolutePath());
                            new JSONObject(IOUtils.readString(new File(file2, "__dev__/sdk-config.json").getAbsolutePath(), "utf-8"));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                            IndustrySdkDao industrySdkDao3 = new IndustrySdkDao(context, c472120IWp.LIZIZ, C471890IVs.LIZ);
                            File file3 = new File(file2, "__dev__");
                            File fileLIZ = industrySdkDao3.LIZ();
                            fileLIZ.mkdirs();
                            boolean zRenameTo = file3.renameTo(fileLIZ);
                            if (!zRenameTo) {
                                BdpLogger.e("MiniAppIndustrySdkManager", "downloadNormalSdk rename from temp dir fail, destDir:", fileLIZ.getAbsolutePath(), " tempDevDir:", file3.getAbsolutePath());
                            }
                            IOUtils.delete(file2);
                            if (zRenameTo) {
                                new AtomicFileCounter(LJIIJ(context), "latest_version_code").set(industrySdkDao3.LIZJ);
                                return industrySdkDao3;
                            }
                        } catch (Throwable th2) {
                            try {
                                CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.ind2.min9", "downorsd", "java/lang/Throwable", ProfileManager.VERSION);
                                IOUtils.delete(file2);
                                BdpLogger.e("MiniAppIndustrySdkManager", "downloadNormalSdk unZip failed", th2);
                                return null;
                            } finally {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                            }
                        }
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("fileVerify md5 verify failed fileMd5:");
                        sb4.append(lowerCase);
                        sb4.append(" verifyMd5:");
                        sb4.append(lowerCase2);
                        BdpLogger.i("MiniAppIndustrySdkManager", StringBuilderCache.release(sb4));
                        BdpLogger.e("MiniAppIndustrySdkManager", "fileVerify md5 verify failed.");
                        return null;
                    }
                }
                return null;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("checkUpdate failed, versionInfo curLocalSdkInfo:");
        sb5.append(industrySdkDao.LIZJ);
        sb5.append(" == configVersionCode:");
        sb5.append(c472120IWp.LIZLLL);
        sb5.append(" or mBuiltInIndustrySdkVersionCode:");
        sb5.append(LJ);
        sb5.append(" > configVersionCode:");
        sb5.append(c472120IWp.LIZLLL);
        BdpLogger.e("MiniAppIndustrySdkManager", StringBuilderCache.release(sb5));
        return null;
    }
}
