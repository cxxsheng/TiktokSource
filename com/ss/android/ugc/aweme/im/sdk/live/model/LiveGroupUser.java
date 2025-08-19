package com.ss.android.ugc.aweme.im.sdk.live.model;

import com.bd.im.model.live.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LiveGroupUser {

    @SerializedName("avatar_thumb")
    public final ImageModel avatar;

    @SerializedName("id")
    public final long id;

    @SerializedName("nickname")
    public final String name;

    public final LiveGroupUser copy(long j, String str, ImageModel imageModel) {
        return new LiveGroupUser(j, str, imageModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveGroupUser)) {
            return false;
        }
        LiveGroupUser liveGroupUser = (LiveGroupUser) obj;
        return this.id == liveGroupUser.id && Intrinsics.areEqual(this.name, liveGroupUser.name) && Intrinsics.areEqual(this.avatar, liveGroupUser.avatar);
    }

    public int hashCode() {
        long j = this.id;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.name;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        ImageModel imageModel = this.avatar;
        return iHashCode + (imageModel != null ? imageModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveGroupUser(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", avatar=");
        sb.append(this.avatar);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImageModel getAvatar() {
        return this.avatar;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public LiveGroupUser() {
        this(0L, "", null);
    }

    public LiveGroupUser(long j, String str, ImageModel imageModel) {
        this.id = j;
        this.name = str;
        this.avatar = imageModel;
    }
}
