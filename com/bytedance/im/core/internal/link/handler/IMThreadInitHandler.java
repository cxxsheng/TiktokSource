package com.bytedance.im.core.internal.link.handler;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.ThreadMessageInitConfig;
import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.msg.ConversationThreadMessageProcessor;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.utils.KtUtils;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.ThreadReadVersionRangeManager;
import com.bytedance.im.core.model.ThreadVersionRangeManager;
import com.bytedance.im.core.proto.ConversationMessage;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageByInitResponseBody;
import com.bytedance.im.core.proto.Request;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.proto.ThreadMessageByInitRequestBody;
import com.bytedance.im.core.report.IMThreadInitMonitorInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMThreadInitHandler extends IMBaseHandler<Object> {
    public final int d;
    public volatile boolean e;
    public final ThreadMessageInitConfig f;
    public final boolean g;
    public final IMThreadInitMonitorInfo h;

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.HIGH, DbType.MSG);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMThreadInitHandler(inboxType=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (this.f.LIZLLL() && !this.g) {
            if (getCommonUtil().useHandlerExecutor(2)) {
                return ExecutorType.NORM_PRIORITY_SINGLE;
            }
            return null;
        }
        return ExecutorType.RECEIVE_MESSAGE_DB;
    }

    public final boolean G3() {
        if (this.h.LIZLLL < this.f.LIZ()) {
            IMThreadInitMonitorInfo iMThreadInitMonitorInfo = this.h;
            if (iMThreadInitMonitorInfo.LJII - iMThreadInitMonitorInfo.LJFF < this.f.LIZIZ()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void I3() {
        SPUtils sPUtils = getSPUtils();
        String strG4 = sPUtils.g4(this.d, "im_thread_init");
        boolean z = sPUtils.a.getBoolean(strG4, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils isImThreadInit key=");
        sb.append(strG4);
        sb.append(", value=");
        sb.append(z);
        sPUtils.logi(StringBuilderCache.release(sb));
        if (z && getSPUtils().x3(this.d) < 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initInner already initialized, return, inboxType=");
            sb2.append(this.d);
            logi("IMThreadInitHandler", StringBuilderCache.release(sb2));
            return;
        }
        this.h.LJFF = SystemClock.uptimeMillis();
        H3(getSPUtils().x3(this.d));
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        Response response;
        ResponseBody responseBody;
        if (requestItem != null && requestItem.p3() && (response = requestItem.e) != null && (responseBody = response.body) != null && responseBody.thread_message_by_init != null) {
            return true;
        }
        return false;
    }

    public final void F3(boolean z) {
        this.e = false;
        if (z) {
            IMHandlerCenter iMHandlerCenter = getIMHandlerCenter();
            int i = this.d;
            GetUserMsgParams.Builder builder = new GetUserMsgParams.Builder(14);
            builder.from("afterImThreadInit");
            builder.withThread();
            builder.withThreadRead();
            iMHandlerCenter.getMessageByUser(i, builder.build());
        }
    }

    public final void H3(long j) {
        boolean z;
        this.h.LJI = SystemClock.uptimeMillis();
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        ThreadMessageByInitRequestBody.Builder builder = new ThreadMessageByInitRequestBody.Builder();
        if (!z) {
            builder.thread_version(Long.valueOf(j));
        }
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.thread_message_by_init(builder.build());
        RequestBody requestBodyBuild = builder2.build();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get version=");
        sb.append(j);
        sb.append(", ");
        logi("IMThreadInitHandler", StringBuilderCache.release(sb));
        B3(this.d, requestBodyBuild, new Object[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMThreadInitHandler(IMSdkContext imSdkContext, int i) {
        ThreadMessageInitConfig threadMessageInitConfig;
        super(IMCMD.GET_THREAD_MESSAGE_BY_INIT.getValue(), imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.d = i;
        if (imSdkContext.isPigeon()) {
            threadMessageInitConfig = new ThreadMessageInitConfig(0, 0, UserPublishActiveness.INVALID_VALUE, Long.MAX_VALUE, false);
        } else {
            threadMessageInitConfig = new ThreadMessageInitConfig(50, 20, CameraPositionSearchWaitTime.DEFAULT, TimeUnit.MINUTES.toMillis(1L), true);
        }
        ABSettingsManager.LIZ.getClass();
        this.f = (ThreadMessageInitConfig) ABSettingsManager.LIZLLL(imSdkContext, "im_sdk_thread_msg_init_config", threadMessageInitConfig, true);
        this.g = true;
        this.h = new IMThreadInitMonitorInfo(false, 0, 0L, 0, 0, 0L, 0L, 0L, 0L, 0L, false, false, false, false, 0L, null, "");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem item, Runnable runnable) {
        ResponseBody responseBody;
        MessageByInitResponseBody messageByInitResponseBody;
        boolean zBooleanValue;
        long jLongValue;
        long jLongValue2;
        RequestBody requestBody;
        ThreadMessageByInitRequestBody threadMessageByInitRequestBody;
        Long l;
        Intrinsics.checkNotNullParameter(item, "item");
        boolean zZ3 = z3(item);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResponse seqId=");
        sb.append(item.a);
        sb.append(", isSuccess=");
        sb.append(zZ3);
        sb.append(", logId=");
        sb.append(item.LJLLI());
        logi("IMThreadInitHandler", StringBuilderCache.release(sb));
        IMThreadInitMonitorInfo iMThreadInitMonitorInfo = this.h;
        long jUptimeMillis = SystemClock.uptimeMillis();
        IMThreadInitMonitorInfo iMThreadInitMonitorInfo2 = this.h;
        iMThreadInitMonitorInfo.LJII = jUptimeMillis - iMThreadInitMonitorInfo2.LJI;
        boolean z = true;
        iMThreadInitMonitorInfo2.LIZIZ++;
        long jLongValue3 = -1;
        if (!zZ3) {
            Request request = item.d;
            if (request != null && (requestBody = request.body) != null && (threadMessageByInitRequestBody = requestBody.thread_message_by_init) != null && (l = threadMessageByInitRequestBody.thread_version) != null) {
                jLongValue3 = l.longValue();
            }
            getSPUtils().B4(this.d, jLongValue3);
            J3(item, false);
            return;
        }
        Response response = item.e;
        if (response != null && (responseBody = response.body) != null && (messageByInitResponseBody = responseBody.thread_message_by_init) != null) {
            Boolean bool = messageByInitResponseBody.has_more;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Long l2 = messageByInitResponseBody.next_init_version;
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = -1;
            }
            boolean zG3 = G3();
            this.h.LJIILIIL = zG3;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleResponse breakGetThread=");
            sb2.append(zG3);
            sb2.append(", hasMore=");
            sb2.append(zBooleanValue);
            sb2.append(", nextVersion=");
            sb2.append(jLongValue);
            logi("IMThreadInitHandler", StringBuilderCache.release(sb2));
            if (zBooleanValue && jLongValue > 0 && !zG3) {
                H3(jLongValue);
            }
            long j = item.a;
            String strLJLLI = item.LJLLI();
            if (strLJLLI == null) {
                strLJLLI = "";
            }
            long jLIZ = KtUtils.LIZ(item);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("inboxType=");
            sb3.append(this.d);
            sb3.append(", seqId=");
            sb3.append(j);
            sb3.append(", logId=");
            sb3.append(strLJLLI);
            logi("IMThreadInitHandler", StringBuilderCache.release(sb3));
            Long l3 = messageByInitResponseBody.version;
            if (l3 != null) {
                jLongValue2 = l3.longValue();
            } else {
                jLongValue2 = -1;
            }
            Long l4 = messageByInitResponseBody.readconv_version;
            if (l4 != null) {
                jLongValue3 = l4.longValue();
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("updateThreadVersion newThreadVersion=");
            sb4.append(jLongValue2);
            sb4.append(", newThreadReadVersion=");
            sb4.append(jLongValue3);
            logi("IMThreadInitHandler", StringBuilderCache.release(sb4));
            if (jLongValue2 > 0) {
                ThreadVersionRangeManager threadVersionRangeManager = getThreadVersionRangeManager();
                threadVersionRangeManager.h3(new Range(1L, jLongValue2));
                threadVersionRangeManager.j3();
                threadVersionRangeManager.q3(this.d);
            }
            if (jLongValue3 > 0) {
                ThreadReadVersionRangeManager threadReadVersionManager = getThreadReadVersionManager();
                threadReadVersionManager.h3(new Range(1L, jLongValue3));
                threadReadVersionManager.j3();
                threadReadVersionManager.q3(this.d);
            }
            List<ConversationMessage> listEmptyList = messageByInitResponseBody.messages;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!listEmptyList.isEmpty()) {
                ISQLiteDatabase iSQLiteDatabaseG3 = null;
                try {
                    iSQLiteDatabaseG3 = getTransactionDelegate().g3("IMThreadInitHandler.processThreadMessage");
                    final ArrayList arrayList = new ArrayList();
                    Iterator<T> it = listEmptyList.iterator();
                    while (it.hasNext()) {
                        ((ConversationThreadMessageProcessor) getInstance(ConversationThreadMessageProcessor.class)).h3(this.d, (ConversationMessage) it.next(), arrayList, jLIZ, this.h, "IMThreadInitHandler");
                    }
                    getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.IMThreadInitHandler$callbackThreadList$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.getConversationListModel().l3("IMThreadInitHandler", arrayList);
                        }
                    });
                    if (this.f.LIZLLL()) {
                        if (!ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                            getWaitChecker().n3(true);
                        } else {
                            getWaitChecker().o3();
                        }
                    }
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.imt3", "prthme", "java/lang/Throwable", ProfileManager.VERSION);
                        loge("IMThreadInitHandler processThreadMessage", th);
                        z = false;
                    } catch (Throwable th2) {
                        getTransactionDelegate().h3(null, "IMThreadInitHandler.processThreadMessage", false);
                        throw th2;
                    }
                }
                getTransactionDelegate().h3(iSQLiteDatabaseG3, "IMThreadInitHandler.processThreadMessage", z);
            }
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.IMThreadInitHandler$doInitAction$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.J3(item, true);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0215  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J3(com.bytedance.im.core.internal.queue.RequestItem r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.IMThreadInitHandler.J3(com.bytedance.im.core.internal.queue.RequestItem, boolean):void");
    }
}
