package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.urge;

import X.C1716780ufR;
import X.C1717130ug0;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* loaded from: classes29.dex */
public final class UrgeLeaveContent extends BaseContent {
    public static final C1716780ufR Companion = new C1716780ufR();

    @SerializedName("is_from_group_owner")
    public boolean isFromGroupOwner;

    @SerializedName("richTextInfos")
    public ArrayList<RichTextInfo> richTextInfos;

    @SerializedName("text")
    public String text = "";

    @SerializedName("index_text")
    public String indexText = "";

    @SerializedName("urge_cycle_id")
    public String urgeCycleId = "";

    @JvmStatic
    public static final UrgeLeaveContent obtain(String str, String str2, SearchableEditText searchableEditText, boolean z, String str3, List<C1717130ug0> list) {
        Companion.getClass();
        return C1716780ufR.LIZ(str, str2, searchableEditText, z, str3, list);
    }

    public final String getIndexText() {
        return this.indexText;
    }

    public final ArrayList<RichTextInfo> getRichTextInfos() {
        return this.richTextInfos;
    }

    public final String getText() {
        return this.text;
    }

    public final String getUrgeCycleId() {
        return this.urgeCycleId;
    }

    public final boolean isFromGroupOwner() {
        return this.isFromGroupOwner;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String str = this.text;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void setFromGroupOwner(boolean z) {
        this.isFromGroupOwner = z;
    }

    public final void setIndexText(String str) {
        this.indexText = str;
    }

    public final void setRichTextInfos(ArrayList<RichTextInfo> arrayList) {
        this.richTextInfos = arrayList;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setUrgeCycleId(String str) {
        this.urgeCycleId = str;
    }
}
