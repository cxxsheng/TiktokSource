package com.ss.android.ugc.aweme.homepage.ui.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes42.dex */
public interface OnMainTabStripScrollListener {
    void LIZ(boolean z);

    void LIZIZ();

    void LIZJ(TouchScrollState touchScrollState);

    void LIZLLL(ScrollReason scrollReason);

    void onTabSelected(String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ScrollReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScrollReason[] $VALUES;
        public static final ScrollReason DRAG_SLIDE;
        public static final ScrollReason OTHER;
        public final String reasonName;

        public static EnumEntries<ScrollReason> getEntries() {
            return $ENTRIES;
        }

        public final String getReasonName() {
            return this.reasonName;
        }

        public static ScrollReason[] values() {
            return (ScrollReason[]) $VALUES.clone();
        }

        static {
            ScrollReason scrollReason = new ScrollReason("DRAG_SLIDE", 0, "drag_slide");
            DRAG_SLIDE = scrollReason;
            ScrollReason scrollReason2 = new ScrollReason("OTHER", 1, "other");
            OTHER = scrollReason2;
            ScrollReason[] scrollReasonArr = {scrollReason, scrollReason2};
            $VALUES = scrollReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scrollReasonArr);
        }

        public static ScrollReason valueOf(String str) {
            return (ScrollReason) Enum.valueOf(ScrollReason.class, str);
        }

        public ScrollReason(String str, int i, String str2) {
            this.reasonName = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class TouchScrollState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TouchScrollState[] $VALUES;
        public static final TouchScrollState FLING;
        public static final TouchScrollState IDLE;
        public static final TouchScrollState TOUCH_SCROLL;

        public static EnumEntries<TouchScrollState> getEntries() {
            return $ENTRIES;
        }

        public static TouchScrollState[] values() {
            return (TouchScrollState[]) $VALUES.clone();
        }

        static {
            TouchScrollState touchScrollState = new TouchScrollState("IDLE", 0);
            IDLE = touchScrollState;
            TouchScrollState touchScrollState2 = new TouchScrollState("FLING", 1);
            FLING = touchScrollState2;
            TouchScrollState touchScrollState3 = new TouchScrollState("TOUCH_SCROLL", 2);
            TOUCH_SCROLL = touchScrollState3;
            TouchScrollState[] touchScrollStateArr = {touchScrollState, touchScrollState2, touchScrollState3};
            $VALUES = touchScrollStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(touchScrollStateArr);
        }

        public static TouchScrollState valueOf(String str) {
            return (TouchScrollState) Enum.valueOf(TouchScrollState.class, str);
        }

        public TouchScrollState(String str, int i) {
        }
    }
}
