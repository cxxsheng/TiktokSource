package com.ss.android.ugc.aweme.payment.state;

import X.AbstractC909660Zfd;
import X.C2236651CZg;
import X.C2237591CbC;
import X.C909650Zfc;
import X.C909670Zfe;
import X.C909690Zfg;
import X.C909700Zfh;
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
public final class StateMachine<STATE, EVENT, SIDE_EFFECT> {
    public static final /* synthetic */ int LIZJ = 0;
    public final C909670Zfe<STATE, EVENT, SIDE_EFFECT> LIZ;
    public final AtomicReference<STATE> LIZIZ;

    public static final class GraphBuilder<STATE, EVENT, SIDE_EFFECT> {
        public STATE LIZ;
        public final LinkedHashMap<Matcher<STATE, STATE>, C909690Zfg<STATE, EVENT, SIDE_EFFECT>> LIZIZ;
        public final ArrayList<Function1<AbstractC909660Zfd<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit>> LIZJ;

        public GraphBuilder() {
            this(null);
        }

        public GraphBuilder(C909670Zfe<STATE, EVENT, SIDE_EFFECT> c909670Zfe) {
            STATE state;
            List<Function1<AbstractC909660Zfd<? extends STATE, ? extends EVENT, ? extends SIDE_EFFECT>, Unit>> list;
            Map<Matcher<STATE, STATE>, C909690Zfg<STATE, EVENT, SIDE_EFFECT>> map;
            if (c909670Zfe != null) {
                state = c909670Zfe.LIZ;
            } else {
                state = null;
            }
            this.LIZ = state;
            this.LIZIZ = new LinkedHashMap<>((c909670Zfe == null || (map = c909670Zfe.LIZIZ) == null) ? MapsKt__MapsKt.emptyMap() : map);
            this.LIZJ = new ArrayList<>((c909670Zfe == null || (list = c909670Zfe.LIZJ) == null) ? CollectionsKt__CollectionsKt.emptyList() : list);
        }

        public final class StateDefinitionBuilder<S extends STATE> {
            public final C909690Zfg<STATE, EVENT, SIDE_EFFECT> LIZ = new C909690Zfg<>();

            public final <E extends EVENT> void LIZ(Matcher<EVENT, ? extends E> eventMatcher, Function2<? super S, ? super E, ? extends C909700Zfh<? extends STATE, ? extends SIDE_EFFECT>> createTransitionTo) {
                Intrinsics.checkNotNullParameter(eventMatcher, "eventMatcher");
                Intrinsics.checkNotNullParameter(createTransitionTo, "createTransitionTo");
                this.LIZ.LIZJ.put(eventMatcher, new ALambdaS959S0100000_22((Function2) createTransitionTo, 37));
            }

            public static C909700Zfh LIZIZ(Object obj, C2236651CZg state, C2237591CbC c2237591CbC) {
                Intrinsics.checkNotNullParameter(obj, "<this>");
                Intrinsics.checkNotNullParameter(state, "state");
                return new C909700Zfh(state, c2237591CbC);
            }
        }

        public final <S extends STATE> void LIZ(Matcher<STATE, ? extends S> stateMatcher, Function1<? super GraphBuilder<STATE, EVENT, SIDE_EFFECT>.StateDefinitionBuilder<S>, Unit> init) {
            Intrinsics.checkNotNullParameter(stateMatcher, "stateMatcher");
            Intrinsics.checkNotNullParameter(init, "init");
            LinkedHashMap<Matcher<STATE, STATE>, C909690Zfg<STATE, EVENT, SIDE_EFFECT>> linkedHashMap = this.LIZIZ;
            StateDefinitionBuilder stateDefinitionBuilder = new StateDefinitionBuilder();
            init.invoke(stateDefinitionBuilder);
            linkedHashMap.put(stateMatcher, stateDefinitionBuilder.LIZ);
        }
    }

    public StateMachine(C909670Zfe c909670Zfe) {
        this.LIZ = c909670Zfe;
        this.LIZIZ = new AtomicReference<>(c909670Zfe.LIZ);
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
            this.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new ALambdaS906S0100000_22((Matcher) this, 651));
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

    public final C909690Zfg<STATE, EVENT, SIDE_EFFECT> LIZ(STATE state) {
        Map<Matcher<STATE, STATE>, C909690Zfg<STATE, EVENT, SIDE_EFFECT>> map = this.LIZ.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Matcher<STATE, STATE>, C909690Zfg<STATE, EVENT, SIDE_EFFECT>> entry : map.entrySet()) {
            if (entry.getKey().LIZ(state)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        C909690Zfg<STATE, EVENT, SIDE_EFFECT> c909690Zfg = (C909690Zfg) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (c909690Zfg != null) {
            return c909690Zfg;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Missing definition for state ");
        sb.append(state.getClass().getSimpleName());
        sb.append('!');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public final AbstractC909660Zfd<STATE, EVENT, SIDE_EFFECT> LIZIZ(final STATE state, final EVENT event) {
        for (Map.Entry<Matcher<EVENT, EVENT>, Function2<STATE, EVENT, C909700Zfh<STATE, SIDE_EFFECT>>> entry : LIZ(state).LIZJ.entrySet()) {
            Matcher<EVENT, EVENT> key = entry.getKey();
            Function2<STATE, EVENT, C909700Zfh<STATE, SIDE_EFFECT>> value = entry.getValue();
            if (key.LIZ(event)) {
                C909700Zfh<STATE, SIDE_EFFECT> c909700ZfhInvoke = value.invoke(state, event);
                return new C909650Zfc(state, event, c909700ZfhInvoke.LIZ, c909700ZfhInvoke.LIZIZ);
            }
        }
        return new AbstractC909660Zfd<STATE, EVENT, SIDE_EFFECT>(state, event) { // from class: X.0Zfb
            public final STATE LIZ;
            public final EVENT LIZIZ;

            public final Object[] LIZJ() {
                return new Object[]{this.LIZ, this.LIZIZ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C909640Zfb) {
                    return CheckNpe.checkEqual(((C909640Zfb) obj).LIZJ(), LIZJ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZJ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("StateMachine$Transition$Invalid:%s,%s", LIZJ());
            }

            @Override // X.AbstractC909660Zfd
            public final EVENT LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC909660Zfd
            public final STATE LIZIZ() {
                return this.LIZ;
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
