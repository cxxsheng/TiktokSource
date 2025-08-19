package com.bytedance.locallife.poi.newdetail.widget.seekbar;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class SeekBarState {
    public final Function2<State, Action, Unit> LIZ;
    public State LIZIZ;
    public State LIZJ;

    public enum Action {
        PAUSE,
        RESUME,
        DRAG,
        RELEASE,
        TIMEOUT,
        FREEZE,
        UNFREEZE,
        VIDEO_CHANGE,
        RENDER_FIRST,
        SEARCH_SEEK
    }

    public enum State {
        FROZEN,
        DEFAULT,
        ACTIVE,
        DRAGGING
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SeekBarState(Function2<? super State, ? super Action, Unit> onStateChangeListener) {
        Intrinsics.checkNotNullParameter(onStateChangeListener, "onStateChangeListener");
        this.LIZ = onStateChangeListener;
        State state = State.DEFAULT;
        this.LIZIZ = state;
        this.LIZJ = state;
    }
}
