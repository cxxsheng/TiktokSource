package com.bytedance.bdp.app.onecard.meta.basic.flow;

import X.C0HPL;
import X.C0HPM;
import X.C1241440iIl;
import X.C1757370viu;
import X.C19HV;
import X.C1BZT;
import X.C2229571C8a;
import X.C2229621C8f;
import X.C2229661C8j;
import X.C2229691C8m;
import X.C471370ITs;
import X.InterfaceC1792520wdb;
import X.InterfaceC2229701C8n;
import X.InterfaceC2229711C8o;
import android.content.Context;
import android.net.Uri;
import com.bytedance.bdp.app.onecard.meta.basic.flow.MetaFlow;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileService;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipInputStream;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class MetaFlow {
    public final void LJFF(C2229571C8a c2229571C8a) {
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS572S0200000_47(this, c2229571C8a, 14));
    }

    public final void LJII(C2229571C8a c2229571C8a) {
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS572S0200000_47(this, c2229571C8a, 15));
    }

    public static void LJIIJJI(InterfaceC2229711C8o interfaceC2229711C8o) {
        if (interfaceC2229711C8o != null) {
            try {
                interfaceC2229711C8o.invoke();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.met3.bas1.flo.MetaFlow", "safinv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static C19HV LIZ(C2229571C8a c2229571C8a) {
        C19HV c19hv = new C19HV();
        Context context = c2229571C8a.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        c19hv.LIZ = context;
        c19hv.LIZIZ = c2229571C8a.LIZIZ;
        c19hv.LIZJ = c2229571C8a.LIZLLL;
        c19hv.LIZLLL = c2229571C8a.LJ;
        c19hv.LJ = c2229571C8a.LJFF;
        c19hv.LJFF = c2229571C8a.LJI;
        c19hv.LJI = c2229571C8a.LJII;
        c19hv.LJII = c2229571C8a.LJIIIIZZ;
        c19hv.LJIIIIZZ = c2229571C8a.LJIIIZ;
        return c19hv;
    }

    public static boolean LJIIJ(C2229621C8f c2229621C8f) throws Throwable {
        File file = c2229621C8f.LJIIJJI;
        File file2 = c2229621C8f.LJIIL;
        if (file != null && file2 != null) {
            try {
                ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file2));
                Throwable th = null;
                try {
                    C0HPL.LIZ(file, zipInputStream, new C0HPM());
                    CloseableKt.closeFinally(zipInputStream, null);
                    return true;
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.b.bd.ap.one1.met3.bas1.flo.MetaFlow", "prepareToUnzip", "java/lang/Throwable", ProfileManager.VERSION);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    try {
                        throw th2;
                    } catch (Throwable th4) {
                        th = th4;
                        th = th2;
                        CloseableKt.closeFinally(zipInputStream, th);
                        throw th;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.met3.bas1.flo.MetaFlow", "prepareToUnzip", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public final void LJI(C2229571C8a c2229571C8a) {
        final C2229621C8f c2229621C8f = new C2229621C8f();
        LIZLLL(c2229621C8f, c2229571C8a);
        if (!LIZIZ(c2229621C8f, LIZ(c2229571C8a))) {
            LJIIL(c2229621C8f);
            return;
        }
        LJIIIZ(c2229621C8f);
        if (c2229621C8f.LJIIIZ) {
            C2229661C8j c2229661C8j = c2229621C8f.LJIILLIIL;
            c2229661C8j.LIZIZ = new InterfaceC2229711C8o() { // from class: X.1C8i
                @Override // X.InterfaceC2229711C8o
                public final void invoke() throws Throwable {
                    MetaFlow metaFlow = this.LIZ;
                    C2229621C8f c2229621C8f2 = c2229621C8f;
                    metaFlow.getClass();
                    if (MetaFlow.LJIIJ(c2229621C8f2)) {
                        MetaFlow metaFlow2 = this.LIZ;
                        C2229621C8f c2229621C8f3 = c2229621C8f;
                        metaFlow2.getClass();
                        MetaFlow.LJ(c2229621C8f3);
                        return;
                    }
                    MetaFlow metaFlow3 = this.LIZ;
                    C2229621C8f c2229621C8f4 = c2229621C8f;
                    metaFlow3.getClass();
                    MetaFlow.LJIIL(c2229621C8f4);
                }
            };
            c2229661C8j.LIZJ = new InterfaceC2229711C8o() { // from class: X.1C8l
                @Override // X.InterfaceC2229711C8o
                public final void invoke() throws Throwable {
                    MetaFlow metaFlow = this.LIZ;
                    C2229621C8f c2229621C8f2 = c2229621C8f;
                    metaFlow.getClass();
                    MetaFlow.LJIIL(c2229621C8f2);
                }
            };
            LIZJ(c2229621C8f);
            return;
        }
        if (c2229621C8f.LJIIJ) {
            LJ(c2229621C8f);
        } else {
            LJIIL(c2229621C8f);
        }
    }

    public final void LJIIIIZZ(final C2229571C8a c2229571C8a) {
        final C2229621C8f c2229621C8f = new C2229621C8f();
        LIZLLL(c2229621C8f, c2229571C8a);
        if (!LIZIZ(c2229621C8f, LIZ(c2229571C8a))) {
            InterfaceC2229701C8n interfaceC2229701C8n = c2229571C8a.LJIIJJI;
            if (interfaceC2229701C8n != null) {
                interfaceC2229701C8n.LIZ(c2229621C8f);
                return;
            }
            return;
        }
        LJIIIZ(c2229621C8f);
        if (c2229621C8f.LJIIIZ) {
            C2229661C8j c2229661C8j = c2229621C8f.LJIILLIIL;
            c2229661C8j.LIZIZ = new InterfaceC2229711C8o() { // from class: X.1C8h
                @Override // X.InterfaceC2229711C8o
                public final void invoke() {
                    MetaFlow metaFlow = this.LIZ;
                    C2229621C8f c2229621C8f2 = c2229621C8f;
                    metaFlow.getClass();
                    if (MetaFlow.LJIIJ(c2229621C8f2)) {
                        InterfaceC2229701C8n interfaceC2229701C8n2 = c2229571C8a.LJIIJJI;
                        if (interfaceC2229701C8n2 != null) {
                            interfaceC2229701C8n2.LIZIZ(c2229621C8f);
                            return;
                        }
                        return;
                    }
                    InterfaceC2229701C8n interfaceC2229701C8n3 = c2229571C8a.LJIIJJI;
                    if (interfaceC2229701C8n3 == null) {
                        return;
                    }
                    interfaceC2229701C8n3.LIZ(c2229621C8f);
                }
            };
            c2229661C8j.LIZJ = new InterfaceC2229711C8o() { // from class: X.1C8k
                @Override // X.InterfaceC2229711C8o
                public final void invoke() {
                    InterfaceC2229701C8n interfaceC2229701C8n2 = c2229571C8a.LJIIJJI;
                    if (interfaceC2229701C8n2 != null) {
                        interfaceC2229701C8n2.LIZ(c2229621C8f);
                    }
                }
            };
            LIZJ(c2229621C8f);
            return;
        }
        InterfaceC2229701C8n interfaceC2229701C8n2 = c2229571C8a.LJIIJJI;
        if (interfaceC2229701C8n2 == null) {
            return;
        }
        interfaceC2229701C8n2.LIZIZ(c2229621C8f);
    }

    public static void LJIIL(C2229621C8f c2229621C8f) throws Throwable {
        if (c2229621C8f.LJIILLIIL.LIZ != null) {
            String str = c2229621C8f.LJIIIIZZ;
            String str2 = c2229621C8f.LIZLLL;
            String str3 = c2229621C8f.LIZJ;
            JSONObject jSONObject = new JSONObject();
            File fileLIZ = C1241440iIl.LIZ(str, str2, str3);
            if (fileLIZ.exists() && !fileLIZ.isFile()) {
                FilesKt__UtilsKt.deleteRecursively(fileLIZ);
            }
            if (!fileLIZ.exists()) {
                File parentFile = fileLIZ.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                fileLIZ.createNewFile();
            }
            C1241440iIl.LIZIZ(fileLIZ, jSONObject);
        }
        C2229661C8j c2229661C8j = c2229621C8f.LJIILLIIL;
        c2229661C8j.LIZ = null;
        c2229661C8j.LIZIZ = null;
        c2229661C8j.LIZJ = null;
        BdpPool.runOnMain(new ALambdaS878S0100000_47(c2229621C8f, 70));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Throwable] */
    public static void LJIIIZ(C2229621C8f c2229621C8f) {
        FileInputStream fileInputStream;
        boolean z;
        C1241440iIl c1241440iIl = new C1241440iIl();
        File fileLIZ = C1241440iIl.LIZ(c2229621C8f.LJIIIIZZ, c2229621C8f.LIZLLL, c2229621C8f.LIZJ);
        String strOptString = null;
        if (fileLIZ.exists()) {
            fileInputStream = new FileInputStream(fileLIZ);
        } else {
            fileInputStream = null;
        }
        if (fileInputStream != null) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, null);
                    strOptString = new JSONObject(text).optString("md5");
                } finally {
                    th = th;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.met3.bas1.com.MetaHelper", "inputStreamToJsonObject", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        c2229621C8f.LJIILLIIL.LIZ = c1241440iIl;
        boolean z2 = false;
        if (!(!Intrinsics.areEqual(strOptString, c2229621C8f.LJFF)) && c2229621C8f.LJI) {
            z = false;
        } else {
            z = true;
        }
        c2229621C8f.LJIIIZ = z;
        if (z) {
            c2229621C8f.LJIIJ = false;
            return;
        }
        if (strOptString == null || strOptString.length() == 0) {
            z2 = true;
        }
        c2229621C8f.LJIIJ = !z2;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.1C8g] */
    public final void LIZJ(final C2229621C8f c2229621C8f) throws IOException {
        String canonicalPath;
        String str = c2229621C8f.LJIIIIZZ;
        String str2 = c2229621C8f.LIZLLL;
        String str3 = c2229621C8f.LIZJ;
        String str4 = c2229621C8f.LJFF;
        if (str != null && str4 != null) {
            canonicalPath = FilesKt__UtilsKt.resolve(FilesKt__UtilsKt.resolve(FilesKt__UtilsKt.resolve(new File(str), str2), str3), str4).getCanonicalPath();
        } else {
            canonicalPath = null;
        }
        String str5 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) c2229621C8f.LJ);
        if (str5 != null && canonicalPath != null) {
            c2229621C8f.LJIIJJI = new File(canonicalPath);
            if (c2229621C8f.LIZ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            String str6 = c2229621C8f.LJFF;
            final ?? r3 = new InterfaceC1792520wdb() { // from class: X.1C8g
                @Override // X.InterfaceC1792520wdb
                public final void onFail() {
                    MetaFlow metaFlow = this.LIZ;
                    InterfaceC2229711C8o interfaceC2229711C8o = c2229621C8f.LJIILLIIL.LIZJ;
                    metaFlow.getClass();
                    MetaFlow.LJIIJJI(interfaceC2229711C8o);
                }

                @Override // X.InterfaceC1792520wdb
                public final void onSuccess(File file) {
                    C2229621C8f c2229621C8f2 = c2229621C8f;
                    c2229621C8f2.LJIIL = file;
                    MetaFlow metaFlow = this.LIZ;
                    InterfaceC2229711C8o interfaceC2229711C8o = c2229621C8f2.LJIILLIIL.LIZIZ;
                    metaFlow.getClass();
                    MetaFlow.LJIIJJI(interfaceC2229711C8o);
                }
            };
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download url: ");
            sb.append(str5);
            BdpLogger.d("MetaZipDownloader", StringBuilderCache.release(sb));
            BdpDownloadFileTask bdpDownloadFileTask = new BdpDownloadFileTask();
            bdpDownloadFileTask.setUrl(str5);
            bdpDownloadFileTask.setSaveDir(canonicalPath);
            bdpDownloadFileTask.setTargetFileName("temp.zip");
            bdpDownloadFileTask.setMd5(str6);
            ((BdpDownloadFileService) BdpManager.getInst().getService(BdpDownloadFileService.class)).downloadFile(bdpDownloadFileTask, new BdpDownloadFileListener() { // from class: X.0wda
                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public final void onDownloadActions(String str7, BdpDownloadFileTask bdpDownloadFileTask2, Object obj) {
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public final void onDownloadCanceled(BdpDownloadFileTask bdpDownloadFileTask2) {
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public final void onDownloadPaused(BdpDownloadFileTask bdpDownloadFileTask2) {
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public final void onDownloadPrepared(BdpDownloadFileTask bdpDownloadFileTask2) {
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public final void onDownloadProgress(BdpDownloadFileTask bdpDownloadFileTask2, long j, long j2) {
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public final void onDownloadStart(BdpDownloadFileTask bdpDownloadFileTask2) {
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public final /* synthetic */ void onReceiveRequestLog(String str7, String str8) {
                    BdpDownloadFileListener.CC.$default$onReceiveRequestLog(this, str7, str8);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public final void onDownloadSuccess(BdpDownloadFileTask bdpDownloadFileTask2) {
                    InterfaceC1792520wdb interfaceC1792520wdb = r3;
                    if (interfaceC1792520wdb != null) {
                        Intrinsics.checkExpressionValueIsNotNull(bdpDownloadFileTask2.getMd5(), "p0.md5");
                        interfaceC1792520wdb.onSuccess(new File(bdpDownloadFileTask2.getDownloadFilePath()));
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public final void onDownloadFailed(BdpDownloadFileTask bdpDownloadFileTask2, String str7, Throwable th) {
                    InterfaceC1792520wdb interfaceC1792520wdb = r3;
                    if (interfaceC1792520wdb != null) {
                        interfaceC1792520wdb.onFail();
                    }
                }
            });
            return;
        }
        LJIIJJI(c2229621C8f.LJIILLIIL.LIZJ);
    }

    public static void LJ(C2229621C8f c2229621C8f) throws Throwable {
        String str;
        String str2 = c2229621C8f.LJIIIIZZ;
        String path = FilesKt__UtilsKt.resolve(FilesKt__UtilsKt.resolve(FilesKt__UtilsKt.resolve(new File(str2), c2229621C8f.LIZLLL), c2229621C8f.LIZJ), c2229621C8f.LJFF).getPath();
        Intrinsics.checkExpressionValueIsNotNull(path, "File(basePath).resolve(r…roupId).resolve(md5).path");
        String path2 = FilesKt__UtilsKt.resolve(new File(path), "config.json").getPath();
        Intrinsics.checkExpressionValueIsNotNull(path2, "File(dirPath).resolve(DE…LT_CONFIG_FILE_NAME).path");
        C471370ITs c471370ITs = new C471370ITs(path2, c2229621C8f.LIZIZ);
        InputStream inputStreamLIZ = C1757370viu.LIZ(path2);
        JSONArray jSONArrayOptJSONArray = null;
        if (inputStreamLIZ == null) {
            BdpLogger.w("TemplateLoader", "load config.json inputstream is fail");
        } else {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamLIZ));
                try {
                    try {
                        String text = TextStreamsKt.readText(bufferedReader);
                        CloseableKt.closeFinally(bufferedReader, null);
                        JSONObject jSONObject = new JSONObject(text);
                        String groupVersion = jSONObject.optString("version", "");
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("android");
                        if (jSONObjectOptJSONObject != null) {
                            jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("card_list");
                        }
                        HashMap map = new HashMap();
                        if (jSONArrayOptJSONArray != null) {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                if (jSONArrayOptJSONArray != null) {
                                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        String cardVersion = jSONObjectOptJSONObject2.optString("card_version", "");
                                        String id = jSONObjectOptJSONObject2.optString("card_id", "");
                                        String path3 = jSONObjectOptJSONObject2.optString("card_template_path", "");
                                        jSONObjectOptJSONObject2.optString("desc");
                                        try {
                                            jSONObjectOptJSONObject2.optBoolean("fetch_res", false);
                                            ArrayList arrayList = new ArrayList();
                                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("res_http_prefix");
                                            if (jSONArrayOptJSONArray2 != null) {
                                                try {
                                                    int length2 = jSONArrayOptJSONArray2.length();
                                                    for (int i2 = 0; i2 < length2; i2++) {
                                                        String strOptString = jSONArrayOptJSONArray2.optString(i2);
                                                        if (strOptString != null) {
                                                            arrayList.add(strOptString);
                                                        }
                                                    }
                                                } catch (Exception e) {
                                                    e = e;
                                                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.met3.bas1.tem.GroupConfig$Companion", "reagrcon", "java/lang/Exception", ProfileManager.VERSION);
                                                    BdpLogger.w("TemplateLoader", "groupConfig is null");
                                                    LJIIL(c2229621C8f);
                                                }
                                            }
                                            jSONObjectOptJSONObject2.optJSONObject(MiPushMessage.KEY_EXTRA);
                                            Intrinsics.checkExpressionValueIsNotNull(id, "id");
                                            Intrinsics.checkExpressionValueIsNotNull(cardVersion, "cardVersion");
                                            Intrinsics.checkExpressionValueIsNotNull(path3, "path");
                                            map.put(id, new C2229691C8m(path3, arrayList));
                                        } catch (Exception e2) {
                                            e = e2;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                        Intrinsics.checkExpressionValueIsNotNull(groupVersion, "groupVersion");
                        Map<String, C2229691C8m> map2 = new C1BZT(map).LIZ;
                        if (map2 != null && !map2.isEmpty()) {
                            C2229691C8m c2229691C8m = map2.get(c471370ITs.LIZIZ);
                            if (c2229691C8m != null && (str = c2229691C8m.LIZ) != null) {
                                String path4 = new File(path, str).getPath();
                                Intrinsics.checkExpressionValueIsNotNull(path4, "File(dirPath, cardPath).path");
                                InputStream inputStreamLIZ2 = C1757370viu.LIZ(path4);
                                if (inputStreamLIZ2 != null) {
                                    try {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStreamLIZ2);
                                        try {
                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                            try {
                                                ByteStreamsKt.copyTo$default(bufferedInputStream, byteArrayOutputStream, 0, 2, null);
                                                byte[] templateData = byteArrayOutputStream.toByteArray();
                                                Intrinsics.checkExpressionValueIsNotNull(templateData, "templateData");
                                                if (templateData.length == 0) {
                                                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                                                    CloseableKt.closeFinally(bufferedInputStream, null);
                                                } else {
                                                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                                                    CloseableKt.closeFinally(bufferedInputStream, null);
                                                    c2229621C8f.LJIILIIL = templateData;
                                                    c2229621C8f.LJIILJJIL = new Uri.Builder().scheme("file").path(path4).build();
                                                    if (c2229621C8f.LJIILLIIL.LIZ != null) {
                                                        String str3 = c2229621C8f.LJIIIIZZ;
                                                        String str4 = c2229621C8f.LIZLLL;
                                                        String str5 = c2229621C8f.LIZJ;
                                                        String str6 = c2229621C8f.LJFF;
                                                        JSONObject jSONObject2 = new JSONObject();
                                                        jSONObject2.put("md5", str6);
                                                        File fileLIZ = C1241440iIl.LIZ(str3, str4, str5);
                                                        if (fileLIZ.exists() && !fileLIZ.isFile()) {
                                                            FilesKt__UtilsKt.deleteRecursively(fileLIZ);
                                                        }
                                                        if (!fileLIZ.exists()) {
                                                            File parentFile = fileLIZ.getParentFile();
                                                            if (parentFile != null) {
                                                                parentFile.mkdirs();
                                                            }
                                                            fileLIZ.createNewFile();
                                                        }
                                                        C1241440iIl.LIZIZ(fileLIZ, jSONObject2);
                                                    }
                                                    C2229661C8j c2229661C8j = c2229621C8f.LJIILLIIL;
                                                    c2229661C8j.LIZ = null;
                                                    c2229661C8j.LIZIZ = null;
                                                    c2229661C8j.LIZJ = null;
                                                    BdpPool.runOnMain(new ALambdaS878S0100000_47(c2229621C8f, 69));
                                                    return;
                                                }
                                            } finally {
                                                th = th;
                                            }
                                        } finally {
                                            th = th;
                                        }
                                    } catch (Exception e3) {
                                        CatcherTrace.reportThrowable(e3, "c.b.bd.ap.one1.met3.bas1.com.MetaHelper", "getDataByInputStream", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                                LJIIL(c2229621C8f);
                                return;
                            }
                        } else {
                            BdpLogger.w("TemplateLoader", "cardConfigs is null or empty");
                        }
                    } catch (Exception e4) {
                        e = e4;
                    }
                } finally {
                    th = th;
                }
            } catch (Exception e5) {
                e = e5;
            }
        }
        LJIIL(c2229621C8f);
    }

    public static void LIZLLL(C2229621C8f c2229621C8f, C2229571C8a c2229571C8a) {
        String str;
        Context context = c2229571C8a.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        c2229621C8f.LIZ = context;
        c2229621C8f.LIZJ = c2229571C8a.LIZIZ;
        c2229621C8f.LIZIZ = c2229571C8a.LIZJ;
        if (c2229571C8a.LJ) {
            str = "cards";
        } else {
            str = "groups";
        }
        c2229621C8f.LIZLLL = str;
        c2229621C8f.LJIIIIZZ = c2229571C8a.LJIIJ;
        c2229621C8f.LJI = Intrinsics.areEqual(c2229571C8a.LJFF, "current");
        c2229621C8f.LJIILL = c2229571C8a.LJIIJJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b1  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.0b5O] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0b5O] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(X.C2229621C8f r20, X.C19HV r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.onecard.meta.basic.flow.MetaFlow.LIZIZ(X.1C8f, X.19HV):boolean");
    }
}
