package com.ss.android.ugc.aweme.socialnotice.bean;

import X.InterfaceC2242571CjE;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ViewNoticeStruct implements Serializable, InterfaceC2242571CjE {

    @SerializedName("aweme")
    public final Aweme aweme;

    @SerializedName("label_text")
    public final String labelText;

    @SerializedName("label_tracking")
    public final String labelTracking;

    @SerializedName("label_type")
    public final int labelType;

    @SerializedName("merge_count")
    public final int mergeCount;

    @SerializedName("relation_label")
    public final RelationDynamicLabel relationLabel;
    public final User user;

    @SerializedName("from_user")
    public final List<User> users;

    public final ViewNoticeStruct copy(Aweme aweme, List<? extends User> list, int i, String str, int i2, String str2, RelationDynamicLabel relationDynamicLabel, User user) {
        return new ViewNoticeStruct(aweme, list, i, str, i2, str2, relationDynamicLabel, user);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewNoticeStruct)) {
            return false;
        }
        ViewNoticeStruct viewNoticeStruct = (ViewNoticeStruct) obj;
        return Intrinsics.areEqual(this.aweme, viewNoticeStruct.aweme) && Intrinsics.areEqual(this.users, viewNoticeStruct.users) && this.mergeCount == viewNoticeStruct.mergeCount && Intrinsics.areEqual(this.labelText, viewNoticeStruct.labelText) && this.labelType == viewNoticeStruct.labelType && Intrinsics.areEqual(this.labelTracking, viewNoticeStruct.labelTracking) && Intrinsics.areEqual(this.relationLabel, viewNoticeStruct.relationLabel) && Intrinsics.areEqual(this.user, viewNoticeStruct.user);
    }

    public int hashCode() {
        Aweme aweme = this.aweme;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        List<User> list = this.users;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.mergeCount) * 31;
        String str = this.labelText;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.labelType) * 31;
        String str2 = this.labelTracking;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        RelationDynamicLabel relationDynamicLabel = this.relationLabel;
        int iHashCode5 = (iHashCode4 + (relationDynamicLabel == null ? 0 : relationDynamicLabel.hashCode())) * 31;
        User user = this.user;
        return iHashCode5 + (user != null ? user.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewNoticeStruct(aweme=");
        sb.append(this.aweme);
        sb.append(", users=");
        sb.append(this.users);
        sb.append(", mergeCount=");
        sb.append(this.mergeCount);
        sb.append(", labelText=");
        sb.append(this.labelText);
        sb.append(", labelType=");
        sb.append(this.labelType);
        sb.append(", labelTracking=");
        sb.append(this.labelTracking);
        sb.append(", relationLabel=");
        sb.append(this.relationLabel);
        sb.append(", user=");
        sb.append(this.user);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C14GB
    public Aweme getAweme() {
        return this.aweme;
    }

    @Override // X.C14GB
    public String getLabelText() {
        return this.labelText;
    }

    @Override // X.C14GB
    public String getLabelTracking() {
        return this.labelTracking;
    }

    @Override // X.C14GB
    public int getLabelType() {
        return this.labelType;
    }

    @Override // X.InterfaceC2242571CjE
    public int getMergeCount() {
        return this.mergeCount;
    }

    @Override // X.InterfaceC2242571CjE
    public RelationDynamicLabel getRelationLabel() {
        return this.relationLabel;
    }

    @Override // X.C14GB
    public User getUser() {
        return this.user;
    }

    @Override // X.InterfaceC2242571CjE
    public List<User> getUsers() {
        return this.users;
    }

    public ViewNoticeStruct() {
        this(null, null, 0, "", 0, "", null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewNoticeStruct(Aweme aweme, List<? extends User> list, int i, String str, int i2, String str2, RelationDynamicLabel relationDynamicLabel, User user) {
        this.aweme = aweme;
        this.users = list;
        this.mergeCount = i;
        this.labelText = str;
        this.labelType = i2;
        this.labelTracking = str2;
        this.relationLabel = relationDynamicLabel;
        this.user = user;
    }
}
