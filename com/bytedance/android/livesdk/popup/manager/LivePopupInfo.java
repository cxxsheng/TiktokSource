package com.bytedance.android.livesdk.popup.manager;

import X.C1261570ipE;
import X.C1FXO;
import X.C1FXQ;
import X.C1FXS;
import X.C1FXX;
import X.C851540XLx;
import X.InterfaceC2312521FXb;
import android.view.View;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LivePopupInfo {
    public final LivePopupWindow LIZ;
    public final InterfaceC2312521FXb LIZIZ;
    public final C1FXX LIZJ;
    public final PropertyOwner<State> LIZLLL;
    public final PropertyOwner LJ;
    public final long LJFF;
    public final boolean LJI;
    public final int LJII;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State DISMISSED;
        public static final State SHOWING;
        public static final State WAITING;
        public final int value;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("WAITING", 0, 0);
            WAITING = state;
            State state2 = new State("SHOWING", 1, 1);
            SHOWING = state2;
            State state3 = new State("DISMISSED", 2, 2);
            DISMISSED = state3;
            State[] stateArr = {state, state2, state3};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public final boolean isAtLeast(State target) {
            Intrinsics.checkNotNullParameter(target, "target");
            if (this.value >= target.value) {
                return true;
            }
            return false;
        }

        public State(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final void LIZ(State target) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.LIZLLL.c.isAtLeast(target)) {
            return;
        }
        this.LIZLLL.LIZJ(target);
        int i = C1FXO.LIZ[target.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C1FXX c1fxx = this.LIZJ;
                    if (c1fxx != null) {
                        c1fxx.LIZIZ();
                    }
                    if (this.LIZ.isShowing()) {
                        LivePopupWindow livePopupWindow = this.LIZ;
                        livePopupWindow.getClass();
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LivePopupWindow.LIZ(livePopupWindow);
                            return;
                        }
                        if (C1261570ipE.LIZIZ()) {
                            C851540XLx.LIZ(livePopupWindow);
                        }
                        LivePopupWindow.LIZ(livePopupWindow);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            C1FXX c1fxx2 = this.LIZJ;
            if (c1fxx2 == null) {
                return;
            }
            c1fxx2.LIZJ();
            return;
        }
        LivePopupWindow livePopupWindow2 = this.LIZ;
        InterfaceC2312521FXb interfaceC2312521FXb = this.LIZIZ;
        livePopupWindow2.getClass();
        if (interfaceC2312521FXb != null) {
            if (interfaceC2312521FXb instanceof C1FXQ) {
                C1FXQ c1fxq = (C1FXQ) interfaceC2312521FXb;
                View view = c1fxq.LIZ;
                int i2 = c1fxq.LIZIZ;
                int i3 = c1fxq.LIZJ;
                int i4 = c1fxq.LIZLLL;
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LivePopupWindow.LIZIZ(livePopupWindow2, view, i2, i3, i4);
                } else {
                    ModalEventMonitor.record(2, livePopupWindow2.getClass().getName());
                    if (C1261570ipE.LIZIZ()) {
                        C851540XLx.LIZIZ(livePopupWindow2, view);
                    }
                    LivePopupWindow.LIZIZ(livePopupWindow2, view, i2, i3, i4);
                    PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(livePopupWindow2);
                }
            } else if (interfaceC2312521FXb instanceof C1FXS) {
                C1FXS c1fxs = (C1FXS) interfaceC2312521FXb;
                View view2 = c1fxs.LIZ;
                int i5 = c1fxs.LIZIZ;
                int i6 = c1fxs.LIZJ;
                int i7 = c1fxs.LIZLLL;
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LivePopupWindow.LIZJ(livePopupWindow2, view2, i5, i6, i7);
                } else {
                    ModalEventMonitor.record(2, livePopupWindow2.getClass().getName());
                    if (C1261570ipE.LIZIZ()) {
                        C851540XLx.LIZJ(livePopupWindow2, view2);
                    }
                    LivePopupWindow.LIZJ(livePopupWindow2, view2, i5, i6, i7);
                    PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(livePopupWindow2);
                }
            }
        }
        C1FXX c1fxx3 = this.LIZJ;
        if (c1fxx3 == null) {
            return;
        }
        c1fxx3.LIZ();
    }

    public LivePopupInfo(LivePopupWindow popup, InterfaceC2312521FXb params, C1FXX c1fxx) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = popup;
        this.LIZIZ = params;
        this.LIZJ = c1fxx;
        PropertyOwner<State> propertyOwner = new PropertyOwner<>(State.WAITING);
        this.LIZLLL = propertyOwner;
        this.LJ = propertyOwner;
        long j = popup.LIZLLL;
        this.LJFF = j <= 0 ? 0L : j;
        this.LJI = popup.LIZJ;
        this.LJII = popup.LIZIZ;
    }
}
