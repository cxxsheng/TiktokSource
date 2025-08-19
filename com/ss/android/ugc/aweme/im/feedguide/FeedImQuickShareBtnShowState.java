package com.ss.android.ugc.aweme.im.feedguide;

import X.C2249021Ctd;
import X.C2249031Cte;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public abstract class FeedImQuickShareBtnShowState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedImQuickShareBtnShowState[] $VALUES;
    public static final FeedImQuickShareBtnShowState DISMISS;
    public static final FeedImQuickShareBtnShowState NONE;
    public static final FeedImQuickShareBtnShowState SHOWN;
    public static final FeedImQuickShareBtnShowState UNBIND;

    public FeedImQuickShareBtnShowState() {
        throw null;
    }

    public static EnumEntries<FeedImQuickShareBtnShowState> getEntries() {
        return $ENTRIES;
    }

    public abstract FeedImQuickShareBtnShowState trans(FeedImQuickShareBtnShowState feedImQuickShareBtnShowState);

    public static FeedImQuickShareBtnShowState[] values() {
        return (FeedImQuickShareBtnShowState[]) $VALUES.clone();
    }

    static {
        FeedImQuickShareBtnShowState feedImQuickShareBtnShowState = new FeedImQuickShareBtnShowState("NONE", 0) { // from class: com.ss.android.ugc.aweme.im.feedguide.FeedImQuickShareBtnShowState.NONE
            @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImQuickShareBtnShowState
            public FeedImQuickShareBtnShowState trans(FeedImQuickShareBtnShowState toState) {
                Intrinsics.checkNotNullParameter(toState, "toState");
                FeedImQuickShareBtnShowState feedImQuickShareBtnShowState2 = FeedImQuickShareBtnShowState.SHOWN;
                if (feedImQuickShareBtnShowState2 != toState) {
                    return this;
                }
                return feedImQuickShareBtnShowState2;
            }
        };
        NONE = feedImQuickShareBtnShowState;
        FeedImQuickShareBtnShowState feedImQuickShareBtnShowState2 = new FeedImQuickShareBtnShowState("SHOWN", 1) { // from class: com.ss.android.ugc.aweme.im.feedguide.FeedImQuickShareBtnShowState.SHOWN
            @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImQuickShareBtnShowState
            public FeedImQuickShareBtnShowState trans(FeedImQuickShareBtnShowState toState) {
                Intrinsics.checkNotNullParameter(toState, "toState");
                int i = C2249021Ctd.LIZ[toState.ordinal()];
                if (i != 1 && i != 2) {
                    return this;
                }
                return toState;
            }
        };
        SHOWN = feedImQuickShareBtnShowState2;
        FeedImQuickShareBtnShowState feedImQuickShareBtnShowState3 = new FeedImQuickShareBtnShowState("UNBIND", 2) { // from class: com.ss.android.ugc.aweme.im.feedguide.FeedImQuickShareBtnShowState.UNBIND
            @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImQuickShareBtnShowState
            public FeedImQuickShareBtnShowState trans(FeedImQuickShareBtnShowState toState) {
                Intrinsics.checkNotNullParameter(toState, "toState");
                int i = C2249031Cte.LIZ[toState.ordinal()];
                if (i != 1 && i != 2) {
                    return this;
                }
                return toState;
            }
        };
        UNBIND = feedImQuickShareBtnShowState3;
        FeedImQuickShareBtnShowState feedImQuickShareBtnShowState4 = new FeedImQuickShareBtnShowState("DISMISS", 3) { // from class: com.ss.android.ugc.aweme.im.feedguide.FeedImQuickShareBtnShowState.DISMISS
            @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImQuickShareBtnShowState
            public FeedImQuickShareBtnShowState trans(FeedImQuickShareBtnShowState toState) {
                Intrinsics.checkNotNullParameter(toState, "toState");
                return this;
            }
        };
        DISMISS = feedImQuickShareBtnShowState4;
        FeedImQuickShareBtnShowState[] feedImQuickShareBtnShowStateArr = {feedImQuickShareBtnShowState, feedImQuickShareBtnShowState2, feedImQuickShareBtnShowState3, feedImQuickShareBtnShowState4};
        $VALUES = feedImQuickShareBtnShowStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedImQuickShareBtnShowStateArr);
    }

    public static FeedImQuickShareBtnShowState valueOf(String str) {
        return (FeedImQuickShareBtnShowState) Enum.valueOf(FeedImQuickShareBtnShowState.class, str);
    }

    public FeedImQuickShareBtnShowState(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
