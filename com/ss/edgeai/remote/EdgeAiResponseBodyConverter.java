package com.ss.edgeai.remote;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes21.dex */
public final class EdgeAiResponseBodyConverter<T> implements Converter<TypedInput, T> {
    public final TypeAdapter<T> adapter;
    public final Gson gson;

    public static class Response {

        @SerializedName("data")
        public JsonObject data;

        @SerializedName("status_code")
        public int statusCode;
    }

    @Override // com.bytedance.retrofit2.Converter
    public T convert(TypedInput typedInput) throws IOException {
        String charset = "UTF-8";
        if (typedInput.mimeType() != null) {
            charset = MimeUtil.parseCharset(typedInput.mimeType(), "UTF-8");
        }
        InputStreamReader inputStreamReader = new InputStreamReader(typedInput.in(), charset);
        Response response = (Response) GsonProtectorUtils.fromJson(this.gson, this.gson.newJsonReader(inputStreamReader), Response.class);
        if (response.statusCode == 0) {
            try {
                T tFromJsonTree = this.adapter.fromJsonTree(response.data);
                try {
                    inputStreamReader.close();
                    return tFromJsonTree;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.edg.rem.EdgeAiResponseBodyConverter", "con1", "java/io/IOException", ProfileManager.VERSION);
                    return tFromJsonTree;
                }
            } catch (Throwable th) {
                try {
                    inputStreamReader.close();
                    throw th;
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.edg.rem.EdgeAiResponseBodyConverter", "con1", "java/io/IOException", ProfileManager.VERSION);
                    throw th;
                }
            }
        }
        throw new IOException(String.format("status_code = %d", Integer.valueOf(response.statusCode)));
    }

    public EdgeAiResponseBodyConverter(Gson gson, TypeAdapter<T> typeAdapter) {
        this.gson = gson;
        this.adapter = typeAdapter;
    }
}
