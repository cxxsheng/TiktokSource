package com.bytedance.android.shopping.store.home.entity;

import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class WelfareCorpLabelDTO implements Serializable {

    @SerializedName("welfare_corp_label_living")
    public ECTagListDTO welfareCorpLabelLiving;

    @SerializedName("welfare_corp_label_normal")
    public ECTagListDTO welfareCorpLabelNormal;
    public ECTagListDTO welfareCorpLabelReal;

    public final ECTagListDTO getWelfareCorpLabelLiving() {
        return this.welfareCorpLabelLiving;
    }

    public final ECTagListDTO getWelfareCorpLabelNormal() {
        return this.welfareCorpLabelNormal;
    }

    public final ECTagListDTO getWelfareCorpLabelReal() {
        return this.welfareCorpLabelReal;
    }

    public final void setWelfareCorpLabelLiving(ECTagListDTO eCTagListDTO) {
        this.welfareCorpLabelLiving = eCTagListDTO;
    }

    public final void setWelfareCorpLabelNormal(ECTagListDTO eCTagListDTO) {
        this.welfareCorpLabelNormal = eCTagListDTO;
    }

    public final void setWelfareCorpLabelReal(ECTagListDTO eCTagListDTO) {
        this.welfareCorpLabelReal = eCTagListDTO;
    }
}
