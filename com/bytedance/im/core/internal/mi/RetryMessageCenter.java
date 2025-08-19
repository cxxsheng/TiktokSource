package com.bytedance.im.core.internal.mi;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.sendmsg.SendMsgHandler;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.internal.utils.SendMsgCache;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS152S0110000_41;
import kotlin.jvm.internal.ALambdaS167S1200000_41;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RetryMessageCenter extends MultiInstanceBaseObject {
    public final Lazy a;
    public long b;
    public final Lazy c;
    public volatile String d;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public final long g3() {
        return this.imSdkContext.LJIIIZ.getOptions().autoRetryTimeoutMs;
    }

    public final long h3() {
        return this.imSdkContext.LJIIIZ.getOptions().messageSendRetryConfig.a;
    }

    public final RetryMessageCenter$mHandler$2$1 i3() {
        return (RetryMessageCenter$mHandler$2$1) this.c.getValue();
    }

    public final CopyOnWriteArrayList<String> j3() {
        return (CopyOnWriteArrayList) this.a.getValue();
    }

    public final void k3() {
        if (!this.imSdkContext.LJIIIZ.getOptions().autoRetrySend) {
            return;
        }
        getBridge().getHostUtils().postTaskAfterBootFinish("onInitPullEnd_retrySendMsg", new ALambdaS167S1200000_41(this, (RetryMessageCenter) "RetryMessageCenter_onInitPullEnd", (String) new ITaskRunnable() { // from class: com.bytedance.im.core.internal.mi.RetryMessageCenter$onInitPullEnd$task$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                List<String> sendingUuidList = this.a.imSdkContext.LJIIIZ().LIZLLL().getSendingUuidList();
                if (!sendingUuidList.isEmpty()) {
                    this.a.j3().addAll(sendingUuidList);
                    IMLogInternal iMLogInternal = this.a.imSdkContext.getIMLogInternal();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("retryUuidQueue:");
                    sb.append(this.a.j3().size());
                    sb.append(", uuidList:");
                    sb.append(sendingUuidList);
                    iMLogInternal.i(StringBuilderCache.release(sb));
                    RetryMessageCenter$mHandler$2$1 retryMessageCenter$mHandler$2$1I3 = this.a.i3();
                    if (retryMessageCenter$mHandler$2$1I3 != null) {
                        retryMessageCenter$mHandler$2$1I3.sendEmptyMessageDelayed(1, this.a.b);
                    }
                }
                return Unit.INSTANCE;
            }
        }, (ITaskRunnable<Unit>) 2));
    }

    public final void m3() {
        String localExtValue;
        String uuid;
        Integer numValueOf;
        Boolean boolValueOf;
        if (!this.imSdkContext.LJIIIZ.isLogin()) {
            return;
        }
        synchronized (this) {
            String str = this.d;
            boolean z = false;
            if ((str == null || str.length() == 0) && !j3().isEmpty()) {
                this.d = j3().get(0);
                IMSdkContext iMSdkContext = this.imSdkContext;
                iMSdkContext.getClass();
                Message messageT2 = ((SendMsgCache) iMSdkContext.LJIILJJIL(SendMsgCache.class)).T2(this.d);
                if ((messageT2 != null || (messageT2 = (Message) executeReadBlock("retryNextAsync_getMsg", DbType.MSG, DbExePriority.LOW, null, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.mi.RetryMessageCenter$retryNextAsync$2
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        return this.a.imSdkContext.LJIIIZ().LIZLLL().T2(this.a.d);
                    }
                })) != null) && g3() > 0 && System.currentTimeMillis() - messageT2.getCreatedAt() > g3()) {
                    z = true;
                }
                if (messageT2 != null) {
                    localExtValue = messageT2.getLocalExtValue("s:wait_for_send");
                } else {
                    localExtValue = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(ProfileManager.VERSION, localExtValue);
                if (messageT2 != null && ((messageT2.getMsgStatus() == 1 || messageT2.getMsgStatus() == 0) && !messageT2.isDeleted() && !z && zAreEqual)) {
                    IMLogInternal iMLogInternal = this.imSdkContext.getIMLogInternal();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("send:");
                    sb.append(messageT2.getUuid());
                    iMLogInternal.i(StringBuilderCache.release(sb));
                    SendMsgHandler sendMsgHandler = new SendMsgHandler(this.imSdkContext);
                    sendMsgHandler.d.LIZ = SystemClock.uptimeMillis();
                    sendMsgHandler.d.LJIIIZ = SystemClock.uptimeMillis();
                    sendMsgHandler.d.LJIJI = true;
                    messageT2.getExt().put("im_client_send_msg_time", String.valueOf(System.currentTimeMillis() + sendMsgHandler.getBridge().getDeltaTimeFromServer()));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("autoRetrySendMsg:");
                    sb2.append(messageT2.getUuid());
                    sendMsgHandler.logi(StringBuilderCache.release(sb2));
                    sendMsgHandler.G3(messageT2, null);
                    return;
                }
                IMLogInternal iMLogInternal2 = this.imSdkContext.getIMLogInternal();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("message null or not sending:{");
                if (messageT2 != null) {
                    uuid = messageT2.getUuid();
                } else {
                    uuid = null;
                }
                sb3.append(uuid);
                sb3.append(", ");
                if (messageT2 != null) {
                    numValueOf = Integer.valueOf(messageT2.getMsgStatus());
                } else {
                    numValueOf = null;
                }
                sb3.append(numValueOf);
                sb3.append(", ");
                if (messageT2 != null) {
                    boolValueOf = Boolean.valueOf(messageT2.isDeleted());
                } else {
                    boolValueOf = null;
                }
                sb3.append(boolValueOf);
                sb3.append(", ");
                sb3.append(z);
                sb3.append(", ");
                sb3.append(zAreEqual);
                sb3.append('}');
                iMLogInternal2.i(StringBuilderCache.release(sb3));
                synchronized (this) {
                    j3().remove(this.d);
                    this.d = null;
                }
                m3();
                return;
            }
            IMLogInternal iMLogInternal3 = this.imSdkContext.getIMLogInternal();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("retrying now:");
            sb4.append(this.d);
            sb4.append(" or no need to retry");
            iMLogInternal3.i(StringBuilderCache.release(sb4));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RetryMessageCenter(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(247));
        this.b = h3();
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS566S0200000_41(this, imSdkContext, 40));
    }

    public final void n3(long j) {
        if (j < this.b && this.imSdkContext.LJIIIZ.getOptions().messageSendRetryConfig.b) {
            IMLogInternal iMLogInternal = this.imSdkContext.getIMLogInternal();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nextBeatPeriodWs modify,current:");
            sb.append(this.b);
            sb.append(",to:");
            sb.append(j);
            iMLogInternal.i(StringBuilderCache.release(sb));
            this.b = j;
        }
    }

    public final void l3(boolean z, boolean z2) {
        if (!this.imSdkContext.LJIIIZ.getOptions().autoRetrySend || this.imSdkContext.getIMDBHelper().isDbMigrating()) {
            return;
        }
        IMLogInternal iMLogInternal = this.imSdkContext.getIMLogInternal();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoginOrLogout:");
        sb.append(z);
        sb.append(", ");
        sb.append(z2);
        iMLogInternal.i(StringBuilderCache.release(sb));
        j3().clear();
        this.d = null;
        n3(h3());
        RetryMessageCenter$mHandler$2$1 retryMessageCenter$mHandler$2$1I3 = i3();
        if (retryMessageCenter$mHandler$2$1I3 != null) {
            QmiHandler.removeMessages2(retryMessageCenter$mHandler$2$1I3, 1);
        }
        if (z) {
            ALambdaS152S0110000_41 aLambdaS152S0110000_41 = new ALambdaS152S0110000_41(z2, this, 1);
            if (z2 || g3() > 0) {
                this.imSdkContext.LJIIIZ.getBridge().getHostUtils().postTaskAfterBootFinish("RetryMessageCenter_onLoginOrLogout", new ALambdaS167S1200000_41(this, (RetryMessageCenter) "RetryMessageCenter_onLoginOrLogout", (String) aLambdaS152S0110000_41, (Function0<Unit>) 3));
            }
        }
    }
}
