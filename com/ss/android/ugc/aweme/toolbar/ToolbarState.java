package com.ss.android.ugc.aweme.toolbar;

import androidx.lifecycle.LiveData;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ToolbarState extends UiState {
    public final LiveData<Boolean> hasDecorationState;
    public final LiveData<Boolean> hasMoreState;
    public final LiveData<Boolean> morePageState;
    public final UI ui;
    public final LiveData<Integer> visibleCount;

    private Object[] getObjects() {
        return new Object[]{this.ui, this.morePageState, this.hasMoreState, this.hasDecorationState, this.visibleCount};
    }

    public final ToolbarState copy(UI ui, LiveData<Boolean> morePageState, LiveData<Boolean> hasMoreState, LiveData<Boolean> hasDecorationState, LiveData<Integer> visibleCount) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(morePageState, "morePageState");
        Intrinsics.checkNotNullParameter(hasMoreState, "hasMoreState");
        Intrinsics.checkNotNullParameter(hasDecorationState, "hasDecorationState");
        Intrinsics.checkNotNullParameter(visibleCount, "visibleCount");
        return new ToolbarState(ui, morePageState, hasMoreState, hasDecorationState, visibleCount);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ToolbarState) {
            return CheckNpe.checkEqual(((ToolbarState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ToolbarState:%s,%s,%s,%s,%s", getObjects());
    }

    public final LiveData<Boolean> getHasDecorationState() {
        return this.hasDecorationState;
    }

    public final LiveData<Boolean> getHasMoreState() {
        return this.hasMoreState;
    }

    public final LiveData<Boolean> getMorePageState() {
        return this.morePageState;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final LiveData<Integer> getVisibleCount() {
        return this.visibleCount;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarState(UI ui, LiveData<Boolean> morePageState, LiveData<Boolean> hasMoreState, LiveData<Boolean> hasDecorationState, LiveData<Integer> visibleCount) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(morePageState, "morePageState");
        Intrinsics.checkNotNullParameter(hasMoreState, "hasMoreState");
        Intrinsics.checkNotNullParameter(hasDecorationState, "hasDecorationState");
        Intrinsics.checkNotNullParameter(visibleCount, "visibleCount");
        this.ui = ui;
        this.morePageState = morePageState;
        this.hasMoreState = hasMoreState;
        this.hasDecorationState = hasDecorationState;
        this.visibleCount = visibleCount;
    }
}
