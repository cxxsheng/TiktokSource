package com.bytedance.im.core.internal.link.handler;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.internal.utils.CommonUtil;
import com.bytedance.im.core.internal.utils.KtUtils;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.GetCmdMessageReqBody;
import com.bytedance.im.core.proto.GetCmdMessageRespBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.stranger.StrangerManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* loaded from: classes37.dex */
public class GetCmdMsgByUserHandler extends IMBaseHandler {
    public final int d;
    public int e;
    public String f;
    public volatile long g;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.RECEIVE_MESSAGE_DB;
    }

    /* renamed from: com.bytedance.im.core.internal.link.handler.GetCmdMsgByUserHandler$2, reason: invalid class name */
    public class AnonymousClass2 implements ITaskRunnable<Object> {
        public final /* synthetic */ int a;

        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
        public final Object LJLJLLL() {
            synchronized (GetCmdMsgByUserHandler.class) {
                GetCmdMsgByUserHandler.this.G3(this.a);
            }
            return null;
        }

        public AnonymousClass2(int i) {
            this.a = i;
        }
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.MSG);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.get_cmd_message_body != null) {
            return true;
        }
        return false;
    }

    public final void G3(int i) {
        this.e = i;
        getCommonUtil().getClass();
        String strK3 = CommonUtil.k3(i);
        if (getTaskCheckerManager().e.LIZJ(Integer.valueOf(this.d))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("source:");
            sb.append(strK3);
            sb.append(", inbox:");
            sb.append(this.d);
            sb.append(", already doing, return");
            logi(StringBuilderCache.release(sb));
            return;
        }
        F3(getSPUtils().l3(this.d), strK3);
    }

    public final boolean H3(GetCmdMessageRespBody getCmdMessageRespBody) {
        long jLongValue;
        long jL3 = getSPUtils().l3(this.d);
        Long l = getCmdMessageRespBody.next_cmd_index;
        if (l != null && l.longValue() > jL3) {
            SPUtils.R3(this.g, this.imSdkContext).LLIZ(this.d, l.longValue());
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCursor index invalid, next:");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        sb.append(jLongValue);
        sb.append(", local:");
        sb.append(jL3);
        loge(StringBuilderCache.release(sb));
        return false;
    }

    public GetCmdMsgByUserHandler(IMSdkContext iMSdkContext, int i) {
        super(IMCMD.GET_CMD_MESSAGE.getValue(), iMSdkContext);
        this.g = 0L;
        this.d = i;
    }

    public final void F3(long j, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source:");
        sb.append(str);
        sb.append(", inbox:");
        sb.append(this.d);
        sb.append(", index:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        this.f = str;
        getTaskCheckerManager().e.LIZ(Integer.valueOf(this.d));
        GetCmdMessageReqBody.Builder builder = new GetCmdMessageReqBody.Builder();
        builder.cmd_index(Long.valueOf(j));
        builder.source(str);
        if (this.e == 0 && getIMClient().getBridge().isNewUser()) {
            builder.new_user(1);
        }
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_cmd_message_body(builder.build());
        B3(this.d, builder2.build(), new Object[0]);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) {
        boolean z;
        final boolean zH3 = false;
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seqId:");
        sb.append(requestItem.a);
        sb.append(", success:");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        if (!z) {
            getTaskCheckerManager().e.LIZLLL(Integer.valueOf(this.d));
            IMMonitor.LJI(requestItem, false).LIZ();
            return;
        }
        this.g = KtUtils.LIZ(requestItem);
        final GetCmdMessageRespBody getCmdMessageRespBody = requestItem.e.body.get_cmd_message_body;
        try {
            List<MessageBody> list = getCmdMessageRespBody.messages;
            if (!CollectionUtils.LIZ(list)) {
                for (MessageBody messageBody : list) {
                    getStrangerManager().getClass();
                    if (StrangerManager.l3(messageBody)) {
                        getStrangerManager().k3(this.d, messageBody);
                    } else {
                        getNewMsgNotifyHandlerMultiInstanceExt().o3(this.d, messageBody, false, 5);
                    }
                }
            }
            getGetUserMsgHandlerV2MultiInstanceExt().g3(this.d, getCmdMessageRespBody.readconv_version);
            zH3 = H3(getCmdMessageRespBody);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.get121", "prres1", "java/lang/Exception", ProfileManager.VERSION);
            loge("handleResponse handleCommands error", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
            getIMPerfMonitor().V3(5, e);
            SPUtils sPUtils = getSPUtils();
            String strE4 = sPUtils.e4(this.d, "error_cmd_index");
            int i = sPUtils.a.getInt(strE4, zH3 ? 1 : 0) + 1;
            if (i <= 2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMSDK_SPUtils key:");
                sb2.append(strE4);
                sb2.append(", errorCount:");
                sb2.append(i);
                sb2.append(", return forbid");
                sPUtils.logi(StringBuilderCache.release(sb2));
                sPUtils.a.putInt(strE4, i);
                loge("handleResponse forbid update cursor");
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("IMSDK_SPUtils key:");
                sb3.append(strE4);
                sb3.append(", errorCount:");
                sb3.append(i);
                sb3.append(", return ignore");
                sPUtils.logi(StringBuilderCache.release(sb3));
                sPUtils.a.putInt(strE4, zH3 ? 1 : 0);
                zH3 = H3(getCmdMessageRespBody);
            }
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.GetCmdMsgByUserHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GetCmdMsgByUserHandler getCmdMsgByUserHandler = GetCmdMsgByUserHandler.this;
                RequestItem requestItem2 = requestItem;
                GetCmdMessageRespBody getCmdMessageRespBody2 = getCmdMessageRespBody;
                boolean z2 = zH3;
                getCmdMsgByUserHandler.getClass();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("seqId:");
                sb4.append(requestItem2.a);
                sb4.append(", result:");
                sb4.append(z2);
                getCmdMsgByUserHandler.logi(StringBuilderCache.release(sb4));
                if (z2 && getCmdMessageRespBody2.has_more.booleanValue()) {
                    getCmdMsgByUserHandler.F3(getCmdMessageRespBody2.next_cmd_index.longValue(), getCmdMsgByUserHandler.f);
                } else {
                    getCmdMsgByUserHandler.getTaskCheckerManager().e.LIZLLL(Integer.valueOf(getCmdMsgByUserHandler.d));
                    IMMonitor.LJI(requestItem2, true).LIZ();
                }
            }
        });
    }
}
