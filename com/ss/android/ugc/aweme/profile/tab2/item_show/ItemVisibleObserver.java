package com.ss.android.ugc.aweme.profile.tab2.item_show;

import X.AbstractC2262411Da8;
import X.C10UV;
import X.C974800bMh;
import X.InterfaceC986940bgH;
import X.InterfaceC986970bgK;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ItemVisibleObserver {
    public final RecyclerView LIZ;
    public final ItemShowFreqManager LIZIZ;
    public final ScrollVisibleObserver LIZJ;
    public final OtherEventObserver LIZLLL;
    public final ArrayList<InterfaceC986970bgK> LJ;
    public InterfaceC986940bgH LJFF;
    public boolean LJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class VisibleReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VisibleReason[] $VALUES;
        public static final VisibleReason DATA_CHANGED;
        public static final VisibleReason PAGE_SELECTED;
        public static final VisibleReason RESUME;
        public static final VisibleReason SCROLL;

        public static EnumEntries<VisibleReason> getEntries() {
            return $ENTRIES;
        }

        public static VisibleReason[] values() {
            return (VisibleReason[]) $VALUES.clone();
        }

        static {
            VisibleReason visibleReason = new VisibleReason("SCROLL", 0);
            SCROLL = visibleReason;
            VisibleReason visibleReason2 = new VisibleReason("RESUME", 1);
            RESUME = visibleReason2;
            VisibleReason visibleReason3 = new VisibleReason("PAGE_SELECTED", 2);
            PAGE_SELECTED = visibleReason3;
            VisibleReason visibleReason4 = new VisibleReason("DATA_CHANGED", 3);
            DATA_CHANGED = visibleReason4;
            VisibleReason[] visibleReasonArr = {visibleReason, visibleReason2, visibleReason3, visibleReason4};
            $VALUES = visibleReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(visibleReasonArr);
        }

        public static VisibleReason valueOf(String str) {
            return (VisibleReason) Enum.valueOf(VisibleReason.class, str);
        }

        public VisibleReason(String str, int i) {
        }
    }

    public final void LIZIZ() {
        ScrollVisibleObserver scrollVisibleObserver = this.LIZJ;
        if (scrollVisibleObserver != null) {
            scrollVisibleObserver.LIZLLL = -1;
            scrollVisibleObserver.LJ = -1;
        }
        ItemShowFreqManager itemShowFreqManager = this.LIZIZ;
        QmiHandler.removeCallbacks2(itemShowFreqManager.LIZ, itemShowFreqManager.LIZJ);
    }

    public ItemVisibleObserver(C10UV dampScrollLayout, RecyclerView recyclerView, AbstractC2262411Da8 lifecycleOwner) {
        Intrinsics.checkNotNullParameter(dampScrollLayout, "dampScrollLayout");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = recyclerView;
        this.LIZIZ = new ItemShowFreqManager();
        this.LJ = new ArrayList<>();
        new C974800bMh(recyclerView, lifecycleOwner, this);
        this.LIZLLL = new OtherEventObserver(recyclerView, this);
        this.LIZJ = new ScrollVisibleObserver(dampScrollLayout, recyclerView, this);
    }

    public final void LIZ(RecyclerView.ViewHolder holder, int i, VisibleReason reason) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Iterator<InterfaceC986970bgK> it = this.LJ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(holder, i, reason);
        }
    }
}
