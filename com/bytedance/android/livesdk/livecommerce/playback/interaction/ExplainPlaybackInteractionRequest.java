package com.bytedance.android.livesdk.livecommerce.playback.interaction;

import X.C620700OGb;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ExplainPlaybackInteractionRequest implements Serializable {
    public static final C620700OGb Companion = new Object() { // from class: X.0OGb
    };
    public static final long serialVersionUID = 1;
    public final String authorId;
    public final String productId;
    public final String promotionId;
    public final String roomId;
    public final String shopId;
    public final String sourcePage;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public ExplainPlaybackInteractionRequest(String promotionId, String productId, String roomId, String authorId, String shopId, String sourcePage) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        this.promotionId = promotionId;
        this.productId = productId;
        this.roomId = roomId;
        this.authorId = authorId;
        this.shopId = shopId;
        this.sourcePage = sourcePage;
    }
}
