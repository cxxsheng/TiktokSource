package com.bytedance.android.ug.expore.widget;

import X.AbstractC1113270ey2;
import X.C1117460f4n;
import X.C1117480f4p;
import X.C398180Fcb;
import X.C441100HBh;
import X.InterfaceC464590I3q;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ug.expore.widget.TaskPageMiuiWidgetAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URLDecoder;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class TaskPageMiuiWidgetAction extends AbstractC1113270ey2 {
    public static final TaskPageMiuiWidgetAction f = new TaskPageMiuiWidgetAction();
    public static final AppWidgetKey g = AppWidgetKey.TASK_PAGE_MIUI_WIDGET;
    public static final C1117460f4n h = new C398180Fcb() { // from class: X.0f4n
        {
            TaskPageMiuiWidgetAction taskPageMiuiWidgetAction = TaskPageMiuiWidgetAction.f;
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIJJI(Context context, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            C441100HBh c441100HBhLIZ = WidgetProcessSPHelper.LIZJ().LIZ();
            c441100HBhLIZ.LIZIZ.put(WidgetProcessSPHelper.State.TASK_PAGE_MIUI_WIDGET_INSTALL_TIME.getValue(), "");
            c441100HBhLIZ.LIZ();
        }
    };

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        return 1800000L;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return h;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.TASK_PAGE_MIUI_WIDGET;
    }

    public static void LJJIJL(C1117480f4p c1117480f4p) {
        String strLIZIZ;
        String strLIZLLL;
        String strLIZJ;
        C441100HBh c441100HBhLIZ = WidgetProcessSPHelper.LIZJ().LIZ();
        String value = WidgetProcessSPHelper.State.TASK_PAGE_MIUI_WIDGET_COIN_STATUS.getValue();
        String str = "";
        if (c1117480f4p == null || (strLIZIZ = c1117480f4p.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        c441100HBhLIZ.LIZIZ.put(value, strLIZIZ);
        c441100HBhLIZ.LIZ();
        C441100HBh c441100HBhLIZ2 = WidgetProcessSPHelper.LIZJ().LIZ();
        String value2 = WidgetProcessSPHelper.State.TASK_PAGE_MIUI_WIDGET_COIN_TYPE.getValue();
        if (c1117480f4p == null || (strLIZLLL = c1117480f4p.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        c441100HBhLIZ2.LIZIZ.put(value2, strLIZLLL);
        c441100HBhLIZ2.LIZ();
        C441100HBh c441100HBhLIZ3 = WidgetProcessSPHelper.LIZJ().LIZ();
        String value3 = WidgetProcessSPHelper.State.TASK_PAGE_MIUI_WIDGET_COIN_STYLE.getValue();
        if (c1117480f4p != null && (strLIZJ = c1117480f4p.LIZJ()) != null) {
            str = strLIZJ;
        }
        c441100HBhLIZ3.LIZIZ.put(value3, str);
        c441100HBhLIZ3.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014 A[PHI: r3
      0x0014: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:7:0x0012, B:5:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.AbstractC464630I3u> LJIL(final com.example.ug.explore.api.widget.AppWidgetKey r6, android.os.Bundle r7) {
        /*
            r5 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r4 = ""
            if (r7 == 0) goto L11
            java.lang.String r0 = "trigger_enter_from"
            java.lang.String r3 = r7.getString(r0)
            if (r3 != 0) goto L14
        L11:
            r3 = r4
            if (r7 == 0) goto L1d
        L14:
            java.lang.String r0 = "event_enter_from"
            java.lang.String r0 = r7.getString(r0)
            if (r0 == 0) goto L1d
            r4 = r0
        L1d:
            X.0f43 r2 = new X.0f43
            X.0exV r1 = new X.0exV
            r1.<init>()
            com.example.ug.explore.api.widget.AppWidgetKey r0 = com.example.ug.explore.api.widget.AppWidgetKey.TASK_PAGE_MIUI_WIDGET
            r1.LIZ(r0)
            X.0f4q r0 = new X.0f4q
            r0.<init>()
            r1.LIZIZ = r0
            X.0eyA r0 = new X.0eyA
            r0.<init>(r1)
            r2.<init>(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.TaskPageMiuiWidgetAction.LJIL(com.example.ug.explore.api.widget.AppWidgetKey, android.os.Bundle):java.util.List");
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final Bundle LJIJ(int i, Bundle bundle, Uri uri) {
        int i2;
        Bundle bundle2 = new Bundle();
        if (uri != null) {
            try {
                String queryParameter = uri.getQueryParameter("client_trace");
                if (queryParameter != null) {
                    JSONObject jSONObject = new JSONObject(URLDecoder.decode(queryParameter, "UTF-8"));
                    bundle2.putString("coin_status", jSONObject.optString("coin_status", "default"));
                    bundle2.putString("coin_style", jSONObject.optString("coin_style", "default"));
                    bundle2.putString("coin_type", jSONObject.optString("coin_type", "default"));
                    bundle2.putString("reward_amount", jSONObject.optString("reward_amount", "0"));
                    bundle2.putString("reward_type", jSONObject.optString("reward_type", "0"));
                    bundle2.putString(MiPushMessage.KEY_EXTRA, jSONObject.optString(MiPushMessage.KEY_EXTRA, ""));
                } else {
                    bundle2.putString("coin_status", "default");
                    bundle2.putString("coin_style", "default");
                    bundle2.putString("coin_type", "default");
                    bundle2.putString("reward_amount", "0");
                    bundle2.putString("reward_type", "0");
                    bundle2.putString(MiPushMessage.KEY_EXTRA, "");
                }
                Lazy lazy = WidgetProcessSPHelper.LIZ;
                if (WidgetProcessSPHelper.LIZ(WidgetProcessSPHelper.State.LOGIN_STATE)) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                bundle2.putInt("is_login", i2);
                return bundle2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.tas39", "gmexp", "java/lang/Exception", ProfileManager.VERSION);
                WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
                String strValueOf = String.valueOf(e.getMessage());
                widgetProcessUtil.getClass();
                WidgetProcessUtil.LJIIIIZZ("TaskPageMiuiWidgetAction", strValueOf);
            }
        }
        return bundle2;
    }

    public static void LJJIZ(int i, long j, String str, String str2) throws JSONException {
        WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        if (i == 0) {
            i = 100;
        }
        jSONObject.put("error_code", i);
        jSONObject.put("error_msg", str);
        jSONObject.put("data_from", str2);
        jSONObject.put("enter_from", g.getValue());
        jSONObject.put("duration", j);
        widgetProcessUtil.getClass();
        WidgetProcessUtil.LJII("dylite_app_widget_update", jSONObject);
    }

    public static void LJJJ(AppWidgetKey appWidgetKey, boolean z, String str, String str2) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_success", z ? 1 : 0);
        jSONObject.put("widget_name", appWidgetKey.getValue());
        jSONObject.put("trigger_enter_from", str);
        jSONObject.put("event_enter_from", str2);
        EventCenter.enqueueEvent(new Event("goldWidgetInstalledResult", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a0  */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v14, types: [T, java.lang.String] */
    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.widget.RemoteViews LJIJJ(final android.content.Context r32, com.example.ug.explore.api.widget.AppWidgetKey r33, final int r34, android.os.Bundle r35) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.TaskPageMiuiWidgetAction.LJIJJ(android.content.Context, com.example.ug.explore.api.widget.AppWidgetKey, int, android.os.Bundle):android.widget.RemoteViews");
    }

    public static void LJJIJLIJ(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) throws JSONException {
        int i;
        WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("coin_style", str);
        jSONObject.put("coin_status", str2);
        jSONObject.put("coin_type", str3);
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        jSONObject.put("is_login", i);
        jSONObject.put("widget_type", g.getValue());
        jSONObject.put("refresh_scene", str4);
        jSONObject.put("reward_amount", str5);
        jSONObject.put("reward_type", str6);
        jSONObject.put(MiPushMessage.KEY_EXTRA, str7);
        widgetProcessUtil.getClass();
        WidgetProcessUtil.LJII("coin_widget_refresh", jSONObject);
    }
}
