package com.ss.android.ecom.pigeon.conv.model.impl;

import X.AbstractC1100190ecw;
import X.C1100250ed2;
import X.C1100260ed3;
import X.C1100350edC;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo;
import com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelBC;
import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationSubInfo;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource;
import com.ss.android.ecom.pigeon.message.datasource.impl.MessageDataSourceBC;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import com.ss.android.ecom.pigeon.message.model.impl.PigeonMessageBCConvImpl;
import com.ss.android.ecom.pigeon.user.dto.UserLoginResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes19.dex */
public final class PigeonConversationBCConvImpl<CONV_TYPE extends IConversationBCModel, MSG_TYPE extends IMessageBCModel> extends AbstractC1100190ecw {
    public final PigeonChannelBC<CONV_TYPE, MSG_TYPE> LIZ;
    public volatile long LIZIZ;
    public final Object LIZJ;
    public final Lazy LIZLLL;

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final List<IMParticipant> getOtherParticipants() {
        return LIZIZ();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final IMessageDataSource<CONV_TYPE, MSG_TYPE> createMessageDataSource() {
        return new MessageDataSourceBC(this.LIZ, getProxyClient(), getConversation());
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final String getBizConversationId() {
        return getConversation().getConversationId();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final String getConversationIdIMCloud() {
        return getConversation().getConversationId();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final long getConversationShortId() {
        return getConversation().getConversationShortId();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final long getUnreadCount() {
        return getConversation().getUnreadCount();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final PigeonMessageBCConvImpl getLastMessage() {
        IMProxyClient proxyClient = getProxyClient();
        IMProxyMessage lastMessage = getConversation().getLastMessage();
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        if (lastMessage == null) {
            return null;
        }
        return new PigeonMessageBCConvImpl(proxyClient, lastMessage);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final String getBizStatus() {
        IMProxyConversationSubInfo conversationSubInfo = getConversation().getConversationSubInfo();
        if (conversationSubInfo != null) {
            return conversationSubInfo.getBizStatus();
        }
        return null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final String getConGroupId() {
        String str;
        C1100350edC c1100350edC = (C1100350edC) this.LIZLLL.getValue();
        if (c1100350edC == null || (str = c1100350edC.LIZJ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final String getPigeonBizType() {
        String str;
        C1100350edC c1100350edC = (C1100350edC) this.LIZLLL.getValue();
        if (c1100350edC == null || (str = c1100350edC.LIZLLL) == null || str.length() == 0) {
            return getKvFromConversationAndMessage("PIGEON_BIZ_TYPE");
        }
        return str;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final String getPigeonShopId() {
        String str;
        C1100350edC c1100350edC = (C1100350edC) this.LIZLLL.getValue();
        if (c1100350edC == null || (str = c1100350edC.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final String getPigeonUserId() {
        String str;
        C1100350edC c1100350edC = (C1100350edC) this.LIZLLL.getValue();
        if (c1100350edC == null || (str = c1100350edC.LIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation
    public final Map<String, String> getSourceExt() {
        Map<String, String> extra;
        IMProxyConversationSubInfo conversationSubInfo = getConversation().getConversationSubInfo();
        if (conversationSubInfo == null || (extra = conversationSubInfo.getExtra()) == null) {
            Map<String, String> coreInfoExt = getConversation().getCoreInfoExt();
            if (coreInfoExt == null) {
                return MapsKt__MapsKt.emptyMap();
            }
            return coreInfoExt;
        }
        return extra;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final String getTalkId() {
        String string;
        IMProxyConversationSubInfo conversationSubInfo = getConversation().getConversationSubInfo();
        if (conversationSubInfo == null || (string = Long.valueOf(conversationSubInfo.getShortId()).toString()) == null) {
            return getKvFromConversationAndMessage("talk_id");
        }
        return string;
    }

    public final void LIZJ() {
        long jLIZ = this.LIZ.LIZIZ.LIZ("", getBizConversationId(), "", "", false);
        synchronized (this.LIZJ) {
            if (this.LIZIZ < jLIZ) {
                this.LIZIZ = jLIZ;
            }
        }
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final IMParticipant getBuyer() {
        Object next;
        Iterator<T> it = LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((IMParticipant) next).getBizRole(), "Buyer")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (IMParticipant) next;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMConversationBCConvImpl(bizConversationIdentifier=");
        sb.append(this.LIZLLL.getValue());
        sb.append(") parent=");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public final List<IMParticipant> LIZIZ() {
        Object objCreateFailure;
        List<IMProxyMember> memberList;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<IMProxyMember> memberList2 = getConversation().getMemberList();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(memberList2, 10));
            Iterator<T> it = memberList2.iterator();
            while (it.hasNext()) {
                arrayList.add(C1100250ed2.LIZ((IMProxyMember) it.next(), getBizConversationId()));
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                IMParticipant iMParticipant = (IMParticipant) it2.next();
                linkedHashMap.put(iMParticipant.getUid(), iMParticipant);
            }
            IMProxyConversationSubInfo conversationSubInfo = getConversation().getConversationSubInfo();
            if (conversationSubInfo != null && (memberList = conversationSubInfo.getMemberList()) != null) {
                for (IMProxyMember iMProxyMember : memberList) {
                    IMParticipant iMParticipant2 = (IMParticipant) linkedHashMap.get(String.valueOf(iMProxyMember.getUid()));
                    if (iMParticipant2 == null || !Intrinsics.areEqual(iMParticipant2.getBizRole(), iMProxyMember.getBizRole())) {
                        linkedHashMap.put(String.valueOf(iMProxyMember.getUid()), C1100250ed2.LIZ(iMProxyMember, getBizConversationId()));
                    }
                }
            }
            objCreateFailure = CollectionsKt___CollectionsKt.toList(linkedHashMap.values());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.eco.pig.conv.mo.im.PigeonConversationBCConvImpl", "getParticipants", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        List<IMParticipant> list = (List) objCreateFailure;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final IMParticipant getLastServer() {
        List<IMProxyMember> memberList;
        Object next;
        C1100260ed3 c1100260ed3LIZ;
        IMProxyConversationSubInfo conversationSubInfo = getConversation().getConversationSubInfo();
        Object obj = null;
        if (conversationSubInfo != null && (memberList = conversationSubInfo.getMemberList()) != null) {
            Iterator<T> it = memberList.iterator();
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
            if (iMProxyMember != null && (c1100260ed3LIZ = C1100250ed2.LIZ(iMProxyMember, getBizConversationId())) != null) {
                return c1100260ed3LIZ;
            }
        }
        String originExtValue = getOriginExtValue("lastest_cid");
        if (originExtValue.length() == 0) {
            return null;
        }
        Iterator<T> it2 = LIZIZ().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (Intrinsics.areEqual(((IMParticipant) next2).getUid(), originExtValue)) {
                obj = next2;
                break;
            }
        }
        IMParticipant iMParticipant = (IMParticipant) obj;
        if (iMParticipant == null) {
            return new C1100260ed3(getConversationType(), null, originExtValue, getBizConversationId(), getBizConversationId(), "", "", "");
        }
        return iMParticipant;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final boolean isCurrentConversation() {
        UserLoginResult userInfo;
        String pigeonId;
        Long longOrNull;
        Long longOrNull2;
        Object next;
        boolean z = true;
        if (this.LIZ.isForCMode()) {
            IMProxyConversationSubInfo conversationSubInfo = getConversation().getConversationSubInfo();
            if (conversationSubInfo != null) {
                if (conversationSubInfo.getStatus() == 0) {
                    return true;
                }
                return false;
            }
            return !Intrinsics.areEqual(getOriginExtValue("parent_close_status"), ProfileManager.VERSION);
        }
        IMProxyConversationSubInfo conversationSubInfo2 = getConversation().getConversationSubInfo();
        if (conversationSubInfo2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getBizConversationId());
            sb.append(" isCurrentConversation: false, subInfo is Null");
            PigeonLogger.ii("PigeonConversationBCConvImpl#isCurrentConversation", StringBuilderCache.release(sb));
            return false;
        }
        PigeonSessionInfo pigeonSessionInfoInvoke = this.LIZ.getSessionInfoGetter().invoke();
        Long lValueOf = null;
        if (pigeonSessionInfoInvoke != null && (userInfo = pigeonSessionInfoInvoke.getUserInfo()) != null && (pigeonId = userInfo.getPigeonId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(pigeonId)) != null) {
            String str = conversationSubInfo2.getExtra().get("fusion_cid");
            if (str != null) {
                longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
            } else {
                longOrNull2 = null;
            }
            Iterator<T> it = conversationSubInfo2.getMemberList().iterator();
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
            }
            if (lValueOf == null && longOrNull2 == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(getBizConversationId());
                sb2.append(" isCurrentConversation: false, currentId is ");
                sb2.append(lValueOf);
                sb2.append(", fusionCid is ");
                sb2.append(longOrNull2);
                PigeonLogger.ii("PigeonConversationBCConvImpl#isCurrentConversation", StringBuilderCache.release(sb2));
                return false;
            }
            if ((!Intrinsics.areEqual(lValueOf, longOrNull) && !Intrinsics.areEqual(longOrNull2, longOrNull)) || conversationSubInfo2.getStatus() != 0) {
                z = false;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(getBizConversationId());
            sb3.append(" isCurrentConversation: ");
            sb3.append(z);
            sb3.append(", currentId is ");
            sb3.append(lValueOf);
            sb3.append(", uid is ");
            sb3.append(longOrNull);
            sb3.append(", fusionCid is ");
            sb3.append(longOrNull2);
            sb3.append(", subInfoStatus is ");
            sb3.append(conversationSubInfo2.getStatus());
            PigeonLogger.ii("PigeonConversationBCConvImpl#isCurrentConversation", StringBuilderCache.release(sb3));
            return z;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(getBizConversationId());
        sb4.append(" isCurrentConversation: false, uid is NULL");
        PigeonLogger.ii("PigeonConversationBCConvImpl#isCurrentConversation", StringBuilderCache.release(sb4));
        return false;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final void reloadWithModel(IMProxyConversation proxyConv) {
        Intrinsics.checkNotNullParameter(proxyConv, "proxyConv");
        super.reloadWithModel(proxyConv);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final void queryReadIndex(boolean z) {
        getProxyClient().getConvReadInfoHelper().updateNetReadInfo(CollectionsKt__CollectionsJVMKt.listOf(getConversation().getConversationId()), "Pigeon_IMConversationBCConvImpl_QueryReadIndex");
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final void markConversationRead(IMessageModel iMessageModel) {
        if (iMessageModel != null) {
            getProxyClient().createConversationModel(getBizConversationId()).markConversationRead(Long.valueOf(iMessageModel.getIndexInConversation()));
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        getProxyClient().createConversationModel(getBizConversationId()).markConversationRead(null);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final boolean isMessageRead(IMessageModel imMessage) {
        Intrinsics.checkNotNullParameter(imMessage, "imMessage");
        boolean zIsSelf = imMessage.isSelf();
        boolean z = !this.LIZ.isForCMode();
        if (zIsSelf || (z && imMessage.getSenderRole() != 1)) {
            if (this.LIZ.isForCMode()) {
                if (CollectionsKt___CollectionsKt.contains(imMessage.getReadUidList(), StringsKt__StringNumberConversionsKt.toLongOrNull(getPigeonShopId()))) {
                    return true;
                }
                LIZJ();
                if (this.LIZIZ + 1000 >= imMessage.LIZJ()) {
                    return true;
                }
                return false;
            }
            if (CollectionsKt___CollectionsKt.contains(imMessage.getReadUidList(), StringsKt__StringNumberConversionsKt.toLongOrNull(getPigeonUserId()))) {
                if (this.LIZIZ < imMessage.LIZJ()) {
                    this.LIZ.LIZIZ.LIZJ(imMessage.LIZJ(), imMessage.getBizConversationId(), imMessage.getBizConversationId(), imMessage.getPigeonBizType(), true);
                    LIZJ();
                }
                return true;
            }
            LIZJ();
            if (this.LIZIZ + 1000 >= imMessage.LIZJ()) {
                return true;
            }
            return false;
        }
        if (getConversation().getReadIndex() >= imMessage.getIndexInConversation()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PigeonConversationBCConvImpl(PigeonChannelBC<CONV_TYPE, MSG_TYPE> pigeonChannelBC, IMProxyClient proxyClient, IMProxyConversation conversation) {
        super(proxyClient, conversation);
        Intrinsics.checkNotNullParameter(pigeonChannelBC, "pigeonChannelBC");
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.LIZ = pigeonChannelBC;
        this.LIZJ = new Object();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25((PigeonConversationBCConvImpl) this, 108));
    }
}
