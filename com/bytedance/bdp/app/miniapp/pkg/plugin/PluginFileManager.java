package com.bytedance.bdp.app.miniapp.pkg.plugin;

import X.AbstractC471790IVi;
import X.C471780IVh;
import X.C471800IVj;
import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.aweme.open.kernel.ecocore.MiniAppEcoBuildConstants;
import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.camera.sdk.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PluginFileManager {
    public static List<PluginMetaInfo> LIZLLL;
    public static final PluginFileManager LIZ = new PluginFileManager();
    public static final Regex LIZIZ = new Regex("plugid_(.*)");
    public static final Regex LIZJ = new Regex("plugver_(\\d+)-([a-z]+)");
    public static final HashMap<String, Object> LJ = new HashMap<>();

    @JvmStatic
    public static final List<PluginMetaInfo> LIZIZ() {
        String strOptString;
        List<PluginMetaInfo> list = LIZLLL;
        List<PluginMetaInfo> list2 = list;
        if (list == null) {
            synchronized (LIZ.getClass()) {
                ArrayList arrayList = new ArrayList();
                try {
                    MiniAppEcoBuildConstants.Companion.getClass();
                    JSONArray jSONArray = new JSONArray(MiniAppEcoBuildConstants.BUILT_IN_PLUGIN_INFO$delegate.getValue());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Build in plugin info: ");
                    sb.append(jSONArray);
                    BdpLogger.i("PluginFileManager", StringBuilderCache.release(sb));
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, null)) != null) {
                            jSONObjectOptJSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, new JSONArray().put(strOptString));
                            PluginMetaInfo pluginMetaInfo = new PluginMetaInfo(jSONObjectOptJSONObject, TriggerType.normal, null);
                            if (pluginMetaInfo.LIZ().length() < 7) {
                                if (BdpTrace.ENABLE) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("getAllDefPluginMetaInfo meta:");
                                    sb2.append(pluginMetaInfo.LIZIZ());
                                    sb2.append(" md5:");
                                    sb2.append(pluginMetaInfo.LIZ());
                                    sb2.append(" error!");
                                    BdpTrace.appendTrace(StringBuilderCache.release(sb2), null);
                                }
                            } else {
                                arrayList.add(pluginMetaInfo);
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.plu.plu12", "galdef5plumet1i", "java/lang/Exception", ProfileManager.VERSION);
                }
                LIZLLL = arrayList;
                list2 = arrayList;
            }
        }
        return list2;
    }

    @JvmStatic
    public static final Object LIZLLL(String str) {
        Object obj;
        HashMap<String, Object> map = LJ;
        synchronized (map) {
            obj = map.get(str);
            if (obj == null) {
                obj = new Object();
                map.put(str, obj);
            }
        }
        return obj;
    }

    @JvmStatic
    public static final boolean LJI(String str) {
        if (str == null) {
            return false;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "bdp_dynamic_plugins", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "bdp_industry_sdk", false, 2, null)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final File getPluginBaseDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "bdp/plugincache");
    }

    @JvmStatic
    public static final PluginMetaInfo LIZJ(String pluginId) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        for (PluginMetaInfo pluginMetaInfo : LIZIZ()) {
            if (Intrinsics.areEqual(pluginMetaInfo.LIZIZ(), pluginId)) {
                return pluginMetaInfo;
            }
        }
        return null;
    }

    @JvmStatic
    public static final String getPluginName(String str) {
        if (str == null || !LJI(str)) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null);
        if (listSplit$default.isEmpty()) {
            return null;
        }
        if (Intrinsics.areEqual("bdp_dynamic_plugins", listSplit$default.get(0))) {
            return (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
        }
        if (!MiniAppIndustrySdkManager.LJIILL(str)) {
            return null;
        }
        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) MiniAppIndustrySdkManager.getCurIndustrySdkDao().LJ(AppConfigParser.getPagePath(str)), new String[]{"/"}, false, 0, 6, (Object) null);
        if (!(!listSplit$default2.isEmpty())) {
            return null;
        }
        Object obj = listSplit$default2.get(0);
        AbstractC471790IVi abstractC471790IVi = C471800IVj.LIZJ;
        if (!Intrinsics.areEqual(obj, "bdp_industry_sdk")) {
            Object obj2 = listSplit$default2.get(0);
            abstractC471790IVi = C471780IVh.LIZJ;
            if (!Intrinsics.areEqual(obj2, "bdp_industry_sdk_sub")) {
                return null;
            }
        }
        if (abstractC471790IVi == null) {
            return null;
        }
        return abstractC471790IVi.LIZIZ;
    }

    @JvmStatic
    public static final Chain LIZ(PluginMetaInfo defPluginMetaInfo, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defPluginMetaInfo, "defPluginMetaInfo");
        Chain chainLIZIZ = PluginMetaLoader.LIZIZ(defPluginMetaInfo, context);
        chainLIZIZ.runOnAsync();
        chainLIZIZ.trace("createCopyDefPluginMetaAndPkg copy asset pkg to plugin dir");
        return chainLIZIZ.map(new ALambdaS948S0100000_11(context, BuildConfig.VERSION_CODE));
    }

    @JvmStatic
    public static final File LJ(Context context, String pluginId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        File pluginBaseDir = getPluginBaseDir(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("plugid_");
        sb.append(pluginId);
        return new File(pluginBaseDir, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final String LJII(PluginFileDao fileDao, String path) throws IOException {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(path, "path");
        fileDao.getClass();
        File file = new File(fileDao.LJ(), "install");
        if (!file.exists()) {
            file.mkdirs();
        }
        if (!file.exists()) {
            BdpLogger.e("important_key_log", "InstallDir mkdir fail");
            return null;
        }
        byte[] fileData = fileDao.getPkgReaderAndCached().getFileData(path);
        if (fileData == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Extract bytes is null: ");
            sb.append(path);
            BdpLogger.e("important_key_log", StringBuilderCache.release(sb));
            return null;
        }
        File file2 = new File(file, path);
        String canonicalPath = file2.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath, "extractFile.canonicalPath");
        String canonicalPath2 = file.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath2, "installDir.canonicalPath");
        if (!StringsKt__StringsJVMKt.startsWith$default(canonicalPath, canonicalPath2, false, 2, null)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#syncExtractFile invalid path=");
            sb2.append(path);
            BdpLogger.e("PluginPkgLoader", StringBuilderCache.release(sb2));
            return null;
        }
        if (file2.exists() && file2.length() == fileData.length) {
            return file2.getAbsolutePath();
        }
        try {
            if (file2.exists()) {
                IOUtils.delete(file2);
            }
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            String absolutePath = file2.getAbsolutePath();
            IOUtils.writeBytesToFile(absolutePath, fileData);
            return absolutePath;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.plu.plu12", "syextfi", "java/io/IOException", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("extractFinish:");
            sb3.append(Log.getStackTraceString(e));
            BdpLogger.e("important_key_log", StringBuilderCache.release(sb3));
            return null;
        }
    }

    @JvmStatic
    public static final File LJFF(Context context, String pluginId, long j, RequestType requestType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        File fileLJ = LJ(context, pluginId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("plugver_");
        sb.append(j);
        sb.append('-');
        sb.append(requestType);
        return new File(fileLJ, StringBuilderCache.release(sb));
    }
}
