package com.bytedance.im.core.model;

import O.O;
import X.InterfaceC20422314os;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.dependency.IImMonitor;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt1AB;
import com.bytedance.im.core.exp.ImSdkLoadOlderMsgWithLeakAB;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.internal.utils.CommonUtil;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.LeakMsgRepairManager;
import com.bytedance.im.core.model.LeakMsgRepairModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.utils.ConvMaxIndexV2Util;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class LeakMsgRepairManager extends TransmitHandler implements ILeakMsgRepairManager {
    public static final /* synthetic */ int x = 0;
    public final IMSdkContext r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Set<InterfaceC20422314os> f7861t;
    public final Set<String> u;
    public final Set<String> v;
    public final Object w;

    @Override // android.os.Handler
    public final void handleMessage(android.os.Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // com.bytedance.im.core.model.ILeakMsgRepairManager
    public final void LIZ(InterfaceC20422314os interfaceC20422314os) {
        ((CopyOnWriteArraySet) this.f7861t).remove(interfaceC20422314os);
    }

    @Override // com.bytedance.im.core.model.ILeakMsgRepairManager
    public final void LJFF(InterfaceC20422314os interfaceC20422314os) {
        ((CopyOnWriteArraySet) this.f7861t).add(interfaceC20422314os);
    }

    public final void LJIIL(String str) {
        this.r.getIMLogInternal().i(str);
    }

    @Override // com.bytedance.im.core.model.ILeakMsgRepairManager
    public final boolean LIZIZ(String str) {
        boolean z;
        synchronized (this.w) {
            if (!TextUtils.isEmpty(str) && this.v.contains(str)) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public LeakMsgRepairManager(IMSdkContext iMSdkContext) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        this.s = false;
        this.f7861t = new CopyOnWriteArraySet();
        this.u = new LinkedHashSet();
        this.v = new LinkedHashSet();
        this.w = new Object();
        this.r = iMSdkContext;
        this.s = ImSdkLoadOlderMsgWithLeakAB.LIZ(iMSdkContext);
    }

    public final void LJI(android.os.Message message) {
        if (message.what == 1) {
            synchronized (this.w) {
                String str = (String) message.obj;
                if (!TextUtils.isEmpty(str) && this.u.remove(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("to repair:");
                    sb.append(str);
                    LJIIL(StringBuilderCache.release(sb));
                    LJ(3, str);
                }
            }
        }
    }

    public final void LJIILIIL(String str) {
        try {
            synchronized (this.w) {
                this.v.remove(str);
                this.u.remove(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.mo.lea4", "maksur1remcon8idfla", "java/lang/Exception", ProfileManager.VERSION);
            LJIIJJI("LeakMsgRepair makeSureRemoveConvIdFlag err", e);
        }
    }

    /* renamed from: com.bytedance.im.core.model.LeakMsgRepairManager$2, reason: invalid class name */
    public class AnonymousClass2 implements IRequestListener<LoadMsgByIndexV2RangeResult> {
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;
        public final /* synthetic */ long c;

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onFailure(IMError iMError) {
            LeakMsgRepairManager leakMsgRepairManager = LeakMsgRepairManager.this;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onModelGetMsg onFailure:");
            sb.append(iMError);
            leakMsgRepairManager.LJIIL(StringBuilderCache.release(sb));
            LeakMsgRepairManager.this.LJIILIIL(this.a);
            try {
                LeakMsgRepairManager.this.r.getIIMUtilService().getIMPerfMonitor().T3(this.a, false, this.b, 0, iMError, this.c);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.mo.LeakMsgRepairManager$2", "ofai1", "java/lang/Exception", ProfileManager.VERSION);
                LeakMsgRepairManager leakMsgRepairManager2 = LeakMsgRepairManager.this;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onModelGetMsg send event err:");
                sb2.append(iMError);
                leakMsgRepairManager2.LJIIL(StringBuilderCache.release(sb2));
            }
        }

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onSuccess(LoadMsgByIndexV2RangeResult loadMsgByIndexV2RangeResult) {
            LoadMsgByIndexV2RangeResult loadMsgByIndexV2RangeResult2 = loadMsgByIndexV2RangeResult;
            LeakMsgRepairManager leakMsgRepairManager = LeakMsgRepairManager.this;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LeakMsgRepair result:");
            sb.append(loadMsgByIndexV2RangeResult2);
            leakMsgRepairManager.LJIIL(StringBuilderCache.release(sb));
            if (loadMsgByIndexV2RangeResult2 != null) {
                try {
                    Range range = loadMsgByIndexV2RangeResult2.LJ;
                    if (range != null && range.isValid()) {
                        LeakMsgRepairManager.this.r.LJIILL().h3(this.a, range);
                    }
                    LeakMsgRepairManager.this.r.LJIJI().n3(this.a, loadMsgByIndexV2RangeResult2.LJFF);
                    LeakMsgRepairManager.this.r.getIIMUtilService().getIMPerfMonitor().T3(this.a, true, this.b, ((ArrayList) loadMsgByIndexV2RangeResult2.LJFF).size(), null, this.c);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.mo.LeakMsgRepairManager$2", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    LeakMsgRepairManager.this.LJIIJJI("onModelGetMsg save range err", e);
                }
            }
            Executor executorLLIIIZ = LeakMsgRepairManager.this.r.LJFF().LLIIIZ();
            final String str = this.a;
            executorLLIIIZ.execute(new Runnable() { // from class: X.14o4
                @Override // java.lang.Runnable
                public final void run() {
                    LeakMsgRepairManager.AnonymousClass2 anonymousClass2 = this.a;
                    String str2 = str;
                    anonymousClass2.getClass();
                    try {
                        LeakMsgRepairManager.this.LJ(2, str2);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.i.co.mo.LeakMsgRepairManager$2", "lamsuc4", "java/lang/Exception", ProfileManager.VERSION);
                        LeakMsgRepairManager.this.LJIIJJI("onModelGetMsg triggerRepair err", e2);
                    }
                }
            });
        }

        public AnonymousClass2(String str, int i, long j) {
            this.a = str;
            this.b = i;
            this.c = j;
        }
    }

    public final long LJIIJ(String str) {
        MultiInstanceBaseObject multiInstanceBaseObject = (MultiInstanceBaseObject) this.r.LJIILJJIL(ConvMaxIndexV2Util.class);
        if (ImSdkHighFreqSqlOpt1AB.LIZ(multiInstanceBaseObject.imSdkContext)) {
            IMSdkContext context = multiInstanceBaseObject.imSdkContext;
            Intrinsics.checkNotNullParameter(context, "context");
            ABSettingsManager.LIZ.getClass();
            if (!ABSettingsManager.LIZ(context, "im_sdk_msg_integrity_fix", false, false)) {
                Conversation conversation = multiInstanceBaseObject.getConversationListModel().getConversation(str);
                if (conversation != null) {
                    return conversation.getMaxIndexV2();
                }
                return multiInstanceBaseObject.getIMMsgDaoDelegate().getMaxIndexV2(str);
            }
        }
        return multiInstanceBaseObject.getIMMsgDaoDelegate().getMaxIndexV2(str);
    }

    public final void LJIILJJIL(String str) {
        synchronized (this.w) {
            if (this.r.LJIIIZ.getOptions().preRepair && !TextUtils.isEmpty(str) && !this.v.contains(str) && !((ConversationListModel) this.r.getIIMSdkModelService().LIZ.LJIILJJIL(ConversationListModel.class)).isConversationForeground(str) && this.r.LJIJJLI().isEverUseRecentLink()) {
                QmiHandler.removeMessages2(this, 1, str);
                this.u.add(str);
                long jNextInt = new Random().nextInt(Math.max(this.v.size(), 1) * 5000);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LeakMsgRepair cid:");
                sb.append(str);
                sb.append(", delay:");
                sb.append(jNextInt);
                LJIIL(StringBuilderCache.release(sb));
                sendMessageDelayed(android.os.Message.obtain(this, 1, str), jNextInt);
            }
        }
    }

    public final void LJIIJJI(String str, Throwable th) {
        this.r.getIMLogInternal().e(str, th);
    }

    public final void LJIILLIIL(final String str, final List<Message> list) {
        if (TextUtils.isEmpty(str) || CollectionUtils.LIZ(list) || !this.r.LJIJJLI().isEverUseRecentLink()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LeakMsgRepair onUpdateMsg cid:");
        sb.append(str);
        sb.append(", list:");
        sb.append(((ArrayList) list).size());
        LJIIL(StringBuilderCache.release(sb));
        this.r.LJFF().I0().execute(new Runnable() { // from class: com.bytedance.im.core.model.LeakMsgRepairManager.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Range range = new Range(Long.MAX_VALUE, Long.MIN_VALUE);
                long baseMsgIndexV2 = LeakMsgRepairManager.this.r.LJIJJLI().getBaseMsgIndexV2();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    long indexInConversationV2 = ((Message) it.next()).getIndexInConversationV2();
                    if (indexInConversationV2 >= baseMsgIndexV2) {
                        range.start = Math.min(indexInConversationV2, range.start);
                        range.end = Math.max(indexInConversationV2, range.end);
                    }
                }
                LeakMsgRepairManager.this.r.LJIILL().h3(str, range);
            }
        });
    }

    public final void LJIIZILJ(final String str, final List<Message> list) {
        if (TextUtils.isEmpty(str) || CollectionUtils.LIZ(list) || !this.r.LJIJJLI().isEverUseRecentLink()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LeakMsgRepair updateContinueRange, cid:");
        sb.append(str);
        sb.append(", list:");
        sb.append(list.size());
        LJIIL(StringBuilderCache.release(sb));
        this.r.LJFF().I0().execute(new Runnable() { // from class: X.14nz
            @Override // java.lang.Runnable
            public final void run() {
                LeakMsgRepairManager leakMsgRepairManager = this.a;
                List list2 = list;
                String str2 = str;
                leakMsgRepairManager.getClass();
                Range range = new Range(Long.MAX_VALUE, Long.MIN_VALUE);
                long baseMsgIndexV2 = leakMsgRepairManager.r.LJIJJLI().getBaseMsgIndexV2();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    long indexInConversationV2 = ((Message) it.next()).getIndexInConversationV2();
                    if (indexInConversationV2 >= baseMsgIndexV2) {
                        range.start = Math.min(indexInConversationV2, range.start);
                        range.end = Math.max(indexInConversationV2, range.end);
                    }
                }
                leakMsgRepairManager.r.LJIILL().h3(str2, range);
            }
        });
    }

    @Override // com.bytedance.im.core.model.ILeakMsgRepairManager
    public final long findMinContinueIndexV2(String str, List<Message> list) {
        if (list.isEmpty()) {
            return -1L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onModelInit, cid:");
        sb.append(str);
        sb.append(", list:");
        this.r.getIIMUtilService().getCommonUtil().getClass();
        sb.append(CommonUtil.o3(list));
        LJIIL(StringBuilderCache.release(sb));
        long indexInConversationV2 = Long.MAX_VALUE;
        for (Message message : LJII(str, list, new LeakMsgPreContinueInfo(this.r), true)) {
            if (message.getIndexInConversationV2() < indexInConversationV2) {
                indexInConversationV2 = message.getIndexInConversationV2();
            }
        }
        if (indexInConversationV2 == Long.MAX_VALUE) {
            return -1L;
        }
        return indexInConversationV2;
    }

    @Override // com.bytedance.im.core.model.ILeakMsgRepairManager
    public final void LJ(final int i, final String str) {
        synchronized (this.w) {
            if (!TextUtils.isEmpty(str) && !this.v.contains(str)) {
                if (!this.r.LJIJJLI().isEverUseRecentLink()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LeakMsgRepair cid:");
                    sb.append(str);
                    sb.append(", no recent mode");
                    LJIIL(StringBuilderCache.release(sb));
                    return;
                }
                this.v.add(str);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final LeakMsgRepairModel leakMsgRepairModel = new LeakMsgRepairModel(this.r, str);
                ExecutorType executorType = ExecutorType.DEFAULT;
                ITaskCallback<Pair<Boolean, List<Message>>> iTaskCallback = new ITaskCallback<Pair<Boolean, List<Message>>>() { // from class: com.bytedance.im.core.model.LeakMsgRepairManager.1
                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                    public final void LLIIJI(Pair<Boolean, List<Message>> pair) {
                        Pair<Boolean, List<Message>> pair2 = pair;
                        synchronized (LeakMsgRepairManager.this.w) {
                            LeakMsgRepairManager.this.v.remove(str);
                            LeakMsgRepairManager.this.u.remove(str);
                            QmiHandler.removeMessages2(LeakMsgRepairManager.this, 1, str);
                        }
                        if (pair2 != null) {
                            LeakMsgRepairManager leakMsgRepairManager = LeakMsgRepairManager.this;
                            String str2 = str;
                            List<Message> list = (List) pair2.second;
                            Iterator it = ((CopyOnWriteArraySet) leakMsgRepairManager.f7861t).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC20422314os) it.next()).LLLZLZ(str2, list);
                            }
                            try {
                                LeakMsgRepairManager.this.r.getIIMUtilService().getIMPerfMonitor().T3(str, ((Boolean) pair2.first).booleanValue(), -1, ((List) pair2.second).size(), null, jCurrentTimeMillis);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.mo.LeakMsgRepairManager$1", "ocal1", "java/lang/Exception", ProfileManager.VERSION);
                                LeakMsgRepairManager leakMsgRepairManager2 = LeakMsgRepairManager.this;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("LeakMsgRepair triggerRepair send event err, scene=");
                                sb2.append(i);
                                leakMsgRepairManager2.LJIIJJI(StringBuilderCache.release(sb2), e);
                            }
                        }
                    }
                };
                leakMsgRepairModel.b = executorType;
                leakMsgRepairModel.c = iTaskCallback;
                leakMsgRepairModel.execute("LeakMsgRepairModel_asyncRepair", new ITaskRunnable<Boolean>() { // from class: com.bytedance.im.core.model.LeakMsgRepairModel.3
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Boolean LJLJLLL() throws JSONException {
                        LeakMsgRepairModel leakMsgRepairModel2 = LeakMsgRepairModel.this;
                        if (leakMsgRepairModel2.f) {
                            try {
                                leakMsgRepairModel2.j3();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.mo.LeakMsgRepairModel$3", "oru", "java/lang/Exception", ProfileManager.VERSION);
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.putOpt("convId", LeakMsgRepairModel.this.a);
                                    jSONObject.putOpt("stack", e.getMessage());
                                    IMSdkContext imSdkContext = LeakMsgRepairModel.this.imSdkContext;
                                    Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
                                    IMMonitor.LIZ.getClass();
                                    IImMonitor iImMonitor = IMMonitor.LIZIZ;
                                    if (iImMonitor != null) {
                                        iImMonitor.LJ("im_sdk_range_repair_err", jSONObject);
                                    }
                                    LeakMsgRepairModel.this.loge("repair range err", e);
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.i.co.mo.LeakMsgRepairModel$3", "oru", "java/lang/Exception", ProfileManager.VERSION);
                                    LeakMsgRepairModel.this.loge("send event=im_sdk_range_repair_err", e2);
                                }
                            }
                        } else {
                            leakMsgRepairModel2.j3();
                        }
                        return Boolean.TRUE;
                    }
                }, new ITaskCallback() { // from class: X.14o1
                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                    public final void LLIIJI(Object obj) {
                        LeakMsgRepairModel leakMsgRepairModel2 = leakMsgRepairModel;
                        if (leakMsgRepairModel2.f) {
                            try {
                                leakMsgRepairModel2.getLeakMsgRepairManager().LJIILIIL(leakMsgRepairModel2.a);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.mo.lea2", "lam43rep19", "java/lang/Exception", ProfileManager.VERSION);
                                leakMsgRepairModel2.loge(O.C("asyncRepair exception, msg=", e.getMessage()));
                            }
                        }
                    }
                }, executorType.getExecutor(leakMsgRepairModel.imSdkContext));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LeakMsgRepair triggerRepair, cid:");
            sb2.append(str);
            sb2.append(", already doing");
            this.r.getIMLogInternal().e(StringBuilderCache.release(sb2));
        }
    }

    public final long LJIIIZ(long j, String str) {
        Range next;
        long orderIndexByIndexV2;
        if (!this.r.LJIJJLI().isEverUseRecentLink()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLoadOlderMinIndex no recent mode, cid:");
            sb.append(str);
            LJIIL(StringBuilderCache.release(sb));
            return Long.MIN_VALUE;
        }
        long baseMsgIndexV2 = this.r.LJIJJLI().getBaseMsgIndexV2();
        if (j <= baseMsgIndexV2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getLoadOlderMinIndex reach baseIndexV2, cid:");
            sb2.append(str);
            sb2.append(", localMinIndex:");
            sb2.append(j);
            LJIIL(StringBuilderCache.release(sb2));
            return Long.MIN_VALUE;
        }
        List<Range> list = this.r.getLeakMsgRepairedRangeStore().get(str).copy().ranges;
        if (CollectionUtils.LIZ(list)) {
            LJIIL("getLoadOlderMinIndex repairedRanges empty");
            return Long.MIN_VALUE;
        }
        Iterator<Range> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.start <= j && j <= next.end) {
                    break;
                }
            } else {
                next = list.get(list.size() - 1);
                break;
            }
        }
        long j2 = next.start;
        if (j2 > baseMsgIndexV2) {
            orderIndexByIndexV2 = this.r.LJIIIZ().LIZLLL().getOrderIndexByIndexV2(str, next, false);
        } else {
            orderIndexByIndexV2 = Long.MIN_VALUE;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getLoadOlderMinIndex, cid:");
        sb3.append(str);
        sb3.append(", localMinIndex:");
        sb3.append(j);
        sb3.append(", minIndexV2:");
        sb3.append(j2);
        sb3.append(", minOrderIndex:");
        sb3.append(orderIndexByIndexV2);
        sb3.append(", repairedRanges:");
        sb3.append(list);
        LJIIL(StringBuilderCache.release(sb3));
        if (orderIndexByIndexV2 <= 0) {
            return Long.MIN_VALUE;
        }
        return orderIndexByIndexV2;
    }

    public final long LJIIIIZZ(long j, String str) {
        Range next;
        long orderIndexByIndexV2;
        if (!this.r.LJIJJLI().isEverUseRecentLink()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLoadNewerMaxIndex no recent mode, cid:");
            sb.append(str);
            LJIIL(StringBuilderCache.release(sb));
            return Long.MAX_VALUE;
        }
        long baseMsgIndexV2 = this.r.LJIJJLI().getBaseMsgIndexV2();
        if (j < baseMsgIndexV2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getLoadNewerMaxIndex less than baseIndexV2, cid:");
            sb2.append(str);
            sb2.append(", localMaxIndex:");
            sb2.append(j);
            LJIIL(StringBuilderCache.release(sb2));
            return Long.MAX_VALUE;
        }
        long jLJIIJ = LJIIJ(str);
        if (j >= jLJIIJ) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getLoadNewerMaxIndex reach maxIndexV2, cid:");
            sb3.append(str);
            sb3.append(", localMaxIndex:");
            sb3.append(j);
            LJIIL(StringBuilderCache.release(sb3));
            return Long.MAX_VALUE;
        }
        List<Range> list = this.r.getLeakMsgRepairedRangeStore().get(str).copy().ranges;
        if (CollectionUtils.LIZ(list)) {
            LJIIL("getLoadNewerMaxIndex repairedRanges empty");
            return Long.MAX_VALUE;
        }
        Iterator<Range> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.start <= j && j <= next.end) {
                    break;
                }
            } else {
                next = list.get(0);
                break;
            }
        }
        long j2 = next.end;
        if (j2 >= baseMsgIndexV2 && j2 < jLJIIJ) {
            orderIndexByIndexV2 = this.r.LJIIIZ().LIZLLL().getOrderIndexByIndexV2(str, next, true);
        } else {
            orderIndexByIndexV2 = Long.MAX_VALUE;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("getLoadNewerMaxIndex, cid:");
        sb4.append(str);
        sb4.append(", localMaxIndex:");
        sb4.append(j);
        sb4.append(", maxIndexV2:");
        sb4.append(j2);
        sb4.append(", maxOrderIndex:");
        sb4.append(orderIndexByIndexV2);
        sb4.append(", repairedRanges:");
        sb4.append(list);
        LJIIL(StringBuilderCache.release(sb4));
        if (orderIndexByIndexV2 <= 0) {
            return Long.MAX_VALUE;
        }
        return orderIndexByIndexV2;
    }

    public final Pair LJIILL(String str, boolean z, List list) {
        Message message;
        Message message2;
        long indexInConversationV2;
        long index;
        long indexInConversationV22;
        long index2;
        long orderIndex;
        if (list != null && !list.isEmpty()) {
            message = (Message) list.get(0);
            message2 = (Message) list.get(list.size() - 1);
        } else {
            message = null;
            message2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LeakMsgRepair onModelInit, cid:");
        sb.append(str);
        sb.append(",list:");
        this.r.getIIMUtilService().getCommonUtil().getClass();
        sb.append(CommonUtil.o3(list));
        sb.append(",repair:");
        sb.append(true);
        sb.append(",firstMsgV2:");
        long orderIndex2 = -1;
        if (message != null) {
            indexInConversationV2 = message.getIndexInConversationV2();
        } else {
            indexInConversationV2 = -1;
        }
        sb.append(indexInConversationV2);
        sb.append(",firstMsgV1:");
        if (message != null) {
            index = message.getIndex();
        } else {
            index = -1;
        }
        sb.append(index);
        sb.append(",lastMsgV2:");
        if (message2 != null) {
            indexInConversationV22 = message2.getIndexInConversationV2();
        } else {
            indexInConversationV22 = -1;
        }
        sb.append(indexInConversationV22);
        sb.append(",lastMsgV1:");
        if (message2 != null) {
            index2 = message2.getIndex();
        } else {
            index2 = -1;
        }
        sb.append(index2);
        sb.append(",firstMsgOrderIndex:");
        if (message != null) {
            orderIndex = message.getOrderIndex();
        } else {
            orderIndex = -1;
        }
        sb.append(orderIndex);
        sb.append(",lastMsgOrderIndex:");
        if (message2 != null) {
            orderIndex2 = message2.getOrderIndex();
        }
        sb.append(orderIndex2);
        sb.append(", needUpdateContinueRange: ");
        sb.append(z);
        LJIIL(StringBuilderCache.release(sb));
        long jUptimeMillis = SystemClock.uptimeMillis();
        LeakMsgPreContinueInfo leakMsgPreContinueInfo = new LeakMsgPreContinueInfo(this.r);
        List<Message> listLJII = LJII(str, list, leakMsgPreContinueInfo, z);
        leakMsgPreContinueInfo.d = listLJII.size();
        leakMsgPreContinueInfo.k = SystemClock.uptimeMillis() - jUptimeMillis;
        leakMsgPreContinueInfo.n = LeakMsgPreContinueInfo.g3(listLJII);
        LJIIL("LeakMsgRepair onModelInit, trigger Repair");
        LJ(4, str);
        return new Pair(listLJII, leakMsgPreContinueInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.im.core.model.Message> LJII(java.lang.String r24, java.util.List<com.bytedance.im.core.model.Message> r25, com.bytedance.im.core.model.LeakMsgPreContinueInfo r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 1063
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.LeakMsgRepairManager.LJII(java.lang.String, java.util.List, com.bytedance.im.core.model.LeakMsgPreContinueInfo, boolean):java.util.List");
    }
}
