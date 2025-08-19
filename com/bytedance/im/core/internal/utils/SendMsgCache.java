package com.bytedance.im.core.internal.utils;

import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.SendMsgCache;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.ISendMsgCache;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.Executor;

/* loaded from: classes37.dex */
public class SendMsgCache extends MultiInstanceBaseObject implements ISendMsgCache {
    public final LruCache<String, Message> a;

    public SendMsgCache(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        int i = getIMClient().getOptions().sendMsgOptimizerCacheSize;
        this.a = new LruCache<>(i <= 0 ? 20 : i);
    }

    public final Message T2(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.a.get(str);
    }

    @Override // com.bytedance.im.core.utils.ISendMsgCache
    public final void checkUpdate(Message message) {
        if (!TextUtils.isEmpty(message.getUuid()) && this.a.get(message.getUuid()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uuid:");
            sb.append(message.getUuid());
            logi(StringBuilderCache.release(sb));
            this.a.put(message.getUuid(), message);
        }
    }

    public final void g3(Message message) {
        if (message != null && !TextUtils.isEmpty(message.getUuid())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cacheMsg: uuid:");
            sb.append(message.getUuid());
            logi(StringBuilderCache.release(sb));
            this.a.put(message.getUuid(), message);
        }
    }

    public final void h3(final Message message) {
        if (!TextUtils.isEmpty(message.getUuid())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateMsg, uuid:");
            sb.append(message.getUuid());
            logi(StringBuilderCache.release(sb));
            this.a.put(message.getUuid(), message);
            Executor executorB1 = getExecutorFactory().b1();
            DbTaskParams dbTaskParams = new DbTaskParams("SendMsgCache_updateMsgAfterSend", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14l0
                public final /* synthetic */ boolean c = false;
                public final /* synthetic */ boolean d = false;

                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    SendMsgCache sendMsgCache = this.a;
                    Message message2 = message;
                    boolean z = this.c;
                    boolean z2 = this.d;
                    sendMsgCache.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateMsg onRun start, uuid:");
                    sb2.append(message2.getUuid());
                    sendMsgCache.logi(StringBuilderCache.release(sb2));
                    boolean zUpdateMessage = sendMsgCache.getIMMsgDaoDelegate().updateMessage(message2, z, z2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("updateMsg onRun end, uuid:");
                    sb3.append(message2.getUuid());
                    sb3.append(", result:");
                    sb3.append(zUpdateMessage);
                    sendMsgCache.logi(StringBuilderCache.release(sb3));
                    return Boolean.valueOf(zUpdateMessage);
                }
            });
            dbTaskParams.LJI = executorB1;
            executeDB(dbTaskParams);
        }
    }
}
