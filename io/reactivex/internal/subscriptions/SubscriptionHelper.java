package io.reactivex.internal.subscriptions;

import X.C1632400sTL;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class SubscriptionHelper implements Subscription {
    public static final /* synthetic */ SubscriptionHelper[] $VALUES;
    public static final SubscriptionHelper CANCELLED;

    @Override // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j) {
    }

    static {
        SubscriptionHelper subscriptionHelper = new SubscriptionHelper();
        CANCELLED = subscriptionHelper;
        $VALUES = new SubscriptionHelper[]{subscriptionHelper};
    }

    public static void reportSubscriptionSet() {
        RxJavaPlugins.LIZJ(new ProtocolViolationException("Subscription already set!"));
    }

    public static SubscriptionHelper[] values() {
        return (SubscriptionHelper[]) $VALUES.clone();
    }

    public static SubscriptionHelper valueOf(String str) {
        return (SubscriptionHelper) Enum.valueOf(SubscriptionHelper.class, str);
    }

    public static boolean cancel(AtomicReference<Subscription> atomicReference) {
        Subscription andSet;
        Subscription subscription = atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (subscription != subscriptionHelper && (andSet = atomicReference.getAndSet(subscriptionHelper)) != subscriptionHelper) {
            if (andSet != null) {
                andSet.cancel();
                return true;
            }
            return true;
        }
        return false;
    }

    public static void reportMoreProduced(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("More produced than requested: ");
        sb.append(j);
        RxJavaPlugins.LIZJ(new ProtocolViolationException(StringBuilderCache.release(sb)));
    }

    public static boolean validate(long j) {
        if (j <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("n > 0 required but it was ");
            sb.append(j);
            RxJavaPlugins.LIZJ(new IllegalArgumentException(StringBuilderCache.release(sb)));
            return false;
        }
        return true;
    }

    public static boolean replace(AtomicReference<Subscription> atomicReference, Subscription subscription) {
        while (true) {
            Subscription subscription2 = atomicReference.get();
            if (subscription2 == CANCELLED) {
                if (subscription != null) {
                    subscription.cancel();
                }
                return false;
            }
            while (!atomicReference.compareAndSet(subscription2, subscription)) {
                if (atomicReference.get() != subscription2) {
                    break;
                }
            }
            return true;
        }
    }

    public static boolean validate(Subscription subscription, Subscription subscription2) {
        if (subscription2 == null) {
            RxJavaPlugins.LIZJ(new NullPointerException("next is null"));
            return false;
        }
        if (subscription != null) {
            subscription2.cancel();
            reportSubscriptionSet();
            return false;
        }
        return true;
    }

    public static boolean set(AtomicReference<Subscription> atomicReference, Subscription subscription) {
        while (true) {
            Subscription subscription2 = atomicReference.get();
            if (subscription2 == CANCELLED) {
                if (subscription != null) {
                    subscription.cancel();
                }
                return false;
            }
            while (!atomicReference.compareAndSet(subscription2, subscription)) {
                if (atomicReference.get() != subscription2) {
                    break;
                }
            }
            if (subscription2 != null) {
                subscription2.cancel();
            }
            return true;
        }
    }

    public static boolean setOnce(AtomicReference<Subscription> atomicReference, Subscription subscription) {
        ObjectHelper.requireNonNull(subscription, "s is null");
        while (!atomicReference.compareAndSet(null, subscription)) {
            if (atomicReference.get() != null) {
                subscription.cancel();
                if (atomicReference.get() != CANCELLED) {
                    reportSubscriptionSet();
                }
                return false;
            }
        }
        return true;
    }

    public static boolean setOnce(AtomicReference<Subscription> atomicReference, Subscription subscription, long j) {
        if (setOnce(atomicReference, subscription)) {
            subscription.request(j);
            return true;
        }
        return false;
    }

    public static boolean deferredSetOnce(AtomicReference<Subscription> atomicReference, AtomicLong atomicLong, Subscription subscription) {
        if (setOnce(atomicReference, subscription)) {
            long andSet = atomicLong.getAndSet(0L);
            if (andSet != 0) {
                subscription.request(andSet);
                return true;
            }
            return true;
        }
        return false;
    }

    public static void deferredRequest(AtomicReference<Subscription> atomicReference, AtomicLong atomicLong, long j) {
        Subscription subscription = atomicReference.get();
        if (subscription != null) {
            subscription.request(j);
            return;
        }
        if (!validate(j)) {
            return;
        }
        C1632400sTL.LIZ(atomicLong, j);
        Subscription subscription2 = atomicReference.get();
        if (subscription2 == null) {
            return;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return;
        }
        subscription2.request(andSet);
    }
}
