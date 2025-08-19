package com.ss.android.ecom.pigeon.conv.model.impl;

import X.C1100060ecj;
import X.C1100350edC;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.api.conversation.IMConversationCoreInfo;
import com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant;
import com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelGroup;
import com.ss.android.ecom.pigeon.conv.model.AbsConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationCoreInfo;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageReadStatusModel;
import com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource;
import com.ss.android.ecom.pigeon.message.model.AbsMessage;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import com.ss.android.ecom.pigeon.message.model.impl.PigeonGroupMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PigeonGroupConversation extends AbsConversation {
    public final PigeonChannelGroup LIZ;
    public final Lazy LIZIZ;

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public IMessageDataSource<PigeonGroupConversation, PigeonGroupMessage> createMessageDataSource() {
        return new C1100060ecj(this.LIZ, getProxyClient(), getConversation());
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation
    public final Map<String, String> getSourceExt() {
        Map<String, String> coreInfoExt = getConversation().getCoreInfoExt();
        if (coreInfoExt == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return coreInfoExt;
    }

    public final boolean isConversationDissolved() {
        return getConversation().isConversationDissolved();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public String getConGroupId() {
        String str;
        C1100350edC c1100350edC = (C1100350edC) this.LIZIZ.getValue();
        if (c1100350edC == null || (str = c1100350edC.LIZJ) == null) {
            return "";
        }
        return str;
    }

    public final String getIdempotentId() {
        String str = getSourceExt().get("group_chat_idempotent_id");
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public PigeonGroupMessage getLastMessage() {
        IMProxyClient proxyClient = getProxyClient();
        IMProxyMessage lastMessage = getConversation().getLastMessage();
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        if (lastMessage == null) {
            return null;
        }
        return new PigeonGroupMessage(proxyClient, lastMessage);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public String getPigeonBizType() {
        String str;
        C1100350edC c1100350edC = (C1100350edC) this.LIZIZ.getValue();
        if (c1100350edC == null || (str = c1100350edC.LIZLLL) == null || str.length() == 0) {
            return getKvFromConversationAndMessage("PIGEON_BIZ_TYPE");
        }
        return str;
    }

    public final boolean isOneToOne() {
        String str = getSourceExt().get("is_one_to_one");
        if (str == null) {
            str = "";
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonGroupConversation(");
        sb.append(super.toString());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IMConversationCoreInfo getIMConversationCoreInfo() {
        IMProxyConversationCoreInfo conversationCoreInfo = getConversation().getConversationCoreInfo();
        final String conversationName = conversationCoreInfo.getConversationName();
        final String conversationAvatarUrl = conversationCoreInfo.getConversationAvatarUrl();
        final int conversationMemberCount = conversationCoreInfo.getConversationMemberCount();
        final long ownerId = conversationCoreInfo.getOwnerId();
        final String notice = conversationCoreInfo.getNotice();
        return new IMConversationCoreInfo(conversationName, conversationAvatarUrl, conversationMemberCount, ownerId, notice) { // from class: X.0edB
            public final String LIZ;
            public final String LIZIZ;
            public final int LIZJ;
            public final long LIZLLL;
            public final String LJ;

            @Override // com.ss.android.ecom.pigeon.base.api.conversation.IMConversationCoreInfo
            public final String getAvatarUrl() {
                return this.LIZIZ;
            }

            @Override // com.ss.android.ecom.pigeon.base.api.conversation.IMConversationCoreInfo
            public final int getMemberCount() {
                return this.LIZJ;
            }

            @Override // com.ss.android.ecom.pigeon.base.api.conversation.IMConversationCoreInfo
            public final String getName() {
                return this.LIZ;
            }

            @Override // com.ss.android.ecom.pigeon.base.api.conversation.IMConversationCoreInfo
            public final String getNotice() {
                return this.LJ;
            }

            @Override // com.ss.android.ecom.pigeon.base.api.conversation.IMConversationCoreInfo
            public final long getOwnerId() {
                return this.LIZLLL;
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMConversationCoreInfoImpl(name='");
                sb.append(this.LIZ);
                sb.append("', avatarUrl='");
                sb.append(this.LIZIZ);
                sb.append("', memberCount='");
                sb.append(this.LIZJ);
                sb.append("', ownerId='");
                sb.append(this.LIZLLL);
                sb.append(", notice=");
                sb.append(this.LJ);
                sb.append("')");
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(conversationName, "name");
                Intrinsics.checkNotNullParameter(conversationAvatarUrl, "avatarUrl");
                Intrinsics.checkNotNullParameter(notice, "notice");
                this.LIZ = conversationName;
                this.LIZIZ = conversationAvatarUrl;
                this.LIZJ = conversationMemberCount;
                this.LIZLLL = ownerId;
                this.LJ = notice;
            }
        };
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final void reloadWithModel(IMProxyConversation proxyConv) {
        Intrinsics.checkNotNullParameter(proxyConv, "proxyConv");
        super.reloadWithModel(proxyConv);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void queryMemberList(final IOperationCallback<? super List<? extends IMParticipant>> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        getConversation().queryMemberList(new IMProxyCallback<List<? extends IMProxyMember>>() { // from class: X.0ed0
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onFailure(IMProxyError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                IOperationCallback<List<? extends IMParticipant>> iOperationCallback = callback;
                PigeonError.Companion.getClass();
                iOperationCallback.onFail(PigeonError.Companion.LIZJ(error));
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onSuccess(List<? extends IMProxyMember> list) {
                List<? extends IMProxyMember> result = list;
                Intrinsics.checkNotNullParameter(result, "result");
                IOperationCallback<List<? extends IMParticipant>> iOperationCallback = callback;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(result, 10));
                for (IMProxyMember iMProxyMember : result) {
                    String strValueOf = String.valueOf(iMProxyMember.getUid());
                    String conversationId = iMProxyMember.getConversationId();
                    String conversationId2 = iMProxyMember.getConversationId();
                    arrayList.add(new C1100260ed3(iMProxyMember.getConversationType(), Integer.valueOf(iMProxyMember.getRoleId()), strValueOf, conversationId, conversationId2, iMProxyMember.getBizRole(), iMProxyMember.getAlias(), iMProxyMember.getGroupSymbol()));
                }
                iOperationCallback.onSuccess(arrayList);
            }
        });
    }

    public final boolean isMessageReadByAnyone(PigeonGroupMessage imMessage) {
        Intrinsics.checkNotNullParameter(imMessage, "imMessage");
        if (imMessage.isSelf()) {
            IMProxyMessageReadStatusModel msgReadInfo = getProxyClient().getConvReadInfoHelper().getMsgReadInfo(imMessage.LIZIZ);
            if (msgReadInfo != null && msgReadInfo.getReadCount() > 0) {
                return true;
            }
            return false;
        }
        if (getConversation().getReadIndex() >= imMessage.getIndexInConversation()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public void markConversationRead(IMessageModel iMessageModel) {
        if (iMessageModel != null) {
            getProxyClient().createConversationModel(getConversationIdIMCloud()).markConversationRead(Long.valueOf(iMessageModel.getIndexInConversation()));
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        getProxyClient().createConversationModel(getConversationIdIMCloud()).markConversationRead(null);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.AbsConversation, com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final boolean isMessageRead(IMessageModel imMessage) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(imMessage, "imMessage");
        if (imMessage.isSelf()) {
            if (isOneToOne()) {
                IMProxyMessageReadStatusModel msgReadInfo = getProxyClient().getConvReadInfoHelper().getMsgReadInfo(((AbsMessage) imMessage).LIZIZ);
                if (msgReadInfo != null && (numValueOf = Integer.valueOf(msgReadInfo.getReadCount())) != null && numValueOf.intValue() > 0) {
                    return true;
                }
                return false;
            }
            IMProxyMessageReadStatusModel msgReadInfo2 = getProxyClient().getConvReadInfoHelper().getMsgReadInfo(((AbsMessage) imMessage).LIZIZ);
            if (msgReadInfo2 != null && msgReadInfo2.getReadCount() > 0) {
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
    public PigeonGroupConversation(PigeonChannelGroup pigeonChannelGroup, IMProxyClient proxyClient, IMProxyConversation proxyConversation) {
        super(proxyClient, proxyConversation);
        Intrinsics.checkNotNullParameter(pigeonChannelGroup, "pigeonChannelGroup");
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(proxyConversation, "proxyConversation");
        this.LIZ = pigeonChannelGroup;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 109));
    }
}
