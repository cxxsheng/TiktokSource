package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AiSearchPublishModel implements ComposerPassData {
    public boolean needCustomCover;
    public String preId;

    public final AiSearchPublishModel copy(boolean z, String str) {
        return new AiSearchPublishModel(z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiSearchPublishModel)) {
            return false;
        }
        AiSearchPublishModel aiSearchPublishModel = (AiSearchPublishModel) obj;
        return this.needCustomCover == aiSearchPublishModel.needCustomCover && Intrinsics.areEqual(this.preId, aiSearchPublishModel.preId);
    }

    public int hashCode() {
        int i = (this.needCustomCover ? 1231 : 1237) * 31;
        String str = this.preId;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiSearchPublishModel(needCustomCover=");
        sb.append(this.needCustomCover);
        sb.append(", preId=");
        sb.append(this.preId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getNeedCustomCover() {
        return this.needCustomCover;
    }

    public final String getPreId() {
        return this.preId;
    }

    public AiSearchPublishModel() {
        this(false, null);
    }

    public final void setNeedCustomCover(boolean z) {
        this.needCustomCover = z;
    }

    public final void setPreId(String str) {
        this.preId = str;
    }

    public AiSearchPublishModel(boolean z, String str) {
        this.needCustomCover = z;
        this.preId = str;
    }
}
