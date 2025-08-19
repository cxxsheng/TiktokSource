package com.lynx.tasm.core.resource;

import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.LynxResourceResponse;
import com.lynx.tasm.resourceprovider.template.LynxTemplateResourceFetcher;
import com.lynx.tasm.resourceprovider.template.TemplateProviderResult;

/* loaded from: classes26.dex */
public class TemplateLoaderHelper {
    public final LynxTemplateResourceFetcher mTemplateFetcher;

    public boolean hasTemplateFetcher() {
        if (this.mTemplateFetcher != null) {
            return true;
        }
        return false;
    }

    public TemplateLoaderHelper(LynxTemplateResourceFetcher lynxTemplateResourceFetcher) {
        this.mTemplateFetcher = lynxTemplateResourceFetcher;
    }

    public void fetchTemplateByGenericTemplateFetcher(String str, final TemplateResourceCallback templateResourceCallback) {
        this.mTemplateFetcher.fetchTemplate(new LynxResourceRequest(str, LynxResourceRequest.LynxResourceType.LynxResourceTypeTemplate), new LynxResourceCallback<TemplateProviderResult>() { // from class: com.lynx.tasm.core.resource.TemplateLoaderHelper.1
            @Override // com.lynx.tasm.resourceprovider.LynxResourceCallback
            public void onResponse(LynxResourceResponse<TemplateProviderResult> lynxResourceResponse) {
                byte[] templateBinary;
                TemplateBundle templateBundle;
                boolean z;
                TemplateProviderResult data = lynxResourceResponse.getData();
                String message = null;
                if (data != null) {
                    templateBinary = data.getTemplateBinary();
                    templateBundle = data.getTemplateBundle();
                } else {
                    templateBinary = null;
                    templateBundle = null;
                }
                if (lynxResourceResponse.getError() != null) {
                    message = lynxResourceResponse.getError().getMessage();
                }
                TemplateResourceCallback templateResourceCallback2 = templateResourceCallback;
                if (lynxResourceResponse.getState() == LynxResourceResponse.ResponseState.SUCCESS) {
                    z = true;
                } else {
                    z = false;
                }
                templateResourceCallback2.onTemplateLoaded(z, templateBinary, templateBundle, message);
            }
        });
    }
}
