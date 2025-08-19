package com.bytedance.android.livesdk.livecommerce.promotion.card;

import X.C0OIG;
import X.C621580OJl;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PromotionCardItem implements QModel {
    public final C621580OJl a;
    public final UpdateType b;
    public final C0OIG c;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PromotionCardItem) {
            return CheckNpe.checkEqual(((PromotionCardItem) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 88;
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PromotionCardItem:%s,%s,%s", LIZ());
    }

    public PromotionCardItem(C621580OJl promotionParams, UpdateType bindType, C0OIG style) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(bindType, "bindType");
        Intrinsics.checkNotNullParameter(style, "style");
        this.a = promotionParams;
        this.b = bindType;
        this.c = style;
    }
}
