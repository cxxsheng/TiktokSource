package com.bytedance.ies.ugc.aweme.hunter.settings;

import com.bytedance.ies.hunter.model.TargetPage;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes42.dex */
public final class HunterBlackListTargetPage implements Serializable {

    @SerializedName("target_page")
    public final TargetPage targetPage;

    public final TargetPage getTargetPage() {
        return this.targetPage;
    }
}
