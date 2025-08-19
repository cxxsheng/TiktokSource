package com.ss.android.ugc.aweme.privacy;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes44.dex */
public final class CloseFriendsCountModel extends BaseResponse {

    @SerializedName("has_diff")
    public final boolean a;

    @SerializedName("close_friend_visible_count")
    public int b;

    @SerializedName("close_friend_user_count")
    public int c;
    public boolean d;

    public CloseFriendsCountModel() {
        this(false, 0, 0);
    }

    public final boolean LJJLIIIJLJLI() {
        if (this.d) {
            return false;
        }
        if (!this.a && this.b == this.c) {
            return false;
        }
        return true;
    }

    public final void LJJLIIIJLLLLLLLZ(int i) {
        this.b = i;
    }

    public final void setUserCount(int i) {
        this.c = i;
    }

    public CloseFriendsCountModel(boolean z, int i, int i2) {
        this.a = z;
        this.b = i;
        this.c = i2;
    }
}
