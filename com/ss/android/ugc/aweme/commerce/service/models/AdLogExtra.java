package com.ss.android.ugc.aweme.commerce.service.models;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdLogExtra implements Serializable {
    public String creativeId = "";
    public String logExtra = "";
    public String adExtraData = "";
    public String groupId = "";

    public final String getAdExtraData() {
        return this.adExtraData;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final void setAdExtraData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.adExtraData = str;
    }

    public final void setCreativeId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.creativeId = str;
    }

    public final void setGroupId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupId = str;
    }

    public final void setLogExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.logExtra = str;
    }
}
