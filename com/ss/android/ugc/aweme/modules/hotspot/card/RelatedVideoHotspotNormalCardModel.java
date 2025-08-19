package com.ss.android.ugc.aweme.modules.hotspot.card;

import X.C1686720tsx;
import X.C2384221IEv;
import X.C2384231IEw;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.RelatedVideoHotspotInfo;
import kotlin.jvm.internal.AFLambdaS412S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class RelatedVideoHotspotNormalCardModel implements C2Model {
    public final RelationDynamicLabel a;
    public final UrlModel b;
    public final String c;
    public final boolean d;
    public final Aweme e;
    public final RelatedVideoHotspotInfo f;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelatedVideoHotspotNormalCardModel(tag=");
        sb.append(this.a);
        sb.append(", imageUrl=");
        sb.append(this.b);
        sb.append(", desc=");
        sb.append(this.c);
        sb.append(", isSelected=");
        sb.append(this.d);
        sb.append(", aweme=");
        sb.append(this.e);
        sb.append(", hotspotInfo=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof RelatedVideoHotspotNormalCardModel)) {
            return false;
        }
        return TextUtils.equals(this.e.getAid(), ((RelatedVideoHotspotNormalCardModel) obj).e.getAid());
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final C2FeedPayloads changePayload(C2Model customUIState) {
        Intrinsics.checkNotNullParameter(customUIState, "customUIState");
        if (customUIState instanceof RelatedVideoHotspotNormalCardModel) {
            C2384221IEv c2384221IEvLIZ = C2384231IEw.LIZ(this, customUIState);
            c2384221IEvLIZ.LIZ(new C1686720tsx[]{new C1686720tsx() { // from class: X.1IF1
            }}, AFLambdaS412S0000000_52.get$arr$(39));
            c2384221IEvLIZ.LIZ(new C1686720tsx[]{new C1686720tsx() { // from class: X.1IEz
            }}, AFLambdaS412S0000000_52.get$arr$(40));
            c2384221IEvLIZ.LIZ(new C1686720tsx[]{new C1686720tsx() { // from class: X.1IEy
            }}, AFLambdaS412S0000000_52.get$arr$(41));
            c2384221IEvLIZ.LIZ(new C1686720tsx[]{new C1686720tsx() { // from class: X.1IF0
            }}, AFLambdaS412S0000000_52.get$arr$(42));
            c2384221IEvLIZ.LIZ(new C1686720tsx[]{new C1686720tsx() { // from class: X.1IEx
            }}, AFLambdaS412S0000000_52.get$arr$(43));
            return c2384221IEvLIZ.LIZJ;
        }
        return C2Model.DefaultImpls.changePayload(this, customUIState);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
        return C2Model.DefaultImpls.areContentsTheSame(this, c2Model, c2Model2);
    }

    public static RelatedVideoHotspotNormalCardModel LIZ(RelatedVideoHotspotNormalCardModel relatedVideoHotspotNormalCardModel, boolean z) {
        RelationDynamicLabel relationDynamicLabel = relatedVideoHotspotNormalCardModel.a;
        UrlModel urlModel = relatedVideoHotspotNormalCardModel.b;
        String str = relatedVideoHotspotNormalCardModel.c;
        Aweme aweme = relatedVideoHotspotNormalCardModel.e;
        RelatedVideoHotspotInfo relatedVideoHotspotInfo = relatedVideoHotspotNormalCardModel.f;
        relatedVideoHotspotNormalCardModel.getClass();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new RelatedVideoHotspotNormalCardModel(relationDynamicLabel, urlModel, str, z, aweme, relatedVideoHotspotInfo);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
        if (!(c2Model instanceof RelatedVideoHotspotNormalCardModel) || !(c2Model2 instanceof RelatedVideoHotspotNormalCardModel)) {
            return false;
        }
        RelatedVideoHotspotNormalCardModel relatedVideoHotspotNormalCardModel = (RelatedVideoHotspotNormalCardModel) c2Model;
        RelatedVideoHotspotNormalCardModel relatedVideoHotspotNormalCardModel2 = (RelatedVideoHotspotNormalCardModel) c2Model2;
        if (!Intrinsics.areEqual(relatedVideoHotspotNormalCardModel.a, relatedVideoHotspotNormalCardModel2.a) || !Intrinsics.areEqual(relatedVideoHotspotNormalCardModel.c, relatedVideoHotspotNormalCardModel2.c) || !Intrinsics.areEqual(relatedVideoHotspotNormalCardModel.b, relatedVideoHotspotNormalCardModel2.b) || relatedVideoHotspotNormalCardModel.d != relatedVideoHotspotNormalCardModel2.d || !Intrinsics.areEqual(relatedVideoHotspotNormalCardModel.e, relatedVideoHotspotNormalCardModel2.e)) {
            return false;
        }
        return true;
    }

    public RelatedVideoHotspotNormalCardModel(RelationDynamicLabel relationDynamicLabel, UrlModel urlModel, String str, boolean z, Aweme aweme, RelatedVideoHotspotInfo relatedVideoHotspotInfo) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = relationDynamicLabel;
        this.b = urlModel;
        this.c = str;
        this.d = z;
        this.e = aweme;
        this.f = relatedVideoHotspotInfo;
    }
}
