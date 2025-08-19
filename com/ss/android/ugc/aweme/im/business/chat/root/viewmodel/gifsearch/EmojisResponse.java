package com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.gifsearch;

import X.C1726080uuR;
import X.C1735390v9S;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.model.AutoEmojiIntervene;

/* loaded from: classes29.dex */
public final class EmojisResponse extends BaseResponse {

    @SerializedName("emoticon_data")
    public C1735390v9S a;

    @SerializedName("has_effect")
    public int b;

    @SerializedName("effect_data")
    public C1726080uuR c;

    @SerializedName("intervene")
    public AutoEmojiIntervene d;
    public transient Long e;

    public final AutoEmojiIntervene LJJLIIIJLJLI() {
        return this.d;
    }

    public final C1735390v9S LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final boolean LJJLIIJ() {
        if (1 == this.b) {
            return true;
        }
        return false;
    }
}
