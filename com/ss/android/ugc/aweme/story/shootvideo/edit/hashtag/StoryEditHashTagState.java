package com.ss.android.ugc.aweme.story.shootvideo.edit.hashtag;

import X.C0R1R;
import X.C693740R2z;
import X.C714870RuE;
import X.C714880RuF;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.shortvideo.model.AVSearchChallengeList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StoryEditHashTagState extends UiState {
    public final C714870RuE addHashTag;
    public final C0R1R clearList;
    public final C714880RuF curStr;
    public final boolean firstEnter;
    public final boolean isGetNewChallenge;
    public final boolean searchLoading;
    public final AVSearchChallengeList searchResult;
    public final C714880RuF searchString;
    public final boolean searchSuccess;
    public final boolean shouldRemoveResponse;
    public final UI ui;

    public final C0R1R component10() {
        return null;
    }

    public final C714870RuE component11() {
        return null;
    }

    public final C714880RuF component5() {
        return null;
    }

    public final C714880RuF component9() {
        return null;
    }

    public final StoryEditHashTagState copy(UI ui, boolean z, boolean z2, boolean z3, C714880RuF c714880RuF, boolean z4, boolean z5, AVSearchChallengeList aVSearchChallengeList, C714880RuF c714880RuF2, C0R1R c0r1r, C714870RuE c714870RuE) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new StoryEditHashTagState(ui, z, z2, z3, c714880RuF, z4, z5, aVSearchChallengeList, c714880RuF2, c0r1r, c714870RuE);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoryEditHashTagState)) {
            return false;
        }
        StoryEditHashTagState storyEditHashTagState = (StoryEditHashTagState) obj;
        return Intrinsics.areEqual(this.ui, storyEditHashTagState.ui) && this.firstEnter == storyEditHashTagState.firstEnter && this.isGetNewChallenge == storyEditHashTagState.isGetNewChallenge && this.shouldRemoveResponse == storyEditHashTagState.shouldRemoveResponse && Intrinsics.areEqual((Object) null, (Object) null) && this.searchLoading == storyEditHashTagState.searchLoading && this.searchSuccess == storyEditHashTagState.searchSuccess && Intrinsics.areEqual(this.searchResult, storyEditHashTagState.searchResult) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final C714870RuE getAddHashTag() {
        return null;
    }

    public final C0R1R getClearList() {
        return null;
    }

    public final C714880RuF getCurStr() {
        return null;
    }

    public final C714880RuF getSearchString() {
        return null;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.ui.hashCode() * 31) + (this.firstEnter ? 1231 : 1237)) * 31) + (this.isGetNewChallenge ? 1231 : 1237)) * 31) + (this.shouldRemoveResponse ? 1231 : 1237)) * 31 * 31) + (this.searchLoading ? 1231 : 1237)) * 31) + (this.searchSuccess ? 1231 : 1237)) * 31;
        AVSearchChallengeList aVSearchChallengeList = this.searchResult;
        return (iHashCode + (aVSearchChallengeList == null ? 0 : aVSearchChallengeList.hashCode())) * 31 * 31 * 31;
    }

    public String toString() {
        return "StoryEditHashTagState(ui=" + this.ui + ", firstEnter=" + this.firstEnter + ", isGetNewChallenge=" + this.isGetNewChallenge + ", shouldRemoveResponse=" + this.shouldRemoveResponse + ", curStr=null, searchLoading=" + this.searchLoading + ", searchSuccess=" + this.searchSuccess + ", searchResult=" + this.searchResult + ", searchString=null, clearList=null, addHashTag=null)";
    }

    public final boolean getFirstEnter() {
        return this.firstEnter;
    }

    public final boolean getSearchLoading() {
        return this.searchLoading;
    }

    public final AVSearchChallengeList getSearchResult() {
        return this.searchResult;
    }

    public final boolean getSearchSuccess() {
        return this.searchSuccess;
    }

    public final boolean getShouldRemoveResponse() {
        return this.shouldRemoveResponse;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final boolean isGetNewChallenge() {
        return this.isGetNewChallenge;
    }

    public StoryEditHashTagState() {
        this(new C693740R2z(), true, false, false, null, false, false, null, null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryEditHashTagState(UI ui, boolean z, boolean z2, boolean z3, C714880RuF c714880RuF, boolean z4, boolean z5, AVSearchChallengeList aVSearchChallengeList, C714880RuF c714880RuF2, C0R1R c0r1r, C714870RuE c714870RuE) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.firstEnter = z;
        this.isGetNewChallenge = z2;
        this.shouldRemoveResponse = z3;
        this.searchLoading = z4;
        this.searchSuccess = z5;
        this.searchResult = aVSearchChallengeList;
    }
}
