package com.ss.android.ugc.aweme.album.ilasdk.callback;

import X.C1776240wDL;
import X.C23637097w;
import X.C676460QYn;
import X.InterfaceC676470QYo;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.Scan;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.performance.AlbumExecutors;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes45.dex */
public final class ILAScanObserver implements LifecycleEventObserver {
    public final InterfaceC676470QYo a;
    public final Ref.ObjectRef<String> b;
    public State c;
    public final ArrayList<Runnable> d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State PAUSE;
        public static final State RUNNING;
        public static final State STOP;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("STOP", 0);
            STOP = state;
            State state2 = new State("RUNNING", 1);
            RUNNING = state2;
            State state3 = new State("PAUSE", 2);
            PAUSE = state3;
            State[] stateArr = {state, state2, state3};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public final void LIZJ() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS835S0100000_4(this, 131));
    }

    public final void LIZ() {
        InterfaceC676470QYo interfaceC676470QYo = this.a;
        if (interfaceC676470QYo != null) {
            interfaceC676470QYo.LJFF();
        }
        C1776240wDL.LIZJ.LIZLLL("ScanProgress");
        final String str = this.b.element;
        if (str != null) {
            Object value = AlbumExecutors.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((ExecutorService) value).execute(new Runnable() { // from class: X.0KcM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
                    iLASDKImpl.getClass();
                    iLASDKImpl.LIZ(str);
                }
            });
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(" curState:");
        sb.append(this.c.name());
        sb.append(", taskID:");
        sb.append(this.b.element);
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(State to) {
        Intrinsics.checkNotNullParameter(to, "to");
        LIZIZ(this.c, to);
    }

    public ILAScanObserver(C676460QYn c676460QYn, Ref.ObjectRef taskID) {
        Intrinsics.checkNotNullParameter(taskID, "taskID");
        this.a = c676460QYn;
        this.b = taskID;
        this.c = State.RUNNING;
        this.d = new ArrayList<>();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (C23637097w.LIZ[event.ordinal()]) {
            case 1:
                LIZIZ(this.c, State.STOP);
                this.d.clear();
                break;
            case 2:
            case 3:
                LIZIZ(this.c, State.PAUSE);
                break;
            case 4:
            case 5:
            case 6:
                LIZIZ(this.c, State.RUNNING);
                break;
        }
    }

    public final void LIZIZ(final State state, final State state2) {
        if (state == state2) {
            return;
        }
        if (this.b.element == null) {
            this.d.add(new Runnable() { // from class: X.098C
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(state, state2);
                }
            });
            return;
        }
        int i = C23637097w.LIZIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (state2 == State.RUNNING) {
                        InterfaceC676470QYo interfaceC676470QYo = this.a;
                        if (interfaceC676470QYo != null) {
                            interfaceC676470QYo.LIZJ();
                        }
                        C1776240wDL.LIZJ.LIZLLL("ScanProgress");
                        final String str = this.b.element;
                        if (str != null) {
                            Object value = AlbumExecutors.LIZJ.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            ((ExecutorService) value).execute(new Runnable() { // from class: X.0QVk
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1776050wD2.LIZ.getClass();
                                    String taskId = str;
                                    Intrinsics.checkNotNullParameter(taskId, "taskId");
                                    Scan scan = ILASDKImpl.LJIIIIZZ;
                                    if (scan != null) {
                                        scan.ResumeTask(taskId);
                                    } else {
                                        "Required value was null.".toString();
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                }
                            });
                        }
                        this.c = state2;
                        return;
                    }
                    if (state2 != State.STOP) {
                        return;
                    }
                    LIZ();
                    this.c = state2;
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        if (state2 == State.STOP) {
            LIZ();
            this.c = state2;
            return;
        }
        if (state2 != State.PAUSE) {
            return;
        }
        InterfaceC676470QYo interfaceC676470QYo2 = this.a;
        if (interfaceC676470QYo2 != null) {
            interfaceC676470QYo2.LIZ();
        }
        C1776240wDL.LIZJ.LIZLLL("ScanProgress");
        final String str2 = this.b.element;
        if (str2 != null) {
            Object value2 = AlbumExecutors.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((ExecutorService) value2).execute(new Runnable() { // from class: X.0QVj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1776050wD2.LIZ.getClass();
                    String taskId = str2;
                    Intrinsics.checkNotNullParameter(taskId, "taskId");
                    Scan scan = ILASDKImpl.LJIIIIZZ;
                    if (scan != null) {
                        scan.PauseTask(taskId);
                    } else {
                        "Required value was null.".toString();
                        throw new IllegalStateException("Required value was null.");
                    }
                }
            });
        }
        this.c = state2;
    }
}
