package com.facebook.net;

import java.util.ArrayList;

/* loaded from: classes32.dex */
public final class RetryInterceptManager {
    public static volatile RetryInterceptManager LIZLLL;
    public volatile int LIZ = 3;
    public volatile ArrayList<Integer> LIZIZ;
    public volatile ArrayList<Integer> LIZJ;

    public final synchronized void LIZLLL() {
    }

    public static RetryInterceptManager LIZJ() {
        if (LIZLLL == null) {
            synchronized (RetryInterceptManager.class) {
                if (LIZLLL == null) {
                    LIZLLL = new RetryInterceptManager();
                }
            }
        }
        return LIZLLL;
    }

    public final synchronized int LIZ(int i) {
        if (this.LIZIZ == null) {
            ArrayList<Integer> arrayList = new ArrayList<>(3);
            arrayList.add(3000);
            arrayList.add(5000);
            arrayList.add(15000);
            this.LIZIZ = arrayList;
        }
        if (i < this.LIZIZ.size()) {
            return this.LIZIZ.get(i).intValue();
        }
        return this.LIZIZ.get(this.LIZIZ.size() - 1).intValue();
    }

    public final synchronized int LIZIZ(int i) {
        if (this.LIZJ == null) {
            ArrayList<Integer> arrayList = new ArrayList<>(3);
            arrayList.add(5000);
            arrayList.add(5000);
            arrayList.add(15000);
            this.LIZJ = arrayList;
        }
        if (i < this.LIZJ.size()) {
            return this.LIZJ.get(i).intValue();
        }
        return this.LIZJ.get(this.LIZJ.size() - 1).intValue();
    }

    public static class RetryWrapException extends Exception {
        public final Exception e;
        public final int retryCount;

        public RetryWrapException(Exception exc, int i) {
            this.e = exc;
            this.retryCount = i;
        }
    }
}
