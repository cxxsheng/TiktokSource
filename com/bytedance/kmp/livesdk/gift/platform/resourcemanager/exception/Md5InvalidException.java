package com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception;

import X.C21215217tT;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes32.dex */
public final class Md5InvalidException extends BaseGetResourceException {
    public String mMd5;

    @Override // com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.BaseGetResourceException, java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            md5:");
        sb.append(this.mMd5);
        sb.append("\n            ");
        sb.append(super.getMessage());
        sb.append("\n            ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Md5InvalidException(C21215217tT request, String md5) {
        super(request);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.mMd5 = md5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Md5InvalidException(String str, C21215217tT request, String md5) {
        super(str, request);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.mMd5 = md5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Md5InvalidException(String str, Throwable th, C21215217tT request, String md5) {
        super(str, th, request);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.mMd5 = md5;
    }
}
