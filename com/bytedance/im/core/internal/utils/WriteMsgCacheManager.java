package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Message;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class WriteMsgCacheManager extends MultiInstanceBaseObject {
    public final ConcurrentHashMap<String, CopyOnWriteArraySet<Message>> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WriteMsgCacheManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = new ConcurrentHashMap<>();
    }

    public final synchronized void i3(Message message) {
        if (message != null) {
            String conversationId = message.getConversationId();
            if (conversationId != null) {
                CopyOnWriteArraySet<Message> copyOnWriteArraySet = this.a.get(conversationId);
                if (copyOnWriteArraySet != null) {
                    copyOnWriteArraySet.remove(message);
                }
            }
        }
    }

    public final synchronized void g3(Message message) {
        if (message != null) {
            String conversationId = message.getConversationId();
            if (conversationId != null) {
                CopyOnWriteArraySet<Message> copyOnWriteArraySet = this.a.get(conversationId);
                if (copyOnWriteArraySet == null) {
                    copyOnWriteArraySet = new CopyOnWriteArraySet<>();
                }
                copyOnWriteArraySet.add(message);
                this.a.put(conversationId, copyOnWriteArraySet);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.util.Set] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h3(java.lang.String r7, java.util.List<com.bytedance.im.core.model.Message> r8, int[] r9, boolean r10) {
        /*
            r6 = this;
            r1 = 0
            r5 = 1
            if (r7 == 0) goto La3
            int r0 = r7.length()
            if (r0 == 0) goto La3
            if (r8 == 0) goto La3
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArraySet<com.bytedance.im.core.model.Message>> r0 = r6.a
            java.lang.Object r0 = r0.get(r7)
            java.util.concurrent.CopyOnWriteArraySet r0 = (java.util.concurrent.CopyOnWriteArraySet) r0
            if (r0 == 0) goto L21
            java.util.Set r0 = kotlin.collections.CollectionsKt.toMutableSet(r0)
            if (r0 != 0) goto L26
        L21:
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
        L26:
            r3.element = r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2f
            return r1
        L2f:
            if (r9 == 0) goto L5f
            T r0 = r3.element
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r0.iterator()
        L3e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L59
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            int r0 = r0.getMsgType()
            boolean r0 = kotlin.collections.ArraysKt.contains(r9, r0)
            if (r0 == 0) goto L3e
            r4.add(r1)
            goto L3e
        L59:
            java.util.Set r0 = kotlin.collections.CollectionsKt.toMutableSet(r4)
            r3.element = r0
        L5f:
            T r2 = r3.element
            java.util.Set r2 = (java.util.Set) r2
            java.util.Iterator r1 = r8.iterator()
        L67:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L75
            java.lang.Object r0 = r1.next()
            r2.remove(r0)
            goto L67
        L75:
            T r0 = r3.element
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L8f
            T r0 = r3.element
            java.util.Collection r0 = (java.util.Collection) r0
            r8.addAll(r0)
            if (r10 == 0) goto L8f
            com.bytedance.im.core.internal.utils.WriteMsgCacheManager$sort$1<T> r0 = new java.util.Comparator() { // from class: com.bytedance.im.core.internal.utils.WriteMsgCacheManager$sort$1
                static {
                    /*
                        com.bytedance.im.core.internal.utils.WriteMsgCacheManager$sort$1 r0 = new com.bytedance.im.core.internal.utils.WriteMsgCacheManager$sort$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.bytedance.im.core.internal.utils.WriteMsgCacheManager$sort$1<T>) com.bytedance.im.core.internal.utils.WriteMsgCacheManager$sort$1.a com.bytedance.im.core.internal.utils.WriteMsgCacheManager$sort$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.utils.WriteMsgCacheManager$sort$1.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.utils.WriteMsgCacheManager$sort$1.<init>():void");
                }

                @Override // java.util.Comparator
                public final int compare(java.lang.Object r6, java.lang.Object r7) {
                    /*
                        r5 = this;
                        com.bytedance.im.core.model.Message r6 = (com.bytedance.im.core.model.Message) r6
                        com.bytedance.im.core.model.Message r7 = (com.bytedance.im.core.model.Message) r7
                        java.lang.String r0 = "o1"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        java.lang.String r0 = "o2"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        long r3 = r7.getOrderIndex()
                        long r1 = r6.getOrderIndex()
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 <= 0) goto L1c
                        r0 = 1
                        return r0
                    L1c:
                        long r3 = r7.getOrderIndex()
                        long r1 = r6.getOrderIndex()
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 >= 0) goto L2a
                        r0 = -1
                        return r0
                    L2a:
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.utils.WriteMsgCacheManager$sort$1.compare(java.lang.Object, java.lang.Object):int");
                }
            }
            kotlin.collections.CollectionsKt.sortWith(r8, r0)
        L8f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "insertCacheMsgToList conversationId: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.logi(r0)
            return r5
        La3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.utils.WriteMsgCacheManager.h3(java.lang.String, java.util.List, int[], boolean):boolean");
    }
}
