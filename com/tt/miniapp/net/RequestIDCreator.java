package com.tt.miniapp.net;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public class RequestIDCreator {
    public static final AtomicInteger ID = new AtomicInteger(0);

    public static int create() {
        return ID.incrementAndGet();
    }
}
