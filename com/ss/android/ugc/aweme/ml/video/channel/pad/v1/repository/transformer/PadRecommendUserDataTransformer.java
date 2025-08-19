package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.transformer;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PadRecommendUserDataTransformer implements ICardTransformer {
    public static volatile PadRecommendUserDataTransformer LIZ;

    public static PadRecommendUserDataTransformer LIZJ() {
        if (LIZ == null) {
            synchronized (PadRecommendUserDataTransformer.class) {
                if (LIZ == null) {
                    LIZ = new PadRecommendUserDataTransformer();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer
    public final boolean LIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer
    public final C2Model LIZIZ(Aweme source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new C2Model() { // from class: X.0abM
            @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
            public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
            public final C2FeedPayloads changePayload(C2Model c2Model) {
                return C2Model.DefaultImpls.changePayload(this, c2Model);
            }

            @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
            public final boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
                return C2Model.DefaultImpls.areContentsTheSame(this, c2Model, c2Model2);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer
    public final boolean isMeetCondition(Aweme source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return Intrinsics.areEqual(source.getAid(), "pad_ml_recommend_user_data");
    }
}
