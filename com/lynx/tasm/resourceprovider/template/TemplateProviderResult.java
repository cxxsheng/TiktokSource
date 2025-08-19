package com.lynx.tasm.resourceprovider.template;

import com.lynx.tasm.TemplateBundle;

/* loaded from: classes26.dex */
public class TemplateProviderResult {
    public byte[] templateBinary;
    public TemplateBundle templateBundle;

    public byte[] getTemplateBinary() {
        return this.templateBinary;
    }

    public TemplateBundle getTemplateBundle() {
        return this.templateBundle;
    }

    public static TemplateProviderResult fromBinary(byte[] bArr) {
        TemplateProviderResult templateProviderResult = new TemplateProviderResult();
        templateProviderResult.templateBinary = bArr;
        return templateProviderResult;
    }

    public static TemplateProviderResult fromTemplateBundle(TemplateBundle templateBundle) {
        TemplateProviderResult templateProviderResult = new TemplateProviderResult();
        templateProviderResult.templateBundle = templateBundle;
        return templateProviderResult;
    }
}
