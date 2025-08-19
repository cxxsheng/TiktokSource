package com.ss.android.ugc.effectmanager.model;

/* loaded from: classes47.dex */
public class ModelInfoTemplate extends com.ss.ugc.effectplatform.model.algorithm.ModelInfo {
    public ExtendedUrlModel fileUrl;
    public final transient com.ss.ugc.effectplatform.model.algorithm.ModelInfo kModelInfo;

    public com.ss.ugc.effectplatform.model.algorithm.ModelInfo getKModelInfo() {
        return this.kModelInfo;
    }

    public ModelInfoTemplate() {
        this(null);
    }

    public String getMD5() {
        com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel file_url = getFile_url();
        if (file_url == null) {
            return null;
        }
        return file_url.getUri();
    }

    public ExtendedUrlModel getFileUrl() {
        com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel file_url;
        com.ss.ugc.effectplatform.model.algorithm.ModelInfo kModelInfo = getKModelInfo();
        if (kModelInfo == null || (file_url = kModelInfo.getFile_url()) == null) {
            file_url = super.getFile_url();
        }
        return new ExtendedUrlModel(file_url);
    }

    public ModelInfoTemplate(com.ss.ugc.effectplatform.model.algorithm.ModelInfo modelInfo) {
        super("", "", "", null, 0L, 0, 1);
        this.kModelInfo = modelInfo;
    }

    public void setFileUrl(ExtendedUrlModel extendedUrlModel) {
        this.fileUrl = extendedUrlModel;
        com.ss.ugc.effectplatform.model.algorithm.ModelInfo kModelInfo = getKModelInfo();
        if (kModelInfo != null) {
            kModelInfo.setFile_url(extendedUrlModel);
        }
        super.setFile_url(extendedUrlModel);
    }
}
