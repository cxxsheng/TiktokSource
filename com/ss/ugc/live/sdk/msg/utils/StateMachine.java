package com.ss.ugc.live.sdk.msg.utils;

import X.AbstractC909790Zfq;
import X.C909730Zfk;
import X.C909740Zfl;
import X.C909750Zfm;
import X.C909760Zfn;
import X.C909770Zfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class StateMachine<STATE, EVENT, SIDE_EFFECT> {
    public static final C909770Zfo LIZJ = new C909770Zfo();
    public final AtomicReference<STATE> LIZ;
    public final C909750Zfm<STATE, EVENT, SIDE_EFFECT> LIZIZ;

    public static final class GraphBuilder<STATE, EVENT, SIDE_EFFECT> {
        public STATE LIZ;
        public final LinkedHashMap<Matcher<STATE, STATE>, C909740Zfl<STATE, EVENT, SIDE_EFFECT>> LIZIZ;
        public final ArrayList<Function1<AbstractC909790Zfq<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit>> LIZJ;

        public GraphBuilder() {
            this(null);
        }

        public final void LIZ(STATE initialState) {
            Intrinsics.checkNotNullParameter(initialState, "initialState");
            this.LIZ = initialState;
        }

        public final void LIZIZ(Function1<? super AbstractC909790Zfq<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.LIZJ.add(listener);
        }

        public GraphBuilder(C909750Zfm<STATE, EVENT, SIDE_EFFECT> c909750Zfm) {
            STATE state;
            List<Function1<AbstractC909790Zfq<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit>> list;
            Map<Matcher<STATE, STATE>, C909740Zfl<STATE, EVENT, SIDE_EFFECT>> map;
            if (c909750Zfm != null) {
                state = c909750Zfm.LIZ;
            } else {
                state = null;
            }
            this.LIZ = state;
            this.LIZIZ = new LinkedHashMap<>((c909750Zfm == null || (map = c909750Zfm.LIZIZ) == null) ? MapsKt__MapsKt.emptyMap() : map);
            this.LIZJ = new ArrayList<>((c909750Zfm == null || (list = c909750Zfm.LIZJ) == null) ? CollectionsKt__CollectionsKt.emptyList() : list);
        }

        public final class StateDefinitionBuilder<S extends STATE> {
            public final C909740Zfl<STATE, EVENT, SIDE_EFFECT> LIZ = new C909740Zfl<>();

            public final <E extends EVENT> void LIZ(Matcher<EVENT, ? extends E> eventMatcher, Function2<? super S, ? super E, ? extends C909730Zfk<? extends STATE, ? extends SIDE_EFFECT>> createTransitionTo) {
                Intrinsics.checkNotNullParameter(eventMatcher, "eventMatcher");
                Intrinsics.checkNotNullParameter(createTransitionTo, "createTransitionTo");
                this.LIZ.LIZJ.put(eventMatcher, new ALambdaS959S0100000_22((Function2) createTransitionTo, 40));
            }

            public static C909730Zfk LIZIZ(Object transitionTo, Object state, Object obj) {
                Intrinsics.checkNotNullParameter(transitionTo, "$this$transitionTo");
                Intrinsics.checkNotNullParameter(state, "state");
                return new C909730Zfk(state, obj);
            }
        }

        public final <S extends STATE> void LIZJ(Matcher<STATE, ? extends S> stateMatcher, Function1<? super GraphBuilder<STATE, EVENT, SIDE_EFFECT>.StateDefinitionBuilder<S>, Unit> init) {
            Intrinsics.checkNotNullParameter(stateMatcher, "stateMatcher");
            Intrinsics.checkNotNullParameter(init, "init");
            LinkedHashMap<Matcher<STATE, STATE>, C909740Zfl<STATE, EVENT, SIDE_EFFECT>> linkedHashMap = this.LIZIZ;
            StateDefinitionBuilder stateDefinitionBuilder = new StateDefinitionBuilder();
            init.invoke(stateDefinitionBuilder);
            linkedHashMap.put(stateMatcher, stateDefinitionBuilder.LIZ);
        }
    }

    public final STATE LIZIZ() {
        STATE state = this.LIZ.get();
        Intrinsics.checkNotNullExpressionValue(state, "stateRef.get()");
        return state;
    }

    public StateMachine(C909750Zfm c909750Zfm) {
        this.LIZIZ = c909750Zfm;
        this.LIZ = new AtomicReference<>(c909750Zfm.LIZ);
    }

    public static final class Matcher<T, R extends T> {
        public static final /* synthetic */ int LIZJ = 0;
        public final List<Function1<T, Boolean>> LIZ;
        public final Class<R> LIZIZ;

        public Matcher() {
            throw null;
        }

        public Matcher(Class cls) {
            this.LIZIZ = cls;
            this.LIZ = CollectionsKt__CollectionsKt.mutableListOf(new ALambdaS906S0100000_22((Matcher) this, 728));
        }

        public final boolean LIZ(T value) {
            Intrinsics.checkNotNullParameter(value, "value");
            List<Function1<T, Boolean>> list = this.LIZ;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (!((Boolean) ((Function1) it.next()).invoke(value)).booleanValue()) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public final C909740Zfl<STATE, EVENT, SIDE_EFFECT> LIZ(STATE state) {
        Map<Matcher<STATE, STATE>, C909740Zfl<STATE, EVENT, SIDE_EFFECT>> map = this.LIZIZ.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Matcher<STATE, STATE>, C909740Zfl<STATE, EVENT, SIDE_EFFECT>> entry : map.entrySet()) {
            if (entry.getKey().LIZ(state)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        C909740Zfl<STATE, EVENT, SIDE_EFFECT> c909740Zfl = (C909740Zfl) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (c909740Zfl != null) {
            return c909740Zfl;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Missing definition for state ");
        sb.append(state.getClass().getSimpleName());
        sb.append('!');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public final void LIZLLL(Object event) {
        AbstractC909790Zfq<STATE, EVENT, SIDE_EFFECT> abstractC909790ZfqLIZJ;
        Intrinsics.checkNotNullParameter(event, "event");
        synchronized (this) {
            STATE fromState = this.LIZ.get();
            Intrinsics.checkNotNullExpressionValue(fromState, "fromState");
            abstractC909790ZfqLIZJ = LIZJ(fromState, event);
            if (abstractC909790ZfqLIZJ instanceof C909760Zfn) {
                this.LIZ.set(((C909760Zfn) abstractC909790ZfqLIZJ).LIZJ);
            }
        }
        Iterator<T> it = this.LIZIZ.LIZJ.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(abstractC909790ZfqLIZJ);
        }
        if (abstractC909790ZfqLIZJ instanceof C909760Zfn) {
            C909760Zfn c909760Zfn = (C909760Zfn) abstractC909790ZfqLIZJ;
            STATE state = c909760Zfn.LIZ;
            Iterator it2 = ((ArrayList) LIZ(state).LIZIZ).iterator();
            while (it2.hasNext()) {
                ((Function2) it2.next()).invoke(state, event);
            }
            STATE state2 = c909760Zfn.LIZJ;
            Iterator it3 = ((ArrayList) LIZ(state2).LIZ).iterator();
            while (it3.hasNext()) {
                ((Function2) it3.next()).invoke(state2, event);
            }
        }
    }

    public final AbstractC909790Zfq<STATE, EVENT, SIDE_EFFECT> LIZJ(final STATE state, final EVENT event) {
        for (Map.Entry<Matcher<EVENT, EVENT>, Function2<STATE, EVENT, C909730Zfk<STATE, SIDE_EFFECT>>> entry : LIZ(state).LIZJ.entrySet()) {
            Matcher<EVENT, EVENT> key = entry.getKey();
            Function2<STATE, EVENT, C909730Zfk<STATE, SIDE_EFFECT>> value = entry.getValue();
            if (key.LIZ(event)) {
                C909730Zfk<STATE, SIDE_EFFECT> c909730ZfkInvoke = value.invoke(state, event);
                return new C909760Zfn(state, event, c909730ZfkInvoke.LIZ, c909730ZfkInvoke.LIZIZ);
            }
        }
        return new AbstractC909790Zfq<STATE, EVENT, SIDE_EFFECT>(state, event) { // from class: X.0Zfp
            public final STATE LIZ;
            public final EVENT LIZIZ;

            public final int hashCode() {
                int iHashCode;
                STATE state2 = this.LIZ;
                int iHashCode2 = 0;
                if (state2 != null) {
                    iHashCode = state2.hashCode();
                } else {
                    iHashCode = 0;
                }
                int i = iHashCode * 31;
                EVENT event2 = this.LIZIZ;
                if (event2 != null) {
                    iHashCode2 = event2.hashCode();
                }
                return i + iHashCode2;
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid(fromState=");
                sb.append(this.LIZ);
                sb.append(", event=");
                sb.append(this.LIZIZ);
                sb.append(")");
                return StringBuilderCache.release(sb);
            }

            public final boolean equals(Object obj) {
                if (this != obj) {
                    if (obj instanceof C909780Zfp) {
                        C909780Zfp c909780Zfp = (C909780Zfp) obj;
                        if (Intrinsics.areEqual(this.LIZ, c909780Zfp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c909780Zfp.LIZIZ)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(state, "fromState");
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ = state;
                this.LIZIZ = event;
            }
        };
    }
}
