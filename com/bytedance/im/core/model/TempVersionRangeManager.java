package com.bytedance.im.core.model;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes37.dex */
public final class TempVersionRangeManager extends MultiInstanceBaseObject {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    public static final class ProcessingVersion {
        public final long LIZ;
        public final long LIZIZ;
        public long LIZJ;

        public ProcessingVersion() {
            this(-1L, -1L);
        }

        public ProcessingVersion(long j, long j2) {
            this.LIZ = j;
            this.LIZIZ = j2;
            this.LIZJ = -1L;
        }
    }

    public static final class TempVersionRange extends MultiInstanceBaseObject {
        public final List<ProcessingVersion> a;

        public final synchronized void reset() {
            ((ArrayList) this.a).clear();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TempVersionRange(IMSdkContext context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.a = new ArrayList();
        }

        public final synchronized boolean h3(Long l) {
            boolean z = false;
            if (l == null) {
                return false;
            }
            l.longValue();
            List<ProcessingVersion> list = this.a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<ProcessingVersion> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (it.next().LIZIZ == l.longValue()) {
                        z = true;
                        break;
                    }
                }
            }
            return z;
        }

        public final synchronized ProcessingVersion i3(Long l) {
            ProcessingVersion processingVersion = null;
            if (l == null) {
                return null;
            }
            l.longValue();
            int size = this.a.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                ProcessingVersion processingVersion2 = (ProcessingVersion) ((ArrayList) this.a).get(i);
                if (processingVersion2.LIZIZ != l.longValue()) {
                    i++;
                } else {
                    processingVersion = processingVersion2;
                    break;
                }
            }
            TypeIntrinsics.asMutableCollection(this.a).remove(processingVersion);
            return processingVersion;
        }

        public final synchronized void g3(Long l, Long l2) {
            if (l != null && l2 != null) {
                ProcessingVersion processingVersion = new ProcessingVersion(l.longValue(), l2.longValue());
                int size = this.a.size();
                Long lValueOf = null;
                int i = 0;
                ProcessingVersion processingVersion2 = null;
                while (true) {
                    if (i < size) {
                        ProcessingVersion processingVersion3 = (ProcessingVersion) ((ArrayList) this.a).get(i);
                        if (processingVersion3.LIZIZ > l2.longValue()) {
                            break;
                        }
                        i++;
                        processingVersion2 = processingVersion3;
                    } else {
                        i = -1;
                        break;
                    }
                }
                if (processingVersion2 != null) {
                    lValueOf = Long.valueOf(processingVersion2.LIZIZ);
                }
                if (Intrinsics.areEqual(lValueOf, l)) {
                    processingVersion2.LIZJ = l2.longValue();
                }
                if (i == -1) {
                    ((ArrayList) this.a).add(processingVersion);
                } else {
                    ((ArrayList) this.a).add(i, processingVersion);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempVersionRangeManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(imSdkContext, 91));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(imSdkContext, 88));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(imSdkContext, 89));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(imSdkContext, 92));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(imSdkContext, 90));
    }
}
