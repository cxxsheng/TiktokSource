package com.bytedance.libcore.network;

import X.C1272790j7K;
import X.C1273100j7p;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.datastore.GenUploadInfoReq;
import com.bytedance.libcore.datastore.GenUploadInfoRes;
import com.bytedance.libcore.datastore.RecordFileReq;
import com.bytedance.libcore.datastore.RecordFileRes;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: classes21.dex */
public interface IFileApi {
    public static final Companion LIZ = Companion.LIZ;

    @Headers({"Content-Type: application/json"})
    @POST("/perf/api/v1/uploadInfo")
    Call<String> getUploadInfo(@Body RequestBody requestBody, @HeaderList List<Header> list);

    @Headers({"Content-Type: application/json"})
    @POST("/perf/api/v1/file")
    Call<String> reportFile(@Body RequestBody requestBody, @HeaderList List<Header> list);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ;
        public static final /* synthetic */ KProperty<Object>[] LIZIZ;
        public static final Lazy<IFileApi> LIZJ;
        public static final Gson LIZLLL;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "api", "getApi()Lcom/bytedance/libcore/network/IFileApi;");
            Reflection.property1(propertyReference1Impl);
            LIZIZ = new KProperty[]{propertyReference1Impl};
            LIZ = new Companion();
            LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(141));
            LIZLLL = new Gson();
        }

        public static GenUploadInfoRes LIZ(int i, String extra) {
            String strBody;
            Call<String> uploadInfo;
            SsResponse<String> ssResponseExecute;
            Intrinsics.checkNotNullParameter(extra, "extra");
            try {
                C1273100j7p c1273100j7p = C1273100j7p.LIZ;
                c1273100j7p.log("ScalpelNetworkFile", "getUploadInfo start");
                GenUploadInfoReq genUploadInfoReq = new GenUploadInfoReq();
                genUploadInfoReq.setType(i);
                genUploadInfoReq.setExtra(extra);
                MediaType mediaType = MediaType.parse("Content-Type, application/json");
                Gson gson = LIZLLL;
                RequestBody requestBodyCreate = RequestBody.create(mediaType, gson.toJson(genUploadInfoReq));
                IFileApi value = LIZJ.getValue();
                if (value == null || (uploadInfo = value.getUploadInfo(requestBodyCreate, C1272790j7K.LIZ())) == null || (ssResponseExecute = uploadInfo.execute()) == null || (strBody = ssResponseExecute.body()) == null) {
                    strBody = "";
                }
                String msg = "getUploadInfo " + genUploadInfoReq.getExtra() + ' ' + strBody;
                Intrinsics.checkNotNullParameter(msg, "msg");
                SAppContext.LIZ.isDebug();
                c1273100j7p.log("ScalpelNetworkFile", "getUploadInfo end");
                return (GenUploadInfoRes) gson.fromJson(strBody, GenUploadInfoRes.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lib.n.IFileApi$Companion", "getUploadInfo", "java/lang/Exception", ProfileManager.VERSION);
                C1273100j7p c1273100j7p2 = C1273100j7p.LIZ;
                c1273100j7p2.log("ScalpelNetworkFile", "getUploadInfo error");
                c1273100j7p2.log("ScalpelNetworkFile", e);
                return null;
            }
        }

        public static RecordFileRes LIZIZ(int i, String str, String extra, boolean z) {
            int i2;
            Call<String> callReportFile;
            SsResponse<String> ssResponseExecute;
            String strBody;
            Intrinsics.checkNotNullParameter(extra, "extra");
            try {
                C1273100j7p c1273100j7p = C1273100j7p.LIZ;
                c1273100j7p.log("ScalpelNetworkFile", "reportFileUpload start");
                RecordFileReq recordFileReq = new RecordFileReq();
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                recordFileReq.setProjectId(str);
                recordFileReq.setType(i);
                recordFileReq.setExtra(extra);
                if (z) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                recordFileReq.setFromRecord(i2);
                MediaType mediaType = MediaType.parse("Content-Type, application/json");
                Gson gson = LIZLLL;
                RequestBody requestBodyCreate = RequestBody.create(mediaType, gson.toJson(recordFileReq));
                IFileApi value = LIZJ.getValue();
                if (value != null && (callReportFile = value.reportFile(requestBodyCreate, C1272790j7K.LIZ())) != null && (ssResponseExecute = callReportFile.execute()) != null && (strBody = ssResponseExecute.body()) != null) {
                    str2 = strBody;
                }
                c1273100j7p.log("ScalpelNetworkFile", "reportFileUpload end");
                return (RecordFileRes) gson.fromJson(str2, RecordFileRes.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lib.n.IFileApi$Companion", "reportFileUpload", "java/lang/Exception", ProfileManager.VERSION);
                C1273100j7p c1273100j7p2 = C1273100j7p.LIZ;
                c1273100j7p2.log("ScalpelNetworkFile", "reportFileUpload error");
                c1273100j7p2.log("ScalpelNetworkFile", e);
                return null;
            }
        }
    }
}
