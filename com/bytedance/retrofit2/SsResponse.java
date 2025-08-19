package com.bytedance.retrofit2;

import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.List;

/* loaded from: classes21.dex */
public final class SsResponse<T> {
    public final T body;
    public final TypedInput errorBody;
    public final Response rawResponse;
    public RetrofitMetrics retrofitMetrics;

    public T body() {
        return this.body;
    }

    public TypedInput errorBody() {
        return this.errorBody;
    }

    public RetrofitMetrics getRetrofitMetrics() {
        return this.retrofitMetrics;
    }

    public Response raw() {
        return this.rawResponse;
    }

    public int code() {
        return this.rawResponse.getStatus();
    }

    public List<Header> headers() {
        return this.rawResponse.getHeaders();
    }

    public boolean isSuccessful() {
        return this.rawResponse.isSuccessful();
    }

    public String message() {
        return this.rawResponse.message();
    }

    public void setRetrofitMetrics(RetrofitMetrics retrofitMetrics) {
        this.retrofitMetrics = retrofitMetrics;
    }

    public static <T> SsResponse<T> success(T t2, Response response) {
        if (response != null) {
            if (response.isSuccessful()) {
                return new SsResponse<>(response, t2, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        throw new NullPointerException("rawResponse == null");
    }

    public static <T> SsResponse<T> error(TypedInput typedInput, Response response) {
        if (typedInput != null) {
            if (response != null) {
                if (!response.isSuccessful()) {
                    return new SsResponse<>(response, null, typedInput);
                }
                throw new IllegalArgumentException("rawResponse should not be successful response");
            }
            throw new NullPointerException("rawResponse == null");
        }
        throw new NullPointerException("body == null");
    }

    public SsResponse(Response response, T t2, TypedInput typedInput) {
        this.rawResponse = response;
        this.body = t2;
        this.errorBody = typedInput;
    }
}
