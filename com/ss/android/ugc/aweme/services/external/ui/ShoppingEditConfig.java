package com.ss.android.ugc.aweme.services.external.ui;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ShoppingEditConfig {
    public final ShopCommentModel commentModel;
    public final List<String> mediaPaths;

    private Object[] getObjects() {
        return new Object[]{this.commentModel, this.mediaPaths};
    }

    public final ShoppingEditConfig copy(ShopCommentModel commentModel, List<String> mediaPaths) {
        Intrinsics.checkNotNullParameter(commentModel, "commentModel");
        Intrinsics.checkNotNullParameter(mediaPaths, "mediaPaths");
        return new ShoppingEditConfig(commentModel, mediaPaths);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShoppingEditConfig) {
            return CheckNpe.checkEqual(((ShoppingEditConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShoppingEditConfig:%s,%s", getObjects());
    }

    public final ShopCommentModel getCommentModel() {
        return this.commentModel;
    }

    public final List<String> getMediaPaths() {
        return this.mediaPaths;
    }

    public ShoppingEditConfig(ShopCommentModel commentModel, List<String> mediaPaths) {
        Intrinsics.checkNotNullParameter(commentModel, "commentModel");
        Intrinsics.checkNotNullParameter(mediaPaths, "mediaPaths");
        this.commentModel = commentModel;
        this.mediaPaths = mediaPaths;
    }
}
