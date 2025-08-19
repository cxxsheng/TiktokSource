package com.ss.android.ugc.aweme.anchor.api.resp;

import X.C106G;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorTab;
import java.util.List;

/* loaded from: classes33.dex */
public final class AnchorSelectionResponse extends ListResponse<C106G> {

    @SerializedName("enable_search")
    public boolean a;

    @SerializedName("enable_load_more")
    public boolean b;

    @SerializedName("tabs")
    public List<AnchorTab> c;

    @SerializedName("modules")
    public List<C106G> d;

    @SerializedName("page_title")
    public String e = "";

    public final boolean LJJLIIIJLJLI() {
        return this.b;
    }

    public final boolean LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final List<AnchorTab> LJJLIIJ() {
        return this.c;
    }

    public final List<C106G> getData() {
        return this.d;
    }

    public final String getTitle() {
        return this.e;
    }
}
