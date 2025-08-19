package com.bytedance.minigame.merge.app.minigame.basic.util.cache;

import X.C1802650wtw;
import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MicroGameReportDataCreator extends AbsGameReportDataCreator {
    public static final Companion Companion = new Companion();
    public final Map<String, Integer> appTypeMap = new LinkedHashMap();

    public static final class Companion {
    }

    public final Chain<Map<String, Long>> getGamePkgCacheSize() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        return chainCreate.map(new ALambdaS948S0100000_11(this, 254));
    }

    public final Chain<Map<String, Pair<Long, Long>>> getLocalUserCacheSize() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        return chainCreate.map(new ALambdaS948S0100000_11(this, 255));
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.util.cache.AbsGameReportDataCreator
    public Chain<List<JsonObject>> getReportModel() {
        return Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11(this, 256)).appendJoin(new ALambdaS948S0100000_11(this, 257)).combine(new ALambdaS948S0100000_11(this, 258));
    }

    public final boolean checkIsMicroGameByMeta(String str) {
        int techTypeFromCache = getTechTypeFromCache(str);
        if (techTypeFromCache == -1 || techTypeFromCache != 2) {
            return false;
        }
        return true;
    }

    public final long getLocalStorageCacheSize(String str) {
        return C1802650wtw.LIZIZ(str).LIZJ();
    }

    public final int getTechTypeFromCache(String str) {
        if (this.appTypeMap.containsKey(str)) {
            Integer num = this.appTypeMap.get(str);
            Intrinsics.checkNotNull(num);
            return num.intValue();
        }
        Context applicationContext = HostAppInfoUtil.getHostApplication().getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bdp/launchcache/appid_");
        sb.append(str);
        File appPkgDir = MglStorageUtils.getCtxFilesDir(applicationContext, StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(appPkgDir, "appPkgDir");
        return appendMicroGameInfoCache(str, appPkgDir);
    }

    private final int appendMicroGameInfoCache(String str, File file) {
        File[] fileArrListFiles;
        JSONObject jSONObjectOptJSONObject;
        int iOptInt = -1;
        try {
            if (file.isDirectory()) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "appDir.name");
                if (StringsKt__StringsJVMKt.startsWith$default(name, "appid_", false, 2, null) && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.isDirectory()) {
                            String name2 = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "verFile.name");
                            if (StringsKt__StringsJVMKt.startsWith$default(name2, "ver_", false, 2, null)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(file2.getAbsolutePath());
                                sb.append("/_.meta");
                                File file3 = new File(StringBuilderCache.release(sb));
                                if (file3.exists()) {
                                    byte[] bytes = IOUtils.readBytes(file3.getAbsolutePath());
                                    Intrinsics.checkNotNullExpressionValue(bytes, "readBytes(metaFile.absolutePath)");
                                    JSONObject jSONObject = new JSONObject(new String(bytes, Charsets.UTF_8));
                                    if (!jSONObject.has("value") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("value")) == null) {
                                        return -1;
                                    }
                                    iOptInt = jSONObjectOptJSONObject.optInt("type", -1);
                                    return iOptInt;
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(str);
                                sb2.append(' ');
                                sb2.append(file2.getName());
                                sb2.append(" has cache directory but doesnt contain _.meta");
                                BdpLogger.e("MicroGameReportDataCreator", StringBuilderCache.release(sb2));
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bas1.uti.ca.mic15", "apmicgaica", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MicroGameReportDataCreator", e);
        }
        return iOptInt;
    }
}
