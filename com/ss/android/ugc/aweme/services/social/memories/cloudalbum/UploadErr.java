package com.ss.android.ugc.aweme.services.social.memories.cloudalbum;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class UploadErr {
    public static final Companion Companion = new Companion();
    public final int code;
    public final UploadSubErr subErr;

    public static final class Companion {
    }

    public final UploadErr copy(int i, UploadSubErr uploadSubErr) {
        return new UploadErr(i, uploadSubErr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadErr)) {
            return false;
        }
        UploadErr uploadErr = (UploadErr) obj;
        return this.code == uploadErr.code && Intrinsics.areEqual(this.subErr, uploadErr.subErr);
    }

    public int hashCode() {
        int i = this.code * 31;
        UploadSubErr uploadSubErr = this.subErr;
        return i + (uploadSubErr == null ? 0 : uploadSubErr.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadErr(code=");
        sb.append(this.code);
        sb.append(", subErr=");
        sb.append(this.subErr);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getErrCode() {
        return this.code;
    }

    public final UploadSubErr getSubErr() {
        return this.subErr;
    }

    public UploadErr(int i, UploadSubErr uploadSubErr) {
        this.code = i;
        this.subErr = uploadSubErr;
    }
}
