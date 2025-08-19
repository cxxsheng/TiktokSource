package com.bytedance.ecg_engine.sdk.trace;

import X.C01SV;
import X.C1AAN;
import X.C1AAP;
import X.C1G5C;
import X.C1G5D;
import X.C1G5E;
import X.C1G5F;
import X.C1G5G;
import X.C1G5I;
import X.C1G5J;
import X.C1G5L;
import X.C1G5N;
import X.C1G5P;
import X.C1G62;
import X.C1G63;
import X.C1G65;
import X.C1G67;
import X.C1G6D;
import X.C2330821G5l;
import X.C2330841G5n;
import X.C2330921G5v;
import X.InterfaceC2330851G5o;
import X.InterfaceC2330951G5y;
import com.bytedance.ecg_engine.api.trace.SpanKind;
import com.bytedance.ecg_engine.api.trace.StatusCode;
import com.bytedance.ecg_engine.sdk.internal.AttributesMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes47.dex */
public final class SdkSpan implements C1G6D {
    public static final Logger LJIJJ = Logger.getLogger(SdkSpan.class.getName());
    public final C1G63 LIZ;
    public final C1G5D LIZIZ;
    public final C1G5D LIZJ;
    public final InterfaceC2330851G5o LIZLLL;
    public final SpanKind LJ;
    public final C2330921G5v LJFF;
    public final C1G5N LJI;
    public final C1G5P LJII;
    public final long LJIIIIZZ;
    public final String LJIIJ;
    public AttributesMap LJIIJJI;
    public List<C1G65> LJIIL;
    public final List<Object> LJIILJJIL;
    public long LJIIZILJ;
    public Thread LJIJI;
    public final Object LJIIIZ = new Object();
    public int LJIILIIL = 0;
    public C1AAP LJIILLIIL = C1AAN.LIZIZ;
    public final int LJIILL = 0;
    public EndState LJIJ = EndState.NOT_ENDED;

    /* loaded from: classes42.dex */
    public enum EndState {
        NOT_ENDED,
        ENDING,
        ENDED
    }

    @Override // X.C1G5C
    public final C1G5D LIZ() {
        return this.LIZIZ;
    }

    @Override // X.C1G5C
    public final void end() {
        LJIIIIZZ(this.LJFF.LIZ());
    }

    static {
        C1G5E.LIZ("exception.type");
        C1G5E.LIZ("exception.message");
        C1G5E.LIZ("exception.stacktrace");
    }

    public final boolean LJIIIZ() {
        EndState endState = this.LJIJ;
        if (endState != EndState.NOT_ENDED) {
            if (endState == EndState.ENDING && ThreadMethodProxy.currentThread() == this.LJIJI) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final C2330821G5l LJIIJJI() {
        List listEmptyList;
        List listUnmodifiableList;
        C1G5G c1g5gImmutableCopy;
        int totalAddedValues;
        boolean z;
        C2330821G5l c2330821G5l;
        synchronized (this.LJIIIZ) {
            List<Object> list = this.LJIILJJIL;
            if (list != null && !list.isEmpty()) {
                listEmptyList = Collections.unmodifiableList(this.LJIILJJIL);
            } else {
                listEmptyList = Collections.emptyList();
            }
            List<C1G65> list2 = this.LJIIL;
            if (list2 == null) {
                listUnmodifiableList = Collections.emptyList();
            } else if (this.LJIJ == EndState.ENDED) {
                listUnmodifiableList = Collections.unmodifiableList(list2);
            } else {
                listUnmodifiableList = Collections.unmodifiableList(new ArrayList(this.LJIIL));
            }
            AttributesMap attributesMap = this.LJIIJJI;
            if (attributesMap != null && !attributesMap.isEmpty()) {
                if (this.LJIJ == EndState.ENDED) {
                    c1g5gImmutableCopy = this.LJIIJJI;
                } else {
                    c1g5gImmutableCopy = this.LJIIJJI.immutableCopy();
                }
            } else {
                c1g5gImmutableCopy = C1G5J.d;
            }
            AttributesMap attributesMap2 = this.LJIIJJI;
            if (attributesMap2 == null) {
                totalAddedValues = 0;
            } else {
                totalAddedValues = attributesMap2.getTotalAddedValues();
            }
            int i = this.LJIILIIL;
            int i2 = this.LJIILL;
            C1AAP c1aap = this.LJIILLIIL;
            String str = this.LJIIJ;
            long j = this.LJIIZILJ;
            if (this.LJIJ == EndState.ENDED) {
                z = true;
            } else {
                z = false;
            }
            c2330821G5l = new C2330821G5l(this, listEmptyList, listUnmodifiableList, c1g5gImmutableCopy, totalAddedValues, i, i2, c1aap, str, j, z);
        }
        return c2330821G5l;
    }

    public final String toString() {
        String str;
        String strValueOf;
        String strValueOf2;
        long j;
        long j2;
        long j3;
        synchronized (this.LJIIIZ) {
            str = this.LJIIJ;
            strValueOf = String.valueOf(this.LJIIJJI);
            strValueOf2 = String.valueOf(this.LJIILLIIL);
            j = this.LJIILIIL;
            j2 = this.LJIIZILJ;
            j3 = this.LJIILL;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SdkSpan{traceId=");
        sb.append(((C2330841G5n) this.LIZIZ).LIZIZ);
        sb.append(", spanId=");
        sb.append(((C2330841G5n) this.LIZIZ).LIZJ);
        sb.append(", parentSpanContext=");
        sb.append(this.LIZJ);
        sb.append(", name=");
        sb.append(str);
        sb.append(", kind=");
        sb.append(this.LJ);
        sb.append(", attributes=");
        sb.append(strValueOf);
        sb.append(", status=");
        sb.append(strValueOf2);
        sb.append(", totalRecordedEvents=");
        sb.append(j);
        sb.append(", totalRecordedLinks=");
        sb.append(j3);
        sb.append(", startEpochNanos=");
        sb.append(this.LJIIIIZZ);
        sb.append(", endEpochNanos=");
        sb.append(j2);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1G5C
    public final C1G62 LJ(C1G62 c1g62) {
        return c1g62.LIZ(this);
    }

    @Override // X.C1G5C
    public final C1G5C LJI(StatusCode statusCode) {
        LIZJ(statusCode, "");
        return this;
    }

    @Override // X.C1G5C
    public final C1G5C LIZIZ(String str) {
        if (str != null) {
            this.LJFF.LIZ();
            LJII(new C1G67(C1G5J.d, str));
        }
        return this;
    }

    public final void LJII(C1G67 c1g67) {
        synchronized (this.LJIIIZ) {
            if (!LJIIIZ()) {
                LJIJJ.log(Level.FINE, "Calling addEvent() on an ended Span.");
                return;
            }
            if (this.LJIIL == null) {
                this.LJIIL = new ArrayList();
            }
            if (((ArrayList) this.LJIIL).size() < this.LIZ.LIZJ()) {
                ((ArrayList) this.LJIIL).add(c1g67);
            }
            this.LJIILIIL++;
        }
    }

    public final void LJIIIIZZ(long j) {
        synchronized (this.LJIIIZ) {
            if (this.LJIJ != EndState.NOT_ENDED) {
                LJIJJ.log(Level.FINE, "Calling end() on an ended or ending Span.");
                return;
            }
            this.LJIIZILJ = j;
            this.LJIJI = ThreadMethodProxy.currentThread();
            this.LJIJ = EndState.ENDING;
            InterfaceC2330851G5o interfaceC2330851G5o = this.LIZLLL;
            if (interfaceC2330851G5o instanceof InterfaceC2330951G5y) {
                InterfaceC2330951G5y interfaceC2330951G5y = (InterfaceC2330951G5y) interfaceC2330851G5o;
                if (interfaceC2330951G5y.LJJIIZ()) {
                    interfaceC2330951G5y.LJIIZILJ(this);
                }
            }
            synchronized (this.LJIIIZ) {
                this.LJIJ = EndState.ENDED;
            }
            if (this.LIZLLL.LJIIIIZZ()) {
                this.LIZLLL.LJJIJIL(this);
            }
        }
    }

    @Override // X.C1G5C
    public final C1G5C setAttribute(String str, String str2) {
        LJIIJ(C1G5E.LIZ(str), str2);
        return this;
    }

    @Override // X.C1G5C
    public final void LIZLLL(long j, TimeUnit timeUnit) {
        long nanos;
        if (timeUnit == null) {
            timeUnit = TimeUnit.NANOSECONDS;
        }
        if (j == 0) {
            nanos = this.LJFF.LIZ();
        } else {
            nanos = timeUnit.toNanos(j);
        }
        LJIIIIZZ(nanos);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004a A[Catch: all -> 0x0056, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x000b, B:8:0x0014, B:10:0x0016, B:12:0x001e, B:13:0x0027, B:17:0x002d, B:19:0x0033, B:25:0x0044, B:29:0x0052, B:30:0x0054, B:28:0x0050, B:26:0x0047, B:27:0x004a), top: B:36:0x0005 }] */
    @Override // X.C1G5C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1G5C LIZJ(com.bytedance.ecg_engine.api.trace.StatusCode r5, java.lang.String r6) {
        /*
            r4 = this;
            if (r5 == 0) goto L59
            java.lang.Object r3 = r4.LJIIIZ
            monitor-enter(r3)
            boolean r0 = r4.LJIIIZ()     // Catch: java.lang.Throwable -> L56
            if (r0 != 0) goto L16
            java.util.logging.Logger r2 = com.bytedance.ecg_engine.sdk.trace.SdkSpan.LJIJJ     // Catch: java.lang.Throwable -> L56
            java.util.logging.Level r1 = java.util.logging.Level.FINE     // Catch: java.lang.Throwable -> L56
            java.lang.String r0 = "Calling setStatus() on an ended Span."
            r2.log(r1, r0)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L56
            return r4
        L16:
            X.1AAP r0 = r4.LJIILLIIL     // Catch: java.lang.Throwable -> L56
            com.bytedance.ecg_engine.api.trace.StatusCode r1 = r0.LIZ     // Catch: java.lang.Throwable -> L56
            com.bytedance.ecg_engine.api.trace.StatusCode r0 = com.bytedance.ecg_engine.api.trace.StatusCode.OK     // Catch: java.lang.Throwable -> L56
            if (r1 != r0) goto L29
            java.util.logging.Logger r2 = com.bytedance.ecg_engine.sdk.trace.SdkSpan.LJIJJ     // Catch: java.lang.Throwable -> L56
            java.util.logging.Level r1 = java.util.logging.Level.FINE     // Catch: java.lang.Throwable -> L56
            java.lang.String r0 = "Calling setStatus() on a Span that is already set to OK."
            r2.log(r1, r0)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L56
            return r4
        L29:
            if (r6 != 0) goto L2d
            java.lang.String r6 = ""
        L2d:
            boolean r0 = r6.isEmpty()     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L4a
            int[] r1 = X.C1AAM.LIZ     // Catch: java.lang.Throwable -> L56
            int r0 = r5.ordinal()     // Catch: java.lang.Throwable -> L56
            r1 = r1[r0]     // Catch: java.lang.Throwable -> L56
            r0 = 1
            if (r1 == r0) goto L47
            r0 = 2
            if (r1 == r0) goto L50
            r0 = 3
            if (r1 != r0) goto L4a
            X.1AAP r0 = X.C1AAN.LIZJ     // Catch: java.lang.Throwable -> L56
            goto L52
        L47:
            X.1AAP r0 = X.C1AAN.LIZIZ     // Catch: java.lang.Throwable -> L56
            goto L52
        L4a:
            X.1AAP r0 = new X.1AAP     // Catch: java.lang.Throwable -> L56
            r0.<init>(r5, r6)     // Catch: java.lang.Throwable -> L56
            goto L52
        L50:
            X.1AAP r0 = X.C1AAN.LIZ     // Catch: java.lang.Throwable -> L56
        L52:
            r4.LJIILLIIL = r0     // Catch: java.lang.Throwable -> L56
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L56
            return r4
        L56:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L56
            throw r0
        L59:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ecg_engine.sdk.trace.SdkSpan.LIZJ(com.bytedance.ecg_engine.api.trace.StatusCode, java.lang.String):X.1G5C");
    }

    @Override // X.C1G5C
    public final C1G5C LJFF(String str, C1G5G c1g5g) {
        if (str != null) {
            if (c1g5g == null) {
                c1g5g = C1G5J.d;
            }
            c1g5g.size();
            this.LJFF.LIZ();
            int iLIZIZ = this.LIZ.LIZIZ();
            this.LIZ.getClass();
            if (!c1g5g.isEmpty() && c1g5g.size() > iLIZIZ) {
                C1G5I c1g5i = new C1G5I();
                int i = 0;
                for (Map.Entry<C1G5L<?>, Object> entry : c1g5g.asMap().entrySet()) {
                    if (i >= iLIZIZ) {
                        break;
                    }
                    c1g5i.LIZIZ(entry.getKey(), C01SV.LIZ(UserPublishActiveness.INVALID_VALUE, entry.getValue()));
                    i++;
                }
                c1g5g = c1g5i.LIZ();
            }
            LJII(new C1G67(c1g5g, str));
        }
        return this;
    }

    public final C1G5C LJIIJ(C1G5L c1g5l, Object obj) {
        if (!((C1G5F) c1g5l).LIZIZ.isEmpty() && obj != null) {
            synchronized (this.LJIIIZ) {
                if (!LJIIIZ()) {
                    LJIJJ.log(Level.FINE, "Calling setAttribute() on an ended Span.");
                    return this;
                }
                if (this.LJIIJJI == null) {
                    long jLIZ = this.LIZ.LIZ();
                    this.LIZ.getClass();
                    this.LJIIJJI = AttributesMap.create(jLIZ, UserPublishActiveness.INVALID_VALUE);
                }
                this.LJIIJJI.put((C1G5L<C1G5L>) c1g5l, (C1G5L) obj);
                return this;
            }
        }
        return this;
    }

    public SdkSpan(C2330841G5n c2330841G5n, String str, C1G5P c1g5p, SpanKind spanKind, C1G5D c1g5d, C1G63 c1g63, InterfaceC2330851G5o interfaceC2330851G5o, C2330921G5v c2330921G5v, C1G5N c1g5n, AttributesMap attributesMap, List list, long j) {
        this.LIZIZ = c2330841G5n;
        this.LJII = c1g5p;
        this.LIZJ = c1g5d;
        this.LJIILJJIL = list;
        this.LJIIJ = str;
        this.LJ = spanKind;
        this.LIZLLL = interfaceC2330851G5o;
        this.LJI = c1g5n;
        this.LJFF = c2330921G5v;
        this.LJIIIIZZ = j;
        this.LJIIJJI = attributesMap;
        this.LIZ = c1g63;
    }
}
