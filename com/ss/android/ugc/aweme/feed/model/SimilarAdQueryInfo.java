package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.model.AdDislikeModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SimilarAdQueryInfo {
    public final int adCount;
    public AdDislikeModel adDislikeModel;
    public int adFeedbackPanelStyle;
    public List<? extends AdFeedbackTag> adFeedbackTags;
    public final String awemeId;
    public final String clientExtra;
    public final String creatorId;
    public String logExtra;
    public List<String> lokiComponents;
    public final int materialType;
    public final int preSendCnt;
    public final int rit;
    public final int rt;
    public final String scene;
    public final Long similarAdCid;
    public final Long similarAdId;
    public final String similarExtra;

    public SimilarAdQueryInfo() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimilarAdQueryInfo)) {
            return false;
        }
        SimilarAdQueryInfo similarAdQueryInfo = (SimilarAdQueryInfo) obj;
        return Intrinsics.areEqual(this.awemeId, similarAdQueryInfo.awemeId) && Intrinsics.areEqual(this.similarAdCid, similarAdQueryInfo.similarAdCid) && Intrinsics.areEqual(this.similarAdId, similarAdQueryInfo.similarAdId) && Intrinsics.areEqual(this.similarExtra, similarAdQueryInfo.similarExtra) && Intrinsics.areEqual(this.clientExtra, similarAdQueryInfo.clientExtra) && Intrinsics.areEqual(this.scene, similarAdQueryInfo.scene) && this.rit == similarAdQueryInfo.rit && Intrinsics.areEqual(this.creatorId, similarAdQueryInfo.creatorId) && this.materialType == similarAdQueryInfo.materialType && this.rt == similarAdQueryInfo.rt && this.adCount == similarAdQueryInfo.adCount && this.preSendCnt == similarAdQueryInfo.preSendCnt;
    }

    public final int hashCode() {
        String str = this.awemeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.similarAdCid;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.similarAdId;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.similarExtra;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clientExtra;
        return ((((((((((((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.scene.hashCode()) * 31) + this.rit) * 31) + this.creatorId.hashCode()) * 31) + this.materialType) * 31) + this.rt) * 31) + this.adCount) * 31) + this.preSendCnt;
    }

    public final int LIZ() {
        return this.adCount;
    }

    public final AdDislikeModel LIZIZ() {
        return this.adDislikeModel;
    }

    public final int LIZJ() {
        return this.adFeedbackPanelStyle;
    }

    public final List<AdFeedbackTag> LIZLLL() {
        return this.adFeedbackTags;
    }

    public final String LJ() {
        return this.awemeId;
    }

    public final String LJFF() {
        return this.clientExtra;
    }

    public final String LJI() {
        return this.creatorId;
    }

    public final String LJII() {
        return this.logExtra;
    }

    public final List<String> LJIIIIZZ() {
        return this.lokiComponents;
    }

    public final int LJIIIZ() {
        return this.materialType;
    }

    public final int LJIIJ() {
        return this.preSendCnt;
    }

    public final int LJIIJJI() {
        return this.rit;
    }

    public final int LJIIL() {
        return this.rt;
    }

    public final String LJIILIIL() {
        return this.scene;
    }

    public final Long LJIILJJIL() {
        return this.similarAdCid;
    }

    public final Long LJIILL() {
        return this.similarAdId;
    }

    public final String LJIILLIIL() {
        return this.similarExtra;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awemeId: ");
        sb.append(this.awemeId);
        sb.append("; adid: ");
        sb.append(this.similarAdId);
        sb.append("; cid: ");
        sb.append(this.similarAdCid);
        return StringBuilderCache.release(sb);
    }

    public final void LJIIZILJ(AdDislikeModel adDislikeModel) {
        this.adDislikeModel = adDislikeModel;
    }

    public final void LJIJ(int i) {
        this.adFeedbackPanelStyle = i;
    }

    public final void LJIJI(List<? extends AdFeedbackTag> list) {
        this.adFeedbackTags = list;
    }

    public final void LJIJJ(String str) {
        this.logExtra = str;
    }

    public final void LJIJJLI(List<String> list) {
        this.lokiComponents = list;
    }

    public /* synthetic */ SimilarAdQueryInfo(int i) {
        this(null, null, null, null, null, "", 0, "", 0, 0, 0, 0);
    }

    public SimilarAdQueryInfo(String str, Long l, Long l2, String str2, String str3, String scene, int i, String creatorId, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        this.awemeId = str;
        this.similarAdCid = l;
        this.similarAdId = l2;
        this.similarExtra = str2;
        this.clientExtra = str3;
        this.scene = scene;
        this.rit = i;
        this.creatorId = creatorId;
        this.materialType = i2;
        this.rt = i3;
        this.adCount = i4;
        this.preSendCnt = i5;
    }
}
