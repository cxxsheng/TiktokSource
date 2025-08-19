package com.bytedance.scx.core;

import X.C12RT;
import X.C19762712Du;
import X.C19802412Tb;
import X.InterfaceC1775540wCD;
import X.InterfaceC19795812Qn;
import X.RunnableC19795212Qh;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.constants.SCXError;
import com.bytedance.scx.core.SCXMgr;
import com.bytedance.scx.utils.ScxPool;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public abstract class ISCXGameProxy {
    public volatile State LIZ = State.NONE;
    public String LIZIZ = "";
    public InterfaceC19795812Qn LIZJ;

    public abstract void LIZ(JSONObject jSONObject);

    public abstract void LIZJ();

    public abstract JSONObject LIZLLL();

    public abstract JSONObject LJ();

    public abstract SCXMgr.EngineType LJFF();

    public abstract View LJI(WorldActivity worldActivity);

    public abstract void LJIIIIZZ(WorldActivity worldActivity);

    public abstract boolean LJIIIZ();

    public abstract boolean LJIIJ();

    public abstract boolean LJIIJJI();

    public void LJIIL() {
    }

    public abstract void LJIILIIL();

    public abstract void LJIILJJIL();

    public abstract void LJIILL();

    public abstract void LJIIZILJ();

    public abstract void LJIJ();

    public abstract void LJIJI(JSONObject jSONObject, C12RT c12rt);

    public abstract void LJIJJ(JSONObject jSONObject);

    public abstract void LJIJJLI(boolean z);

    public abstract void LJJ(C19762712Du c19762712Du, String str);

    public abstract void LJJI();

    public abstract void LJJIFFI(boolean z, String str, InterfaceC1775540wCD interfaceC1775540wCD);

    public abstract void LJJII();

    public abstract void LJJIII();

    public abstract void LJJIIJ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State ERROR;
        public static final State INITIALIZED;
        public static final State INITIALIZING;
        public static final State NONE;
        public static final State PAUSED;
        public static final State PLAYING;
        public static final State PRELOADED;
        public static final State PRELOADING;
        public static final State RELEASED;
        public static final State RELEASING;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("NONE", 0);
            NONE = state;
            State state2 = new State("RELEASING", 1);
            RELEASING = state2;
            State state3 = new State("RELEASED", 2);
            RELEASED = state3;
            State state4 = new State("ERROR", 3);
            ERROR = state4;
            State state5 = new State("INITIALIZING", 4);
            INITIALIZING = state5;
            State state6 = new State("INITIALIZED", 5);
            INITIALIZED = state6;
            State state7 = new State("PRELOADING", 6);
            PRELOADING = state7;
            State state8 = new State("PRELOADED", 7);
            PRELOADED = state8;
            State state9 = new State("PLAYING", 8);
            PLAYING = state9;
            State state10 = new State("PAUSED", 9);
            PAUSED = state10;
            State[] stateArr = {state, state2, state3, state4, state5, state6, state7, state8, state9, state10};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public final boolean LJIILLIIL() {
        if (this.LIZ != State.INITIALIZED && this.LIZ != State.PRELOADED && this.LIZ != State.PLAYING && this.LIZ != State.PAUSED) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[type:");
        sb.append(LJFF());
        sb.append(",state:");
        sb.append(this.LIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void LJII(SCXError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        ScxPool.LIZIZ(new RunnableC19795212Qh(this, error));
        LJIL(State.ERROR);
    }

    public final void LJIL(final State value) {
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mState set to ");
        sb.append(value);
        C19802412Tb.LIZ("ISCXGameProxy", StringBuilderCache.release(sb));
        this.LIZ = value;
        ScxPool.LIZIZ(new Runnable() { // from class: X.12Qp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC19795812Qn interfaceC19795812Qn = this.a.LIZJ;
                if (interfaceC19795812Qn != null) {
                    interfaceC19795812Qn.LIZJ(value);
                }
            }
        });
    }

    public final void LIZIZ(final SCXEventName event, final Object obj) {
        Intrinsics.checkNotNullParameter(event, "event");
        ScxPool.LIZIZ(new Runnable() { // from class: X.12Qo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC19795812Qn interfaceC19795812Qn = this.a.LIZJ;
                if (interfaceC19795812Qn != null) {
                    interfaceC19795812Qn.onEvent(new C12QG(event, obj));
                }
            }
        });
    }
}
