package com.bytedance.android.ug.legacy.api.desktopguide;

import X.C1110030eso;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class SceneStrategyData {

    @SerializedName("err_code")
    public int LIZ = -1;

    @SerializedName("err_msg")
    public String LIZIZ = "";

    @SerializedName("data")
    public C1110030eso LIZJ;

    public final void LIZLLL() {
        this.LIZ = 0;
    }

    public final C1110030eso LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneStrategyData(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJ(C1110030eso c1110030eso) {
        this.LIZJ = c1110030eso;
    }

    public final void LJFF(String str) {
        this.LIZIZ = str;
    }
}
