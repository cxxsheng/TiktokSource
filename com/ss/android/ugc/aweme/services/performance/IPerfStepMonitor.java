package com.ss.android.ugc.aweme.services.performance;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public interface IPerfStepMonitor {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void end(String str, String str2, Long l);

    void path(String str, long j, Function1<? super IBuilder, Unit> function1);

    void path(String str, Function1<? super IBuilder, Unit> function1);

    void pathStart(String str, Function1<? super IBuilder, Unit> function1);

    void start(String str, String str2, Long l);

    void step(String str, String str2, Long l);

    public interface IBuilder {
        void count(String str, int i);

        void finishFlag(String str);

        long getCurrentTimeMs();

        void param(String str, double d);

        void param(String str, int i);

        void param(String str, long j);

        void param(String str, String str2);

        void param(String str, boolean z);

        void paramJsonString(String str, Object obj);

        void params(Map<String, String> map);

        void pathEnd();

        void pathEndWait(String... strArr);

        void step(String str, Long l);

        void time(long j);

        public static final class DefaultImpls {
            public static /* synthetic */ void count$default(IBuilder iBuilder, String str, int i, int i2, Object obj) {
                if (obj == null) {
                    if ((i2 & 2) != 0) {
                        i = 1;
                    }
                    iBuilder.count(str, i);
                    return;
                }
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: count");
            }

            public static /* synthetic */ void step$default(IBuilder iBuilder, String str, Long l, int i, Object obj) {
                if (obj == null) {
                    if ((i & 2) != 0) {
                        l = null;
                    }
                    iBuilder.step(str, l);
                    return;
                }
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: step");
            }
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ void start$default(IPerfStepMonitor iPerfStepMonitor, String str, String str2, Long l, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    l = null;
                }
                iPerfStepMonitor.start(str, str2, l);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
        }

        public static /* synthetic */ void step$default(IPerfStepMonitor iPerfStepMonitor, String str, String str2, Long l, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    l = null;
                }
                iPerfStepMonitor.step(str, str2, l);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: step");
        }
    }
}
