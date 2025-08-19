package com.ss.android.ugc.aweme.im.face2face.group.api;

import X.InterfaceC1376830lp8;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes24.dex */
public final class F2fEnterGroupResponse extends ApiBaseLogResponse implements InterfaceC1376830lp8 {

    @SerializedName("group_id")
    public String b;

    @SerializedName("action_type")
    public int c;

    @SerializedName("biz_code")
    public int d = -1;

    @SerializedName("biz_toast")
    public String e;

    @Override // X.InterfaceC1376830lp8
    public final int LJJJJZ() {
        return this.d;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final int LJJLIIJ() {
        return this.d;
    }

    public final String LJJLJ() {
        return this.e;
    }

    public final String LJJLJLI() {
        return this.b;
    }

    public final boolean LJJLL() {
        if (this.d == 0) {
            return true;
        }
        return false;
    }
}
