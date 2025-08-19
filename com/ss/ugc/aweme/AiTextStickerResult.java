package com.ss.ugc.aweme;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes29.dex */
public final class AiTextStickerResult {
    public static final /* synthetic */ int LJ = 0;
    public int LIZ = -1;
    public int LIZIZ = -1;
    public String LIZJ = "";
    public String LIZLLL;

    public final int getServerCode() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiTextStickerResult(retCode=");
        sb.append(this.LIZ);
        sb.append(", serverCode=");
        sb.append(this.LIZIZ);
        sb.append(", retMsg='");
        sb.append(this.LIZJ);
        sb.append("', retAiText=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setRetCode(int i) {
        this.LIZ = i;
    }
}
