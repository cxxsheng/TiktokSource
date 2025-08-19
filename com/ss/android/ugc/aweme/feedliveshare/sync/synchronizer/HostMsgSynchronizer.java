package com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer;

import X.AnonymousClass1477;
import X.C0UZ1;
import X.C147B;
import X.C147C;
import X.C147H;
import X.C147P;
import X.C147Q;
import X.C147S;
import X.C202557147k;
import X.C202558147l;
import X.C777350UUo;
import X.InterfaceC202542146v;
import X.InterfaceC202552147f;
import X.RunnableC202566147t;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PageDataParam;
import com.ss.android.ugc.aweme.feedliveshare.api.model.Channel;
import com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes36.dex */
public final class HostMsgSynchronizer extends BizMsgSynchronizer {
    public final int LJFF;
    public boolean LJI;
    public final Lazy LJII;
    public final boolean LJIIIIZZ;
    public final TransmitHandler LJIIIZ;
    public final RunnableC202566147t LJIIJ;

    @Override // com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer
    public final void LJIIJJI() {
        super.LJIIJJI();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer
    public final void LIZIZ() {
        super.LIZIZ();
        if (LJ(Boolean.TRUE)) {
            C147P.LIZLLL("mark is operate because host init");
        }
        String simpleName = HostMsgSynchronizer.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        C147P.LIZ(simpleName, "init");
        C147C c147c = AnonymousClass1477.f;
        if (c147c != null) {
            c147c.LIZJ(4, this.LIZLLL);
            c147c.LIZJ(5, this.LIZLLL);
            c147c.LIZJ(7, this.LIZLLL);
        }
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer
    public final boolean LIZJ(C202558147l c202558147l) {
        return C147Q.LIZ(c202558147l.LIZIZ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0UZ1 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.LIZ.getClass();
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer
    public final boolean LIZ(Msg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Integer cmd = msg.getCmd();
        if (cmd == null || cmd.intValue() != 5) {
            Integer cmd2 = msg.getCmd();
            if (cmd2 != null && cmd2.intValue() == 4) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer
    public final void LJII(boolean z) {
        if (this.LJIIIIZZ) {
            if (z) {
                QmiHandler.removeCallbacks2(this.LJIIIZ, this.LJIIJ);
            } else {
                this.LJIIIZ.postDelayed(this.LJIIJ, ((Number) this.LJII.getValue()).longValue());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer
    public final void LJIIIZ(Msg msg) {
        super.LJIIIZ(msg);
        InterfaceC202552147f interfaceC202552147f = this.LIZ;
        if (interfaceC202552147f != null) {
            interfaceC202552147f.LJFF();
        }
        if (this.LJIIIIZZ) {
            QmiHandler.removeCallbacks2(this.LJIIIZ, this.LJIIJ);
            this.LJIIIZ.postDelayed(this.LJIIJ, ((Number) this.LJII.getValue()).longValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.147t] */
    public HostMsgSynchronizer(InterfaceC202552147f provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJFF = 10;
        this.LJI = true;
        this.LJII = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.HostMsgSynchronizer$operatorIntervalPeriod$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                return Long.valueOf(SettingsManager.getInstance().getLongValue("co_play_host_become_operator_interval", 5000L));
            }
        });
        this.LJIIIIZZ = SettingsManager.getInstance().getBooleanValue("co_play_host_seize_enable", true);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HostMsgSynchronizer_<init>_handler");
        this.LJIIIZ = transmitHandler;
        this.LJIIJ = new Runnable() { // from class: X.147t
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LJ(Boolean.TRUE)) {
                    C147P.LIZLLL("mark is operate because operate no response");
                }
            }
        };
    }

    public final int LJIILL(Msg msg) {
        List listSplit$default;
        List<Aweme> awemeList;
        CopyOnWriteArrayList<String> ids = msg.getIds();
        if (ids == null || ids.isEmpty()) {
            return -1;
        }
        Iterator<String> it = ids.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        int i = -1;
        while (it.hasNext()) {
            String next = it.next();
            if (next != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) next, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null)) != null && listSplit$default.size() > 1) {
                String str = (String) listSplit$default.get(1);
                InterfaceC202552147f interfaceC202552147f = this.LIZ;
                if (interfaceC202552147f != null && (awemeList = interfaceC202552147f.getAwemeList()) != null) {
                    if (CollectionUtils.isEmpty(awemeList)) {
                        return i;
                    }
                    for (int size = awemeList.size() - 1; -1 < size; size--) {
                        if (TextUtils.equals(str, awemeList.get(size).getAid())) {
                            i = size;
                        }
                    }
                } else {
                    return i;
                }
            }
        }
        return i;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer
    public final void LJIIIIZZ(Msg msg) {
        Integer num;
        IPlayerManager playerManager;
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C777350UUo c777350UUo = new C777350UUo(null, null, null, null, 15);
        Integer cmd = msg.getCmd();
        if (cmd != null) {
            if (cmd.intValue() == 5) {
                int iLJIILL = LJIILL(msg);
                int i = this.LJFF;
                LJIILLIIL(iLJIILL - i, i + iLJIILL);
                InterfaceC202552147f interfaceC202552147f = this.LIZ;
                if (interfaceC202552147f != null && (awemeList = interfaceC202552147f.getAwemeList()) != null && iLJIILL + this.LJFF > awemeList.size()) {
                    c777350UUo.LIZ = 4;
                }
            } else {
                boolean z = false;
                if (cmd != null) {
                    if (cmd.intValue() == 4) {
                        int iLJIILL2 = LJIILL(msg);
                        if (iLJIILL2 == 0) {
                            if (this.LJI) {
                                this.LJI = false;
                                IMLog.e("BizMsgMonitor", "set canResponseGuestRequest =false");
                                c777350UUo.LIZ = 1;
                            }
                        } else if (iLJIILL2 > 0) {
                            LJIILLIIL(iLJIILL2 - this.LJFF, iLJIILL2);
                        }
                    } else if (cmd.intValue() == 7) {
                        InterfaceC202552147f interfaceC202552147f2 = this.LIZ;
                        if (interfaceC202552147f2 != null && (playerManager = interfaceC202552147f2.getPlayerManager()) != null && playerManager.isPlaying()) {
                            z = true;
                        }
                        LJIILJJIL(new C202558147l(Boolean.valueOf(z), null, null, 6));
                    }
                }
            }
        }
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        if (C147H.LIZ.LLLIIIIL(AnonymousClass1477.d) && (num = c777350UUo.LIZ) != null) {
            int iIntValue = num.intValue();
            C202557147k c202557147k = new C202557147k();
            c202557147k.LIZ = iIntValue;
            c202557147k.LIZIZ = true;
            InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
            if (interfaceC202542146v != null) {
                interfaceC202542146v.LJIIIZ(iIntValue, c202557147k, true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer
    public final void LJIILIIL(PageDataParam pageDataParam) {
        Integer numLIZIZ;
        ArrayList arrayList;
        Boolean boolLIZJ;
        List<Aweme> listLIZ;
        List<Aweme> awemeList;
        List<Aweme> listLIZ2;
        Aweme aweme;
        String aid;
        Msg msg;
        List<Aweme> listLIZ3;
        String aid2;
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendAweIdListMsg, is not main looper, name: ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            IMLog.e("BizMsgMonitor", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = new StringBuilder("sendAweIdListMsg:param = \n[queryType:");
        Integer numValueOf = null;
        if (pageDataParam != null) {
            numLIZIZ = pageDataParam.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        sb2.append(numLIZIZ);
        sb2.append(",awemeIdList:");
        if (pageDataParam != null && (listLIZ3 = pageDataParam.LIZ()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ3, 10));
            for (Aweme aweme2 : listLIZ3) {
                if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                    aid2 = null;
                }
                arrayList.add(aid2);
            }
        } else {
            arrayList = null;
        }
        sb2.append(arrayList);
        sb2.append(", isClear:");
        if (pageDataParam != null) {
            boolLIZJ = pageDataParam.LIZJ();
        } else {
            boolLIZJ = null;
        }
        sb2.append(boolLIZJ);
        sb2.append("]\n");
        IMLog.e("BizMsgMonitor", sb2.toString());
        this.LJI = true;
        if (!AnonymousClass1477.a.LJIIIIZZ()) {
            IMLog.i("MsgLogger", "sendAweIdListMsg isNotHost, so return");
            return;
        }
        if (pageDataParam != null) {
            listLIZ = pageDataParam.LIZ();
        } else {
            listLIZ = null;
        }
        if (CollectionUtils.isEmpty(listLIZ)) {
            IMLog.i("BizMsgMonitor", "sendAweIdListMsg param?.awemeList is Empty, so return");
            return;
        }
        InterfaceC202552147f interfaceC202552147f = this.LIZ;
        if (interfaceC202552147f != null && (awemeList = interfaceC202552147f.getAwemeList()) != null) {
            if (CollectionUtils.isEmpty(awemeList)) {
                IMLog.i("BizMsgMonitor", "sendAweIdListMsg mPlayStateProvider?.getAwemeList()  is empty, so return");
                return;
            }
            if (pageDataParam != null && (listLIZ2 = pageDataParam.LIZ()) != null && (aweme = listLIZ2.get(0)) != null && (aid = aweme.getAid()) != null) {
                Integer numValueOf2 = null;
                for (int size = awemeList.size() - 1; -1 < size; size--) {
                    if (TextUtils.equals(aid, awemeList.get(size).getAid())) {
                        numValueOf2 = Integer.valueOf(size);
                    }
                }
                if (numValueOf2 == null) {
                    IMLog.i("BizMsgMonitor", "sendAweIdListMsg index is null, so return");
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                if (numValueOf2.intValue() == 1) {
                    numValueOf2 = 0;
                    arrayList2.add(awemeList.get(0));
                }
                List<Aweme> listLIZ4 = pageDataParam.LIZ();
                if (listLIZ4 != null) {
                    Iterator<T> it = listLIZ4.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(it.next());
                    }
                }
                C147S c147s = AnonymousClass1477.e;
                if (c147s != null && (msg = (Msg) c147s.LIZ(Msg.class)) != null) {
                    msg.setCmd(3);
                    msg.setChannel(Channel.IM);
                    Iterator it2 = arrayList2.iterator();
                    int i = 0;
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Aweme aweme3 = (Aweme) next;
                        if (i == 0) {
                            msg.appendAweId(numValueOf2, Integer.valueOf(aweme3.getAwemeType()), aweme3.getAid());
                        } else {
                            msg.appendAweId(Integer.valueOf(aweme3.getAwemeType()), aweme3.getAid());
                        }
                        i = i2;
                    }
                    Integer numLIZIZ2 = pageDataParam.LIZIZ();
                    if (numLIZIZ2 != null && numLIZIZ2.intValue() == 1) {
                        Boolean bool = Boolean.TRUE;
                        msg.setClear(bool);
                        Boolean boolLIZJ2 = pageDataParam.LIZJ();
                        Boolean bool2 = Boolean.FALSE;
                        if (Intrinsics.areEqual(boolLIZJ2, bool2)) {
                            msg.setClear(bool2);
                        }
                        if (LJ(bool)) {
                            C147P.LIZLLL("mark is operate because do refresh");
                        }
                        C147Q.LIZLLL(C147Q.LIZIZ());
                    }
                    InterfaceC202552147f interfaceC202552147f2 = this.LIZ;
                    if (interfaceC202552147f2 != null) {
                        numValueOf = Integer.valueOf(interfaceC202552147f2.LIZLLL());
                    }
                    msg.setType(numValueOf);
                    C147P.LIZJ(this, "syncAweIdList");
                    C147C c147c = AnonymousClass1477.f;
                    if (c147c != null) {
                        c147c.LIZLLL(msg);
                        return;
                    }
                    return;
                }
                IMLog.i("BizMsgMonitor", "sendAweIdListMsg msg from getObjCache() is null, so return");
                return;
            }
            IMLog.i("BizMsgMonitor", "sendAweIdListMsg firstAweId is null, so return");
            return;
        }
        IMLog.i("BizMsgMonitor", "sendAweIdListMsg mPlayStateProvider?.getAwemeList()  is null, so return");
    }

    public final void LJIILLIIL(int i, int i2) {
        List<Aweme> awemeList;
        Integer numLIZJ;
        Pair<Integer, String> pairLIZLLL;
        boolean z;
        Msg msg;
        InterfaceC202552147f interfaceC202552147f = this.LIZ;
        if (interfaceC202552147f != null && (awemeList = interfaceC202552147f.getAwemeList()) != null) {
            int iMin = Math.min(i2 + 1, awemeList.size());
            InterfaceC202552147f interfaceC202552147f2 = this.LIZ;
            if (interfaceC202552147f2 != null) {
                numLIZJ = interfaceC202552147f2.LIZJ();
            } else {
                numLIZJ = null;
            }
            C147B c147b = this.LIZIZ;
            if (c147b != null && (pairLIZLLL = c147b.LIZLLL(numLIZJ)) != null) {
                if (pairLIZLLL.getFirst().intValue() == 11) {
                    z = true;
                } else {
                    z = false;
                }
                String second = pairLIZLLL.getSecond();
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                C147S c147s = AnonymousClass1477.e;
                if (c147s != null && (msg = (Msg) c147s.LIZ(Msg.class)) != null) {
                    msg.setCmd(3);
                    msg.setChannel(Channel.IM);
                    for (int iMax = Math.max(i - 1, 0); iMax < iMin; iMax++) {
                        if (StringsKt__StringsJVMKt.equals$default(awemeList.get(iMax).getAid(), second, false, 2, null)) {
                            if (z) {
                                msg.appendAweId(numLIZJ, pairLIZLLL.getFirst(), pairLIZLLL.getSecond(), second);
                            } else {
                                msg.appendAweId(numLIZJ, pairLIZLLL.getFirst(), second);
                            }
                        } else {
                            msg.appendAweId(Integer.valueOf(awemeList.get(iMax).getAwemeType()), awemeList.get(iMax).getAid());
                        }
                    }
                    C147C c147c = AnonymousClass1477.f;
                    if (c147c != null) {
                        c147c.LIZLLL(msg);
                    }
                }
            }
        }
    }
}
