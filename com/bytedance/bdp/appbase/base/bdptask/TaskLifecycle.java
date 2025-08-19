package com.bytedance.bdp.appbase.base.bdptask;

import X.C2357751HBa;
import X.C792100UvV;
import X.C818510Vx0;
import android.content.ComponentCallbacks2;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TaskLifecycle {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public State LJ;
    public boolean LJFF;
    public WeakReference<LifecycleRegistry> LJI;
    public C2357751HBa LJII;
    public Function1<? super LifecycleEvent, Unit> eventChanged;
    public Function3<? super LifecycleEvent, ? super State, ? super State, Unit> stateChanged;

    public static class Event {
        public final int code;

        public final int getCode() {
            return this.code;
        }

        public Event(int i) {
            this.code = i;
        }

        public final Event or(Event other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return new Event(other.code | this.code);
        }
    }

    public static abstract class LifecycleEvent extends Event {
        public final String name;

        public final String getName() {
            return this.name;
        }

        public static final class Created extends LifecycleEvent {
            public static final Created INSTANCE = new Created();

            public Created() {
                super(2, "Created");
            }
        }

        public static final class Destroyed extends LifecycleEvent {
            public static final Destroyed INSTANCE = new Destroyed();

            public Destroyed() {
                super(16, "Destroyed");
            }
        }

        public static final class Initialized extends LifecycleEvent {
            public static final Initialized INSTANCE = new Initialized();

            public Initialized() {
                super(1, "Initialized");
            }
        }

        public static final class Resumed extends LifecycleEvent {
            public static final Resumed INSTANCE = new Resumed();

            public Resumed() {
                super(8, "Resumed");
            }
        }

        public static final class Started extends LifecycleEvent {
            public static final Started INSTANCE = new Started();

            public Started() {
                super(4, "Started");
            }
        }

        public LifecycleEvent(int i, String str) {
            super(i);
            this.name = str;
        }
    }

    public static abstract class State {
        public final int code;
        public final String name;

        public final int getCode() {
            return this.code;
        }

        public final String getName() {
            return this.name;
        }

        public static final class Destroy extends State {
            public static final Destroy INSTANCE = new Destroy();

            public Destroy() {
                super(4, "Destroy");
            }
        }

        public static final class Pause extends State {
            public static final Pause INSTANCE = new Pause();

            public Pause() {
                super(2, "Pause");
            }
        }

        public static final class Start extends State {
            public static final Start INSTANCE = new Start();

            public Start() {
                super(1, "Start");
            }
        }

        public State(int i, String str) {
            this.code = i;
            this.name = str;
        }
    }

    public final State getCurState() {
        return this.LJ;
    }

    public final boolean getObserverStarted() {
        return this.LJFF;
    }

    public final void refreshState() {
        LIZIZ(false);
    }

    public TaskLifecycle() {
        LifecycleEvent.Resumed resumed = LifecycleEvent.Resumed.INSTANCE;
        start(resumed);
        pause(LifecycleEvent.Initialized.INSTANCE.or(LifecycleEvent.Created.INSTANCE).or(LifecycleEvent.Started.INSTANCE));
        destroy(LifecycleEvent.Destroyed.INSTANCE);
        this.LIZ = resumed.getCode();
        this.LJ = State.Start.INSTANCE;
    }

    public final State LIZ() {
        if (this.LJI != null) {
            if ((this.LIZ & 31 & this.LIZLLL) != 0) {
                return State.Destroy.INSTANCE;
            }
            if ((this.LIZ & 31 & this.LIZJ) != 0) {
                return State.Pause.INSTANCE;
            }
            if ((this.LIZ & 31 & this.LIZIZ) == 0) {
                return this.LJ;
            }
        }
        return State.Start.INSTANCE;
    }

    public final void LIZJ() {
        LifecycleRegistry lifecycleRegistry;
        C2357751HBa c2357751HBa;
        WeakReference<LifecycleRegistry> weakReference = this.LJI;
        if (weakReference != null && (lifecycleRegistry = weakReference.get()) != null && (c2357751HBa = this.LJII) != null) {
            BdpPool.runOnMain(new ALambdaS576S0200000_51(lifecycleRegistry, (ILifecycleObserver) c2357751HBa, 38));
        }
        this.LJI = null;
        this.LJII = null;
        this.LJFF = false;
    }

    public final TaskLifecycle copy() {
        LifecycleRegistry lifecycleRegistry;
        TaskLifecycle taskLifecycle = new TaskLifecycle();
        taskLifecycle.LIZ = this.LIZ;
        taskLifecycle.LIZIZ = this.LIZIZ;
        taskLifecycle.LIZJ = this.LIZJ;
        taskLifecycle.LIZLLL = this.LIZLLL;
        WeakReference<LifecycleRegistry> weakReference = this.LJI;
        if (weakReference != null && (lifecycleRegistry = weakReference.get()) != null) {
            taskLifecycle.with(lifecycleRegistry);
        }
        taskLifecycle.refreshState();
        return taskLifecycle;
    }

    public final TaskLifecycle addDestroy(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZLLL(event.getCode() | this.LIZLLL);
        return this;
    }

    public final TaskLifecycle addPause(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJFF(event.getCode() | this.LIZJ);
        return this;
    }

    public final TaskLifecycle addStart(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJI(event.getCode() | this.LIZIZ);
        return this;
    }

    public final TaskLifecycle destroy(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZLLL(event.getCode());
        return this;
    }

    public final TaskLifecycle pause(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJFF(event.getCode());
        return this;
    }

    public final TaskLifecycle start(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJI(event.getCode());
        return this;
    }

    public final TaskLifecycle with(LifecycleRegistry lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.LJI = new WeakReference<>(lifecycle);
        return this;
    }

    public final void LIZLLL(int i) {
        int i2 = i & 31;
        this.LIZLLL = i2;
        int i3 = this.LIZIZ;
        int i4 = (~i2) & 31;
        this.LIZIZ = i3 & i4;
        this.LIZJ = i4 & this.LIZJ;
    }

    public final void LJFF(int i) {
        int i2 = i & 31;
        this.LIZJ = i2;
        int i3 = this.LIZIZ;
        int i4 = (~i2) & 31;
        this.LIZIZ = i3 & i4;
        this.LIZLLL = i4 & this.LIZLLL;
    }

    public final void LJI(int i) {
        int i2 = i & 31;
        this.LIZIZ = i2;
        int i3 = this.LIZJ;
        int i4 = (~i2) & 31;
        this.LIZJ = i3 & i4;
        this.LIZLLL = i4 & this.LIZLLL;
    }

    public final TaskLifecycle clearDestroy(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZLLL((~event.getCode()) & this.LIZLLL);
        return this;
    }

    public final TaskLifecycle clearPause(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJFF((~event.getCode()) & this.LIZJ);
        return this;
    }

    public final TaskLifecycle clearStart(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJI((~event.getCode()) & this.LIZIZ);
        return this;
    }

    public final TaskLifecycle with(LifecycleOwner owner) {
        LifecycleRegistry lifecycleRegistry;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Lifecycle lifecycle = owner.getLifecycle();
        if ((lifecycle instanceof LifecycleRegistry) && (lifecycleRegistry = (LifecycleRegistry) lifecycle) != null) {
            with(lifecycleRegistry);
            return this;
        }
        return this;
    }

    public static LifecycleEvent LJII(Lifecycle.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C792100UvV.LIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return LifecycleEvent.Destroyed.INSTANCE;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return LifecycleEvent.Resumed.INSTANCE;
                }
                return LifecycleEvent.Started.INSTANCE;
            }
            return LifecycleEvent.Created.INSTANCE;
        }
        return LifecycleEvent.Initialized.INSTANCE;
    }

    public final void LIZIZ(boolean z) {
        LifecycleRegistry lifecycleRegistry;
        LifecycleEvent lifecycleEvent = LifecycleEvent.Initialized.INSTANCE;
        State.Start start = State.Start.INSTANCE;
        WeakReference<LifecycleRegistry> weakReference = this.LJI;
        if (weakReference != null && (lifecycleRegistry = weakReference.get()) != null) {
            LifecycleEvent lifecycleEventLJII = LJII(lifecycleRegistry.getCurrentState());
            LJ(lifecycleEventLJII, z);
            if (LIZ().getCode() >= start.getCode()) {
                lifecycleEvent = lifecycleEventLJII;
            }
        }
        LJIIIIZZ(lifecycleEvent, z);
    }

    public final TaskLifecycle withCtx(Context context) {
        LifecycleRegistry lifecycleRegistry;
        Intrinsics.checkNotNullParameter(context, "context");
        ComponentCallbacks2 componentCallbacks2LIZ = C818510Vx0.LIZ(context);
        if (componentCallbacks2LIZ != null && (componentCallbacks2LIZ instanceof LifecycleOwner)) {
            Lifecycle lifecycle = ((LifecycleOwner) componentCallbacks2LIZ).getLifecycle();
            if ((lifecycle instanceof LifecycleRegistry) && (lifecycleRegistry = (LifecycleRegistry) lifecycle) != null) {
                with(lifecycleRegistry);
                return this;
            }
        }
        return this;
    }

    public final void LJ(LifecycleEvent event, boolean z) {
        Function1<? super LifecycleEvent, Unit> function1;
        Intrinsics.checkNotNullParameter(event, "event");
        int code = (this.LIZ & (-32)) | (event.getCode() & 31);
        if (code != this.LIZ || z) {
            this.LIZ = code;
            if (this.LJFF && (function1 = this.eventChanged) != null) {
                function1.invoke(event);
            }
            LJIIIIZZ(event, false);
        }
    }

    public final void LJIIIIZZ(LifecycleEvent lifecycleEvent, boolean z) {
        State stateLIZ = LIZ();
        State state = this.LJ;
        if (!Intrinsics.areEqual(stateLIZ, state) || z) {
            this.LJ = stateLIZ;
            if (this.LJFF) {
                Function3<? super LifecycleEvent, ? super State, ? super State, Unit> function3 = this.stateChanged;
                if (function3 != null) {
                    function3.invoke(lifecycleEvent, state, stateLIZ);
                }
                if (Intrinsics.areEqual(stateLIZ, State.Destroy.INSTANCE)) {
                    LIZJ();
                }
            }
        }
    }
}
