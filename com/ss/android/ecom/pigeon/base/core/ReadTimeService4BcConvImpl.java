package com.ss.android.ecom.pigeon.base.core;

import X.InterfaceC1099990ecc;
import X.InterfaceC637040Orz;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ReadTimeService4BcConvImpl implements InterfaceC1099990ecc {
    public final HashMap<String, Long> LIZ = new HashMap<>();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(222));

    @Override // X.InterfaceC1099990ecc
    public final void LIZLLL(long j, String conversationID, String bizConversationId, String otherUid, String pigeonBizType, boolean z) {
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        Intrinsics.checkNotNullParameter(otherUid, "otherUid");
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
    }

    @Override // X.InterfaceC1099990ecc
    public final void start() {
    }

    @Override // X.InterfaceC1099990ecc
    public final void stop() {
        this.LIZ.clear();
    }

    public final List<WeakReference<InterfaceC637040Orz>> LJFF() {
        return (List) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1099990ecc
    public final void LIZIZ(InterfaceC637040Orz observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ArrayList arrayList = new ArrayList();
        synchronized (LJFF()) {
            Iterator<T> it = LJFF().iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() == null) {
                    arrayList.add(weakReference);
                }
            }
            LJFF().removeAll(arrayList);
            Iterator<WeakReference<InterfaceC637040Orz>> it2 = LJFF().iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (!Intrinsics.areEqual(it2.next().get(), observer)) {
                    i++;
                } else if (i >= 0) {
                    return;
                }
            }
            LJFF().add(new WeakReference<>(observer));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        if (r1 < 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        r0 = LJFF().remove(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        return;
     */
    @Override // X.InterfaceC1099990ecc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.InterfaceC637040Orz r6) {
        /*
            r5 = this;
            java.lang.String r0 = "observer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.List r3 = r5.LJFF()
            monitor-enter(r3)
            java.util.List r0 = r5.LJFF()     // Catch: java.lang.Throwable -> L67
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L67
        L17:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L67
            if (r0 == 0) goto L2d
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L67
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1     // Catch: java.lang.Throwable -> L67
            java.lang.Object r0 = r1.get()     // Catch: java.lang.Throwable -> L67
            if (r0 != 0) goto L17
            r4.add(r1)     // Catch: java.lang.Throwable -> L67
            goto L17
        L2d:
            java.util.List r0 = r5.LJFF()     // Catch: java.lang.Throwable -> L67
            r0.removeAll(r4)     // Catch: java.lang.Throwable -> L67
            java.util.List r0 = r5.LJFF()     // Catch: java.lang.Throwable -> L67
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L67
            r1 = 0
        L3d:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L67
            if (r0 == 0) goto L65
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L67
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch: java.lang.Throwable -> L67
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L67
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)     // Catch: java.lang.Throwable -> L67
            if (r0 == 0) goto L54
            goto L57
        L54:
            int r1 = r1 + 1
            goto L3d
        L57:
            if (r1 < 0) goto L65
            java.util.List r0 = r5.LJFF()     // Catch: java.lang.Throwable -> L67
            java.lang.Object r0 = r0.remove(r1)     // Catch: java.lang.Throwable -> L67
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch: java.lang.Throwable -> L67
            monitor-exit(r3)
            return
        L65:
            monitor-exit(r3)
            return
        L67:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.base.core.ReadTimeService4BcConvImpl.LJ(X.0Orz):void");
    }

    @Override // X.InterfaceC1099990ecc
    public final long LIZ(String conversationID, String bizConversationId, String uid, String pigeonBizType, boolean z) {
        Long l;
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        if (TextUtils.isEmpty(bizConversationId) || (l = this.LIZ.get(bizConversationId)) == null) {
            return 0L;
        }
        return l.longValue();
    }

    @Override // X.InterfaceC1099990ecc
    public final boolean LIZJ(long j, String conversationID, String bizConversationId, String pigeonBizType, boolean z) {
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        boolean z2 = false;
        if (TextUtils.isEmpty(bizConversationId)) {
            return false;
        }
        synchronized (this.LIZ) {
            Long l = this.LIZ.get(bizConversationId);
            if (l == null || l.longValue() < j) {
                this.LIZ.put(bizConversationId, Long.valueOf(j));
                z2 = true;
            }
        }
        if (z2 && !z) {
            synchronized (LJFF()) {
                Iterator<T> it = LJFF().iterator();
                while (it.hasNext()) {
                    InterfaceC637040Orz interfaceC637040Orz = (InterfaceC637040Orz) ((WeakReference) it.next()).get();
                    if (interfaceC637040Orz != null) {
                        interfaceC637040Orz.LIZIZ(j, bizConversationId, pigeonBizType);
                    }
                }
            }
        }
        return z2;
    }
}
