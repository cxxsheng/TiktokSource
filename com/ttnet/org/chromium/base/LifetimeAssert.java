package com.ttnet.org.chromium.base;

import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ttnet.org.chromium.build.BuildConfig;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes48.dex */
public class LifetimeAssert {
    public static TestHook sTestHook;
    public final Object mTarget;
    public final WrappedReference mWrapper;

    public interface TestHook {
        void onCleaned(WrappedReference wrappedReference, String str);
    }

    public static class CreationException extends RuntimeException {
        public CreationException() {
            super("vvv This is where object was created. vvv");
        }
    }

    public static void resetForTesting() {
        if (!BuildConfig.ENABLE_ASSERTS) {
            return;
        }
        WrappedReference.sActiveWrappers.clear();
    }

    public static class WrappedReference extends PhantomReference<Object> {
        public final CreationException mCreationException;
        public boolean mSafeToGc;
        public final Class<?> mTargetClass;
        public static ReferenceQueue<Object> sReferenceQueue = new ReferenceQueue<>();
        public static Set<WrappedReference> sActiveWrappers = Collections.synchronizedSet(new HashSet());

        static {
            new TransmitThread("GcStateAssertQueue") { // from class: com.ttnet.org.chromium.base.LifetimeAssert.WrappedReference.1
                public CallbackRunnable _d_p;

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        com_ttnet_org_chromium_base_LifetimeAssert$WrappedReference$1_fork_by_async_run();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }

                public void com_ttnet_org_chromium_base_LifetimeAssert$WrappedReference$1_fork_by_async_run() {
                    while (true) {
                        try {
                            WrappedReference wrappedReference = (WrappedReference) WrappedReference.sReferenceQueue.remove();
                            if (WrappedReference.sActiveWrappers.remove(wrappedReference)) {
                                if (!wrappedReference.mSafeToGc) {
                                    String str = String.format("Object of type %s was GC'ed without cleanup. Refer to \"Caused by\" for where object was created.", wrappedReference.mTargetClass.getName());
                                    TestHook testHook = LifetimeAssert.sTestHook;
                                    if (testHook != null) {
                                        testHook.onCleaned(wrappedReference, str);
                                    } else {
                                        throw new LifetimeAssertException(str, wrappedReference.mCreationException);
                                    }
                                } else {
                                    TestHook testHook2 = LifetimeAssert.sTestHook;
                                    if (testHook2 != null) {
                                        testHook2.onCleaned(wrappedReference, null);
                                    }
                                }
                            }
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }

                {
                    setDaemon(true);
                    ThreadMethodProxy.start(this);
                }
            };
        }

        public WrappedReference(Object obj, CreationException creationException, boolean z) {
            super(obj, sReferenceQueue);
            this.mCreationException = creationException;
            this.mSafeToGc = z;
            this.mTargetClass = obj.getClass();
            sActiveWrappers.add(this);
        }
    }

    public static void assertAllInstancesDestroyedForTesting() {
        if (!BuildConfig.ENABLE_ASSERTS) {
            return;
        }
        synchronized (WrappedReference.sActiveWrappers) {
            try {
                for (WrappedReference wrappedReference : WrappedReference.sActiveWrappers) {
                    if (!wrappedReference.mSafeToGc) {
                        throw new LifetimeAssertException(String.format("Object of type %s was not destroyed after test completed. Refer to \"Caused by\" for where object was created.", wrappedReference.mTargetClass.getName()), wrappedReference.mCreationException);
                    }
                }
            } finally {
                WrappedReference.sActiveWrappers.clear();
            }
        }
    }

    public static LifetimeAssert create(Object obj) {
        if (!BuildConfig.ENABLE_ASSERTS) {
            return null;
        }
        return new LifetimeAssert(new WrappedReference(obj, new CreationException(), false), obj);
    }

    public static class LifetimeAssertException extends RuntimeException {
        public LifetimeAssertException(String str, Throwable th) {
            super(str, th);
        }
    }

    public LifetimeAssert(WrappedReference wrappedReference, Object obj) {
        this.mWrapper = wrappedReference;
        this.mTarget = obj;
    }

    public static LifetimeAssert create(Object obj, boolean z) {
        if (!BuildConfig.ENABLE_ASSERTS) {
            return null;
        }
        return new LifetimeAssert(new WrappedReference(obj, new CreationException(), z), obj);
    }

    public static void setSafeToGc(LifetimeAssert lifetimeAssert, boolean z) {
        if (BuildConfig.ENABLE_ASSERTS) {
            synchronized (lifetimeAssert.mTarget) {
                lifetimeAssert.mWrapper.mSafeToGc = z;
            }
        }
    }
}
