package com.ss.android.ugc.aweme.im.sdk.module.session;

import X.C0FQE;
import X.C1723450uqC;
import X.C1730050v0q;
import X.C1738210vE0;
import X.C1754270vdu;
import X.C1859550yNi;
import X.C1859560yNj;
import X.C1865790yXm;
import X.C20433614qh;
import X.C503630JiI;
import X.C505170Jkm;
import X.C539450Kyy;
import X.C785140UkH;
import X.InterfaceC20387714jI;
import X.InterfaceC2247141Cqb;
import Y.AObjectS494S0100000_12;
import Y.ARunnableS88S0300000_36;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSetReadStateExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSetReadStateSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSessionListMsgReadStateBatchQueryOnResume;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class RipsSessionListMsgReadStateViewModel extends ViewModel implements InterfaceC20387714jI, InterfaceC2247141Cqb, ByteXGenericLifecycleObserver {
    public final ConcurrentHashMap<String, Conversation> a = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, C1859560yNj> b = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, MessageReadStatusModel> c = new ConcurrentHashMap<>();
    public transient boolean d = true;
    public transient boolean e = false;
    public transient boolean f = false;
    public boolean g = true;
    public final boolean h = ((Boolean) ImSessionListMsgReadStateBatchQueryOnResume.LIZ.getValue()).booleanValue();
    public final TransmitHandler i;
    public boolean j;
    public final MutableLiveData<ConcurrentHashMap<String, MessageReadStatusModel>> k;
    public boolean l;

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterBackGround() {
        this.j = true;
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterForeground() {
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onMainActivityResumed() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onSessionListFragmentCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onSessionListFragmentResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onSessionListFragmentStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onSessionListFragmentDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onSessionListFragmentStop() {
        C503630JiI.LIZIZ("save_cacheStatus", new AObjectS494S0100000_12(this, 1));
        this.g = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onSessionListFragmentCreate() {
        IMLog.i("onSessionListFragmentCreate call");
        C1730050v0q.LIZ().getClass();
        Intrinsics.checkNotNullParameter(this, "observer");
        C20433614qh.LJIJ().LLIZLLLIL(this);
        C1754270vdu.LIZ().getProxy().registerAppStateCallback(this);
        EventBusWrapper.register(this);
        this.d = true;
        C503630JiI.LIZIZ("save_cacheStatus", new AObjectS494S0100000_12(this, 2));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onSessionListFragmentDestroy() {
        IMLog.i("onSessionListFragmentOnDestroy call");
        C1730050v0q.LIZ().getClass();
        Intrinsics.checkNotNullParameter(this, "observer");
        C20433614qh.LJIJ().LJZI(this);
        this.d = false;
        this.e = false;
        this.j = false;
        EventBusWrapper.unregister(this);
    }

    public RipsSessionListMsgReadStateViewModel() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RipsSessionListMsgReadStateViewModel_<init>_mainHandler");
        this.i = transmitHandler;
        this.j = false;
        this.k = new MutableLiveData<>();
        this.l = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onSessionListFragmentResume() {
        IMLog.i("onSessionListFragmentOnResume call");
        if (!PlatformAbility.LIZIZ.getFrontier().isConnected()) {
            IMLog.i("WSMessageManager not connected");
            al1(FROM.TAB);
        }
        if (C1865790yXm.LJII() && this.j) {
            IMLog.i("hasGotoBackGround && curTab is IM tab");
            List<Long> list = ImDropMonitor.LIZ;
            C1738210vE0 c1738210vE0LJI = ImDropMonitor.LJI("50");
            if (c1738210vE0LJI != null) {
                c1738210vE0LJI.LIZJ = c1738210vE0LJI.LIZIZ + 5000000000L;
            }
            al1(FROM.FRONT);
        }
        if (!this.g && this.h) {
            IMLog.i("batchQueryOnResumeEnable true");
            al1(FROM.TAB);
        }
        if (IMSetReadStateExp.LIZ()) {
            C505170Jkm c505170Jkm = IMSetReadStateSettings.LIZ;
            if (IMSetReadStateSettings.LIZLLL) {
                IMLog.i("getPendingChanged true");
                IMSetReadStateSettings.LIZLLL = false;
                al1(FROM.TAB);
            }
        }
        this.j = false;
    }

    public static RipsSessionListMsgReadStateViewModel Yk1(FragmentActivity fragmentActivity) {
        return (RipsSessionListMsgReadStateViewModel) ViewModelProviders.of(fragmentActivity).get(RipsSessionListMsgReadStateViewModel.class);
    }

    @Override // X.InterfaceC20387714jI
    public final void vj1(List<MessageReadStatusModel> list) {
        IMLog.i("onReadCountChange call");
        if (list != null && !list.isEmpty()) {
            bl1(list);
        }
    }

    public final void al1(FROM from) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, Conversation>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        this.i.post(new ARunnableS88S0300000_36(this, arrayList, from, 0));
    }

    public final void bl1(List<MessageReadStatusModel> list) {
        for (MessageReadStatusModel messageReadStatusModel : list) {
            this.c.put(messageReadStatusModel.getConId(), messageReadStatusModel);
        }
        this.k.postValue(this.c);
    }

    public final void cl1(List<Conversation> list) {
        FROM from;
        if (this.f) {
            this.i.post(new ARunnableS88S0300000_36(this, list, FROM.LAUNCH, 0));
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (true) {
            if (it.hasNext()) {
                if (!this.a.containsKey(((Conversation) it.next()).getConversationId())) {
                    if (this.a.size() == 0) {
                        from = FROM.LAUNCH;
                    } else {
                        from = FROM.PAGE;
                    }
                }
            } else {
                from = FROM.NONE;
                break;
            }
        }
        if (from != FROM.NONE) {
            this.d = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needSync value is  ");
        sb.append(this.d);
        sb.append(" from :");
        sb.append(from.toString());
        IMLog.i(StringBuilderCache.release(sb));
        if (this.d) {
            this.i.post(new ARunnableS88S0300000_36(this, list, from, 0));
            return;
        }
        IMLog.i(" post value ReadStatusModel");
        ArrayList arrayList = new ArrayList();
        if (this.c != null) {
            Iterator it2 = ((ArrayList) list).iterator();
            while (it2.hasNext()) {
                Conversation conversation = (Conversation) it2.next();
                if (this.c.containsKey(conversation.getConversationId())) {
                    arrayList.add(this.c.get(conversation.getConversationId()));
                }
            }
        }
        bl1(arrayList);
    }

    @Subscribe
    public void onReadStateChangeEvent(C785140UkH c785140UkH) {
        MessageReadStatusModel messageReadStatusModel;
        Conversation conversationLJII;
        boolean z;
        Message message;
        Conversation conversationLJII2;
        if (c785140UkH != null && (message = c785140UkH.LIZ) != null && (conversationLJII2 = C1723450uqC.LIZ().LJII(message.getConversationId())) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0FQE.LIZ());
            sb.append("");
            String strRelease = StringBuilderCache.release(sb);
            ArrayList arrayList = new ArrayList(conversationLJII2.getMemberIds().size() - 1);
            for (Long l : conversationLJII2.getMemberIds()) {
                if (!l.toString().equals(strRelease)) {
                    arrayList.add(l);
                }
            }
            messageReadStatusModel = new MessageReadStatusModel(c785140UkH.LIZIZ, arrayList, message.getConversationId(), message.getMsgId(), message.getSender());
        } else {
            messageReadStatusModel = null;
        }
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("event bus model ");
        sb2.append(messageReadStatusModel);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        if (messageReadStatusModel != null) {
            Conversation conversation = this.a.get(messageReadStatusModel.getConId());
            if (conversation != null) {
                conversationLJII = C1723450uqC.LIZ().LJII(conversation.getConversationId());
            } else {
                conversationLJII = null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("event bus session last");
            sb3.append(C1859550yNi.LJIIIIZZ(conversationLJII));
            sb3.append(" ses ");
            if (conversation == null) {
                z = true;
            } else {
                z = false;
            }
            sb3.append(z);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
            if (conversationLJII != null) {
                C1859550yNi.LJIIIIZZ(conversationLJII);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(messageReadStatusModel);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("model info conId: ");
                sb4.append(messageReadStatusModel.getMsgId());
                sb4.append("readCount: ");
                sb4.append(messageReadStatusModel.getReadCount());
                sb4.append(" allChatCount ");
                sb4.append(messageReadStatusModel.getAllCount());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
                bl1(arrayList2);
            }
        }
    }

    public final IMBaseSession.Status Zk1(long j, String str) {
        C1859560yNj c1859560yNj;
        if (str == null || (c1859560yNj = this.b.get(str)) == null || j != c1859560yNj.LJ) {
            return null;
        }
        return c1859560yNj.LIZJ;
    }

    public final boolean dl1(Conversation conversation, MessageReadStatusModel messageReadStatusModel) {
        int i;
        int i2;
        IMBaseSession.Status status;
        IMBaseSession.Status status2;
        C1859560yNj c1859560yNj = this.b.get(conversation.getConversationId());
        if (c1859560yNj != null) {
            i = c1859560yNj.LIZ;
            i2 = c1859560yNj.LIZIZ;
            status = c1859560yNj.LIZJ;
        } else {
            i = 0;
            i2 = 0;
            status = IMBaseSession.Status.SUCCESS;
        }
        Message lastMessage = conversation.getLastMessage();
        if (c1859560yNj == null) {
            c1859560yNj = new C1859560yNj();
        }
        boolean z = true;
        if (lastMessage == null) {
            CrashlyticsWrapper.log("lastMsg or session is null");
            c1859560yNj.LIZJ = IMBaseSession.Status.FAILED;
        } else {
            c1859560yNj.LJ = lastMessage.getMsgId();
            if (messageReadStatusModel == null) {
                c1859560yNj.LIZJ = IMBaseSession.LJJJJZ(lastMessage.getMsgStatus());
                IMLog.i(" return 1 ");
            } else if (lastMessage.getMsgId() == messageReadStatusModel.getMsgId() && lastMessage.isSelf()) {
                if (conversation.getMemberIds() != null) {
                    c1859560yNj.LIZIZ = conversation.getMemberIds().size() - 1;
                } else if (messageReadStatusModel.getAllUidList() != null) {
                    c1859560yNj.LIZIZ = messageReadStatusModel.getAllUidList().size();
                } else {
                    CrashlyticsWrapper.log("model.getAllUidList() is null");
                }
                if (lastMessage.getMsgStatus() == 3) {
                    c1859560yNj.LIZJ = IMBaseSession.Status.FAILED;
                    IMLog.i(" return 3 ");
                } else if (lastMessage.getMsgStatus() != 1 && lastMessage.getMsgStatus() != 0) {
                    if (lastMessage.getMsgStatus() != 2 && lastMessage.getMsgStatus() != 5) {
                        c1859560yNj.LIZJ = IMBaseSession.Status.SUCCESS;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("msg model ");
                        sb.append(messageReadStatusModel);
                        sb.append(" ");
                        sb.append(lastMessage.getMsgId());
                        sb.append(" ");
                        sb.append(C539450Kyy.LIZLLL(lastMessage));
                        IMLog.i(StringBuilderCache.release(sb));
                        if (C539450Kyy.LIZLLL(lastMessage)) {
                            c1859560yNj.LIZ = IMOnceViewMsgHelper.LIZLLL(lastMessage);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("once msg read count = ");
                            sb2.append(c1859560yNj.LIZ);
                            sb2.append(" msgid ");
                            sb2.append(messageReadStatusModel.getMsgId());
                            IMLog.i(StringBuilderCache.release(sb2));
                            c1859560yNj.LIZLLL = messageReadStatusModel.getReadUidList();
                            if (c1859560yNj.LIZ > 0) {
                                status2 = IMBaseSession.Status.HAS_READ;
                            } else {
                                c1859560yNj.LIZ = 0;
                                c1859560yNj.LIZLLL = Collections.emptyList();
                                status2 = IMBaseSession.Status.SUCCESS;
                            }
                        } else if (messageReadStatusModel.getReadUidList() != null && messageReadStatusModel.getReadUidList().size() > 0) {
                            int size = messageReadStatusModel.getReadUidList().size();
                            c1859560yNj.LIZ = size;
                            c1859560yNj.LIZLLL = messageReadStatusModel.getReadUidList();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("read count = ");
                            sb3.append(size);
                            sb3.append(" msgid ");
                            sb3.append(messageReadStatusModel.getMsgId());
                            IMLog.i(StringBuilderCache.release(sb3));
                            status2 = IMBaseSession.Status.HAS_READ;
                        } else {
                            c1859560yNj.LIZ = 0;
                            c1859560yNj.LIZLLL = Collections.emptyList();
                            status2 = IMBaseSession.Status.SUCCESS;
                        }
                        c1859560yNj.LIZJ = status2;
                        IMLog.i(" return 5");
                    }
                } else {
                    c1859560yNj.LIZJ = IMBaseSession.Status.SENDING;
                    IMLog.i(" return 4");
                }
            } else {
                CrashlyticsWrapper.log("not belong to self");
                c1859560yNj.LIZLLL = new ArrayList();
                c1859560yNj.LIZ = 0;
                c1859560yNj.LIZJ = IMBaseSession.LJJJJZ(lastMessage.getMsgStatus());
                IMLog.i(" return 2 ");
            }
        }
        if (c1859560yNj.LIZJ == status && c1859560yNj.LIZ == i && i2 == c1859560yNj.LIZIZ) {
            z = false;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("ReadhintLogic ");
        sb4.append(z);
        sb4.append(" ");
        sb4.append(c1859560yNj);
        sb4.append(" convid ");
        sb4.append(conversation.getConversationShortId());
        IMLog.i(StringBuilderCache.release(sb4));
        if (z) {
            String conversationId = conversation.getConversationId();
            this.l = false;
            this.b.put(conversationId, c1859560yNj);
        }
        return z;
    }

    /* loaded from: classes50.dex */
    public enum FROM {
        LAUNCH { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel.FROM.1
            @Override // java.lang.Enum
            public String toString() {
                return "launch";
            }
        },
        TAB { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel.FROM.2
            @Override // java.lang.Enum
            public String toString() {
                return "tab";
            }
        },
        FRONT { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel.FROM.3
            @Override // java.lang.Enum
            public String toString() {
                return "front";
            }
        },
        PAGE { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel.FROM.4
            @Override // java.lang.Enum
            public String toString() {
                return "page";
            }
        },
        NONE { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel.FROM.5
            @Override // java.lang.Enum
            public String toString() {
                return "none";
            }
        };

        FROM() {
            throw null;
        }

        FROM(AnonymousClass1 anonymousClass1) {
        }
    }
}
