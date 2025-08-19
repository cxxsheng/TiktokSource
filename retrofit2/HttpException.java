package retrofit2;

import X.C19882112jw;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes27.dex */
public class HttpException extends RuntimeException {
    public final transient Response<?> a;
    public final int code;
    public final String message;

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    public Response<?> response() {
        return this.a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HttpException(Response<?> response) {
        C19882112jw.LIZ(response, "response == null");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HTTP ");
        sb.append(response.LIZ.code());
        sb.append(" ");
        sb.append(response.LIZ.message());
        super(StringBuilderCache.release(sb));
        this.code = response.LIZ.code();
        this.message = response.LIZ.message();
        this.a = response;
    }
}
