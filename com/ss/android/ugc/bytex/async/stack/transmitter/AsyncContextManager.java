package com.ss.android.ugc.bytex.async.stack.transmitter;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AsyncContextManager {
    public static final AsyncContextManager INSTANCE = new AsyncContextManager();
    public static final ThreadLocal<AsyncContextLegacy> legacyContextHolder = new ThreadLocal<>();
    public static final ThreadLocal<AsyncContext> nodeContextHolder = new ThreadLocal<>();
    public static AtomicInteger msgObjNullCount = new AtomicInteger(0);
    public static AtomicInteger msgObjNonNullCount = new AtomicInteger(0);

    public static final class StrategyPair {
        public AsyncContext node;
        public int tail;

        public final AsyncContext getNode() {
            return this.node;
        }

        public final int getTail() {
            return this.tail;
        }

        public final void setNode(AsyncContext asyncContext) {
            this.node = asyncContext;
        }

        public final void setTail(int i) {
            this.tail = i;
        }

        public StrategyPair(AsyncContext asyncContext, int i) {
            this.node = asyncContext;
            this.tail = i;
        }
    }

    public final AtomicInteger getMsgObjNonNullCount() {
        return msgObjNonNullCount;
    }

    public final AtomicInteger getMsgObjNullCount() {
        return msgObjNullCount;
    }

    public final AsyncContext getContext() {
        return legacyContextHolder.get();
    }

    public final AsyncContext getNodeContext() {
        return nodeContextHolder.get();
    }

    @JvmStatic
    public static final AsyncContext captureLegacy() {
        if (!ConfigCenter.enableTestMode) {
            return null;
        }
        AsyncContextLegacy asyncContextLegacy = legacyContextHolder.get();
        if (ConfigCenter.enableStack) {
            return StackManager.INSTANCE.captureStack$transmitter_release(asyncContextLegacy);
        }
        return asyncContextLegacy;
    }

    @JvmStatic
    public static final void restoreLegacy() {
        AsyncContextLegacy preContext;
        if (!ConfigCenter.enableTestMode) {
            return;
        }
        ThreadLocal<AsyncContextLegacy> threadLocal = legacyContextHolder;
        AsyncContextLegacy asyncContextLegacy = threadLocal.get();
        if (asyncContextLegacy != null) {
            preContext = asyncContextLegacy.getPreContext();
        } else {
            preContext = null;
        }
        threadLocal.set(preContext);
    }

    public final boolean isMainThread() {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        return Intrinsics.areEqual(threadCurrentThread, ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void restore() {
        ThreadLocal<AsyncContextLegacy> threadLocal;
        AsyncContextLegacy asyncContextLegacy;
        if (!ConfigCenter.enable) {
            return;
        }
        AsyncContext thisThreadPreNode = null;
        if (!ConfigCenter.enableNodeMode) {
            ThreadLocal<AsyncContextLegacy> threadLocal2 = legacyContextHolder;
            AsyncContextLegacy asyncContextLegacy2 = (AsyncContextLegacy) threadLocal2.get();
            if (asyncContextLegacy2 != null) {
                thisThreadPreNode = asyncContextLegacy2.getPreContext();
            }
            threadLocal2.set(thisThreadPreNode);
            return;
        }
        ThreadLocal<AsyncContext> threadLocal3 = nodeContextHolder;
        AsyncContext asyncContext = threadLocal3.get();
        if (asyncContext != null) {
            thisThreadPreNode = asyncContext.getThisThreadPreNode();
        }
        threadLocal3.set(thisThreadPreNode);
        if (asyncContext != null || !ConfigCenter.enableFixAB || (asyncContextLegacy = (threadLocal = legacyContextHolder).get()) == null) {
            return;
        }
        threadLocal.set(asyncContextLegacy.getPreContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext capture() {
        /*
            boolean r0 = com.ss.android.ugc.bytex.async.stack.ConfigCenter.enable
            r3 = 0
            if (r0 != 0) goto L6
            return r3
        L6:
            boolean r0 = com.ss.android.ugc.bytex.async.stack.ConfigCenter.enableNodeMode
            if (r0 != 0) goto L1d
            java.lang.ThreadLocal<com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy> r0 = com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager.legacyContextHolder
            java.lang.Object r1 = r0.get()
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r1 = (com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy) r1
            boolean r0 = com.ss.android.ugc.bytex.async.stack.ConfigCenter.enableStack
            if (r0 == 0) goto L1c
            com.ss.android.ugc.bytex.async.stack.transmitter.StackManager r0 = com.ss.android.ugc.bytex.async.stack.transmitter.StackManager.INSTANCE
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r1 = r0.captureStack$transmitter_release(r1)
        L1c:
            return r1
        L1d:
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager r0 = com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager.INSTANCE
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext r5 = r0.getNodeContext()
            boolean r0 = com.ss.android.ugc.bytex.async.stack.ConfigCenter.enableFixAB
            if (r0 == 0) goto L9d
            java.lang.ThreadLocal<com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy> r0 = com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager.legacyContextHolder
            java.lang.Object r2 = r0.get()
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r2 = (com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy) r2
            if (r2 == 0) goto L41
            if (r5 == 0) goto L9b
            r1 = r5
        L34:
            boolean r0 = r1 instanceof com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy
            if (r0 != 0) goto L41
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext r0 = r1.getThisThreadPreNode()
            if (r0 != 0) goto L97
            r1.setThisThreadPreNode(r2)
        L41:
            boolean r0 = com.ss.android.ugc.bytex.async.stack.ConfigCenter.enableStack
            if (r0 == 0) goto L9f
            java.lang.String r0 = "stack"
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext r1 = com.ss.android.ugc.bytex.async.stack.transmitter.TransmitDataHolder.getNearbyNode(r0)
            boolean r0 = r1 instanceof com.ss.android.ugc.bytex.async.stack.transmitter2.StackNode
            if (r0 == 0) goto L50
            r3 = r1
        L50:
            com.ss.android.ugc.bytex.async.stack.transmitter2.StackNode r3 = (com.ss.android.ugc.bytex.async.stack.transmitter2.StackNode) r3
            if (r3 != 0) goto L8e
            if (r2 == 0) goto L93
            com.ss.android.ugc.bytex.async.stack.transmitter.StackManager r0 = com.ss.android.ugc.bytex.async.stack.transmitter.StackManager.INSTANCE
            int r4 = r0.getPreIndex(r2)
        L5c:
            java.lang.Throwable r3 = new java.lang.Throwable
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r4)
            r0 = 58
            r2.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.<init>(r0)
            com.ss.android.ugc.bytex.async.stack.transmitter2.StackNode r1 = new com.ss.android.ugc.bytex.async.stack.transmitter2.StackNode
            r1.<init>(r4, r3)
            r1.setThisThreadPreNode(r5)
            if (r5 == 0) goto L8c
            int r0 = r5.getSize()
        L86:
            int r0 = r0 + 1
            r1.setSize(r0)
            return r1
        L8c:
            r0 = 0
            goto L86
        L8e:
            int r0 = r3.getDepth()
            goto L94
        L93:
            r0 = -1
        L94:
            int r4 = r0 + 1
            goto L5c
        L97:
            r1 = r0
            if (r1 == 0) goto L41
            goto L34
        L9b:
            r5 = r2
            goto L41
        L9d:
            r2 = r3
            goto L41
        L9f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager.capture():com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext");
    }

    public final void setMsgObjNonNullCount(AtomicInteger atomicInteger) {
        msgObjNonNullCount = atomicInteger;
    }

    public final void setMsgObjNullCount(AtomicInteger atomicInteger) {
        msgObjNullCount = atomicInteger;
    }

    @JvmStatic
    public static final boolean addContext(AsyncContextLegacy asyncContextLegacy) {
        ThreadLocal<AsyncContextLegacy> threadLocal;
        AsyncContextLegacy asyncContextLegacy2;
        if (!ConfigCenter.enable || (asyncContextLegacy2 = (threadLocal = legacyContextHolder).get()) == asyncContextLegacy) {
            return false;
        }
        asyncContextLegacy.setPreContext(asyncContextLegacy2);
        threadLocal.set(asyncContextLegacy);
        return true;
    }

    @JvmStatic
    public static final boolean addNodeContext(AsyncContext asyncContext) {
        AsyncContext nodeContext;
        int size = 0;
        if (!ConfigCenter.enable || (nodeContext = INSTANCE.getNodeContext()) == asyncContext) {
            return false;
        }
        asyncContext.setThisThreadPreNode(nodeContext);
        if (nodeContext != null) {
            size = nodeContext.getSize();
        }
        asyncContext.setSize(size + 1);
        nodeContextHolder.set(asyncContext);
        return true;
    }

    @JvmStatic
    public static final boolean replayLegacy(AsyncContext asyncContext) {
        if (!ConfigCenter.enableTestMode || asyncContext == null || !(asyncContext instanceof AsyncContextLegacy)) {
            return false;
        }
        AsyncContextLegacy asyncContextLegacy = (AsyncContextLegacy) asyncContext;
        AsyncContextLegacy asyncContextLegacyCopy = asyncContextLegacy.copy();
        StackManager.INSTANCE.replyStack$transmitter_release(asyncContextLegacyCopy);
        AsyncContextLegacy otherThreadPreContext = asyncContextLegacy.getOtherThreadPreContext();
        if (otherThreadPreContext == null) {
            otherThreadPreContext = asyncContextLegacy.getPreContext();
        }
        asyncContextLegacyCopy.setOtherThreadPreContext(otherThreadPreContext);
        return addContext(asyncContextLegacyCopy);
    }

    @JvmStatic
    public static final boolean replay(AsyncContext asyncContext) {
        if (!ConfigCenter.enable) {
            return false;
        }
        if (!ConfigCenter.enableNodeMode) {
            if (asyncContext == null || !(asyncContext instanceof AsyncContextLegacy)) {
                return false;
            }
            AsyncContextLegacy asyncContextLegacy = (AsyncContextLegacy) asyncContext;
            AsyncContextLegacy asyncContextLegacyCopy = asyncContextLegacy.copy();
            StackManager.INSTANCE.replyStack$transmitter_release(asyncContextLegacyCopy);
            AsyncContextLegacy otherThreadPreContext = asyncContextLegacy.getOtherThreadPreContext();
            if (otherThreadPreContext == null) {
                otherThreadPreContext = asyncContextLegacy.getPreContext();
            }
            asyncContextLegacyCopy.setOtherThreadPreContext(otherThreadPreContext);
            return addContext(asyncContextLegacyCopy);
        }
        if (asyncContext == null) {
            return false;
        }
        AsyncContext asyncContextCopy = asyncContext.copy();
        if (asyncContextCopy instanceof AsyncContextLegacy) {
            StackManager.INSTANCE.replyStack$transmitter_release((AsyncContextLegacy) asyncContextCopy);
        }
        AsyncContext otherThreadPreNode = asyncContext.getOtherThreadPreNode();
        if (otherThreadPreNode == null) {
            otherThreadPreNode = asyncContext.getThisThreadPreNode();
        }
        asyncContextCopy.setOtherThreadPreNode(otherThreadPreNode);
        addNodeContext(asyncContextCopy);
        return true;
    }

    @Deprecated(message = "V3 之后不支持压缩")
    public final AsyncContext compressLink(AsyncContext asyncContext) {
        AsyncContext asyncContextCopy;
        if (!ConfigCenter.enableCompress) {
            return asyncContext;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        AsyncContext asyncContext2 = null;
        AsyncContext asyncContext3 = null;
        while (asyncContext != null) {
            int iCompressTailCount = asyncContext.compressTailCount();
            String key = asyncContext.getKey();
            Object strategyPair = linkedHashMap.get(key);
            if (strategyPair == null) {
                strategyPair = new StrategyPair(null, iCompressTailCount);
                linkedHashMap.put(key, strategyPair);
            }
            StrategyPair strategyPair2 = (StrategyPair) strategyPair;
            if (strategyPair2.getTail() != 0) {
                AsyncContext asyncContextCopy2 = asyncContext.copy();
                if (asyncContext2 == null) {
                    asyncContext2 = asyncContextCopy2;
                } else if (asyncContext3 != null) {
                    asyncContext3.setThisThreadPreNode(asyncContextCopy2);
                }
                i++;
                strategyPair2.setTail(strategyPair2.getTail() - 1);
                asyncContext3 = asyncContextCopy2;
            } else {
                strategyPair2.setNode(asyncContext);
            }
            asyncContext = asyncContext.getThisThreadPreNode();
        }
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            AsyncContext node = ((StrategyPair) it.next()).getNode();
            if (node != null && (asyncContextCopy = node.copy()) != null) {
                if (asyncContext3 != null) {
                    asyncContext3.setThisThreadPreNode(asyncContextCopy);
                }
                i++;
                asyncContext3 = asyncContextCopy;
            }
        }
        if (asyncContext2 != null) {
            asyncContext2.setSize(i);
        }
        return asyncContext2;
    }
}
