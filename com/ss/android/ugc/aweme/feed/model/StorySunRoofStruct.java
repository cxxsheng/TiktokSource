package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StorySunRoofStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<StorySunRoofStruct> CREATOR = new C445510HSg(StorySunRoofStruct.class);

    @SerializedName("story_group")
    public final StoryGroupStruct storyGroup;

    @SerializedName("unread_story_ids")
    public final List<String> unReadStoryIds;

    public StorySunRoofStruct(Parcel parcel) {
        this.unReadStoryIds = parcel.createStringArrayList();
        this.storyGroup = (StoryGroupStruct) parcel.readParcelable(StoryGroupStruct.class.getClassLoader());
    }

    public final StorySunRoofStruct copy(List<String> list, StoryGroupStruct storyGroupStruct) {
        return new StorySunRoofStruct(list, storyGroupStruct);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StorySunRoofStruct)) {
            return false;
        }
        StorySunRoofStruct storySunRoofStruct = (StorySunRoofStruct) obj;
        return Intrinsics.areEqual(this.unReadStoryIds, storySunRoofStruct.unReadStoryIds) && Intrinsics.areEqual(this.storyGroup, storySunRoofStruct.storyGroup);
    }

    public int hashCode() {
        List<String> list = this.unReadStoryIds;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        StoryGroupStruct storyGroupStruct = this.storyGroup;
        return iHashCode + (storyGroupStruct != null ? storyGroupStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StorySunRoofStruct(unReadStoryIds=");
        sb.append(this.unReadStoryIds);
        sb.append(", storyGroup=");
        sb.append(this.storyGroup);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.unReadStoryIds);
        parcel.writeParcelable(this.storyGroup, i);
    }

    public final StoryGroupStruct getStoryGroup() {
        return this.storyGroup;
    }

    public final List<String> getUnReadStoryIds() {
        return this.unReadStoryIds;
    }

    public StorySunRoofStruct(List<String> list, StoryGroupStruct storyGroupStruct) {
        this.unReadStoryIds = list;
        this.storyGroup = storyGroupStruct;
    }
}
