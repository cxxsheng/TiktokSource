package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import android.content.res.Resources;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class GroupQuestionInviteContent extends BaseContent {

    @SerializedName("team_id")
    public final long teamId;

    public final long getTeamId() {
        return this.teamId;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() throws Resources.NotFoundException {
        String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11409c);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
