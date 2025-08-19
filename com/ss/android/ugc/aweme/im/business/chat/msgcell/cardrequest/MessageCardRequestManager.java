package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest;

import X.C08CV;
import X.C14OO;
import X.C1728710uyg;
import X.C1736770vBg;
import X.C1748690vUu;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20452814tn;
import X.C20453114tq;
import X.C20453214tr;
import X.C785270UkU;
import X.RunnableC20452914to;
import X.RunnableC20453014tp;
import android.util.LruCache;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.abtest.ImMessageCardRefreshSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes37.dex */
public final class MessageCardRequestManager implements ByteXGenericLifecycleObserver {
    public static final int o;
    public static final int p;
    public final SessionInfo a;
    public boolean b;
    public final C20452814tn c;
    public final RunnableC20452914to d;
    public ScheduledFuture<?> e;
    public ScheduledFuture<?> f;
    public final RunnableC20453014tp g;
    public final CopyOnWriteArraySet<AbsMessageCardRequestHandler> h;
    public boolean i;
    public final Lazy j;
    public AdapterController<Message> k;
    public C1728710uyg l;

    /* renamed from: m, reason: collision with root package name */
    public LifecycleOwner f10484m;
    public WeakReference<ChatLinearLayoutManager> n;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        this.b = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        LJIIIZ();
    }

    public final void LJIIIZ() {
        ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.14Sd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<Message> listLIZJ;
                try {
                    MessageCardRequestManager messageCardRequestManager = this.a;
                    if (messageCardRequestManager.b && (listLIZJ = messageCardRequestManager.LIZJ(MessageCardRequestManager.o)) != null && !listLIZJ.isEmpty()) {
                        this.a.LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZJ));
                        this.a.i = false;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.car3.MessageCardRequestManager$triggerCollectMessages$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    this.a.getClass();
                    MessageCardRequestManager.LIZIZ("triggerCollectMessages");
                    IMLog.i(String.valueOf(e));
                }
            }
        }, 300L, TimeUnit.MILLISECONDS);
    }

    static {
        int iIntValue;
        int iIntValue2;
        Lazy lazy = ImMessageCardRefreshSetting.LIZIZ;
        Integer numLIZ = ((C14OO) lazy.getValue()).LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 5;
        }
        o = iIntValue;
        Integer numLIZIZ = ((C14OO) lazy.getValue()).LIZIZ();
        if (numLIZIZ != null) {
            iIntValue2 = numLIZIZ.intValue();
        } else {
            iIntValue2 = 10;
        }
        p = iIntValue2;
    }

    public final boolean LJFF() {
        Iterator<AbsMessageCardRequestHandler> it = this.h.iterator();
        while (it.hasNext()) {
            C20453214tr c20453214trLJ = it.next().LJ();
            Integer numLIZ = c20453214trLJ.LIZ();
            if (numLIZ != null && numLIZ.intValue() == 58 && c20453214trLJ.LIZLLL()) {
                return true;
            }
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        this.b = true;
        Iterator<AbsMessageCardRequestHandler> it = this.h.iterator();
        while (it.hasNext()) {
            AbsMessageCardRequestHandler next = it.next();
            if (next.LIZ) {
                LruCache<String, C20453114tq> lruCache = next.LIZIZ;
                if (lruCache != null) {
                    lruCache.evictAll();
                }
                next.LIZ = false;
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lifecycle lifecycle;
        Iterator<AbsMessageCardRequestHandler> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().LJIIJ();
        }
        this.i = false;
        LifecycleOwner lifecycleOwner = this.f10484m;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        C1728710uyg c1728710uyg = this.l;
        if (c1728710uyg != null) {
            AdapterController<Message> adapterController = this.k;
            if (adapterController != null) {
                adapterController.LJFF(c1728710uyg);
            }
            this.l = null;
        }
        this.k = null;
        this.f10484m = null;
        this.n = null;
        ((CompositeDisposable) this.j.getValue()).clear();
        ScheduledFuture<?> scheduledFuture = this.e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledFuture<?> scheduledFuture2 = this.f;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
        }
        C20452814tn c20452814tn = this.c;
        c20452814tn.LIZ.clear();
        c20452814tn.LIZIZ = 0L;
    }

    public final void LJIIIIZZ() {
        List<Message> listLIZJ = LIZJ(0);
        if (listLIZJ != null && !listLIZJ.isEmpty()) {
            Iterator<AbsMessageCardRequestHandler> it = this.h.iterator();
            int iMin = UserPublishActiveness.INVALID_VALUE;
            while (it.hasNext()) {
                AbsMessageCardRequestHandler next = it.next();
                List<Message> listLIZIZ = next.LIZIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZJ));
                if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                    C20453214tr c20453214trLJ = next.LJ();
                    if (c20453214trLJ.LJFF()) {
                        iMin = Math.min(c20453214trLJ.LIZIZ(), UserPublishActiveness.INVALID_VALUE);
                    }
                }
            }
            if (iMin >= 5000 && iMin <= 3600000) {
                Set<Message> set = this.c.LIZ;
                set.clear();
                set.addAll(listLIZJ);
                this.c.LIZIZ = Long.valueOf(System.currentTimeMillis());
                ScheduledFuture<?> scheduledFuture = this.e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                this.e = ThreadPoolHelper.getScheduledExecutor().schedule(this.g, iMin + Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, TimeUnit.MILLISECONDS);
            }
        }
    }

    public static void LIZIZ(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("message_refresh_ERROR", str);
        C1866710yZG.LJFF("message_refresh", c1849320y7D.builder());
    }

    public final void LJII(final Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ThreadPoolHelper.getScheduledExecutor().execute(new Runnable() { // from class: X.14dh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MessageCardRequestManager messageCardRequestManager = this.a;
                ArrayList arrayList = new ArrayList();
                arrayList.add(message);
                messageCardRequestManager.LIZLLL(arrayList, true);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.14to] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.14tp] */
    public MessageCardRequestManager(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.a = sessionInfo;
        this.c = new C20452814tn(null);
        this.d = new Runnable() { // from class: X.14to
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MessageCardRequestManager messageCardRequestManager = this.a;
                messageCardRequestManager.LIZLLL(CollectionsKt___CollectionsKt.toMutableList((Collection) messageCardRequestManager.c.LIZ), false);
            }
        };
        this.g = new Runnable() { // from class: X.14tp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MessageCardRequestManager messageCardRequestManager = this.a;
                messageCardRequestManager.LIZLLL(CollectionsKt___CollectionsKt.toMutableList((Collection) messageCardRequestManager.c.LIZ), false);
            }
        };
        this.h = new CopyOnWriteArraySet<>();
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(354));
    }

    public final void LIZ(List<Message> messages) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (messages.isEmpty()) {
            return;
        }
        ScheduledFuture<?> scheduledFuture = this.e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = this.c.LIZIZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (jCurrentTimeMillis - jLongValue < 1000) {
            this.c.LIZ.addAll(messages);
            ScheduledFuture<?> scheduledFuture2 = this.f;
            if (scheduledFuture2 != null) {
                scheduledFuture2.cancel(true);
            }
            this.f = ThreadPoolHelper.getScheduledExecutor().schedule(this.d, 300L, TimeUnit.MILLISECONDS);
            return;
        }
        Set<Message> set = this.c.LIZ;
        set.clear();
        set.addAll(messages);
        this.c.LIZIZ = Long.valueOf(System.currentTimeMillis());
        this.f = ThreadPoolHelper.getScheduledExecutor().schedule(this.d, 300L, TimeUnit.MILLISECONDS);
    }

    public final boolean LJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        CopyOnWriteArraySet<AbsMessageCardRequestHandler> copyOnWriteArraySet = this.h;
        ArrayList arrayList = new ArrayList();
        Iterator<AbsMessageCardRequestHandler> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            AbsMessageCardRequestHandler next = it.next();
            if (next.LIZ(message)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((AbsMessageCardRequestHandler) it2.next()).LJ().LIZ());
        }
        return arrayList2.contains(Integer.valueOf(message.getMsgType()));
    }

    public final void LJI(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        CopyOnWriteArraySet<AbsMessageCardRequestHandler> copyOnWriteArraySet = this.h;
        ArrayList arrayList = new ArrayList();
        Iterator<AbsMessageCardRequestHandler> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            AbsMessageCardRequestHandler next = it.next();
            AbsMessageCardRequestHandler absMessageCardRequestHandler = next;
            if (absMessageCardRequestHandler.LIZ(message) && absMessageCardRequestHandler.LJ().LIZLLL()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((AbsMessageCardRequestHandler) it2.next()).LIZ = true;
            arrayList2.add(Unit.INSTANCE);
        }
    }

    public final List<Message> LIZJ(int i) {
        List<Message> listLJIILLIIL;
        boolean z;
        ChatLinearLayoutManager chatLinearLayoutManager;
        int iMax;
        int iMax2;
        try {
            AdapterController<Message> adapterController = this.k;
            if (adapterController != null) {
                listLJIILLIIL = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY);
            } else {
                listLJIILLIIL = null;
            }
            if (listLJIILLIIL == null || listLJIILLIIL.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return null;
            }
            WeakReference<ChatLinearLayoutManager> weakReference = this.n;
            if (weakReference != null) {
                chatLinearLayoutManager = weakReference.get();
            } else {
                chatLinearLayoutManager = null;
            }
            if (!(chatLinearLayoutManager instanceof LinearLayoutManager)) {
                chatLinearLayoutManager = null;
            }
            if (chatLinearLayoutManager == null) {
                return null;
            }
            int iFindFirstVisibleItemPosition = chatLinearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = chatLinearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition >= 0) {
                iMax = Math.max((listLJIILLIIL.size() - 1) - (iFindLastVisibleItemPosition + i), 0);
            } else {
                iMax = 0;
            }
            if (iFindLastVisibleItemPosition >= 0) {
                iMax2 = Math.max(Math.min((listLJIILLIIL.size() - 1) - (iFindFirstVisibleItemPosition - i), listLJIILLIIL.size()), 0);
            } else {
                iMax2 = Math.min(i + 8, listLJIILLIIL.size());
            }
            List<Message> listSubList = listLJIILLIIL.subList(iMax, iMax2);
            if (listSubList.isEmpty()) {
                if (C1748690vUu.LIZIZ(listLJIILLIIL)) {
                    return listLJIILLIIL;
                }
            }
            return listSubList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.car3.mes21", "ginscrmeli", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ("getInScreenMessageList");
            IMLog.i("getInScreenMessageList error," + e);
            return null;
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onUpdateMessagesInChatRoom(C785270UkU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<C20453114tq> list = event.LIZ;
        System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            List<Message> listLIZJ = LIZJ(p);
            for (C20453114tq c20453114tq : list) {
                if (c20453114tq.c && this.a.isSameConversation(c20453114tq.a.getConversationId())) {
                    Iterator<AbsMessageCardRequestHandler> it = this.h.iterator();
                    while (it.hasNext()) {
                        AbsMessageCardRequestHandler next = it.next();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c20453114tq.a);
                        List<Message> listLIZIZ = next.LIZIZ(arrayList);
                        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                            Message message = c20453114tq.a;
                            Object obj = c20453114tq.b;
                            long j = c20453114tq.d;
                            Intrinsics.checkNotNull(next);
                            LJIIJ(message, obj, j, next);
                            if (listLIZJ != null && !listLIZJ.isEmpty()) {
                                for (Message message2 : next.LIZIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZJ))) {
                                    if (message2.getMsgId() != c20453114tq.a.getMsgId() && Intrinsics.areEqual(next.LJFF(c20453114tq.a), next.LJFF(message2))) {
                                        LJIIJ(message2, c20453114tq.b, c20453114tq.d, next);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void LIZLLL(List<Message> messages, boolean z) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        try {
            Iterator<AbsMessageCardRequestHandler> it = this.h.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                AbsMessageCardRequestHandler next = it.next();
                List<Message> listLIZIZ = next.LIZIZ(messages);
                if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                    List<Disposable> listLJI = next.LJI(listLIZIZ, z);
                    if (listLJI != null) {
                        Iterator<T> it2 = listLJI.iterator();
                        while (it2.hasNext()) {
                            ((CompositeDisposable) this.j.getValue()).add((Disposable) it2.next());
                        }
                    }
                    z2 = true;
                }
            }
            if (z2) {
                LJIIIIZZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.car3.mes21", "hmecarre", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ("handleMessageCardRequest");
            IMLog.i("handleMessageCardRequest " + e);
        }
    }

    public static void LJIIJ(Message message, Object obj, long j, AbsMessageCardRequestHandler absMessageCardRequestHandler) {
        if (j - C08CV.LIZ(message) > 0) {
            Intrinsics.checkNotNullParameter(message, "message");
            Map<String, String> localExt = message.getLocalExt();
            if (localExt == null) {
                localExt = new LinkedHashMap<>();
            }
            localExt.put("msg_card_last_request_suc_tim", String.valueOf(j));
            message.setLocalExt(localExt);
            UpdateMessageParam.LJIIIIZZ.getClass();
            C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
            absMessageCardRequestHandler.LJIILIIL(message, obj);
        }
    }
}
