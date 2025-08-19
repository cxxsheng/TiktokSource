package com.bytedance.retrofit2;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.AbsTypedOutput;
import com.bytedance.retrofit2.mime.FormUrlEncodedTypedOutput;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TTRequestCompressManager;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okio.BufferedSink;

/* loaded from: classes21.dex */
public final class RequestBuilder {
    public boolean addCommonParam;
    public String apiUrl;
    public TypedOutput body;
    public int commonParamLevel;
    public String contentTypeHeader;
    public final boolean enableRecordFormFields;
    public Object extraInfo;
    public final FormUrlEncodedTypedOutput formBody;
    public final boolean hasBody;
    public List<Header> headers;
    public int maxLength;
    public String method;
    public final MultipartTypedOutput multipartBody;
    public final MultipartBody.Builder multipartBuilder;
    public int priorityLevel;
    public String queryObjectParams;
    public StringBuilder queryParams;
    public String relativeUrl;
    public RequestBody requestBody;
    public final int requestPriorityLevel;
    public boolean responseStreaming;
    public final Endpoint server;
    public final String serviceType;
    public final Map<Class<?>, Object> tags = new LinkedHashMap();
    public boolean useRequestBody;

    public void useRequestBody() {
        this.useRequestBody = true;
    }

    public static class MimeOverridingTypedOutput extends AbsTypedOutput {
        public final TypedOutput delegate;
        public final String mimeType;

        public TypedOutput getDelegate() {
            return this.delegate;
        }

        @Override // com.bytedance.retrofit2.mime.AbsTypedOutput, com.bytedance.retrofit2.mime.TypedOutput, com.bytedance.retrofit2.mime.TypedInput
        public String mimeType() {
            return this.mimeType;
        }

        @Override // com.bytedance.retrofit2.mime.AbsTypedOutput, com.bytedance.retrofit2.mime.TypedOutput
        public String fileName() {
            return this.delegate.fileName();
        }

        @Override // com.bytedance.retrofit2.mime.AbsTypedOutput, com.bytedance.retrofit2.mime.TypedOutput
        public long length() {
            return this.delegate.length();
        }

        @Override // com.bytedance.retrofit2.mime.AbsTypedOutput
        public String bodyCompressType() {
            TypedOutput typedOutput = this.delegate;
            if (typedOutput instanceof AbsTypedOutput) {
                return ((AbsTypedOutput) typedOutput).bodyCompressType();
            }
            return null;
        }

        @Override // com.bytedance.retrofit2.mime.AbsTypedOutput
        public byte[] getOriginBody() {
            TypedOutput typedOutput = this.delegate;
            if (typedOutput instanceof AbsTypedOutput) {
                return ((AbsTypedOutput) typedOutput).getOriginBody();
            }
            return null;
        }

        @Override // com.bytedance.retrofit2.mime.AbsTypedOutput
        public boolean interceptRequestBody() {
            TypedOutput typedOutput = this.delegate;
            if (typedOutput instanceof AbsTypedOutput) {
                return ((AbsTypedOutput) typedOutput).interceptRequestBody();
            }
            return false;
        }

        @Override // com.bytedance.retrofit2.mime.AbsTypedOutput, com.bytedance.retrofit2.mime.TypedOutput
        public String md5Stub() {
            this.mBodyMd5Stub = this.delegate.md5Stub();
            return this.mBodyMd5Stub;
        }

        @Override // com.bytedance.retrofit2.mime.AbsTypedOutput, com.bytedance.retrofit2.mime.TypedOutput
        public void writeTo(OutputStream outputStream) {
            this.delegate.writeTo(outputStream);
        }

        public MimeOverridingTypedOutput(TypedOutput typedOutput, String str) {
            this.delegate = typedOutput;
            this.mimeType = str;
        }

        @Override // com.bytedance.retrofit2.mime.AbsTypedOutput
        public TTRequestCompressManager.CompressData compressRequestBody(String str, String str2, boolean z) {
            TypedOutput typedOutput = this.delegate;
            if (typedOutput instanceof AbsTypedOutput) {
                return ((AbsTypedOutput) typedOutput).compressRequestBody(str, str2, z);
            }
            return null;
        }
    }

    public String getApiUrl() {
        return this.apiUrl;
    }

    public TypedOutput getBody() {
        return this.body;
    }

    public Object getExtraInfo() {
        return this.extraInfo;
    }

    public List<Header> getHeaders() {
        return this.headers;
    }

    public String getMethod() {
        return this.method;
    }

    public String getRelativeUrl() {
        return this.relativeUrl;
    }

    public String getServiceType() {
        return this.serviceType;
    }

    public boolean isAddCommonParam() {
        return this.addCommonParam;
    }

    public boolean isResponseStreaming() {
        return this.responseStreaming;
    }

    public static class ContentTypeOverridingRequestBody extends RequestBody {
        public final String contentType;
        public final RequestBody delegate;

        @Override // okhttp3.RequestBody
        public long contentLength() {
            return this.delegate.contentLength();
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            return MediaType.parse(this.contentType);
        }

        @Override // okhttp3.RequestBody
        public void writeTo(BufferedSink bufferedSink) {
            this.delegate.writeTo(bufferedSink);
        }

        public ContentTypeOverridingRequestBody(RequestBody requestBody, String str) {
            this.delegate = requestBody;
            this.contentType = str;
        }
    }

    public void setAddCommonParam(boolean z) {
        this.addCommonParam = z;
    }

    public void setApiUrl(String str) {
        this.apiUrl = str;
    }

    public void setBody(TypedOutput typedOutput) {
        this.body = typedOutput;
    }

    public void setCommonParamLevel(int i) {
        this.commonParamLevel = i;
    }

    public void setExtraInfo(Object obj) {
        this.extraInfo = obj;
    }

    public void setHeaders(List<Header> list) {
        this.headers = list;
    }

    public void setMaxLength(int i) {
        this.maxLength = i;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setPriorityLevel(int i) {
        this.priorityLevel = i;
    }

    public void setQueryObjectParams(String str) {
        this.queryObjectParams = str;
    }

    public void setResponseStreaming(boolean z) {
        this.responseStreaming = z;
    }

    public void setBody(RequestBody requestBody) {
        this.requestBody = requestBody;
    }

    public void setRelativeUrl(Object obj) {
        if (obj != null) {
            this.relativeUrl = obj.toString();
            return;
        }
        throw new NullPointerException("@Url parameter is null.");
    }

    public void addPart(MultipartBody.Part part) {
        this.multipartBuilder.addPart(part);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009b A[PHI: r2
      0x009b: PHI (r2v15 okhttp3.RequestBody) = (r2v11 okhttp3.RequestBody), (r2v18 okhttp3.RequestBody) binds: [B:39:0x008f, B:43:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e7 A[PHI: r2
      0x00e7: PHI (r2v16 okhttp3.RequestBody) = (r2v15 okhttp3.RequestBody), (r2v11 okhttp3.RequestBody), (r2v18 okhttp3.RequestBody) binds: [B:45:0x009d, B:56:0x00de, B:43:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.bytedance.retrofit2.mime.TypedOutput] */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.bytedance.retrofit2.mime.FormUrlEncodedTypedOutput] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.retrofit2.client.Request build(com.bytedance.retrofit2.ExpandCallback<?> r18) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.retrofit2.RequestBuilder.build(com.bytedance.retrofit2.ExpandCallback):com.bytedance.retrofit2.client.Request");
    }

    public void addPart(String str, TypedOutput typedOutput) {
        this.multipartBody.addPart(str, typedOutput);
    }

    public <T> void addTag(Class<? super T> cls, T t2) {
        this.tags.put(cls, cls.cast(t2));
    }

    private StringBuilder newUrlBuilder(String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        if (str.endsWith("/")) {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append(str2);
        return sb;
    }

    public void addPart(Headers headers, RequestBody requestBody) {
        this.multipartBuilder.addPart(headers, requestBody);
    }

    public void addHeader(String str, String str2) {
        if (str != null) {
            if ("Content-Type".equalsIgnoreCase(str)) {
                this.contentTypeHeader = str2;
                return;
            }
            List arrayList = this.headers;
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                this.headers = arrayList;
            }
            arrayList.add(new Header(str, str2));
            return;
        }
        throw new IllegalArgumentException("Header name must not be null.");
    }

    public void setMethod(String str, String str2) {
        String str3 = this.method;
        if (str3 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{");
            sb.append(str);
            sb.append("}");
            this.method = str3.replace(StringBuilderCache.release(sb), str2);
            return;
        }
        throw new AssertionError();
    }

    public void addFormField(String str, String str2, boolean z) throws IOException {
        this.formBody.addField(str, z, str2, z);
    }

    public void addPart(String str, String str2, TypedOutput typedOutput) {
        this.multipartBody.addPart(str, str2, typedOutput);
    }

    public void addPathParam(String str, String str2, boolean z) {
        String str3 = this.relativeUrl;
        if (str3 != null) {
            if (str != null) {
                if (str2 != null) {
                    try {
                        if (z) {
                            this.relativeUrl = this.relativeUrl.replace(O.C("{", str, "}"), URLEncoder.encode(str2, "UTF-8").replace("+", "%20"));
                            return;
                        } else {
                            this.relativeUrl = str3.replace(O.C("{", str, "}"), str2);
                            return;
                        }
                    } catch (UnsupportedEncodingException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ret.RequestBuilder", "addPathParam", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                        throw new RuntimeException(O.C("Unable to convert path parameter \"", str, "\" value to UTF-8:", str2), e);
                    }
                }
                throw new IllegalArgumentException(O.C("Path replacement \"", str, "\" value must not be null."));
            }
            throw new IllegalArgumentException("Path replacement name must not be null.");
        }
        throw new AssertionError();
    }

    public void addQueryParam(String str, String str2, boolean z) throws UnsupportedEncodingException {
        char c;
        if (str != null) {
            try {
                StringBuilder sb = this.queryParams;
                if (sb == null) {
                    sb = new StringBuilder();
                    this.queryParams = sb;
                }
                if (sb.length() > 0) {
                    c = '&';
                } else {
                    c = '?';
                }
                sb.append(c);
                if (z) {
                    str = URLEncoder.encode(str, "UTF-8");
                    str2 = URLEncoder.encode(str2, "UTF-8");
                }
                if (str2 != null && !str2.isEmpty()) {
                    sb.append(str);
                    sb.append('=');
                    sb.append(str2);
                    return;
                }
                sb.append(str);
                return;
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.RequestBuilder", "aqpar", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                throw new RuntimeException("Unable to convert query parameter \"" + str + "\" value to UTF-8: " + str2, e);
            }
        }
        throw new IllegalArgumentException("Query param name must not be null.");
    }

    public RequestBuilder(String str, Endpoint endpoint, String str2, List<Header> list, String str3, int i, int i2, boolean z, int i3, boolean z2, int i4, Object obj, boolean z3, boolean z4, boolean z5, String str4, boolean z6) {
        this.method = str;
        this.server = endpoint;
        this.relativeUrl = str2;
        this.contentTypeHeader = str3;
        this.priorityLevel = i;
        this.requestPriorityLevel = i2;
        this.responseStreaming = z;
        this.maxLength = i3;
        this.addCommonParam = z2;
        this.commonParamLevel = i4;
        this.extraInfo = obj;
        this.hasBody = z3;
        this.headers = list;
        this.serviceType = str4;
        this.enableRecordFormFields = z6;
        if (z4) {
            FormUrlEncodedTypedOutput formUrlEncodedTypedOutput = new FormUrlEncodedTypedOutput(z6);
            this.formBody = formUrlEncodedTypedOutput;
            this.multipartBody = null;
            this.body = formUrlEncodedTypedOutput;
            this.multipartBuilder = null;
            return;
        }
        if (z5) {
            this.formBody = null;
            MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
            this.multipartBody = multipartTypedOutput;
            this.body = multipartTypedOutput;
            MultipartBody.Builder builder = new MultipartBody.Builder();
            this.multipartBuilder = builder;
            builder.setType(MultipartBody.FORM);
            return;
        }
        this.formBody = null;
        this.multipartBody = null;
        this.multipartBuilder = null;
    }
}
