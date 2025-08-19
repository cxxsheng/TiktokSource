package com.ss.android.ugc.aweme.plugin.utils;

import O.O;
import X.C0WG0;
import X.C21320018Ot;
import X.C2213251Bd2;
import X.C446201hh;
import X.C709802j7;
import com.aweme.storage.autoclean.PluginAutoCleanService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.IPluginAutoCleanService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.plugin.experiment.PluginTriggerMonitorExp;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class PluginTriggerMonitor implements IPluginTriggerMonitor {
    public static volatile PluginTriggerMonitor LJ;
    public final IPluginInternalService LIZ = MiraPluginInternalServiceImpl.LJIIL();
    public final IPluginAutoCleanService LIZIZ = PluginAutoCleanService.LJ();
    public final CopyOnWriteArraySet<String> LIZJ = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<String> LIZLLL = new CopyOnWriteArraySet<>();

    public static PluginTriggerMonitor LJFF() {
        if (LJ == null) {
            synchronized (PluginTriggerMonitor.class) {
                if (LJ == null) {
                    LJ = new PluginTriggerMonitor();
                }
            }
        }
        return LJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor
    public final void LIZJ(String ownerPlugin) throws JSONException {
        Intrinsics.checkNotNullParameter(ownerPlugin, "ownerPlugin");
        if (((Boolean) PluginTriggerMonitorExp.LIZ.getValue()).booleanValue() && C709802j7.LIZIZ()) {
            LJ(ownerPlugin, "page_start", "page_start");
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor
    public final void LIZLLL(String soName) throws JSONException {
        Intrinsics.checkNotNullParameter(soName, "soName");
        if (this.LIZLLL.contains(soName)) {
            return;
        }
        this.LIZLLL.add(soName);
        HashMap<String, String> map = C446201hh.LIZ;
        List list = (List) ((HashMap) C446201hh.LIZIZ).get(soName);
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                String str = (String) obj;
                if ((!StringsKt__StringsKt.isBlank(str)) && !Intrinsics.areEqual(str, AppContextManager.INSTANCE.getApplicationContext().getPackageName())) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                LJ((String) it.next(), "soload", "system_loadlib");
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor
    public final void LIZ(String pluginName, C0WG0 c0wg0) throws JSONException {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("plugin_name", pluginName);
            if (c0wg0 != null) {
                String json = GsonProtectorUtils.toJson(new Gson(), c0wg0);
                C21320018Ot.LIZ(O.C("标记过期插件，下次冷启清理：", pluginName, "     extraInfo: ", json));
                jSONObject.put("extra_info", json);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.ut.plu8", "mocle1plu", "org/json/JSONException", ProfileManager.VERSION);
            String msg = String.valueOf(e.getMessage());
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("plugin_clean_event", jSONObject, "com.ss.android.ugc.aweme.plugin.utils.PluginTriggerMonitor", "com.ss.android.ugc.aweme.plugin.utils.PluginTriggerMonitor", "monitorCleanPlugin", "(Ljava/lang/String;Lcom/bytedance/ies/ugc/aweme/plugin/monitor/PluginExtraInfo;)V", "0");
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor
    public final <T> void LIZIZ(Class<T> clazz, String from) throws JSONException {
        String strLIZ;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(from, "from");
        if (!((Boolean) PluginTriggerMonitorExp.LIZ.getValue()).booleanValue() || !C709802j7.LIZIZ() || (strLIZ = this.LIZ.LIZ(clazz)) == null) {
            return;
        }
        Iterator<T> it = C2213251Bd2.LIZJ(strLIZ).iterator();
        while (it.hasNext()) {
            LJ((String) it.next(), "service", from);
        }
    }

    public final void LJ(String str, String str2, String str3) throws JSONException {
        synchronized (this) {
            if (str != null) {
                if (str.length() != 0 && !this.LIZJ.contains(str)) {
                    this.LIZJ.add(str);
                    this.LIZIZ.LIZ(str);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("plugin_name", str);
                        jSONObject.put("trigger_type", str2);
                        jSONObject.put("trigger_from", str3);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.ut.plu8", "rplubetri5", "org/json/JSONException", ProfileManager.VERSION);
                        String msg = String.valueOf(e.getMessage());
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("plugin_triggered_event", jSONObject, "com.ss.android.ugc.aweme.plugin.utils.PluginTriggerMonitor", "com.ss.android.ugc.aweme.plugin.utils.PluginTriggerMonitor", "reportPluginBeTriggered", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("上报插件调用：");
                    sb.append(str);
                    sb.append("     type: ");
                    sb.append(str2);
                    String msg2 = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(msg2, "msg");
                }
            }
        }
    }
}
