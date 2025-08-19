package com.bytedance.bdp.bdpbase.util;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.core.BdpLocalAB;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BdpPerfToolsUtils {
    public static final boolean IS_SAVE_PAGE_TIMELINE = BdpLocalAB.PerfTools.getValue();

    public static File getPerfToolsSettingsFile(Context context) {
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "bdp/tmp_perf_tools_settings.json");
    }

    public static void savePageTimeLine(Context context, String str, JSONArray jSONArray) {
        File file = new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "bdp/mp_page_timeline"), str);
        IOUtils.mkdirs(file);
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(jSONObjectOptJSONObject.optString("name"));
                sb.append(".json");
                IOUtils.writeStringToFile(new File(file, StringBuilderCache.release(sb)).getCanonicalPath(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), "UTF-8");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.bdp80", "sapagtilin1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
