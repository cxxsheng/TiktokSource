package retrofit2;

/* loaded from: classes27.dex */
public final class Response<T> {
    public final okhttp3.Response LIZ;
    public final T LIZIZ;

    public final String toString() {
        return this.LIZ.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Response(okhttp3.Response response, Object obj) {
        this.LIZ = response;
        this.LIZIZ = obj;
    }
}
