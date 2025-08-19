package com.ss.android.ugc.aweme.sticker.template;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultGenericTemplateResourceDownloader;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface IGenericTemplateRepository {
    Observable<CKGenericTemplateRecommendData> LIZ(GenericTemplateFetcherRequest genericTemplateFetcherRequest);

    DefaultGenericTemplateResourceDownloader LIZIZ();

    Observable<CKGenericTemplateRecommendData> LIZJ(GenericTemplateFetcherRequest genericTemplateFetcherRequest);

    Observable<GenericTemplatePanelData> LIZLLL(TemplateRequestModel templateRequestModel);

    Observable<CKGenericTemplateRecommendData> LJFF(GenericTemplateFetcherRequest genericTemplateFetcherRequest);
}
