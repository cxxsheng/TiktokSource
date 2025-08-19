package com.ss.android.ugc.aweme.services.template;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CategoryResp;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CollectResp;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ImuseTemplateServiceDefault implements IImuseTemplateService {
    @Override // com.ss.android.ugc.aweme.services.template.IImuseTemplateService
    public Pair<Integer, String> getCurrentApplyTemplateInfo(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.template.IImuseTemplateService
    public List<Long> getNLEFeatureBits() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.services.template.IImuseTemplateService
    public Observable<CollectResp> collectTemplate(String templateId, boolean z) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Observable<CollectResp> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }

    @Override // com.ss.android.ugc.aweme.services.template.IImuseTemplateService
    public Observable<CategoryResp> getTemplateById(List<String> templateIds, int i) {
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
        Observable<CategoryResp> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }
}
