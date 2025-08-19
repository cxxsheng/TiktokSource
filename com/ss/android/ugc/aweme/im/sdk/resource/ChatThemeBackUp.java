package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes6.dex */
public final class ChatThemeBackUp implements Serializable, Parcelable {
    public static final Parcelable.Creator<ChatThemeBackUp> CREATOR = new C445510HSg(ChatThemeBackUp.class);

    @SerializedName("for_group_chat")
    public List<ChatTheme> groupThemeList;

    @SerializedName("for_single_chat")
    public List<ChatTheme> singleThemeList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.singleThemeList);
        parcel.writeTypedList(this.groupThemeList);
    }

    public ChatThemeBackUp() {
    }

    public final List<ChatTheme> getGroupThemeList() {
        return this.groupThemeList;
    }

    public final List<ChatTheme> getSingleThemeList() {
        return this.singleThemeList;
    }

    public final void setGroupThemeList(List<ChatTheme> list) {
        this.groupThemeList = list;
    }

    public final void setSingleThemeList(List<ChatTheme> list) {
        this.singleThemeList = list;
    }

    public ChatThemeBackUp(Parcel parcel) {
        Parcelable.Creator<ChatTheme> creator = ChatTheme.CREATOR;
        this.singleThemeList = parcel.createTypedArrayList(creator);
        this.groupThemeList = parcel.createTypedArrayList(creator);
    }
}
