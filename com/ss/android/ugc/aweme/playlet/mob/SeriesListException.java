package com.ss.android.ugc.aweme.playlet.mob;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SeriesListException extends RuntimeException {
    public final Throwable origin;

    public final Throwable getOrigin() {
        return this.origin;
    }

    public final String getErrorDetail() {
        Throwable th = this.origin;
        if (th instanceof ApiServerException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((ApiException) this.origin).getErrorCode());
            sb.append('_');
            sb.append(((ApiServerException) this.origin).getErrorMsg());
            return StringBuilderCache.release(sb);
        }
        String message = th.getMessage();
        if (message != null) {
            return message;
        }
        return "";
    }

    public SeriesListException(Throwable origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.origin = origin;
    }
}
