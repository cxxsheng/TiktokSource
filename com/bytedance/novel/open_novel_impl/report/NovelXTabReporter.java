package com.bytedance.novel.open_novel_impl.report;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class NovelXTabReporter {
    public static final NovelXTabReporter LIZ = new NovelXTabReporter();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r5) {
        /*
            java.lang.String r4 = "novel_plugin"
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3 = 0
            com.bytedance.ies.ugc.aweme.plugin.service.IPluginService r2 = com.ss.android.ugc.aweme.plugin.OldPluginService.createIPluginServicebyMonsterPlugin(r3)
            if (r2 == 0) goto L49
            java.lang.String r1 = "m.l.novel"
            boolean r0 = r2.checkPluginLoaded(r1)
            if (r0 == 0) goto L37
            java.lang.String r3 = "load"
        L18:
            com.bytedance.novel.open_novel_impl.report.NovelTabReport r2 = com.bytedance.novel.open_novel_impl.report.NovelTabReport.LIZ
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "state"
            r1.put(r0, r3)
            java.lang.String r0 = "plugin_name"
            r1.put(r0, r4)
            java.lang.String r0 = "enter_from"
            r1.put(r0, r5)
            r2.getClass()
            java.lang.String r0 = "homepage_plugin_state"
            com.bytedance.novel.open_novel_impl.report.NovelTabReport.LJIIIIZZ(r0, r1)
            return
        L37:
            boolean r0 = r2.checkPluginInstalled(r1)
            if (r0 == 0) goto L40
            java.lang.String r3 = "install"
            goto L18
        L40:
            boolean r0 = r2.checkInitialized(r3)
            if (r0 == 0) goto L49
            java.lang.String r3 = "inited"
            goto L18
        L49:
            java.lang.String r3 = "none"
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.novel.open_novel_impl.report.NovelXTabReporter.LIZIZ(java.lang.String):void");
    }

    public static void LIZ(long j, String pluginName, String enterFrom) throws JSONException {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        NovelTabReport novelTabReport = NovelTabReport.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("plugin_name", pluginName);
        jSONObject.put("enter_from", enterFrom);
        jSONObject.put("cost", j);
        novelTabReport.getClass();
        NovelTabReport.LJIIIIZZ("homepage_plugin_load", jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(int r5, long r6, java.lang.String r8, long r9) {
        /*
            java.lang.String r4 = "novel_plugin"
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r3 = 0
            com.bytedance.ies.ugc.aweme.plugin.service.IPluginService r2 = com.ss.android.ugc.aweme.plugin.OldPluginService.createIPluginServicebyMonsterPlugin(r3)
            if (r2 == 0) goto L58
            java.lang.String r1 = "m.l.novel"
            boolean r0 = r2.checkPluginLoaded(r1)
            if (r0 == 0) goto L46
            java.lang.String r3 = "load"
        L18:
            com.bytedance.novel.open_novel_impl.report.NovelTabReport r2 = com.bytedance.novel.open_novel_impl.report.NovelTabReport.LIZ
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "plugin_state"
            r1.put(r0, r3)
            java.lang.String r0 = "plugin_name"
            r1.put(r0, r4)
            java.lang.String r0 = "cost_from_create"
            r1.put(r0, r6)
            java.lang.String r0 = "cost_from_load_uri"
            r1.put(r0, r9)
            java.lang.String r0 = "pause_index"
            r1.put(r0, r5)
            java.lang.String r0 = "enter_from"
            r1.put(r0, r8)
            r2.getClass()
            java.lang.String r0 = "homepage_xtab_pause"
            com.bytedance.novel.open_novel_impl.report.NovelTabReport.LJIIIIZZ(r0, r1)
            return
        L46:
            boolean r0 = r2.checkPluginInstalled(r1)
            if (r0 == 0) goto L4f
            java.lang.String r3 = "install"
            goto L18
        L4f:
            boolean r0 = r2.checkInitialized(r3)
            if (r0 == 0) goto L58
            java.lang.String r3 = "inited"
            goto L18
        L58:
            java.lang.String r3 = "none"
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.novel.open_novel_impl.report.NovelXTabReporter.LIZLLL(int, long, java.lang.String, long):void");
    }

    public static void LIZJ(long j, String tabID, String message, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(tabID, "tabID");
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cost: ");
        sb.append(j);
        ALog.d("loadNovelXTab", StringBuilderCache.release(sb));
        NovelTabReport novelTabReport = NovelTabReport.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cost", j);
        jSONObject.put("preload", z2);
        jSONObject.put("succeed", z);
        jSONObject.put("tab_id", tabID);
        jSONObject.put("message", message);
        novelTabReport.getClass();
        NovelTabReport.LJIIIIZZ("homepage_subtab_load", jSONObject);
    }
}
