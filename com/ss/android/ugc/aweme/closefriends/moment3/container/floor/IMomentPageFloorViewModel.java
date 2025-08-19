package com.ss.android.ugc.aweme.closefriends.moment3.container.floor;

import X.C983003m5;
import X.InterfaceC1403590mWI;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes24.dex */
public interface IMomentPageFloorViewModel {
    void FL(SelectedFloorReason selectedFloorReason);

    QArchLiveData N8();

    InterfaceC1403590mWI Ni1(MomentPageFloorFloorType momentPageFloorFloorType);

    MutableLiveData P30();

    void YU(SelectedFloorReason selectedFloorReason);

    InterfaceC1403590mWI bs(FLOOR floor);

    C983003m5 c10();

    C983003m5 d41();

    C983003m5 ds();

    C983003m5 gE0();

    InterfaceC1403590mWI sL0();

    void sp(FLOOR floor, InterfaceC1403590mWI interfaceC1403590mWI, boolean z);

    MutableLiveData u81();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FLOOR {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FLOOR[] $VALUES;
        public static final FLOOR PAGE_FIRST_FLOOR;
        public static final FLOOR PAGE_SEC_FLOOR;

        public static EnumEntries<FLOOR> getEntries() {
            return $ENTRIES;
        }

        public static FLOOR[] values() {
            return (FLOOR[]) $VALUES.clone();
        }

        static {
            FLOOR floor = new FLOOR("PAGE_FIRST_FLOOR", 0);
            PAGE_FIRST_FLOOR = floor;
            FLOOR floor2 = new FLOOR("PAGE_SEC_FLOOR", 1);
            PAGE_SEC_FLOOR = floor2;
            FLOOR[] floorArr = {floor, floor2};
            $VALUES = floorArr;
            $ENTRIES = EnumEntriesKt.enumEntries(floorArr);
        }

        public static FLOOR valueOf(String str) {
            return (FLOOR) Enum.valueOf(FLOOR.class, str);
        }

        public FLOOR(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes14.dex */
    public static final class ScrollState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScrollState[] $VALUES;
        public static final ScrollState SCROLL_STATE_DRAGGING;
        public static final ScrollState SCROLL_STATE_IDLE;
        public static final ScrollState SCROLL_STATE_SETTLING;

        public static EnumEntries<ScrollState> getEntries() {
            return $ENTRIES;
        }

        public static ScrollState[] values() {
            return (ScrollState[]) $VALUES.clone();
        }

        static {
            ScrollState scrollState = new ScrollState("SCROLL_STATE_IDLE", 0);
            SCROLL_STATE_IDLE = scrollState;
            ScrollState scrollState2 = new ScrollState("SCROLL_STATE_DRAGGING", 1);
            SCROLL_STATE_DRAGGING = scrollState2;
            ScrollState scrollState3 = new ScrollState("SCROLL_STATE_SETTLING", 2);
            SCROLL_STATE_SETTLING = scrollState3;
            ScrollState[] scrollStateArr = {scrollState, scrollState2, scrollState3};
            $VALUES = scrollStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scrollStateArr);
        }

        public static ScrollState valueOf(String str) {
            return (ScrollState) Enum.valueOf(ScrollState.class, str);
        }

        public ScrollState(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes22.dex */
    public static final class SelectedFloorReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SelectedFloorReason[] $VALUES;
        public static final SelectedFloorReason FEED_CAMERA_ICON;
        public static final SelectedFloorReason JSB;
        public static final SelectedFloorReason NOTES_SHOOT;
        public static final SelectedFloorReason SPRING;
        public static final SelectedFloorReason TUTOR_VIDEO_BUTTON;

        public static EnumEntries<SelectedFloorReason> getEntries() {
            return $ENTRIES;
        }

        public static SelectedFloorReason[] values() {
            return (SelectedFloorReason[]) $VALUES.clone();
        }

        static {
            SelectedFloorReason selectedFloorReason = new SelectedFloorReason("FEED_CAMERA_ICON", 0);
            FEED_CAMERA_ICON = selectedFloorReason;
            SelectedFloorReason selectedFloorReason2 = new SelectedFloorReason("TUTOR_VIDEO_BUTTON", 1);
            TUTOR_VIDEO_BUTTON = selectedFloorReason2;
            SelectedFloorReason selectedFloorReason3 = new SelectedFloorReason("SPRING", 2);
            SPRING = selectedFloorReason3;
            SelectedFloorReason selectedFloorReason4 = new SelectedFloorReason("NOTES_SHOOT", 3);
            NOTES_SHOOT = selectedFloorReason4;
            SelectedFloorReason selectedFloorReason5 = new SelectedFloorReason("JSB", 4);
            JSB = selectedFloorReason5;
            SelectedFloorReason[] selectedFloorReasonArr = {selectedFloorReason, selectedFloorReason2, selectedFloorReason3, selectedFloorReason4, selectedFloorReason5};
            $VALUES = selectedFloorReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(selectedFloorReasonArr);
        }

        public static SelectedFloorReason valueOf(String str) {
            return (SelectedFloorReason) Enum.valueOf(SelectedFloorReason.class, str);
        }

        public SelectedFloorReason(String str, int i) {
        }
    }
}
