package com.bytedance.im.core.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes37.dex */
public class UpdateMinIndexMessage {

    @SerializedName("conversation_type")
    public int LIZ;

    @SerializedName("min_index")
    public long LIZIZ;

    @SerializedName("inbox_type")
    public int LIZJ;

    @SerializedName("conversation_id")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        if (!TextUtils.isEmpty(this.LIZLLL) && this.LIZIZ >= 0 && this.LIZ > 0) {
            return true;
        }
        return false;
    }
}
