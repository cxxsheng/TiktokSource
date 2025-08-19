package com.ss.android.ugc.aweme.comment.event;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentEventDiggParam {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentEventDiggParam)) {
            return false;
        }
        CommentEventDiggParam commentEventDiggParam = (CommentEventDiggParam) obj;
        return Intrinsics.areEqual(this.LIZ, commentEventDiggParam.LIZ) && this.LIZIZ == commentEventDiggParam.LIZIZ && this.LIZJ == commentEventDiggParam.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentEventDiggParam(cid=");
        sb.append(this.LIZ);
        sb.append(", diggCount=");
        sb.append(this.LIZIZ);
        sb.append(", userDigged=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCid() {
        return this.LIZ;
    }

    public final int getDiggCount() {
        return this.LIZIZ;
    }

    public final int getUserDigged() {
        return this.LIZJ;
    }

    public final boolean isUserDigged() {
        if (this.LIZJ == 1) {
            return true;
        }
        return false;
    }

    public CommentEventDiggParam(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
