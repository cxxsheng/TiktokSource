package com.xiaomi.push;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class bg implements Runnable {
    public CallbackRunnable _d_p;

    public static class a {
        public SharedPreferences a;

        /* renamed from: a, reason: collision with other field name */
        public final String f247a = "dc_job_result_time_26";

        public a() {
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1256a() {
            if (System.currentTimeMillis() - this.a.getLong("dc_job_result_time_26", 0L) > 0) {
                return true;
            }
            return false;
        }

        private long a() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Random random = new Random(jCurrentTimeMillis);
            return (((jCurrentTimeMillis / 86400000) + 1) * 86400000) + (random.nextInt(3) * 86400000) + random.nextInt(46800000);
        }

        /* renamed from: a, reason: collision with other method in class */
        public void m1255a() {
            long j = this.a.getLong("dc_job_result_time_26", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            if (jCurrentTimeMillis >= 0) {
                this.a.edit().putLong("dc_job_result_time_26", j + (((jCurrentTimeMillis / 259200000) + 1) * 259200000)).apply();
            }
        }

        public a(Context context) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0);
            this.a = sharedPreferences;
            long j = sharedPreferences.getLong("dc_job_result_time_26", 0L);
            if (j <= 0 || j - System.currentTimeMillis() > 259200000) {
                this.a.edit().putLong("dc_job_result_time_26", a()).apply();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.xiaomi.push.bg] */
    @Override // java.lang.Runnable
    public void run() {
        int size;
        List<NotificationChannel> listM1764a;
        final Context contextM1712a = q.m1712a();
        if (contextM1712a != null) {
            bc bcVar = new bc();
            bg bgVar = 50;
            bb bbVar = new bb(50L, 1000L);
            try {
                bgVar = this;
                Map<String, ?> all = KevaSpAopHook.getSharedPreferences(q.m1712a(), "pref_registered_pkg_names", 0).getAll();
                if (all != null && !all.isEmpty()) {
                    Set<String> setKeySet = all.keySet();
                    if (setKeySet.contains("com.xiaomi.xmsf")) {
                        size = setKeySet.size() - 1;
                    } else {
                        size = setKeySet.size();
                    }
                    bcVar.a(size);
                    bf bfVar = new bf();
                    bfVar.put("c", bcVar.m1253a());
                    Set<Map.Entry<String, ?>> setEntrySet = all.entrySet();
                    be beVar = new be();
                    for (Map.Entry<String, ?> entry : setEntrySet) {
                        final String key = entry.getKey();
                        String str = (String) entry.getValue();
                        if (!TextUtils.isEmpty(key) && !"com.xiaomi.xmsf".equals(key) && !TextUtils.isEmpty(str)) {
                            bf bfVar2 = new bf();
                            bfVar2.put("a", str);
                            bfVar2.put("s", (String) bbVar.a(new Callable<String>() { // from class: com.xiaomi.push.bg.1
                                @Override // java.util.concurrent.Callable
                                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                public String call() {
                                    return String.valueOf(com.xiaomi.push.service.a.a(contextM1712a, key));
                                }
                            }));
                            if (Build.VERSION.SDK_INT >= 26 && (listM1764a = com.xiaomi.push.service.af.a(contextM1712a, key).m1764a()) != null && !listM1764a.isEmpty()) {
                                be beVar2 = new be();
                                bcVar.b(listM1764a.size());
                                for (final NotificationChannel notificationChannel : listM1764a) {
                                    String id = notificationChannel.getId();
                                    bf bfVar3 = new bf();
                                    if (!id.startsWith("mipush_")) {
                                        try {
                                            if (id.startsWith("mipush|")) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("mipush|");
                                                sb.append(key);
                                                sb.append("|");
                                                String strReplace = id.replace(StringBuilderCache.release(sb), "");
                                                bfVar3.put("t", 2);
                                                bfVar3.put("c", strReplace);
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            bcVar = bcVar;
                                        }
                                    } else {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("mipush_");
                                        sb2.append(key);
                                        sb2.append("_");
                                        String strReplace2 = id.replace(StringBuilderCache.release(sb2), "");
                                        bfVar3.put("t", 1);
                                        bfVar3.put("c", strReplace2);
                                    }
                                    bfVar3.put("s", (String) bbVar.a(new Callable() { // from class: com.xiaomi.push.bg.2
                                        @Override // java.util.concurrent.Callable
                                        /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                        public String call() {
                                            return String.valueOf(com.xiaomi.push.service.f.a(contextM1712a, key, notificationChannel));
                                        }
                                    }));
                                    beVar2.put(bfVar3);
                                }
                                bfVar2.put("c", beVar2);
                            }
                            beVar.put(bfVar2);
                            bfVar.put("d", beVar);
                        }
                        if (bfVar.a() > 30720) {
                            bcVar.m1254a();
                            bcVar = bcVar;
                            try {
                                bcVar.c(bfVar.a());
                                bgVar.a(contextM1712a, bfVar, bcVar);
                                bfVar = new bf();
                                bfVar.put("c", bcVar.m1253a());
                                beVar = new be();
                            } catch (Exception e2) {
                                e = e2;
                            }
                        }
                    }
                    bcVar = bcVar;
                    if (beVar.length() > 0) {
                        bcVar.m1254a();
                        bcVar.c(bfVar.a());
                        bgVar.a(contextM1712a, bfVar, bcVar);
                    }
                } else {
                    bcVar = bcVar;
                }
                e = null;
            } catch (Exception e3) {
                e = e3;
                bcVar = bcVar;
            }
            bgVar.a(bcVar, bbVar, e);
        }
    }

    public static void a(Context context) {
        if (context != null && "com.xiaomi.xmsf".equals(context.getPackageName())) {
            a aVar = new a(context);
            if (aVar.m1256a()) {
                ThreadMethodProxy.start(new TransmitThread(new bg()));
                aVar.m1255a();
            }
        }
    }

    private void a(Context context, bf bfVar, bc bcVar) {
        gi giVar = new gi();
        giVar.d("category_app_channel_info");
        giVar.c("app_channel_info");
        giVar.b(bfVar.toString());
        giVar.a(false);
        giVar.a(1L);
        giVar.a("xmsf_channel");
        giVar.b(System.currentTimeMillis());
        giVar.g("com.xiaomi.xmsf");
        giVar.e("com.xiaomi.xmsf");
        giVar.f(com.xiaomi.push.service.az.a());
        com.xiaomi.push.service.ba.a(context, giVar);
    }

    private void a(bc bcVar, bb bbVar, Exception exc) {
        HashMap map = new HashMap();
        String strM1821a = com.xiaomi.push.service.q.m1821a(q.m1712a());
        if (!TextUtils.isEmpty(strM1821a)) {
            map.put(UserBox.TYPE, strM1821a);
        }
        map.put("appCount", Long.valueOf(bcVar.m1253a()));
        map.put("channels", Long.valueOf(bcVar.b()));
        map.put("packCount", Long.valueOf(bcVar.c()));
        map.put("totalSize", Long.valueOf(bcVar.d()));
        map.put("isBatch", Integer.valueOf(bcVar.a()));
        map.put("maxCallTime", Long.valueOf(bbVar.a()));
        map.put("minCallTime", Long.valueOf(bbVar.b()));
        map.put("callAvg", Long.valueOf(bbVar.c()));
        map.put("duration", Long.valueOf(bbVar.d()));
        if (exc != null) {
            map.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, exc.toString());
        }
        eg.a().a("app_switch_upload", map);
    }
}
