package com.ss.android.ugc.aweme.interaction.browserecord.expriment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class TopBarText implements Serializable {

    @SerializedName("text")
    public final String text = "已获得额外浏览量奖励，继续加油";

    @SerializedName("insert_index")
    public final int insertIndex = 3;

    public final int getInsertIndex() {
        return this.insertIndex;
    }

    public final String getText() {
        return this.text;
    }
}
