package com.monitor.cloudmessage;

import X.AbstractC445230HRe;
import X.C0HRR;
import X.C0HRS;
import X.C0HRW;
import X.C0HRX;
import X.C0HS6;
import X.C0HS7;
import X.C0HS9;
import X.C0HSA;
import X.C0HSB;
import X.C0HSC;
import X.C0HSF;
import X.C445200HRb;
import X.C445210HRc;
import X.C445280HRj;
import X.C445290HRk;
import X.C445300HRl;
import X.C445310HRm;
import X.C445330HRo;
import X.C445360HRr;
import X.C445370HRs;
import X.C445380HRt;
import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.util.CommonMonitorUtil;
import com.bytedance.apm.util.DecodeUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.monitor.cloudmessage.CloudMessageManager;
import com.monitor.cloudmessage.callback.IAlogConsumer;
import com.monitor.cloudmessage.callback.ITemplateConsumer;
import com.monitor.cloudmessage.entity.CloudMessageException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class CloudMessageManager {
    public static volatile Context LJI = null;
    public static volatile CloudMessageManager LJII = null;
    public static C0HSB LJIIIIZZ = null;
    public static C0HSA LJIIIZ = null;
    public static C0HS9 LJIIJ = null;
    public static IAlogConsumer LJIIJJI = null;
    public static C0HSF LJIIL = null;
    public static C0HSC LJIILIIL = null;
    public static ITemplateConsumer LJIILJJIL = null;
    public static volatile boolean LJIILL = false;
    public static volatile String LJIILLIIL = "";
    public static volatile String LJIIZILJ = "";
    public static String LJIJ;
    public final List<C0HS6> LIZIZ;
    public final ExecutorService LIZJ;
    public long LJFF;
    public volatile HashMap<String, String> LIZLLL = new HashMap<>();
    public volatile WeakReference<C0HS7> LJ = null;
    public final Vector LIZ = new Vector(10);

    public static CloudMessageManager getInstance() {
        if (LJII == null) {
            synchronized (CloudMessageManager.class) {
                if (LJII == null) {
                    if (LJIILL) {
                        LJII = new CloudMessageManager();
                    } else {
                        throw new RuntimeException("call CloudMessageManager.init() first");
                    }
                }
            }
        }
        return LJII;
    }

    public CloudMessageManager() {
        ExecutorService executorService = (ExecutorService) AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR);
        this.LIZJ = executorService;
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(new AbstractC445230HRe() { // from class: X.0HRi
            public long LIZIZ;

            @Override // X.AbstractC445230HRe
            public final String LJFF() {
                return "new_file";
            }

            @Override // X.AbstractC445230HRe
            public final boolean LJI(C445400HRv c445400HRv) throws Throwable {
                File fileLJFF;
                JSONObject jSONObject = c445400HRv.LIZLLL;
                if (System.currentTimeMillis() - this.LIZIZ < 120000) {
                    C0HRQ.LIZ(0, c445400HRv.LIZJ, "2分钟不重复处理文件回捞", null);
                    return false;
                }
                this.LIZIZ = System.currentTimeMillis();
                String strOptString = jSONObject.optString("rootNode");
                String strOptString2 = jSONObject.optString("relativeFilename");
                if (!strOptString2.contains("../")) {
                    if ("systemlib_so".equals(strOptString)) {
                        if (!strOptString2.endsWith(".so") && !strOptString2.endsWith(".odex") && !strOptString2.endsWith(".jar") && !strOptString2.endsWith(".vdex") && !strOptString2.endsWith(".art")) {
                            throw new CloudMessageException("disallow uploading files which are not with suffix of so, jar, odex, vdex, art");
                        }
                        fileLJFF = new File(strOptString2);
                    } else {
                        fileLJFF = C0HRZ.LJFF(strOptString, strOptString2);
                        if (fileLJFF == null) {
                            throw new CloudMessageException("目录参数解析失败");
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handling file upload:");
                    sb.append(fileLJFF.getAbsolutePath());
                    C0HRQ.LIZ(0, c445400HRv.LIZJ, StringBuilderCache.release(sb), null);
                    if (fileLJFF.exists()) {
                        if (fileLJFF.canRead()) {
                            if (fileLJFF.isDirectory() && CommonMonitorUtil.getFileDirSize(fileLJFF) > 134217728) {
                                throw new CloudMessageException("回捞目录过大，禁止回捞");
                            }
                            C445260HRh c445260HRh = C445250HRg.LIZ;
                            File fileLIZ = c445260HRh.LIZ();
                            if (fileLIZ != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(c445400HRv.LIZJ);
                                sb2.append("_temp");
                                File file = new File(fileLIZ, StringBuilderCache.release(sb2));
                                if (file.exists()) {
                                    C0HRZ.LJI(file.getAbsolutePath());
                                }
                                file.mkdirs();
                                C0HRZ.LIZIZ(new File(file, "result.zip").getAbsolutePath(), fileLJFF.getAbsolutePath());
                                c445260HRh.LIZIZ(c445400HRv, file, jSONObject.optString("fileContentType", "unknown"));
                                return true;
                            }
                            throw new CloudMessageException("pending目录因拿不到context而未设置");
                        }
                        throw new CloudMessageException("文件或目录无可读权限");
                    }
                    throw new CloudMessageException("文件或目录不存在");
                }
                throw new CloudMessageException("it's not allowed to use the form `../` to route in path");
            }
        });
        arrayList.add(new C445290HRk());
        arrayList.add(new C0HRX());
        arrayList.add(new C445210HRc());
        arrayList.add(new C445370HRs());
        arrayList.add(new C445300HRl());
        arrayList.add(new C0HRS());
        arrayList.add(new AbstractC445230HRe() { // from class: X.0HRf
            @Override // X.AbstractC445230HRe
            public final String LJFF() {
                return "sp";
            }

            @Override // X.AbstractC445230HRe
            public final synchronized boolean LJI(C445400HRv c445400HRv) {
                CloudMessageManager.getInstance().getClass();
                File fileLIZ = C0HRU.LIZ(CloudMessageManager.LJI);
                if (fileLIZ == null) {
                    AbstractC445230HRe.LJIIIIZZ("sp文件拷贝失败", c445400HRv);
                    return true;
                }
                C445250HRg.LIZ.LIZIZ(c445400HRv, fileLIZ.getParentFile(), "default_sp_file_type");
                return true;
            }
        });
        arrayList.add(new C0HRR());
        arrayList.add(new C445310HRm());
        arrayList.add(new C445280HRj());
        arrayList.add(new C445330HRo());
        arrayList.add(new C445360HRr());
        arrayList.add(new C445380HRt());
        arrayList.add(new C445200HRb());
        arrayList.add(new C0HRW());
        arrayList.add(new AbstractC445230HRe() { // from class: X.0HRa
            @Override // X.AbstractC445230HRe
            public final String LJFF() {
                return "data_clear";
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0037  */
            @Override // X.AbstractC445230HRe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJI(X.C445400HRv r17) {
                /*
                    Method dump skipped, instructions count: 420
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C445190HRa.LJI(X.0HRv):boolean");
            }
        });
        arrayList.add(new C0HS6() { // from class: X.0HRu
            @Override // X.C0HS6
            public final boolean LIZ(C445400HRv c445400HRv) {
                Enumeration enumerationElements = CloudMessageManager.getInstance().LIZ.elements();
                if (enumerationElements != null) {
                    while (enumerationElements.hasMoreElements()) {
                        C0HS8 c0hs8 = (C0HS8) enumerationElements.nextElement();
                        if (c0hs8 != null && c0hs8.LIZ()) {
                            C0HRM.LIZJ(new C0HRN(c445400HRv.LIZJ, null));
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            }
        });
        this.LIZIZ = Collections.unmodifiableList(arrayList);
        C0HSB c0hsb = LJIIIIZZ;
        if (c0hsb != null) {
            LJI(c0hsb);
            LJIIIIZZ = null;
        }
        C0HSA c0hsa = LJIIIZ;
        if (c0hsa != null) {
            LJFF(c0hsa);
            LJIIIZ = null;
        }
        C0HS9 c0hs9 = LJIIJ;
        if (c0hs9 != null) {
            LIZJ(c0hs9);
            LJIIJ = null;
        }
        IAlogConsumer iAlogConsumer = LJIIJJI;
        if (iAlogConsumer != null) {
            LIZLLL(iAlogConsumer);
            LJIIJJI = null;
        }
        C0HSF c0hsf = LJIIL;
        if (c0hsf != null) {
            LJ(c0hsf);
            LJIIL = null;
        }
        C0HSC c0hsc = LJIILIIL;
        if (c0hsc != null) {
            LJII(c0hsc);
            LJIILIIL = null;
        }
        ITemplateConsumer iTemplateConsumer = LJIILJJIL;
        if (iTemplateConsumer != null) {
            LJIIIIZZ(iTemplateConsumer);
            LJIILJJIL = null;
        }
        executorService.execute(new Runnable() { // from class: X.0HRV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Context context = CloudMessageManager.LJI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(context.getApplicationInfo().dataDir);
                    sb.append(File.separator);
                    sb.append("dbFiles");
                    C0HRZ.LJI(StringBuilderCache.release(sb));
                } catch (Throwable unused) {
                }
            }
        });
        try {
            StringBuilder sb = StringBuilderCache.get();
            Context context = LJI;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null));
            sb2.append("/monitor");
            File file = new File(StringBuilderCache.release(sb2));
            if (!file.exists()) {
                file.mkdir();
            }
            sb.append(file.getAbsolutePath());
            sb.append("/dump.hprof");
            LJIIZILJ = StringBuilderCache.release(sb);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0106, code lost:
    
        r7 = r1.getValue();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.monitor.cloudmessage.CloudMessageManager.LIZ():void");
    }

    public static void setAlogConsumerSafely(IAlogConsumer iAlogConsumer) {
        if (LJIILL) {
            getInstance().LIZLLL(iAlogConsumer);
        } else {
            LJIIJJI = iAlogConsumer;
        }
    }

    public void handleCloudMessage(final String str) {
        this.LIZJ.execute(new Runnable() { // from class: X.0HRn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C445400HRv c445400HRv;
                C0HS7 c0hs7;
                CloudMessageManager cloudMessageManager = this.b;
                String str2 = str;
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        c445400HRv = new C445400HRv();
                        JSONObject jSONObject = new JSONObject(str2);
                        c445400HRv.LIZJ = jSONObject.optString("command_id");
                        c445400HRv.LIZIZ = jSONObject.optString("type");
                        String strOptString = jSONObject.optString("params");
                        JSONObject jSONObject2 = new JSONObject();
                        if (!TextUtils.isEmpty(strOptString)) {
                            jSONObject2 = new JSONObject(strOptString);
                        }
                        c445400HRv.LIZ = strOptString;
                        c445400HRv.LIZLLL = jSONObject2;
                    } catch (Exception e) {
                        if (ApmContext.isDebugMode()) {
                            Logger.printErrStackTrace("cloudmessage", e, "Parse CloudMessage Error.");
                        }
                    }
                } else {
                    c445400HRv = null;
                }
                cloudMessageManager.getClass();
                if (ApmContext.isDebugMode()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleCloudMessageInternal cloudMessage=");
                    sb.append(c445400HRv);
                    Logger.d("cloudmessage", StringBuilderCache.release(sb));
                }
                if (c445400HRv != null) {
                    if (cloudMessageManager.LJ != null && (c0hs7 = cloudMessageManager.LJ.get()) != null) {
                        c0hs7.LIZ();
                    }
                    Iterator<C0HS6> it = cloudMessageManager.LIZIZ.iterator();
                    while (it.hasNext() && !it.next().LIZ(c445400HRv)) {
                    }
                }
            }
        });
    }

    public static void LIZIZ(Context context) {
        LJIILL = true;
        LJI = context.getApplicationContext();
        getInstance();
        if (ApmContext.isDebugMode()) {
            Logger.d("cloudmessage", "CloudMessageManager Init.");
        }
    }

    public final void LIZJ(C0HS9 c0hs9) {
        if (c0hs9 != null) {
            for (C0HS6 c0hs6 : this.LIZIZ) {
                if (c0hs6 instanceof C445330HRo) {
                    ((C445330HRo) c0hs6).LIZIZ = c0hs9;
                    return;
                }
            }
        }
    }

    public final void LIZLLL(IAlogConsumer iAlogConsumer) {
        if (iAlogConsumer != null) {
            for (C0HS6 c0hs6 : this.LIZIZ) {
                if (c0hs6 instanceof C445280HRj) {
                    ((C445280HRj) c0hs6).LIZIZ = iAlogConsumer;
                    return;
                }
            }
        }
    }

    public final void LJ(C0HSF c0hsf) {
        if (c0hsf != null) {
            for (C0HS6 c0hs6 : this.LIZIZ) {
                if (c0hs6 instanceof C445310HRm) {
                    ((C445310HRm) c0hs6).LIZIZ = c0hsf;
                    return;
                }
            }
        }
    }

    public final void LJFF(C0HSA c0hsa) {
        if (c0hsa != null) {
            for (C0HS6 c0hs6 : this.LIZIZ) {
                if (c0hs6 instanceof C445360HRr) {
                    ((C445360HRr) c0hs6).LIZIZ = c0hsa;
                    return;
                }
            }
        }
    }

    public final void LJI(C0HSB c0hsb) {
        if (c0hsb != null) {
            for (C0HS6 c0hs6 : this.LIZIZ) {
                if (c0hs6 instanceof C445380HRt) {
                    ((C445380HRt) c0hs6).LIZIZ = c0hsb;
                    return;
                }
            }
        }
    }

    public final void LJII(C0HSC c0hsc) {
        if (c0hsc != null) {
            for (C0HS6 c0hs6 : this.LIZIZ) {
                if (c0hs6 instanceof C445370HRs) {
                    ((C445370HRs) c0hs6).LIZIZ = c0hsc;
                    return;
                }
            }
        }
    }

    public final void LJIIIIZZ(ITemplateConsumer iTemplateConsumer) {
        if (iTemplateConsumer != null) {
            for (C0HS6 c0hs6 : this.LIZIZ) {
                if (c0hs6 instanceof C445300HRl) {
                    ((C445300HRl) c0hs6).LIZIZ = iTemplateConsumer;
                    return;
                }
            }
        }
    }

    public void handleCloudMessage(byte[] bArr, Map<String, String> map) {
        String strDecodeData;
        JSONArray jSONArrayOptJSONArray;
        if (ApmContext.isDebugMode()) {
            Logger.d("cloudmessage", "handleCloudMessage payload and headers");
        }
        if (map != null && map.size() > 0) {
            for (String str : map.keySet()) {
                if ("ran".equals(str)) {
                    strDecodeData = DecodeUtils.decodeCloudData(bArr, map.get(str));
                    break;
                }
            }
            strDecodeData = "";
        } else {
            strDecodeData = "";
        }
        if (TextUtils.isEmpty(strDecodeData)) {
            strDecodeData = com.monitor.cloudmessage.utils.DecodeUtils.decodeData(bArr);
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(strDecodeData).optJSONObject("configs");
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("cloud_commands")) != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        handleCloudMessage(strOptString);
                    }
                }
            }
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
