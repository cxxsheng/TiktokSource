package com.bytedance.android.livesdk.player;

import X.AbstractC909510ZfO;
import X.C909460ZfJ;
import X.C909470ZfK;
import X.C909480ZfL;
import X.C909490ZfM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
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
public final class PlayerStateMachine<STATE, EVENT, SIDE_EFFECT> {
    public static final /* synthetic */ int LIZJ = 0;
    public final C909460ZfJ<STATE, EVENT, SIDE_EFFECT> LIZ;
    public final AtomicReference<STATE> LIZIZ;

    public static final class GraphBuilder<STATE, EVENT, SIDE_EFFECT> {
        public STATE LIZ;
        public final LinkedHashMap<Matcher<STATE, STATE>, C909470ZfK<STATE, EVENT, SIDE_EFFECT>> LIZIZ;
        public final ArrayList<Function1<AbstractC909510ZfO<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit>> LIZJ;

        public GraphBuilder() {
            this(null);
        }

        public GraphBuilder(C909460ZfJ<STATE, EVENT, SIDE_EFFECT> c909460ZfJ) {
            STATE state;
            List<Function1<AbstractC909510ZfO<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit>> list;
            Map<Matcher<STATE, STATE>, C909470ZfK<STATE, EVENT, SIDE_EFFECT>> map;
            if (c909460ZfJ != null) {
                state = c909460ZfJ.LIZ;
            } else {
                state = null;
            }
            this.LIZ = state;
            this.LIZIZ = new LinkedHashMap<>((c909460ZfJ == null || (map = c909460ZfJ.LIZIZ) == null) ? MapsKt__MapsKt.emptyMap() : map);
            this.LIZJ = new ArrayList<>((c909460ZfJ == null || (list = c909460ZfJ.LIZJ) == null) ? CollectionsKt__CollectionsKt.emptyList() : list);
        }

        public final class StateDefinitionBuilder<S extends STATE> {
            public final C909470ZfK<STATE, EVENT, SIDE_EFFECT> LIZ = new C909470ZfK<>();

            public static C909480ZfL LIZ(StateDefinitionBuilder stateDefinitionBuilder, Object obj) {
                stateDefinitionBuilder.getClass();
                Intrinsics.checkNotNullParameter(obj, "<this>");
                return LIZJ(obj, obj, null);
            }

            public final <E extends EVENT> void LIZIZ(Matcher<EVENT, ? extends E> eventMatcher, Function2<? super S, ? super E, ? extends C909480ZfL<? extends STATE, ? extends SIDE_EFFECT>> createTransitionTo) {
                Intrinsics.checkNotNullParameter(eventMatcher, "eventMatcher");
                Intrinsics.checkNotNullParameter(createTransitionTo, "createTransitionTo");
                this.LIZ.LIZJ.put(eventMatcher, new ALambdaS959S0100000_22((Function2) createTransitionTo, 23));
            }

            public static C909480ZfL LIZJ(Object obj, Object state, Object obj2) {
                Intrinsics.checkNotNullParameter(obj, "<this>");
                Intrinsics.checkNotNullParameter(state, "state");
                return new C909480ZfL(state, obj2);
            }
        }

        public final <S extends STATE> void LIZ(Matcher<STATE, ? extends S> stateMatcher, Function1<? super GraphBuilder<STATE, EVENT, SIDE_EFFECT>.StateDefinitionBuilder<S>, Unit> init) {
            Intrinsics.checkNotNullParameter(stateMatcher, "stateMatcher");
            Intrinsics.checkNotNullParameter(init, "init");
            LinkedHashMap<Matcher<STATE, STATE>, C909470ZfK<STATE, EVENT, SIDE_EFFECT>> linkedHashMap = this.LIZIZ;
            StateDefinitionBuilder stateDefinitionBuilder = new StateDefinitionBuilder();
            init.invoke(stateDefinitionBuilder);
            linkedHashMap.put(stateMatcher, stateDefinitionBuilder.LIZ);
        }
    }

    public PlayerStateMachine(C909460ZfJ c909460ZfJ) {
        this.LIZ = c909460ZfJ;
        this.LIZIZ = new AtomicReference<>(c909460ZfJ.LIZ);
    }

    public static final class Matcher<T, R extends T> {
        public static final /* synthetic */ int LIZJ = 0;
        public final Class<R> LIZ;
        public final List<Function1<T, Boolean>> LIZIZ;

        public Matcher() {
            throw null;
        }

        public Matcher(Class cls) {
            this.LIZ = cls;
            this.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new ALambdaS906S0100000_22((Matcher) this, 249));
        }

        public final boolean LIZ(T value) {
            Intrinsics.checkNotNullParameter(value, "value");
            List<Function1<T, Boolean>> list = this.LIZIZ;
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

    public final C909470ZfK<STATE, EVENT, SIDE_EFFECT> LIZ(STATE state) {
        Map<Matcher<STATE, STATE>, C909470ZfK<STATE, EVENT, SIDE_EFFECT>> map = this.LIZ.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Matcher<STATE, STATE>, C909470ZfK<STATE, EVENT, SIDE_EFFECT>> entry : map.entrySet()) {
            if (entry.getKey().LIZ(state)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        C909470ZfK<STATE, EVENT, SIDE_EFFECT> c909470ZfK = (C909470ZfK) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (c909470ZfK != null) {
            return c909470ZfK;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Missing definition for state ");
        sb.append(state.getClass().getSimpleName());
        sb.append('!');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public final AbstractC909510ZfO<STATE, EVENT, SIDE_EFFECT> LIZIZ(final STATE state, final EVENT event) {
        for (Map.Entry<Matcher<EVENT, EVENT>, Function2<STATE, EVENT, C909480ZfL<STATE, SIDE_EFFECT>>> entry : LIZ(state).LIZJ.entrySet()) {
            Matcher<EVENT, EVENT> key = entry.getKey();
            Function2<STATE, EVENT, C909480ZfL<STATE, SIDE_EFFECT>> value = entry.getValue();
            if (key.LIZ(event)) {
                C909480ZfL<STATE, SIDE_EFFECT> c909480ZfLInvoke = value.invoke(state, event);
                return new C909490ZfM(state, event, c909480ZfLInvoke.LIZ, c909480ZfLInvoke.LIZIZ);
            }
        }
        return new AbstractC909510ZfO<STATE, EVENT, SIDE_EFFECT>(state, event) { // from class: X.0ZfN
            public final STATE LIZ;
            public final EVENT LIZIZ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C909500ZfN) {
                    return CheckNpe.checkEqual(((C909500ZfN) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("PlayerStateMachine$Transition$Invalid:%s,%s", LIZ());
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
