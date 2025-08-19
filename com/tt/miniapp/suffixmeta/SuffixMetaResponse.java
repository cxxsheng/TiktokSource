package com.tt.miniapp.suffixmeta;

import com.tt.miniapp.service.suffixmeta.SuffixMetaEntity;

/* loaded from: classes4.dex */
public class SuffixMetaResponse {
    public String errorMsg;
    public String originData;
    public int status;
    public SuffixMetaEntity suffixMetaEntity;

    public SuffixMetaResponse() {
        this("", null);
    }

    public SuffixMetaResponse(String str, SuffixMetaEntity suffixMetaEntity) {
        this(str, suffixMetaEntity, "");
    }

    public SuffixMetaResponse(String str, SuffixMetaEntity suffixMetaEntity, String str2) {
        this(str, suffixMetaEntity, str2, 0);
    }

    public SuffixMetaResponse(String str, SuffixMetaEntity suffixMetaEntity, String str2, int i) {
        this.originData = str;
        this.suffixMetaEntity = suffixMetaEntity;
        this.errorMsg = str2;
        this.status = i;
    }
}
