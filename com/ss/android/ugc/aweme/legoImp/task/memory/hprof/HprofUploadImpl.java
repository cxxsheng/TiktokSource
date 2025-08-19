package com.ss.android.ugc.aweme.legoImp.task.memory.hprof;

import X.C0HQ2;
import X.C1031260cpl;
import X.C1262970irU;
import X.C1263230iru;
import X.C1263250irw;
import Y.AConsumerS114S0100000_27;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.tailor.Tailor;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.legoImp.task.memory.hprof.HprofUploadImpl;
import com.ss.android.ugc.aweme.rig.RigServiceImpl;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS36S0200100_27;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;
import okio.BufferedSink;
import okio.Okio;
import okio.Source;

/* loaded from: classes21.dex */
public final class HprofUploadImpl {
    public static final Companion LIZ = new Companion();
    public static final ThreadPoolExecutor LIZIZ;
    public static final AtomicInteger LIZJ;

    public interface SlardarApi {
        @POST("/monitor/collect/c/mom_dump_collect")
        Observable<String> uploadHprof(@Body RequestBody requestBody);
    }

    static {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1);
        Intrinsics.checkNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool, "null cannot be cast to non-null type java.util.concurrent.ThreadPoolExecutor");
        LIZIZ = (ThreadPoolExecutor) executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool;
        LIZJ = new AtomicInteger(0);
    }

    public static final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:36:0x00ce  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static kotlin.Triple LIZ(java.io.File r13) {
            /*
                java.lang.String r9 = "1"
                java.lang.String r8 = "java/lang/Throwable"
                java.lang.String r7 = "chdumdir"
                java.lang.String r6 = "c.s.a.u.aw.le.ta.mem.hpr.hpr2"
                java.lang.String r0 = X.C1262970irU.LIZ
                java.lang.String r0 = "dir"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                java.io.File r5 = new java.io.File
                java.lang.String r0 = "dump.hprof"
                r5.<init>(r13, r0)
                java.io.File r1 = new java.io.File
                java.lang.String r0 = X.C1262970irU.LIZ
                r1.<init>(r13, r0)
                r1.exists()
                boolean r0 = r5.exists()
                r4 = 0
                if (r0 != 0) goto L28
                return r4
            L28:
                long r10 = r5.length()
                r1 = 0
                int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
                if (r0 != 0) goto L33
                return r4
            L33:
                java.io.File r10 = new java.io.File
                java.lang.String r0 = X.C1262970irU.LIZIZ
                r10.<init>(r13, r0)
                boolean r0 = r10.exists()
                java.lang.String r3 = ""
                if (r0 == 0) goto Ld4
                r12 = 1
                java.lang.String r3 = kotlin.io.FilesKt.readText$default(r10, r4, r12, r4)     // Catch: java.lang.Throwable -> Lbf
                com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Throwable -> Lbf
                java.lang.Class<X.0irw> r0 = X.C1263250irw.class
                java.lang.Object r2 = r1.fromJson(r3, r0)     // Catch: java.lang.Throwable -> Lbf
                X.0irw r2 = (X.C1263250irw) r2     // Catch: java.lang.Throwable -> Lbf
                int r0 = r2.LIZLLL()     // Catch: java.lang.Throwable -> Lc2
                int r0 = r0 + 1
                r2.LJIIL(r0)     // Catch: java.lang.Throwable -> Lc2
                java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> La5
                java.lang.String r0 = X.C1262970irU.LIZJ     // Catch: java.lang.Throwable -> La5
                r1.<init>(r13, r0)     // Catch: java.lang.Throwable -> La5
                boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> La5
                if (r0 == 0) goto La9
                com.google.gson.Gson r11 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Throwable -> La5
                java.lang.String r1 = kotlin.io.FilesKt.readText$default(r1, r4, r12, r4)     // Catch: java.lang.Throwable -> La5
                java.lang.Class<X.0irv> r0 = X.C1263240irv.class
                java.lang.Object r11 = r11.fromJson(r1, r0)     // Catch: java.lang.Throwable -> La5
                X.0irv r11 = (X.C1263240irv) r11     // Catch: java.lang.Throwable -> La5
                java.util.Map r0 = r11.LIZ()     // Catch: java.lang.Throwable -> La5
                if (r0 == 0) goto La9
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> La5
                if (r0 != 0) goto La9
                java.util.Map r0 = r2.LIZIZ()     // Catch: java.lang.Throwable -> La5
                if (r0 != 0) goto L93
                java.util.Map r0 = r11.LIZ()     // Catch: java.lang.Throwable -> La5
                r2.LJIIIIZZ(r0)     // Catch: java.lang.Throwable -> La5
                goto La9
            L93:
                java.util.Map r1 = r2.LIZIZ()     // Catch: java.lang.Throwable -> La5
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> La5
                java.util.Map r0 = r11.LIZ()     // Catch: java.lang.Throwable -> La5
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> La5
                r1.putAll(r0)     // Catch: java.lang.Throwable -> La5
                goto La9
            La5:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> Lc2
            La9:
                com.google.gson.Gson r0 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Throwable -> Lc2
                java.lang.String r1 = r0.toJson(r2)     // Catch: java.lang.Throwable -> Lc2
                java.lang.String r0 = "toJson(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> Lc2
                r0 = 2
                kotlin.io.FilesKt.writeText$default(r10, r1, r4, r0, r4)     // Catch: java.lang.Throwable -> Lbc
                r3 = r1
                goto Lc8
            Lbc:
                r0 = move-exception
                r3 = r1
                goto Lc3
            Lbf:
                r0 = move-exception
                r2 = r4
                goto Lc3
            Lc2:
                r0 = move-exception
            Lc3:
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)
                if (r2 == 0) goto Ld4
            Lc8:
                boolean r0 = r2.LJ()
                if (r0 == 0) goto Ld4
                kotlin.Triple r0 = new kotlin.Triple
                r0.<init>(r5, r3, r2)
                return r0
            Ld4:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.task.memory.hprof.HprofUploadImpl.Companion.LIZ(java.io.File):kotlin.Triple");
        }

        @Deprecated(message = "")
        @JvmStatic
        public final synchronized void LIZIZ(final Context context, final boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            HprofUploadImpl.LIZIZ.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.legoImp.task.memory.hprof.HprofUploadImpl$Companion$tryUploadHprof$1
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r1v10, types: [X.0iru] */
                @Override // java.lang.Runnable
                public final void run() {
                    Unit unit;
                    File[] fileArrListFiles;
                    AtomicInteger atomicInteger = HprofUploadImpl.LIZJ;
                    if (atomicInteger.get() != 0) {
                        return;
                    }
                    atomicInteger.incrementAndGet();
                    HprofUploadImpl.Companion companion = HprofUploadImpl.LIZ;
                    Context context2 = context;
                    boolean z2 = z;
                    try {
                        C1031260cpl.LIZ(2, -1L, "", null);
                        String str = C1262970irU.LIZ;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context2).getAbsolutePath());
                        sb.append('/');
                        sb.append("liko");
                        File fileLIZJ = FileUtils.LIZJ(StringBuilderCache.release(sb), false);
                        if (fileLIZJ != null && (fileArrListFiles = fileLIZJ.listFiles()) != null) {
                            for (final File dir : fileArrListFiles) {
                                C1031260cpl.LIZ(3, -1L, "", null);
                                Intrinsics.checkNotNull(dir);
                                final Triple tripleLIZ = HprofUploadImpl.Companion.LIZ(dir);
                                if (tripleLIZ == null) {
                                    com.ss.android.ugc.tools.utils.FileUtils.LJIIZILJ(dir);
                                } else {
                                    C1031260cpl.LIZ(4, -1L, ((C1263250irw) tripleLIZ.getThird()).LIZJ(), null);
                                    String str2 = C1262970irU.LIZ;
                                    Intrinsics.checkNotNullParameter(dir, "dir");
                                    File file = new File(dir, ".mini.hprof");
                                    if (file.exists()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                    }
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    C1031260cpl.LIZ(5, -1L, ((C1263250irw) tripleLIZ.getThird()).LIZJ(), null);
                                    if (!Tailor.isHprofValid(((File) tripleLIZ.getFirst()).getAbsolutePath())) {
                                        com.ss.android.ugc.tools.utils.FileUtils.LJIIZILJ(dir);
                                    } else {
                                        Tailor.tailorHprof(((File) tripleLIZ.getFirst()).getAbsolutePath(), file.getAbsolutePath());
                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                        C1031260cpl.LIZ(6, jCurrentTimeMillis2 - jCurrentTimeMillis, ((C1263250irw) tripleLIZ.getThird()).LIZJ(), null);
                                        File file2 = new File(dir, C1262970irU.LIZLLL);
                                        if (file2.exists()) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                        }
                                        C1031260cpl.LIZ(7, -1L, ((C1263250irw) tripleLIZ.getThird()).LIZJ(), null);
                                        String absolutePath = dir.getAbsolutePath();
                                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                        String name = file2.getName();
                                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                        C0HQ2.LJFF(absolutePath, name, CollectionsKt__CollectionsJVMKt.listOf(file.getAbsolutePath()));
                                        final long jCurrentTimeMillis3 = System.currentTimeMillis();
                                        long j = jCurrentTimeMillis3 - jCurrentTimeMillis2;
                                        C1031260cpl.LIZ(8, j, ((C1263250irw) tripleLIZ.getThird()).LIZJ(), null);
                                        if (file2.exists()) {
                                            HprofUploadImpl.LIZJ.incrementAndGet();
                                            C1031260cpl.LIZ(9, j, ((C1263250irw) tripleLIZ.getThird()).LIZJ(), null);
                                            if (!z2 && TextUtils.equals(((C1263250irw) tripleLIZ.getThird()).LIZJ(), "oom")) {
                                                HprofUploadImpl.Companion.LIZJ(file2, new Callback() { // from class: X.0iru
                                                    @Override // okhttp3.Callback
                                                    public final void onFailure(Call call, IOException iOException) {
                                                        HprofUploadImpl.LIZJ.decrementAndGet();
                                                        C1031260cpl.LIZ(11, System.currentTimeMillis() - jCurrentTimeMillis3, tripleLIZ.getThird().LIZJ(), null);
                                                    }

                                                    @Override // okhttp3.Callback
                                                    public final void onResponse(Call call, Response response) {
                                                        HprofUploadImpl.LIZJ.decrementAndGet();
                                                        C1031260cpl.LIZ(10, System.currentTimeMillis() - jCurrentTimeMillis3, tripleLIZ.getThird().LIZJ(), null);
                                                        com.ss.android.ugc.tools.utils.FileUtils.LJIIZILJ(dir);
                                                    }
                                                }, ((C1263250irw) tripleLIZ.getThird()).LIZ());
                                            } else {
                                                RigServiceImpl.LIZLLL().LIZIZ(file2, (String) tripleLIZ.getSecond(), 2).observeOn(Schedulers.io()).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS36S0200100_27(tripleLIZ, (Triple<? extends File, String, C1263250irw>) jCurrentTimeMillis3, (long) dir, (File) 2), 60), new AConsumerS114S0100000_27((Function1) new ALambdaS911S0100000_27(dir, 57), 60));
                                            }
                                        }
                                    }
                                }
                            }
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.mem.hpr.HprofUploadImpl$Companion$tryUploadHprof$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    HprofUploadImpl.LIZJ.decrementAndGet();
                }
            });
        }

        public static void LIZJ(final File file, C1263230iru c1263230iru, Map map) {
            if (map == null) {
                return;
            }
            MultipartBody.Builder builder = new MultipartBody.Builder();
            final MediaType FORM = MultipartBody.FORM;
            builder.setType(FORM);
            HttpUrl httpUrl = HttpUrl.parse("https://i.snssdk.com/monitor/collect/c/mom_dump_collect");
            if (file.exists() && file.length() != 0 && httpUrl != null) {
                final String str = "memory_object_monitor";
                final long jCurrentTimeMillis = System.currentTimeMillis();
                Object obj = new Object(str, jCurrentTimeMillis) { // from class: X.01VP

                    @SerializedName("event_type")
                    public final String LIZ;

                    @SerializedName("timestamp")
                    public final long LIZIZ;

                    public final Object[] LIZ() {
                        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
                    }

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (obj2 instanceof C01VP) {
                            return CheckNpe.checkEqual(((C01VP) obj2).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("DataBean:%s,%s", LIZ());
                    }

                    {
                        this.LIZ = str;
                        this.LIZIZ = jCurrentTimeMillis;
                    }
                };
                final String str2 = (String) map.get("aid");
                final String str3 = (String) map.get("channel");
                final String str4 = (String) map.get("device_id");
                final String str5 = (String) map.get(Constants.EXTRA_KEY_APP_VERSION);
                final String str6 = (String) map.get("update_version_code");
                final String str7 = (String) map.get("current_update_version_code");
                final String str8 = (String) map.get("os_version");
                final String str9 = (String) map.get("os_api");
                final String str10 = (String) map.get("device_model");
                final String str11 = (String) map.get("device_brand");
                final String str12 = (String) map.get("device_manufacturer");
                final String str13 = (String) map.get("process_name");
                final String str14 = (String) map.get("version_name");
                final String str15 = (String) map.get("version_code");
                final String str16 = (String) map.get("region");
                final String str17 = "Android";
                final String str18 = "android";
                final String strValueOf = String.valueOf(System.currentTimeMillis());
                final String strValueOf2 = String.valueOf(System.currentTimeMillis());
                final String str19 = (String) map.get("release_build");
                Object obj2 = new Object(str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, strValueOf, strValueOf2, str19) { // from class: X.0HSm

                    @SerializedName("aid")
                    public final String LIZ;

                    @SerializedName("channel")
                    public final String LIZIZ;

                    @SerializedName("device_id")
                    public final String LIZJ;

                    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
                    public final String LIZLLL;

                    @SerializedName("update_version_code")
                    public final String LJ;

                    @SerializedName("current_update_version_code")
                    public final String LJFF;

                    @SerializedName("os_version")
                    public final String LJI;

                    @SerializedName("os_api")
                    public final String LJII;

                    @SerializedName("device_model")
                    public final String LJIIIIZZ;

                    @SerializedName("device_brand")
                    public final String LJIIIZ;

                    @SerializedName("device_manufacturer")
                    public final String LJIIJ;

                    @SerializedName("process_name")
                    public final String LJIIJJI;

                    @SerializedName("version_name")
                    public final String LJIIL;

                    @SerializedName("version_code")
                    public final String LJIILIIL;

                    @SerializedName("region")
                    public final String LJIILJJIL;

                    @SerializedName("os")
                    public final String LJIILL;

                    @SerializedName("device_platform")
                    public final String LJIILLIIL;

                    @SerializedName("sid")
                    public final String LJIIZILJ;

                    @SerializedName("config_time")
                    public final String LJIJ;

                    @SerializedName("release_build")
                    public final String LJIJI;

                    public final Object[] LIZ() {
                        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ, this.LJIJI};
                    }

                    public final boolean equals(Object obj3) {
                        if (this == obj3) {
                            return true;
                        }
                        if (obj3 instanceof C445570HSm) {
                            return CheckNpe.checkEqual(((C445570HSm) obj3).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("HeaderBean:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
                    }

                    {
                        this.LIZ = str2;
                        this.LIZIZ = str3;
                        this.LIZJ = str4;
                        this.LIZLLL = str5;
                        this.LJ = str6;
                        this.LJFF = str7;
                        this.LJI = str8;
                        this.LJII = str9;
                        this.LJIIIIZZ = str10;
                        this.LJIIIZ = str11;
                        this.LJIIJ = str12;
                        this.LJIIJJI = str13;
                        this.LJIIL = str14;
                        this.LJIILIIL = str15;
                        this.LJIILJJIL = str16;
                        this.LJIILL = str17;
                        this.LJIILLIIL = str18;
                        this.LJIIZILJ = strValueOf;
                        this.LJIJ = strValueOf2;
                        this.LJIJI = str19;
                    }
                };
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(FORM, "FORM");
                builder.addFormDataPart("file", name, new RequestBody() { // from class: X.0jbt
                    @Override // okhttp3.RequestBody
                    public final MediaType contentType() {
                        return FORM;
                    }

                    @Override // okhttp3.RequestBody
                    public final long contentLength() {
                        return file.length();
                    }

                    @Override // okhttp3.RequestBody
                    public final void writeTo(BufferedSink sink) throws Throwable {
                        Intrinsics.checkNotNullParameter(sink, "sink");
                        try {
                            Source source = Okio.source(file);
                            try {
                                Buffer buffer = new Buffer();
                                long j = 2048;
                                for (long j2 = source.read(buffer, j); j2 != -1; j2 = source.read(buffer, j)) {
                                    sink.write(buffer, j2);
                                }
                                sink.flush();
                                CloseableKt.closeFinally(source, null);
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.mem.hpr.HprofUploadImpl$Companion$createCustomRequestBody$1", "wrt", "java/lang/Throwable", ProfileManager.VERSION);
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        CloseableKt.closeFinally(source, th);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    th = null;
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.mem.hpr.HprofUploadImpl$Companion$createCustomRequestBody$1", "wrt", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                });
                builder.addFormDataPart("header", GsonProtectorUtils.toJson(new Gson(), obj2));
                builder.addFormDataPart("data", GsonProtectorUtils.toJson(new Gson(), obj));
                MultipartBody multipartBodyBuild = builder.build();
                SlardarApi slardarApi = (SlardarApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://i.snssdk.com/").build().create(SlardarApi.class);
                Intrinsics.checkNotNull(multipartBodyBuild);
                slardarApi.uploadHprof(multipartBodyBuild).subscribeOn(Schedulers.io()).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS911S0100000_27(c1263230iru, 58), 60), new AConsumerS114S0100000_27((Function1) new ALambdaS911S0100000_27(c1263230iru, 59), 60));
            }
        }
    }
}
