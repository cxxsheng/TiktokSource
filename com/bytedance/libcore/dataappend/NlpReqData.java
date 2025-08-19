package com.bytedance.libcore.dataappend;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NlpReqData {
    public String feedback_id = "0";
    public String is_hit_key = "false";

    public final String getFeedback_id() {
        return this.feedback_id;
    }

    public final String is_hit_key() {
        return this.is_hit_key;
    }

    public final void setFeedback_id(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.feedback_id = str;
    }

    public final void set_hit_key(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.is_hit_key = str;
    }
}
