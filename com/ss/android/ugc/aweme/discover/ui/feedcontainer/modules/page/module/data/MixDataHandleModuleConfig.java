package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MixDataHandleModuleConfig implements Serializable {
    public final Boolean flatListHelperUseTransactionV2;

    public final MixDataHandleModuleConfig copy(Boolean bool) {
        return new MixDataHandleModuleConfig(bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MixDataHandleModuleConfig) && Intrinsics.areEqual(this.flatListHelperUseTransactionV2, ((MixDataHandleModuleConfig) obj).flatListHelperUseTransactionV2);
    }

    public int hashCode() {
        Boolean bool = this.flatListHelperUseTransactionV2;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MixDataHandleModuleConfig(flatListHelperUseTransactionV2=");
        sb.append(this.flatListHelperUseTransactionV2);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getFlatListHelperUseTransactionV2() {
        return this.flatListHelperUseTransactionV2;
    }

    public MixDataHandleModuleConfig() {
        this(null);
    }

    public MixDataHandleModuleConfig(Boolean bool) {
        this.flatListHelperUseTransactionV2 = bool;
    }
}
