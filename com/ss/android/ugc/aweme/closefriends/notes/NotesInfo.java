package com.ss.android.ugc.aweme.closefriends.notes;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class NotesInfo implements Serializable {

    @SerializedName("create_time")
    public final Long createTime;

    @SerializedName("duration")
    public final Double duration;
    public final String fakeId;

    @SerializedName("has_digged")
    public boolean hasDigg;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("notes_type")
    public final Integer notesType;
    public String publishId;
    public IMomentPublishModel publishModel;
    public int scope;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_ttl")
    public final Long textTtl;

    @SerializedName("texts")
    public List<String> texts;

    public final NotesInfo copy(String str, String str2, boolean z, Long l, Long l2, Integer num, Double d, List<String> list, String str3, int i, String str4, IMomentPublishModel iMomentPublishModel) {
        return new NotesInfo(str, str2, z, l, l2, num, d, list, str3, i, str4, iMomentPublishModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotesInfo)) {
            return false;
        }
        NotesInfo notesInfo = (NotesInfo) obj;
        return Intrinsics.areEqual(this.itemId, notesInfo.itemId) && Intrinsics.areEqual(this.text, notesInfo.text) && this.hasDigg == notesInfo.hasDigg && Intrinsics.areEqual(this.createTime, notesInfo.createTime) && Intrinsics.areEqual(this.textTtl, notesInfo.textTtl) && Intrinsics.areEqual(this.notesType, notesInfo.notesType) && Intrinsics.areEqual((Object) this.duration, (Object) notesInfo.duration) && Intrinsics.areEqual(this.texts, notesInfo.texts) && Intrinsics.areEqual(this.fakeId, notesInfo.fakeId) && this.scope == notesInfo.scope && Intrinsics.areEqual(this.publishId, notesInfo.publishId) && Intrinsics.areEqual(this.publishModel, notesInfo.publishModel);
    }

    public int hashCode() {
        String str = this.itemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.hasDigg ? 1231 : 1237)) * 31;
        Long l = this.createTime;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.textTtl;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.notesType;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.duration;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        List<String> list = this.texts;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.fakeId;
        int iHashCode8 = (((iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.scope) * 31;
        String str4 = this.publishId;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        IMomentPublishModel iMomentPublishModel = this.publishModel;
        return iHashCode9 + (iMomentPublishModel != null ? iMomentPublishModel.hashCode() : 0);
    }

    public String toString() {
        return "NotesInfo(itemId=" + this.itemId + ", text=" + this.text + ", hasDigg=" + this.hasDigg + ", createTime=" + this.createTime + ", textTtl=" + this.textTtl + ", notesType=" + this.notesType + ", duration=" + this.duration + ", texts=" + this.texts + ", fakeId=" + this.fakeId + ", scope=" + this.scope + ", publishId=" + this.publishId + ", publishModel=" + this.publishModel + ')';
    }

    public final Long getCreateTime() {
        return this.createTime;
    }

    public final Double getDuration() {
        return this.duration;
    }

    public final String getFakeId() {
        return this.fakeId;
    }

    public final boolean getHasDigg() {
        return this.hasDigg;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final Integer getNotesType() {
        return this.notesType;
    }

    public final String getPublishId() {
        return this.publishId;
    }

    public final IMomentPublishModel getPublishModel() {
        return this.publishModel;
    }

    public final int getScope() {
        return this.scope;
    }

    public final String getText() {
        return this.text;
    }

    public final Long getTextTtl() {
        return this.textTtl;
    }

    public final List<String> getTexts() {
        return this.texts;
    }

    public NotesInfo() {
        this(null, null, false, null, null, null, null, null, null, 1, null, null);
    }

    public final boolean hasItem() {
        if (!StringExtKt.isNotNullOrEmpty(this.itemId) && !StringExtKt.isNotNullOrEmpty(this.fakeId)) {
            return false;
        }
        return true;
    }

    public final void setHasDigg(boolean z) {
        this.hasDigg = z;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setPublishId(String str) {
        this.publishId = str;
    }

    public final void setPublishModel(IMomentPublishModel iMomentPublishModel) {
        this.publishModel = iMomentPublishModel;
    }

    public final void setScope(int i) {
        this.scope = i;
    }

    public final void setTexts(List<String> list) {
        this.texts = list;
    }

    public NotesInfo(String str, String str2, boolean z, Long l, Long l2, Integer num, Double d, List<String> list, String str3, int i, String str4, IMomentPublishModel iMomentPublishModel) {
        this.itemId = str;
        this.text = str2;
        this.hasDigg = z;
        this.createTime = l;
        this.textTtl = l2;
        this.notesType = num;
        this.duration = d;
        this.texts = list;
        this.fakeId = str3;
        this.scope = i;
        this.publishId = str4;
        this.publishModel = iMomentPublishModel;
    }
}
