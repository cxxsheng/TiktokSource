package com.ss.android.ugc.aweme.story.shootvideo.edit.title;

import X.C0R1R;
import X.C693630R2o;
import X.C693740R2z;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StoryEditTitleState extends UiState {
    public final C693630R2o<AVChallenge> addedChallenge;
    public final C0R1R clearFocus;
    public final String currentText;
    public final List<TextExtraStruct> structList;
    public final UI ui;

    public final C0R1R component1() {
        return null;
    }

    public final StoryEditTitleState copy(C0R1R c0r1r, String str, List<? extends TextExtraStruct> list, C693630R2o<? extends AVChallenge> c693630R2o, UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new StoryEditTitleState(c0r1r, str, list, c693630R2o, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoryEditTitleState)) {
            return false;
        }
        StoryEditTitleState storyEditTitleState = (StoryEditTitleState) obj;
        storyEditTitleState.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.currentText, storyEditTitleState.currentText) && Intrinsics.areEqual(this.structList, storyEditTitleState.structList) && Intrinsics.areEqual(this.addedChallenge, storyEditTitleState.addedChallenge) && Intrinsics.areEqual(this.ui, storyEditTitleState.ui);
    }

    public final C0R1R getClearFocus() {
        return null;
    }

    public int hashCode() {
        String str = this.currentText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<TextExtraStruct> list = this.structList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        C693630R2o<AVChallenge> c693630R2o = this.addedChallenge;
        return ((iHashCode2 + (c693630R2o != null ? c693630R2o.hashCode() : 0)) * 31) + this.ui.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryEditTitleState(clearFocus=");
        sb.append((Object) null);
        sb.append(", currentText=");
        sb.append(this.currentText);
        sb.append(", structList=");
        sb.append(this.structList);
        sb.append(", addedChallenge=");
        sb.append(this.addedChallenge);
        sb.append(", ui=");
        sb.append(this.ui);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C693630R2o<AVChallenge> getAddedChallenge() {
        return this.addedChallenge;
    }

    public final String getCurrentText() {
        return this.currentText;
    }

    public final List<TextExtraStruct> getStructList() {
        return this.structList;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public StoryEditTitleState() {
        this(null, null, null, null, new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StoryEditTitleState(C0R1R c0r1r, String str, List<? extends TextExtraStruct> list, C693630R2o<? extends AVChallenge> c693630R2o, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.currentText = str;
        this.structList = list;
        this.addedChallenge = c693630R2o;
        this.ui = ui;
    }
}
