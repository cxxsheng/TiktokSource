package com.tt.miniapp.video.transaction;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public final class SingleTransactionManager {
    public static final Companion Companion = new Companion();
    public static volatile SingleTransactionManager singleTransactionManager;
    public final Transaction transaction;

    public static abstract class Transaction {
        public abstract void complete();

        public void execCommand(Object[] objArr) {
        }

        public abstract boolean rollback(int i, String str);

        public abstract void start();
    }

    public static final class Companion {
        public final synchronized SingleTransactionManager getSingleTransaction() {
            return SingleTransactionManager.singleTransactionManager;
        }

        public final synchronized void releaseSingleTransaction() {
            SingleTransactionManager.singleTransactionManager = null;
        }

        public final synchronized SingleTransactionManager obtainTransaction(Transaction transaction) {
            SingleTransactionManager singleTransactionManager;
            singleTransactionManager = new SingleTransactionManager(transaction);
            SingleTransactionManager.singleTransactionManager = singleTransactionManager;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("obtainTransaction: ");
            sb.append(transaction);
            BdpLogger.i("SingleTransactionManage", StringBuilderCache.release(sb));
            return singleTransactionManager;
        }
    }

    public final void start() {
        Transaction transaction = this.transaction;
        if (transaction != null) {
            transaction.start();
        }
    }

    public final void complete() {
        Companion.releaseSingleTransaction();
        Transaction transaction = this.transaction;
        if (transaction != null) {
            transaction.complete();
        }
    }

    public SingleTransactionManager(Transaction transaction) {
        this.transaction = transaction;
    }

    public final void execCommand(Object[] objArr) {
        Transaction transaction = this.transaction;
        if (transaction != null) {
            transaction.execCommand(objArr);
        }
    }

    public final boolean rollback(int i, String str) {
        Companion.releaseSingleTransaction();
        Transaction transaction = this.transaction;
        if (transaction != null) {
            return transaction.rollback(i, str);
        }
        return false;
    }
}
