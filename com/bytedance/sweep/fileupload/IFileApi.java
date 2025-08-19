package com.bytedance.sweep.fileupload;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.Gson;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import okhttp3.RequestBody;

/* loaded from: classes21.dex */
public interface IFileApi {
    public static final Companion LIZ = Companion.LIZ;

    @Headers({"Content-Type: application/json"})
    @POST("/sweep/api/v1/uploadInfo")
    Call<String> getUploadInfo(@Body RequestBody requestBody, @HeaderList List<Header> list);

    @Headers({"Content-Type: application/json"})
    @POST("/sweep/api/v1/file")
    Call<String> reportFile(@Body RequestBody requestBody, @HeaderList List<Header> list);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ;
        public static final /* synthetic */ KProperty<Object>[] LIZIZ;
        public static final Lazy<IFileApi> LIZJ;
        public static final Gson LIZLLL;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "api", "getApi()Lcom/bytedance/sweep/fileupload/IFileApi;");
            Reflection.property1(propertyReference1Impl);
            LIZIZ = new KProperty[]{propertyReference1Impl};
            LIZ = new Companion();
            LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(282));
            LIZLLL = new Gson();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static com.bytedance.sweep.fileupload.RecordFileRes LIZIZ(com.bytedance.sweep.fileupload.RecordFileReq r6) {
            /*
                java.lang.String r0 = "req"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                r5 = 0
                java.lang.String r0 = "Content-Type, application/json"
                okhttp3.MediaType r1 = okhttp3.MediaType.parse(r0)     // Catch: java.lang.Exception -> L4e
                com.google.gson.Gson r3 = com.bytedance.sweep.fileupload.IFileApi.Companion.LIZLLL     // Catch: java.lang.Exception -> L4e
                java.lang.String r0 = r3.toJson(r6)     // Catch: java.lang.Exception -> L4e
                okhttp3.RequestBody r2 = okhttp3.RequestBody.create(r1, r0)     // Catch: java.lang.Exception -> L4e
                kotlin.Lazy<com.bytedance.sweep.fileupload.IFileApi> r0 = com.bytedance.sweep.fileupload.IFileApi.Companion.LIZJ     // Catch: java.lang.Exception -> L4e
                java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Exception -> L4e
                com.bytedance.sweep.fileupload.IFileApi r1 = (com.bytedance.sweep.fileupload.IFileApi) r1     // Catch: java.lang.Exception -> L4e
                if (r1 == 0) goto L43
                X.0j9f r0 = X.C1274240j9f.LIZ     // Catch: java.lang.Exception -> L4e
                r0.getClass()     // Catch: java.lang.Exception -> L4e
                X.0isE r0 = X.C1274240j9f.LIZJ     // Catch: java.lang.Exception -> L4e
                if (r0 != 0) goto L2b
                r0 = r5
                goto L2f
            L2b:
                java.util.List r0 = r0.LIZ()     // Catch: java.lang.Exception -> L4e
            L2f:
                com.bytedance.retrofit2.Call r0 = r1.reportFile(r2, r0)     // Catch: java.lang.Exception -> L4e
                if (r0 == 0) goto L43
                com.bytedance.retrofit2.SsResponse r0 = r0.execute()     // Catch: java.lang.Exception -> L4e
                if (r0 == 0) goto L43
                java.lang.Object r1 = r0.body()     // Catch: java.lang.Exception -> L4e
                java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L4e
                if (r1 != 0) goto L45
            L43:
                java.lang.String r1 = ""
            L45:
                java.lang.Class<com.bytedance.sweep.fileupload.RecordFileRes> r0 = com.bytedance.sweep.fileupload.RecordFileRes.class
                java.lang.Object r0 = r3.fromJson(r1, r0)     // Catch: java.lang.Exception -> L4e
                com.bytedance.sweep.fileupload.RecordFileRes r0 = (com.bytedance.sweep.fileupload.RecordFileRes) r0     // Catch: java.lang.Exception -> L4e
                return r0
            L4e:
                r4 = move-exception
                java.lang.String r3 = "c.b.sw.fileupload.IFileApi$Companion"
                java.lang.String r2 = "reportFileUpload"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sweep.fileupload.IFileApi.Companion.LIZIZ(com.bytedance.sweep.fileupload.RecordFileReq):com.bytedance.sweep.fileupload.RecordFileRes");
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static com.bytedance.sweep.fileupload.GenUploadInfoRes LIZ(int r6, java.lang.String r7) {
            /*
                java.lang.String r0 = "extra"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                r5 = 0
                com.bytedance.sweep.fileupload.GenUploadInfoReq r2 = new com.bytedance.sweep.fileupload.GenUploadInfoReq     // Catch: java.lang.Exception -> L59
                r2.<init>()     // Catch: java.lang.Exception -> L59
                r2.setType(r6)     // Catch: java.lang.Exception -> L59
                r2.setExtra(r7)     // Catch: java.lang.Exception -> L59
                java.lang.String r0 = "Content-Type, application/json"
                okhttp3.MediaType r1 = okhttp3.MediaType.parse(r0)     // Catch: java.lang.Exception -> L59
                com.google.gson.Gson r3 = com.bytedance.sweep.fileupload.IFileApi.Companion.LIZLLL     // Catch: java.lang.Exception -> L59
                java.lang.String r0 = r3.toJson(r2)     // Catch: java.lang.Exception -> L59
                okhttp3.RequestBody r2 = okhttp3.RequestBody.create(r1, r0)     // Catch: java.lang.Exception -> L59
                kotlin.Lazy<com.bytedance.sweep.fileupload.IFileApi> r0 = com.bytedance.sweep.fileupload.IFileApi.Companion.LIZJ     // Catch: java.lang.Exception -> L59
                java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Exception -> L59
                com.bytedance.sweep.fileupload.IFileApi r1 = (com.bytedance.sweep.fileupload.IFileApi) r1     // Catch: java.lang.Exception -> L59
                if (r1 == 0) goto L4e
                X.0j9f r0 = X.C1274240j9f.LIZ     // Catch: java.lang.Exception -> L59
                r0.getClass()     // Catch: java.lang.Exception -> L59
                X.0isE r0 = X.C1274240j9f.LIZJ     // Catch: java.lang.Exception -> L59
                if (r0 != 0) goto L36
                r0 = r5
                goto L3a
            L36:
                java.util.List r0 = r0.LIZ()     // Catch: java.lang.Exception -> L59
            L3a:
                com.bytedance.retrofit2.Call r0 = r1.getUploadInfo(r2, r0)     // Catch: java.lang.Exception -> L59
                if (r0 == 0) goto L4e
                com.bytedance.retrofit2.SsResponse r0 = r0.execute()     // Catch: java.lang.Exception -> L59
                if (r0 == 0) goto L4e
                java.lang.Object r1 = r0.body()     // Catch: java.lang.Exception -> L59
                java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L59
                if (r1 != 0) goto L50
            L4e:
                java.lang.String r1 = ""
            L50:
                java.lang.Class<com.bytedance.sweep.fileupload.GenUploadInfoRes> r0 = com.bytedance.sweep.fileupload.GenUploadInfoRes.class
                java.lang.Object r0 = r3.fromJson(r1, r0)     // Catch: java.lang.Exception -> L59
                com.bytedance.sweep.fileupload.GenUploadInfoRes r0 = (com.bytedance.sweep.fileupload.GenUploadInfoRes) r0     // Catch: java.lang.Exception -> L59
                return r0
            L59:
                r4 = move-exception
                java.lang.String r3 = "c.b.sw.fileupload.IFileApi$Companion"
                java.lang.String r2 = "getUploadInfo"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sweep.fileupload.IFileApi.Companion.LIZ(int, java.lang.String):com.bytedance.sweep.fileupload.GenUploadInfoRes");
        }
    }
}
