package com.ss.android.ugc.aweme.im.face2face.group.api;

import X.InterfaceC1376830lp8;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes24.dex */
public final class F2fGroupUserResponse extends ApiBaseLogResponse implements InterfaceC1376830lp8 {

    @SerializedName("nearby_group_user_list")
    public List<Face2FaceUser> b;

    @SerializedName("interval")
    public long c;

    @SerializedName("biz_code")
    public int d = -1;

    @SerializedName("strategy")
    public int e;

    @SerializedName("notice_list")
    public List<Face2FaceNotice> f;

    @Override // X.InterfaceC1376830lp8
    public final int LJJJJZ() {
        return this.d;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final long LJJLIIJ() {
        return this.c;
    }

    public final List<Face2FaceNotice> LJJLJ() {
        return this.f;
    }

    public final int LJJLJLI() {
        return this.e;
    }

    public final List<Face2FaceUser> getUserList() {
        return this.b;
    }

    public final boolean LJJLL() {
        if (this.d == 0) {
            return true;
        }
        return false;
    }
}
