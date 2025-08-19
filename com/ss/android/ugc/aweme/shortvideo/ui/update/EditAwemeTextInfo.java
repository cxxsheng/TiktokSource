package com.ss.android.ugc.aweme.shortvideo.ui.update;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EditAwemeTextInfo implements Serializable {

    @SerializedName("caption")
    public String caption;

    @SerializedName("is_edit_text")
    public final boolean isEditText;

    @SerializedName("is_long_text")
    public final String isLongText;

    @SerializedName("text_extra")
    public List<? extends TextExtraStruct> structList;

    @SerializedName("text")
    public final String text;

    @SerializedName("item_title")
    public String title;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.isEditText), this.text, this.isLongText, this.structList, this.caption, this.title};
    }

    public final EditAwemeTextInfo copy(boolean z, String text, String isLongText, List<? extends TextExtraStruct> structList, String caption, String title) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(isLongText, "isLongText");
        Intrinsics.checkNotNullParameter(structList, "structList");
        Intrinsics.checkNotNullParameter(caption, "caption");
        Intrinsics.checkNotNullParameter(title, "title");
        return new EditAwemeTextInfo(z, text, isLongText, structList, caption, title);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EditAwemeTextInfo) {
            return CheckNpe.checkEqual(((EditAwemeTextInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EditAwemeTextInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String getCaption() {
        return this.caption;
    }

    public final List<TextExtraStruct> getStructList() {
        return this.structList;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isEditText() {
        return this.isEditText;
    }

    public final String isLongText() {
        return this.isLongText;
    }

    public final void setCaption(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.caption = str;
    }

    public final void setStructList(List<? extends TextExtraStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.structList = list;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public EditAwemeTextInfo(boolean z, String text, String isLongText, List<? extends TextExtraStruct> structList, String caption, String title) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(isLongText, "isLongText");
        Intrinsics.checkNotNullParameter(structList, "structList");
        Intrinsics.checkNotNullParameter(caption, "caption");
        Intrinsics.checkNotNullParameter(title, "title");
        this.isEditText = z;
        this.text = text;
        this.isLongText = isLongText;
        this.structList = structList;
        this.caption = caption;
        this.title = title;
    }
}
