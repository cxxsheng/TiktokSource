package com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean;

import X.C19436310uE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileVisitorStruct extends User {
    public static final C19436310uE Companion = new Object() { // from class: X.10uE
    };
    public boolean isNewVisitor;
    public final Long timestamp;
    public final int type;
    public final User user;

    public final ProfileVisitorStruct copy(int i, User user, boolean z, Long l) {
        return new ProfileVisitorStruct(i, user, z, l);
    }

    @Override // com.ss.android.ugc.aweme.profile.model.User
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileVisitorStruct)) {
            return false;
        }
        ProfileVisitorStruct profileVisitorStruct = (ProfileVisitorStruct) obj;
        return this.type == profileVisitorStruct.type && Intrinsics.areEqual(this.user, profileVisitorStruct.user) && this.isNewVisitor == profileVisitorStruct.isNewVisitor && Intrinsics.areEqual(this.timestamp, profileVisitorStruct.timestamp);
    }

    @Override // com.ss.android.ugc.aweme.profile.model.User
    public int hashCode() {
        int i = this.type * 31;
        User user = this.user;
        int iHashCode = (((i + (user == null ? 0 : user.hashCode())) * 31) + (this.isNewVisitor ? 1231 : 1237)) * 31;
        Long l = this.timestamp;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileVisitorStruct(type=");
        sb.append(this.type);
        sb.append(", user=");
        sb.append(this.user);
        sb.append(", isNewVisitor=");
        sb.append(this.isNewVisitor);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public final int getType() {
        return this.type;
    }

    public final User getUser() {
        return this.user;
    }

    public final boolean isNewVisitor() {
        return this.isNewVisitor;
    }

    public ProfileVisitorStruct() {
        this(4, null, false, null);
    }

    public final void setNewVisitor(boolean z) {
        this.isNewVisitor = z;
    }

    public ProfileVisitorStruct(int i, User user, boolean z, Long l) {
        this.type = i;
        this.user = user;
        this.isNewVisitor = z;
        this.timestamp = l;
    }
}
