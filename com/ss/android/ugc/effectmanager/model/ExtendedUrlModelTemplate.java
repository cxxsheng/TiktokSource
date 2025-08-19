package com.ss.android.ugc.effectmanager.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class ExtendedUrlModelTemplate extends com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel {
    public final transient com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel kUrlModel;
    public List<String> urlList;
    public List<String> zipUrlList;

    public com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel getKUrlModel() {
        return this.kUrlModel;
    }

    public ExtendedUrlModelTemplate() {
        this(null);
    }

    public List<String> getUrlList() {
        List<String> url_list;
        com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel kUrlModel = getKUrlModel();
        if (kUrlModel == null || (url_list = kUrlModel.getUrl_list()) == null) {
            return super.getUrl_list();
        }
        return url_list;
    }

    public List<String> getZipUrlList() {
        List<String> zip_url_list;
        com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel kUrlModel = getKUrlModel();
        if (kUrlModel == null || (zip_url_list = kUrlModel.getZip_url_list()) == null) {
            return super.getZip_url_list();
        }
        return zip_url_list;
    }

    public ExtendedUrlModelTemplate(com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel extendedUrlModel) {
        super(new ArrayList(), null, new ArrayList());
        this.kUrlModel = extendedUrlModel;
        this.zipUrlList = new ArrayList();
        this.urlList = new ArrayList();
    }

    public void setUrlList(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.urlList = value;
        com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel kUrlModel = getKUrlModel();
        if (kUrlModel != null) {
            kUrlModel.setUrl_list(value);
        }
        super.setUrl_list(value);
    }

    public void setZipUrlList(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zipUrlList = value;
        com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel kUrlModel = getKUrlModel();
        if (kUrlModel != null) {
            kUrlModel.setZip_url_list(value);
        }
        super.setZip_url_list(value);
    }
}
