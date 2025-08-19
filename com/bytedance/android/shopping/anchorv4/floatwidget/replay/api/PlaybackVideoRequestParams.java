package com.bytedance.android.shopping.anchorv4.floatwidget.replay.api;

import X.C336560D1f;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PlaybackVideoRequestParams implements Serializable {
    public static final C336560D1f Companion = new C336560D1f();
    public final String authorId;
    public final String enterScene;
    public final String entranceInfo;
    public final String fragmentId;
    public final int isHighlight;
    public final String productId;
    public final String promotionId;
    public final String roomId;
    public final String secAuthorId;
    public final String sourcePage;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getEnterScene() {
        return this.enterScene;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final String getFragmentId() {
        return this.fragmentId;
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

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final int isHighlight() {
        return this.isHighlight;
    }

    public PlaybackVideoRequestParams(String promotionId, String roomId, String authorId, String secAuthorId, String str, String str2, String str3, String str4, String str5, int i) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        this.promotionId = promotionId;
        this.roomId = roomId;
        this.authorId = authorId;
        this.secAuthorId = secAuthorId;
        this.productId = str;
        this.sourcePage = str2;
        this.entranceInfo = str3;
        this.enterScene = str4;
        this.fragmentId = str5;
        this.isHighlight = i;
    }
}
