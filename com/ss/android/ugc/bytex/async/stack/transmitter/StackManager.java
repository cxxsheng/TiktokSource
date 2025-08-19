package com.ss.android.ugc.bytex.async.stack.transmitter;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import java.util.LinkedList;

/* loaded from: classes21.dex */
public final class StackManager {
    public static final StackManager INSTANCE = new StackManager();

    public final LinkedList<Throwable> getStackList() {
        return getStackList(false);
    }

    private final void clearNormalStack(AsyncContextLegacy asyncContextLegacy) {
        asyncContextLegacy.remove("stack_string");
    }

    private final void clearStack(AsyncContextLegacy asyncContextLegacy) {
        asyncContextLegacy.remove("stack");
    }

    private final LinkedList<Throwable> getPreStackChain(AsyncContextLegacy asyncContextLegacy) {
        return (LinkedList) asyncContextLegacy.getData("stack_chain");
    }

    private final LinkedList<String> getPreStringStackChain(AsyncContextLegacy asyncContextLegacy) {
        Object data = asyncContextLegacy.getData("stack_string_chain");
        if (!(data instanceof LinkedList)) {
            data = null;
        }
        return (LinkedList) data;
    }

    private final Throwable getStack(AsyncContextLegacy asyncContextLegacy) {
        Object data = asyncContextLegacy.getData("stack");
        if (!(data instanceof Throwable)) {
            data = null;
        }
        return (Throwable) data;
    }

    private final String getStringStack(AsyncContextLegacy asyncContextLegacy) {
        Object data = asyncContextLegacy.getData("stack_string");
        if (!(data instanceof String)) {
            data = null;
        }
        return (String) data;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
    
        r2 = r2.getPreContext();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.LinkedList<java.lang.String> getLastPreStringStackChain(com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r2) {
        /*
            r1 = this;
        L0:
            if (r2 != 0) goto L4
            r0 = 0
            return r0
        L4:
            java.util.LinkedList r0 = r1.getPreStringStackChain(r2)
            if (r0 == 0) goto Lb
            return r0
        Lb:
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r0 = r2.getOtherThreadPreContext()
            if (r0 == 0) goto L13
            r2 = r0
            goto L4
        L13:
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r2 = r2.getPreContext()
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.async.stack.transmitter.StackManager.getLastPreStringStackChain(com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy):java.util.LinkedList");
    }

    public final Integer getIndex(AsyncContextLegacy asyncContextLegacy) {
        Object data = asyncContextLegacy.getData("stack_index");
        if (data == null) {
            return null;
        }
        if (!(data instanceof Integer)) {
            data = null;
        }
        return (Integer) data;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
    
        r2 = r2.getPreContext();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.LinkedList<java.lang.Throwable> getLastPreStackChain(com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r2) {
        /*
            r1 = this;
        L0:
            if (r2 != 0) goto L4
            r0 = 0
            return r0
        L4:
            java.util.LinkedList r0 = r1.getPreStackChain(r2)
            if (r0 == 0) goto Lb
            return r0
        Lb:
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r0 = r2.getOtherThreadPreContext()
            if (r0 == 0) goto L13
            r2 = r0
            goto L4
        L13:
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r2 = r2.getPreContext()
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.async.stack.transmitter.StackManager.getLastPreStackChain(com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy):java.util.LinkedList");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
    
        r2 = r2.getPreContext();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getPreIndex(com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r2) {
        /*
            r1 = this;
        L0:
            if (r2 != 0) goto L4
            r0 = 0
            return r0
        L4:
            java.lang.Integer r0 = r1.getIndex(r2)
            if (r0 == 0) goto Lf
            int r0 = r0.intValue()
            return r0
        Lf:
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r0 = r2.getOtherThreadPreContext()
            if (r0 == 0) goto L17
            r2 = r0
            goto L4
        L17:
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r2 = r2.getPreContext()
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.async.stack.transmitter.StackManager.getPreIndex(com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy):int");
    }

    public final AsyncContextLegacy captureStack$transmitter_release(AsyncContextLegacy asyncContextLegacy) {
        AsyncContextLegacy asyncContextLegacy2;
        if (asyncContextLegacy == null || (asyncContextLegacy2 = asyncContextLegacy.copy()) == null) {
            asyncContextLegacy2 = new AsyncContextLegacy();
        }
        if (ConfigCenter.enableThrowableStack) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getPreIndex(asyncContextLegacy2));
            sb.append(':');
            sb.append(System.currentTimeMillis());
            setStack(asyncContextLegacy2, new Throwable(StringBuilderCache.release(sb)));
            return asyncContextLegacy2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("test normal stack: ");
        sb2.append(System.currentTimeMillis());
        setStringStack(asyncContextLegacy2, StringBuilderCache.release(sb2));
        return asyncContextLegacy2;
    }

    public final LinkedList<Throwable> getStackList(boolean z) {
        int iIntValue;
        Integer index;
        AsyncContext context = AsyncContextManager.INSTANCE.getContext();
        LinkedList<Throwable> linkedList = null;
        if (!(context instanceof AsyncContextLegacy)) {
            context = null;
        }
        AsyncContextLegacy asyncContextLegacy = (AsyncContextLegacy) context;
        if (asyncContextLegacy != null) {
            linkedList = getLastPreStackChain(asyncContextLegacy);
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            if (asyncContextLegacy != null && (index = getIndex(asyncContextLegacy)) != null) {
                iIntValue = index.intValue();
            } else {
                iIntValue = 0;
            }
            sb.append(iIntValue);
            sb.append(':');
            sb.append(System.currentTimeMillis());
            Throwable th = new Throwable(StringBuilderCache.release(sb));
            if (linkedList == null) {
                linkedList = new LinkedList<>();
            }
            linkedList.addLast(th);
        }
        return linkedList;
    }

    public final void replyStack$transmitter_release(AsyncContextLegacy asyncContextLegacy) {
        LinkedList<String> linkedList;
        LinkedList<Throwable> linkedList2;
        setIndex(asyncContextLegacy, getPreIndex(asyncContextLegacy) + 1);
        Throwable stack = getStack(asyncContextLegacy);
        clearStack(asyncContextLegacy);
        if (stack != null && ConfigCenter.enableLinkStack) {
            LinkedList<Throwable> lastPreStackChain = getLastPreStackChain(asyncContextLegacy);
            if (lastPreStackChain == null) {
                linkedList2 = new LinkedList<>();
            } else {
                linkedList2 = new LinkedList<>(lastPreStackChain);
            }
            setPreStackChain(asyncContextLegacy, linkedList2);
            int i = ConfigCenter.lastStackSize + 1;
            if (i > 1 && linkedList2.size() >= i) {
                linkedList2.remove(1);
            }
            linkedList2.addLast(stack);
            return;
        }
        if (ConfigCenter.enableThrowableStack || !ConfigCenter.enableLinkStack) {
            return;
        }
        String stringStack = getStringStack(asyncContextLegacy);
        clearNormalStack(asyncContextLegacy);
        if (stringStack == null) {
            return;
        }
        LinkedList<String> lastPreStringStackChain = getLastPreStringStackChain(asyncContextLegacy);
        if (lastPreStringStackChain == null) {
            linkedList = new LinkedList<>();
        } else {
            linkedList = new LinkedList<>(lastPreStringStackChain);
        }
        setPreStringStackChain(asyncContextLegacy, linkedList);
        int i2 = ConfigCenter.lastStackSize + 1;
        if (i2 > 1 && linkedList.size() >= i2) {
            linkedList.remove(1);
        }
        linkedList.addLast(stringStack);
    }

    private final void setPreStackChain(AsyncContextLegacy asyncContextLegacy, LinkedList<Throwable> linkedList) {
        asyncContextLegacy.addData("stack_chain", linkedList);
    }

    private final void setPreStringStackChain(AsyncContextLegacy asyncContextLegacy, LinkedList<String> linkedList) {
        asyncContextLegacy.addData("stack_string_chain", linkedList);
    }

    private final void setStack(AsyncContextLegacy asyncContextLegacy, Throwable th) {
        asyncContextLegacy.addData("stack", th);
    }

    private final void setStringStack(AsyncContextLegacy asyncContextLegacy, String str) {
        asyncContextLegacy.addData("stack_string", str);
    }

    private final void setIndex(AsyncContextLegacy asyncContextLegacy, int i) {
        asyncContextLegacy.addData("stack_index", Integer.valueOf(i));
    }
}
