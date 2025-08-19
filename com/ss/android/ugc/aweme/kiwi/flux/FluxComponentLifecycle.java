package com.ss.android.ugc.aweme.kiwi.flux;

import X.C791970UvI;
import X.C792000UvL;
import androidx.lifecycle.Lifecycle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public abstract class FluxComponentLifecycle {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State DESTROYED = new DESTROYED("DESTROYED", 0);
        public static final State CREATED = new CREATED("CREATED", 1);
        public static final State BOUND = new BOUND("BOUND", 2);
        public static final State DISPLAYED = new DISPLAYED("DISPLAYED", 3);

        public static final /* synthetic */ State[] $values() {
            return new State[]{DESTROYED, CREATED, BOUND, DISPLAYED};
        }

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public abstract /* synthetic */ Event down();

        public abstract /* synthetic */ Event up();

        public static final class BOUND extends State {
            @Override // com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle.State
            public Event down() {
                return Event.ON_UNBIND;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle.State
            public Event up() {
                return Event.ON_DISPLAY;
            }

            public BOUND(String str, int i) {
                super(str, i);
            }
        }

        public static final class CREATED extends State {
            @Override // com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle.State
            public Event down() {
                return Event.ON_DESTROY;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle.State
            public Event up() {
                return Event.ON_BIND;
            }

            public CREATED(String str, int i) {
                super(str, i);
            }
        }

        public static final class DESTROYED extends State {
            /* renamed from: down, reason: collision with other method in class */
            public Void m932down() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle.State
            public Event up() {
                return Event.ON_CREATE;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle.State
            public /* bridge */ /* synthetic */ Event down() {
                return (Event) m932down();
            }

            public DESTROYED(String str, int i) {
                super(str, i);
            }
        }

        public static final class DISPLAYED extends State {
            /* renamed from: up, reason: collision with other method in class */
            public Void m933up() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle.State
            public Event down() {
                return Event.ON_HIDE;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle.State
            public /* bridge */ /* synthetic */ Event up() {
                return (Event) m933up();
            }

            public DISPLAYED(String str, int i) {
                super(str, i);
            }
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
        }

        public final Lifecycle.State toAndroidLifecycle() {
            int i = C792000UvL.LIZ[ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return Lifecycle.State.RESUMED;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return Lifecycle.State.STARTED;
                }
                return Lifecycle.State.CREATED;
            }
            return Lifecycle.State.DESTROYED;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Event {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Event[] $VALUES;
        public static final Event ON_CREATE = new Event("ON_CREATE", 0);
        public static final Event ON_BIND = new Event("ON_BIND", 1);
        public static final Event ON_DISPLAY = new Event("ON_DISPLAY", 2);
        public static final Event ON_HIDE = new Event("ON_HIDE", 3);
        public static final Event ON_UNBIND = new Event("ON_UNBIND", 4);
        public static final Event ON_DESTROY = new Event("ON_DESTROY", 5);

        public static final /* synthetic */ Event[] $values() {
            return new Event[]{ON_CREATE, ON_BIND, ON_DISPLAY, ON_HIDE, ON_UNBIND, ON_DESTROY};
        }

        public static EnumEntries<Event> getEntries() {
            return $ENTRIES;
        }

        public final boolean isDown() {
            return !isUp();
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        public final boolean isUp() {
            switch (C791970UvI.LIZ[ordinal()]) {
                case 1:
                case 2:
                case 3:
                    return true;
                case 4:
                case 5:
                case 6:
                    return false;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final State targetState() {
            switch (C791970UvI.LIZ[ordinal()]) {
                case 1:
                    return State.CREATED;
                case 2:
                    return State.BOUND;
                case 3:
                    return State.DISPLAYED;
                case 4:
                    return State.BOUND;
                case 5:
                    return State.CREATED;
                case 6:
                    return State.DESTROYED;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        static {
            Event[] eventArr$values = $values();
            $VALUES = eventArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(eventArr$values);
        }

        public static Event valueOf(String str) {
            return (Event) Enum.valueOf(Event.class, str);
        }

        public Event(String str, int i) {
        }
    }
}
