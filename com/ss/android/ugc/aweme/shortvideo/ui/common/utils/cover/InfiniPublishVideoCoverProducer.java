package com.ss.android.ugc.aweme.shortvideo.ui.common.utils.cover;

import X.C0TRM;
import X.C1114520f03;
import X.C2268221DjV;
import X.C758330Ti8;
import X.C758340Ti9;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import com.ss.android.ugc.aweme.setting.RecommendCoverExperiment2;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS332S0300000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes11.dex */
public final class InfiniPublishVideoCoverProducer extends C758340Ti9 {
    public InfiniCoverCompiler LJIJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniPublishVideoCoverProducer(CreationData creationData, List<InfiniPackData> packDataList, C758330Ti8 c758330Ti8, boolean z) {
        super(creationData, packDataList, c758330Ti8, z);
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packDataList, "packDataList");
    }

    public static final void LJ(LifecycleOwner lifecycleOwner, Function1<? super RecommendCoverBean, Unit> function1, InfiniPublishVideoCoverProducer infiniPublishVideoCoverProducer, RecommendCoverBean recommendCoverBean) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), Dispatchers.getMain(), null, new InfiniPublishVideoCoverProducer$requestRecommendCover$invokeCallback$1(function1, recommendCoverBean, infiniPublishVideoCoverProducer, null), 2, null);
    }

    public final void LIZLLL(UISlotComponent owner, PublishData publishData, Function0 startCallback, Function1 coverCallback) throws UnsupportedBranchException {
        NLEMediaSessionPublic nLEMediaSessionPublic;
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        InfiniPackData infiniPackData;
        InfiniPackSyntheticData syntheticData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(startCallback, "startCallback");
        Intrinsics.checkNotNullParameter(coverCallback, "coverCallback");
        if (!RecommendCoverExperiment2.INSTANCE.isOpen()) {
            return;
        }
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                if (C0TRM.LJI() && ComplianceServiceProvider.businessService().isPersonalRecommendOn() && CreationReviewerExtKt.g(creationData)) {
                    InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZLLL);
                    if (infiniPackData2 != null && infiniPackData2.getNleString() != null) {
                        if (this.LJIJ == null) {
                            String str = this.LJI;
                            String nleString = infiniPackData2.getNleString();
                            Intrinsics.checkNotNull(nleString);
                            InfiniCoverCompiler infiniCoverCompiler = new InfiniCoverCompiler(infiniPackData2, str, false, nleString);
                            this.LJIJ = infiniCoverCompiler;
                            infiniCoverCompiler.LJIIL(102);
                        }
                        InfiniCoverCompiler infiniCoverCompiler2 = this.LJIJ;
                        if (infiniCoverCompiler2 != null && (nLEMediaSessionPublic = infiniCoverCompiler2.LJFF) != null) {
                            InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZLLL);
                            if (infiniPackData3 != null && (originDataList = infiniPackData3.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) originDataList)) != null) {
                                startCallback.invoke();
                                if (infiniClipOriginalData.getOriginWidth() > infiniClipOriginalData.getOriginHeight() && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZLLL)) != null && (syntheticData = infiniPackData.getSyntheticData()) != null) {
                                    ((C1114520f03) nLEMediaSessionPublic.LJI()).LJJJ(syntheticData.getPreviewDrawWidth(), syntheticData.getPreviewDrawHeight());
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("new publish infini canvas width = ");
                                    sb.append(syntheticData.getPreviewDrawWidth());
                                    sb.append(", height = ");
                                    sb.append(syntheticData.getPreviewDrawHeight());
                                    StringBuilderCache.release(sb);
                                }
                                C2268221DjV.LIZ().LJIIZILJ().LJJIIZI(nLEMediaSessionPublic, owner, infiniClipOriginalData.getDuration(), infiniClipOriginalData.getOriginWidth(), infiniClipOriginalData.getOriginHeight(), this.LJI, new ALambdaS843S0100000_12(this, 311), new ALambdaS332S0300000_12((LifecycleOwner) owner, (LifecycleOwner) coverCallback, (Function1<? super RecommendCoverBean, Unit>) this, (InfiniPublishVideoCoverProducer) 8));
                                return;
                            }
                            LJ(owner, coverCallback, this, null);
                            return;
                        }
                        LJ(owner, coverCallback, this, null);
                        return;
                    }
                    LJ(owner, coverCallback, this, null);
                    return;
                }
                LJ(owner, coverCallback, this, null);
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }
}
