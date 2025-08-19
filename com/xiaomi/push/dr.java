package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.manager.ClientReportClient;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class dr {
    public static a a;

    /* renamed from: a, reason: collision with other field name */
    public static Map<String, go> f435a;

    public interface a {
        void uploader(Context context, gi giVar);
    }

    public static int a(int i) {
        if (i > 0) {
            return i + 1000;
        }
        return -1;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m1431a(int i) {
        return i == 1000 ? "E100000" : i == 3000 ? "E100002" : i == 2000 ? "E100001" : i == 6000 ? "E100003" : "";
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1433a(Context context) {
        return (context == null || TextUtils.isEmpty(context.getPackageName()) || !"com.xiaomi.xmsf".equals(context.getPackageName())) ? false : true;
    }

    public static void a(Context context, List<String> list) {
        if (list == null) {
            return;
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                gi giVarA = a(context, it.next());
                if (!com.xiaomi.push.service.az.a(giVarA, false)) {
                    a(context, giVarA);
                }
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.d(th.getMessage());
        }
    }

    public static gi a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        gi giVar = new gi();
        giVar.d("category_client_report_data");
        giVar.a("push_sdk_channel");
        giVar.a(1L);
        giVar.b(str);
        giVar.a(true);
        giVar.b(System.currentTimeMillis());
        giVar.g(context.getPackageName());
        giVar.e("com.xiaomi.xmsf");
        giVar.f(com.xiaomi.push.service.az.a());
        giVar.c("quality_support");
        return giVar;
    }

    public static Config a(Context context) {
        boolean zA = com.xiaomi.push.service.ah.a(context).a(gj.PerfUploadSwitch.a(), false);
        boolean zA2 = com.xiaomi.push.service.ah.a(context).a(gj.EventUploadNewSwitch.a(), false);
        int iA = com.xiaomi.push.service.ah.a(context).a(gj.PerfUploadFrequency.a(), 86400);
        int iA2 = com.xiaomi.push.service.ah.a(context).a(gj.EventUploadFrequency.a(), 86400);
        Config.Builder builder = Config.getBuilder();
        builder.setEventUploadSwitchOpen(zA2);
        builder.setEventUploadFrequency(iA2);
        builder.setPerfUploadSwitchOpen(zA);
        builder.setPerfUploadFrequency(iA);
        return builder.build(context);
    }

    public static int a(Enum r1) {
        if (r1 == null) {
            return -1;
        }
        if (r1 instanceof ge) {
            return r1.ordinal() + 1001;
        }
        if (r1 instanceof go) {
            return r1.ordinal() + 2001;
        }
        if (r1 instanceof ec) {
            return r1.ordinal() + 3001;
        }
        return -1;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static go m1430a(String str) {
        if (f435a == null) {
            synchronized (go.class) {
                if (f435a == null) {
                    f435a = new HashMap();
                    for (go goVar : go.values()) {
                        f435a.put(goVar.f630a.toLowerCase(), goVar);
                    }
                }
            }
        }
        go goVar2 = f435a.get(str.toLowerCase());
        return goVar2 == null ? go.Invalid : goVar2;
    }

    public static PerfClientReport a() {
        PerfClientReport perfClientReport = new PerfClientReport();
        perfClientReport.production = 1000;
        perfClientReport.reportType = 1000;
        perfClientReport.clientInterfaceId = "P100000";
        return perfClientReport;
    }

    public static void a(a aVar) {
        a = aVar;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1432a(Context context) {
        ClientReportClient.updateConfig(context, a(context));
    }

    public static EventClientReport a(String str) {
        EventClientReport eventClientReport = new EventClientReport();
        eventClientReport.production = 1000;
        eventClientReport.reportType = 1001;
        eventClientReport.clientInterfaceId = str;
        return eventClientReport;
    }

    public static void a(Context context, gi giVar) {
        if (m1433a(context.getApplicationContext())) {
            com.xiaomi.push.service.ba.a(context.getApplicationContext(), giVar);
            return;
        }
        a aVar = a;
        if (aVar == null) {
            return;
        }
        aVar.uploader(context, giVar);
    }

    public static void a(Context context, Config config) {
        ClientReportClient.init(context, config, new dp(context), new dq(context));
    }

    public static PerfClientReport a(Context context, int i, long j, long j2) {
        PerfClientReport perfClientReportA = a();
        perfClientReportA.code = i;
        perfClientReportA.perfCounts = j;
        perfClientReportA.perfLatencies = j2;
        return perfClientReportA;
    }

    public static EventClientReport a(Context context, String str, String str2, int i, long j, String str3) {
        EventClientReport eventClientReportA = a(str);
        eventClientReportA.eventId = str2;
        eventClientReportA.eventType = i;
        eventClientReportA.eventTime = j;
        eventClientReportA.eventContent = str3;
        return eventClientReportA;
    }
}
