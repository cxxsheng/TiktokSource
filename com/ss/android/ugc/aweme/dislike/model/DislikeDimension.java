package com.ss.android.ugc.aweme.dislike.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DislikeDimension implements Serializable {
    public final int dimension_id;
    public final String en_name;
    public final String server_extra;

    public final int getDimension_id() {
        return this.dimension_id;
    }

    public final String getEn_name() {
        return this.en_name;
    }

    public final String getServer_extra() {
        return this.server_extra;
    }

    public DislikeDimension(int i, String server_extra, String en_name) {
        Intrinsics.checkNotNullParameter(server_extra, "server_extra");
        Intrinsics.checkNotNullParameter(en_name, "en_name");
        this.dimension_id = i;
        this.server_extra = server_extra;
        this.en_name = en_name;
    }
}
