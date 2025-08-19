package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes6.dex */
public final class FastEnterPersonalHomeContent extends BaseContent {

    @SerializedName("nickname")
    public String nickname;

    public final String getNickname() {
        return this.nickname;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        this.msgHint = C1740710vI2.LIZJ().getString(R.string.__res_0x7f110d0b, this.nickname);
    }

    public final void setNickname(String str) {
        this.nickname = str;
    }
}
