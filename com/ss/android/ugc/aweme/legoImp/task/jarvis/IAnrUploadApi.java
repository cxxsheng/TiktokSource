package com.ss.android.ugc.aweme.legoImp.task.jarvis;

import X.C0I85;
import Y.AConsumerS114S0100000_27;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Part;
import io.reactivex.Observable;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS24S0000100_19;
import kotlin.jvm.internal.ALambdaS27S0000100_27;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.Okio;
import okio.Source;

/* loaded from: classes21.dex */
public interface IAnrUploadApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Function0<String> LIZIZ = AFLambdaS325S0000000_27.get$arr$(1259);
        public static final Lazy<IAnrUploadApi> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1258));
    }

    @Multipart
    @POST("/explore/api/v1/anr")
    Observable<String> reportAnr(@Part("anr_data") RequestBody requestBody, @Part("params") RequestBody requestBody2);

    @Multipart
    @POST("/explore/api/v1/anr")
    Observable<String> reportAnrWithFile(@Part("zip_file\"; filename=\"file.zip") RequestBody requestBody, @Part("anr_data") RequestBody requestBody2, @Part("params") RequestBody requestBody3);

    /* renamed from: com.ss.android.ugc.aweme.legoImp.task.jarvis.IAnrUploadApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            Companion companion = IAnrUploadApi.LIZ;
        }

        @JvmStatic
        public static void reportAnr(final File file, String json, String params, final long j) {
            IAnrUploadApi.LIZ.getClass();
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(params, "params");
            if (file.exists()) {
                IAnrUploadApi value = Companion.LIZJ.getValue();
                if (value != null) {
                    final MediaType FORM = MultipartBody.FORM;
                    Intrinsics.checkNotNullExpressionValue(FORM, "FORM");
                    RequestBody requestBody = new RequestBody() { // from class: X.0jbu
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
                                    long j2 = 2048;
                                    for (long j3 = source.read(buffer, j2); j3 != -1; j3 = source.read(buffer, j2)) {
                                        sink.write(buffer, j3);
                                    }
                                    sink.flush();
                                    CloseableKt.closeFinally(source, null);
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.ja.IAnrUploadApi$Companion$createCustomRequestBody$1", "wrt", "java/lang/Throwable", ProfileManager.VERSION);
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.ja.IAnrUploadApi$Companion$createCustomRequestBody$1", "wrt", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                    RequestBody requestBodyCreate = RequestBody.create(FORM, json);
                    Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
                    RequestBody requestBodyCreate2 = RequestBody.create(FORM, params);
                    Intrinsics.checkNotNullExpressionValue(requestBodyCreate2, "create(...)");
                    Observable<String> observableReportAnrWithFile = value.reportAnrWithFile(requestBody, requestBodyCreate, requestBodyCreate2);
                    if (observableReportAnrWithFile != null) {
                        observableReportAnrWithFile.subscribe(new AConsumerS114S0100000_27((Function1) new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.legoImp.task.jarvis.IAnrUploadApi$Companion$reportAnr$dispose$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                                C0I85.LIZ(file);
                                return Unit.INSTANCE;
                            }
                        }, 59), new AConsumerS114S0100000_27((Function1) new ALambdaS24S0000100_19(j, 6), 59));
                        return;
                    }
                    return;
                }
                return;
            }
            IAnrUploadApi value2 = Companion.LIZJ.getValue();
            if (value2 == null) {
                return;
            }
            MediaType mediaType = MultipartBody.FORM;
            RequestBody requestBodyCreate3 = RequestBody.create(mediaType, json);
            Intrinsics.checkNotNullExpressionValue(requestBodyCreate3, "create(...)");
            RequestBody requestBodyCreate4 = RequestBody.create(mediaType, params);
            Intrinsics.checkNotNullExpressionValue(requestBodyCreate4, "create(...)");
            Observable<String> observableReportAnr = value2.reportAnr(requestBodyCreate3, requestBodyCreate4);
            if (observableReportAnr == null) {
                return;
            }
            observableReportAnr.subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS27S0000100_27(j, 0), 59), new AConsumerS114S0100000_27((Function1) new ALambdaS24S0000100_19(j, 7), 59));
        }
    }
}
