package com.ss.android.ugc.aweme.sticker.panel;

import android.view.View;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes9.dex */
public interface StickerViewStateListener {
    void LIZIZ(View view);

    void LJI(AnimateState animateState);

    void LJII(AnimateState animateState);

    void LJIILLIIL();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AnimateState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnimateState[] $VALUES;
        public static final AnimateState AFTER_ANIMATE;
        public static final AnimateState BEFORE_ANIMATE;
        public static final AnimateState RUNNING_ANIMATE;

        public static EnumEntries<AnimateState> getEntries() {
            return $ENTRIES;
        }

        public static AnimateState[] values() {
            return (AnimateState[]) $VALUES.clone();
        }

        static {
            AnimateState animateState = new AnimateState("BEFORE_ANIMATE", 0);
            BEFORE_ANIMATE = animateState;
            AnimateState animateState2 = new AnimateState("RUNNING_ANIMATE", 1);
            RUNNING_ANIMATE = animateState2;
            AnimateState animateState3 = new AnimateState("AFTER_ANIMATE", 2);
            AFTER_ANIMATE = animateState3;
            AnimateState[] animateStateArr = {animateState, animateState2, animateState3};
            $VALUES = animateStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(animateStateArr);
        }

        public static AnimateState valueOf(String str) {
            return (AnimateState) Enum.valueOf(AnimateState.class, str);
        }

        public AnimateState(String str, int i) {
        }
    }
}
