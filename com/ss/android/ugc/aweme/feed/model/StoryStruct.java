package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes28.dex */
public class StoryStruct implements Serializable, Cloneable, Parcelable {

    @SerializedName("story")
    public Aweme story;

    @SerializedName("unread")
    public boolean unread;
    public static final Parcelable.Creator<StoryStruct> CREATOR = new C445510HSg(StoryStruct.class);
    public static final ProtoAdapter<StoryStruct> ADAPTER = new ProtobufStoryStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.story, i);
        parcel.writeByte(this.unread ? (byte) 1 : (byte) 0);
    }

    public Aweme getStory() {
        return this.story;
    }

    public boolean isUnread() {
        return this.unread;
    }

    public StoryStruct() {
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public StoryStruct m843clone() {
        return new StoryStruct(this.story, this.unread);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryStruct(story=");
        sb.append(this.story);
        sb.append(", unread=");
        sb.append(this.unread);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public void setStory(Aweme aweme) {
        this.story = aweme;
    }

    public void setUnread(boolean z) {
        this.unread = z;
    }

    public StoryStruct(Parcel parcel) {
        boolean z;
        this.story = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.unread = z;
    }

    public StoryStruct(Aweme aweme, boolean z) {
        this.story = aweme;
        this.unread = z;
    }

    public StoryStruct(Aweme aweme, boolean z, String str) {
        this(aweme, z);
    }
}
