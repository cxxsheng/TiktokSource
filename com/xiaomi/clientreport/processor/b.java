package com.xiaomi.clientreport.processor;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.PerformerBox;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.push.bk;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class b implements IPerfProcessor {
    public Context a;

    /* renamed from: a, reason: collision with other field name */
    public HashMap<String, HashMap<String, com.xiaomi.clientreport.data.a>> f123a;

    @Override // com.xiaomi.clientreport.processor.c
    public void a() throws Throwable {
        bk.a(this.a, PerformerBox.TYPE, "perfUploading");
        File[] fileArrM1260a = bk.m1260a(this.a, "perfUploading");
        if (fileArrM1260a != null && fileArrM1260a.length > 0) {
            for (File file : fileArrM1260a) {
                if (file != null) {
                    List<String> listA = e.a(this.a, file.getAbsolutePath());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    a(listA);
                }
            }
        }
    }

    @Override // com.xiaomi.clientreport.processor.d
    public void b() throws IOException {
        HashMap<String, HashMap<String, com.xiaomi.clientreport.data.a>> map = this.f123a;
        if (map == null) {
            return;
        }
        if (map.size() > 0) {
            Iterator<String> it = this.f123a.keySet().iterator();
            while (it.hasNext()) {
                HashMap<String, com.xiaomi.clientreport.data.a> map2 = this.f123a.get(it.next());
                if (map2 != null && map2.size() > 0) {
                    com.xiaomi.clientreport.data.a[] aVarArr = new com.xiaomi.clientreport.data.a[map2.size()];
                    map2.values().toArray(aVarArr);
                    a(aVarArr);
                }
            }
        }
        this.f123a.clear();
    }

    @Override // com.xiaomi.clientreport.processor.IPerfProcessor
    public void setPerfMap(HashMap<String, HashMap<String, com.xiaomi.clientreport.data.a>> map) {
        this.f123a = map;
    }

    public b(Context context) {
        this.a = context;
    }

    public void a(List<String> list) {
        bk.a(this.a, list);
    }

    public void a(com.xiaomi.clientreport.data.a[] aVarArr) throws IOException {
        String strC = c(aVarArr[0]);
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        e.a(strC, aVarArr);
    }

    private String c(com.xiaomi.clientreport.data.a aVar) {
        String strB = b(aVar);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        int i = 0;
        do {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strB);
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            if (bk.m1259a(this.a, strRelease)) {
                return strRelease;
            }
            i++;
        } while (i < 20);
        return null;
    }

    @Override // com.xiaomi.clientreport.processor.d
    /* renamed from: a */
    public void mo1131a(com.xiaomi.clientreport.data.a aVar) {
        if (!(aVar instanceof PerfClientReport) || this.f123a == null) {
            return;
        }
        PerfClientReport perfClientReport = (PerfClientReport) aVar;
        String strA = a((com.xiaomi.clientreport.data.a) perfClientReport);
        String strA2 = e.a(perfClientReport);
        HashMap<String, com.xiaomi.clientreport.data.a> map = this.f123a.get(strA);
        if (map == null) {
            map = new HashMap<>();
        }
        PerfClientReport perfClientReport2 = (PerfClientReport) map.get(strA2);
        if (perfClientReport2 != null) {
            perfClientReport.perfCounts += perfClientReport2.perfCounts;
            perfClientReport.perfLatencies += perfClientReport2.perfLatencies;
        }
        map.put(strA2, perfClientReport);
        this.f123a.put(strA, map);
    }

    public static String a(com.xiaomi.clientreport.data.a aVar) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(aVar.production));
        sb.append("#");
        sb.append(aVar.clientInterfaceId);
        return StringBuilderCache.release(sb);
    }

    private String b(com.xiaomi.clientreport.data.a aVar) {
        String strRelease;
        int i = aVar.production;
        String str = aVar.clientInterfaceId;
        if (i > 0 && !TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(String.valueOf(i));
            sb.append("#");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.a), PerformerBox.TYPE);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, strRelease).getAbsolutePath();
    }
}
