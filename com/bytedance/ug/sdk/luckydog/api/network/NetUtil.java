package com.bytedance.ug.sdk.luckydog.api.network;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.AppExtraConfig;
import com.bytedance.ug.sdk.luckydog.tokenunion.TokenUnionSDK;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class NetUtil {
    public static final Map<String, Retrofit> LIZ = new ConcurrentHashMap();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static void LIZJ() {
        AtomicBoolean atomicBoolean = LIZIZ;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.compareAndSet(false, true);
        RetrofitUtils.addInterceptor(new LuckyDogCookieInterceptor());
        RetrofitUtils.addInterceptor(new LuckyDogTimeInterceptor());
        AppExtraConfig appExtraConfig = LuckyDogApiConfigManager.INSTANCE.getAppExtraConfig();
        if (appExtraConfig == null || !appExtraConfig.isEnableFreqCheckInterceptOpt()) {
            RetrofitUtils.addInterceptor(new NetworkFreqCheckInterceptor());
        }
        RetrofitUtils.addInterceptor(new LuckyDogNeedleInterceptor());
        TokenUnionSDK.LIZ();
        RetrofitUtils.addInterceptor(new LuckyDogFeedbackInterceptor());
    }

    public static boolean isApiSuccess(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.optInt("err_no", -1) == 0) {
            return true;
        }
        return false;
    }

    public static synchronized <S> S LIZ(Class<S> cls) {
        return (S) LIZIZ("https://polaris.zijieapi.com/").create(cls);
    }

    public static Retrofit LIZIZ(String str) {
        LIZJ();
        Map<String, Retrofit> map = LIZ;
        Retrofit retrofit = (Retrofit) ((ConcurrentHashMap) map).get(str);
        if (retrofit == null) {
            final Gson gson = new Gson();
            Retrofit retrofitCreateSsRetrofit = RetrofitUtils.createSsRetrofit(str, null, new Converter.Factory(gson) { // from class: X.0jZV
                public final Gson LIZ;

                {
                    this.LIZ = gson;
                }

                @Override // com.bytedance.retrofit2.Converter.Factory
                public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit3) {
                    return new Converter<TypedInput, T>(this.LIZ, this.LIZ.getAdapter(TypeToken.get(type)), type) { // from class: X.0jZF
                        public final Gson LIZ;
                        public final TypeAdapter<T> LIZIZ;
                        public final Type LIZJ;

                        @Override // com.bytedance.retrofit2.Converter
                        public final Object convert(TypedInput typedInput) throws IOException {
                            TypedInput typedInput2 = typedInput;
                            String charset = "UTF-8";
                            if (typedInput2.mimeType() != null) {
                                charset = MimeUtil.parseCharset(typedInput2.mimeType(), "UTF-8");
                            }
                            InputStreamReader inputStreamReader = new InputStreamReader(typedInput2.in(), charset);
                            try {
                                T tCom_squareup_wire_ByteStringTypeAdapter__read$___twin___ = this.LIZIZ.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(this.LIZ.newJsonReader(inputStreamReader));
                                try {
                                    inputStreamReader.close();
                                    return tCom_squareup_wire_ByteStringTypeAdapter__read$___twin___;
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.n.ResponseBodyConverter", "con1", "java/io/IOException", ProfileManager.VERSION);
                                    return tCom_squareup_wire_ByteStringTypeAdapter__read$___twin___;
                                }
                            } catch (Throwable th) {
                                try {
                                    inputStreamReader.close();
                                    throw th;
                                } catch (IOException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.api.n.ResponseBodyConverter", "con1", "java/io/IOException", ProfileManager.VERSION);
                                    throw th;
                                }
                            }
                        }

                        {
                            this.LIZ = gson;
                            this.LIZIZ = typeAdapter;
                            this.LIZJ = type;
                        }
                    };
                }

                @Override // com.bytedance.retrofit2.Converter.Factory
                public final Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit3) {
                    final TypeAdapter adapter = this.LIZ.getAdapter(TypeToken.get(type));
                    final Gson gson2 = this.LIZ;
                    return new Converter<T, TypedOutput>(gson2, adapter) { // from class: X.0jZj
                        public static final Charset LIZJ = Charset.forName("UTF-8");
                        public final Gson LIZ;
                        public final TypeAdapter<T> LIZIZ;

                        @Override // com.bytedance.retrofit2.Converter
                        public final TypedOutput convert(Object obj) throws IOException {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
                            JsonWriter jsonWriterNewJsonWriter = this.LIZ.newJsonWriter(new OutputStreamWriter(byteArrayOutputStream, LIZJ));
                            this.LIZIZ.write(jsonWriterNewJsonWriter, obj);
                            jsonWriterNewJsonWriter.close();
                            return new TypedByteArray("application/json; charset=UTF-8", byteArrayOutputStream.toByteArray(), new String[0]);
                        }

                        {
                            this.LIZ = gson2;
                            this.LIZIZ = adapter;
                        }
                    };
                }
            });
            ((ConcurrentHashMap) map).put(str, retrofitCreateSsRetrofit);
            return retrofitCreateSsRetrofit;
        }
        return retrofit;
    }
}
