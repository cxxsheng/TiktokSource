package com.ss.android.ugc.awemepushapi;

import X.C20527815Eb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PushGuideHeaderContentModel implements Serializable {
    public static final C20527815Eb Companion = new C20527815Eb();
    public final String avatarUrl;
    public final String content;
    public final Exception err;
    public final boolean isFromConversation;
    public final int priority;
    public final String selectionType;
    public final Integer subIconDrawableType;
    public final String title;

    public final PushGuideHeaderContentModel copy(String title, String content, Integer num, int i, String str, boolean z, String selectionType, Exception exc) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(selectionType, "selectionType");
        return new PushGuideHeaderContentModel(title, content, num, i, str, z, selectionType, exc);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PushGuideHeaderContentModel)) {
            return false;
        }
        PushGuideHeaderContentModel pushGuideHeaderContentModel = (PushGuideHeaderContentModel) obj;
        return Intrinsics.areEqual(this.title, pushGuideHeaderContentModel.title) && Intrinsics.areEqual(this.content, pushGuideHeaderContentModel.content) && Intrinsics.areEqual(this.subIconDrawableType, pushGuideHeaderContentModel.subIconDrawableType) && this.priority == pushGuideHeaderContentModel.priority && Intrinsics.areEqual(this.avatarUrl, pushGuideHeaderContentModel.avatarUrl) && this.isFromConversation == pushGuideHeaderContentModel.isFromConversation && Intrinsics.areEqual(this.selectionType, pushGuideHeaderContentModel.selectionType) && Intrinsics.areEqual(this.err, pushGuideHeaderContentModel.err);
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.content.hashCode()) * 31;
        Integer num = this.subIconDrawableType;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.priority) * 31;
        String str = this.avatarUrl;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + (this.isFromConversation ? 1231 : 1237)) * 31) + this.selectionType.hashCode()) * 31;
        Exception exc = this.err;
        return iHashCode3 + (exc != null ? exc.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushGuideHeaderContentModel(title=");
        sb.append(this.title);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", subIconDrawableType=");
        sb.append(this.subIconDrawableType);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(", avatarUrl=");
        sb.append(this.avatarUrl);
        sb.append(", isFromConversation=");
        sb.append(this.isFromConversation);
        sb.append(", selectionType=");
        sb.append(this.selectionType);
        sb.append(", err=");
        sb.append(this.err);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getContent() {
        return this.content;
    }

    public final Exception getErr() {
        return this.err;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getSelectionType() {
        return this.selectionType;
    }

    public final Integer getSubIconDrawableType() {
        return this.subIconDrawableType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isFromConversation() {
        return this.isFromConversation;
    }

    public final boolean isFailure() {
        if (this.err != null) {
            return true;
        }
        return false;
    }

    public PushGuideHeaderContentModel() {
        this("", "", null, UserPublishActiveness.INVALID_VALUE, null, false, "", null);
    }

    public PushGuideHeaderContentModel(String title, String content, Integer num, int i, String str, boolean z, String selectionType, Exception exc) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(selectionType, "selectionType");
        this.title = title;
        this.content = content;
        this.subIconDrawableType = num;
        this.priority = i;
        this.avatarUrl = str;
        this.isFromConversation = z;
        this.selectionType = selectionType;
        this.err = exc;
    }
}
