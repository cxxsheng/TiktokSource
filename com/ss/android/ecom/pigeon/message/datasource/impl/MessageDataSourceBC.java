package com.ss.android.ecom.pigeon.message.datasource.impl;

import X.AbstractC1100070eck;
import X.C1100020ecf;
import X.C1100030ecg;
import X.C1100090ecm;
import Y.ARunnableS361S0100000_25;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant;
import com.ss.android.ecom.pigeon.base.http.BizResponse;
import com.ss.android.ecom.pigeon.base.monitor.TrackInfoHelper;
import com.ss.android.ecom.pigeon.base.utils.PigeonUtils;
import com.ss.android.ecom.pigeon.base.utils.ThreadUtilsKt;
import com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel;
import com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelBC;
import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationSubInfo;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCreateConversationBean;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCreateConversationMemberBean;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReadInfoUpdateListener;
import com.ss.android.ecom.pigeon.message.datasource.MessageDataSourceConfig;
import com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Semaphore;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes19.dex */
public final class MessageDataSourceBC<CONV_TYPE extends IConversationBCModel, MSG_TYPE extends IMessageBCModel> extends AbstractC1100070eck<CONV_TYPE, MSG_TYPE> {
    public final PigeonChannelBC<CONV_TYPE, MSG_TYPE> LJIIL;
    public volatile String LJIILIIL;
    public final C1100020ecf LJIILJJIL;

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final AbsPigeonChannel LJ() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource, com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void release() {
        this.LIZIZ.removeGlobal(this.LJIILJJIL);
        super.release();
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    /* renamed from: LJIIZILJ, reason: merged with bridge method [inline-methods] */
    public final CONV_TYPE getCurrentConversation() {
        CONV_TYPE conv_type;
        IMProxyConversation conversation = LIZLLL().getConversation();
        if (conversation == null || (conv_type = (CONV_TYPE) this.LJIIL.mapConversation(conversation)) == null) {
            return (CONV_TYPE) this.LJIIL.mapConversation(LIZJ());
        }
        return conv_type;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final void LJIIJJI() {
        if (!this.LJIIL.getPigeonOptions().LJJIIJZLJL && !this.LJIIL.isForCMode()) {
            this.LJIILIIL = "0";
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new MessageDataSourceBC$initMessageFromPigeon$1(this, null), 3, null);
        } else {
            super.LJIIJJI();
        }
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource, com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void loadMoreHistory() {
        if (this.LJIIL.getPigeonOptions().LJJIIJZLJL || this.LJIIL.isForCMode()) {
            super.loadMoreHistory();
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new MessageDataSourceBC$loadMoreHistoryFromPigeon$1(this, null), 3, null);
        }
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final List<MSG_TYPE> LJIIJ(List<? extends IMProxyMessage> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<MSG_TYPE> listLJIIJ = super.LJIIJ(list);
        LJIILL(listLJIIJ);
        return listLJIIJ;
    }

    public final void LJIILL(List<? extends IMessageBCModel> list) {
        List listTake = CollectionsKt___CollectionsKt.take(list, 10);
        if (listTake.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new MessageDataSourceBC$checkReadIndex$1(listTake, this, null), 3, null);
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource, com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource
    public final void start(MessageDataSourceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ.registerGlobal(this.LJIILJJIL);
        LIZLLL().setUpMsgReadStatus(false);
        super.start(config);
        LIZLLL().setUpMsgReadStatus(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<IMProxyMessage> LJIJ(int i) throws InterruptedException {
        int i2;
        ArrayList arrayList = new ArrayList();
        if (!(!TextUtils.equals(this.LJIILIIL, GeckoXAdapter.INVALID_BUCKET_ID))) {
            return arrayList;
        }
        String str = this.LJIILIIL;
        this.LJIILIIL = GeckoXAdapter.INVALID_BUCKET_ID;
        if (i > 0) {
            i2 = 10;
        } else {
            i2 = 1;
        }
        int i3 = 0;
        int i4 = 0;
        do {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            final Semaphore semaphore = new Semaphore(i3);
            final CONV_TYPE conv_typeLJFF = LJFF();
            if (conv_typeLJFF == null) {
                return arrayList;
            }
            this.LJIIL.getPaasInternalContext().LIZJ.LIZIZ().LJI(conv_typeLJFF.getBizConversationId(), conv_typeLJFF.getPigeonBizType(), str, new IOperationCallback<BizResponse>() { // from class: X.0ecZ
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                public final void onFail(PigeonError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    objectRef2.element = error;
                    semaphore.release();
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [T, X.0ecg] */
                @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                public final void onSuccess(BizResponse bizResponse) {
                    BizResponse data = bizResponse;
                    Intrinsics.checkNotNullParameter(data, "data");
                    objectRef.element = new C1100110eco(this.LIZ.LIZIZ, conv_typeLJFF, false).LIZ(data);
                    semaphore.release();
                }
            });
            semaphore.acquire();
            C1100030ecg c1100030ecg = (C1100030ecg) objectRef.element;
            if (c1100030ecg != null && objectRef2.element == 0) {
                for (Object obj : c1100030ecg.LIZ) {
                    IMProxyMessage iMProxyMessage = (IMProxyMessage) obj;
                    String str2 = iMProxyMessage.getExt().get("frontend_need_hidden");
                    String str3 = iMProxyMessage.getExt().get("visibility_type");
                    if (!Intrinsics.areEqual(str2, ProfileManager.VERSION) && !Intrinsics.areEqual(str3, ProfileManager.VERSION) && !Intrinsics.areEqual(str3, GeckoXAdapter.INVALID_BUCKET_ID)) {
                        arrayList.add(obj);
                    }
                }
                str = c1100030ecg.LIZIZ;
                if ((!TextUtils.equals(str, GeckoXAdapter.INVALID_BUCKET_ID)) && arrayList.size() < i) {
                    break;
                    break;
                }
                break;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("historyRespIs ");
            sb.append(objectRef.element);
            sb.append(" and errorIs ");
            sb.append(objectRef2.element);
            PigeonLogger.ee("loadMessageFromPigeon", StringBuilderCache.release(sb));
            i4++;
            i3 = 0;
        } while (i4 < i2);
        this.LJIILIIL = str;
        return arrayList;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final List LJIIIIZZ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<? extends IMessageBCModel> listLJIIIIZZ = super.LJIIIIZZ(i, list);
        LJIILL(listLJIIIIZZ);
        return listLJIIIIZZ;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final List<MSG_TYPE> LJIIIZ(List<? extends IMProxyMessage> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<MSG_TYPE> listLJIIIZ = super.LJIIIZ(list, z);
        LJIILL(listLJIIIZ);
        return listLJIIIZ;
    }

    @Override // com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource
    public final void LJIILJJIL(IMessageModel iMessageModel, C1100090ecm callback) {
        IMessageBCModel msg = (IMessageBCModel) iMessageModel;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJIJI(msg, callback, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0ecf] */
    public MessageDataSourceBC(PigeonChannelBC<CONV_TYPE, MSG_TYPE> pigeonChannel, IMProxyClient proxyClient, final IMProxyConversation imProxyConversation) {
        super(pigeonChannel, proxyClient, imProxyConversation);
        Intrinsics.checkNotNullParameter(pigeonChannel, "pigeonChannel");
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(imProxyConversation, "imProxyConversation");
        this.LJIIL = pigeonChannel;
        this.LJIILIIL = "0";
        this.LJIILJJIL = new IMProxyReadInfoUpdateListener() { // from class: X.0ecf
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReadInfoUpdateListener
            public final void onQueryRadInfo() {
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReadInfoUpdateListener
            public final void onConReadInfoUpdate(List<String> cid) {
                Intrinsics.checkNotNullParameter(cid, "cid");
                if (cid.contains(imProxyConversation.getConversationId())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("need update read status with conversationId ");
                    sb.append(imProxyConversation.getConversationId());
                    PigeonLogger.ii("MessageDataSourceBC#readInfoListener", StringBuilderCache.release(sb));
                    ThreadUtilsKt.LIZ(new ARunnableS361S0100000_25(this, 14), true);
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.0ecX] */
    public final void LJIJI(final MSG_TYPE msg_type, final IOperationCallback<? super MSG_TYPE> iOperationCallback, final boolean z) {
        final Long longOrNull;
        Object next;
        Long lValueOf;
        Pair pair;
        Pair pair2;
        IMParticipant iMParticipant;
        final boolean z2;
        long jLongValue;
        PigeonLogger.ii("IMMessageServiceBcConvImpl#sendMessage", msg_type.toString());
        String uid = this.LJIIL.getUid();
        Object obj = null;
        if (uid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
            IMProxyConversationSubInfo conversationSubInfo = LIZJ().getConversationSubInfo();
            long jLongValue2 = longOrNull.longValue();
            if (conversationSubInfo == null) {
                pair = new Pair(Boolean.FALSE, "子会话不存在");
            } else if (conversationSubInfo.getStatus() == 1) {
                pair = new Pair(Boolean.FALSE, "子会话处于关闭状态");
            } else {
                Iterator<T> it = conversationSubInfo.getMemberList().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((IMProxyMember) next).getBizRole(), "CurrentServer")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                IMProxyMember iMProxyMember = (IMProxyMember) next;
                if (iMProxyMember != null) {
                    lValueOf = Long.valueOf(iMProxyMember.getUid());
                } else {
                    lValueOf = null;
                }
                if (!this.LJIIL.isForCMode() && (lValueOf == null || jLongValue2 != lValueOf.longValue())) {
                    Boolean bool = Boolean.FALSE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("非当前客服子会话, currentServer is ");
                    sb.append(lValueOf);
                    pair = new Pair(bool, StringBuilderCache.release(sb));
                } else {
                    pair = new Pair(Boolean.TRUE, "校验通过");
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canSendMessageToSubConversation ");
            sb2.append(pair);
            sb2.append(", ");
            sb2.append(conversationSubInfo);
            PigeonLogger.ii("IMMessageServiceBCConvImpl#sendMessage", StringBuilderCache.release(sb2));
            final CONV_TYPE conv_typeLJFF = LJFF();
            if (conv_typeLJFF == null) {
                return;
            }
            if (((Boolean) pair.getFirst()).booleanValue()) {
                final ?? r11 = new IOperationCallback<MSG_TYPE>() { // from class: X.0ecX
                    @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                    public final void onSuccess(Object data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        iOperationCallback.onSuccess(data);
                    }

                    @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                    public final void onFail(PigeonError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("send msg Error, allowRetry: ");
                        sb3.append(z);
                        sb3.append(", error: ");
                        sb3.append(error);
                        sb3.append(' ');
                        PigeonLogger.ii("IMMessageServiceBCConvImpl#sendMessage", StringBuilderCache.release(sb3));
                        if (z && error.LJIIIIZZ == 6) {
                            this.LJIILLIIL(longOrNull.longValue(), this.LIZJ(), conv_typeLJFF, iOperationCallback, msg_type);
                        } else {
                            iOperationCallback.onFail(error);
                        }
                    }
                };
                IMProxyMessage internalModel = msg_type.getInternalModel();
                if (this.LJIIL.isForCMode()) {
                    Iterator<T> it2 = conv_typeLJFF.getOtherParticipants().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (Intrinsics.areEqual(((IMParticipant) next2).getBizRole(), "Shop")) {
                            obj = next2;
                            break;
                        }
                    }
                    iMParticipant = (IMParticipant) obj;
                } else {
                    Iterator<T> it3 = conv_typeLJFF.getOtherParticipants().iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next3 = it3.next();
                        if (Intrinsics.areEqual(((IMParticipant) next3).getBizRole(), "Buyer")) {
                            obj = next3;
                            break;
                        }
                    }
                    iMParticipant = (IMParticipant) obj;
                }
                if (iMParticipant == null) {
                    r11.onFail(PigeonError.Companion.createFromErrorMsg$default(PigeonError.Companion, 10500, "对端参与者不存在", null, 4, null));
                    return;
                }
                try {
                    internalModel.setContent(msg_type.getContent());
                    if (conversationSubInfo != null) {
                        internalModel.setSubConversationShortId(conversationSubInfo.getShortId());
                        internalModel.setConversationType(conversationSubInfo.getConversationType());
                    }
                    if (msg_type.getRiskControlledContent().length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    PigeonUtils pigeonUtils = PigeonUtils.INSTANCE;
                    Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(iMParticipant.getUid());
                    if (longOrNull2 != null) {
                        jLongValue = longOrNull2.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    String clientMsgId = msg_type.getClientMsgId();
                    pigeonUtils.getClass();
                    HashMap map = (HashMap) PigeonUtils.LIZ(jLongValue, clientMsgId);
                    map.put("type", msg_type.getPigeonMsgType());
                    for (Map.Entry entry : map.entrySet()) {
                        if (!internalModel.getExt().containsKey(entry.getKey())) {
                            internalModel.addExt((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    msg_type.LJI();
                    internalModel.addExt("shop_id", conv_typeLJFF.getPigeonShopId());
                    internalModel.addExt("PIGEON_BIZ_TYPE", msg_type.getPigeonBizType());
                    internalModel.addExt("biz_conversation_id", conv_typeLJFF.getBizConversationId());
                    Map<String, String> ext = internalModel.getExt();
                    if (ext == null || !ext.containsKey("sender_role")) {
                        if (this.LJIIL.isForCMode()) {
                            internalModel.getExt().put("sender_role", ProfileManager.VERSION);
                        } else {
                            internalModel.getExt().put("sender_role", "2");
                        }
                    }
                    internalModel.addLocalExt("local_ext_source", "merchant_app");
                    String str = this.LJIIL.getPigeonOptions().LJJII;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    internalModel.addExt("channel", str);
                    String str3 = this.LJIIL.getPigeonOptions().LJJIFFI;
                    if (str3 == null) {
                        str3 = "";
                    }
                    internalModel.addExt("uaid", str3);
                    String str4 = this.LJIIL.getPigeonOptions().LJJI;
                    if (str4 != null) {
                        str2 = str4;
                    }
                    internalModel.addExt("user_agent", str2);
                    TrackInfoHelper.INSTANCE.getClass();
                    TrackInfoHelper.LIZJ(internalModel);
                    TrackInfoHelper.LIZ(internalModel, this.LJIIL);
                    this.LIZIZ.sendMessage(internalModel, new IMProxyCallback<IMProxyMessage>() { // from class: X.0ecO
                        @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
                        public final void onFailure(IMProxyError error) {
                            Intrinsics.checkNotNullParameter(error, "error");
                            PigeonError.Companion.getClass();
                            final PigeonError pigeonErrorLIZJ = PigeonError.Companion.LIZJ(error);
                            this.LIZ.getClass();
                            String strLJI = AbsMessageDataSource.LJI(error);
                            if (strLJI.length() > 0) {
                                msg_type.setLocalExtValue("p:local_notice_text", strLJI);
                                IMessageBCModel iMessageBCModel = msg_type;
                                final IOperationCallback<IMessageBCModel> iOperationCallback2 = r11;
                                iMessageBCModel.saveLocalExt(new IOperationCallback<IMessageModel>() { // from class: X.0ecI
                                    @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                                    public final void onFail(PigeonError saveError) {
                                        Intrinsics.checkNotNullParameter(saveError, "saveError");
                                        iOperationCallback2.onFail(pigeonErrorLIZJ);
                                    }

                                    @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                                    public final void onSuccess(IMessageModel data) {
                                        Intrinsics.checkNotNullParameter(data, "data");
                                        iOperationCallback2.onFail(pigeonErrorLIZJ);
                                    }
                                });
                                return;
                            }
                            r11.onFail(pigeonErrorLIZJ);
                        }

                        @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
                        public final void onSuccess(IMProxyMessage iMProxyMessage) {
                            IMProxyMessage result = iMProxyMessage;
                            Intrinsics.checkNotNullParameter(result, "result");
                            final IMessageBCModel iMessageBCModelMapMessage = this.LIZ.LJIIL.mapMessage(result);
                            if (z2) {
                                iMessageBCModelMapMessage.setLocalExtValue("p:local_notice_text", "");
                                final IOperationCallback<IMessageBCModel> iOperationCallback2 = r11;
                                iMessageBCModelMapMessage.saveLocalExt(new IOperationCallback<IMessageModel>() { // from class: X.0ecM
                                    @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                                    public final void onFail(PigeonError error) {
                                        Intrinsics.checkNotNullParameter(error, "error");
                                        iOperationCallback2.onSuccess(iMessageBCModelMapMessage);
                                    }

                                    @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                                    public final void onSuccess(IMessageModel data) {
                                        Intrinsics.checkNotNullParameter(data, "data");
                                        iOperationCallback2.onSuccess(iMessageBCModelMapMessage);
                                    }
                                });
                                return;
                            }
                            r11.onSuccess(iMessageBCModelMapMessage);
                        }
                    });
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.mes.dat3.im.MessageDataSourceBC", "sendMessageWithConvInternal", "java/lang/Exception", ProfileManager.VERSION);
                    PigeonError.Companion.getClass();
                    r11.onFail(PigeonError.Companion.LIZIZ(e));
                    return;
                }
            }
            longOrNull.longValue();
            if (conversationSubInfo == null) {
                pair2 = new Pair(Boolean.TRUE, "子会话为空");
            } else if (conversationSubInfo.getStatus() == 1) {
                pair2 = new Pair(Boolean.TRUE, "子会话为关闭状态");
            } else {
                pair2 = new Pair(Boolean.FALSE, "不可创建");
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("canCreateNewSubConversation ");
            sb3.append(pair2);
            sb3.append(", ");
            sb3.append(conversationSubInfo);
            PigeonLogger.ii("IMMessageServiceBCConvImpl#sendMessage", StringBuilderCache.release(sb3));
            LJIILLIIL(longOrNull.longValue(), LIZJ(), conv_typeLJFF, iOperationCallback, msg_type);
            return;
        }
        iOperationCallback.onFail(PigeonError.Companion.createFromErrorMsg$default(PigeonError.Companion, 10500, "当前登录的uid错误", null, 4, null));
    }

    public final void LJIILLIIL(long j, IMProxyConversation iMProxyConversation, CONV_TYPE conv_type, final IOperationCallback<? super MSG_TYPE> iOperationCallback, final MSG_TYPE msg_type) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        IMProxyConversationModel iMProxyConversationModelCreateConversationModel = this.LIZIZ.createConversationModel(iMProxyConversation.getConversationId());
        IMProxyCreateConversationBean iMProxyCreateConversationBean = new IMProxyCreateConversationBean();
        iMProxyCreateConversationBean.setInbox(iMProxyConversation.getInboxType());
        iMProxyCreateConversationBean.setConversationType(11);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IMProxyCreateConversationMemberBean(Long.parseLong(conv_type.getPigeonShopId()), "Shop", conv_type.getConGroupId()));
        arrayList.add(new IMProxyCreateConversationMemberBean(Long.parseLong(conv_type.getPigeonUserId()), "Buyer", conv_type.getConGroupId()));
        if (!this.LJIIL.isForCMode()) {
            arrayList.add(new IMProxyCreateConversationMemberBean(j, "CurrentServer", conv_type.getConGroupId()));
        }
        iMProxyCreateConversationBean.setMemberBeanList(arrayList);
        iMProxyConversationModelCreateConversationModel.createSubInfo(iMProxyCreateConversationBean, new IMProxyCallback<IMProxyConversationSubInfo>() { // from class: X.0eca
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onFailure(IMProxyError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createSubInfo Failure: ");
                sb.append(error);
                PigeonLogger.ii("IMMessageServiceBCConvImpl#createSubConversation", StringBuilderCache.release(sb));
                IOperationCallback<MSG_TYPE> iOperationCallback2 = iOperationCallback;
                PigeonError.Companion.getClass();
                iOperationCallback2.onFail(PigeonError.Companion.LIZJ(error));
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onSuccess(IMProxyConversationSubInfo result) {
                long jLongValue;
                Long longOrNull;
                Intrinsics.checkNotNullParameter(result, "result");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createSubInfo Success: ");
                sb.append(result);
                PigeonLogger.ii("IMMessageServiceBCConvImpl#createSubConversation", StringBuilderCache.release(sb));
                if (msg_type != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("try send message : ");
                    sb2.append(msg_type);
                    PigeonLogger.ii("IMMessageServiceBCConvImpl#createSubConversation", StringBuilderCache.release(sb2));
                    TrackInfoHelper trackInfoHelper = TrackInfoHelper.INSTANCE;
                    IMessageBCModel message = msg_type;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    trackInfoHelper.getClass();
                    Intrinsics.checkNotNullParameter(message, "message");
                    Map<String, String> localExt = message.getInternalModel().getLocalExt();
                    String str = localExt.get("track_info_duration_create_sub_conv");
                    if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                        jLongValue = longOrNull.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    localExt.put("track_info_duration_create_sub_conv", String.valueOf(jLongValue + jElapsedRealtime2));
                    this.LJIJI(msg_type, iOperationCallback, false);
                }
            }
        });
    }
}
