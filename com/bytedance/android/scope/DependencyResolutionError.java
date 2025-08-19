package com.bytedance.android.scope;

import X.C21121217eJ;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.text.StringsKt;

/* loaded from: classes39.dex */
public final class DependencyResolutionError extends Error {
    public static final C21121217eJ Companion = new C21121217eJ();
    public final List<ServiceDescriptor> dependencyTrace;

    public final List<ServiceDescriptor> getDependencyTrace$runtime() {
        return this.dependencyTrace;
    }

    public DependencyResolutionError() {
        this(null, null);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (this.dependencyTrace.isEmpty()) {
            return message;
        }
        String message2 = super.getMessage();
        if (message2 == null) {
            message2 = "";
        }
        StringBuilder sb = new StringBuilder(message2);
        StringsKt.appendln(sb);
        sb.append("Dependency trace:");
        StringsKt.appendln(sb);
        int size = this.dependencyTrace.size();
        int i = 0;
        for (Object obj : CollectionsKt__ReversedViewsKt.asReversedMutable(this.dependencyTrace)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            sb.append(((ServiceDescriptor) obj).getServiceCls().getName());
            if (i != size - 1) {
                sb.append(" ->");
            } else {
                sb.append(" *");
            }
            StringsKt.appendln(sb);
            i = i2;
        }
        return sb.toString();
    }

    public DependencyResolutionError(String str, Throwable th) {
        super(str, th);
        this.dependencyTrace = new ArrayList();
    }
}
