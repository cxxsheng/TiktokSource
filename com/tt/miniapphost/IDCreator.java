package com.tt.miniapphost;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public class IDCreator {
    public static AtomicInteger sId = new AtomicInteger(0);

    public static int create() {
        return sId.incrementAndGet();
    }
}
