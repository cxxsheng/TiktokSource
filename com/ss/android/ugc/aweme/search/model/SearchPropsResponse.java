package com.ss.android.ugc.aweme.search.model;

import X.AbstractC1321560kNz;
import X.C1321590kO2;
import X.C1321600kO3;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;

/* loaded from: classes22.dex */
public class SearchPropsResponse extends SearchApiResult {

    @SerializedName("pops_list")
    public C1321600kO3 a;

    @SerializedName("photo_template_list")
    public C1321590kO2 b;

    public final AbstractC1321560kNz LJJLJLI() {
        C1321600kO3 c1321600kO3 = this.a;
        if (c1321600kO3 != null) {
            return c1321600kO3;
        }
        return this.b;
    }
}
