package com.ss.android.ecom.pigeon.message.datasource.impl;

import X.C1100090ecm;
import X.C1100660edh;
import X.C1100720edn;
import X.C1100900ee5;
import X.InterfaceC1101050eeK;
import Y.ARunnableS361S0100000_25;
import Y.ARunnableS9S0100100_25;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ecom.pigeon.base.api.IMMember;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.monitor.TrackInfoHelper;
import com.ss.android.ecom.pigeon.base.utils.ThreadUtilsKt;
import com.ss.android.ecom.pigeon.base.utils.TimeSyncHelper;
import com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel;
import com.ss.android.ecom.pigeon.conv.channel.IP2PMessageObserver;
import com.ss.android.ecom.pigeon.conv.channel.IScopedPigeonMessageObserver;
import com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.depend.log.ILogDepend;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxySendMetrics;
import com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource;
import com.ss.android.ecom.pigeon.message.datasource.MessageDataSourceConfig;
import com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public abstract class AbsMessageDataSource<CONV_TYPE extends IConversationModel, MSG_TYPE extends IMessageModel> implements IMessageDataSource<CONV_TYPE, MSG_TYPE> {
    public final AbsPigeonChannel<CONV_TYPE, MSG_TYPE> LIZ;
    public final IMProxyClient LIZIZ;
    public IMProxyConversation LIZJ;
    public MessageDataSourceConfig LIZLLL;
    public boolean LJ;
    public int LJFF;
    public IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> LJI;
    public IP2PMessageObserver<MSG_TYPE> LJII;
    public final Lazy LJIIIIZZ;
    public final C1100900ee5 LJIIIZ;
    public final AbsMessageDataSource$imProxyMessageObserver$1 LJIIJ;
    public final C1100660edh LJIIJJI;

    public void LJIIL(CONV_TYPE conversation, List<? extends IMMember> members) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(members, "members");
    }

    public abstract void LJIILIIL(List<? extends MSG_TYPE> list);

    public abstract void LJIILJJIL(IMessageModel iMessageModel, C1100090ecm c1100090ecm);

    public AbsPigeonChannel<CONV_TYPE, MSG_TYPE> LJ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void pause() {
        LIZLLL().stop();
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void resume() {
        LIZLLL().resume();
    }

    public final IMProxyConversation LIZJ() {
        IMProxyConversation conversation = LIZLLL().getConversation();
        if (conversation != null) {
            this.LIZJ = conversation;
        }
        return this.LIZJ;
    }

    public final IMProxyMessageModel LIZLLL() {
        return (IMProxyMessageModel) this.LJIIIIZZ.getValue();
    }

    public final CONV_TYPE LJFF() {
        return (CONV_TYPE) LJ().mapConversation(LIZJ());
    }

    public void LJIIJJI() {
        ThreadUtilsKt.runOnUIThread$default(new ARunnableS361S0100000_25(this, 11), false, 2, null);
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public void loadMoreHistory() {
        ThreadUtilsKt.LIZ(new ARunnableS361S0100000_25(this, 12), true);
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public void release() {
        LIZLLL().unregister();
        LIZLLL().stop();
        LJ().getConvStore().LIZIZ(this.LJIIJJI);
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void setScopedPigeonMessageObserver(IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver) {
        this.LJI = iScopedPigeonMessageObserver;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void setP2PMessageObserver(IP2PMessageObserver<MSG_TYPE> p2pMessageObserver) {
        Intrinsics.checkNotNullParameter(p2pMessageObserver, "p2pMessageObserver");
        this.LJII = p2pMessageObserver;
    }

    public List<MSG_TYPE> LJIIJ(List<? extends IMProxyMessage> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(LJ().mapMessage((IMProxyMessage) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJI(com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError r7) {
        /*
            java.lang.String r0 = "error"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            long r3 = r7.getCheck()
            r1 = -1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r6 = 1
            r5 = 0
            if (r0 != 0) goto L2b
            java.lang.String r0 = r7.getCheckMsg()
            if (r0 == 0) goto L29
            int r0 = r0.length()
            if (r0 == 0) goto L29
            r0 = 0
        L1e:
            if (r0 != 0) goto L2b
            java.lang.String r1 = r7.getCheckMsg()
            if (r1 != 0) goto L28
        L26:
            java.lang.String r1 = ""
        L28:
            return r1
        L29:
            r0 = 1
            goto L1e
        L2b:
            long r3 = r7.getCheck()
            r1 = 3
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L26
            java.lang.String r0 = r7.getStatusMsg()
            if (r0 == 0) goto L42
            int r0 = r0.length()
            if (r0 == 0) goto L42
            r6 = 0
        L42:
            if (r6 != 0) goto L26
            java.lang.String r0 = r7.getStatusMsg()     // Catch: java.lang.Exception -> L59
            byte[] r2 = android.util.Base64.decode(r0, r5)     // Catch: java.lang.Exception -> L59
            java.lang.String r0 = "decode(error.getStatusMsg(), Base64.DEFAULT)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Exception -> L59
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Exception -> L59
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Exception -> L59
            r1.<init>(r2, r0)     // Catch: java.lang.Exception -> L59
            goto L6d
        L59:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.eco.pig.mes.dat3.im.AbsMessageDataSource"
            java.lang.String r2 = "getRiskControlledContentFromRawError"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = r7.toString()
            com.ss.android.ecom.pigeon.base.PigeonLogger.ee(r2, r0, r4)
            goto L26
        L6d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource.LJI(com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError):java.lang.String");
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public void start(MessageDataSourceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZLLL = config;
        LIZLLL().setPageLimit(config.LIZ);
        LIZLLL().register(this.LJIIJ);
        LIZLLL().LIZIZ(this.LJIIIZ);
        LJ().getConvStore().LIZ(this.LJIIJJI);
        long j = config.LIZJ;
        if (j > 0) {
            ThreadUtilsKt.runOnUIThread$default(new ARunnableS9S0100100_25(this, j, 1), false, 2, null);
        } else {
            LJIIJJI();
        }
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void getMsgByServerId(long j, final IOperationCallback<? super MSG_TYPE> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.getMsgByServerId(j, LIZJ(), new IMProxyCallback<IMProxyMessage>() { // from class: X.0edq
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onFailure(IMProxyError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                IOperationCallback<MSG_TYPE> iOperationCallback = callback;
                PigeonError.Companion.getClass();
                iOperationCallback.onFail(PigeonError.Companion.LIZJ(error));
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onSuccess(IMProxyMessage iMProxyMessage) {
                IMProxyMessage result = iMProxyMessage;
                Intrinsics.checkNotNullParameter(result, "result");
                callback.onSuccess(this.LJ().mapMessage(result));
            }
        });
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void sendMessage(MSG_TYPE msg, IOperationCallback<? super MSG_TYPE> callback) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TrackInfoHelper.INSTANCE.getClass();
        TrackInfoHelper.LIZLLL(msg);
        LJIILJJIL(msg, new C1100090ecm(callback, msg, this));
    }

    public List LJIIIIZZ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(LJ().mapMessage((IMProxyMessage) it.next()));
        }
        return arrayList;
    }

    public List<MSG_TYPE> LJIIIZ(List<? extends IMProxyMessage> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(LJ().mapMessage((IMProxyMessage) it.next()));
        }
        return arrayList;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void addMessage(MSG_TYPE msg, final IOperationCallback<? super MSG_TYPE> iOperationCallback) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        TrackInfoHelper.INSTANCE.getClass();
        TrackInfoHelper.LIZLLL(msg);
        msg.LIZLLL();
        msg.LJI();
        this.LIZIZ.addMessage(msg.getInternalModel(), new IMProxyCallback<IMProxyMessage>() { // from class: X.0edo
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onFailure(IMProxyError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                IOperationCallback<MSG_TYPE> iOperationCallback2 = iOperationCallback;
                if (iOperationCallback2 != 0) {
                    PigeonError.Companion.getClass();
                    iOperationCallback2.onFail(PigeonError.Companion.LIZJ(error));
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onSuccess(IMProxyMessage iMProxyMessage) {
                IMProxyMessage result = iMProxyMessage;
                Intrinsics.checkNotNullParameter(result, "result");
                IOperationCallback<MSG_TYPE> iOperationCallback2 = iOperationCallback;
                if (iOperationCallback2 != 0) {
                    iOperationCallback2.onSuccess(this.LJ().mapMessage(result));
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0edp] */
    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void deleteMessage(MSG_TYPE message, boolean z, final IOperationCallback<? super MSG_TYPE> iOperationCallback) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZIZ.LIZJ(message.getInternalModel(), z, new IMProxyCallback<IMProxyMessage>() { // from class: X.0edp
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onFailure(IMProxyError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                IOperationCallback<MSG_TYPE> iOperationCallback2 = iOperationCallback;
                if (iOperationCallback2 != 0) {
                    PigeonError.Companion.getClass();
                    iOperationCallback2.onFail(PigeonError.Companion.LIZJ(error));
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onSuccess(IMProxyMessage iMProxyMessage) {
                IMProxyMessage result = iMProxyMessage;
                Intrinsics.checkNotNullParameter(result, "result");
                IOperationCallback<MSG_TYPE> iOperationCallback2 = iOperationCallback;
                if (iOperationCallback2 != 0) {
                    iOperationCallback2.onSuccess(this.LJ().mapMessage(result));
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0ee5] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0edh] */
    public AbsMessageDataSource(AbsPigeonChannel<CONV_TYPE, MSG_TYPE> pigeonChannel, IMProxyClient proxyClient, IMProxyConversation proxyConversation) {
        Intrinsics.checkNotNullParameter(pigeonChannel, "pigeonChannel");
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(proxyConversation, "proxyConversation");
        this.LIZ = pigeonChannel;
        this.LIZIZ = proxyClient;
        this.LIZJ = proxyConversation;
        this.LIZLLL = new MessageDataSourceConfig();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25((AbsMessageDataSource) this, 111));
        this.LJIIIZ = new InterfaceC1101050eeK(this) { // from class: X.0ee5
            public final /* synthetic */ AbsMessageDataSource<CONV_TYPE, MSG_TYPE> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC1101050eeK
            public final void LIZ(int i, C20441514ry message) {
                Intrinsics.checkNotNullParameter(message, "message");
                AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource = this.LIZ;
                IP2PMessageObserver<MSG_TYPE> iP2PMessageObserver = absMessageDataSource.LJII;
                if (iP2PMessageObserver != 0) {
                    iP2PMessageObserver.onGetP2PMessage(i, absMessageDataSource.LJ().mapMessage(message));
                }
            }
        };
        this.LJIIJ = new AbsMessageDataSource$imProxyMessageObserver$1(this);
        this.LJIIJJI = new IConvListObserver<CONV_TYPE>(this) { // from class: X.0edh
            public final /* synthetic */ AbsMessageDataSource<CONV_TYPE, MSG_TYPE> LIZ;

            @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver
            public final void onLoadConversationList(List<? extends CONV_TYPE> conversation) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
            }

            @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver
            public final void onLoadConversationListPage(List<? extends CONV_TYPE> conversations, boolean z) {
                Intrinsics.checkNotNullParameter(conversations, "conversations");
            }

            {
                this.LIZ = this;
            }

            @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver
            public final void onCreateConversation(Object conversation) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
            }

            @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver
            public final void onDeleteConversation(Object conversation) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
            }

            /* JADX WARN: Incorrect types in method signature: (TCONV_TYPE;Ljava/util/List<+Lcom/ss/android/ecom/pigeon/base/api/IMMember;>;)V */
            @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final void onRemoveMembers(IConversationModel conversation, List members) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(members, "members");
                onRemoveMembers(conversation, members);
            }

            @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver
            public final void onAddMembers(Object obj, List members) {
                IConversationModel conversation = (IConversationModel) obj;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(members, "members");
                this.LIZ.LJIIL(conversation, members);
            }

            @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver
            public final void onUpdateConversation(Object obj, final int i) {
                String conversationIdIMCloud;
                final IConversationModel conversation = (IConversationModel) obj;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                String conversationIdIMCloud2 = conversation.getConversationIdIMCloud();
                IConversationModel currentConversation = this.LIZ.getCurrentConversation();
                if (currentConversation != null) {
                    conversationIdIMCloud = currentConversation.getConversationIdIMCloud();
                } else {
                    conversationIdIMCloud = null;
                }
                if (Intrinsics.areEqual(conversationIdIMCloud2, conversationIdIMCloud)) {
                    final AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource = this.LIZ;
                    ThreadUtilsKt.LIZ(new Runnable() { // from class: X.0edQ
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbsMessageDataSource this$0 = absMessageDataSource;
                            IConversationModel conversation2 = conversation;
                            int i2 = i;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            Intrinsics.checkNotNullParameter(conversation2, "$conversation");
                            IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver = this$0.LJI;
                            if (iScopedPigeonMessageObserver != 0) {
                                iScopedPigeonMessageObserver.onUpdateConversation(conversation2, i2);
                            }
                        }
                    }, true);
                }
            }
        };
    }

    public final void LJII(String str, IMProxyMessage iMProxyMessage, IMProxySendMetrics iMProxySendMetrics, boolean z) {
        Object obj;
        String str2;
        Long longOrNull;
        String str3 = "0";
        if (iMProxyMessage.getMsgStatus() == 3) {
            String str4 = iMProxyMessage.getLocalExt().get("s:send_response_check_code");
            if (str4 == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str4)) == null || longOrNull.longValue() != 3) {
                obj = "0";
            } else {
                return;
            }
        } else if (iMProxyMessage.getMsgStatus() == 2) {
            obj = ProfileManager.VERSION;
        } else {
            return;
        }
        String uuid = iMProxyMessage.getUUID();
        C1100720edn c1100720edn = new C1100720edn(LJ().getDepContext(), str);
        if (iMProxySendMetrics.isWs()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "2";
        }
        c1100720edn.LIZ(str2, "via");
        c1100720edn.LIZ(obj, "success");
        String str5 = iMProxyMessage.getLocalExt().get("s:send_response_extra_code");
        String str6 = "";
        if (str5 == null && (str5 = iMProxyMessage.getLocalExt().get("s:err_code")) == null) {
            str5 = "";
        }
        c1100720edn.LIZ(str5, "code");
        c1100720edn.LIZ(str5, "status");
        c1100720edn.LIZIZ(str5, "error_code");
        long serverTime = TimeSyncHelper.INSTANCE.getServerTime();
        ((JSONObject) c1100720edn.LJ.getValue()).put("span", Long.valueOf(iMProxySendMetrics.getSdkCost()));
        c1100720edn.LIZIZ(iMProxyMessage.getConversationId(), "conversation_id");
        String str7 = iMProxyMessage.getLocalExt().get("s:log_id");
        if (str7 == null) {
            str7 = "";
        }
        c1100720edn.LIZIZ(str7, "m_log_id");
        c1100720edn.LIZIZ(uuid, "message_client_id");
        c1100720edn.LIZIZ(uuid, "client_message_id");
        c1100720edn.LIZIZ(Long.valueOf(iMProxyMessage.getMsgId()), "server_message_id");
        if (iMProxySendMetrics.isWs()) {
            str3 = ProfileManager.VERSION;
        }
        c1100720edn.LIZIZ(str3, "is_ws");
        c1100720edn.LIZIZ(Long.valueOf(serverTime), "current_timestamp");
        c1100720edn.LIZIZ(Long.valueOf(serverTime - iMProxySendMetrics.getSdkCost()), "send_timestamp");
        String str8 = iMProxyMessage.getLocalExt().get("s:send_response_check_code");
        if (str8 != null) {
            str6 = str8;
        }
        c1100720edn.LIZIZ(str6, "check_code");
        if (z) {
            c1100720edn.LIZJ();
            return;
        }
        ILogDepend logDepend = c1100720edn.LIZ.getLogDepend();
        if (logDepend == null) {
            return;
        }
        logDepend.onMonitorEvent(c1100720edn.LIZIZ, (JSONObject) c1100720edn.LJFF.getValue(), (JSONObject) c1100720edn.LJ.getValue(), (JSONObject) c1100720edn.LIZLLL.getValue());
    }
}
