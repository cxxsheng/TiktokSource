package com.bytedance.retrofit2;

import com.bytedance.retrofit2.RequestBuilder;
import com.bytedance.retrofit2.mime.TypedOutput;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MimeOverridingTypedOutputGenerator {
    public static final MimeOverridingTypedOutputGenerator INSTANCE = new MimeOverridingTypedOutputGenerator();

    public final RequestBuilder.MimeOverridingTypedOutput createMimeOverridingTypedOutput(TypedOutput delegate, String mimeType) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        return new RequestBuilder.MimeOverridingTypedOutput(delegate, mimeType);
    }
}
