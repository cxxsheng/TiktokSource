package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20366014fn;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.exp.ImSdkDeleteConversationOptAB;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.utils.DeleteConversationUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DeleteConversationCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20366014fn {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteConversationCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean g3(final String str) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        boolean zDeleteConversation = true;
        if (!TextUtils.isEmpty(str)) {
            final Conversation conversationI3 = getIMConversationDaoReadDelegate().i3(str);
            if (conversationI3 == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("deleteThread thread is null, threadId=");
                sb.append(str);
                logi(StringBuilderCache.release(sb));
            } else {
                zDeleteConversation = getIMConversationDaoDelegate().deleteConversation(str);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("deleteThread threadId=");
                sb2.append(str);
                sb2.append(", result=");
                sb2.append(zDeleteConversation);
                logi(StringBuilderCache.release(sb2));
                if (zDeleteConversation) {
                    getConversationListModel().w3(conversationI3.getConversationId());
                    getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.DeleteConversationCmdProcessor$deleteThread$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.getConversationListModel().r3(conversationI3, true);
                            this.a.getObserverUtils().onClearMessage(str, true);
                        }
                    });
                    return zDeleteConversation;
                }
                if (!this.imSdkContext.isPigeon()) {
                    if (getIMConversationDaoDelegate().getConversation(str) == null) {
                        z = true;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("deleteThread failed threadId=");
                    sb3.append(str);
                    sb3.append(", realResult=");
                    sb3.append(z);
                    logi(StringBuilderCache.release(sb3));
                    return z;
                }
            }
        }
        return zDeleteConversation;
    }

    @Override // X.InterfaceC20366014fn
    public final FutureResult LJJIJ(int i, final CommandMessage cmdMsg, MessageBody msgBody) {
        long jMax;
        boolean zG3;
        final Conversation conversation;
        boolean zSoftDeleteConversation;
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        Intrinsics.checkNotNullParameter(cmdMsg, "cmdMsg");
        if (cmdMsg.LJJIJIIJIL == 2) {
            try {
                getObserverUtils().k3(getConvertUtils().y3(null, msgBody, ""), cmdMsg, i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.pro13.us.cm.processors.DeleteConversationCmdProcessor", "pr", "java/lang/Exception", ProfileManager.VERSION);
                loge("Exception when callback biz handle DELETE_CONVERSATION " + Log.getStackTraceString(e));
            }
        }
        if (!this.imSdkContext.isPigeon() && cmdMsg.LJIJI > 0) {
            final String str = cmdMsg.LIZJ;
            final Conversation conversationK3 = getIMConversationDaoReadDelegate().k3(str);
            if (conversationK3 == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("softDeleteConversation but conversation null, cid:");
                sb.append(str);
                loge(StringBuilderCache.release(sb));
                FutureResult futureResult = new FutureResult();
                futureResult.LIZ(new CmdResult(true, false, ""));
                return futureResult;
            }
            writeKvDB("softDeleteConversation", DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.DeleteConversationCmdProcessor$softDeleteConversation$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return Boolean.valueOf(this.a.getIMConversationKvDaoDelegate().insertOrUpdateKV(str, "a:soft_deleted", ProfileManager.VERSION));
                }
            }, null);
            long jMax2 = cmdMsg.LJIIJ;
            if (!this.imSdkContext.isPigeon()) {
                jMax2 = (long) Math.max(jMax2, Math.max(getSPUtils().F3(str), conversationK3.getMinIndex()));
                if (jMax2 != cmdMsg.LJIIJ) {
                    getIMPerfMonitor().o3(cmdMsg.LJIIJ, jMax2, str);
                }
            }
            long maxOrderIndex = getIMMsgDaoDelegate().getMaxOrderIndex(str, jMax2);
            if (getIMClient().getOptions().delConversationJudgeIndex && jMax2 > ImSdkSlowDbOpCostLimitSettings.DEFAULT && conversationK3.getLastMessageIndex() > jMax2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("index illegal, cid:");
                sb2.append(str);
                sb2.append(", localMaxIndex:");
                sb2.append(conversationK3.getLastMessageIndex());
                sb2.append(", maxIndex:");
                sb2.append(cmdMsg.LJIIJ);
                logi(StringBuilderCache.release(sb2));
                if (!ConversationExtUtilKt.LJIILIIL(conversationK3) || conversationK3.isMember()) {
                    conversationK3.setMinIndex(jMax2);
                    getSPUtils().J4(jMax2, str);
                    conversationK3.setMinIndexV2(cmdMsg.LJIIJJI);
                    getSPUtils().G4(maxOrderIndex, str);
                }
                final Map<String, String> localExt = conversationK3.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("s:conv_wait_info", ProfileManager.VERSION);
                localExt.remove("a:local_visible_min_order_index");
                localExt.put("a:local_visible_min_order_index", String.valueOf(maxOrderIndex));
                zSoftDeleteConversation = getIMConversationDaoDelegate().updateConversationMinIndexAndLocalExt(conversationK3);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("softDeleteConversation index illegal result=");
                sb3.append(zSoftDeleteConversation);
                sb3.append(", conversationId=");
                sb3.append(str);
                logi(StringBuilderCache.release(sb3));
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.DeleteConversationCmdProcessor$softDeleteConversation$2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Conversation conversation2 = this.a.getConversationListModel().getConversation(str);
                        if (conversation2 == null) {
                            conversation2 = conversationK3;
                        } else {
                            conversation2.setMinIndex(conversationK3.getMinIndex());
                            conversation2.setMinIndexV2(conversationK3.getMinIndexV2());
                            conversation2.setLocalExt(localExt);
                        }
                        ConversationListModel conversationListModel = this.a.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.withConversation(conversation2);
                        builder.LIZ.LIZJ = true;
                        builder.withOldReason(2);
                        builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                        builder.from("deleteConversation");
                        conversationListModel.k1(builder.build());
                    }
                });
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("softDeleteConversation cid:");
                sb4.append(str);
                logi(StringBuilderCache.release(sb4));
                if (!ConversationExtUtilKt.LJIILIIL(conversationK3) || conversationK3.isMember()) {
                    conversationK3.setMinIndex(jMax2);
                    getSPUtils().J4(jMax2, str);
                    conversationK3.setMinIndexV2(cmdMsg.LJIIJJI);
                    getSPUtils().G4(maxOrderIndex, str);
                }
                if (getCommonUtil().l3() && !conversationK3.isStranger()) {
                    HashMap map = new HashMap();
                    map.put("a:local_visible_min_order_index", String.valueOf(maxOrderIndex));
                    conversationK3.setLocalExt(map);
                    zSoftDeleteConversation = getIMConversationDaoDelegate().markSoftDeleteConversation(conversationK3);
                } else {
                    zSoftDeleteConversation = getIMConversationDaoDelegate().softDeleteConversation(str);
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("softDeleteConversation result=");
                sb5.append(zSoftDeleteConversation);
                sb5.append(", conversationId=");
                sb5.append(str);
                logi(StringBuilderCache.release(sb5));
                if (zSoftDeleteConversation) {
                    getConversationListModel().w3(conversationK3.getConversationId());
                    getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.DeleteConversationCmdProcessor$softDeleteConversation$3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.getConversationListModel().r3(conversationK3, true);
                            this.a.getObserverUtils().onClearMessage(str, true);
                        }
                    });
                }
                ConversationSubInfo subInfo = conversationK3.getSubInfo();
                if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                    getDelayTaskWrapperManager().a.r3(cmdMsg.LIZIZ, str);
                    if (subInfo != null) {
                        getDelayTaskWrapperManager().b.j3(conversationK3.getInboxType(), Long.valueOf(subInfo.getShortId()));
                    }
                } else {
                    getWaitChecker().s3(cmdMsg.LIZIZ, str);
                    if (subInfo != null) {
                        getWaitChecker().t3(conversationK3.getInboxType(), Long.valueOf(subInfo.getShortId()));
                    }
                }
            }
            getIMPerfMonitor().l3(str, String.valueOf(getConversationModelMultiInstanceExt().getUidFromConversationId(str)), zSoftDeleteConversation);
            if (zSoftDeleteConversation) {
                FutureResult futureResult2 = new FutureResult();
                futureResult2.LIZ(new CmdResult(true, false, ""));
                return futureResult2;
            }
            FutureResult futureResult3 = new FutureResult();
            CmdResult cmdResult = new CmdResult(false, false, "");
            cmdResult.LIZJ = "soft delete conv fail";
            futureResult3.LIZ(cmdResult);
            return futureResult3;
        }
        final String str2 = cmdMsg.LIZJ;
        final Conversation conversationK32 = getIMConversationDaoReadDelegate().k3(str2);
        if (conversationK32 == null) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("deleteConversation but conversation null, cid:");
            sb6.append(str2);
            loge(StringBuilderCache.release(sb6));
            FutureResult futureResult4 = new FutureResult();
            futureResult4.LIZ(new CmdResult(true, false, ""));
            return futureResult4;
        }
        if (!this.imSdkContext.isPigeon()) {
            jMax = (long) Math.max(cmdMsg.LJIIJ, Math.max(getSPUtils().F3(str2), conversationK32.getMinIndex()));
            if (jMax != cmdMsg.LJIIJ) {
                getIMPerfMonitor().o3(cmdMsg.LJIIJ, jMax, str2);
            }
        } else {
            jMax = cmdMsg.LJIIJ;
        }
        List<String> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        if (ImSupportThreadSettings.LIZ(this.imSdkContext) && conversationK32.isGroupChat() && !ImSdkDeleteConversationOptAB.LIZIZ(this.imSdkContext)) {
            listEmptyList = getIMConversationDaoDelegate().LJIIJ(conversationK32.getConversationShortId());
        }
        if ((!getIMClient().getOptions().delConversationJudgeIndex || jMax <= ImSdkSlowDbOpCostLimitSettings.DEFAULT || conversationK32.getLastMessageIndex() <= jMax) && cmdMsg.LJJIJIIJIL != 2) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("cid:");
            sb7.append(str2);
            logi(StringBuilderCache.release(sb7));
            if (getCommonUtil().l3() && !conversationK32.isStranger()) {
                zG3 = ((DeleteConversationUtil) getInstance(DeleteConversationUtil.class)).p3(conversationK32, jMax, true);
            } else {
                zG3 = ((DeleteConversationUtil) getInstance(DeleteConversationUtil.class)).g3(conversationK32, jMax, true);
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("delete conversation result ");
            sb8.append(zG3);
            sb8.append(" conversation ");
            sb8.append(str2);
            logi(StringBuilderCache.release(sb8));
            if (zG3) {
                if (!ConversationExtUtilKt.LJIILIIL(conversationK32) || conversationK32.isMember()) {
                    getSPUtils().J4(jMax, str2);
                }
                getConversationListModel().w3(conversationK32.getConversationId());
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.DeleteConversationCmdProcessor$deleteConversation$2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.getConversationListModel().r3(conversationK32, true);
                        this.a.getObserverUtils().onClearMessage(str2, true);
                    }
                });
            }
            ConversationSubInfo subInfo2 = conversationK32.getSubInfo();
            if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                getDelayTaskWrapperManager().a.r3(cmdMsg.LIZIZ, str2);
                if (subInfo2 != null) {
                    getDelayTaskWrapperManager().b.j3(conversationK32.getInboxType(), Long.valueOf(subInfo2.getShortId()));
                }
            } else {
                getWaitChecker().s3(cmdMsg.LIZIZ, str2);
                if (subInfo2 != null) {
                    getWaitChecker().t3(conversationK32.getInboxType(), Long.valueOf(subInfo2.getShortId()));
                }
            }
        } else {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("index illegal, cid:");
            sb9.append(str2);
            sb9.append(", localMaxIndex:");
            sb9.append(conversationK32.getLastMessageIndex());
            sb9.append(", maxIndex:");
            sb9.append(cmdMsg.LJIIJ);
            logi(StringBuilderCache.release(sb9));
            zG3 = ((DeleteConversationUtil) getInstance(DeleteConversationUtil.class)).k3(conversationK32, jMax);
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("delete msg, delete conversation result ");
            sb10.append(zG3);
            sb10.append(" conversation ");
            sb10.append(str2);
            logi(StringBuilderCache.release(sb10));
            if (!zG3) {
                zG3 = !getIMMsgDaoDelegate().hasMsgWhenOrderLessMinIndex(str2, jMax);
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("delete msg, delete conversation result, check result ");
                sb11.append(zG3);
                sb11.append(" conversation ");
                sb11.append(str2);
                logi(StringBuilderCache.release(sb11));
            }
            if (zG3) {
                if (!ConversationExtUtilKt.LJIILIIL(conversationK32) || conversationK32.isMember()) {
                    conversationK32.setMinIndex(jMax);
                    getSPUtils().J4(jMax, str2);
                    conversationK32.setMinIndexV2(cmdMsg.LJIIJJI);
                }
                final Map<String, String> localExt2 = conversationK32.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
                localExt2.remove("a:s_un_read_red_packet_msg");
                getIMConversationDaoDelegate().updateConversationMinIndexAndLocalExt(conversationK32);
                if (cmdMsg.LJJIJIIJIL == 2) {
                    InterfaceC20366014fn interfaceC20366014fn = getCmdMsgProcessorProvider().d.get(1);
                    Intrinsics.checkNotNull(interfaceC20366014fn, "null cannot be cast to non-null type com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.MarkConversationReadCmdProcessor");
                    ((MarkConversationReadCmdProcessor) interfaceC20366014fn).h3(cmdMsg);
                    conversation = getIMConversationDaoDelegate().getConversation(conversationK32.getConversationId());
                } else {
                    localExt2.put("s:conv_wait_info", ProfileManager.VERSION);
                    conversation = null;
                }
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.DeleteConversationCmdProcessor$deleteConversation$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Conversation conversation2 = this.a.getConversationListModel().getConversation(str2);
                        if (conversation2 == null) {
                            conversation2 = conversationK32;
                        } else {
                            conversation2.setMinIndex(conversationK32.getMinIndex());
                            conversation2.setMinIndexV2(conversationK32.getMinIndexV2());
                            conversation2.setLocalExt(localExt2);
                        }
                        if (cmdMsg.LJJIJIIJIL == 2) {
                            Conversation conversation3 = conversation;
                            if (conversation3 != null) {
                                conversation2.setLastMessage(conversation3.getLastMessage());
                                conversation2.setLastHintMessage(conversation.getLastHintMessage());
                            } else {
                                conversation2.setLastMessage(null);
                                conversation2.setLastHintMessage(null);
                            }
                            this.a.getObserverUtils().onClearMessage(str2, true);
                        }
                        ConversationListModel conversationListModel = this.a.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.withConversation(conversation2);
                        builder.LIZ.LIZJ = true;
                        builder.withOldReason(2);
                        builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                        builder.from("deleteConversation");
                        conversationListModel.k1(builder.build());
                    }
                });
            }
        }
        if (!zG3) {
            if (getIMConversationDaoDelegate().getConversation(cmdMsg.LIZJ) == null) {
                zG3 = true;
            } else {
                zG3 = false;
            }
            logi("DeleteConversationCmdProcessor DELETE_CONVERSATION ， reprocess result " + zG3);
        }
        for (String str3 : listEmptyList) {
            if (zG3 && g3(str3)) {
                zG3 = true;
            } else {
                zG3 = false;
            }
        }
        if (zG3) {
            FutureResult futureResult5 = new FutureResult();
            futureResult5.LIZ(new CmdResult(true, false, ""));
            return futureResult5;
        }
        FutureResult futureResult6 = new FutureResult();
        CmdResult cmdResult2 = new CmdResult(false, false, "");
        cmdResult2.LIZJ = "delete conv fail";
        futureResult6.LIZ(cmdResult2);
        return futureResult6;
    }
}
