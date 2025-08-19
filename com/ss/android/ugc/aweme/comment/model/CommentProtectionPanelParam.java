package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CommentProtectionPanelParam {
    public final Aweme aweme;
    public final int currentMode;
    public final String enterFrom;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentProtectionPanelParam)) {
            return false;
        }
        CommentProtectionPanelParam commentProtectionPanelParam = (CommentProtectionPanelParam) obj;
        return Intrinsics.areEqual(this.aweme, commentProtectionPanelParam.aweme) && Intrinsics.areEqual(this.enterFrom, commentProtectionPanelParam.enterFrom) && this.currentMode == commentProtectionPanelParam.currentMode;
    }

    public final int hashCode() {
        Aweme aweme = this.aweme;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.enterFrom;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.currentMode;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentProtectionPanelParam(aweme=");
        sb.append(this.aweme);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", currentMode=");
        sb.append(this.currentMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.aweme;
    }

    public final int LIZIZ() {
        return this.currentMode;
    }

    public final String LIZJ() {
        return this.enterFrom;
    }

    public CommentProtectionPanelParam(String str, Aweme aweme, int i) {
        this.aweme = aweme;
        this.enterFrom = str;
        this.currentMode = i;
    }
}
