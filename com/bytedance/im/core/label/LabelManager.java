package com.bytedance.im.core.label;

import X.C1861820yRN;
import X.InterfaceC1861690yRA;
import X.InterfaceC20412914nM;
import com.GlobalProxyLancet;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.SdkOptionsConvLabelConfig;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS20S0101100_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class LabelManager extends MultiInstanceBaseObject implements InterfaceC1861690yRA {
    public int a;
    public int b;
    public final int c;
    public long d;
    public final CopyOnWriteArraySet<InterfaceC20412914nM> e;
    public boolean f;

    @Override // X.InterfaceC1861690yRA
    public final void I(C1861820yRN c1861820yRN) {
        this.e.add(c1861820yRN);
    }

    @Override // X.InterfaceC1861690yRA
    public final void n2(C1861820yRN c1861820yRN) {
        this.e.remove(c1861820yRN);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LabelManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        SdkOptionsConvLabelConfig sdkOptionsConvLabelConfig = new SdkOptionsConvLabelConfig();
        aBSettingsManager.getClass();
        this.c = ((SdkOptionsConvLabelConfig) ABSettingsManager.LIZLLL(imSdkContext, "im_multitab_data_control", sdkOptionsConvLabelConfig, false)).LIZ();
        this.e = new CopyOnWriteArraySet<>();
    }

    @Override // X.InterfaceC1861690yRA
    public final List LJJIIZ(int i, long j) {
        return (List) executeReadBlock("getUnreadConversationList", DbType.CONV, DbExePriority.NORMAL, CollectionsKt__CollectionsKt.emptyList(), new LabelManager$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new ALambdaS20S0101100_41(this, j, i, 0)));
    }

    @Override // X.InterfaceC1861690yRA
    public final void F2(final int i, final String from) {
        final ConversationLabelCalculator2 conversationLabelCalculator2;
        Executor executorLLIIIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("labelHistoryConv deep:");
        sb.append(i);
        sb.append(' ');
        sb.append(from);
        logi("LabelManager", StringBuilderCache.release(sb));
        if (i > 20) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("labelHistoryConv deep:");
            sb2.append(i);
            sb2.append(" cancel");
            loge("LabelManager", StringBuilderCache.release(sb2));
            return;
        }
        if ((i == 0 && Intrinsics.areEqual(from, "handleInitMessageEnd") && this.f) || (conversationLabelCalculator2 = getIMClient().getConversationLabelCalculator2()) == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (i <= 0) {
            executorLLIIIZ = getExecutorFactory().I0();
            Intrinsics.checkNotNull(executorLLIIIZ);
        } else {
            executorLLIIIZ = getExecutorFactory().LLIIIZ();
            Intrinsics.checkNotNull(executorLLIIIZ);
        }
        final ArrayList<HashSet<String>> arrayListLIZIZ = conversationLabelCalculator2.LIZIZ();
        if (arrayListLIZIZ != null && !arrayListLIZIZ.isEmpty()) {
            final Function0<Boolean> function0 = new Function0<Boolean>() { // from class: com.bytedance.im.core.label.LabelManager$labelHistoryConv$runnable$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Boolean invoke() {
                    LabelManager labelManager = this.this$0;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("labelList: ");
                    sb3.append(arrayListLIZIZ);
                    labelManager.logi("LabelManager", StringBuilderCache.release(sb3));
                    List listY1 = this.this$0.getIMConversationDaoDelegate().Y1(this.this$0.c, arrayListLIZIZ);
                    LabelManager labelManager2 = this.this$0;
                    if (labelManager2.b <= 0) {
                        labelManager2.b = labelManager2.getIMConversationDaoDelegate().W1(arrayListLIZIZ);
                    }
                    this.this$0.a = listY1.size();
                    LabelManager labelManager3 = this.this$0;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("process need label conversationList.size=");
                    sb4.append(listY1.size());
                    sb4.append(" ; already labeledCount=");
                    sb4.append(this.this$0.b);
                    labelManager3.logi("LabelManager", StringBuilderCache.release(sb4));
                    ArrayList<Conversation> arrayListLIZ = conversationLabelCalculator2.LIZ(listY1);
                    LabelManager labelManager4 = this.this$0;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("labelConversations=");
                    sb5.append(arrayListLIZ.size());
                    sb5.append(" write db");
                    labelManager4.logi("LabelManager", StringBuilderCache.release(sb5));
                    this.this$0.getConversationListModel().j("labelHistoryConv", arrayListLIZ);
                    final int size = arrayListLIZ.size();
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "LabelManager$labelHistoryConv$runnable$1_invoke");
                    final LabelManager labelManager5 = this.this$0;
                    final long j = jCurrentTimeMillis;
                    final int i2 = i;
                    final String str = from;
                    return Boolean.valueOf(transmitHandler.post(new Runnable() { // from class: com.bytedance.im.core.label.LabelManager$labelHistoryConv$runnable$1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i3 = size;
                            LabelManager labelManager6 = labelManager5;
                            int i4 = labelManager6.b + i3;
                            labelManager6.b = i4;
                            int i5 = labelManager6.c;
                            if (i4 >= i5 || labelManager6.a < i5) {
                                labelManager6.getClass();
                                labelManager5.logi("LabelManager", "labelHistoryConv onLabelConvCanUse");
                                Iterator<InterfaceC20412914nM> it = labelManager5.e.iterator();
                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                while (it.hasNext()) {
                                    it.next().LIZ();
                                }
                                labelManager5.getIMPerfMonitor().s0(System.currentTimeMillis() - j, "label_can_use");
                            }
                            LabelManager labelManager7 = labelManager5;
                            if (labelManager7.a < labelManager7.c) {
                                Iterator<InterfaceC20412914nM> it2 = labelManager7.e.iterator();
                                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                while (it2.hasNext()) {
                                    it2.next().LIZIZ();
                                }
                                labelManager5.d += System.currentTimeMillis() - j;
                                LabelManager labelManager8 = labelManager5;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("labelHistoryConv finish cost=");
                                sb6.append(labelManager5.d);
                                labelManager8.logi("LabelManager", StringBuilderCache.release(sb6));
                                labelManager5.getIMPerfMonitor().s0(labelManager5.d, "label_history");
                                labelManager5.d = 0L;
                            } else {
                                labelManager7.d += System.currentTimeMillis() - j;
                                labelManager5.F2(i2 + 1, str);
                            }
                            labelManager5.f = true;
                        }
                    }));
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("LabelManager_labelHistoryConv2", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, new ITaskRunnable() { // from class: com.bytedance.im.core.label.LabelManager$labelHistoryConv$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return function0.invoke();
                }
            });
            dbTaskParams.LJI = executorLLIIIZ;
            executeDB(dbTaskParams);
        }
    }

    public final void g3(Conversation c, String from) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("labelIncrementalConv c:");
        sb.append(c.getConversationId());
        sb.append(" from:");
        sb.append(from);
        sb.append(' ');
        logi("LabelManager", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConversationLabelCalculator2 conversationLabelCalculator2 = getIMClient().getConversationLabelCalculator2();
        Intrinsics.checkNotNullExpressionValue(conversationLabelCalculator2, "getConversationLabelCalculator2(...)");
        ArrayList arrayList = new ArrayList();
        arrayList.add(c);
        ArrayList arrayListLIZ = conversationLabelCalculator2.LIZ(arrayList);
        if (!arrayListLIZ.isEmpty()) {
            this.b++;
        }
        if (getOptions().enableIncrementLabelConversation) {
            ConversationListModel conversationListModel = getConversationListModel();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("labelIncrementalConv_");
            sb2.append(from);
            conversationListModel.j(StringBuilderCache.release(sb2), arrayListLIZ);
        }
        if (getOptions().enableIncrementLabelConversation) {
            getIMPerfMonitor().s0(System.currentTimeMillis() - jCurrentTimeMillis, "label_new");
        }
    }

    @Override // X.InterfaceC1861690yRA
    public final List LJJIJIIJI(final int i, final long j, String str) {
        final String str2 = "6-无效消息";
        return (List) executeReadBlock("getUnreadConversationList", DbType.CONV, DbExePriority.NORMAL, CollectionsKt__CollectionsKt.emptyList(), new LabelManager$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new Function0<List<? extends Conversation>>() { // from class: com.bytedance.im.core.label.LabelManager$getUnreadConversationListWithoutLabel$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends Conversation> invoke() {
                return this.this$0.getIMConversationDaoDelegate().LJJIJIIJI(i, j, str2);
            }
        }));
    }

    @Override // X.InterfaceC1861690yRA
    public final List<Conversation> LJJJ(final List<String> list, boolean z, final long j, long j2, final int i) {
        final boolean z2 = false;
        final long j3 = 0;
        return (List) executeReadBlock("getTargetLabeledConvs", DbType.CONV, DbExePriority.NORMAL, CollectionsKt__CollectionsKt.emptyList(), new LabelManager$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new Function0<List<? extends Conversation>>() { // from class: com.bytedance.im.core.label.LabelManager$getTargetLabeledConvs$task$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends Conversation> invoke() {
                return this.this$0.getIMConversationDaoDelegate().LJJJ(list, z2, j, j3, i);
            }
        }));
    }
}
