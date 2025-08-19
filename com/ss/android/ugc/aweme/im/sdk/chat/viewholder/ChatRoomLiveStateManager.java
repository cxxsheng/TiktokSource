package com.ss.android.ugc.aweme.im.sdk.chat.viewholder;

import X.C0ZTU;
import X.C14U3;
import X.C1710570uVQ;
import X.C174000et;
import X.C20309514Sc;
import X.C20453414tt;
import X.C20453514tu;
import X.C580930Mjg;
import X.CountDownTimerC20454314u2;
import X.InterfaceC1745940vQT;
import X.InterfaceC20453814tx;
import Y.ASListenerS29S0100000_41;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStreamCoverCellViewUI;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.IMLivePlayManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes37.dex */
public final class ChatRoomLiveStateManager implements InterfaceC1745940vQT, ByteXGenericLifecycleObserver {
    public final RecyclerView a;
    public final String b;
    public int c;
    public int d;
    public boolean e;
    public InterfaceC20453814tx f;
    public Boolean g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10667m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10668t;
    public final List<C20309514Sc> u;
    public final HashMap<String, Long> v;
    public final Lazy w;
    public final Lazy x;
    public final IMLivePlayManager y;
    public String z;

    @Override // X.InterfaceC1745940vQT
    public final void LJ() {
        this.f10667m = true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC1745940vQT
    public final void LIZLLL() {
        C580930Mjg.LIZIZ(new Runnable() { // from class: X.14tz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                this.a.LJIILJJIL(true);
            }
        });
    }

    public final HashMap<String, Boolean> LJII() {
        return (HashMap) this.i.getValue();
    }

    public final Queue<Integer> LJIIIIZZ() {
        return (Queue) this.n.getValue();
    }

    public final HashMap<String, Boolean> LJIIIZ() {
        return (HashMap) this.h.getValue();
    }

    public final HashMap<String, Room> LJIIJ() {
        return (HashMap) this.p.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        IMLivePlayManager iMLivePlayManager = this.y;
        if (iMLivePlayManager != null) {
            IMLog iMLog = IMLog.LIZ;
            if (((ArrayList) iMLivePlayManager.g).size() > 0) {
                iMLivePlayManager.LIZLLL();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        String roomOwnerId;
        IMLivePlayManager iMLivePlayManager = this.y;
        if (iMLivePlayManager != null) {
            IMLog iMLog = IMLog.LIZ;
            if (((ArrayList) iMLivePlayManager.g).size() > 0) {
                InterfaceC20453814tx interfaceC20453814txLIZIZ = iMLivePlayManager.LIZIZ();
                if (interfaceC20453814txLIZIZ != null) {
                    iMLivePlayManager.LIZJ(interfaceC20453814txLIZIZ);
                }
                InterfaceC20453814tx interfaceC20453814tx = iMLivePlayManager.f;
                if ((interfaceC20453814tx instanceof BulletViewHolder) || (interfaceC20453814tx instanceof BulletCardCellUI)) {
                    Iterator it = ((ArrayList) iMLivePlayManager.g).iterator();
                    while (it.hasNext()) {
                        InterfaceC20453814tx interfaceC20453814tx2 = (InterfaceC20453814tx) it.next();
                        String roomOwnerId2 = interfaceC20453814tx2.getRoomOwnerId();
                        InterfaceC20453814tx interfaceC20453814tx3 = iMLivePlayManager.f;
                        if (interfaceC20453814tx3 != null) {
                            roomOwnerId = interfaceC20453814tx3.getRoomOwnerId();
                        } else {
                            roomOwnerId = null;
                        }
                        if (!StringsKt__StringsJVMKt.equals$default(roomOwnerId2, roomOwnerId, false, 2, null)) {
                            interfaceC20453814tx2.stop();
                        }
                    }
                }
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        LJIIIIZZ().clear();
        ((List) this.w.getValue()).clear();
        LJIIJ().clear();
        ((CompositeDisposable) this.o.getValue()).clear();
        Iterator it = ((ConcurrentHashMap) this.f10668t.getValue()).entrySet().iterator();
        while (it.hasNext()) {
            ((CountDownTimer) ((Map.Entry) it.next()).getValue()).cancel();
        }
        ((ConcurrentHashMap) this.f10668t.getValue()).clear();
        Iterator it2 = ((ArrayList) this.u).iterator();
        while (it2.hasNext()) {
            C20453414tt c20453414tt = ((C20309514Sc) it2.next()).LIZIZ;
            synchronized (c20453414tt) {
                QmiHandler.removeCallbacksAndMessages2(c20453414tt.LIZJ, null);
                CountDownTimerC20454314u2 countDownTimerC20454314u2 = c20453414tt.LIZIZ;
                if (countDownTimerC20454314u2 != null) {
                    countDownTimerC20454314u2.cancel();
                }
            }
        }
        ((ArrayList) this.u).clear();
        ((HashMap) this.s.getValue()).clear();
        LJII().clear();
        ((HashMap) this.j.getValue()).clear();
        LJIIIZ().clear();
        IMLivePlayManager iMLivePlayManager = this.y;
        if (iMLivePlayManager != null) {
            IMLog iMLog = IMLog.LIZ;
            HashMap<String, Room> map = iMLivePlayManager.e;
            if (map != null) {
                map.clear();
            }
            ((CompositeDisposable) iMLivePlayManager.d.getValue()).clear();
            iMLivePlayManager.h = false;
            iMLivePlayManager.c = false;
            iMLivePlayManager.i = null;
            RecyclerView recyclerView = iMLivePlayManager.a;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_removeCallbacks(recyclerView, iMLivePlayManager.j);
            }
            InterfaceC20453814tx interfaceC20453814tx = iMLivePlayManager.f;
            if (interfaceC20453814tx != null) {
                interfaceC20453814tx.destroy();
            }
            iMLivePlayManager.f = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager.LJIILIIL():void");
    }

    @Override // X.InterfaceC1745940vQT
    public final void LIZIZ(InterfaceC20453814tx vh) {
        List<InterfaceC20453814tx> list;
        Intrinsics.checkNotNullParameter(vh, "vh");
        IMLivePlayManager iMLivePlayManager = this.y;
        if (iMLivePlayManager != null && (list = iMLivePlayManager.g) != null) {
            ((ArrayList) list).remove(vh);
        }
    }

    @Override // X.InterfaceC1745940vQT
    public final void LIZJ(InterfaceC20453814tx vh) {
        List<InterfaceC20453814tx> list;
        Intrinsics.checkNotNullParameter(vh, "vh");
        IMLivePlayManager iMLivePlayManager = this.y;
        if (iMLivePlayManager != null && (list = iMLivePlayManager.g) != null) {
            ((ArrayList) list).add(vh);
        }
    }

    public final void LJI(String str) {
        CountDownTimer countDownTimer;
        if (str != null && (countDownTimer = (CountDownTimer) ((ConcurrentHashMap) this.f10668t.getValue()).get(str)) != null) {
            countDownTimer.cancel();
        }
    }

    public final void LJIILLIIL(String str) {
        for (C14U3 c14u3 : (List) this.w.getValue()) {
            if (TextUtils.equals(str, c14u3.getRoomOwnerId())) {
                c14u3.updateState();
            }
        }
    }

    @Subscribe
    public final void onLiveKickOutEvent(C0ZTU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ > 0 && LJIIJ().containsKey(String.valueOf(event.LIZ))) {
            ((Set) this.k.getValue()).add(String.valueOf(event.LIZ));
        }
    }

    @Override // X.InterfaceC1745940vQT
    public final void LIZ(boolean z) {
        final IMLivePlayManager iMLivePlayManager = this.y;
        if (iMLivePlayManager != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on keyboard active change ");
            sb.append(z);
            IMLog.LIZ(StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(iMLivePlayManager.i, Boolean.valueOf(z))) {
                iMLivePlayManager.i = Boolean.valueOf(z);
                if (((ArrayList) iMLivePlayManager.g).size() > 0) {
                    if (Intrinsics.areEqual(iMLivePlayManager.i, Boolean.TRUE)) {
                        iMLivePlayManager.LIZLLL();
                        return;
                    }
                    RecyclerView recyclerView = iMLivePlayManager.a;
                    if (recyclerView == null) {
                        return;
                    }
                    TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.14u0
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                        }
                    }, 200L);
                }
            }
        }
    }

    public final void LJFF(C14U3 holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!((List) this.w.getValue()).contains(holder)) {
            IMLog iMLog = IMLog.LIZ;
            holder.setRoomData(LJIIJ(), (HashMap) this.q.getValue(), (HashMap) this.r.getValue(), (Set) this.x.getValue(), (HashMap) this.s.getValue(), (HashMap) this.j.getValue());
            ((List) this.w.getValue()).add(holder);
            IMLivePlayManager iMLivePlayManager = this.y;
            if (iMLivePlayManager != null && iMLivePlayManager.e == null) {
                iMLivePlayManager.e = LJIIJ();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLiveStatusEvent(C20453514tu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SessionInfo sessionInfo = event.LIZLLL;
        if (sessionInfo != null && sessionInfo.isSameConversation(this.b)) {
            String str = event.LIZ;
            if (str != null) {
                CountDownTimer countDownTimer = (CountDownTimer) ((ConcurrentHashMap) this.f10668t.getValue()).get(str);
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                ((ConcurrentHashMap) this.f10668t.getValue()).remove(str);
            }
            LJIIJ().put(event.LIZ, event.LIZIZ);
            ((HashMap) this.r.getValue()).put(event.LIZ, Long.valueOf(SystemClock.uptimeMillis()));
            ((HashMap) this.s.getValue()).put(event.LIZ, event.LIZJ);
            LJIILLIIL(event.LIZ);
        }
    }

    public final void LJIILJJIL(boolean z) throws NumberFormatException {
        RecyclerView.LayoutManager layoutManager;
        IMLivePlayManager iMLivePlayManager;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C1710570uVQ c1710570uVQ;
        Object next;
        String cardRoomId;
        this.g = Boolean.valueOf(z);
        RecyclerView recyclerView = this.a;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (layoutManager instanceof LinearLayoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition < 0) {
                return;
            }
            if (iFindFirstVisibleItemPosition == this.c && iFindLastVisibleItemPosition == this.d) {
                return;
            }
            this.c = iFindFirstVisibleItemPosition;
            this.d = iFindLastVisibleItemPosition;
            LJIIIIZZ().clear();
            if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                while (true) {
                    LJIIIIZZ().add(Integer.valueOf(iFindFirstVisibleItemPosition));
                    if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                        break;
                    } else {
                        iFindFirstVisibleItemPosition++;
                    }
                }
            }
            HashSet hashSet = new HashSet();
            for (Integer num : LJIIIIZZ()) {
                if (num != null) {
                    num.intValue();
                    RecyclerView recyclerView2 = this.a;
                    if (recyclerView2 != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(num.intValue());
                    } else {
                        viewHolderFindViewHolderForAdapterPosition = null;
                    }
                    if ((viewHolderFindViewHolderForAdapterPosition instanceof C1710570uVQ) && (c1710570uVQ = (C1710570uVQ) viewHolderFindViewHolderForAdapterPosition) != null) {
                        Iterator it = ((ArrayList) c1710570uVQ.l).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(next.getClass(), LiveStreamCoverCellViewUI.class)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (!(next instanceof LiveStreamCoverCellViewUI)) {
                            next = null;
                        }
                        LiveStreamCoverCellViewUI liveStreamCoverCellViewUI = (LiveStreamCoverCellViewUI) next;
                        if (liveStreamCoverCellViewUI != null && (cardRoomId = liveStreamCoverCellViewUI.getCardRoomId()) != null) {
                            hashSet.add(cardRoomId);
                        }
                    }
                }
            }
            CollectionsKt__MutableCollectionsKt.retainAll((List) this.u, (Function1) new ALambdaS925S0100000_41(hashSet, (HashSet<String>) 42));
            Iterator it2 = ((ArrayList) this.u).iterator();
            while (it2.hasNext()) {
                C20309514Sc c20309514Sc = (C20309514Sc) it2.next();
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("flushLivePendantInfoTask, last=");
                sb.append(c20309514Sc.LIZ);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
            IMLivePlayManager iMLivePlayManager2 = this.y;
            if (iMLivePlayManager2 != null && !iMLivePlayManager2.h) {
                Iterator it3 = ((ArrayList) iMLivePlayManager2.LIZ()).iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Pair pair = (Pair) it3.next();
                    if (((Number) pair.getSecond()).floatValue() == 1.0f) {
                        this.f = (InterfaceC20453814tx) pair.getFirst();
                        break;
                    }
                }
            }
            if (z && (iMLivePlayManager = this.y) != null) {
                this.f = iMLivePlayManager.LIZIZ();
            }
            if (!this.e) {
                this.e = true;
                LJIILIIL();
                this.f10667m = false;
            }
        }
    }

    public final void LJIIL(String str, boolean z) {
        String roomOwnerId;
        InterfaceC20453814tx interfaceC20453814tx;
        IMLivePlayManager iMLivePlayManager = this.y;
        if (iMLivePlayManager != null && Intrinsics.areEqual(this.g, Boolean.TRUE)) {
            if (z) {
                InterfaceC20453814tx interfaceC20453814tx2 = this.f;
                if (interfaceC20453814tx2 != null) {
                    Intrinsics.checkNotNull(interfaceC20453814tx2);
                    iMLivePlayManager.LIZJ(interfaceC20453814tx2);
                    this.g = Boolean.FALSE;
                    return;
                }
                return;
            }
            InterfaceC20453814tx interfaceC20453814tx3 = this.f;
            if (interfaceC20453814tx3 != null) {
                roomOwnerId = interfaceC20453814tx3.getRoomOwnerId();
            } else {
                roomOwnerId = null;
            }
            if (!TextUtils.equals(str, roomOwnerId) || (interfaceC20453814tx = this.f) == null) {
                return;
            }
            Intrinsics.checkNotNull(interfaceC20453814tx);
            iMLivePlayManager.LIZJ(interfaceC20453814tx);
            this.g = Boolean.FALSE;
        }
    }

    public final void LJIIJJI(String str, boolean z) throws NumberFormatException {
        String roomOwnerId;
        InterfaceC20453814tx interfaceC20453814tx;
        ((HashMap) this.j.getValue()).put(str, Boolean.TRUE);
        if (str != null) {
            CountDownTimer countDownTimer = (CountDownTimer) ((ConcurrentHashMap) this.f10668t.getValue()).get(str);
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            ((ConcurrentHashMap) this.f10668t.getValue()).remove(str);
        }
        LJIILLIIL(str);
        IMLivePlayManager iMLivePlayManager = this.y;
        if (iMLivePlayManager != null && !iMLivePlayManager.h) {
            InterfaceC20453814tx interfaceC20453814tx2 = this.f;
            if (interfaceC20453814tx2 != null) {
                roomOwnerId = interfaceC20453814tx2.getRoomOwnerId();
            } else {
                roomOwnerId = null;
            }
            if (TextUtils.equals(str, roomOwnerId) && (interfaceC20453814tx = this.f) != null) {
                Intrinsics.checkNotNull(interfaceC20453814tx);
                iMLivePlayManager.LIZJ(interfaceC20453814tx);
                iMLivePlayManager.h = true;
            }
        }
        LJIIL(str, false);
        if (!z) {
            LJIILIIL();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0044, code lost:
    
        r0 = r10.v.get(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004f, code lost:
    
        if (r0 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0051, code lost:
    
        r7 = (r0.longValue() + r11) - android.os.SystemClock.uptimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005d, code lost:
    
        if (r7 <= 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005f, code lost:
    
        r4 = new X.C20453414tt(r11, r7, new com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager$createSyncPendantInfoLoopTask$1(r10, r13, r14, r15));
        ((java.util.ArrayList) r10.u).add(new X.C20309514Sc(r15, r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0075, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0078, code lost:
    
        if (r7 <= 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007b, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        r4.LIZJ.postDelayed(r4.LIZLLL, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0086, code lost:
    
        r0 = r4.LIZIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0088, code lost:
    
        if (r0 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008a, code lost:
    
        com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.captureAndSet(r0);
        r0.start();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0094, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(long r11, final java.lang.String r13, final java.lang.String r14, final java.lang.String r15) {
        /*
            r10 = this;
            java.lang.String r0 = "roomId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CHAT_ROOM
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "syncLivePendantInfo, secUid="
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = ", roomId="
            r1.append(r0)
            r1.append(r15)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r1, r0)
            if (r13 == 0) goto L95
            java.util.List<X.14Sc> r0 = r10.u
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r2 = r0.iterator()
        L2d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.14Sc r0 = (X.C20309514Sc) r0
            java.lang.String r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r15)
            if (r0 == 0) goto L2d
            if (r1 != 0) goto L95
        L44:
            java.util.HashMap<java.lang.String, java.lang.Long> r0 = r10.v
            java.lang.Object r0 = r0.get(r15)
            java.lang.Long r0 = (java.lang.Long) r0
            r2 = 0
            r5 = r11
            if (r0 == 0) goto L7b
            long r7 = r0.longValue()
            long r7 = r7 + r5
            long r0 = android.os.SystemClock.uptimeMillis()
            long r7 = r7 - r0
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 <= 0) goto L7b
        L5f:
            X.14tt r4 = new X.14tt
            com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager$createSyncPendantInfoLoopTask$1 r9 = new com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager$createSyncPendantInfoLoopTask$1
            r9.<init>()
            r4.<init>(r5, r7, r9)
            java.util.List<X.14Sc> r1 = r10.u
            X.14Sc r0 = new X.14Sc
            r0.<init>(r15, r4)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
            monitor-enter(r4)
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 <= 0) goto L86
            goto L7e
        L7b:
            r7 = 0
            goto L5f
        L7e:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r4.LIZJ     // Catch: java.lang.Throwable -> L91
            X.14tv r0 = r4.LIZLLL     // Catch: java.lang.Throwable -> L91
            r1.postDelayed(r0, r7)     // Catch: java.lang.Throwable -> L91
            goto L94
        L86:
            X.14u2 r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L94
            com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.captureAndSet(r0)     // Catch: java.lang.Throwable -> L91
            r0.start()     // Catch: java.lang.Throwable -> L91
            goto L94
        L91:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L94:
            monitor-exit(r4)
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager.LJIILL(long, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public ChatRoomLiveStateManager(RecyclerView recyclerView, LifecycleOwner lifecycleOwner, Function0<Boolean> isHalfScreen, String conversationId) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(isHalfScreen, "isHalfScreen");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.a = recyclerView;
        this.b = conversationId;
        this.c = -1;
        this.d = -1;
        this.g = Boolean.FALSE;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(610));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(609));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(608));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(265));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(394));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(393));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(138));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(379));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(611));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(392));
        this.f10668t = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(607));
        this.u = new ArrayList();
        this.v = new HashMap<>();
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(623));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(266));
        EventBusWrapper.register(this);
        lifecycleOwner.getLifecycle().addObserver(this);
        if (C174000et.LIZ) {
            this.y = new IMLivePlayManager(recyclerView, isHalfScreen);
        }
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS29S0100000_41(this, 1));
        }
        C580930Mjg.LIZJ(new Runnable() { // from class: X.14ty
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                this.a.LJIILJJIL(false);
            }
        }, 800L);
    }
}
