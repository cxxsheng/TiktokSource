package okio;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.-GzipSinkExtensions, reason: invalid class name */
/* loaded from: classes37.dex */
public final class GzipSinkExtensions {
    public static final GzipSink gzip(Sink sink) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        return new GzipSink(sink);
    }
}
