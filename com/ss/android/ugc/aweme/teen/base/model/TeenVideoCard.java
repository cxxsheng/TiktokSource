package com.ss.android.ugc.aweme.teen.base.model;

import X.C404590Fmw;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TeenVideoCard extends C404590Fmw {

    @SerializedName("aweme_info")
    public final Aweme awemeInfo;

    public final TeenVideoCard copy(Aweme aweme) {
        return new TeenVideoCard(aweme);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TeenVideoCard) && Intrinsics.areEqual(this.awemeInfo, ((TeenVideoCard) obj).awemeInfo);
    }

    public int hashCode() {
        Aweme aweme = this.awemeInfo;
        if (aweme == null) {
            return 0;
        }
        return aweme.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenVideoCard(awemeInfo=");
        sb.append(this.awemeInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme getAwemeInfo() {
        return this.awemeInfo;
    }

    public TeenVideoCard() {
        this(null);
    }

    public TeenVideoCard(Aweme aweme) {
        this.awemeInfo = aweme;
    }
}
