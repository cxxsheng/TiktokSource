package ms.bd.c;

import com.GlobalProxyLancet;
import com.bytedance.retrofit2.Utils;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class y1 {
    static {
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "d45706", new byte[]{65, 2, 104, 70, 27, 3, 104, 17, 125, 74, 122, 50, 79, 69, 6, 36, 117});
    }

    public static RequestBody a(Request request) {
        TypedOutput body = request.getBody();
        if (body == null) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            body.writeTo(byteArrayOutputStream);
            return RequestBody.create(MediaType.parse(body.mimeType()), new String(byteArrayOutputStream.toByteArray(), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "4828a1", new byte[]{16, 14, 103, 1, 6})));
        } catch (Exception unused) {
            return null;
        }
    }

    public static RequestBody a(RequestBody requestBody, HashMap map) {
        String utf8;
        String utf82 = "";
        try {
            Buffer buffer = new Buffer();
            requestBody.writeTo(buffer);
            utf8 = buffer.readUtf8();
        } catch (Exception unused) {
            utf8 = "";
        }
        try {
            FormBody.Builder builder = new FormBody.Builder();
            for (String str : map.keySet()) {
                builder.add(str, ((String) map.get(str)).replaceAll((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f5657c", new byte[]{44}), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "5a1530", new byte[]{97, 48, 96})));
            }
            FormBody formBodyBuild = builder.build();
            StringBuilder sb = new StringBuilder(utf8);
            if (utf8.length() > 0) {
                sb.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "51f9e1", new byte[]{98}));
            }
            try {
                Buffer buffer2 = new Buffer();
                if (formBodyBuild != null) {
                    formBodyBuild.writeTo(buffer2);
                    utf82 = buffer2.readUtf8();
                }
            } catch (Exception unused2) {
            }
            sb.append(utf82);
            return RequestBody.create(requestBody.contentType(), sb.toString());
        } catch (Exception unused3) {
            return requestBody;
        }
    }

    public static Request a(Request request, HashMap map) {
        RequestBody requestBody;
        try {
            if (map.size() > 0 && ((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ee9979", new byte[]{100, 104, 89, 89})).equalsIgnoreCase(request.getMethod())) {
                if (request.getRequestBody() == null) {
                    requestBody = a(request);
                } else {
                    requestBody = request.getRequestBody();
                }
                String strSubtype = requestBody.contentType().subtype();
                long length = request.getBody().length();
                if (strSubtype.contains((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "5fb552", new byte[]{46, 119, 30, 79}))) {
                    String utf8 = "";
                    try {
                        Buffer buffer = new Buffer();
                        requestBody.writeTo(buffer);
                        utf8 = buffer.readUtf8();
                    } catch (Exception unused) {
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(utf8);
                        for (String str : map.keySet()) {
                            jSONObject.put(str, (String) map.get(str));
                        }
                        requestBody = RequestBody.create(requestBody.contentType(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    } catch (Exception unused2) {
                    }
                } else if (strSubtype.contains((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "4f5c5a", new byte[]{35, 107, 84, 26, 71, 99, 37, 75, 97, 61, 38, 107, 66, 18, 14}))) {
                    requestBody = a(requestBody, map);
                } else {
                    return request;
                }
                if (requestBody != null && requestBody.contentLength() >= length) {
                    Request.Builder builderNewBuilder = request.newBuilder();
                    builderNewBuilder.post(Utils.convert(requestBody));
                    return builderNewBuilder.build();
                }
                return request;
            }
            return request;
        } catch (Exception unused3) {
            return request;
        }
    }
}
