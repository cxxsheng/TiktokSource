package com.ss.android.ugc.aweme.editsticker.delegate;

import X.InterfaceC737870SqE;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.social.SocialData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class RecordShortVideoContextDataDelegate implements InterfaceC737870SqE {
    public final ShortVideoContext LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC737870SqE
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC737870SqE
    public final String getPoiData() {
        return this.LIZ.Q;
    }

    @Override // X.InterfaceC737870SqE
    public final EditContextModel getEditContextModel() {
        return (EditContextModel) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC737870SqE
    public final EditReportModel getEditReportModel() {
        EditReportModel editReportModel = this.LIZ.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        return editReportModel;
    }

    @Override // X.InterfaceC737870SqE
    public final FeatureConfig getFeatureConfig() {
        Creation creation = this.LIZ.U6;
        if (creation != null) {
            return creation.getFeatureConfig();
        }
        return null;
    }

    @Override // X.InterfaceC737870SqE
    public final PublishModel getPublishModel() {
        PublishModel publishModel = this.LIZ.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        return publishModel;
    }

    @Override // X.InterfaceC737870SqE
    public final SocialData getSocialData() {
        SocialData socialData = this.LIZ.getSocialData();
        Intrinsics.checkNotNullExpressionValue(socialData, "getSocialData(...)");
        return socialData;
    }

    public RecordShortVideoContextDataDelegate(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ = shortVideoContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 102));
    }
}
