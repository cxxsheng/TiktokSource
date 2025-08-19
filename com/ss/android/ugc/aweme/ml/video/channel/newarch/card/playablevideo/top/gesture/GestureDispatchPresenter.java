package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.gesture;

import X.AbstractC2204171B8i;
import X.C1685990trm;
import X.InterfaceC534800KrT;
import Y.ATListenerS453S0200000_33;
import android.graphics.Point;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class GestureDispatchPresenter extends AbstractC2204171B8i {
    public View c;
    public float d;
    public float e;
    public GestureState a = GestureState.END_PRESS;
    public final Point b = new Point();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 663));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GestureState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GestureState[] $VALUES;
        public static final GestureState END_PRESS;
        public static final GestureState LONG_PRESS;
        public static final GestureState MOVE_HORIZONTAL;
        public static final GestureState MOVE_VERTICAL;
        public static final GestureState START_PRESS;

        public static EnumEntries<GestureState> getEntries() {
            return $ENTRIES;
        }

        public static GestureState[] values() {
            return (GestureState[]) $VALUES.clone();
        }

        static {
            GestureState gestureState = new GestureState("START_PRESS", 0);
            START_PRESS = gestureState;
            GestureState gestureState2 = new GestureState("LONG_PRESS", 1);
            LONG_PRESS = gestureState2;
            GestureState gestureState3 = new GestureState("END_PRESS", 2);
            END_PRESS = gestureState3;
            GestureState gestureState4 = new GestureState("MOVE_HORIZONTAL", 3);
            MOVE_HORIZONTAL = gestureState4;
            GestureState gestureState5 = new GestureState("MOVE_VERTICAL", 4);
            MOVE_VERTICAL = gestureState5;
            GestureState[] gestureStateArr = {gestureState, gestureState2, gestureState3, gestureState4, gestureState5};
            $VALUES = gestureStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gestureStateArr);
        }

        public static GestureState valueOf(String str) {
            return (GestureState) Enum.valueOf(GestureState.class, str);
        }

        public GestureState(String str, int i) {
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        super.onCardClick();
        GestureState gestureState = this.a;
        GestureState gestureState2 = GestureState.END_PRESS;
        if (gestureState != gestureState2) {
            return;
        }
        getCardContext().M70(new InterfaceC534800KrT(this.b) { // from class: X.0ts5
            {
                Intrinsics.checkNotNullParameter(touch, "touch");
            }
        }, IDispatcher.EventType.NONE);
        this.a = gestureState2;
    }

    @Override // X.AbstractC2204171B8i
    public final boolean onCardLongClick() {
        Boolean bool;
        if (this.a != GestureState.START_PRESS) {
            return false;
        }
        this.a = GestureState.LONG_PRESS;
        Aweme aweme = getAweme();
        if (aweme == null || (bool = (Boolean) aweme.getOtherParam("ML_VIDEO_FOCUSED")) == null || !bool.booleanValue()) {
            return false;
        }
        getCardContext().M70(new C1685990trm(this.b), IDispatcher.EventType.NONE);
        return true;
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        this.c = itemView;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new ATListenerS453S0200000_33(this, itemView, 2));
    }
}
