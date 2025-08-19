package com.bytedance.ies.ugc.aweme.hangout.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HangoutAndLearningMarkConfigData {

    @SerializedName("url")
    public final String url;

    public final HangoutAndLearningMarkConfigData copy(String str) {
        return new HangoutAndLearningMarkConfigData(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HangoutAndLearningMarkConfigData) && Intrinsics.areEqual(this.url, ((HangoutAndLearningMarkConfigData) obj).url);
    }

    public int hashCode() {
        String str = this.url;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HangoutAndLearningMarkConfigData(url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getUrl() {
        return this.url;
    }

    public HangoutAndLearningMarkConfigData() {
        this("sslocal://lynxview_popup/?channel=knowledge_reactlynx_debug&bundle=pages%2Fmark%2Ftemplate.js&dynamic=1&hide_loading=1&hide_nav_bar=1&hide_status_bar=0&trans_status_bar=1&should_full_screen=1");
    }

    public HangoutAndLearningMarkConfigData(String str) {
        this.url = str;
    }
}
