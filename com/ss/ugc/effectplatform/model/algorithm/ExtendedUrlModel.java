package com.ss.ugc.effectplatform.model.algorithm;

import X.C2315621Fdl;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class ExtendedUrlModel implements Serializable {
    public String uri;
    public List<String> url_list;
    public List<String> zip_url_list;

    public String getUri() {
        return this.uri;
    }

    public List<String> getUrl_list() {
        return this.url_list;
    }

    public List<String> getZip_url_list() {
        return this.zip_url_list;
    }

    public ExtendedUrlModel() {
        this(new ArrayList(), null, new ArrayList());
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public void setUrl_list(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.url_list = list;
    }

    public void setZip_url_list(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.zip_url_list = list;
    }

    public final List<String> getUrl(FetchModelType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C2315621Fdl.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return getUrl_list();
            }
            throw new NoWhenBranchMatchedException();
        }
        return getZip_url_list();
    }

    public ExtendedUrlModel(List<String> url_list, String str, List<String> zip_url_list) {
        Intrinsics.checkNotNullParameter(url_list, "url_list");
        Intrinsics.checkNotNullParameter(zip_url_list, "zip_url_list");
        this.url_list = url_list;
        this.uri = str;
        this.zip_url_list = zip_url_list;
    }
}
