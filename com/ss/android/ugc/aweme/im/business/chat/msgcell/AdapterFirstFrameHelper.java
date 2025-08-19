package com.ss.android.ugc.aweme.im.business.chat.msgcell;

import X.AbstractViewOnClickListenerC1702500uIP;
import X.C1710920uVz;
import X.C1729010uzA;
import X.C1729040uzD;
import X.C1731290v2q;
import X.C1748690vUu;
import X.C19527011Ld;
import X.InterfaceC1702770uIq;
import Y.ACallableS17S0100100_34;
import android.os.Handler;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ABCellViewHolderExpNormal;
import com.ss.android.ugc.aweme.im.abtest.ABCellViewHolderExpPrecise;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterFirstFrameHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.preload.CellHolderPreloader;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.preload.CellHolderPreloader2;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMPreloadWithRedDot;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMemoryMonitor;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS25S0401000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class AdapterFirstFrameHelper {
    public final C19527011Ld LIZ;
    public final SessionInfo LIZIZ;
    public RecyclerView LIZJ;
    public final Function0<Integer> LIZLLL;
    public Long LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public final void LIZLLL(long j) {
        this.LJ = Long.valueOf(j);
        Iterator it = ((List) this.LJFF.getValue()).iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(Long.valueOf(j));
        }
        ((List) this.LJFF.getValue()).clear();
    }

    public final AbstractViewOnClickListenerC1702500uIP<?> LIZJ(Function0<? extends AbstractViewOnClickListenerC1702500uIP<?>> holderProvider) {
        Intrinsics.checkNotNullParameter(holderProvider, "holderProvider");
        long jNanoTime = System.nanoTime();
        AFLambdaS392S0000000_34 tagBlock = AFLambdaS392S0000000_34.get$arr$(137);
        ALambdaS559S0200000_34 aLambdaS559S0200000_34 = new ALambdaS559S0200000_34((Function0) holderProvider, (Function0<? extends AbstractViewOnClickListenerC1702500uIP<?>>) this, (AdapterFirstFrameHelper) 33);
        Intrinsics.checkNotNullParameter(tagBlock, "tagBlock");
        Pair pair = new Pair(aLambdaS559S0200000_34.invoke(), Long.valueOf((System.nanoTime() - System.nanoTime()) / 1000));
        C1729040uzD c1729040uzD = (C1729040uzD) tagBlock.invoke(pair.getFirst());
        C1729010uzA.LJII(C1729010uzA.LIZ, c1729040uzD, ((Number) pair.getSecond()).longValue());
        C1729010uzA.LJII(C1729010uzA.LIZIZ, c1729040uzD, ((Number) pair.getSecond()).longValue());
        AbstractViewOnClickListenerC1702500uIP<?> abstractViewOnClickListenerC1702500uIP = (AbstractViewOnClickListenerC1702500uIP) pair.getFirst();
        long jNanoTime2 = System.nanoTime();
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LIZIZ(ActionType.CREATE_VIEW_HOLDER, jNanoTime, jNanoTime2, new ALambdaS844S0100000_13(abstractViewOnClickListenerC1702500uIP, (AbstractViewOnClickListenerC1702500uIP<?>) 292));
        return abstractViewOnClickListenerC1702500uIP;
    }

    public AdapterFirstFrameHelper(C19527011Ld c19527011Ld, SessionInfo sessionInfo, Function0 itemCount) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(itemCount, "itemCount");
        this.LIZ = c19527011Ld;
        this.LIZIZ = sessionInfo;
        this.LIZJ = null;
        this.LIZLLL = itemCount;
        this.LJFF = LazyKt__LazyJVMKt.lazy((AdapterFirstFrameHelper$mEnterChatFirstFrameCallback$2) new Function0<List<Function1<? super Long, ? extends Unit>>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterFirstFrameHelper$mEnterChatFirstFrameCallback$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<Function1<? super Long, ? extends Unit>> invoke() {
                return new ArrayList();
            }
        });
        this.LJI = LazyKt__LazyJVMKt.lazy((AdapterFirstFrameHelper$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterFirstFrameHelper$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AdapterFirstFrameHelper$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LIZIZ(int i, Message msg, List payloads, Function0 block) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Intrinsics.checkNotNullParameter(block, "block");
        if (C1748690vUu.LIZIZ(payloads)) {
            LIZ(i, msg, payloads, block);
        } else {
            C1729010uzA.LIZIZ(new C1729040uzD("bindHolder", String.valueOf(msg.getMsgType()), String.valueOf(C1731290v2q.LIZJ(msg))), new ALambdaS25S0401000_34(this, (AdapterFirstFrameHelper) msg, (Message) i, (int) block, (Function0<? extends AbstractViewOnClickListenerC1702500uIP<?>>) payloads, (List<Object>) 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(final int i, Message message, List list, Function0 function0) {
        Map<String, String> mapMobExt;
        boolean z;
        InterfaceC1702770uIq interfaceC1702770uIq;
        InterfaceC1702770uIq interfaceC1702770uIq2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        final AbstractViewOnClickListenerC1702500uIP abstractViewOnClickListenerC1702500uIP = (AbstractViewOnClickListenerC1702500uIP) function0.invoke();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindViewHolder for ");
        sb.append(i);
        sb.append(", msgType is ");
        sb.append(message.getMsgType());
        sb.append(", use time = ");
        long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
        sb.append(j);
        sb.append(",  with payload = ");
        sb.append(C1748690vUu.LIZIZ(list));
        IMLog.LIZIZ("CellPerf/bindHolder", StringBuilderCache.release(sb));
        boolean z2 = abstractViewOnClickListenerC1702500uIP instanceof InterfaceC1702770uIq;
        if (z2 && (interfaceC1702770uIq2 = (InterfaceC1702770uIq) abstractViewOnClickListenerC1702500uIP) != null) {
            mapMobExt = interfaceC1702770uIq2.mobExt();
        } else {
            mapMobExt = null;
        }
        if (ImPerfMonitor.LJIIIZ(this.LIZIZ.getConversationId())) {
            int msgType = message.getMsgType();
            int iLIZJ = C1731290v2q.LIZJ(message);
            int iHashCode = abstractViewOnClickListenerC1702500uIP.hashCode();
            int i2 = (int) j;
            String conversationId = this.LIZIZ.getConversationId();
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            C1710920uVz c1710920uVz = ImPerfMonitor.LJIJ(conversationId).LIZIZ.LJIIIZ.get(Integer.valueOf(iHashCode));
            if (c1710920uVz != null) {
                c1710920uVz.LIZ = msgType;
                c1710920uVz.LIZIZ = iLIZJ;
                c1710920uVz.LIZLLL = i2;
                c1710920uVz.LJ = i;
                c1710920uVz.LJIIIIZZ = mapMobExt;
            }
            final long jCurrentTimeMillis3 = System.currentTimeMillis();
            AsyncStackHandler.postAtFrontOfQueue((Handler) this.LJI.getValue(), new Runnable() { // from class: X.0ua4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Boolean boolValueOf;
                    RecyclerView.LayoutManager layoutManager;
                    LinearLayoutManager linearLayoutManager;
                    int iFindLastVisibleItemPosition;
                    int iFindFirstVisibleItemPosition;
                    C1710570uVQ c1710570uVQ;
                    if (ImPerfMonitor.LJIIIZ(this.a.LIZIZ.getConversationId())) {
                        final AdapterFirstFrameHelper adapterFirstFrameHelper = this.a;
                        int i3 = i;
                        View itemView = abstractViewOnClickListenerC1702500uIP.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        long j2 = jCurrentTimeMillis3;
                        AbstractViewOnClickListenerC1702500uIP<?> abstractViewOnClickListenerC1702500uIP2 = abstractViewOnClickListenerC1702500uIP;
                        if ((abstractViewOnClickListenerC1702500uIP2 instanceof C1710570uVQ) && (c1710570uVQ = (C1710570uVQ) abstractViewOnClickListenerC1702500uIP2) != null) {
                            boolValueOf = Boolean.valueOf(c1710570uVQ.d);
                        } else {
                            boolValueOf = null;
                        }
                        RecyclerView recyclerView = adapterFirstFrameHelper.LIZJ;
                        if (recyclerView != null) {
                            layoutManager = recyclerView.getLayoutManager();
                        } else {
                            layoutManager = null;
                        }
                        if ((layoutManager instanceof ChatLinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                            if (linearLayoutManager.getStackFromEnd()) {
                                if (linearLayoutManager.getReverseLayout()) {
                                    iFindLastVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                                } else {
                                    iFindLastVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                                }
                            } else if (linearLayoutManager.getReverseLayout()) {
                                iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                            } else {
                                iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                            }
                            long j3 = iFindLastVisibleItemPosition;
                            if (linearLayoutManager.getStackFromEnd()) {
                                if (linearLayoutManager.getReverseLayout()) {
                                    iFindFirstVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                                } else {
                                    iFindFirstVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                                }
                            } else if (linearLayoutManager.getReverseLayout()) {
                                iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                            } else {
                                iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                            }
                            long j4 = iFindFirstVisibleItemPosition;
                            IMModuleTag iMModuleTag = IMModuleTag.CHAT_PROFILE_CELL;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("enterChatNeedTrace rvLastPosition=");
                            sb2.append(j3);
                            sb2.append(" dataPosition=");
                            sb2.append(i3);
                            sb2.append(" stackFromEnd=");
                            sb2.append(linearLayoutManager.getStackFromEnd());
                            sb2.append(" reverseLayout=");
                            sb2.append(linearLayoutManager.getReverseLayout());
                            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
                            if (j3 == i3) {
                                PlatformAbility.LIZIZ.getPerfOpt().LJJIJIIJI().LJJIIJZLJL();
                                ImPerfMonitor.LJI("bind ok", adapterFirstFrameHelper.LIZIZ.getConversationId(), adapterFirstFrameHelper.LIZLLL.invoke().intValue(), System.currentTimeMillis(), i3, adapterFirstFrameHelper.LIZIZ, j2, boolValueOf, adapterFirstFrameHelper.LIZ);
                                adapterFirstFrameHelper.LIZLLL(Math.abs((j3 - j4) + 1));
                                TimonTransmit.android_view_View_post(itemView, new Runnable() { // from class: X.0ua5
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ImMemoryMonitor.LIZ(adapterFirstFrameHelper.LIZLLL.invoke().intValue(), adapterFirstFrameHelper.LIZIZ.getChatType());
                                    }
                                });
                                TimonTransmit.android_view_View_post(itemView, new Runnable() { // from class: X.0uW2
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        PlatformAbility.LIZIZ.getBullet().LJ(adapterFirstFrameHelper.LIZIZ.getConversationId());
                                    }
                                });
                                if (AbIMPreloadWithRedDot.LIZ()) {
                                    ComponentCallbacksC1715610udY componentCallbacksC1715610udY = ComponentCallbacksC1715610udY.a;
                                    String cid = adapterFirstFrameHelper.LIZIZ.getConversationId();
                                    Intrinsics.checkNotNullParameter(cid, "cid");
                                    Conversation conversationLIZIZ = C1754620veT.LIZ(cid).LIZIZ();
                                    if (conversationLIZIZ != null) {
                                        C1715600udX c1715600udX = ComponentCallbacksC1715610udY.LIZ(conversationLIZIZ).LIZJ;
                                        c1715600udX.getClass();
                                        ImTask.callInBackground("PreloadTaskMonitor_recordFirstFrame", new ACallableS17S0100100_34(c1715600udX, System.currentTimeMillis(), 1));
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("enterFirstFrame ");
                                        sb3.append(cid);
                                        IMLog.LIZIZ("IMPreloadManager", StringBuilderCache.release(sb3));
                                    }
                                }
                                if (ABCellViewHolderExpPrecise.LIZIZ()) {
                                    if ((ABCellViewHolderExpPrecise.LIZ() & 64) == 64) {
                                        return;
                                    }
                                } else if (ABCellViewHolderExpNormal.INSTANCE.isScrollPreloadOpt()) {
                                    return;
                                }
                                CellHolderPreloader.LIZ();
                                ((IImHandler) CellHolderPreloader2.LIZIZ.getValue()).removeCallbacksAndMessages(null);
                                CellHolderPreloader2.LIZJ.clear();
                            }
                        }
                    }
                }
            });
            z = true;
        } else {
            z = false;
        }
        if (list.isEmpty() && z2 && (interfaceC1702770uIq = (InterfaceC1702770uIq) abstractViewOnClickListenerC1702500uIP) != null) {
            interfaceC1702770uIq.mobBindTime(jCurrentTimeMillis, jCurrentTimeMillis2, (int) j, (int) abstractViewOnClickListenerC1702500uIP.a, Boolean.valueOf(z), message);
        }
    }
}
