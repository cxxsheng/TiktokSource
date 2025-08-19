package com.bytedance.caijing.sdk.biz.ccm.api.host;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes14.dex */
public interface ICJSideBarListener {

    public interface IActionListener {
        DotTipsState getCurrentDotTipsState();

        void updateDotTip(boolean z);

        void updateSubTitle(String str);
    }

    void onClick();

    void onComponentHide();

    void onComponentShow();

    void onRefreshData(String str);

    void onSideBarClose();

    void onSideBarOpen();

    void onViewCreated(String str, IActionListener iActionListener);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DotTipsState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DotTipsState[] $VALUES;
        public static final DotTipsState NONE;
        public static final DotTipsState NUM_DOT;
        public static final DotTipsState RED_DOT;
        public static final DotTipsState TEXT_DOT;

        public static EnumEntries<DotTipsState> getEntries() {
            return $ENTRIES;
        }

        public static DotTipsState[] values() {
            return (DotTipsState[]) $VALUES.clone();
        }

        static {
            DotTipsState dotTipsState = new DotTipsState("NONE", 0);
            NONE = dotTipsState;
            DotTipsState dotTipsState2 = new DotTipsState("RED_DOT", 1);
            RED_DOT = dotTipsState2;
            DotTipsState dotTipsState3 = new DotTipsState("NUM_DOT", 2);
            NUM_DOT = dotTipsState3;
            DotTipsState dotTipsState4 = new DotTipsState("TEXT_DOT", 3);
            TEXT_DOT = dotTipsState4;
            DotTipsState[] dotTipsStateArr = {dotTipsState, dotTipsState2, dotTipsState3, dotTipsState4};
            $VALUES = dotTipsStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dotTipsStateArr);
        }

        public static DotTipsState valueOf(String str) {
            return (DotTipsState) Enum.valueOf(DotTipsState.class, str);
        }

        public DotTipsState(String str, int i) {
        }
    }
}
