package com.bytedance.android.livesdk.livecommerce.skin.model.tab;

import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinTabUIConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ECLiveSkinTabEnhanceElement implements Serializable {

    @SerializedName("style")
    public final ECLiveSkinTabUIConfig style;

    public final ECLiveSkinTabEnhanceElement copy(ECLiveSkinTabUIConfig eCLiveSkinTabUIConfig) {
        return new ECLiveSkinTabEnhanceElement(eCLiveSkinTabUIConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ECLiveSkinTabEnhanceElement) && Intrinsics.areEqual(this.style, ((ECLiveSkinTabEnhanceElement) obj).style);
    }

    public int hashCode() {
        ECLiveSkinTabUIConfig eCLiveSkinTabUIConfig = this.style;
        if (eCLiveSkinTabUIConfig == null) {
            return 0;
        }
        return eCLiveSkinTabUIConfig.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLiveSkinTabEnhanceElement(style=");
        sb.append(this.style);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECLiveSkinTabUIConfig getStyle() {
        return this.style;
    }

    public ECLiveSkinTabEnhanceElement() {
        this(null);
    }

    public ECLiveSkinTabEnhanceElement(ECLiveSkinTabUIConfig eCLiveSkinTabUIConfig) {
        this.style = eCLiveSkinTabUIConfig;
    }
}
