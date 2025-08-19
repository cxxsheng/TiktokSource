package com.bytedance.im.core.internal.db.dao.conversation;

import O.O;
import X.InterfaceC20415414nl;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ExecutorFactory;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.task.SdkThreadFactory;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS315S0300000_41;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationListKvQuery extends SingleDaoProvider {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationListKvQuery(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final QueryConversationKvResult x3(final QueryConversationListParam param) throws InterruptedException {
        boolean z;
        boolean z2;
        Map<String, Message> map;
        Map<String, Message> map2;
        boolean z3;
        int i;
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConvListKvQuery start query size:");
        sb.append(param.LIZ.size());
        logi(StringBuilderCache.release(sb));
        boolean z4 = param.LJI;
        if (param.LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        if (param.LIZJ != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        Map<String, List<Message>> map3 = param.LIZLLL;
        if ((map3 == null || map3.isEmpty()) && (((map = param.LJ) == null || map.isEmpty()) && ((map2 = param.LJFF) == null || map2.isEmpty()))) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z) {
            i = (z4 ? 1 : 0) + 1;
        } else {
            i = z4 ? 1 : 0;
        }
        if (z2) {
            i++;
        }
        if (z3) {
            i++;
        }
        List<Conversation> list = param.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Conversation) it.next()).getConversationId());
        }
        if (i < 1) {
            return new QueryConversationKvResult(MapsKt__MapsKt.emptyMap());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        CountDownLatch countDownLatch = new CountDownLatch(i);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z4) {
            y3(countDownLatch, "AllKv", new ALambdaS315S0300000_41((Map) linkedHashMap, (Map<String, Map<String, String>>) this, (ConversationListKvQuery) arrayList, (List<String>) 3));
        }
        if (z) {
            y3(countDownLatch, "CoreExt", new ALambdaS566S0200000_41(this, param, 27));
        }
        if (z2) {
            y3(countDownLatch, "SettingExt", new ALambdaS566S0200000_41(this, param, 28));
        }
        if (z3) {
            y3(countDownLatch, "MsgKv", new ALambdaS566S0200000_41(this, param, 29));
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.ConversationListKvQuery", "queryKvDbData", "java/lang/InterruptedException", ProfileManager.VERSION);
            loge("queryKvDbData", e, false);
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        execute("reportQueryKvDataCost", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.dao.conversation.ConversationListKvQuery$reportQueryKvDataCost$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.a.imSdkContext);
                teaEventMonitorBuilder.LIZ = "im_sdk_db_query_kv_cost";
                teaEventMonitorBuilder.LIZ(Long.valueOf(jCurrentTimeMillis2), "cost_time");
                teaEventMonitorBuilder.LIZ(Integer.valueOf(param.LIZ.size()), "conv_count");
                teaEventMonitorBuilder.LJFF();
                return Unit.INSTANCE;
            }
        });
        logi("ConvListKvQuery end query localKvSize: " + linkedHashMap.size());
        return new QueryConversationKvResult(linkedHashMap);
    }

    public final void y3(final CountDownLatch countDownLatch, final String str, final Function0<Unit> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationListKv.");
        sb.append(str);
        DbTaskParams dbTaskParams = new DbTaskParams(StringBuilderCache.release(sb), DbType.SPLIT_KV, DbAction.READ, DbExePriority.HIGH, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.dao.conversation.ConversationListKvQuery$runQueryInKvDb$params$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                this.a.logi(O.C("run kv-db query: ", str));
                try {
                    try {
                        function0.invoke();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.ConversationListKvQuery$runQueryInKvDb$params$1", "oru", "java/lang/Exception", ProfileManager.VERSION);
                        this.a.loge("query conversation list kv", e);
                    }
                    countDownLatch.countDown();
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    countDownLatch.countDown();
                    throw th;
                }
            }
        });
        dbTaskParams.LJII = true;
        ExecutorFactory executorFactory = getExecutorFactory();
        if (executorFactory.l == null) {
            synchronized (executorFactory.B) {
                if (executorFactory.l == null) {
                    executorFactory.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(4, SdkThreadFactory.LIZ("init_conv_list"));
                    executorFactory.h3(executorFactory.l);
                }
            }
        }
        dbTaskParams.LJI = executorFactory.l;
        InterfaceC20415414nl dbTaskManager = getDbTaskManager();
        Intrinsics.checkNotNull(dbTaskParams);
        dbTaskManager.LIZLLL(dbTaskParams);
    }
}
