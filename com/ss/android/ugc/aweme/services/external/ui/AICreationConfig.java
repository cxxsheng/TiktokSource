package com.ss.android.ugc.aweme.services.external.ui;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationConfig implements Serializable {
    public final boolean backedFromAICreation;
    public final String defaultTabKey;

    public final AICreationConfig copy(String str, boolean z) {
        return new AICreationConfig(str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationConfig)) {
            return false;
        }
        AICreationConfig aICreationConfig = (AICreationConfig) obj;
        return Intrinsics.areEqual(this.defaultTabKey, aICreationConfig.defaultTabKey) && this.backedFromAICreation == aICreationConfig.backedFromAICreation;
    }

    public int hashCode() {
        String str = this.defaultTabKey;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.backedFromAICreation ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationConfig(defaultTabKey=");
        sb.append(this.defaultTabKey);
        sb.append(", backedFromAICreation=");
        sb.append(this.backedFromAICreation);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getBackedFromAICreation() {
        return this.backedFromAICreation;
    }

    public final String getDefaultTabKey() {
        return this.defaultTabKey;
    }

    public AICreationConfig() {
        this(null, false);
    }

    public AICreationConfig(String str, boolean z) {
        this.defaultTabKey = str;
        this.backedFromAICreation = z;
    }
}
