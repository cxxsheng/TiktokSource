package com.bytedance.im.core.repair;

import X.C20363214fL;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.dependency.ISP;
import com.bytedance.im.core.exp.ImDbReconstructSettingSettings;
import com.bytedance.im.core.internal.link.handler.IMHandlerCenter;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IRepairManager;
import com.bytedance.im.core.model.LeakMsgRepairedRangeStore;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.RangeList;
import com.bytedance.im.core.model.WaitDelConversationManager;
import com.bytedance.im.core.proto.GetConversationsCheckInfoRequestBody;
import com.bytedance.im.core.proto.GetMessagesCheckInfoInConversationRequestBody;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.repair.RepairManager;
import com.bytedance.im.core.repair.handler.CheckConversationHandler;
import com.bytedance.im.core.repair.handler.CheckConversationMsgHandler;
import com.bytedance.im.core.repair.handler.CheckConversationMsgV2Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes37.dex */
public class RepairManager extends MultiInstanceBaseObject implements IRepairManager {
    public boolean a;
    public boolean b;
    public final boolean c;
    public int d;
    public final TransmitHandler e;
    public Runnable f;
    public long g;

    /* renamed from: com.bytedance.im.core.repair.RepairManager$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (RepairManager.this.isPigeon()) {
                if (!RepairManager.this.getBridge().interceptNoWsPullLink()) {
                    RepairManager.this.i3();
                    return;
                }
                return;
            }
            RepairManager.this.i3();
        }

        public AnonymousClass1() {
        }
    }

    public final long h3() {
        long j = this.g;
        if (j <= 0) {
            return getCloudConfig().getDefaultPollingMsgInterval();
        }
        return j;
    }

    public final void m3() {
        TransmitHandler transmitHandler;
        Runnable runnable = this.f;
        if (runnable != null && (transmitHandler = this.e) != null) {
            QmiHandler.removeCallbacks2(transmitHandler, runnable);
            this.f = null;
            this.g = 0L;
        }
    }

    @Override // com.bytedance.im.core.model.IRepairManager
    public final void cancelPollingMsg() {
        if ((getCloudConfig().isTriggerPollingMsgEnabled() || getCloudConfig().autoPollingWhenNoWs()) && this.f != null && !getCloudConfig().isAutoPollingMsgEnabled()) {
            m3();
        }
    }

    public final void i3() {
        int[] iArrC1 = getCommonUtil().c1();
        if (iArrC1 == null) {
            return;
        }
        for (int i : iArrC1) {
            IMHandlerCenter iMHandlerCenter = getIMHandlerCenter();
            GetUserMsgParams.Builder builder = new GetUserMsgParams.Builder(this.d);
            builder.withAll();
            builder.from("repair");
            iMHandlerCenter.getMessageByUser(i, builder.build());
        }
        TransmitHandler transmitHandler = this.e;
        if (transmitHandler != null) {
            transmitHandler.postDelayed(this.f, h3() * 1000);
        }
    }

    public final void k3() {
        logi("startRepairAfterInit()");
        if (getIMClient().getOptions().adjustConversationCheck) {
            final WaitDelConversationManager waitDelConversationManager = getWaitDelConversationManager();
            Runnable runnable = new Runnable() { // from class: com.bytedance.im.core.repair.RepairManager.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RepairManager.this.l3();
                }
            };
            waitDelConversationManager.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("waitForInitialRetry: retryingSize:");
            sb.append(((CopyOnWriteArrayList) waitDelConversationManager.d).size());
            waitDelConversationManager.loge(StringBuilderCache.release(sb));
            if (((CopyOnWriteArrayList) waitDelConversationManager.d).isEmpty()) {
                runnable.run();
                return;
            } else {
                waitDelConversationManager.e = runnable;
                waitDelConversationManager.executeDelay("WaitDelConversationManager_waitForInitialRetry", new ITaskRunnable() { // from class: X.14ml
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        WaitDelConversationManager waitDelConversationManager2 = waitDelConversationManager;
                        Runnable runnable2 = waitDelConversationManager2.e;
                        if (runnable2 != null) {
                            runnable2.run();
                            waitDelConversationManager2.e = null;
                        }
                        return null;
                    }
                }, new C20363214fL(), Math.min(((CopyOnWriteArrayList) waitDelConversationManager.d).size() * 5000, 20000L));
                return;
            }
        }
        l3();
    }

    @Override // com.bytedance.im.core.model.IRepairManager
    public final void startPollingMsg() {
        if (getSdkContext().getIIMSdkEnvService().isLogin()) {
            if (getCloudConfig().isTriggerPollingMsgEnabled() || getCloudConfig().autoPollingWhenNoWs()) {
                if (getCloudConfig().autoPollingWhenNoWs()) {
                    this.d = 13;
                } else {
                    this.d = 8;
                }
                if (this.f == null && this.e != null) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    this.f = anonymousClass1;
                    this.e.postDelayed(anonymousClass1, h3() * 1000);
                }
            }
        }
    }

    public final void l3() {
        if (!getIMClient().isLogin()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startRepairstartRepairAfterInitReal() CloudConfig.isRepairEnabled():");
        sb.append(getCloudConfig().isRepairEnabled());
        logi(StringBuilderCache.release(sb));
        if (getIMClient().isLogin() && getCloudConfig().isAutoPollingMsgEnabled() && this.f == null && this.e != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            this.f = anonymousClass1;
            this.e.postDelayed(anonymousClass1, h3() * 1000);
        }
        if (getCloudConfig().isRepairEnabled()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - getSPUtils().a.getLong("conversation_check_time", 0L) <= getCloudConfig().getConversationMsgRepairInterval()) {
                return;
            }
            getSPUtils().a.putLong("conversation_check_time", Long.valueOf(jCurrentTimeMillis));
            TransmitHandler transmitHandler = this.e;
            if (transmitHandler != null) {
                transmitHandler.postDelayed(new Runnable() { // from class: com.bytedance.im.core.repair.RepairManager.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int[] iArrC1 = RepairManager.this.getCommonUtil().c1();
                        if (iArrC1 == null) {
                            return;
                        }
                        for (int i : iArrC1) {
                            if (i == 2) {
                                RepairManager.this.getIMClient().getBusinessDepend().LIZ("checkConversation", "checkConversation");
                            }
                            CheckConversationHandler checkConversationHandler = new CheckConversationHandler(RepairManager.this.imSdkContext);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("CheckConversationHandler check inbox: ");
                            sb2.append(i);
                            checkConversationHandler.logi(StringBuilderCache.release(sb2));
                            GetConversationsCheckInfoRequestBody getConversationsCheckInfoRequestBodyBuild = new GetConversationsCheckInfoRequestBody.Builder().build();
                            RequestBody.Builder builder = new RequestBody.Builder();
                            builder.get_conversations_checkinfo_body(getConversationsCheckInfoRequestBodyBuild);
                            RequestBody requestBodyBuild = builder.build();
                            checkConversationHandler.d = System.currentTimeMillis();
                            checkConversationHandler.B3(i, requestBodyBuild, new Object[0]);
                        }
                    }
                }, 2000L);
            }
        }
    }

    /* renamed from: com.bytedance.im.core.repair.RepairManager$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ String a;
        public final /* synthetic */ Conversation b;

        @Override // java.lang.Runnable
        public final void run() {
            Conversation conversation;
            Conversation conversation2;
            long jCurrentTimeMillis = System.currentTimeMillis();
            SPUtils sPUtils = RepairManager.this.getSPUtils();
            String str = this.a;
            ISP isp = sPUtils.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_check_v2_time");
            if (jCurrentTimeMillis - isp.getLong(StringBuilderCache.release(sb), 0L) <= RepairManager.this.getCloudConfig().getConversationMsgRepairInterval()) {
                return;
            }
            if (RepairManager.this.getSPUtils().isEverUseRecentLink()) {
                if (RepairManager.this.getCloudConfig().getConversationMsgRepairStart() != 0) {
                    RepairManager.this.logi("recent mode but repair mode not 0");
                    return;
                }
                LeakMsgRepairedRangeStore leakMsgRepairedRangeStore = RepairManager.this.getLeakMsgRepairedRangeStore();
                RangeList rangeListCopy = leakMsgRepairedRangeStore.get(this.a).copy();
                leakMsgRepairedRangeStore.g3(this.a, rangeListCopy);
                long baseMsgIndexV2 = RepairManager.this.getSPUtils().getBaseMsgIndexV2();
                if (rangeListCopy.isRangeListNullOrEmpty()) {
                    if (this.b.getMaxIndexV2() > baseMsgIndexV2) {
                        RepairManager repairManager = RepairManager.this;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("cid:");
                        sb2.append(this.a);
                        sb2.append(", checkedRangeList empty but conv has valid indexV2:");
                        sb2.append(this.b.getMaxIndexV2());
                        sb2.append(", baseIndexV2:");
                        sb2.append(baseMsgIndexV2);
                        repairManager.logi(StringBuilderCache.release(sb2));
                        return;
                    }
                } else {
                    Range maxRange = rangeListCopy.getMaxRange();
                    long j = maxRange.start;
                    if (j > baseMsgIndexV2 && maxRange.end - j < RepairManager.this.getCloudConfig().getConversationMsgRepairCount()) {
                        RepairManager repairManager2 = RepairManager.this;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("cid:");
                        sb3.append(this.a);
                        sb3.append(", range not checked, rangeList:");
                        sb3.append(rangeListCopy);
                        sb3.append(", baseIndexV2:");
                        sb3.append(baseMsgIndexV2);
                        sb3.append(", count:");
                        sb3.append(RepairManager.this.getCloudConfig().getConversationMsgRepairCount());
                        repairManager2.logi(StringBuilderCache.release(sb3));
                        return;
                    }
                    long conversationMsgRepairCount = (maxRange.end - RepairManager.this.getCloudConfig().getConversationMsgRepairCount()) + 1;
                    long j2 = maxRange.end;
                    RepairManager repairManager3 = RepairManager.this;
                    DbType dbType = DbType.MSG;
                    DbExePriority dbExePriority = DbExePriority.LOW;
                    final String str2 = this.a;
                    long jMax = Math.max(conversationMsgRepairCount, ((Long) repairManager3.executeReadBlock("checkConversationMsg.getMinIndexV2", dbType, dbExePriority, -1L, new ITaskRunnable() { // from class: X.14jd
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            RepairManager.AnonymousClass3 anonymousClass3 = this.a;
                            return Long.valueOf(RepairManager.this.getIMMsgDaoDelegate().getMinIndexV2(str2));
                        }
                    })).longValue());
                    SPUtils sPUtils2 = RepairManager.this.getSPUtils();
                    String str3 = this.a;
                    ISP isp2 = sPUtils2.a;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str3);
                    sb4.append("_check_v2_time");
                    isp2.putLong(StringBuilderCache.release(sb4), Long.valueOf(jCurrentTimeMillis));
                    CheckConversationMsgV2Handler checkConversationMsgV2Handler = new CheckConversationMsgV2Handler(RepairManager.this.imSdkContext);
                    String str4 = this.a;
                    if (str4 != null && str4.length() != 0 && jMax >= checkConversationMsgV2Handler.getSPUtils().getBaseMsgIndexV2() && jMax <= j2 && (conversation2 = checkConversationMsgV2Handler.getConversationListModel().getConversation(str4)) != null) {
                        checkConversationMsgV2Handler.d = str4;
                        checkConversationMsgV2Handler.e = jMax;
                        checkConversationMsgV2Handler.f = j2;
                        int inboxType = conversation2.getInboxType();
                        GetMessagesCheckInfoInConversationRequestBody.Builder builder = new GetMessagesCheckInfoInConversationRequestBody.Builder();
                        builder.conversation_id(str4);
                        builder.conversation_short_id(Long.valueOf(conversation2.getConversationShortId()));
                        builder.conversation_type(Integer.valueOf(conversation2.getConversationType()));
                        builder.max_index_v2(Long.valueOf(j2));
                        builder.min_index_v2(Long.valueOf(jMax));
                        GetMessagesCheckInfoInConversationRequestBody getMessagesCheckInfoInConversationRequestBodyBuild = builder.build();
                        RequestBody.Builder builder2 = new RequestBody.Builder();
                        builder2.get_messages_checkinfo_in_conversation_body(getMessagesCheckInfoInConversationRequestBodyBuild);
                        checkConversationMsgV2Handler.B3(inboxType, builder2.build(), new Object[0]);
                        return;
                    }
                    return;
                }
            }
            SPUtils sPUtils3 = RepairManager.this.getSPUtils();
            String str5 = this.a;
            ISP isp3 = sPUtils3.a;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str5);
            sb5.append("_check_time");
            isp3.putLong(StringBuilderCache.release(sb5), Long.valueOf(jCurrentTimeMillis));
            RepairManager repairManager4 = RepairManager.this;
            DbType dbType2 = DbType.MSG;
            DbExePriority dbExePriority2 = DbExePriority.LOW;
            final String str6 = this.a;
            long jLongValue = ((Long) repairManager4.executeReadBlock("checkConversationMsg.getLegalOldestIndex", dbType2, dbExePriority2, -1L, new ITaskRunnable() { // from class: X.14je
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    RepairManager.AnonymousClass3 anonymousClass3 = this.a;
                    return Long.valueOf(RepairManager.this.getIMMsgDaoDelegate().getLegalOldestIndex(str6));
                }
            })).longValue();
            if (jLongValue <= 10000000) {
                RepairManager repairManager5 = RepairManager.this;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("cid:");
                sb6.append(this.a);
                sb6.append(", minIndex invalid:");
                sb6.append(jLongValue);
                repairManager5.logi(StringBuilderCache.release(sb6));
                return;
            }
            CheckConversationMsgHandler checkConversationMsgHandler = new CheckConversationMsgHandler(RepairManager.this.imSdkContext, false);
            String str7 = this.a;
            long conversationMsgRepairStart = RepairManager.this.getCloudConfig().getConversationMsgRepairStart();
            int conversationMsgRepairCount2 = RepairManager.this.getCloudConfig().getConversationMsgRepairCount();
            if (!TextUtils.isEmpty(str7) && (conversation = checkConversationMsgHandler.getConversationListModel().getConversation(str7)) != null) {
                checkConversationMsgHandler.d = conversationMsgRepairStart;
                checkConversationMsgHandler.e = jLongValue;
                int inboxType2 = conversation.getInboxType();
                GetMessagesCheckInfoInConversationRequestBody.Builder builder3 = new GetMessagesCheckInfoInConversationRequestBody.Builder();
                builder3.conversation_id(str7);
                builder3.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
                builder3.conversation_type(Integer.valueOf(conversation.getConversationType()));
                builder3.cursor_reverse_begin(Long.valueOf(conversationMsgRepairStart));
                builder3.cursor_reverse_end(Long.valueOf(jLongValue));
                builder3.expect_msg_total_count(Integer.valueOf(conversationMsgRepairCount2));
                GetMessagesCheckInfoInConversationRequestBody getMessagesCheckInfoInConversationRequestBodyBuild2 = builder3.build();
                RequestBody.Builder builder4 = new RequestBody.Builder();
                builder4.get_messages_checkinfo_in_conversation_body(getMessagesCheckInfoInConversationRequestBodyBuild2);
                checkConversationMsgHandler.B3(inboxType2, builder4.build(), str7);
            }
        }

        public AnonymousClass3(String str, Conversation conversation) {
            this.a = str;
            this.b = conversation;
        }
    }

    public RepairManager(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.d = 8;
        Looper looperI3 = getExecutorFactory().i3();
        if (looperI3 != null) {
            TransmitHandler transmitHandler = new TransmitHandler(looperI3);
            QmiHandler.setName2(transmitHandler, "RepairManager_<init>_mHandler");
            this.e = transmitHandler;
        }
        this.c = true;
    }

    public final void g3(String str) {
        Conversation conversation;
        if (!TextUtils.isEmpty(str) && getCloudConfig().isRepairEnabled() && !(!((ConcurrentSkipListSet) getTaskCheckerManager().c.LIZ).isEmpty()) && getObserverUtils().o && (conversation = getConversationListModel().getConversation(str)) != null && !conversation.isDissolved() && conversation.isMember()) {
            getExecutorFactory().LLIIIZ().execute(new AnonymousClass3(str, conversation));
        }
    }

    public final void j3(String str) {
        List<String> allowErrorList;
        this.b = false;
        if (!TextUtils.isEmpty(str) && (allowErrorList = ImDbReconstructSettingSettings.LIZ(this.imSdkContext).getAllowErrorList()) != null && allowErrorList.size() > 0) {
            Iterator<String> it = allowErrorList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (str.startsWith(it.next())) {
                    this.b = true;
                    break;
                }
            }
        }
        if (this.b) {
            SPUtils sPUtils = getSPUtils();
            sPUtils.a.putLong(sPUtils.f4("last_db_op_error_time"), Long.valueOf(SystemClock.uptimeMillis()));
        }
    }
}
