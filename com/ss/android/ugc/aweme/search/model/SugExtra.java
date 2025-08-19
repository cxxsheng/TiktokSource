package com.ss.android.ugc.aweme.search.model;

import X.C1165600gKR;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;

/* loaded from: classes20.dex */
public final class SugExtra implements Serializable {
    public static final C1165600gKR Companion = new Object() { // from class: X.0gKR
    };

    @SerializedName("sug_server_extra")
    public String sugServerExtra;

    @SerializedName("sug_source")
    public String sugSource;

    public final String getSugServerExtra() {
        return this.sugServerExtra;
    }

    public final String getSugSource() {
        return this.sugSource;
    }

    public final void setSugServerExtra(String str) {
        this.sugServerExtra = str;
    }

    public final void setSugSource(String str) {
        this.sugSource = str;
    }

    @JvmStatic
    public static final String getSugSource(SearchEnterParam searchEnterParam) {
        SugExtra sugExtra;
        String sugSource;
        Companion.getClass();
        if (searchEnterParam == null || (sugExtra = searchEnterParam.getSugExtra()) == null || (sugSource = sugExtra.getSugSource()) == null) {
            return "ecom_order";
        }
        return sugSource;
    }
}
