package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords;

import X.C0GUD;
import X.C0GXS;
import X.C419680GQx;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RecommendKeywordUIManager {
    public static final /* synthetic */ int LJII = 0;
    public RecyclerView LIZ;
    public final C0GUD LIZIZ = new C0GUD(this);
    public LineStatus LIZJ = LineStatus.Double;
    public Function2<? super C419680GQx, ? super Integer, Boolean> LIZLLL = AFLambdaS422S0000000_9.get$arr$(47);
    public Function2<? super C419680GQx, ? super Integer, Unit> LJ = AFLambdaS422S0000000_9.get$arr$(46);
    public Function2<? super C419680GQx, ? super Integer, Unit> LJFF = AFLambdaS422S0000000_9.get$arr$(45);
    public Function2<? super C419680GQx, ? super Integer, Unit> LJI = AFLambdaS422S0000000_9.get$arr$(44);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LineStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LineStatus[] $VALUES;
        public static final LineStatus Double;
        public static final LineStatus Single;

        public static EnumEntries<LineStatus> getEntries() {
            return $ENTRIES;
        }

        public static LineStatus[] values() {
            return (LineStatus[]) $VALUES.clone();
        }

        static {
            LineStatus lineStatus = new LineStatus("Single", 0);
            Single = lineStatus;
            LineStatus lineStatus2 = new LineStatus("Double", 1);
            Double = lineStatus2;
            LineStatus[] lineStatusArr = {lineStatus, lineStatus2};
            $VALUES = lineStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lineStatusArr);
        }

        public static LineStatus valueOf(String str) {
            return (LineStatus) Enum.valueOf(LineStatus.class, str);
        }

        public LineStatus(String str, int i) {
        }
    }

    public final void LIZ(LineStatus lineStatus) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        Intrinsics.checkNotNullParameter(lineStatus, "lineStatus");
        if (lineStatus == this.LIZJ) {
            return;
        }
        this.LIZJ = lineStatus;
        RecyclerView recyclerView = this.LIZ;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
            int i = 1;
            if (C0GXS.LIZ[this.LIZJ.ordinal()] != 1) {
                i = 2;
            }
            staggeredGridLayoutManager.setSpanCount(i);
        }
    }
}
