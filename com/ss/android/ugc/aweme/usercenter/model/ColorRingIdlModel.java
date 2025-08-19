package com.ss.android.ugc.aweme.usercenter.model;

import X.C1760190vnS;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class ColorRingIdlModel extends BaseIdlModel {

    @SerializedName("items")
    public List<C1760190vnS> items = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("notes")
    public UCNotesInfo notes;

    @SerializedName("uid")
    public String uid;

    public final List<C1760190vnS> getItems() {
        return this.items;
    }

    public final UCNotesInfo getNotes() {
        return this.notes;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel
    public String getPrimaryKey() {
        String str = this.uid;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void setNotes(UCNotesInfo uCNotesInfo) {
        this.notes = uCNotesInfo;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setItems(List<C1760190vnS> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public final void copyFrom(ColorRingIdlModel from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String str = from.uid;
        if (str == null) {
            str = "";
        }
        this.uid = str;
        this.items = from.items;
        this.notes = from.notes;
    }
}
