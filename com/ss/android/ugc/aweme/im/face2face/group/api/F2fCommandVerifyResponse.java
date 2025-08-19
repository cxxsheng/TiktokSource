package com.ss.android.ugc.aweme.im.face2face.group.api;

import X.InterfaceC1376830lp8;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes24.dex */
public final class F2fCommandVerifyResponse extends ApiBaseLogResponse implements InterfaceC1376830lp8 {

    @SerializedName("biz_code")
    public int b = -1;

    @SerializedName("biz_toast")
    public String c;

    @Override // X.InterfaceC1376830lp8
    public final int LJJJJZ() {
        return this.b;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final String LJJLIIJ() {
        return this.c;
    }

    public final boolean LJJLJ() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }
}
