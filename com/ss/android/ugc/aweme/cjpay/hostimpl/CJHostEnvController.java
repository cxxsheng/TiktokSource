package com.ss.android.ugc.aweme.cjpay.hostimpl;

import X.C1523100pd3;
import X.C2219421Bmz;
import X.C2219431Bn0;
import X.InterfaceC1301440jrX;
import X.InterfaceC789150Uqk;
import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.CJPluginLoadedResult;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginInfoData;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.api.kvstore.CJKVStoreService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.api.ICJApiService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.cjpay.hostimpl.CJHostEnvController;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CJHostEnvController implements IHostEnvController {
    public static final CJHostEnvController LIZ = new CJHostEnvController();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public static final CopyOnWriteArraySet<CJCallback<PluginState>> LJ = new CopyOnWriteArraySet<>();
    public static final ReentrantLock LJFF = new ReentrantLock();
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(382));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(381));

    public static IPluginService LJ() {
        return (IPluginService) LJI.getValue();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController
    public final boolean isCJPluginLoaded() {
        Hive.INSTANCE.getClass();
        return Hive.LIZJ("com.ss.android.ugc.aweme.cjplugin");
    }

    static {
        CJServiceManager.INSTANCE.setLogger(new CJServiceManager.DILogger() { // from class: X.0Uhu
            @Override // com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager.DILogger
            public final void i(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                try {
                    ALog.i(tag, msg);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.hos1.CJHostEnvController$1", "i", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController
    public final PluginInfoData getPluginInfo() {
        String strOptString;
        long jOptLong;
        try {
            JSONObject jSONObject = (JSONObject) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.caijing.sdk.infra.CJSdkInfo").getMethod("getInfo", new Class[0]), null, new Object[0]);
            PluginInfoData pluginInfoData = new PluginInfoData();
            if (jSONObject == null || (strOptString = jSONObject.optString("cjpay_sdk_ver")) == null) {
                strOptString = "";
            }
            pluginInfoData.setPluginSdkVer(strOptString);
            if (jSONObject == null) {
                jOptLong = 0;
            } else {
                jOptLong = jSONObject.optLong("cjpay_build_ts");
            }
            pluginInfoData.setPluginBuildTimestamp(jOptLong);
            pluginInfoData.setPluginVerCodeHost(LJ().getInstalledVersion("com.ss.android.ugc.aweme.cjplugin"));
            return pluginInfoData;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.cjh", "gplui", "java/lang/Throwable", ProfileManager.VERSION);
            CJHelper.LIZJ().e("CJHostEnvController", "getPluginInfo fail: " + th + ", " + Log.getStackTraceString(th));
            return null;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController
    public final boolean isCJPluginReady() {
        try {
            PluginInfoData pluginInfo = getPluginInfo();
            if (pluginInfo != null && pluginInfo.getPluginSdkVer().length() > 0) {
                return true;
            }
            boolean zCheckInitialized = LJ().checkInitialized(true);
            boolean zCheckPluginLoaded = LJ().checkPluginLoaded("com.ss.android.ugc.aweme.cjplugin");
            ALogService aLogServiceLIZJ = CJHelper.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check isCJPluginReady: miraInited:");
            sb.append(zCheckInitialized);
            sb.append(", cjPluginLoaded:");
            sb.append(zCheckPluginLoaded);
            sb.append(", pluginVer:");
            sb.append(LJ().getInstalledVersion("com.ss.android.ugc.aweme.cjplugin"));
            aLogServiceLIZJ.i("CJHostEnvController", StringBuilderCache.release(sb));
            if (!zCheckInitialized || !zCheckPluginLoaded) {
                return false;
            }
            if (getPluginInfo() == null) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.cjh", "iscjplurea2", "java/lang/Throwable", ProfileManager.VERSION);
            ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("check isCJPluginReady fail: ");
            sb2.append(Log.getStackTraceString(th));
            aLogServiceLIZJ2.e("CJHostEnvController", StringBuilderCache.release(sb2));
            return false;
        }
    }

    public static String LJI() {
        String strRelease = "";
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(CJHelper.LIZIZ().getHostApplication()).getAbsolutePath());
            sb.append("/plugins/com.ss.android.ugc.aweme.cjplugin/");
            File[] fileArrListFiles = new File(StringBuilderCache.release(sb)).listFiles();
            if (fileArrListFiles == null) {
                return "";
            }
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    File[] fileArrListFiles2 = file.listFiles();
                    if (fileArrListFiles2 != null) {
                        for (File file2 : fileArrListFiles2) {
                            File[] fileArrListFiles3 = file2.listFiles();
                            if (fileArrListFiles3 != null) {
                                for (File file3 : fileArrListFiles3) {
                                    if (file3.isFile()) {
                                        String name = file3.getName();
                                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                        if (StringsKt__StringsJVMKt.endsWith$default(name, ".apk", false, 2, null)) {
                                            Intrinsics.checkNotNull(file3);
                                            String strLIZ = Md5Utils.LIZ(FilesKt__FileReadWriteKt.readBytes(file3));
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(strRelease);
                                            sb2.append("@md5:");
                                            sb2.append(strLIZ);
                                            sb2.append('@');
                                            sb2.append(file.getName());
                                            sb2.append('@');
                                            sb2.append(file3.getName());
                                            sb2.append("@fileSize:");
                                            sb2.append(file3.length());
                                            strRelease = StringBuilderCache.release(sb2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("versionDir not Directory: ");
                    sb3.append(file);
                    aLogServiceLIZJ.e("CJHostEnvController", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append("error:");
                    sb4.append(file);
                    sb4.append(" not dir,");
                    strRelease = StringBuilderCache.release(sb4);
                }
            }
            return strRelease;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.cjh", "trgplufii", "java/lang/Throwable", ProfileManager.VERSION);
            ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("tryGetPluginFileInfo fail: ");
            sb5.append(th);
            aLogServiceLIZJ2.e("CJHostEnvController", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease);
            sb6.append("error:");
            sb6.append(th);
            sb6.append(',');
            return StringBuilderCache.release(sb6);
        }
    }

    public static void LIZ(final String str) {
        if (!CJHelper.LIZIZ().isLocalTestChannel() && !LIZLLL.getAndSet(true)) {
            ThreadUtils.LIZJ(6000L, new Runnable() { // from class: X.11Ka
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String string;
                    CJHostEnvController cJHostEnvController = CJHostEnvController.LIZ;
                    String strRelease = "";
                    String string2 = null;
                    if (!cJHostEnvController.isCJPluginReady()) {
                        if (C1523100pd3.LIZ().LJIIIZ() == 1) {
                            CJHelper.LIZJ().i("CJHostEnvController", "start uninstall CJPlugin...");
                            if (StringsKt__StringsKt.contains$default((CharSequence) C1523100pd3.LIZ().LIZLLL(), (CharSequence) "try_fix_plugin", false, 2, (Object) null)) {
                                try {
                                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(CJHelper.LIZIZ().getHostApplication());
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("");
                                    sb.append("fDir:");
                                    sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath());
                                    sb.append(",exists:");
                                    sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists());
                                    sb.append(',');
                                    String strRelease2 = StringBuilderCache.release(sb);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath());
                                    sb2.append("/plugins/");
                                    String strRelease3 = StringBuilderCache.release(sb2);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(strRelease2);
                                    sb3.append("pluginDir:");
                                    sb3.append(strRelease3);
                                    sb3.append(",exists:");
                                    sb3.append(new File(strRelease3).exists());
                                    sb3.append(",isDir:");
                                    sb3.append(new File(strRelease3).isDirectory());
                                    strRelease = StringBuilderCache.release(sb3);
                                    if (new File(strRelease3).exists() && !new File(strRelease3).isDirectory()) {
                                        try {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strRelease3));
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.hos1.cjh", "trfix", "java/lang/Exception", ProfileManager.VERSION);
                                            ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("delete main plugin dir fail:");
                                            sb4.append(e);
                                            sb4.append(',');
                                            sb4.append(Log.getStackTraceString(e));
                                            sb4.append(',');
                                            aLogServiceLIZJ.e("CJHostEnvController", StringBuilderCache.release(sb4));
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append(strRelease);
                                            sb5.append("delete plugin dir fail:");
                                            sb5.append(e);
                                            sb5.append(',');
                                            strRelease = StringBuilderCache.release(sb5);
                                        }
                                    }
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath());
                                    sb6.append("/plugins/com.ss.android.ugc.aweme.cjplugin/");
                                    String strRelease4 = StringBuilderCache.release(sb6);
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append(strRelease);
                                    sb7.append("cjPluginDir:");
                                    sb7.append(strRelease4);
                                    sb7.append(",exists:");
                                    sb7.append(new File(strRelease4).exists());
                                    sb7.append(",isDir:");
                                    sb7.append(new File(strRelease4).isDirectory());
                                    sb7.append(',');
                                    String strRelease5 = StringBuilderCache.release(sb7);
                                    File file = new File(strRelease4);
                                    if (!file.exists()) {
                                        CJHelper.LIZJ().i("CJHostEnvController", "fCjPluginDir not exist try mkdirs");
                                        file.mkdirs();
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append(strRelease5);
                                        sb8.append("cjPluginDirMkDirsCheck,exists:");
                                        sb8.append(new File(strRelease4).exists());
                                        sb8.append(',');
                                        strRelease5 = StringBuilderCache.release(sb8);
                                    }
                                    Application hostApplication = CJHelper.LIZIZ().getHostApplication();
                                    StringBuilder sb9 = StringBuilderCache.get();
                                    sb9.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(hostApplication).getAbsolutePath());
                                    sb9.append("/cj_test/com.ss.android.ugc.aweme.cjplugin/");
                                    CJResult cJResultLIZIZ = C1778530wH2.LIZIZ(hostApplication, StringBuilderCache.release(sb9));
                                    StringBuilder sb10 = StringBuilderCache.get();
                                    sb10.append(strRelease5);
                                    sb10.append("checkDirRW1,data:");
                                    sb10.append(cJResultLIZIZ.isSuccess());
                                    sb10.append(',');
                                    sb10.append(cJResultLIZIZ.getMsg());
                                    String strRelease6 = StringBuilderCache.release(sb10);
                                    StringBuilder sb11 = StringBuilderCache.get();
                                    sb11.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(hostApplication).getAbsolutePath());
                                    sb11.append("/cj_test/com_aweme_cjplugin/");
                                    CJResult cJResultLIZIZ2 = C1778530wH2.LIZIZ(hostApplication, StringBuilderCache.release(sb11));
                                    StringBuilder sb12 = StringBuilderCache.get();
                                    sb12.append(strRelease6);
                                    sb12.append("checkDirRW2,data:");
                                    sb12.append(cJResultLIZIZ2.isSuccess());
                                    sb12.append(',');
                                    sb12.append(cJResultLIZIZ2.getMsg());
                                    String strRelease7 = StringBuilderCache.release(sb12);
                                    StringBuilder sb13 = StringBuilderCache.get();
                                    sb13.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(hostApplication).getAbsolutePath());
                                    sb13.append("/plugins/com.ss.android.ugc.aweme.cjplugin/");
                                    String strRelease8 = StringBuilderCache.release(sb13);
                                    if (C1778530wH2.LIZIZ(hostApplication, strRelease8).isSuccess()) {
                                        StringBuilder sb14 = StringBuilderCache.get();
                                        sb14.append(strRelease7);
                                        sb14.append("checkDirPlugin success");
                                        strRelease = StringBuilderCache.release(sb14);
                                    } else {
                                        StringBuilder sb15 = StringBuilderCache.get();
                                        sb15.append(strRelease7);
                                        sb15.append("checkDirRWPlugin,data:");
                                        sb15.append(cJResultLIZIZ2.isSuccess());
                                        sb15.append(',');
                                        sb15.append(cJResultLIZIZ2.getMsg());
                                        String strRelease9 = StringBuilderCache.release(sb15);
                                        CJResult cJResultLIZ = C1778530wH2.LIZ(strRelease8);
                                        StringBuilder sb16 = StringBuilderCache.get();
                                        sb16.append(strRelease9);
                                        sb16.append("PluginDirChangePerm,data:");
                                        sb16.append(cJResultLIZ.isSuccess());
                                        sb16.append(',');
                                        sb16.append(cJResultLIZ.getMsg());
                                        String strRelease10 = StringBuilderCache.release(sb16);
                                        CJResult cJResultLIZIZ3 = C1778530wH2.LIZIZ(hostApplication, strRelease8);
                                        StringBuilder sb17 = StringBuilderCache.get();
                                        sb17.append(strRelease10);
                                        sb17.append("checkDirRWPlAgain,data:");
                                        sb17.append(cJResultLIZIZ3.isSuccess());
                                        sb17.append(',');
                                        sb17.append(cJResultLIZIZ3.getMsg());
                                        strRelease = StringBuilderCache.release(sb17);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.cjh", "trfix", "java/lang/Throwable", ProfileManager.VERSION);
                                    StringBuilder sb18 = StringBuilderCache.get();
                                    sb18.append(strRelease);
                                    sb18.append("fixLogExecute fail:");
                                    sb18.append(th);
                                    sb18.append(',');
                                    strRelease = StringBuilderCache.release(sb18);
                                    CJHelper.LIZJ().i("CJHostEnvController", Log.getStackTraceString(th));
                                }
                                ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                                StringBuilder sb19 = StringBuilderCache.get();
                                sb19.append("fixLog:");
                                sb19.append(strRelease);
                                aLogServiceLIZJ2.w("CJHostEnvController", StringBuilderCache.release(sb19));
                            }
                            CJHostEnvController cJHostEnvController2 = CJHostEnvController.LIZ;
                            CJHostEnvController.LJ().uninstallPlugin("com.ss.android.ugc.aweme.cjplugin", false);
                            CJHostEnvController.LJFF(str, "plugin_fail", strRelease);
                            if (C1523100pd3.LIZ().LJIIJ() == 1 && Intrinsics.areEqual(str, "sdk_invoke")) {
                                SharedPreferences sharedPreference = ((CJKVStoreService) CJHelper.LIZLLL.getValue()).getSharedPreference("cj_env_controller", 0);
                                if (System.currentTimeMillis() - sharedPreference.getLong("latest_cjplugin_crash_ts", 0L) > 86400000) {
                                    sharedPreference.edit().putLong("latest_cjplugin_crash_ts", System.currentTimeMillis()).apply();
                                    ThreadUtils.LIZJ(PageSessionHandleDelay.DEFAULT, new Runnable() { // from class: X.11Jo
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z;
                                            CJHostEnvController cJHostEnvController3 = CJHostEnvController.LIZ;
                                            String strLJI = CJHostEnvController.LJI();
                                            StringBuilder sb20 = StringBuilderCache.get();
                                            sb20.append("CJPlugin ensure fail,fileInfo empty ");
                                            if (strLJI.length() == 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            sb20.append(z);
                                            throw new Error(StringBuilderCache.release(sb20));
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (C1523100pd3.LIZ().LJIIJJI() == 1) {
                        String strValueOf = String.valueOf(CJHelper.LIZIZ().getHostUpdateVersionCode());
                        if (strValueOf.length() > 4) {
                            String strSubstring = strValueOf.substring(0, 3);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            PluginInfoData pluginInfo = cJHostEnvController.getPluginInfo();
                            if (pluginInfo == null || (string = Long.valueOf(pluginInfo.getPluginVerCodeHost()).toString()) == null) {
                                string = "";
                            }
                            ALogService aLogServiceLIZJ3 = CJHelper.LIZJ();
                            StringBuilder sb20 = StringBuilderCache.get();
                            sb20.append("财经插件版本检测..");
                            sb20.append(strValueOf);
                            sb20.append(',');
                            sb20.append(string);
                            aLogServiceLIZJ3.i("CJHostEnvController", StringBuilderCache.release(sb20));
                            if (!StringsKt__StringsJVMKt.startsWith$default(string, GeckoXAdapter.DEFAULT_BUCKET_ID, false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(string, strSubstring, false, 2, null)) {
                                ALogService aLogServiceLIZJ4 = CJHelper.LIZJ();
                                StringBuilder sb21 = StringBuilderCache.get();
                                sb21.append("检测到财经插件版本与宿主不匹配...");
                                sb21.append(strValueOf);
                                sb21.append(',');
                                sb21.append(string);
                                aLogServiceLIZJ4.w("CJHostEnvController", StringBuilderCache.release(sb21));
                                CJHelper.LIZJ().i("CJHostEnvController", "start uninstall CJPlugin...");
                                CJHostEnvController.LJ().uninstallPlugin("com.ss.android.ugc.aweme.cjplugin", false);
                                CJHostEnvController.LJFF(str, "version_not_match", "");
                                return;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(C1523100pd3.LIZ().LIZ())) {
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) C1523100pd3.LIZ().LIZ(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                        PluginInfoData pluginInfo2 = cJHostEnvController.getPluginInfo();
                        if (pluginInfo2 != null) {
                            string2 = Long.valueOf(pluginInfo2.getPluginVerCodeHost()).toString();
                        }
                        if (!TextUtils.isEmpty(string2)) {
                            String str2 = str;
                            Iterator it = listSplit$default.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(it.next(), string2)) {
                                    ALogService aLogServiceLIZJ5 = CJHelper.LIZJ();
                                    StringBuilder sb22 = StringBuilderCache.get();
                                    sb22.append("检测到当前为黑名单插件,将进行主动卸载..");
                                    sb22.append(string2);
                                    aLogServiceLIZJ5.w("CJHostEnvController", StringBuilderCache.release(sb22));
                                    CJHelper.LIZJ().i("CJHostEnvController", "start uninstall CJPlugin...");
                                    CJHostEnvController cJHostEnvController3 = CJHostEnvController.LIZ;
                                    CJHostEnvController.LJ().uninstallPlugin("com.ss.android.ugc.aweme.cjplugin", false);
                                    CJHostEnvController.LJFF(str2, "block_version", "");
                                    return;
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    public static void LIZIZ(CJResult cJResult) {
        ReentrantLock reentrantLock = LJFF;
        reentrantLock.lock();
        try {
            CopyOnWriteArraySet<CJCallback<PluginState>> copyOnWriteArraySet = LJ;
            CJCallback[] cJCallbackArr = (CJCallback[]) copyOnWriteArraySet.toArray(new CJCallback[0]);
            copyOnWriteArraySet.clear();
            reentrantLock.unlock();
            for (CJCallback cJCallback : cJCallbackArr) {
                try {
                    cJCallback.onResult(cJResult);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.hos1.cjh", "dis2plustares", "java/lang/Exception", ProfileManager.VERSION);
                    Lazy lazy = CJHelper.LIZ;
                    CJHelper.LIZJ().e("CJHostEnvController", "cjplugin execute callback fail: " + e);
                }
            }
        } catch (Throwable th) {
            LJFF.unlock();
            throw th;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController
    public final void ensureCJPluginEnvReady(String triggerFrom, CJCallback<PluginState> callback) {
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CJServiceManager cJServiceManager = CJServiceManager.INSTANCE;
        boolean z = true;
        if (C1523100pd3.LIZ().LJIIIIZZ() != 1) {
            z = false;
        }
        cJServiceManager.setNewDIMode(z);
        LIZLLL(triggerFrom, callback, "");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController
    public final void loadCJPlugin(final String triggerFrom, final CJCallback<CJPluginLoadedResult> callback) {
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Hive hive = Hive.INSTANCE;
        hive.getClass();
        if (!Hive.LIZJ("com.ss.android.ugc.aweme.cjplugin")) {
            PluginLoadTask plugin = hive.getPlugin("com.ss.android.ugc.aweme.cjplugin");
            plugin.LIZ();
            plugin.addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.11Ke
                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
                public final void onSuccess(String str) {
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("安装财经插件成功, triggerFrom: ");
                    sb.append(triggerFrom);
                    aLogServiceLIZJ.i("CJHostEnvController", StringBuilderCache.release(sb));
                    callback.onResult(new CJResult<>(1, "load cj_plugin success", CJPluginLoadedResult.SUCCESS));
                }
            }).addOnFail(new PluginLoadFailCallback() { // from class: X.11Kg
                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                    PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
                }

                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                public final void onFail(String str, int i) {
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("安装财经插件失败, triggerFrom: ");
                    sb.append(triggerFrom);
                    aLogServiceLIZJ.i("CJHostEnvController", StringBuilderCache.release(sb));
                    CJCallback<CJPluginLoadedResult> cJCallback = callback;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("load cj_plugin fail ");
                    sb2.append(i);
                    cJCallback.onResult(new CJResult<>(-1, StringBuilderCache.release(sb2), CJPluginLoadedResult.FAIL));
                }
            }).requireByUser(triggerFrom);
        } else {
            ALogService aLogServiceLIZJ = CJHelper.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("财经插件已经可用，无需加载, triggerFrom: ");
            sb.append(triggerFrom);
            aLogServiceLIZJ.i("CJHostEnvController", StringBuilderCache.release(sb));
            callback.onResult(new CJResult<>(1, "load cj_plugin success", CJPluginLoadedResult.SUCCESS));
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController
    public final void prepareCJPlugin(final String triggerFrom, final CJCallback<CJPluginLoadedResult> callback) {
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Hive hive = Hive.INSTANCE;
        hive.getClass();
        if (!Hive.LIZJ("com.ss.android.ugc.aweme.cjplugin")) {
            PluginLoadTask plugin = hive.getPlugin("com.ss.android.ugc.aweme.cjplugin");
            plugin.LIZ();
            plugin.addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.11Kf
                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
                public final void onSuccess(String str) {
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("安装财经插件成功, triggerFrom: ");
                    sb.append(triggerFrom);
                    aLogServiceLIZJ.i("CJHostEnvController", StringBuilderCache.release(sb));
                    callback.onResult(new CJResult<>(1, "load cj_plugin success", CJPluginLoadedResult.SUCCESS));
                }
            }).addOnFail(new PluginLoadFailCallback() { // from class: X.11Kh
                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                    PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
                }

                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                public final void onFail(String str, int i) {
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("安装财经插件失败, triggerFrom: ");
                    sb.append(triggerFrom);
                    aLogServiceLIZJ.i("CJHostEnvController", StringBuilderCache.release(sb));
                    CJCallback<CJPluginLoadedResult> cJCallback = callback;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("load cj_plugin fail ");
                    sb2.append(i);
                    cJCallback.onResult(new CJResult<>(-1, StringBuilderCache.release(sb2), CJPluginLoadedResult.FAIL));
                }
            }).justPrepare(triggerFrom);
        } else {
            ALogService aLogServiceLIZJ = CJHelper.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("财经插件已经可用，无需加载, triggerFrom: ");
            sb.append(triggerFrom);
            aLogServiceLIZJ.i("CJHostEnvController", StringBuilderCache.release(sb));
            callback.onResult(new CJResult<>(1, "load cj_plugin success", CJPluginLoadedResult.SUCCESS));
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController
    public final boolean updateCJPluginResource(Activity activty, boolean z, AssetManager assetsManager) {
        Intrinsics.checkNotNullParameter(activty, "activty");
        Intrinsics.checkNotNullParameter(assetsManager, "assetsManager");
        return OldPluginService.createIPluginServicebyMonsterPlugin(false).updatePluginResource(activty, z, assetsManager);
    }

    public final void LIZLLL(final String triggerFrom, CJCallback<PluginState> callback, final String str) {
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        LJ.add(callback);
        if (LIZIZ.getAndSet(true)) {
            return;
        }
        CJHelper.LIZJ().i("CJHostEnvController", "start ensureCJPluginEnvReady");
        if (!LJ().checkInitialized(true)) {
            CJHelper.LIZJ().i("CJHostEnvController", "ensureCJPluginEnvReady, pluginService.checkInitialized false");
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.11JT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CJHelper.LIZJ().i("CJHostEnvController", "start ensureCJPluginEnvReady in main thread.");
                    CJHostEnvController.LIZ.LIZJ(jElapsedRealtime, triggerFrom, str, true);
                }
            });
        } else {
            CJHelper.LIZJ().i("CJHostEnvController", "ensureCJPluginEnvReady, pluginService.checkInitialized true");
            LIZJ(jElapsedRealtime, triggerFrom, str, false);
        }
    }

    public static void LJFF(String str, String str2, String str3) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis() - ((CJKVStoreService) CJHelper.LIZLLL.getValue()).getSharedPreference("cj_env_controller", 0).getLong("latest_cjplugin_fail_ts", 0L);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("process_name", ToolUtils.getCurProcessName(CJHelper.LIZIZ().getHostApplication()));
        jSONObject.put("is_installed", LJ().checkPluginInstalled("com.ss.android.ugc.aweme.cjplugin"));
        jSONObject.put("installed_version", LJ().getInstalledVersion("com.ss.android.ugc.aweme.cjplugin"));
        jSONObject.put("host_update_version_code", CJHelper.LIZIZ().getHostUpdateVersionCode());
        jSONObject.put("host_version_code", CJHelper.LIZIZ().getHostVersionCode());
        jSONObject.put("trigger_from", str);
        jSONObject.put("params_for_special", "tppp");
        jSONObject.put("file_info", LJI());
        jSONObject.put("try_fix_log", str3);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, str2);
        jSONObject.put("aid", CJHelper.LIZIZ().getHostAid());
        jSONObject.put("cj_fail_interval", jCurrentTimeMillis);
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportUnInstallPlugin ");
        sb.append(jSONObject);
        aLogServiceLIZJ.i("CJHostEnvController", StringBuilderCache.release(sb));
        CJHelper.LIZ().onEventV3("wallet_rd_cjplugin_uninstall", jSONObject);
    }

    public final void LIZJ(final long j, final String str, String str2, boolean z) {
        boolean z2;
        CJHelper.LIZJ().i("CJHostEnvController", "execute ensureCJPluginEnvReady..");
        if (isCJPluginReady()) {
            CJHelper.LIZJ().i("CJHostEnvController", "ensureCJPluginEnvReady,isCJPluginReady true");
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ((ICJApiService) LJII.getValue()).initCJSDK("CJHostEnvController");
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            try {
                LIZIZ(new CJResult(0, "", new PluginState(true)));
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                if (!z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                LJII(z2, "success", "", jElapsedRealtime - j, 0L, jElapsedRealtime2 - jElapsedRealtime, jElapsedRealtime3 - jElapsedRealtime2, SystemClock.elapsedRealtime() - j, str, str2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.cjh", "doenscjpluenvrea2", "java/lang/Throwable", ProfileManager.VERSION);
                long jElapsedRealtime4 = SystemClock.elapsedRealtime() - j;
                getClass();
                LJII(true, "fail", th.toString(), 0L, 0L, jElapsedRealtime2 - j, 0L, jElapsedRealtime4, str, null);
                LIZIZ(new CJResult(-1, th.toString(), new PluginState(true)));
            }
            LIZ(str);
            LIZIZ.set(false);
            return;
        }
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enablePluginErrorFallback: ");
        sb.append(C1523100pd3.LIZ().LJIIIZ());
        aLogServiceLIZJ.i("CJHostEnvController", StringBuilderCache.release(sb));
        final long jElapsedRealtime5 = SystemClock.elapsedRealtime();
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZIZ = "com.ss.android.ugc.aweme.cjplugin";
        c2219431Bn0.LIZ = CJHelper.LIZIZ().getHostApplication();
        c2219431Bn0.LIZLLL = false;
        c2219431Bn0.LIZJ = false;
        c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.11Kc
            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailed(String str3, boolean z3, int i) {
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailedInMainThread(String str3, boolean z3, int i) {
                C789140Uqj.LIZ(this, str3, z3, i);
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onSuccessInMainThread(String str3, boolean z3) {
                C789140Uqj.LIZIZ(this, str3, z3);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str3, boolean z3) {
                ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load cj plugin fail... ");
                sb2.append(str3);
                sb2.append(',');
                sb2.append(z3);
                sb2.append(" process: ");
                sb2.append(ToolUtils.getCurProcessName(CJHelper.LIZIZ().getHostApplication()));
                aLogServiceLIZJ2.i("CJHostEnvController", StringBuilderCache.release(sb2));
                CJHostEnvController.LIZIZ.set(false);
                CJHostEnvController cJHostEnvController = CJHostEnvController.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("load cj plugin fail... ");
                sb3.append(str3);
                sb3.append(',');
                sb3.append(z3);
                sb3.append(",process: ");
                sb3.append(ToolUtils.getCurProcessName(CJHelper.LIZIZ().getHostApplication()));
                CJHostEnvController.LIZIZ(new CJResult(-1, StringBuilderCache.release(sb3), null));
                long j2 = jElapsedRealtime5 - j;
                long jElapsedRealtime6 = SystemClock.elapsedRealtime() - j;
                String str4 = str;
                cJHostEnvController.getClass();
                CJHostEnvController.LJII(false, "fail", "load fail", j2, 0L, 0L, 0L, jElapsedRealtime6, str4, null);
                CJHostEnvController.LIZ(str);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccess(String str3, boolean z3) {
                CJHostEnvController.LIZIZ.set(false);
                long jElapsedRealtime6 = SystemClock.elapsedRealtime();
                CJHostEnvController cJHostEnvController = CJHostEnvController.LIZ;
                ((ICJApiService) CJHostEnvController.LJII.getValue()).initCJSDK("CJHostEnvController");
                ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load cj plugin success... ");
                sb2.append(str3);
                sb2.append(',');
                sb2.append(z3);
                sb2.append(", process: ");
                sb2.append(ToolUtils.getCurProcessName(CJHelper.LIZIZ().getHostApplication()));
                aLogServiceLIZJ2.i("CJHostEnvController", StringBuilderCache.release(sb2));
                long jElapsedRealtime7 = SystemClock.elapsedRealtime();
                CJHostEnvController.LIZIZ(new CJResult(0, "", new PluginState(false)));
                long jElapsedRealtime8 = SystemClock.elapsedRealtime();
                long j2 = jElapsedRealtime5;
                long jElapsedRealtime9 = SystemClock.elapsedRealtime() - j;
                String str4 = str;
                cJHostEnvController.getClass();
                CJHostEnvController.LJII(false, "success", "", j2 - j, jElapsedRealtime6 - j2, jElapsedRealtime7 - jElapsedRealtime6, jElapsedRealtime8 - jElapsedRealtime7, jElapsedRealtime9, str4, null);
                CJHostEnvController.LIZ(str);
            }
        };
        c2219431Bn0.LJIIIZ = new InterfaceC1301440jrX() { // from class: X.11Kj
            @Override // X.InterfaceC1301440jrX
            public final void onDownloadProgressUpdate(int i) {
            }
        };
        C2219421Bmz c2219421Bmz = new C2219421Bmz(c2219431Bn0);
        CJHelper.LIZJ().i("CJHostEnvController", "start load cj plugin...");
        LJ().install(c2219421Bmz);
    }

    public static void LJII(final boolean z, final String str, final String str2, final long j, final long j2, final long j3, final long j4, final long j5, final String str3, final String str4) {
        if (LIZJ.getAndSet(true)) {
            return;
        }
        if (!ToolUtils.isMainProcess(CJHelper.LIZIZ().getHostApplication())) {
            CJHelper.LIZJ().i("CJHostEnvController", "not main process, do not report cjplugin info.");
        } else {
            ThreadUtils.LIZJ(PageSessionHandleDelay.DEFAULT, new Runnable() { // from class: X.11Kb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    long pluginVerCodeHost;
                    long jCurrentTimeMillis;
                    String strLJI;
                    Object pluginSdkVer;
                    PluginInfoData pluginInfo = CJHostEnvController.LIZ.getPluginInfo();
                    if (pluginInfo != null) {
                        pluginVerCodeHost = pluginInfo.getPluginVerCodeHost();
                    } else {
                        pluginVerCodeHost = -1;
                    }
                    String str5 = "";
                    if (pluginVerCodeHost == -1) {
                        strLJI = CJHostEnvController.LJI();
                        SharedPreferences sharedPreference = ((CJKVStoreService) CJHelper.LIZLLL.getValue()).getSharedPreference("cj_env_controller", 0);
                        jCurrentTimeMillis = System.currentTimeMillis() - sharedPreference.getLong("latest_cjplugin_fail_ts", 0L);
                        sharedPreference.edit().putLong("latest_cjplugin_fail_ts", System.currentTimeMillis()).apply();
                    } else {
                        jCurrentTimeMillis = 9999999999L;
                        strLJI = "";
                    }
                    JSONObject jSONObject = new JSONObject();
                    boolean z2 = z;
                    String str6 = str;
                    String str7 = str2;
                    long j6 = j;
                    long j7 = j2;
                    long j8 = j3;
                    long j9 = j4;
                    long j10 = j5;
                    String str8 = str3;
                    String str9 = str4;
                    jSONObject.put("is_ready_before_usage", z2 ? 1 : 0);
                    jSONObject.put("status", str6);
                    jSONObject.put("err_msg", str7);
                    jSONObject.put("prepare_load_duration", j6);
                    jSONObject.put("load_duration", j7);
                    jSONObject.put("init_sdk_duration", j8);
                    jSONObject.put("callback_execute_duration", j9);
                    jSONObject.put("total_load_duration", j10);
                    jSONObject.put("cj_fail_interval", jCurrentTimeMillis);
                    jSONObject.put("cj_file_info", strLJI);
                    jSONObject.put("process_name", ToolUtils.getCurProcessName(CJHelper.LIZIZ().getHostApplication()));
                    if (pluginInfo == null || (pluginSdkVer = pluginInfo.getPluginSdkVer()) == null) {
                        pluginSdkVer = 0;
                    }
                    jSONObject.put("cj_plugin_sdk_version", pluginSdkVer);
                    jSONObject.put("cj_plugin_host_version_code", pluginVerCodeHost);
                    jSONObject.put("host_update_version_code", CJHelper.LIZIZ().getHostUpdateVersionCode());
                    jSONObject.put("host_version_code", CJHelper.LIZIZ().getHostVersionCode());
                    jSONObject.put("trigger_from", str8);
                    jSONObject.put("params_for_special", "tppp");
                    jSONObject.put("aid", CJHelper.LIZIZ().getHostAid());
                    if (str9 != null) {
                        str5 = str9;
                    }
                    jSONObject.put("merchant_id", str5);
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cjplugin info ");
                    sb.append(jSONObject);
                    aLogServiceLIZJ.i("CJHostEnvController", StringBuilderCache.release(sb));
                    CJHelper.LIZ().onEventV3("wallet_rd_cjplugin_status", jSONObject);
                }
            });
        }
    }
}
