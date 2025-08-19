package com.ss.android.ugc.aweme.story.shootvideo.edit.atfriends;

import X.C693450R1w;
import X.C693740R2z;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StoryEditAtFriendsState extends UiState {
    public final String curStr;
    public final boolean isGetNewAt;
    public final String searchKey;
    public final C693450R1w selectAtFriend;
    public final UI ui;

    public final C693450R1w component5() {
        return null;
    }

    public final StoryEditAtFriendsState copy(UI ui, String str, boolean z, String str2, C693450R1w c693450R1w) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new StoryEditAtFriendsState(ui, str, z, str2, c693450R1w);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoryEditAtFriendsState)) {
            return false;
        }
        StoryEditAtFriendsState storyEditAtFriendsState = (StoryEditAtFriendsState) obj;
        return Intrinsics.areEqual(this.ui, storyEditAtFriendsState.ui) && Intrinsics.areEqual(this.curStr, storyEditAtFriendsState.curStr) && this.isGetNewAt == storyEditAtFriendsState.isGetNewAt && Intrinsics.areEqual(this.searchKey, storyEditAtFriendsState.searchKey) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final C693450R1w getSelectAtFriend() {
        return null;
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        String str = this.curStr;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.isGetNewAt ? 1231 : 1237)) * 31;
        String str2 = this.searchKey;
        return (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryEditAtFriendsState(ui=");
        sb.append(this.ui);
        sb.append(", curStr=");
        sb.append(this.curStr);
        sb.append(", isGetNewAt=");
        sb.append(this.isGetNewAt);
        sb.append(", searchKey=");
        sb.append(this.searchKey);
        sb.append(", selectAtFriend=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCurStr() {
        return this.curStr;
    }

    public final String getSearchKey() {
        return this.searchKey;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final boolean isGetNewAt() {
        return this.isGetNewAt;
    }

    public StoryEditAtFriendsState() {
        this(new C693740R2z(), null, false, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryEditAtFriendsState(UI ui, String str, boolean z, String str2, C693450R1w c693450R1w) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.curStr = str;
        this.isGetNewAt = z;
        this.searchKey = str2;
    }
}
