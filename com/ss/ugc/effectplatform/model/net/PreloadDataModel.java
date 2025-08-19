package com.ss.ugc.effectplatform.model.net;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes47.dex */
public final class PreloadDataModel implements Serializable {
    public final String id;
    public final String md5;

    public final String getId() {
        return this.id;
    }

    public final String getMd5() {
        return this.md5;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.md5.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(PreloadDataModel.class), Reflection.getOrCreateKotlinClass(obj.getClass()))) {
            return false;
        }
        PreloadDataModel preloadDataModel = (PreloadDataModel) obj;
        if (Intrinsics.areEqual(this.id, preloadDataModel.id) && Intrinsics.areEqual(this.md5, preloadDataModel.md5)) {
            return true;
        }
        return false;
    }

    public PreloadDataModel(String id, String md5) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.id = id;
        this.md5 = md5;
    }
}
