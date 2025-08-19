package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest;

import X.C08CV;
import X.C14OO;
import X.C20453114tq;
import X.C20453214tr;
import X.C785270UkU;
import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImMessageCardRefreshSetting;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class AbsMessageCardRequestHandler {
    public boolean LIZ;
    public LruCache<String, C20453114tq> LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 173));

    public abstract boolean LIZ(Message message);

    public abstract String LJFF(Message message);

    public abstract C20453214tr LJIIJJI();

    public abstract List<Disposable> LJIIL(List<Message> list);

    public abstract void LJIILIIL(Message message, Object obj);

    public final C20453214tr LIZLLL() {
        return (C20453214tr) this.LIZJ.getValue();
    }

    public final boolean LJIIIZ() {
        return LJ().LIZLLL();
    }

    public final C20453214tr LJ() {
        C20453214tr c20453214trLJIIJJI = LJIIJJI();
        C14OO c14oo = ImMessageCardRefreshSetting.LIZ;
        C20453214tr c20453214tr = (C20453214tr) ((Map) ImMessageCardRefreshSetting.LIZJ.getValue()).get(c20453214trLJIIJJI.LIZ());
        if (c20453214tr != null) {
            return c20453214tr;
        }
        return c20453214trLJIIJJI;
    }

    public final void LJII() {
        if (this.LIZIZ == null) {
            this.LIZIZ = new LruCache<>(LIZLLL().LJI);
        }
    }

    public void LJIIJ() {
        LruCache<String, C20453114tq> lruCache;
        if (LIZLLL().LJ() && (lruCache = this.LIZIZ) != null) {
            lruCache.evictAll();
        }
    }

    public boolean LJIIIIZZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (System.currentTimeMillis() - C08CV.LIZ(message) > LIZLLL().LIZIZ()) {
            return true;
        }
        return false;
    }

    public final List<Message> LIZIZ(List<Message> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        ArrayList arrayList = new ArrayList();
        for (Object obj : messages) {
            Message message = (Message) obj;
            if (LJ().LIZLLL() && LIZ(message)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public final C20453114tq LIZJ(Message message) {
        C20453114tq c20453114tq;
        Intrinsics.checkNotNullParameter(message, "message");
        LJII();
        LruCache<String, C20453114tq> lruCache = this.LIZIZ;
        if (lruCache != null && (c20453114tq = lruCache.get(LJFF(message))) != null && c20453114tq.c && System.currentTimeMillis() - c20453114tq.d < LIZLLL().LIZIZ()) {
            return c20453114tq;
        }
        return null;
    }

    public final void LJIILJJIL(List<C20453114tq> messageWrapperResponse) {
        Intrinsics.checkNotNullParameter(messageWrapperResponse, "messageWrapperResponse");
        for (C20453114tq c20453114tq : messageWrapperResponse) {
            if (!c20453114tq.e && c20453114tq.c) {
                String strLJFF = LJFF(c20453114tq.a);
                c20453114tq.d = System.currentTimeMillis();
                LruCache<String, C20453114tq> lruCache = this.LIZIZ;
                if (lruCache != null) {
                    lruCache.put(strLJFF, c20453114tq);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cacheResponseDataToMem uniqueCardId ");
                sb.append(strLJFF);
                StringBuilderCache.release(sb);
            }
        }
        EventBusWrapper.post(new C785270UkU(messageWrapperResponse));
    }

    public final List<Disposable> LJI(List<Message> list, boolean z) {
        long j;
        C20453114tq c20453114tq;
        List<Message> messages = list;
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (messages.isEmpty()) {
            return null;
        }
        if (!z && !LIZLLL().LIZJ()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Message message : messages) {
                LJII();
                LruCache<String, C20453114tq> lruCache = this.LIZIZ;
                if (lruCache != null && (c20453114tq = lruCache.get(LJFF(message))) != null) {
                    j = c20453114tq.f;
                } else {
                    j = 0;
                }
                if (System.currentTimeMillis() - j >= 2000 && !message.isDeleted() && !message.isRecalled()) {
                    if (LJIIIIZZ(message) || (LIZJ(message) == null && LIZLLL().LJ())) {
                        linkedHashSet.add(message);
                    } else {
                        C20453114tq c20453114tqLIZJ = LIZJ(message);
                        if (c20453114tqLIZJ != null) {
                            c20453114tqLIZJ.e = true;
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(c20453114tqLIZJ);
                            LJIILJJIL(arrayList);
                        }
                    }
                }
            }
            messages = CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet);
            if (messages == null) {
                return null;
            }
        }
        if (messages.isEmpty()) {
            return null;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            linkedHashSet2.add(new C20453114tq(this, (Message) it.next(), null, false, 0L, 62));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet2, 10));
        Iterator it2 = linkedHashSet2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C20453114tq) it2.next()).a);
        }
        List<Message> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        LJII();
        for (Message message2 : CollectionsKt___CollectionsKt.toMutableList((Collection) mutableList)) {
            LruCache<String, C20453114tq> lruCache2 = this.LIZIZ;
            if (lruCache2 != null) {
                lruCache2.put(LJFF(message2), new C20453114tq(this, message2, null, false, System.currentTimeMillis(), 30));
            }
        }
        return LJIIL(mutableList);
    }
}
