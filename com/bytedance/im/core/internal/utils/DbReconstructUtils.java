package com.bytedance.im.core.internal.utils;

import X.InterfaceC20386414j5;
import com.GlobalProxyLancet;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImTaskMonitorAB;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ExecutorFactory;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.task.SdkThreadFactory;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes37.dex */
public final class DbReconstructUtils extends MultiInstanceBaseObject {
    public final int a;
    public final int b;
    public final CopyOnWriteArraySet<Long> c;
    public boolean d;
    public CopyOnWriteArraySet<String> e;
    public volatile int f;
    public CopyOnWriteArraySet<String> g;
    public volatile int h;
    public Function1<? super Integer, Unit> i;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public final void h3() {
        SPUtils sPUtils = getSPUtils();
        if (sPUtils.a.getInt(sPUtils.f4("remain_reconstruct_retry_times"), sPUtils.getIMClient().getOptions().reconstructDBErrorRetryTimes) <= 0) {
            SPUtils sPUtils2 = getSPUtils();
            sPUtils2.logi("IMSDK_SPUtils reset ConversationFixError");
            sPUtils2.a.putString(sPUtils2.f4("conversation_fix_error"), "");
            sPUtils2.a.putInt(sPUtils2.f4("remain_reconstruct_retry_times"), sPUtils2.getIMClient().getOptions().reconstructDBErrorRetryTimes);
            return;
        }
        String strN3 = getSPUtils().n3();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IM_DB_Repair errorConversationIds convIds: ");
        sb.append(strN3);
        logi(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(strN3);
        if (strN3.length() == 0) {
            return;
        }
        String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) strN3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).toArray(new String[0]);
        this.h = strArr.length;
        for (final String str : strArr) {
            DbTaskParams dbTaskParams = new DbTaskParams("DbReconstructUtils_fixAllErrorConvsMsg", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.utils.DbReconstructUtils$fixErrorConvMsg$task$1
                /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
                /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LJLJLLL() {
                    /*
                        r13 = this;
                        com.bytedance.im.core.internal.utils.DbReconstructUtils r4 = r13.a
                        java.lang.String r3 = r2
                        com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate r0 = r4.getIMConversationDaoReadDelegate()
                        com.bytedance.im.core.model.Conversation r7 = r0.i3(r3)
                        r5 = -1
                        if (r7 == 0) goto L1a
                        long r8 = r7.getMinIndexV2()
                        r1 = 0
                        int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                        if (r0 > 0) goto L1c
                    L1a:
                        r8 = 1
                    L1c:
                        if (r7 == 0) goto L43
                        X.14iY r0 = r4.getIMMsgDaoDelegate()
                        long r10 = r0.getMinContinueMsgIndex(r3)
                        int r0 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
                        if (r0 != 0) goto L30
                        if (r7 == 0) goto L43
                        long r10 = r7.getMaxIndexV2()
                    L30:
                        com.bytedance.im.core.internal.link.handler.LoadMsgByIndexV2RangeHandler r6 = new com.bytedance.im.core.internal.link.handler.LoadMsgByIndexV2RangeHandler
                        com.bytedance.im.core.mi.IMSdkContext r1 = r4.imSdkContext
                        com.bytedance.im.core.internal.utils.DbReconstructUtils$getFixErrorConvRequestListener$1 r0 = new com.bytedance.im.core.internal.utils.DbReconstructUtils$getFixErrorConvRequestListener$1
                        r0.<init>()
                        r6.<init>(r1, r0)
                        r12 = 1
                        r6.G3(r7, r8, r10, r12)
                        java.lang.Boolean r0 = java.lang.Boolean.TRUE
                        return r0
                    L43:
                        r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                        goto L30
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.utils.DbReconstructUtils$fixErrorConvMsg$task$1.LJLJLLL():java.lang.Object");
                }
            });
            dbTaskParams.LJI = getExecutorFactory().LLIIIZ();
            executeDB(dbTaskParams);
        }
        SPUtils sPUtils3 = getSPUtils();
        SPUtils sPUtils4 = getSPUtils();
        int i = sPUtils4.a.getInt(sPUtils4.f4("remain_reconstruct_retry_times"), sPUtils4.getIMClient().getOptions().reconstructDBErrorRetryTimes) - 1;
        sPUtils3.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMSDK_SPUtils remain retry times: ");
        sb2.append(i);
        sPUtils3.logi(StringBuilderCache.release(sb2));
        sPUtils3.a.putInt(sPUtils3.f4("remain_reconstruct_retry_times"), i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DbReconstructUtils(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = getIMClient().getOptions().commitLimit;
        this.b = getIMClient().getOptions().commitErrorLimit;
        this.c = new CopyOnWriteArraySet<>();
        this.e = new CopyOnWriteArraySet<>();
        this.g = new CopyOnWriteArraySet<>();
    }

    public final void g3(String str, Function1<? super Integer, Unit> function1) {
        String strP3 = str;
        logi("IM_DB_Repair fixAfterInit start");
        this.i = function1;
        if (strP3 == null) {
            strP3 = getSPUtils().p3();
        }
        final InterfaceC20386414j5 dBReconstructObserver = getIMClient().getDBReconstructObserver();
        if (dBReconstructObserver != null) {
            dBReconstructObserver.onInitEnd();
        }
        if (strP3 == null) {
            strP3 = getSPUtils().p3();
        }
        Intrinsics.checkNotNull(strP3);
        if (strP3.length() == 0) {
            logi("IM_DB_Repair pullAllConvMsg but conv is empty");
            return;
        }
        Set<String> set = ArraysKt___ArraysKt.toSet(StringsKt__StringsKt.split$default((CharSequence) strP3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).toArray(new String[0]));
        this.f = set.size();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IM_DB_Repair startPullConvCount=");
        sb.append(set.size());
        logi(StringBuilderCache.release(sb));
        for (final String str2 : set) {
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.internal.utils.DbReconstructUtils$fixConversationMsg$task$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    try {
                        this.a.i3(str2, dBReconstructObserver);
                        if (this.a.f <= 0) {
                            DbReconstructUtils dbReconstructUtils = this.a;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("IM_DB_Repair conv not in local,convId=");
                            sb2.append(str2);
                            dbReconstructUtils.logi(StringBuilderCache.release(sb2));
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        this.a.f--;
                        if (this.a.f <= 0) {
                            DbReconstructUtils dbReconstructUtils2 = this.a;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("IM_DB_Repair conv not in local,convId=");
                            sb3.append(str2);
                            dbReconstructUtils2.logi(StringBuilderCache.release(sb3));
                        }
                        throw th;
                    }
                }
            };
            ExecutorFactory executorFactory = getExecutorFactory();
            if (executorFactory.j == null) {
                synchronized (executorFactory.v) {
                    if (executorFactory.j == null) {
                        int iAvailableProcessors = executorFactory.getIMClient().getOptions().threadNum;
                        if (iAvailableProcessors == -1 || iAvailableProcessors >= Runtime.getRuntime().availableProcessors()) {
                            iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                        }
                        if (ImTaskMonitorAB.LIZ(executorFactory.imSdkContext).getOpen()) {
                            executorFactory.j = executorFactory.getHostUtils().getImThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), SdkThreadFactory.LIZ("fix_msg"));
                        } else {
                            executorFactory.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(iAvailableProcessors, SdkThreadFactory.LIZ("fix_msg"));
                        }
                    }
                    executorFactory.g3(executorFactory.j);
                }
            }
            execute2("DbReconstructUtils_fixAllConvsMsg", iTaskRunnable, executorFactory.j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i3(final java.lang.String r26, final X.InterfaceC20386414j5 r27) {
        /*
            r25 = this;
            java.lang.String r10 = "init_fixAllConvsMsg"
            com.bytedance.im.core.db.thread.DbType r11 = com.bytedance.im.core.db.thread.DbType.CONV
            com.bytedance.im.core.db.thread.DbExePriority r12 = com.bytedance.im.core.db.thread.DbExePriority.NORMAL
            r13 = 0
            com.bytedance.im.core.internal.utils.DbReconstructUtils$realFixConversationMsg$conversation$1 r14 = new com.bytedance.im.core.internal.utils.DbReconstructUtils$realFixConversationMsg$conversation$1
            r15 = r26
            r9 = r25
            r14.<init>()
            java.lang.Object r0 = r9.executeReadBlock(r10, r11, r12, r13, r14)
            com.bytedance.im.core.model.Conversation r0 = (com.bytedance.im.core.model.Conversation) r0
            r2 = 0
            if (r0 == 0) goto L22
            long r16 = r0.getMinIndexV2()
            int r1 = (r16 > r2 ? 1 : (r16 == r2 ? 0 : -1))
            if (r1 > 0) goto L24
        L22:
            r16 = 1
        L24:
            r7 = -1
            if (r0 == 0) goto L9a
            java.lang.String r10 = "realFixConversationMsg.getMinContinueMsgIndex"
            com.bytedance.im.core.db.thread.DbType r11 = com.bytedance.im.core.db.thread.DbType.MSG
            java.lang.Long r13 = java.lang.Long.valueOf(r7)
            com.bytedance.im.core.internal.utils.DbReconstructUtils$realFixConversationMsg$maxIndexV2$1 r14 = new com.bytedance.im.core.internal.utils.DbReconstructUtils$realFixConversationMsg$maxIndexV2$1
            r14.<init>()
            java.lang.Object r6 = r9.executeReadBlock(r10, r11, r12, r13, r14)
            java.lang.Long r6 = (java.lang.Long) r6
        L3b:
            long r2 = r6.longValue()
            int r1 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r1 > 0) goto L52
            if (r0 == 0) goto L95
            long r1 = r0.getMaxIndexV2()
            java.lang.Long r6 = java.lang.Long.valueOf(r1)
        L52:
            long r2 = r6.longValue()
            int r1 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r1 >= 0) goto L5e
            java.lang.Long r6 = java.lang.Long.valueOf(r4)
        L5e:
            com.bytedance.im.core.internal.link.handler.LoadMsgByIndexV2RangeHandler r2 = new com.bytedance.im.core.internal.link.handler.LoadMsgByIndexV2RangeHandler
            com.bytedance.im.core.mi.IMSdkContext r1 = r9.imSdkContext
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            long r18 = r6.longValue()
            com.bytedance.im.core.internal.utils.DbReconstructUtils$getLoadMsgByIndexV2RangeHandlerRequestListener$1 r13 = new com.bytedance.im.core.internal.utils.DbReconstructUtils$getLoadMsgByIndexV2RangeHandlerRequestListener$1
            r20 = r27
            r14 = r9
            r13.<init>()
            r2.<init>(r1, r13)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            long r22 = r6.longValue()
            r24 = 1
            r18 = r2
            r19 = r0
            r20 = r16
            long r2 = r18.G3(r19, r20, r22, r24)
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 == 0) goto L94
            java.util.concurrent.CopyOnWriteArraySet<java.lang.Long> r1 = r9.c
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r1.add(r0)
        L94:
            return
        L95:
            java.lang.Long r6 = java.lang.Long.valueOf(r4)
            goto L52
        L9a:
            java.lang.Long r6 = java.lang.Long.valueOf(r7)
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.utils.DbReconstructUtils.i3(java.lang.String, X.14j5):void");
    }
}
