package com.xiaomi.clientreport.manager;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.channel.commonutils.logger.b;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.processor.IEventProcessor;
import com.xiaomi.clientreport.processor.IPerfProcessor;
import com.xiaomi.push.ad;
import com.xiaomi.push.ba;
import com.xiaomi.push.bh;
import com.xiaomi.push.bi;
import com.xiaomi.push.bj;
import com.xiaomi.push.bk;
import com.xiaomi.push.bl;
import com.xiaomi.push.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* loaded from: classes3.dex */
public class a {
    public static final int a;

    /* renamed from: a, reason: collision with other field name */
    public static volatile a f110a;

    /* renamed from: a, reason: collision with other field name */
    public Context f111a;

    /* renamed from: a, reason: collision with other field name */
    public Config f112a;

    /* renamed from: a, reason: collision with other field name */
    public IEventProcessor f113a;

    /* renamed from: a, reason: collision with other field name */
    public IPerfProcessor f114a;

    /* renamed from: a, reason: collision with other field name */
    public String f115a;

    /* renamed from: a, reason: collision with other field name */
    public ExecutorService f117a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    /* renamed from: a, reason: collision with other field name */
    public HashMap<String, HashMap<String, com.xiaomi.clientreport.data.a>> f116a = new HashMap<>();
    public HashMap<String, ArrayList<com.xiaomi.clientreport.data.a>> b = new HashMap<>();

    public static a a(Context context) {
        if (f110a == null) {
            synchronized (a.class) {
                if (f110a == null) {
                    f110a = new a(context);
                }
            }
        }
        return f110a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized Config m1128a() {
        if (this.f112a == null) {
            this.f112a = Config.defaultConfig(this.f111a);
        }
        return this.f112a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1129a() {
        a(this.f111a).f();
        a(this.f111a).g();
    }

    public void a(boolean z, boolean z2, long j, long j2) {
        Config config = this.f112a;
        if (config != null) {
            if (z != config.isEventUploadSwitchOpen() || z2 != this.f112a.isPerfUploadSwitchOpen() || j != this.f112a.getEventUploadFrequency() || j2 != this.f112a.getPerfUploadFrequency()) {
                long eventUploadFrequency = this.f112a.getEventUploadFrequency();
                long perfUploadFrequency = this.f112a.getPerfUploadFrequency();
                Config.Builder builder = Config.getBuilder();
                builder.setAESKey(bk.a(this.f111a));
                builder.setEventEncrypted(this.f112a.isEventEncrypted());
                builder.setEventUploadSwitchOpen(z);
                builder.setEventUploadFrequency(j);
                builder.setPerfUploadSwitchOpen(z2);
                builder.setPerfUploadFrequency(j2);
                Config configBuild = builder.build(this.f111a);
                this.f112a = configBuild;
                if (!configBuild.isEventUploadSwitchOpen()) {
                    ad.a(this.f111a).m1205a("100886");
                } else if (eventUploadFrequency != configBuild.getEventUploadFrequency()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.f111a.getPackageName());
                    sb.append("reset event job ");
                    sb.append(configBuild.getEventUploadFrequency());
                    b.c(StringBuilderCache.release(sb));
                    f();
                }
                if (!this.f112a.isPerfUploadSwitchOpen()) {
                    ad.a(this.f111a).m1205a("100887");
                    return;
                }
                if (perfUploadFrequency != configBuild.getPerfUploadFrequency()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.f111a.getPackageName());
                    sb2.append(" reset perf job ");
                    sb2.append(configBuild.getPerfUploadFrequency());
                    b.c(StringBuilderCache.release(sb2));
                    g();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a() {
        HashMap<String, ArrayList<com.xiaomi.clientreport.data.a>> map = this.b;
        int size = 0;
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            size = 0;
            while (it.hasNext()) {
                ArrayList<com.xiaomi.clientreport.data.a> arrayList = this.b.get(it.next());
                size += arrayList != null ? arrayList.size() : 0;
            }
        }
        return size;
    }

    public EventClientReport a(int i, String str) {
        EventClientReport eventClientReport = new EventClientReport();
        eventClientReport.eventContent = str;
        eventClientReport.eventTime = System.currentTimeMillis();
        eventClientReport.eventType = i;
        eventClientReport.eventId = ba.a(6);
        eventClientReport.production = 1000;
        eventClientReport.reportType = 1001;
        eventClientReport.clientInterfaceId = "E100004";
        eventClientReport.setAppPackageName(this.f111a.getPackageName());
        eventClientReport.setSdkVersion(this.f115a);
        return eventClientReport;
    }

    static {
        int i;
        if (j.m1702a()) {
            i = 30;
        } else {
            i = 10;
        }
        a = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        try {
            this.f113a.b();
        } catch (Exception e) {
            b.d(O.C("we: ", e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            this.f114a.b();
        } catch (Exception e) {
            b.d(O.C("wp: ", e.getMessage()));
        }
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m1130b() {
        if (m1128a().isEventUploadSwitchOpen()) {
            bj bjVar = new bj();
            bjVar.a(this.f111a);
            bjVar.a(this.f113a);
            this.f117a.execute(bjVar);
        }
    }

    public void c() {
        if (m1128a().isPerfUploadSwitchOpen()) {
            bj bjVar = new bj();
            bjVar.a(this.f114a);
            bjVar.a(this.f111a);
            this.f117a.execute(bjVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b() {
        HashMap<String, HashMap<String, com.xiaomi.clientreport.data.a>> map = this.f116a;
        int i = 0;
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                HashMap<String, com.xiaomi.clientreport.data.a> map2 = this.f116a.get(it.next());
                if (map2 != null) {
                    Iterator<String> it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        com.xiaomi.clientreport.data.a aVar = map2.get(it2.next());
                        if (aVar instanceof PerfClientReport) {
                            i = (int) (i + ((PerfClientReport) aVar).perfCounts);
                        }
                    }
                }
            }
        }
        return i;
    }

    private void f() {
        if (!a(this.f111a).m1128a().isEventUploadSwitchOpen()) {
            return;
        }
        final bh bhVar = new bh(this.f111a);
        int eventUploadFrequency = (int) a(this.f111a).m1128a().getEventUploadFrequency();
        if (eventUploadFrequency < 1800) {
            eventUploadFrequency = 1800;
        }
        if (System.currentTimeMillis() - bl.a(this.f111a).a("sp_client_report_status", "event_last_upload_time", 0L) > eventUploadFrequency * 1000) {
            ad.a(this.f111a).a(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    bhVar.run();
                }
            }, 10);
        }
        synchronized (a.class) {
            if (!ad.a(this.f111a).a((ad.a) bhVar, eventUploadFrequency)) {
                ad.a(this.f111a).m1205a("100886");
                ad.a(this.f111a).a((ad.a) bhVar, eventUploadFrequency);
            }
        }
    }

    private void g() {
        if (!a(this.f111a).m1128a().isPerfUploadSwitchOpen()) {
            return;
        }
        final bi biVar = new bi(this.f111a);
        int perfUploadFrequency = (int) a(this.f111a).m1128a().getPerfUploadFrequency();
        if (perfUploadFrequency < 1800) {
            perfUploadFrequency = 1800;
        }
        if (System.currentTimeMillis() - bl.a(this.f111a).a("sp_client_report_status", "perf_last_upload_time", 0L) > perfUploadFrequency * 1000) {
            ad.a(this.f111a).a(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    biVar.run();
                }
            }, 15);
        }
        synchronized (a.class) {
            if (!ad.a(this.f111a).a((ad.a) biVar, perfUploadFrequency)) {
                ad.a(this.f111a).m1205a("100887");
                ad.a(this.f111a).a((ad.a) biVar, perfUploadFrequency);
            }
        }
    }

    public void a(String str) {
        this.f115a = str;
    }

    public a(Context context) {
        this.f111a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(PerfClientReport perfClientReport) {
        IPerfProcessor iPerfProcessor = this.f114a;
        if (iPerfProcessor != null) {
            iPerfProcessor.mo1131a(perfClientReport);
            if (b() >= 10) {
                e();
                ad.a(this.f111a).m1205a("100889");
            } else {
                a(new ad.a() { // from class: com.xiaomi.clientreport.manager.a.4
                    public CallbackRunnable _d_p;

                    @Override // com.xiaomi.push.ad.a
                    /* renamed from: a */
                    public String mo1257a() {
                        return "100889";
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.b() > 0) {
                            a.this.f117a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.4.1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public void run() {
                                    a.this.e();
                                }
                            });
                        }
                    }
                }, a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(EventClientReport eventClientReport) {
        IEventProcessor iEventProcessor = this.f113a;
        if (iEventProcessor != null) {
            iEventProcessor.mo1131a(eventClientReport);
            if (a() >= 10) {
                d();
                ad.a(this.f111a).m1205a("100888");
            } else {
                a(new ad.a() { // from class: com.xiaomi.clientreport.manager.a.3
                    public CallbackRunnable _d_p;

                    @Override // com.xiaomi.push.ad.a
                    /* renamed from: a */
                    public String mo1257a() {
                        return "100888";
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.a() > 0) {
                            a.this.f117a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.3.1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public void run() {
                                    a.this.d();
                                }
                            });
                        }
                    }
                }, a);
            }
        }
    }

    public void a(final PerfClientReport perfClientReport) {
        if (m1128a().isPerfUploadSwitchOpen()) {
            this.f117a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    a.this.b(perfClientReport);
                }
            });
        }
    }

    public void a(final EventClientReport eventClientReport) {
        if (m1128a().isEventUploadSwitchOpen()) {
            this.f117a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    a.this.b(eventClientReport);
                }
            });
        }
    }

    private void a(ad.a aVar, int i) {
        ad.a(this.f111a).b(aVar, i);
    }

    public void a(Config config, IEventProcessor iEventProcessor, IPerfProcessor iPerfProcessor) {
        this.f112a = config;
        this.f113a = iEventProcessor;
        this.f114a = iPerfProcessor;
        iEventProcessor.setEventMap(this.b);
        this.f114a.setPerfMap(this.f116a);
    }
}
