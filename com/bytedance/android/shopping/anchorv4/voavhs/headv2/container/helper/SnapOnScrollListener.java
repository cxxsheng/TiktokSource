package com.bytedance.android.shopping.anchorv4.voavhs.headv2.container.helper;

import X.C330610Cqu;
import X.C330940CrR;
import X.InterfaceC330850CrI;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SnapOnScrollListener extends RecyclerView.OnScrollListener {
    public final SnapHelper a;
    public final Behavior b;
    public final InterfaceC330850CrI c;
    public int d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Behavior {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Behavior[] $VALUES;
        public static final Behavior NOTIFY_ON_SCROLL;
        public static final Behavior NOTIFY_ON_SCROLL_STATE_IDLE;

        public static EnumEntries<Behavior> getEntries() {
            return $ENTRIES;
        }

        public static Behavior[] values() {
            return (Behavior[]) $VALUES.clone();
        }

        static {
            Behavior behavior = new Behavior("NOTIFY_ON_SCROLL", 0);
            NOTIFY_ON_SCROLL = behavior;
            Behavior behavior2 = new Behavior("NOTIFY_ON_SCROLL_STATE_IDLE", 1);
            NOTIFY_ON_SCROLL_STATE_IDLE = behavior2;
            Behavior[] behaviorArr = {behavior, behavior2};
            $VALUES = behaviorArr;
            $ENTRIES = EnumEntriesKt.enumEntries(behaviorArr);
        }

        public static Behavior valueOf(String str) {
            return (Behavior) Enum.valueOf(Behavior.class, str);
        }

        public Behavior(String str, int i) {
        }
    }

    public final void LLJJIJIL(RecyclerView recyclerView) {
        View viewFindSnapView;
        SnapHelper snapHelper = this.a;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int position = -1;
        if (layoutManager != null && (viewFindSnapView = snapHelper.findSnapView(layoutManager)) != null) {
            position = layoutManager.getPosition(viewFindSnapView);
        }
        if (this.d != position) {
            InterfaceC330850CrI interfaceC330850CrI = this.c;
            if (interfaceC330850CrI != null) {
                interfaceC330850CrI.LIZ(position);
            }
            this.d = position;
        }
    }

    public SnapOnScrollListener(C330940CrR snapHelper, C330610Cqu c330610Cqu) {
        Behavior behavior = Behavior.NOTIFY_ON_SCROLL_STATE_IDLE;
        Intrinsics.checkNotNullParameter(snapHelper, "snapHelper");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.a = snapHelper;
        this.b = behavior;
        this.c = c330610Cqu;
        this.d = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.b == Behavior.NOTIFY_ON_SCROLL_STATE_IDLE && i == 0) {
            LLJJIJIL(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Behavior behavior = this.b;
        if (behavior == Behavior.NOTIFY_ON_SCROLL) {
            LLJJIJIL(recyclerView);
        } else {
            if (behavior != Behavior.NOTIFY_ON_SCROLL_STATE_IDLE || i != 0 || i2 != 0) {
                return;
            }
            LLJJIJIL(recyclerView);
        }
    }
}
