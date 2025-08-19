package com.bytedance.retrofit2;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.ext.QueryParamObject;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: classes35.dex */
public abstract class ParameterHandler<T> {
    public abstract void apply(RequestBuilder requestBuilder, T t2);

    public final ParameterHandler<Object> array() {
        return new ParameterHandler<Object>() { // from class: com.bytedance.retrofit2.ParameterHandler.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.retrofit2.ParameterHandler
            public void apply(RequestBuilder requestBuilder, Object obj) {
                if (obj == null) {
                    return;
                }
                int length = Array.getLength(obj);
                for (int i = 0; i < length; i++) {
                    ParameterHandler.this.apply(requestBuilder, Array.get(obj, i));
                }
            }
        };
    }

    public final ParameterHandler<Iterable<T>> iterable() {
        return new ParameterHandler<Iterable<T>>() { // from class: com.bytedance.retrofit2.ParameterHandler.1
            @Override // com.bytedance.retrofit2.ParameterHandler
            public void apply(RequestBuilder requestBuilder, Iterable<T> iterable) {
                if (iterable == null) {
                    return;
                }
                Iterator<T> it = iterable.iterator();
                while (it.hasNext()) {
                    ParameterHandler.this.apply(requestBuilder, it.next());
                }
            }
        };
    }

    public static final class ConverterPart extends ParameterHandler<RequestBody> {
        public final Headers headers;

        public ConverterPart(Headers headers) {
            this.headers = headers;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, RequestBody requestBody) {
            if (requestBody == null) {
                return;
            }
            requestBuilder.addPart(this.headers, requestBody);
            requestBuilder.useRequestBody();
        }
    }

    public static final class ConverterPartMap extends ParameterHandler<Map<String, RequestBody>> {
        public final String transferEncoding;

        public ConverterPartMap(String str) {
            this.transferEncoding = str;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, Map<String, RequestBody> map) {
            if (map != null) {
                for (Map.Entry<String, RequestBody> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        RequestBody value = entry.getValue();
                        if (value != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("form-data; name=\"");
                            sb.append(key);
                            sb.append("\"");
                            requestBuilder.addPart(Headers.of("Content-Disposition", StringBuilderCache.release(sb), "Content-Transfer-Encoding", this.transferEncoding), value);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Part map contained null value for key '");
                            sb2.append(key);
                            sb2.append("'.");
                            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                        }
                    } else {
                        throw new IllegalArgumentException("Part map contained null key.");
                    }
                }
                requestBuilder.useRequestBody();
                return;
            }
            throw new IllegalArgumentException("Part map was null.");
        }
    }

    public static final class HeaderList<T> extends ParameterHandler<List<T>> {
        public final Converter<T, com.bytedance.retrofit2.client.Header> valueConverter;

        public HeaderList(Converter<T, com.bytedance.retrofit2.client.Header> converter) {
            this.valueConverter = converter;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, List<T> list) {
            if (list == null) {
                return;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                com.bytedance.retrofit2.client.Header headerConvert = this.valueConverter.convert(it.next());
                requestBuilder.addHeader(headerConvert.getName(), headerConvert.getValue());
            }
        }
    }

    public static final class Tag<T> extends ParameterHandler<T> {
        public final Class<T> cls;

        public Tag(Class<T> cls) {
            this.cls = cls;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, T t2) {
            requestBuilder.addTag(this.cls, t2);
        }
    }

    public static final class AddCommonParam<T> extends ParameterHandler<T> {
        public final Converter<T, String> converter;

        public AddCommonParam(Converter<T, String> converter) {
            Utils.checkNotNull(converter, "converter == null");
            this.converter = converter;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, T t2) {
            if (t2 == null) {
                return;
            }
            try {
                requestBuilder.setAddCommonParam(Boolean.parseBoolean(this.converter.convert(t2)));
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.ParameterHandler$AddCommonParam", "app1", "java/io/IOException", ProfileManager.VERSION);
                throw new RuntimeException("Unable to convert " + t2 + " to AddCommonParam", e);
            }
        }
    }

    public static final class ExtraInfo<T> extends ParameterHandler<T> {
        public final Converter<T, Object> converter;

        public ExtraInfo(Converter<T, Object> converter) {
            Utils.checkNotNull(converter, "converter == null");
            this.converter = converter;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, T t2) {
            if (t2 == null) {
                return;
            }
            try {
                requestBuilder.setExtraInfo(this.converter.convert(t2));
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.ParameterHandler$ExtraInfo", "app1", "java/io/IOException", ProfileManager.VERSION);
                throw new RuntimeException("Unable to convert " + t2 + " to ExtraInfo", e);
            }
        }
    }

    public static final class MaxLength<T> extends ParameterHandler<T> {
        public final Converter<T, String> converter;

        public MaxLength(Converter<T, String> converter) {
            Utils.checkNotNull(converter, "converter == null");
            this.converter = converter;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, T t2) {
            if (t2 == null) {
                return;
            }
            try {
                requestBuilder.setMaxLength(Integer.parseInt(this.converter.convert(t2)));
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.ParameterHandler$MaxLength", "app1", "java/io/IOException", ProfileManager.VERSION);
                throw new RuntimeException("Unable to convert " + t2 + " to MaxLength", e);
            }
        }
    }

    public static final class RelativeUrl extends ParameterHandler<Object> {
        public final java.lang.reflect.Method method;
        public final int p;

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, Object obj) {
            requestBuilder.setRelativeUrl(obj);
        }

        public RelativeUrl(java.lang.reflect.Method method, int i) {
            this.method = method;
            this.p = i;
        }
    }

    public static final class QueryName<T> extends ParameterHandler<T> {
        public final boolean encoded;
        public final Converter<T, String> nameConverter;

        public QueryName(Converter<T, String> converter, boolean z) {
            this.nameConverter = converter;
            this.encoded = z;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, T t2) throws UnsupportedEncodingException {
            if (t2 == null) {
                return;
            }
            requestBuilder.addQueryParam(this.nameConverter.convert(t2), null, this.encoded);
        }
    }

    public static final class ConverterRawPart extends ParameterHandler<MultipartBody.Part> {
        public static final ConverterRawPart INSTANCE = new ConverterRawPart();

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, MultipartBody.Part part) {
            if (part != null) {
                requestBuilder.addPart(part);
            }
            requestBuilder.useRequestBody();
        }
    }

    public static final class Header<T> extends ParameterHandler<T> {
        public final String name;
        public final Converter<T, String> valueConverter;

        public Header(String str, Converter<T, String> converter) {
            Utils.checkNotNull(str, "name == null");
            this.name = str;
            this.valueConverter = converter;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, T t2) {
            String strConvert;
            if (t2 == null || (strConvert = this.valueConverter.convert(t2)) == null) {
                return;
            }
            requestBuilder.addHeader(this.name, strConvert);
        }
    }

    public static final class Method<T> extends ParameterHandler<T> {
        public final String name;
        public final Converter<T, String> valueConverter;

        public Method(String str, Converter<T, String> converter) {
            Utils.checkNotNull(str, "name == null");
            this.name = str;
            this.valueConverter = converter;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, T t2) {
            if (t2 != null) {
                requestBuilder.setMethod(this.name, this.valueConverter.convert(t2));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Method parameter \"");
            sb.append(this.name);
            sb.append("\" value must not be null.");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    public static final class ConverterBody extends ParameterHandler<RequestBody> {
        public static final ConverterBody INSTANCE = new ConverterBody();

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, RequestBody requestBody) {
            if (requestBody != null) {
                requestBuilder.setBody(requestBody);
                requestBuilder.useRequestBody();
                return;
            }
            throw new IllegalArgumentException("Body parameter value must not be null.");
        }
    }

    public static final class Field<T> extends ParameterHandler<T> {
        public final boolean encode;
        public final String name;
        public final Converter<T, String> valueConverter;

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, T t2) throws IOException {
            String strConvert;
            if (t2 == null || (strConvert = this.valueConverter.convert(t2)) == null) {
                return;
            }
            requestBuilder.addFormField(this.name, strConvert, this.encode);
        }

        public Field(String str, Converter<T, String> converter, boolean z) {
            Utils.checkNotNull(str, "name == null");
            this.name = str;
            this.valueConverter = converter;
            this.encode = z;
        }
    }

    public static final class Query<T> extends ParameterHandler<T> {
        public final boolean encode;
        public final String name;
        public final Converter<T, String> valueConverter;

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, T t2) throws UnsupportedEncodingException {
            String strConvert;
            if (t2 == null || (strConvert = this.valueConverter.convert(t2)) == null) {
                return;
            }
            requestBuilder.addQueryParam(this.name, strConvert, this.encode);
        }

        public Query(String str, Converter<T, String> converter, boolean z) {
            Utils.checkNotNull(str, "name == null");
            this.name = str;
            this.valueConverter = converter;
            this.encode = z;
        }
    }

    public static final class Path<T> extends ParameterHandler<T> {
        public final boolean encode;
        public final java.lang.reflect.Method method;
        public final String name;
        public final int p;
        public final Converter<T, String> valueConverter;

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, T t2) {
            if (t2 != null) {
                requestBuilder.addPathParam(this.name, this.valueConverter.convert(t2), this.encode);
                return;
            }
            java.lang.reflect.Method method = this.method;
            int i = this.p;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Path parameter \"");
            sb.append(this.name);
            sb.append("\" value must not be null.");
            throw Utils.parameterError(method, i, StringBuilderCache.release(sb), new Object[0]);
        }

        public Path(java.lang.reflect.Method method, int i, String str, Converter<T, String> converter, boolean z) {
            this.method = method;
            this.p = i;
            Utils.checkNotNull(str, "name == null");
            this.name = str;
            this.valueConverter = converter;
            this.encode = z;
        }
    }

    public static final class QueryObject<T> extends ParameterHandler<T> {
        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, T t2) {
            if (t2 == null) {
                return;
            }
            if (t2 instanceof QueryParamObject) {
                requestBuilder.setQueryObjectParams(((QueryParamObject) t2).toQuery());
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wrong type:");
            sb.append(t2.getClass());
            sb.append(",not implement QueryParamObject");
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }

    public static final class Body<T> extends ParameterHandler<T> {
        public final Converter<T, TypedOutput> converter;
        public final boolean isCustomMethod;
        public final java.lang.reflect.Method method;
        public final int p;

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, T t2) {
            if (t2 == null) {
                if (this.isCustomMethod) {
                    return;
                } else {
                    throw Utils.parameterError(this.method, this.p, "Body parameter value must not be null.", new Object[0]);
                }
            }
            try {
                requestBuilder.setBody(this.converter.convert(t2));
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.par14", "app1", "java/io/IOException", ProfileManager.VERSION);
                java.lang.reflect.Method method = this.method;
                int i = this.p;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unable to convert ");
                sb.append(t2);
                sb.append(" to RequestBody");
                throw Utils.parameterError(method, e, i, StringBuilderCache.release(sb), new Object[0]);
            }
        }

        public Body(java.lang.reflect.Method method, int i, boolean z, Converter<T, TypedOutput> converter) {
            this.method = method;
            this.p = i;
            this.isCustomMethod = z;
            this.converter = converter;
        }
    }

    public static final class HeaderMap<T> extends ParameterHandler<Map<String, T>> {
        public final java.lang.reflect.Method method;
        public final int p;
        public final Converter<T, String> valueConverter;

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            requestBuilder.addHeader(key, this.valueConverter.convert(value));
                        } else {
                            java.lang.reflect.Method method = this.method;
                            int i = this.p;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Header map contained null value for key '");
                            sb.append(key);
                            sb.append("'.");
                            throw Utils.parameterError(method, i, StringBuilderCache.release(sb), new Object[0]);
                        }
                    } else {
                        throw Utils.parameterError(this.method, this.p, "Header map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw Utils.parameterError(this.method, this.p, "Header map was null.", new Object[0]);
        }

        public HeaderMap(java.lang.reflect.Method method, int i, Converter<T, String> converter) {
            this.method = method;
            this.p = i;
            this.valueConverter = converter;
        }
    }

    public static final class Part<T> extends ParameterHandler<T> {
        public final Converter<T, TypedOutput> converter;
        public final java.lang.reflect.Method method;
        public final String name;
        public final int p;

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, T t2) {
            if (t2 == null) {
                return;
            }
            try {
                requestBuilder.addPart(this.name, this.converter.convert(t2));
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.ParameterHandler$Part", "app1", "java/io/IOException", ProfileManager.VERSION);
                java.lang.reflect.Method method = this.method;
                int i = this.p;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unable to convert ");
                sb.append(t2);
                sb.append(" to RequestBody");
                throw Utils.parameterError(method, i, StringBuilderCache.release(sb), e);
            }
        }

        public Part(java.lang.reflect.Method method, int i, String str, Converter<T, TypedOutput> converter) {
            this.method = method;
            this.p = i;
            this.name = str;
            this.converter = converter;
        }
    }

    public static final class PartMap<T> extends ParameterHandler<Map<String, T>> {
        public final java.lang.reflect.Method method;
        public final int p;
        public final String transferEncoding;
        public final Converter<T, TypedOutput> valueConverter;

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            requestBuilder.addPart(key, this.transferEncoding, this.valueConverter.convert(value));
                        } else {
                            java.lang.reflect.Method method = this.method;
                            int i = this.p;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Part map contained null value for key '");
                            sb.append(key);
                            sb.append("'.");
                            throw Utils.parameterError(method, i, StringBuilderCache.release(sb), new Object[0]);
                        }
                    } else {
                        throw Utils.parameterError(this.method, this.p, "Part map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw Utils.parameterError(this.method, this.p, "Part map was null.", new Object[0]);
        }

        public PartMap(java.lang.reflect.Method method, int i, Converter<T, TypedOutput> converter, String str) {
            this.method = method;
            this.p = i;
            this.valueConverter = converter;
            this.transferEncoding = str;
        }
    }

    public static final class QueryMap<T> extends ParameterHandler<Map<String, T>> {
        public final boolean encode;
        public final java.lang.reflect.Method method;
        public final int p;
        public final Converter<T, String> valueConverter;

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, Map<String, T> map) throws UnsupportedEncodingException {
            if (map == null) {
                return;
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null) {
                    T value = entry.getValue();
                    if (value != null) {
                        String strConvert = this.valueConverter.convert(value);
                        if (strConvert != null) {
                            requestBuilder.addQueryParam(key, strConvert, this.encode);
                        } else {
                            java.lang.reflect.Method method = this.method;
                            int i = this.p;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Query map value '");
                            sb.append(value);
                            sb.append("' converted to null by ");
                            sb.append(this.valueConverter.getClass().getName());
                            sb.append(" for key '");
                            sb.append(key);
                            sb.append("'.");
                            throw Utils.parameterError(method, i, StringBuilderCache.release(sb), new Object[0]);
                        }
                    }
                } else {
                    throw Utils.parameterError(this.method, this.p, "Query map contained null key.", new Object[0]);
                }
            }
        }

        public QueryMap(java.lang.reflect.Method method, int i, Converter<T, String> converter, boolean z) {
            this.method = method;
            this.p = i;
            this.valueConverter = converter;
            this.encode = z;
        }
    }

    public static final class FieldMap<T> extends ParameterHandler<Map<String, T>> {
        public final boolean encode;
        public final java.lang.reflect.Method method;
        public final int p;
        public final Converter<T, String> valueConverter;

        @Override // com.bytedance.retrofit2.ParameterHandler
        public void apply(RequestBuilder requestBuilder, Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            String strConvert = this.valueConverter.convert(value);
                            if (strConvert != null) {
                                requestBuilder.addFormField(key, strConvert, this.encode);
                            } else {
                                java.lang.reflect.Method method = this.method;
                                int i = this.p;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Field map value '");
                                sb.append(value);
                                sb.append("' converted to null by ");
                                sb.append(this.valueConverter.getClass().getName());
                                sb.append(" for key '");
                                sb.append(key);
                                sb.append("'.");
                                throw Utils.parameterError(method, i, StringBuilderCache.release(sb), new Object[0]);
                            }
                        } else {
                            java.lang.reflect.Method method2 = this.method;
                            int i2 = this.p;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Field map contained null value for key '");
                            sb2.append(key);
                            sb2.append("'.");
                            throw Utils.parameterError(method2, i2, StringBuilderCache.release(sb2), new Object[0]);
                        }
                    } else {
                        throw Utils.parameterError(this.method, this.p, "Field map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw Utils.parameterError(this.method, this.p, "Field map was null.", new Object[0]);
        }

        public FieldMap(java.lang.reflect.Method method, int i, Converter<T, String> converter, boolean z) {
            this.method = method;
            this.p = i;
            this.valueConverter = converter;
            this.encode = z;
        }
    }
}
