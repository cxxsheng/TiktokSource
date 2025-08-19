package com.ss.android.ecom.pigeon.conv.channel.impl;

import X.AbstractC1100140ecr;
import X.AbstractC1100190ecw;
import X.AbstractC1100390edG;
import X.C1100130ecq;
import X.C1100400edH;
import X.C1100420edJ;
import X.C1100510edS;
import X.C1100520edT;
import X.C1100720edn;
import X.InterfaceC1099990ecc;
import X.InterfaceC1100940ee9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant;
import com.ss.android.ecom.pigeon.base.init.IMChannelModel;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo;
import com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers;
import com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel;
import com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelBC;
import com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource;
import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.conv.model.impl.PigeonConversationBCConvImpl;
import com.ss.android.ecom.pigeon.depend.log.IPigeonLogger;
import com.ss.android.ecom.pigeon.forc.conversation.PigeonConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource;
import com.ss.android.ecom.pigeon.message.datasource.impl.MessageDataSourceSingleForB;
import com.ss.android.ecom.pigeon.message.datasource.impl.MessageDataSourceSingleForC;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import com.ss.android.ecom.pigeon.message.model.impl.PigeonMessageBCConvImpl;
import com.ss.android.ecom.pigeon.user.dto.UserLoginResult;
import java.util.Collection;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

/* loaded from: classes19.dex */
public class PigeonChannelBC<CONV_TYPE extends IConversationBCModel, MSG_TYPE extends IMessageBCModel> extends AbsPigeonChannel<CONV_TYPE, MSG_TYPE> {
    public final AbstractC1100390edG<CONV_TYPE, MSG_TYPE> LIZ;
    public final InterfaceC1099990ecc LIZIZ;
    public final int LIZJ;

    @Override // com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel, X.InterfaceC1100530edU
    public final boolean isForCMode() {
        getPigeonOptions().LIZIZ();
        return true;
    }

    @Override // com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel
    public final void onInit() {
        super.onInit();
        getConvStore().LJ(this.LIZIZ);
    }

    @Override // com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel
    public IConvDataSource<CONV_TYPE> createDataSource() {
        if (this.LIZJ == 2) {
            return new C1100520edT(this);
        }
        return new C1100510edS(this);
    }

    @Override // com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel
    public void markAllConversationRead() {
        BuildersKt__Builders_commonKt.launch$default(getDepContext(), PigeonDispatchers.INSTANCE.getIo(), null, new AnonymousClass1(this, null), 2, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonChannelBC(communicationType=");
        sb.append(this.LIZJ);
        sb.append(", pigeonBizType=");
        sb.append(getPigeonBizType());
        sb.append(", inboxType=");
        sb.append(getInboxType());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel, X.InterfaceC1100530edU
    public final boolean isConvTypeValid(int i) {
        if (this.LIZJ == 2) {
            if (i != 10 && i != 11) {
                return false;
            }
        } else if (i != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel, X.InterfaceC1100530edU
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final MSG_TYPE mapMessage(IMProxyMessage imProxyMessage) {
        AbstractC1100140ecr pigeonMessageBCConvImpl;
        Intrinsics.checkNotNullParameter(imProxyMessage, "imProxyMessage");
        AbstractC1100390edG<CONV_TYPE, MSG_TYPE> abstractC1100390edG = this.LIZ;
        boolean z = getPigeonOptions().LJJIII;
        abstractC1100390edG.getClass();
        if (this.LIZJ == 1) {
            pigeonMessageBCConvImpl = new C1100130ecq(this, z, getProxyClient(), imProxyMessage);
        } else {
            pigeonMessageBCConvImpl = new PigeonMessageBCConvImpl(getProxyClient(), imProxyMessage);
        }
        return abstractC1100390edG.LIZIZ(pigeonMessageBCConvImpl, getPaasInternalContext());
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelBC$markAllConversationRead$1", f = "PigeonChannelBC.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelBC$markAllConversationRead$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ PigeonChannelBC<CONV_TYPE, MSG_TYPE> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PigeonChannelBC<CONV_TYPE, MSG_TYPE> pigeonChannelBC, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = pigeonChannelBC;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Collection allConversation = this.this$0.getConvStore().getAllConversation();
                PigeonChannelBC<CONV_TYPE, MSG_TYPE> pigeonChannelBC = this.this$0;
                Iterator it = allConversation.iterator();
                while (it.hasNext()) {
                    pigeonChannelBC.getProxyClient().getConversationListModel().markConversationRead(((IConversationModel) it.next()).getConversationIdIMCloud());
                }
                PigeonChannelBC<CONV_TYPE, MSG_TYPE> pigeonChannelBC2 = this.this$0;
                if (pigeonChannelBC2.LIZJ == 1) {
                    for (IConversationBCModel iConversationBCModel : pigeonChannelBC2.getConvStore().getAllConversation()) {
                        iConversationBCModel.markConversationRead(iConversationBCModel.getLastMessage());
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel, X.InterfaceC1100530edU
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final CONV_TYPE mapConversation(final IMProxyConversation imProxyConversation) throws JSONException {
        AbstractC1100190ecw pigeonConversationBCConvImpl;
        Intrinsics.checkNotNullParameter(imProxyConversation, "imProxyConversation");
        AbstractC1100390edG<CONV_TYPE, MSG_TYPE> abstractC1100390edG = this.LIZ;
        abstractC1100390edG.getClass();
        if (this.LIZJ == 1) {
            final IMProxyClient proxyClient = getProxyClient();
            pigeonConversationBCConvImpl = new AbstractC1100190ecw(this, proxyClient, imProxyConversation) { // from class: X.0ecv
                public final PigeonChannelBC<CONV_TYPE, MSG_TYPE> LIZ;
                public long LIZIZ;

                @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
                public final String getBizStatus() {
                    return null;
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
                public final long getReadIndex() {
                    return this.LIZIZ;
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
                public final String getTalkId() {
                    return getKvFromConversationAndMessage("talk_id");
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
                public final String getConversationIdIMCloud() {
                    return getConversation().getConversationId();
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation
                public final Map<String, String> getSourceExt() {
                    Map<String, String> coreInfoExt = getConversation().getCoreInfoExt();
                    if (coreInfoExt == null) {
                        return MapsKt__MapsKt.emptyMap();
                    }
                    return coreInfoExt;
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
                public final String getBizConversationId() {
                    if (this.LIZ.getPigeonOptions().LJJIII) {
                        return getConversation().getConversationId();
                    }
                    return getKvFromConversationAndMessage("biz_conversation_id");
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
                public final IMParticipant getBuyer() {
                    return new C1100260ed3(getConversationType(), null, getPigeonUserId(), getBizConversationId(), getConversationIdIMCloud(), "CurrentServer", "", "");
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation
                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IMConversationSingleChatImpl(readIndexFromPigeon=");
                    sb.append(this.LIZIZ);
                    sb.append(")parent=");
                    sb.append(super.toString());
                    return StringBuilderCache.release(sb);
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final C1100130ecq<CONV_TYPE, MSG_TYPE> getLastMessage() {
                    PigeonChannelBC<CONV_TYPE, MSG_TYPE> pigeonChannelBC = this.LIZ;
                    boolean z = pigeonChannelBC.getPigeonOptions().LJJIII;
                    IMProxyClient proxyClient2 = getProxyClient();
                    IMProxyMessage lastMessage = getConversation().getLastMessage();
                    Intrinsics.checkNotNullParameter(proxyClient2, "proxyClient");
                    if (lastMessage == null) {
                        return null;
                    }
                    return new C1100130ecq<>(pigeonChannelBC, z, proxyClient2, lastMessage);
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
                public final IMessageDataSource<CONV_TYPE, MSG_TYPE> createMessageDataSource() {
                    if (this.LIZ.isForCMode()) {
                        return new MessageDataSourceSingleForC(this.LIZ, getProxyClient(), getConversation());
                    }
                    return new MessageDataSourceSingleForB(this.LIZ, getProxyClient(), getConversation());
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
                public final String getConGroupId() {
                    if (this.LIZ.isForCMode()) {
                        return String.valueOf(getProxyClient().getUidFromConversationId(getConversationIdIMCloud()));
                    }
                    if (this.LIZ.getPigeonOptions().LJJIII) {
                        return "";
                    }
                    return String.valueOf(getConversation().getInboxType());
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
                public final IMParticipant getLastServer() {
                    String pigeonId;
                    UserLoginResult userInfo;
                    if (isCurrentConversation() && !this.LIZ.isForCMode()) {
                        PigeonSessionInfo pigeonSessionInfoInvoke = this.LIZ.getSessionInfoGetter().invoke();
                        if (pigeonSessionInfoInvoke == null || (userInfo = pigeonSessionInfoInvoke.getUserInfo()) == null || (pigeonId = userInfo.getPigeonId()) == null) {
                            pigeonId = "";
                        }
                        return new C1100260ed3(getConversationType(), null, pigeonId, getBizConversationId(), getConversationIdIMCloud(), "CurrentServer", "", "");
                    }
                    return null;
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
                public final List<IMParticipant> getOtherParticipants() {
                    try {
                        return CollectionsKt__CollectionsJVMKt.listOf(new C1100260ed3(getConversationType(), null, String.valueOf(getProxyClient().getUidFromConversationId(getConversation().getConversationId())), getBizConversationId(), getConversationIdIMCloud(), "Buyer", "", ""));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.conv.mo.im.PigeonConversationSingleChatImpl", "getParticipants", "java/lang/Exception", ProfileManager.VERSION);
                        PigeonLogger.ee("IMConversationImpl#getParticipants", "fatal error on get participants", e);
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
                public final String getPigeonBizType() {
                    Object next;
                    String pigeonBizType;
                    String kvFromConversationAndMessage = getKvFromConversationAndMessage("PIGEON_BIZ_TYPE");
                    if (kvFromConversationAndMessage != null && kvFromConversationAndMessage.length() != 0 && !Intrinsics.areEqual(kvFromConversationAndMessage, "0")) {
                        return kvFromConversationAndMessage;
                    }
                    Iterator<T> it = this.LIZ.getPigeonOptions().LIZLLL.iterator();
                    do {
                        next = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        next = it.next();
                    } while (((IMChannelModel) next).getInboxType() != getInboxType());
                    IMChannelModel iMChannelModel = (IMChannelModel) next;
                    if (iMChannelModel != null && (pigeonBizType = iMChannelModel.getPigeonBizType()) != null && pigeonBizType.length() != 0) {
                        return pigeonBizType;
                    }
                    return "2";
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
                public final String getPigeonShopId() {
                    String str;
                    UserLoginResult userInfo;
                    String str2;
                    if (this.LIZ.isForCMode()) {
                        if (this.LIZ.getPigeonOptions().LJJIII) {
                            return String.valueOf(getProxyClient().getUidFromConversationId(getConversationIdIMCloud()));
                        }
                        C1100350edC c1100350edCLIZ = C1100360edD.LIZ(getBizConversationId(), getPigeonBizType());
                        if (c1100350edCLIZ != null && (str2 = c1100350edCLIZ.LIZIZ) != null) {
                            return str2;
                        }
                        return "";
                    }
                    PigeonSessionInfo pigeonSessionInfoInvoke = this.LIZ.getSessionInfoGetter().invoke();
                    if (pigeonSessionInfoInvoke != null && (userInfo = pigeonSessionInfoInvoke.getUserInfo()) != null) {
                        str = userInfo.LIZIZ;
                    } else {
                        str = null;
                    }
                    return String.valueOf(str);
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
                public final String getPigeonUserId() {
                    String pigeonId;
                    UserLoginResult userInfo;
                    try {
                        if (this.LIZ.isForCMode()) {
                            PigeonSessionInfo pigeonSessionInfoInvoke = this.LIZ.getSessionInfoGetter().invoke();
                            if (pigeonSessionInfoInvoke != null && (userInfo = pigeonSessionInfoInvoke.getUserInfo()) != null) {
                                pigeonId = userInfo.getPigeonId();
                            } else {
                                pigeonId = null;
                            }
                            return String.valueOf(pigeonId);
                        }
                        return String.valueOf(getProxyClient().getUidFromConversationId(getConversationIdIMCloud()));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.conv.mo.im.PigeonConversationSingleChatImpl", "getPigeonUserId", "java/lang/Exception", ProfileManager.VERSION);
                        PigeonLogger.ee("IMConversationImpl#getUserId", e);
                        return "";
                    }
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
                public final boolean isCurrentConversation() {
                    Map<String, String> coreInfoExt;
                    C1100130ecq<CONV_TYPE, MSG_TYPE> lastMessage = getLastMessage();
                    boolean z = false;
                    if (lastMessage != null && CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1004, 1005}).contains(Integer.valueOf(lastMessage.getInternalMsgType()))) {
                        if (lastMessage.getStatus() == 5 || lastMessage.getStatus() == 2) {
                            z = true;
                        }
                        return !z;
                    }
                    if (getConversation().getCoreInfoExt() != null && (coreInfoExt = getConversation().getCoreInfoExt()) != null && (!coreInfoExt.isEmpty())) {
                        String str = coreInfoExt.get("closed");
                        if (!Intrinsics.areEqual("false", str)) {
                            if (Intrinsics.areEqual("true", str)) {
                                return false;
                            }
                        } else {
                            return true;
                        }
                    }
                    C1100130ecq<CONV_TYPE, MSG_TYPE> lastMessage2 = getLastMessage();
                    if (lastMessage2 == null) {
                        return false;
                    }
                    if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1004, 1005}).contains(Integer.valueOf(lastMessage2.getInternalMsgType()))) {
                        Date date = new Date(getUpdateTime());
                        GregorianCalendar gregorianCalendar = new GregorianCalendar();
                        gregorianCalendar.setTime(new Date());
                        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
                        gregorianCalendar2.setTime(date);
                        if (gregorianCalendar.getTimeInMillis() - gregorianCalendar2.getTimeInMillis() >= 86400000) {
                            return false;
                        }
                        return true;
                    }
                    if (lastMessage2.getStatus() == 5 || lastMessage2.getStatus() == 2) {
                        return false;
                    }
                    return true;
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
                public final boolean isMessageRead(IMessageModel imMessage) {
                    Intrinsics.checkNotNullParameter(imMessage, "imMessage");
                    if (imMessage.isSelf()) {
                        queryReadIndex(false);
                        if (this.LIZIZ + this.LIZ.getPigeonOptions().LJJIIJ >= imMessage.LIZJ()) {
                            return true;
                        }
                        return false;
                    }
                    if (getConversation().getReadIndex() >= imMessage.getIndexInConversation()) {
                        return true;
                    }
                    return false;
                }

                @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
                public final void queryReadIndex(boolean z) {
                    String pigeonUserId;
                    InterfaceC1099990ecc interfaceC1099990ecc = this.LIZ.LIZIZ;
                    String conversationIdIMCloud = getConversationIdIMCloud();
                    String bizConversationId = getBizConversationId();
                    if (this.LIZ.isForCMode()) {
                        if (getConGroupId().length() == 0) {
                            pigeonUserId = getPigeonShopId();
                        } else {
                            pigeonUserId = getConGroupId();
                        }
                    } else {
                        pigeonUserId = getPigeonUserId();
                    }
                    long jLIZ = interfaceC1099990ecc.LIZ(conversationIdIMCloud, bizConversationId, pigeonUserId, getPigeonBizType(), z);
                    synchronized (this) {
                        if (this.LIZIZ < jLIZ) {
                            this.LIZIZ = jLIZ;
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("queryReadIndex: indexFromServer=");
                    sb.append(jLIZ);
                    sb.append(", readIndexFromPigeon=");
                    sb.append(this.LIZIZ);
                    sb.append('}');
                    PigeonLogger.dd("GCM", StringBuilderCache.release(sb));
                }

                /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
                /* JADX WARN: Removed duplicated region for block: B:43:0x00d3  */
                @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void markConversationRead(com.ss.android.ecom.pigeon.message.model.IMessageModel r11) {
                    /*
                        r10 = this;
                        com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelBC<CONV_TYPE extends com.ss.android.ecom.pigeon.conv.model.IConversationBCModel, MSG_TYPE extends com.ss.android.ecom.pigeon.message.model.IMessageBCModel> r0 = r10.LIZ
                        boolean r9 = r0.isForCMode()
                        if (r9 != 0) goto L46
                        java.lang.String r1 = r10.getBizConversationId()
                        java.lang.String r0 = r10.getConversationIdIMCloud()
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L46
                        if (r11 != 0) goto L46
                    L18:
                        r3 = 0
                        if (r11 == 0) goto L36
                        com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient r1 = r10.getProxyClient()
                        java.lang.String r0 = r10.getConversationIdIMCloud()
                        com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationModel r2 = r1.createConversationModel(r0)
                        long r0 = r11.getIndexInConversation()
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        r2.markConversationRead(r0)
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        if (r0 != 0) goto L45
                    L36:
                        com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient r1 = r10.getProxyClient()
                        java.lang.String r0 = r10.getConversationIdIMCloud()
                        com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationModel r0 = r1.createConversationModel(r0)
                        r0.markConversationRead(r3)
                    L45:
                        return
                    L46:
                        r1 = 1
                        if (r11 == 0) goto Ld3
                        boolean r0 = r11.isSelf()
                        if (r0 != r1) goto L5f
                        java.lang.String r1 = r10.getBizConversationId()
                        java.lang.String r0 = r10.getConversationIdIMCloud()
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 != 0) goto L18
                        if (r11 == 0) goto Ld3
                    L5f:
                        com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation r0 = r10.getConversation()
                        long r3 = r0.getReadIndex()
                        long r1 = r11.getIndexInConversation()
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 >= 0) goto Lcc
                        long r3 = r11.LIZJ()
                    L73:
                        r1 = 0
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 == 0) goto L18
                        if (r9 == 0) goto Lc7
                        com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation r0 = r10.getConversation()
                        com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage r0 = r0.getLastMessage()
                        if (r0 == 0) goto L95
                        java.util.Map r1 = r0.getExt()
                        if (r1 == 0) goto L95
                        java.lang.String r0 = "src_user_id"
                        java.lang.Object r7 = r1.get(r0)
                        java.lang.String r7 = (java.lang.String) r7
                        if (r7 != 0) goto La3
                    L95:
                        java.lang.String r0 = r10.getConGroupId()
                        int r0 = r0.length()
                        if (r0 != 0) goto Lc2
                        java.lang.String r7 = r10.getPigeonShopId()
                    La3:
                        if (r11 == 0) goto Lad
                        java.lang.String r0 = "src_conversation_id"
                        java.lang.String r5 = r11.getOriginalExtValue(r0)
                        if (r5 != 0) goto Lb1
                    Lad:
                        java.lang.String r5 = r10.getConversationIdIMCloud()
                    Lb1:
                        com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelBC<CONV_TYPE extends com.ss.android.ecom.pigeon.conv.model.IConversationBCModel, MSG_TYPE extends com.ss.android.ecom.pigeon.message.model.IMessageBCModel> r0 = r10.LIZ
                        X.0ecc r2 = r0.LIZIZ
                        java.lang.String r6 = r10.getBizConversationId()
                        java.lang.String r8 = r10.getPigeonBizType()
                        r2.LIZLLL(r3, r5, r6, r7, r8, r9)
                        goto L18
                    Lc2:
                        java.lang.String r7 = r10.getConGroupId()
                        goto La3
                    Lc7:
                        java.lang.String r7 = r10.getPigeonUserId()
                        goto La3
                    Lcc:
                        com.ss.android.ecom.pigeon.base.utils.TimeSyncHelper r0 = com.ss.android.ecom.pigeon.base.utils.TimeSyncHelper.INSTANCE
                        long r3 = r0.getServerTime()
                        goto L73
                    Ld3:
                        X.0ecq r0 = r10.getLastMessage()
                        if (r0 == 0) goto Lde
                        long r3 = r0.LIZJ()
                        goto L73
                    Lde:
                        com.ss.android.ecom.pigeon.base.utils.TimeSyncHelper r0 = com.ss.android.ecom.pigeon.base.utils.TimeSyncHelper.INSTANCE
                        long r3 = r0.getServerTime()
                        goto L73
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1100180ecv.markConversationRead(com.ss.android.ecom.pigeon.message.model.IMessageModel):void");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(proxyClient, imProxyConversation);
                    Intrinsics.checkNotNullParameter(this, "pigeonChannel");
                    Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
                    Intrinsics.checkNotNullParameter(imProxyConversation, "conversation");
                    this.LIZ = this;
                    if (isCurrentConversation()) {
                        queryReadIndex(false);
                    }
                }
            };
        } else {
            pigeonConversationBCConvImpl = new PigeonConversationBCConvImpl(this, getProxyClient(), imProxyConversation);
        }
        PigeonConversation pigeonConversationLIZ = abstractC1100390edG.LIZ(pigeonConversationBCConvImpl, getPaasInternalContext());
        if (isForCMode()) {
            String pigeonUserId = pigeonConversationLIZ.getPigeonUserId();
            String uid = getUid();
            if (!Intrinsics.areEqual(pigeonUserId, uid)) {
                C1100720edn c1100720edn = new C1100720edn(getDepContext(), "conv_uid_clash");
                c1100720edn.LIZ(pigeonUserId, "conv_uid");
                c1100720edn.LIZ(uid, "current_uid");
                c1100720edn.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("conversation user is not login user: convUserId ");
                sb.append(pigeonUserId);
                sb.append(", currentUid ");
                sb.append(uid);
                String content = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(content, "content");
                IPigeonLogger iPigeonLogger = PigeonLogger.LIZIZ;
                if (iPigeonLogger != null) {
                    iPigeonLogger.w("pigeon_imsdk", "PigeonChannelBC#mapConversation", content);
                }
                return null;
            }
            return pigeonConversationLIZ;
        }
        return pigeonConversationLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PigeonChannelBC(IMProxyClient proxyClient, PigeonOptions pigeonOptions, C1100420edJ paasInternalContext, Function0 sessionInfoGetter, C1100400edH factory, String pigeonBizType, int i, InterfaceC1099990ecc readService, int i2, InterfaceC1100940ee9 overallConvStore) {
        super(proxyClient, pigeonOptions, paasInternalContext, sessionInfoGetter, pigeonBizType, i, overallConvStore);
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(pigeonOptions, "pigeonOptions");
        Intrinsics.checkNotNullParameter(paasInternalContext, "paasInternalContext");
        Intrinsics.checkNotNullParameter(sessionInfoGetter, "sessionInfoGetter");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(readService, "readService");
        Intrinsics.checkNotNullParameter(overallConvStore, "overallConvStore");
        this.LIZ = factory;
        this.LIZIZ = readService;
        this.LIZJ = i2;
    }
}
