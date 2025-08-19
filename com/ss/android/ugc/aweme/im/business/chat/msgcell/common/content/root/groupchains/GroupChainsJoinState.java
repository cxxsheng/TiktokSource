package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupChainsJoinState extends C05I4 {
    public final Function1<Unit, Unit> clickListener;
    public final boolean isSelfMessage;
    public final boolean isWallpaperSet;
    public final boolean show;

    public final GroupChainsJoinState copy(boolean z, boolean z2, boolean z3, Function1<? super Unit, Unit> function1) {
        return new GroupChainsJoinState(z, z2, z3, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupChainsJoinState)) {
            return false;
        }
        GroupChainsJoinState groupChainsJoinState = (GroupChainsJoinState) obj;
        return this.show == groupChainsJoinState.show && this.isSelfMessage == groupChainsJoinState.isSelfMessage && this.isWallpaperSet == groupChainsJoinState.isWallpaperSet && Intrinsics.areEqual(this.clickListener, groupChainsJoinState.clickListener);
    }

    public int hashCode() {
        int i = (((((this.show ? 1231 : 1237) * 31) + (this.isSelfMessage ? 1231 : 1237)) * 31) + (this.isWallpaperSet ? 1231 : 1237)) * 31;
        Function1<Unit, Unit> function1 = this.clickListener;
        return i + (function1 == null ? 0 : function1.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupChainsJoinState(show=");
        sb.append(this.show);
        sb.append(", isSelfMessage=");
        sb.append(this.isSelfMessage);
        sb.append(", isWallpaperSet=");
        sb.append(this.isWallpaperSet);
        sb.append(", clickListener=");
        sb.append(this.clickListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Function1<Unit, Unit> getClickListener() {
        return this.clickListener;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final boolean isSelfMessage() {
        return this.isSelfMessage;
    }

    public final boolean isWallpaperSet() {
        return this.isWallpaperSet;
    }

    public GroupChainsJoinState() {
        this(true, false, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GroupChainsJoinState(boolean z, boolean z2, boolean z3, Function1<? super Unit, Unit> function1) {
        this.show = z;
        this.isSelfMessage = z2;
        this.isWallpaperSet = z3;
        this.clickListener = function1;
    }
}
