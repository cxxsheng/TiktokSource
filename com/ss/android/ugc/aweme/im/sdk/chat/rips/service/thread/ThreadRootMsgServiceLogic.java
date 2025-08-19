package com.ss.android.ugc.aweme.im.sdk.chat.rips.service.thread;

import X.C1712480uYV;
import X.C1745320vPT;
import X.C534090KqK;
import X.InterfaceC1728110uxi;
import X.InterfaceC534120KqN;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.ies.im.core.core.GlobalMsgObserver;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.input.silent.ThreadSilentServiceManager;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.thread.ThreadRootMsgServiceLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadRootMsgServiceLogic extends RipsServiceLogic {
    public final ThreadSessionInfo c;
    public final ThreadSilentServiceManager d;
    public final MutableLiveData<Message> e;
    public final List<InterfaceC534120KqN> f;
    public final C534090KqK g;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
        C534090KqK observer = this.g;
        messageOperatorImplLIZ.getClass();
        Intrinsics.checkNotNullParameter(observer, "observer");
        GlobalMsgObserver.a.removeObserver(observer);
        ((ArrayList) this.f).clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        final String rootMsgId;
        MutableLiveData<Message> mutableLiveData;
        ThreadSessionInfo threadSessionInfo;
        String rootMsgId2;
        Long lSafeToLong;
        super.onCreate();
        ThreadSilentServiceManager threadSilentServiceManager = this.d;
        if (threadSilentServiceManager != null) {
            threadSilentServiceManager.LJIIIIZZ(this);
        }
        MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
        C534090KqK observer = this.g;
        messageOperatorImplLIZ.getClass();
        Intrinsics.checkNotNullParameter(observer, "observer");
        GlobalMsgObserver.a.addObserver(observer);
        ThreadSessionInfo threadSessionInfo2 = this.c;
        if (threadSessionInfo2 != null && (rootMsgId = threadSessionInfo2.getRootMsgId()) != null) {
            MutableLiveData<Message> mutableLiveData2 = this.e;
            if (mutableLiveData2 == null || mutableLiveData2.getValue() == null) {
                C1712480uYV.LIZIZ.getClass();
                Message message = C1712480uYV.LIZJ.get(rootMsgId);
                if (message != null && (mutableLiveData = this.e) != null) {
                    mutableLiveData.setValue(message);
                }
            }
            MutableLiveData<Message> mutableLiveData3 = this.e;
            if ((mutableLiveData3 == null || mutableLiveData3.getValue() == null) && (threadSessionInfo = this.c) != null && (rootMsgId2 = threadSessionInfo.getRootMsgId()) != null && (lSafeToLong = ExtKt.safeToLong(rootMsgId2)) != null) {
                final long jLongValue = lSafeToLong.longValue();
                C1745320vPT.LIZ().LIZLLL(this.c.getAttachedConversationId(), CollectionsKt__CollectionsKt.arrayListOf(Long.valueOf(jLongValue)), new IRequestListener<List<? extends Message>>() { // from class: X.0KqL
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("get root msg error, ");
                        sb.append(iMError);
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(List<? extends Message> list) {
                        Object objFirstOrNull;
                        List<? extends Message> list2 = list;
                        IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("get root msg succeed, msgId = ");
                        sb.append(jLongValue);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        if (list2 != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) != null) {
                            String str = rootMsgId;
                            ThreadRootMsgServiceLogic threadRootMsgServiceLogic = this;
                            C1712480uYV.LIZIZ.getClass();
                            C1712480uYV.LIZJ.put(str, objFirstOrNull);
                            LiveData liveData = threadRootMsgServiceLogic.e;
                            if (liveData != null) {
                                liveData.setValue(objFirstOrNull);
                            }
                        }
                        Iterator it = ((ArrayList) this.f).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC534120KqN) it.next()).onQueryMessage(list2, 1, "thread_root");
                        }
                    }
                });
            }
        }
    }

    public final void LJIILLIIL(InterfaceC534120KqN observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!((ArrayList) this.f).contains(observer)) {
            ((ArrayList) this.f).add(observer);
        }
    }

    public final void LJIJ(InterfaceC534120KqN observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (((ArrayList) this.f).contains(observer)) {
            ((ArrayList) this.f).remove(observer);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0KqK] */
    public ThreadRootMsgServiceLogic(InterfaceC1728110uxi ripsContext) {
        ThreadSessionInfo threadSessionInfo;
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        if (sessionInfo instanceof ThreadSessionInfo) {
            threadSessionInfo = (ThreadSessionInfo) sessionInfo;
        } else {
            threadSessionInfo = null;
        }
        this.c = threadSessionInfo;
        this.d = (ThreadSilentServiceManager) getInjectionAware().LIZ(ThreadSilentServiceManager.class, null);
        this.e = new MutableLiveData<>();
        this.f = new ArrayList();
        this.g = new InterfaceC534120KqN() { // from class: X.0KqK
            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LIZ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
                C529980Kjh.LIZIZ(this, str, str2, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onAddMessage(int i, Message message) {
                C529980Kjh.LIZJ(this, i, message);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onClearMessage(String str, boolean z) {
                C529980Kjh.LIZLLL(this, str, z);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onGetMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadFrom(String str) {
                IMessageObserver.CC.$default$onLoadFrom(this, str);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
                IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadNewer(List list, boolean z) {
                C529980Kjh.LJII(this, list, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoadOlder(List list) {
                C529980Kjh.LJIIIIZZ(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadOlder(List list, boolean z) {
                C529980Kjh.LJIIIZ(this, list, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoading() {
                C529980Kjh.LJIIJ(this);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onMinIndexUpdated() {
                IMessageObserver.CC.$default$onMinIndexUpdated(this);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
                C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onQueryMessage(List list, int i, String str) {
                C529980Kjh.LJIIL(this, list, i, str);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onRegisterStickObserver(List list) {
                C529980Kjh.LJIILJJIL(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
                C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                C529980Kjh.LJIILLIIL(this, message, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
                C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
                C529980Kjh.LJIJI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LJIJJ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
                C529980Kjh.LJIJJLI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onDelMessage(Message message) {
                Long lValueOf;
                String rootMsgId;
                Long lValueOf2;
                C529980Kjh.LJ(this, message);
                if (message != null) {
                    lValueOf = Long.valueOf(message.getMsgId());
                } else {
                    lValueOf = null;
                }
                String strValueOf = String.valueOf(lValueOf);
                ThreadSessionInfo threadSessionInfo2 = this.a.c;
                if (threadSessionInfo2 != null) {
                    rootMsgId = threadSessionInfo2.getRootMsgId();
                } else {
                    rootMsgId = null;
                }
                if (Intrinsics.areEqual(strValueOf, rootMsgId)) {
                    boolean zLJIIZILJ = this.a.LJIIZILJ(message);
                    IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ThreadRootMsgServiceLogic, onDelMessage, msgId = ");
                    if (message != null) {
                        lValueOf2 = Long.valueOf(message.getMsgId());
                    } else {
                        lValueOf2 = null;
                    }
                    sb.append(lValueOf2);
                    sb.append(", needFinish = ");
                    sb.append(zLJIIZILJ);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if (!zLJIIZILJ) {
                        MutableLiveData<Message> mutableLiveData = this.a.e;
                        if (mutableLiveData != null) {
                            mutableLiveData.setValue(message);
                        }
                        Iterator it = ((ArrayList) this.a.f).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC534120KqN) it.next()).onDelMessage(message);
                        }
                    }
                }
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onRecallMessage(Message message) {
                Long lValueOf;
                String rootMsgId;
                Long lValueOf2;
                C529980Kjh.LJIILIIL(this, message);
                if (message != null) {
                    lValueOf = Long.valueOf(message.getMsgId());
                } else {
                    lValueOf = null;
                }
                String strValueOf = String.valueOf(lValueOf);
                ThreadSessionInfo threadSessionInfo2 = this.a.c;
                if (threadSessionInfo2 != null) {
                    rootMsgId = threadSessionInfo2.getRootMsgId();
                } else {
                    rootMsgId = null;
                }
                if (Intrinsics.areEqual(strValueOf, rootMsgId)) {
                    boolean zLJIIZILJ = this.a.LJIIZILJ(message);
                    IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ThreadRootMsgServiceLogic, onRecallMessage, msgId = ");
                    if (message != null) {
                        lValueOf2 = Long.valueOf(message.getMsgId());
                    } else {
                        lValueOf2 = null;
                    }
                    sb.append(lValueOf2);
                    sb.append(", needFinish = ");
                    sb.append(zLJIIZILJ);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if (!zLJIIZILJ) {
                        MutableLiveData<Message> mutableLiveData = this.a.e;
                        if (mutableLiveData != null) {
                            mutableLiveData.setValue(message);
                        }
                        Iterator it = ((ArrayList) this.a.f).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC534120KqN) it.next()).onRecallMessage(message);
                        }
                    }
                }
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onUpdateMessage(List<Message> list, int i) {
                ArrayList arrayList;
                Message message;
                Long lValueOf;
                MutableLiveData<Message> mutableLiveData;
                Object next;
                String rootMsgId;
                String rootMsgId2;
                C529980Kjh.LJIJ(this, list, i);
                if (list != null) {
                    ThreadRootMsgServiceLogic threadRootMsgServiceLogic = this.a;
                    arrayList = new ArrayList();
                    for (Object obj : list) {
                        String strValueOf = String.valueOf(((Message) obj).getMsgId());
                        ThreadSessionInfo threadSessionInfo2 = threadRootMsgServiceLogic.c;
                        if (threadSessionInfo2 != null) {
                            rootMsgId2 = threadSessionInfo2.getRootMsgId();
                        } else {
                            rootMsgId2 = null;
                        }
                        if (Intrinsics.areEqual(strValueOf, rootMsgId2)) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (C1748690vUu.LIZIZ(arrayList)) {
                    if (arrayList != null) {
                        ThreadRootMsgServiceLogic threadRootMsgServiceLogic2 = this.a;
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                String strValueOf2 = String.valueOf(((Message) next).getMsgId());
                                ThreadSessionInfo threadSessionInfo3 = threadRootMsgServiceLogic2.c;
                                if (threadSessionInfo3 != null) {
                                    rootMsgId = threadSessionInfo3.getRootMsgId();
                                } else {
                                    rootMsgId = null;
                                }
                                if (Intrinsics.areEqual(strValueOf2, rootMsgId)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        message = (Message) next;
                    } else {
                        message = null;
                    }
                    boolean zLJIIZILJ = this.a.LJIIZILJ(message);
                    IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ThreadRootMsgServiceLogic, onUpdateMessage, msgId = ");
                    if (message != null) {
                        lValueOf = Long.valueOf(message.getMsgId());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    sb.append(", needFinish = ");
                    sb.append(zLJIIZILJ);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if (!zLJIIZILJ) {
                        if (message != null && (mutableLiveData = this.a.e) != null) {
                            mutableLiveData.setValue(message);
                        }
                        Iterator it2 = ((ArrayList) this.a.f).iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC534120KqN) it2.next()).onUpdateMessage(arrayList, i);
                        }
                    }
                }
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onGetModifyPropertyMsg(Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2) {
                Long lValueOf;
                String rootMsgId;
                Long lValueOf2;
                C529980Kjh.LJI(this, message, map, map2);
                if (message != null) {
                    lValueOf = Long.valueOf(message.getMsgId());
                } else {
                    lValueOf = null;
                }
                String strValueOf = String.valueOf(lValueOf);
                ThreadSessionInfo threadSessionInfo2 = this.a.c;
                if (threadSessionInfo2 != null) {
                    rootMsgId = threadSessionInfo2.getRootMsgId();
                } else {
                    rootMsgId = null;
                }
                if (Intrinsics.areEqual(strValueOf, rootMsgId)) {
                    boolean zLJIIZILJ = this.a.LJIIZILJ(message);
                    IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ThreadRootMsgServiceLogic, onGetModifyPropertyMsg, msgId = ");
                    if (message != null) {
                        lValueOf2 = Long.valueOf(message.getMsgId());
                    } else {
                        lValueOf2 = null;
                    }
                    sb.append(lValueOf2);
                    sb.append(", needFinish = ");
                    sb.append(zLJIIZILJ);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if (!zLJIIZILJ) {
                        MutableLiveData<Message> mutableLiveData = this.a.e;
                        if (mutableLiveData != null) {
                            mutableLiveData.setValue(message);
                        }
                        Iterator it = ((ArrayList) this.a.f).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC534120KqN) it.next()).onGetModifyPropertyMsg(message, map, map2);
                        }
                    }
                }
            }
        };
    }

    public final boolean LJIIZILJ(Message message) {
        Long lValueOf;
        String rootMsgId;
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        ThreadSessionInfo threadSessionInfo = this.c;
        if (threadSessionInfo != null) {
            rootMsgId = threadSessionInfo.getRootMsgId();
        } else {
            rootMsgId = null;
        }
        if (!Intrinsics.areEqual(strValueOf, rootMsgId) || message == null || (!message.isDeleted() && (!message.isRecalled() || message.isThreadRoot()))) {
            return false;
        }
        Fragment fragment = (Fragment) getInjectionAware().get(Fragment.class, null);
        if (fragment instanceof RipsChatRoomFragment) {
            ((RipsChatRoomFragment) fragment).w(true);
            return true;
        }
        ((Activity) getInjectionAware().get(Activity.class, null)).onBackPressed();
        return true;
    }
}
