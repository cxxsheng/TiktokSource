package com.ss.android.ugc.aweme.feed.detail.diagnose;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.services.diagnose.IDiagnoseService;
import com.ss.ugc.aweme.VideoTagStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes18.dex */
public final class DiagnoseCoverDetailComponent extends AbsDetailFeedComponent<FeedParam> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnoseCoverDetailComponent(DetailFeedContext detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onDetailSuccess(Aweme aweme) {
        long jLongValue;
        String str;
        VideoTagStruct videoTagStruct;
        VideoTagStruct videoTagStruct2;
        Long longOrNull;
        if (aweme == null) {
            return;
        }
        IDiagnoseService iDiagnoseService = (IDiagnoseService) ServiceManagerExt.getOrNull(IDiagnoseService.class);
        FragmentActivity activity = getDetailFeedContext().getActivity();
        String aid = aweme.getAid();
        long j = 0;
        if (aid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(aid)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        List<VideoTagStruct> list = aweme.videoTag;
        if (list != null && (videoTagStruct2 = (VideoTagStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
            j = videoTagStruct2.tagId;
        }
        List<VideoTagStruct> list2 = aweme.videoTag;
        if (list2 == null || (videoTagStruct = (VideoTagStruct) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) == null || (str = videoTagStruct.tagName) == null) {
            str = "";
        }
        if (iDiagnoseService != null) {
            iDiagnoseService.showDiagnosePanel(activity, aweme, jLongValue, true, "data_center", j, str, AFLambdaS322S0000000_24.get$arr$(370));
        }
    }
}
