package com.ss.android.ugc.aweme.im.sdk.chat.setting;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AIGroupPhotoModel implements Serializable {

    @SerializedName("show_ai_model_entrance")
    public boolean showAIModelEntrance;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("negative_text")
    public String negativeText = "";

    @SerializedName("positive_text")
    public String positiveText = "";

    @SerializedName("describe")
    public String describe = "";

    @SerializedName("list")
    public ArrayList<String> typeList = new ArrayList<>();
    public ArrayList<AIGroupItem> templateList = new ArrayList<>();

    public final String getDescribe() {
        return this.describe;
    }

    public final String getNegativeText() {
        return this.negativeText;
    }

    public final String getPositiveText() {
        return this.positiveText;
    }

    public final boolean getShowAIModelEntrance() {
        return this.showAIModelEntrance;
    }

    public final ArrayList<AIGroupItem> getTemplateList() {
        return this.templateList;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ArrayList<String> getTypeList() {
        return this.typeList;
    }

    public final void setShowAIModelEntrance(boolean z) {
        this.showAIModelEntrance = z;
    }

    public final void setDescribe(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.describe = str;
    }

    public final void setNegativeText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.negativeText = str;
    }

    public final void setPositiveText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.positiveText = str;
    }

    public final void setTemplateList(ArrayList<AIGroupItem> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.templateList = arrayList;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setTypeList(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.typeList = arrayList;
    }
}
