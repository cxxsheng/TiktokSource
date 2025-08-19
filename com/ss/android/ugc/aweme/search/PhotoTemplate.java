package com.ss.android.ugc.aweme.search;

import X.InterfaceC1344270kyc;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes22.dex */
public class PhotoTemplate implements InterfaceC1344270kyc, Serializable {

    @SerializedName("desc")
    public String desc;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("id")
    public String id;

    @SerializedName("id_int64")
    public String idInt64;

    @SerializedName("mv_type")
    public int mvType;

    @SerializedName("name")
    public String name;

    @SerializedName("use_count")
    public int useCount;

    @Override // X.InterfaceC1344270kyc
    public List<String> children() {
        return null;
    }

    @Override // X.InterfaceC1344270kyc
    public boolean isCombine() {
        return false;
    }

    @Override // X.InterfaceC1344270kyc
    public String desc() {
        return this.desc;
    }

    @Override // X.InterfaceC1344270kyc
    public UrlModel icon() {
        return this.icon;
    }

    @Override // X.InterfaceC1344270kyc
    public String id() {
        return this.id;
    }

    public String idInt64() {
        return this.idInt64;
    }

    public int mvType() {
        return this.mvType;
    }

    @Override // X.InterfaceC1344270kyc
    public String name() {
        return this.name;
    }

    @Override // X.InterfaceC1344270kyc
    public int useCount() {
        return this.useCount;
    }
}
