package com.bytedance.im.core.internal.link.handler;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.GetMsgByUserHandler;
import com.bytedance.im.core.internal.link.handler.notify.NewMsgNotifyHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.notify.utils.OldMixSyncUpdateConversationUtils;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.ReceiverMsgMetricsModel;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationUnreadCountInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.ClientMetricType;
import com.bytedance.im.core.proto.ConversationBadgeCountInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessagesPerUserRequestBody;
import com.bytedance.im.core.proto.MessagesPerUserResponseBody;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.repair.RepairManager;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.stranger.StrangerManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class GetMsgByUserHandler extends IMBaseHandler {
    public final int d;
    public int e;
    public int f;
    public boolean g;
    public long h;
    public RequestItem i;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I3() {
        /*
            r11 = this;
            boolean r0 = r11.g
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.String r0 = "GetMsgByUserHandler recordExceptionWhileSaveMsg"
            r11.logi(r0)
            com.bytedance.im.core.internal.utils.SPUtils r1 = r11.getSPUtils()
            int r0 = r11.d
            long r3 = r1.q3(r0)
            com.bytedance.im.core.internal.utils.SPUtils r9 = r11.getSPUtils()
            int r1 = r11.d
            java.lang.String r0 = "error_cursor"
            java.lang.String r10 = r9.e4(r1, r0)
            com.bytedance.im.core.dependency.ISP r1 = r9.a
            r0 = 0
            java.lang.String r1 = r1.getString(r10, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            r7 = 2
            r6 = 1
            if (r0 != 0) goto Lbf
            java.lang.String r0 = ":"
            java.lang.String[] r2 = r1.split(r0)
            int r0 = r2.length
            if (r0 != r7) goto Lbf
            com.bytedance.im.core.internal.utils.CommonUtil r1 = r9.getCommonUtil()
            r8 = 0
            r0 = r2[r8]
            long r0 = r1.getLong(r0)
            com.bytedance.im.core.internal.utils.CommonUtil r5 = r9.getCommonUtil()
            r2 = r2[r6]
            int r8 = r5.getInt(r2, r8)
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "IMSDK_SPUtils key:"
            r5.append(r2)
            r5.append(r10)
            java.lang.String r2 = ", cursor:"
            r5.append(r2)
            r5.append(r0)
            java.lang.String r2 = ", count:"
            r5.append(r2)
            r5.append(r8)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            r9.logi(r2)
            android.util.Pair r5 = new android.util.Pair
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r5.<init>(r1, r0)
            java.lang.Object r0 = r5.first
            java.lang.Long r0 = (java.lang.Long) r0
            long r1 = r0.longValue()
            java.lang.Object r0 = r5.second
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r5 = r0.intValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L9d
            com.bytedance.im.core.internal.utils.SPUtils r1 = r11.getSPUtils()
            int r0 = r11.d
            r1.x4(r0, r6, r3)
        L9a:
            r11.g = r6
            return
        L9d:
            if (r5 != r7) goto Lb3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "GetMsgByUserHandler cursor always fail, skip: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r11.loge(r0)
            return
        Lb3:
            com.bytedance.im.core.internal.utils.SPUtils r2 = r11.getSPUtils()
            int r1 = r11.d
            int r0 = r5 + 1
            r2.x4(r1, r0, r3)
            goto L9a
        Lbf:
            com.bytedance.im.core.internal.utils.SPUtils r1 = r11.getSPUtils()
            int r0 = r11.d
            r1.x4(r0, r6, r3)
            goto L9a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.GetMsgByUserHandler.I3():void");
    }

    public final void F3(boolean z) {
        SystemClock.uptimeMillis();
        if (this.e == 0) {
            getObserverUtils().i3(this.d);
        }
        getObserverUtils().l3(false, z);
        SystemClock.uptimeMillis();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.messages_per_user_body != null) {
            return true;
        }
        return false;
    }

    public final void L3(int i) {
        boolean z;
        if (this.e != 8) {
            getIMClient().getBridge().onPullMsg(this.d, i);
        }
        ObserverUtils observerUtils = getObserverUtils();
        boolean z2 = true;
        if (i == 0) {
            z = true;
        } else {
            z = false;
            if (i != 5) {
            }
            observerUtils.l3(z, z2);
        }
        z2 = false;
        observerUtils.l3(z, z2);
    }

    public final void G3(int i) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("by user, reason = ");
        sb.append(i);
        sb.append(" stack:");
        sb.append(Log.getStackTraceString(new Exception()));
        logd("im_msg_puller", StringBuilderCache.release(sb));
        if (i != 9 && this.imSdkContext.LJIIZILJ().i3() != 0) {
            IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_invalid_msg_pull";
            teaEventMonitorBuilder.LIZ(3, "msg_source");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(iMPerfMonitor.imSdkContext.LJIIZILJ().i3()), "link_mode");
            if (iMPerfMonitor.imSdkContext.LJIIZILJ().b) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            teaEventMonitorBuilder.LIZ(str, "is_migrate");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "pull_reason");
            teaEventMonitorBuilder.LIZLLL();
        }
        SystemClock.uptimeMillis();
        H3(i, getSPUtils().q3(this.d));
    }

    public GetMsgByUserHandler(IMSdkContext iMSdkContext, int i) {
        super(IMCMD.GET_MESSAGES_BY_USER.getValue(), iMSdkContext);
        this.g = false;
        this.h = 0L;
        this.i = null;
        this.d = i;
    }

    public final void H3(int i, long j) {
        SystemClock.uptimeMillis();
        if (!getTaskCheckerManager().c.LIZJ(Integer.valueOf(this.d)) && !getTaskCheckerManager().f.LIZJ(Integer.valueOf(this.d))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GetMsgByUserHandler pull, reason:");
            sb.append(i);
            sb.append(", inbox:");
            sb.append(this.d);
            sb.append(", cursor:");
            sb.append(j);
            logi(StringBuilderCache.release(sb));
            if (i != 1) {
                this.f = i;
            }
            this.e = i;
            if (i != 1) {
                L3(i);
            }
            getTaskCheckerManager().c.LIZ(Integer.valueOf(this.d));
            MessagesPerUserRequestBody.Builder builder = new MessagesPerUserRequestBody.Builder();
            builder.cursor(Long.valueOf(j));
            if (this.e == 8) {
                builder.interval(Long.valueOf(getRepairManager().h3()));
            }
            if (this.e == 0 && getIMClient().getBridge().isNewUser()) {
                builder.new_user(1);
            }
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.messages_per_user_body(builder.build());
            B3(this.d, builder2.build(), new Object[0]);
            SystemClock.uptimeMillis();
            SystemClock.uptimeMillis();
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("GetMsgByUserHandler pull, reason:");
        sb2.append(i);
        sb2.append(", inbox:");
        sb2.append(this.d);
        sb2.append(", already doing, return");
        logi(StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        boolean z;
        Long l;
        TransmitHandler transmitHandler;
        Integer numValueOf;
        SystemClock.uptimeMillis();
        this.i = requestItem;
        SystemClock.uptimeMillis();
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetMsgByUserHandler handleResponse, seqId:");
        sb.append(requestItem.a);
        sb.append(", success:");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        if (z) {
            this.h = System.currentTimeMillis();
            final MessagesPerUserResponseBody messagesPerUserResponseBody = requestItem.e.body.messages_per_user_body;
            List<MessageBody> list = messagesPerUserResponseBody.messages;
            if (list != null && list.size() > 0) {
                SystemClock.uptimeMillis();
                final long j = requestItem.a;
                final long jUptimeMillis = SystemClock.uptimeMillis();
                final List<MessageBody> list2 = messagesPerUserResponseBody.messages;
                final Boolean bool = messagesPerUserResponseBody.has_more;
                Long l2 = messagesPerUserResponseBody.next_cursor;
                Long l3 = messagesPerUserResponseBody.next_conversation_version;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("GetMsgByUserHandler saveMsg, messages:");
                if (list2 == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(list2.size());
                }
                sb2.append(numValueOf);
                sb2.append(", hasMore:");
                sb2.append(bool);
                sb2.append(", nextCursor:");
                sb2.append(l2);
                sb2.append(", nextVersion:");
                sb2.append(l3);
                sb2.append(", seqId:");
                sb2.append(j);
                logi(StringBuilderCache.release(sb2));
                DbTaskParams dbTaskParams = new DbTaskParams("GetMsgByUserHandler_saveMsg", DbType.MSG, DbAction.WRITE, DbExePriority.HIGH, new ITaskRunnable() { // from class: X.14lM
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        GetMsgByUserHandler getMsgByUserHandler = this.a;
                        long j2 = j;
                        MessagesPerUserResponseBody messagesPerUserResponseBody2 = messagesPerUserResponseBody;
                        List<MessageBody> list3 = list2;
                        getMsgByUserHandler.getClass();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("GetMsgByUserHandler saveMsg, Task onRun, seqId:");
                        sb3.append(j2);
                        getMsgByUserHandler.logi(StringBuilderCache.release(sb3));
                        HashMap map = new HashMap();
                        ArrayList arrayList = new ArrayList();
                        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
                        try {
                            try {
                                iSQLiteDatabaseStartTransaction = getMsgByUserHandler.getIMDBProxy().startTransaction("GetMsgByUserHandler.saveMsg(List)");
                                getMsgByUserHandler.K3(list3, map, arrayList);
                                getMsgByUserHandler.J3(messagesPerUserResponseBody2, map);
                                getMsgByUserHandler.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "GetMsgByUserHandler.saveMsg(List)", true);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.get22", "prres1", "java/lang/Exception", ProfileManager.VERSION);
                                getMsgByUserHandler.loge("GetMsgByUserHandler saveMsg error", e);
                                getMsgByUserHandler.I3();
                                getMsgByUserHandler.getIMPerfMonitor().V3(3, e);
                                HashMap map2 = new HashMap();
                                map2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                getMsgByUserHandler.getReportManager().h3(ClientMetricType.COUNTER, "mix_link_msg_handle_fail", map2);
                                getMsgByUserHandler.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "GetMsgByUserHandler.saveMsg(List)", false);
                            }
                            if (!getMsgByUserHandler.g) {
                                getMsgByUserHandler.getSPUtils().v4(getMsgByUserHandler.d, messagesPerUserResponseBody2.next_cursor.longValue());
                                long jJ2 = getMsgByUserHandler.getSPUtils().j2(getMsgByUserHandler.d);
                                Long l4 = messagesPerUserResponseBody2.next_conversation_version;
                                if (l4 != null && l4.longValue() > jJ2) {
                                    getMsgByUserHandler.getSPUtils().M4(getMsgByUserHandler.d, messagesPerUserResponseBody2.next_conversation_version.longValue());
                                } else {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("GetMsgByUserHandler updateCursor version invalid, local:");
                                    sb4.append(jJ2);
                                    sb4.append(", next:");
                                    sb4.append(messagesPerUserResponseBody2.next_conversation_version);
                                    getMsgByUserHandler.loge(StringBuilderCache.release(sb4));
                                }
                                long jL3 = getMsgByUserHandler.getSPUtils().l3(getMsgByUserHandler.d);
                                Long l5 = messagesPerUserResponseBody2.next_cmd_index;
                                if (l5 != null && l5.longValue() > jL3) {
                                    getMsgByUserHandler.getSPUtils().LLIZ(getMsgByUserHandler.d, messagesPerUserResponseBody2.next_cmd_index.longValue());
                                } else {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("GetMsgByUserHandler updateCursor cmd_index invalid, local:");
                                    sb5.append(jL3);
                                    sb5.append(", next:");
                                    sb5.append(messagesPerUserResponseBody2.next_cmd_index);
                                    getMsgByUserHandler.loge(StringBuilderCache.release(sb5));
                                    return map;
                                }
                            }
                            return map;
                        } catch (Throwable th) {
                            getMsgByUserHandler.getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "GetMsgByUserHandler.saveMsg(List)", false);
                            throw th;
                        }
                    }
                });
                dbTaskParams.LJFF = new ITaskCallback(jUptimeMillis, j, bool) { // from class: X.14lK
                    public final /* synthetic */ long b;
                    public final /* synthetic */ Boolean c;

                    {
                        this.b = j;
                        this.c = bool;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:81:0x023c  */
                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LLIIJI(java.lang.Object r18) {
                        /*
                            Method dump skipped, instructions count: 579
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C20400314lK.LLIIJI(java.lang.Object):void");
                    }
                };
                dbTaskParams.LJI = getExecutorFactory().LLLLLLLLL();
                executeDB(dbTaskParams);
            } else if (!messagesPerUserResponseBody.has_more.booleanValue()) {
                SystemClock.uptimeMillis();
                F3(true);
            }
            SystemClock.uptimeMillis();
            if (this.e == 8 && (l = messagesPerUserResponseBody.next_interval) != null) {
                if (l.longValue() > 0) {
                    RepairManager repairManager = getRepairManager();
                    repairManager.g = messagesPerUserResponseBody.next_interval.longValue();
                    Runnable runnable2 = repairManager.f;
                    if (runnable2 != null && (transmitHandler = repairManager.e) != null) {
                        QmiHandler.removeCallbacks2(transmitHandler, runnable2);
                        repairManager.e.postDelayed(repairManager.f, repairManager.h3() * 1000);
                    }
                } else {
                    getRepairManager().m3();
                }
            }
            getTaskCheckerManager().c.LIZLLL(Integer.valueOf(this.d));
            SystemClock.uptimeMillis();
            if (messagesPerUserResponseBody.has_more.booleanValue()) {
                H3(1, messagesPerUserResponseBody.next_cursor.longValue());
                return;
            }
            SystemClock.uptimeMillis();
            L3(5);
            IMMonitor.LJI(requestItem, true).LIZ();
            this.imSdkContext.LJIIZILJ().g3();
            SystemClock.uptimeMillis();
            return;
        }
        getTaskCheckerManager().c.LIZLLL(Integer.valueOf(this.d));
        E3(this.d, 2);
        L3(7);
        IMMonitor.LJI(requestItem, false).LIZ();
        IMError.LIZ(requestItem);
        F3(false);
    }

    public final void J3(MessagesPerUserResponseBody messagesPerUserResponseBody, Map<String, List<Message>> map) throws Throwable {
        int badgeCount;
        SystemClock.uptimeMillis();
        HashMap map2 = new HashMap();
        List<ConversationBadgeCountInfo> list = messagesPerUserResponseBody.conversation_badge_count;
        if (list != null) {
            for (ConversationBadgeCountInfo conversationBadgeCountInfo : list) {
                if (conversationBadgeCountInfo != null && !TextUtils.isEmpty(conversationBadgeCountInfo.conversation_id) && conversationBadgeCountInfo.badge_count != null) {
                    map2.put(conversationBadgeCountInfo.conversation_id, conversationBadgeCountInfo);
                }
            }
        }
        HashMap map3 = (HashMap) map;
        for (String str : map3.keySet()) {
            List list2 = (List) map3.get(str);
            if (!CollectionUtils.LIZ(list2)) {
                Message message = (Message) list2.get(list2.size() - 1);
                Conversation conversation = getIMConversationDaoDelegate().getConversation(str);
                getIMConversationDaoReadDelegate().n3(conversation, message, null, -1L);
                int iIntValue = 0;
                if (conversation != null) {
                    if (!conversation.isWaitingInfo() && (conversation.isReadBadgeCountUpdated() || !getSPUtils().isEverUseRecentLink())) {
                        conversation.getUnreadCount();
                        ConversationBadgeCountInfo conversationBadgeCountInfo2 = (ConversationBadgeCountInfo) map2.get(str);
                        if (conversationBadgeCountInfo2 != null) {
                            badgeCount = conversationBadgeCountInfo2.badge_count.intValue();
                        } else {
                            badgeCount = conversation.getBadgeCount();
                        }
                        NewMsgNotifyHandlerMultiInstanceExt newMsgNotifyHandlerMultiInstanceExt = getNewMsgNotifyHandlerMultiInstanceExt();
                        Integer numValueOf = Integer.valueOf(badgeCount);
                        newMsgNotifyHandlerMultiInstanceExt.getClass();
                        MultiInstanceBaseObject multiInstanceBaseObject = (MultiInstanceBaseObject) newMsgNotifyHandlerMultiInstanceExt.getInstance(OldMixSyncUpdateConversationUtils.class);
                        long jJ3 = multiInstanceBaseObject.getMessageUtils().j3(message);
                        if (jJ3 > conversation.getUpdatedTime()) {
                            conversation.setUpdatedTime(jJ3);
                        }
                        if (message.getSvrStatus() != 1 && conversation.getLastMessageIndex() <= message.getIndex()) {
                            multiInstanceBaseObject.getMessageUtils().getClass();
                            conversation.setLastMessageIndex(MessageUtils.n3(message));
                        } else {
                            multiInstanceBaseObject.logi("OldMixSyncUpdateConversationUtilsisUpdateLastMsg:false, svrStatus not enable or index check failed. ");
                        }
                        multiInstanceBaseObject.getMessageUtils().getClass();
                        conversation.setMaxIndexV2(Math.max(MessageUtils.o3(message), conversation.getMaxIndexV2()));
                        if (numValueOf == null) {
                            numValueOf = 0;
                        }
                        conversation.setBadgeCount(Math.max(numValueOf.intValue(), conversation.getBadgeCount()));
                        ConversationUnreadCountInfo.Factory factory = ConversationUnreadCountInfo.LIZIZ;
                        String conversationId = conversation.getConversationId();
                        factory.getClass();
                        ConversationUnreadCountInfo conversationUnreadCountInfoLIZ = ConversationUnreadCountInfo.Factory.LIZ(conversationId, null);
                        if (conversationUnreadCountInfoLIZ != null) {
                            conversation.setConvUnreadCountInfo(conversationUnreadCountInfoLIZ);
                        }
                        if (multiInstanceBaseObject.getConversationListModel().isConversationForeground(conversation.getConversationId())) {
                            conversation.setReadIndex(conversation.getLastMessageIndex());
                            conversation.setReadIndexV2(conversation.getMaxIndexV2());
                            conversation.setReadBadgeCount(conversation.getBadgeCount());
                            conversation.setUnreadCount(0L);
                            if (conversation.getConvUnreadCountInfo() != null) {
                                conversation.getConvUnreadCountInfo().LIZ();
                            }
                        } else {
                            conversation.setUnreadCount(multiInstanceBaseObject.getIMConversationDaoDelegate().computeUnreadCount(conversation));
                        }
                        boolean zUpdateConversationWhenRecvMsg = multiInstanceBaseObject.getIMConversationDaoDelegate().updateConversationWhenRecvMsg(conversation, false, false, false);
                        multiInstanceBaseObject.getIMConversationUnreadCountDaoDelegate().LJJJJIZL(conversation);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(conversation.getConversationId());
                        sb.append(", result:");
                        sb.append(zUpdateConversationWhenRecvMsg);
                        multiInstanceBaseObject.logi("OldMixSyncUpdateConversationUtilssyncUpdateConversation, id:", StringBuilderCache.release(sb));
                        if (zUpdateConversationWhenRecvMsg) {
                            Conversation conversation2 = multiInstanceBaseObject.getConversationListModel().getConversation(conversation.getConversationId());
                            if (conversation2 != null) {
                                conversation.setDraftContent(conversation2.getDraftContent());
                                conversation.setDraftTime(conversation2.getDraftTime());
                            }
                            multiInstanceBaseObject.getConversationListModel().z3(conversation, "syncUpdateConversation");
                        }
                        if (conversation.isStranger()) {
                            StrangerManager strangerManager = multiInstanceBaseObject.getStrangerManager();
                            int inboxType = conversation.getInboxType();
                            String conversationId2 = conversation.getConversationId();
                            strangerManager.j3(inboxType, conversation.getConversationType(), conversation.getConversationShortId(), null, conversationId2);
                        }
                        conversation.getUnreadCount();
                    }
                } else if (message != null) {
                    ConversationBadgeCountInfo conversationBadgeCountInfo3 = (ConversationBadgeCountInfo) map2.get(str);
                    if (conversationBadgeCountInfo3 != null) {
                        iIntValue = conversationBadgeCountInfo3.badge_count.intValue();
                    }
                    if (getIMClient().getOptions().optOfflineMsgPullCost) {
                        BuildConversationParams$Builder buildConversationParams$Builder = new BuildConversationParams$Builder();
                        buildConversationParams$Builder.LIZ = this.d;
                        String conversationId3 = message.getConversationId();
                        Intrinsics.checkNotNullParameter(conversationId3, "conversationId");
                        buildConversationParams$Builder.LIZIZ = conversationId3;
                        buildConversationParams$Builder.LIZJ = message.getConversationShortId();
                        buildConversationParams$Builder.LIZLLL = message.getConversationType();
                        buildConversationParams$Builder.LJFF = iIntValue;
                        buildConversationParams$Builder.LJ = message.getCreatedAt();
                        buildConversationParams$Builder.LJI = message;
                        buildConversationParams$Builder.LJIIJ = null;
                        getGetConversationInfoHandlerMultiInstanceExt().l3(new BuildConversationParams$Builder$build$1(buildConversationParams$Builder));
                    } else {
                        BuildConversationParams$Builder buildConversationParams$Builder2 = new BuildConversationParams$Builder();
                        buildConversationParams$Builder2.LIZ = this.d;
                        String conversationId4 = message.getConversationId();
                        Intrinsics.checkNotNullParameter(conversationId4, "conversationId");
                        buildConversationParams$Builder2.LIZIZ = conversationId4;
                        buildConversationParams$Builder2.LIZJ = message.getConversationShortId();
                        buildConversationParams$Builder2.LIZLLL = message.getConversationType();
                        buildConversationParams$Builder2.LJFF = iIntValue;
                        buildConversationParams$Builder2.LJ = message.getCreatedAt();
                        buildConversationParams$Builder2.LJIIJ = null;
                        getGetConversationInfoHandlerMultiInstanceExt().l3(new BuildConversationParams$Builder$build$1(buildConversationParams$Builder2));
                    }
                }
                if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                    getDelayTaskWrapperManager().a.l3(this.d, message);
                } else {
                    getWaitChecker().i3(this.d, message);
                }
            }
        }
        SystemClock.uptimeMillis();
    }

    public final void K3(List<MessageBody> list, Map<String, List<Message>> map, List<Message> list2) throws JSONException {
        Message message;
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (MessageBody messageBody : list) {
            getCommandMessageHandler().z3(messageBody);
            getStrangerManager().getClass();
            if (StrangerManager.l3(messageBody)) {
                getStrangerManager().k3(this.d, messageBody);
            } else {
                String str = messageBody.conversation_id;
                SaveMsgResult saveMsgResultP3 = getNewMsgNotifyHandlerMultiInstanceExt().p3(this.d, messageBody, false, new Pair<>("s:msg_get_by_pull", String.valueOf(System.currentTimeMillis())), 3);
                if (saveMsgResultP3 != null && (message = saveMsgResultP3.message) != null) {
                    if (saveMsgResultP3.LIZ && !saveMsgResultP3.LIZIZ && !message.invalid()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("GetMsgByUserHandler saveMsg new msg failed, uuid:");
                        sb.append(message.getUuid());
                        sb.append(", svrId:");
                        sb.append(message.getMsgId());
                        loge(StringBuilderCache.release(sb));
                        I3();
                    }
                    HashMap map2 = (HashMap) map;
                    if (map2.containsKey(str)) {
                        ((List) map2.get(str)).add(message);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(message);
                        map2.put(str, arrayList);
                    }
                    ((ArrayList) list2).add(saveMsgResultP3.message);
                    if (this.f != 0) {
                        ReceiverMsgMetricsModel receiverMsgMetricsModelG3 = this.imSdkContext.LJIJJ().g3(message.getMsgId());
                        receiverMsgMetricsModelG3.LIZIZ = message.getCreatedAt();
                        receiverMsgMetricsModelG3.LIZLLL = this.h;
                        receiverMsgMetricsModelG3.LJII = this.f;
                        receiverMsgMetricsModelG3.LIZJ = message.getCreatedAt();
                        receiverMsgMetricsModelG3.LJ = receiverMsgMetricsModelG3.LIZLLL - receiverMsgMetricsModelG3.LIZIZ;
                        receiverMsgMetricsModelG3.LJIIIIZZ = false;
                        receiverMsgMetricsModelG3.LJIIIZ = this.i.LJLLI();
                    }
                }
            }
        }
        ((HashMap) map).size();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", SystemClock.uptimeMillis() - jUptimeMillis);
            jSONObject.put("msg_count", list.size());
            jSONObject.put("msg_source", 3);
            IMMonitor.LIZJ(this.imSdkContext, "im_save_msg_list_duration", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.get22", "samsli", "java/lang/Exception", ProfileManager.VERSION);
        }
        SystemClock.uptimeMillis();
    }
}
