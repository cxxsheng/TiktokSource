package com.ss.android.ugc.aweme.search.model;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Answer implements Serializable {

    @SerializedName("checkIdList")
    public final List<Integer> checkIdList;

    @SerializedName("checkTextList")
    public final List<String> checkTextList;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    public final Answer copy(List<Integer> checkIdList, List<String> checkTextList, String content) {
        Intrinsics.checkNotNullParameter(checkIdList, "checkIdList");
        Intrinsics.checkNotNullParameter(checkTextList, "checkTextList");
        Intrinsics.checkNotNullParameter(content, "content");
        return new Answer(checkIdList, checkTextList, content);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Answer)) {
            return false;
        }
        Answer answer = (Answer) obj;
        return Intrinsics.areEqual(this.checkIdList, answer.checkIdList) && Intrinsics.areEqual(this.checkTextList, answer.checkTextList) && Intrinsics.areEqual(this.content, answer.content);
    }

    public int hashCode() {
        return (((this.checkIdList.hashCode() * 31) + this.checkTextList.hashCode()) * 31) + this.content.hashCode();
    }

    public final List<Integer> getCheckIdList() {
        return this.checkIdList;
    }

    public final List<String> getCheckTextList() {
        return this.checkTextList;
    }

    public final String getContent() {
        return this.content;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public Answer(List<Integer> checkIdList, List<String> checkTextList, String content) {
        Intrinsics.checkNotNullParameter(checkIdList, "checkIdList");
        Intrinsics.checkNotNullParameter(checkTextList, "checkTextList");
        Intrinsics.checkNotNullParameter(content, "content");
        this.checkIdList = checkIdList;
        this.checkTextList = checkTextList;
        this.content = content;
    }
}
