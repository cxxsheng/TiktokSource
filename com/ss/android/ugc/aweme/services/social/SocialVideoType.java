package com.ss.android.ugc.aweme.services.social;

import X.C0LL6;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SocialVideoType {
    public static final Companion Companion = new Companion();
    public final int categoryDA;
    public final String contentType;
    public final String enterfrom;
    public final boolean isOwnVideo;
    public final String panel;
    public final Map<Integer, C0LL6> relatedReviewContents;
    public final String shootEnterFrom;
    public final String shootWay;
    public final int socialExpressType;

    public static final class Companion {
    }

    public final int getCategoryDA() {
        return this.categoryDA;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getEnterfrom() {
        return this.enterfrom;
    }

    public final String getPanel() {
        return this.panel;
    }

    public final Map<Integer, C0LL6> getRelatedReviewContents() {
        return this.relatedReviewContents;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final int getSocialExpressType() {
        return this.socialExpressType;
    }

    public final boolean isOwnVideo() {
        return this.isOwnVideo;
    }

    public SocialVideoType(int i, String shootWay, String enterfrom, String shootEnterFrom, String contentType, String panel, boolean z, int i2, Map<Integer, C0LL6> map) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterfrom, "enterfrom");
        Intrinsics.checkNotNullParameter(shootEnterFrom, "shootEnterFrom");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.categoryDA = i;
        this.shootWay = shootWay;
        this.enterfrom = enterfrom;
        this.shootEnterFrom = shootEnterFrom;
        this.contentType = contentType;
        this.panel = panel;
        this.isOwnVideo = z;
        this.socialExpressType = i2;
        this.relatedReviewContents = map;
    }
}
