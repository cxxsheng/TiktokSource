package com.ss.android.ugc.aweme.feed.llm.store;

import X.C2240201CfP;
import X.C2240211CfQ;
import X.C411540Fy9;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class LLMBarState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LLMBarState[] $VALUES;
    public static final C2240201CfP Companion;
    public static final LLMBarState STATE_CANCEL;
    public static final LLMBarState STATE_EXCLUDE;
    public static final LLMBarState STATE_HANDLE;
    public static final LLMBarState STATE_HIDE;
    public static final LLMBarState STATE_PREPARE;
    public static final LLMBarState STATE_SHOW;
    public static final Map<Integer, LLMBarState> stateMap;

    public static EnumEntries<LLMBarState> getEntries() {
        return $ENTRIES;
    }

    public static LLMBarState[] values() {
        return (LLMBarState[]) $VALUES.clone();
    }

    public final boolean isVisibleState() {
        if (this != STATE_SHOW && this != STATE_HANDLE && this != STATE_CANCEL) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1CfP] */
    static {
        LLMBarState lLMBarState = new LLMBarState("STATE_PREPARE", 0);
        STATE_PREPARE = lLMBarState;
        LLMBarState lLMBarState2 = new LLMBarState("STATE_SHOW", 1);
        STATE_SHOW = lLMBarState2;
        LLMBarState lLMBarState3 = new LLMBarState("STATE_HANDLE", 2);
        STATE_HANDLE = lLMBarState3;
        LLMBarState lLMBarState4 = new LLMBarState("STATE_CANCEL", 3);
        STATE_CANCEL = lLMBarState4;
        LLMBarState lLMBarState5 = new LLMBarState("STATE_HIDE", 4);
        STATE_HIDE = lLMBarState5;
        LLMBarState lLMBarState6 = new LLMBarState("STATE_EXCLUDE", 5);
        STATE_EXCLUDE = lLMBarState6;
        LLMBarState[] lLMBarStateArr = {lLMBarState, lLMBarState2, lLMBarState3, lLMBarState4, lLMBarState5, lLMBarState6};
        $VALUES = lLMBarStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lLMBarStateArr);
        Companion = new Object() { // from class: X.1CfP
        };
        stateMap = new LinkedHashMap();
    }

    public static LLMBarState valueOf(String str) {
        return (LLMBarState) Enum.valueOf(LLMBarState.class, str);
    }

    public LLMBarState(String str, int i) {
    }

    public final LLMBarState switchToNextState(Aweme aweme, boolean z, Integer num) {
        LLMBarState lLMBarState;
        int i = C2240211CfQ.LIZ[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        lLMBarState = STATE_HIDE;
                    } else {
                        lLMBarState = STATE_HIDE;
                    }
                } else if (z) {
                    lLMBarState = STATE_CANCEL;
                } else {
                    lLMBarState = STATE_HIDE;
                }
            } else if (z) {
                lLMBarState = STATE_HANDLE;
            } else {
                lLMBarState = STATE_HIDE;
            }
        } else {
            lLMBarState = STATE_SHOW;
        }
        stateMap.put(Integer.valueOf(C411540Fy9.LIZ(aweme, num)), lLMBarState);
        return lLMBarState;
    }

    public static /* synthetic */ LLMBarState switchToNextState$default(LLMBarState lLMBarState, Aweme aweme, boolean z, Integer num, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                num = null;
            }
            return lLMBarState.switchToNextState(aweme, z, num);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: switchToNextState");
    }
}
