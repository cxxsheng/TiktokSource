package com.ss.android.ugc.aweme.sticker.repository.params;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DataInfosConfig {
    public final DataInfos data_infos;

    public final DataInfosConfig copy(DataInfos dataInfos) {
        return new DataInfosConfig(dataInfos);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DataInfosConfig) && Intrinsics.areEqual(this.data_infos, ((DataInfosConfig) obj).data_infos);
    }

    public int hashCode() {
        DataInfos dataInfos = this.data_infos;
        if (dataInfos == null) {
            return 0;
        }
        return dataInfos.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataInfosConfig(data_infos=");
        sb.append(this.data_infos);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DataInfos getData_infos() {
        return this.data_infos;
    }

    public DataInfosConfig() {
        this(null);
    }

    public DataInfosConfig(DataInfos dataInfos) {
        this.data_infos = dataInfos;
    }
}
