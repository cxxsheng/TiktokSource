package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20357814eT;
import X.InterfaceC20366014fn;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.client.mi.AbstractMultiInstanceObject;
import com.bytedance.im.core.exp.ImGroupMemberVersionExp;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.link.handler.bean.MemberVersionContinueCheck;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.GroupMemberHelper;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.ParticipantDiffInfo;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BlockCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20357814eT {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC20357814eT
    public final FutureResult LJJIJ(int i, CommandMessage commandMessage, final MessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        if (commandMessage == null) {
            commandMessage = (CommandMessage) GsonProtectorUtils.fromJson(GsonUtil.getGson(), msgBody.content, CommandMessage.class);
        }
        Intrinsics.checkNotNull(commandMessage);
        final FutureResult futureResult = new FutureResult();
        try {
            if (ImGroupMemberVersionExp.LIZ(this.imSdkContext) && commandMessage.LJJIIJ == 1 && commandMessage.LJJI != null) {
                return g3(i, commandMessage, msgBody);
            }
            logi("conversationInfoF handle block start");
            IMConversationDaoReadDelegate iMConversationDaoReadDelegate = getIMConversationDaoReadDelegate();
            String str = msgBody.conversation_id;
            Integer conversation_type = msgBody.conversation_type;
            Intrinsics.checkNotNullExpressionValue(conversation_type, "conversation_type");
            conversation_type.intValue();
            Conversation conversationK3 = iMConversationDaoReadDelegate.k3(str);
            if (conversationK3 != null && conversationK3.getCoreInfo() != null) {
                logi("conversationInfoF addWaitConversation");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MESSAGE_TYPE_BLOCK_COMMAND|");
                sb.append(UUID.randomUUID());
                final String strRelease = StringBuilderCache.release(sb);
                getCmdMsgIntegrityManager().p3(strRelease);
                IRequestListener<Conversation> iRequestListener = new IRequestListener<Conversation>(strRelease, futureResult, msgBody) { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.BlockCmdProcessor$handleBlock$callback$1
                    public final /* synthetic */ String b;
                    public final /* synthetic */ FutureResult<CmdResult> c;

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        BlockCmdProcessor blockCmdProcessor = this.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.b);
                        sb2.append("handleBlock get conversation info failed ");
                        sb2.append(error);
                        blockCmdProcessor.logw(StringBuilderCache.release(sb2));
                        FutureResult<CmdResult> futureResult2 = this.c;
                        CmdResult cmdResult = new CmdResult(false, false, "");
                        cmdResult.LIZIZ = true;
                        String string = error.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        cmdResult.LIZ(string);
                        futureResult2.LIZ(cmdResult);
                        this.a.getCmdMsgIntegrityManager().o3(this.b, false);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation) {
                        Conversation conversation2 = conversation;
                        if (conversation2 != null) {
                            BlockCmdProcessor blockCmdProcessor = this.a;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(this.b);
                            sb2.append(" handleBlock conversation ");
                            sb2.append(conversation2.getConversationId());
                            sb2.append(" call back success from ");
                            blockCmdProcessor.logi(StringBuilderCache.release(sb2));
                        } else {
                            BlockCmdProcessor blockCmdProcessor2 = this.a;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(this.b);
                            sb3.append(" handleBlock call back success from ");
                            blockCmdProcessor2.logi(StringBuilderCache.release(sb3));
                        }
                        FutureResult<CmdResult> futureResult2 = this.c;
                        CmdResult cmdResult = new CmdResult(true, false, "");
                        cmdResult.LIZIZ = true;
                        futureResult2.LIZ(cmdResult);
                        this.a.getCmdMsgIntegrityManager().o3(this.b, true);
                    }
                };
                if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                    getDelayTaskWrapperManager().a.k3(conversationK3.getInboxType(), 500L, iRequestListener, msgBody);
                    return futureResult;
                }
                getWaitChecker().j3(conversationK3.getInboxType(), msgBody, iRequestListener);
                return futureResult;
            }
            futureResult.LIZ(new CmdResult(true, false, ""));
            return futureResult;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.pro13.us.cm.processors.BlockCmdProcessor", "handleBlock", "java/lang/Exception", ProfileManager.VERSION);
            CmdResult cmdResult = new CmdResult(false, false, "");
            String stackTraceString = Log.getStackTraceString(e);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            cmdResult.LIZ(stackTraceString);
            futureResult.LIZ(cmdResult);
            loge("handle block", e);
            return futureResult;
        }
    }

    public final FutureResult g3(int i, CommandMessage commandMessage, MessageBody messageBody) throws NumberFormatException {
        boolean z;
        MemberVersionContinueCheck memberVersionContinueCheck;
        boolean z2;
        String str = messageBody.conversation_id;
        final Conversation conversationI3 = getIMConversationDaoReadDelegate().i3(str);
        if (conversationI3 == null) {
            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.Group_Member;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BlockCmdProcessorhandleBlockWithVersion conversation is null, conversationId=");
            sb.append(str);
            AbstractMultiInstanceObject.logI$default(this, imsdkModuleTag, StringBuilderCache.release(sb), null, 4, null);
            FutureResult futureResult = new FutureResult();
            futureResult.LIZ(new CmdResult(true, false, ""));
            return futureResult;
        }
        Long l = commandMessage.LJJI;
        Intrinsics.checkNotNull(l);
        long jLongValue = l.longValue();
        long jLIZLLL = ConversationExtUtilKt.LIZLLL(conversationI3, this.imSdkContext);
        boolean z3 = true;
        if (commandMessage.LJJII == 1) {
            z = true;
        } else {
            z = false;
        }
        ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.Group_Member;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BlockCmdProcessorhandleBlockWithVersion handle update member diff data start, conversationId=");
        sb2.append(str);
        sb2.append(", localVersion=");
        sb2.append(jLIZLLL);
        sb2.append(", serverVersion=");
        sb2.append(jLongValue);
        sb2.append(", useDiffData=");
        sb2.append(z);
        AbstractMultiInstanceObject.logI$default(this, imsdkModuleTag2, StringBuilderCache.release(sb2), null, 4, null);
        if (z && jLIZLLL >= 0) {
            if (isDebug() && !getSPUtils().a.getBoolean("is_member_version_continue", true)) {
                memberVersionContinueCheck = MemberVersionContinueCheck.PULL;
            } else if (jLongValue <= jLIZLLL) {
                memberVersionContinueCheck = MemberVersionContinueCheck.IGNORE;
            } else if (jLongValue == jLIZLLL + 1) {
                memberVersionContinueCheck = MemberVersionContinueCheck.CONTINUE;
            } else {
                memberVersionContinueCheck = MemberVersionContinueCheck.PULL;
            }
        } else {
            memberVersionContinueCheck = MemberVersionContinueCheck.PULL;
        }
        if (memberVersionContinueCheck == MemberVersionContinueCheck.CONTINUE) {
            final String conversationId = conversationI3.getConversationId();
            int conversationType = conversationI3.getConversationType();
            HashMap<Long, Member> first = getIMConversationMemberDaoDelegate().getMemberMap(conversationId).getFirst();
            IMSdkContext iMSdkContext = this.imSdkContext;
            Long l2 = commandMessage.LJJI;
            Intrinsics.checkNotNull(l2);
            ConversationExtUtilKt.LJIJJ(conversationI3, iMSdkContext, l2.longValue());
            FutureResult futureResult2 = new FutureResult();
            List<ParticipantDiffInfo> list = commandMessage.LJJ;
            if (!CollectionUtils.LIZ(list)) {
                getConvertUtils().getClass();
                List<? extends Member> listU3 = ConvertUtils.u3(conversationId, list, first);
                Intrinsics.checkNotNullExpressionValue(listU3, "convertMemberListWithDiffInfo(...)");
                if (!getIMConversationMemberDaoDelegate().insertOrUpdateMember(conversationId, conversationType, listU3, first)) {
                    loge("BlockCmdProcessorhandleUpdateMemberDiffData insert or update member failed");
                    CmdResult cmdResult = new CmdResult(false, false, "");
                    cmdResult.LIZJ = "insertOrUpdateMember fail";
                    futureResult2.LIZ(cmdResult);
                    return futureResult2;
                }
                for (Member member : listU3) {
                    if (member != null) {
                        first.put(Long.valueOf(member.getUid()), member);
                    }
                }
            }
            int memberCount = conversationI3.getMemberCount();
            int i2 = commandMessage.LJJIFFI;
            if (i2 > 0 && memberCount != i2) {
                z2 = true;
                conversationI3.setMemberCount(i2);
            } else {
                z2 = false;
            }
            List<Long> list2 = commandMessage.LJJIIJZLJL;
            if (list2 != null && list2.contains(Long.valueOf(getUid()))) {
                Member member2 = first.get(Long.valueOf(getUid()));
                if (member2 != null) {
                    conversationI3.setMember(member2);
                }
            } else {
                z3 = false;
            }
            if ((z2 || z3) && !getIMConversationDaoDelegate().LJJJJLI(conversationI3)) {
                loge("BlockCmdProcessorhandleUpdateMemberDiffData update conversation failed");
                CmdResult cmdResult2 = new CmdResult(false, false, "");
                cmdResult2.LIZJ = "updateConversationMemberInfo fail";
                futureResult2.LIZ(cmdResult2);
                return futureResult2;
            }
            IMSdkContext iMSdkContext2 = this.imSdkContext;
            Long l3 = commandMessage.LJJI;
            Intrinsics.checkNotNull(l3);
            ConversationExtUtilKt.LJIJ(conversationI3, iMSdkContext2, l3.longValue());
            GroupMemberHelper groupMemberHelper = getGroupMemberHelper();
            Collection<Member> collectionValues = first.values();
            groupMemberHelper.getClass();
            final List listL3 = GroupMemberHelper.l3(collectionValues);
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.BlockCmdProcessor$handleBlockWithDiff$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getConversationListModel().onLoadMember2(conversationId, listL3);
                    ConversationListModel conversationListModel = this.a.getConversationListModel();
                    UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                    builder.withConversation(conversationI3);
                    builder.withOldReason(7);
                    builder.withNewReason(IMEnum.ConversationChangeReason.MEMBER_CHANGE);
                    builder.from("handleUpdateMemberDiffData");
                    conversationListModel.k1(builder.build());
                }
            });
            futureResult2.LIZ(new CmdResult(true, false, ""));
            return futureResult2;
        }
        if (memberVersionContinueCheck == MemberVersionContinueCheck.PULL) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("MESSAGE_TYPE_BLOCK_COMMAND|");
            sb3.append(UUID.randomUUID());
            String strRelease = StringBuilderCache.release(sb3);
            InterfaceC20366014fn interfaceC20366014fn = getCmdMsgProcessorProvider().d.get(7);
            Intrinsics.checkNotNull(interfaceC20366014fn, "null cannot be cast to non-null type com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateGroupMemberCmdProcessor");
            return ((UpdateGroupMemberCmdProcessor) interfaceC20366014fn).g3(conversationI3, messageBody, strRelease, i);
        }
        FutureResult futureResult3 = new FutureResult();
        futureResult3.LIZ(new CmdResult(true, false, ""));
        return futureResult3;
    }
}
