package com.bytedance.im.core.internal.link.handler.notify.utils;

import com.bytedance.im.core.internal.task.ITaskRunnable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* loaded from: classes21.dex */
public final class CommandMessageCompensateUtils$getMessageBodyFromNet$1<T> implements ITaskRunnable {
    public final /* synthetic */ List<Long> a;
    public final /* synthetic */ CommandMessageCompensateUtils b;
    public final /* synthetic */ boolean c;

    public CommandMessageCompensateUtils$getMessageBodyFromNet$1(List<Long> list, CommandMessageCompensateUtils commandMessageCompensateUtils, boolean z) {
        this.a = list;
        this.b = commandMessageCompensateUtils;
        this.c = z;
    }

    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
    public final Object LJLJLLL() {
        if (!this.a.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator<Long> it = this.a.iterator();
            while (it.hasNext()) {
                hashSet.add(Long.valueOf(it.next().longValue()));
            }
            long jLongValue = this.a.get(0).longValue();
            long jLongValue2 = this.a.get(r1.size() - 1).longValue() - jLongValue;
            long j = jLongValue2 / 20;
            long j2 = jLongValue2 % 20;
            int i = (int) j;
            CommandMessageCompensateUtils commandMessageCompensateUtils = this.b;
            boolean z = this.c;
            for (int i2 = 0; i2 < i; i2++) {
                commandMessageCompensateUtils.m3(jLongValue + (i2 * 20), 20L, hashSet, z);
            }
            this.b.m3(jLongValue + (j * 20), 1 + j2, hashSet, this.c);
        }
        return Unit.INSTANCE;
    }
}
