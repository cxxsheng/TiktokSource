package com.ss.android.ugc.aweme.search;

import X.InterfaceC1344270kyc;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes15.dex */
public class Props implements InterfaceC1344270kyc, Serializable {

    @SerializedName("children")
    public ArrayList<String> children;

    @SerializedName("desc")
    public String desc;

    @SerializedName("effect_type")
    public Integer effectType;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("id")
    public String id;

    @SerializedName("id_int64")
    public String idInt64;

    @SerializedName("name")
    public String name;

    @SerializedName("use_count")
    public int useCount;

    @Override // X.InterfaceC1344270kyc
    public List<String> children() {
        return this.children;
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

    @Override // X.InterfaceC1344270kyc
    public String name() {
        return this.name;
    }

    @Override // X.InterfaceC1344270kyc
    public int useCount() {
        return this.useCount;
    }

    @Override // X.InterfaceC1344270kyc
    public boolean isCombine() {
        Integer num = this.effectType;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }
}
