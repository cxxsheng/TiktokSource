package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public final class CpuScheduleInfo {
    public boolean bindLittleCore;
    public final Lazy enable$delegate;
    public int threadPriority;
    public boolean threadPriorityEnable;

    public final boolean getBindLittleCore() {
        return this.bindLittleCore;
    }

    public final int getThreadPriority() {
        return this.threadPriority;
    }

    public final boolean getThreadPriorityEnable() {
        return this.threadPriorityEnable;
    }

    public final boolean getEnable() {
        return ((Boolean) this.enable$delegate.getValue()).booleanValue();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CpuScheduleInfo{bindLittleCore=");
        sb.append(this.bindLittleCore);
        sb.append(", threadPriorityEnable=");
        sb.append(this.threadPriorityEnable);
        sb.append(", threadPriority=");
        sb.append(this.threadPriority);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setBindLittleCore(boolean z) {
        this.bindLittleCore = z;
    }

    public final void setThreadPriority(int i) {
        this.threadPriority = i;
    }

    public final void setThreadPriorityEnable(boolean z) {
        this.threadPriorityEnable = z;
    }

    public CpuScheduleInfo(final long j) {
        boolean z;
        this.enable$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.lego.experiment.CpuScheduleInfo$enable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z2;
                if (j > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            }
        });
        if ((1 & j) > 0) {
            z = true;
        } else {
            z = false;
        }
        this.bindLittleCore = z;
        this.threadPriorityEnable = (2 & j) > 0;
        int i = ((int) ((j & 252) >> 2)) - 20;
        this.threadPriority = i;
        if (i > 19) {
            this.threadPriority = 19;
        } else {
            if (i >= -20) {
                return;
            }
            this.threadPriority = -20;
        }
    }
}
