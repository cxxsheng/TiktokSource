package com.ss.android.ugc.aweme.commerce.sdk.collection;

import X.C19284410Pv;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes38.dex */
public final class CollectionGoodResponse extends CommerceBaseResponse {

    @SerializedName("willing_list")
    public List<CollectionGood> a = new ArrayList();

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("guide_bar")
    public C19284410Pv c;

    @SerializedName("total")
    public int d;

    public final List<CollectionGood> LIZ() {
        return this.a;
    }

    public final C19284410Pv LIZIZ() {
        return this.c;
    }

    public final boolean LIZJ() {
        return this.b;
    }

    public final int LIZLLL() {
        return this.d;
    }

    public final boolean LJ() {
        if (getStatusCode() == 0 && (!this.a.isEmpty())) {
            return true;
        }
        return false;
    }
}
