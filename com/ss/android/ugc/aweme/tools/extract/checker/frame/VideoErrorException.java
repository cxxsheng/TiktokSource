package com.ss.android.ugc.aweme.tools.extract.checker.frame;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class VideoErrorException extends Throwable {
    public final Pair<Integer, String> error;

    public final Pair<Integer, String> getError() {
        return this.error;
    }

    public VideoErrorException(Pair<Integer, String> error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
    }
}
