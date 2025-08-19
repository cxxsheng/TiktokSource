package com.ss.android.ugc.aweme.comment.api.bravo.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class InputAreaConfig implements Serializable {
    public transient InputContent a;
    public int contentMaxCount;
    public String hintText;
    public boolean needHint;

    public final InputAreaConfig copy(boolean z, String str, int i, InputContent inputContent) {
        return new InputAreaConfig(z, str, i, inputContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InputAreaConfig)) {
            return false;
        }
        InputAreaConfig inputAreaConfig = (InputAreaConfig) obj;
        return this.needHint == inputAreaConfig.needHint && Intrinsics.areEqual(this.hintText, inputAreaConfig.hintText) && this.contentMaxCount == inputAreaConfig.contentMaxCount && Intrinsics.areEqual(this.a, inputAreaConfig.a);
    }

    public int hashCode() {
        int i = (this.needHint ? 1231 : 1237) * 31;
        String str = this.hintText;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.contentMaxCount) * 31;
        InputContent inputContent = this.a;
        return iHashCode + (inputContent != null ? inputContent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputAreaConfig(needHint=");
        sb.append(this.needHint);
        sb.append(", hintText=");
        sb.append(this.hintText);
        sb.append(", contentMaxCount=");
        sb.append(this.contentMaxCount);
        sb.append(", defaultInputContent=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getContentMaxCount() {
        return this.contentMaxCount;
    }

    public final InputContent getDefaultInputContent() {
        return this.a;
    }

    public final String getHintText() {
        return this.hintText;
    }

    public final boolean getNeedHint() {
        return this.needHint;
    }

    public InputAreaConfig() {
        this(true, null, -1, null);
    }

    public final void setContentMaxCount(int i) {
        this.contentMaxCount = i;
    }

    public final void setDefaultInputContent(InputContent inputContent) {
        this.a = inputContent;
    }

    public final void setHintText(String str) {
        this.hintText = str;
    }

    public final void setNeedHint(boolean z) {
        this.needHint = z;
    }

    public InputAreaConfig(boolean z, String str, int i, InputContent inputContent) {
        this.needHint = z;
        this.hintText = str;
        this.contentMaxCount = i;
        this.a = inputContent;
    }
}
