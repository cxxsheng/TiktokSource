package retrofit2;

import okhttp3.Request;

/* loaded from: classes27.dex */
public interface Call<T> extends Cloneable {
    void cancel();

    /* renamed from: clone */
    Call<T> mo19clone();

    void enqueue(Callback<T> callback);

    Response<T> execute();

    boolean isCanceled();

    Request request();
}
