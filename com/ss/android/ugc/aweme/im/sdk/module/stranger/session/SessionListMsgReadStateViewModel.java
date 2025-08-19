package com.ss.android.ugc.aweme.im.sdk.module.stranger.session;

import X.C0FQE;
import X.C1723450uqC;
import X.C1730050v0q;
import X.C1754270vdu;
import X.C1865790yXm;
import X.C20433614qh;
import X.C785140UkH;
import X.InterfaceC20387714jI;
import X.InterfaceC2247141Cqb;
import Y.ACallableS65S0300000_36;
import Y.ARunnableS88S0300000_36;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSessionListMsgReadStateBatchQueryOnResume;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class SessionListMsgReadStateViewModel extends ViewModel implements InterfaceC20387714jI, InterfaceC2247141Cqb, ByteXGenericLifecycleObserver {
    public final ConcurrentHashMap<String, IMBaseSession> a = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, MessageReadStatusModel> b = new ConcurrentHashMap<>();
    public transient boolean c = false;
    public boolean d = true;
    public final boolean e = ((Boolean) ImSessionListMsgReadStateBatchQueryOnResume.LIZ.getValue()).booleanValue();
    public final TransmitHandler f;
    public boolean g;
    public final MutableLiveData<ConcurrentHashMap<String, MessageReadStatusModel>> h;

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterBackGround() {
        this.g = true;
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterForeground() {
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onMainActivityResumed() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onSessionListFragmentStop() {
        this.d = false;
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

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onSessionListFragmentCreate() {
        IMLog.i("onSessionListFragmentCreate call");
        C1730050v0q.LIZ().getClass();
        Intrinsics.checkNotNullParameter(this, "observer");
        C20433614qh.LJIJ().LLIZLLLIL(this);
        C1754270vdu.LIZ().getProxy().registerAppStateCallback(this);
        EventBusWrapper.register(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onSessionListFragmentDestroy() {
        IMLog.i("onSessionListFragmentOnDestroy call");
        C1730050v0q.LIZ().getClass();
        Intrinsics.checkNotNullParameter(this, "observer");
        C20433614qh.LJIJ().LJZI(this);
        this.c = false;
        this.g = false;
        EventBusWrapper.unregister(this);
    }

    public SessionListMsgReadStateViewModel() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SessionListMsgReadStateViewModel_<init>_mainHandler");
        this.f = transmitHandler;
        this.g = false;
        this.h = new MutableLiveData<>();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onSessionListFragmentResume() {
        IMLog.i("onSessionListFragmentOnResume call");
        if (!PlatformAbility.LIZIZ.getFrontier().isConnected()) {
            IMLog.i("WSMessageManager not connected");
            Yk1(FROM.TAB);
        }
        if (C1865790yXm.LJII() && this.g) {
            IMLog.i("hasGotoBackGround && curTab is IM tab");
            Yk1(FROM.FRONT);
        }
        if (!this.d && this.e) {
            IMLog.i("batchQueryOnResumeEnable true");
            Yk1(FROM.TAB);
        }
        this.g = false;
    }

    @Override // X.InterfaceC20387714jI
    public final void vj1(List<MessageReadStatusModel> list) {
        IMLog.i("onReadCountChange call");
        if (list != null && !list.isEmpty()) {
            Zk1(list);
        }
    }

    public final void Yk1(FROM from) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, IMBaseSession>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        this.f.post(new ARunnableS88S0300000_36(this, arrayList, from, 1));
    }

    public final void Zk1(List<MessageReadStatusModel> list) {
        for (MessageReadStatusModel messageReadStatusModel : list) {
            this.b.put(messageReadStatusModel.getConId(), messageReadStatusModel);
        }
        this.h.postValue(this.b);
    }

    @Subscribe
    public void onReadStateChangeEvent(C785140UkH c785140UkH) {
        Message message;
        Conversation conversationLJII;
        if (c785140UkH != null && (message = c785140UkH.LIZ) != null && (conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId())) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0FQE.LIZ());
            sb.append("");
            String strRelease = StringBuilderCache.release(sb);
            ArrayList arrayList = new ArrayList(conversationLJII.getMemberIds().size() - 1);
            for (Long l : conversationLJII.getMemberIds()) {
                if (!l.toString().equals(strRelease)) {
                    arrayList.add(l);
                }
            }
            MessageReadStatusModel messageReadStatusModel = new MessageReadStatusModel(c785140UkH.LIZIZ, arrayList, message.getConversationId(), message.getMsgId(), message.getSender());
            IMBaseSession iMBaseSession = this.a.get(messageReadStatusModel.getConId());
            if (iMBaseSession != null && iMBaseSession.LJJLIIIJL()) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(messageReadStatusModel);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("model info msgId: ");
                sb2.append(messageReadStatusModel.getMsgId());
                sb2.append("readCount: ");
                sb2.append(messageReadStatusModel.getReadCount());
                sb2.append(" allChatCount ");
                sb2.append(messageReadStatusModel.getAllCount());
                sb2.append(" the conId ");
                sb2.append(messageReadStatusModel.getConId());
                IMLog.i(StringBuilderCache.release(sb2));
                Zk1(arrayList2);
            }
        }
    }

    /* loaded from: classes50.dex */
    public enum FROM {
        LAUNCH { // from class: com.ss.android.ugc.aweme.im.sdk.module.stranger.session.SessionListMsgReadStateViewModel.FROM.1
            @Override // java.lang.Enum
            public String toString() {
                return "launch";
            }
        },
        TAB { // from class: com.ss.android.ugc.aweme.im.sdk.module.stranger.session.SessionListMsgReadStateViewModel.FROM.2
            @Override // java.lang.Enum
            public String toString() {
                return "tab";
            }
        },
        FRONT { // from class: com.ss.android.ugc.aweme.im.sdk.module.stranger.session.SessionListMsgReadStateViewModel.FROM.3
            @Override // java.lang.Enum
            public String toString() {
                return "front";
            }
        },
        PAGE { // from class: com.ss.android.ugc.aweme.im.sdk.module.stranger.session.SessionListMsgReadStateViewModel.FROM.4
            @Override // java.lang.Enum
            public String toString() {
                return "page";
            }
        },
        NONE { // from class: com.ss.android.ugc.aweme.im.sdk.module.stranger.session.SessionListMsgReadStateViewModel.FROM.5
            @Override // java.lang.Enum
            public String toString() {
                return "none";
            }
        };

        FROM() {
            throw null;
        }

        FROM(ACallableS65S0300000_36 aCallableS65S0300000_36) {
        }
    }
}
