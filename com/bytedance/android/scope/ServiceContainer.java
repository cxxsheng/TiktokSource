package com.bytedance.android.scope;

import X.C07VH;
import X.C17W9;
import X.C21233817wT;
import X.C21234217wX;
import X.C21234517wa;
import X.InterfaceC1530005s7;
import com.bytedance.android.scope.PerformanceEvent;
import com.bytedance.android.scope.internal.MultiMapKt$multiMapOf$1;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ServiceContainer {
    public final ReentrantReadWriteLock LIZ;
    public final InterfaceC1530005s7 LIZIZ;
    public final C21234217wX LIZJ;
    public final Map<ServiceDescriptor, ServiceState> LIZLLL;
    public final List<ServiceState> LJ;
    public final C21233817wT LJFF;
    public boolean LJI;

    public static final class ServiceState {
        public final ServiceDescriptor LIZ;
        public State LIZIZ;
        public C07VH LIZJ;
        public C17W9 LIZLLL;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* loaded from: classes13.dex */
        public static final class State {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ State[] $VALUES;
            public static final State CONFIGURED;
            public static final State CREATED;
            public static final State STARTED;
            public static final State STOPPED;
            public static final State UNINITIALIZED;

            public static EnumEntries<State> getEntries() {
                return $ENTRIES;
            }

            public static State[] values() {
                return (State[]) $VALUES.clone();
            }

            static {
                State state = new State("UNINITIALIZED", 0);
                UNINITIALIZED = state;
                State state2 = new State("CONFIGURED", 1);
                CONFIGURED = state2;
                State state3 = new State("CREATED", 2);
                CREATED = state3;
                State state4 = new State("STARTED", 3);
                STARTED = state4;
                State state5 = new State("STOPPED", 4);
                STOPPED = state5;
                State[] stateArr = {state, state2, state3, state4, state5};
                $VALUES = stateArr;
                $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
            }

            public static State valueOf(String str) {
                return (State) Enum.valueOf(State.class, str);
            }

            public State(String str, int i) {
            }
        }

        public final void LIZIZ() {
            State state = State.CREATED;
            if (this.LIZIZ == state) {
                C07VH c07vh = this.LIZJ;
                Intrinsics.checkNotNull(c07vh);
                c07vh.onStart();
                this.LIZIZ = State.STARTED;
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Required state is ");
            sb.append(state);
            sb.append(" but got ");
            sb.append(this.LIZIZ);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }

        public ServiceState(ServiceDescriptor serviceDesc) {
            Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
            this.LIZ = serviceDesc;
            this.LIZIZ = State.UNINITIALIZED;
        }

        public final void LIZ(C07VH inst) {
            Intrinsics.checkNotNullParameter(inst, "inst");
            State state = State.UNINITIALIZED;
            State state2 = State.CONFIGURED;
            State state3 = this.LIZIZ;
            if (state3 != state && state3 != state2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Required state is ");
                sb.append(state);
                sb.append('|');
                sb.append(state2);
                sb.append(" but got ");
                sb.append(this.LIZIZ);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            this.LIZJ = inst;
            this.LIZLLL = null;
            this.LIZIZ = State.CREATED;
        }
    }

    public final void LIZ(C21234517wa c21234517wa) {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        PerformanceEvent.Companion companion = PerformanceEvent.Companion;
        c21234517wa.LIZ(companion.getTHREAD_ID(), Long.valueOf(threadCurrentThread.getId()));
        c21234517wa.LIZ(companion.getTHREAD_NAME(), threadCurrentThread.getName());
        c21234517wa.LIZ(companion.getSCOPE(), this.LIZIZ);
    }

    public ServiceContainer(ReentrantReadWriteLock nodeLock, InterfaceC1530005s7 thisScope) {
        Intrinsics.checkNotNullParameter(nodeLock, "nodeLock");
        Intrinsics.checkNotNullParameter(thisScope, "thisScope");
        this.LIZ = nodeLock;
        this.LIZIZ = thisScope;
        this.LIZJ = new C21234217wX(new HashMap(), MultiMapKt$multiMapOf$1.INSTANCE);
        this.LIZLLL = new HashMap();
        this.LJ = new ArrayList();
        this.LJFF = new C21233817wT(thisScope);
    }

    public final void LIZIZ(InterfaceC1530005s7 childScope, boolean z) {
        Intrinsics.checkNotNullParameter(childScope, "childScope");
        if (z) {
            Iterator<LifecycleObserver> it = this.LJFF.LJ.iterator();
            while (it.hasNext()) {
                it.next().onScopeEntered(this.LIZIZ, childScope);
            }
        } else {
            Iterator<LifecycleObserver> it2 = this.LJFF.LJ.iterator();
            while (it2.hasNext()) {
                it2.next().onScopeLeft(this.LIZIZ, childScope);
            }
        }
    }
}
