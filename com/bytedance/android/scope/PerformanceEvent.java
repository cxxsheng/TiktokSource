package com.bytedance.android.scope;

import X.InterfaceC1530005s7;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface PerformanceEvent {
    public static final Companion Companion = Companion.LIZ;

    String getEventName();

    Map<Key<?>, Object> getEventParams();

    long getTimestamp();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Key<Long> LIZIZ = new Key<>("thread_id");
        public static final Key<String> LIZJ = new Key<>("thread_name");
        public static final Key<InterfaceC1530005s7> LIZLLL = new Key<>("scope");
        public static final Key<ServiceDescriptor> LJ = new Key<>("service_desc");

        public final Key<InterfaceC1530005s7> getSCOPE() {
            return LIZLLL;
        }

        public final Key<ServiceDescriptor> getSERVICE_DESC() {
            return LJ;
        }

        public final Key<Long> getTHREAD_ID() {
            return LIZIZ;
        }

        public final Key<String> getTHREAD_NAME() {
            return LIZJ;
        }
    }

    public static final class Key<T> {
        public final String LIZ;

        public final String toString() {
            return this.LIZ;
        }

        public Key(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.LIZ = name;
        }
    }
}
