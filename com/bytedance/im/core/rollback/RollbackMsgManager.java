package com.bytedance.im.core.rollback;

import X.InterfaceC20415514nm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes37.dex */
public final class RollbackMsgManager extends MultiInstanceBaseObject {
    public static final String b;
    public static final String c;
    public boolean a;

    public static final class Companion {
    }

    static {
        new Companion();
        b = "initEnd";
        c = "cmd";
    }

    public final void onInitEnd() {
        i3("RollbackMsgManager_onInitEnd", new ITaskRunnable() { // from class: com.bytedance.im.core.rollback.RollbackMsgManager.onInitEnd.1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                RollbackMsgManager.this.j3(RollbackMsgManager.b);
                RollbackMsgManager.this.a = true;
                return Unit.INSTANCE;
            }
        });
    }

    public final RollBackInfoWrapper g3() {
        SPUtils sPUtils = getSPUtils();
        String strE4 = sPUtils.e4(0, "key_message_roll_back_info");
        String string = sPUtils.a.getString(strE4, "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils key:");
        sb.append(strE4);
        sb.append(", rollbackInfoWrapper :");
        sb.append(string);
        sPUtils.logi(StringBuilderCache.release(sb));
        if (string != null) {
            try {
                if (string.length() != 0) {
                    return (RollBackInfoWrapper) GsonUtil.getGson().fromJson(string, RollBackInfoWrapper.class);
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.rol.rol1", "parol2iwra1", "java/lang/Exception", ProfileManager.VERSION);
                logi("Rollback json parse failed ! e:" + e);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RollbackMsgManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final void h3(final MessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        i3("RollbackMsgManager_handleRollCmd", new ITaskRunnable() { // from class: com.bytedance.im.core.rollback.RollbackMsgManager$handleRollCmd$1
            /* JADX WARN: Removed duplicated region for block: B:38:0x0112  */
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LJLJLLL() {
                /*
                    Method dump skipped, instructions count: 283
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.rollback.RollbackMsgManager$handleRollCmd$1.LJLJLLL():java.lang.Object");
            }
        });
    }

    public final void k3(RollBackInfoWrapper rollBackInfoWrapper) {
        long jLongValue;
        Long lLJIIIIZZ;
        RollbackInfo rollbackInfoLIZLLL;
        Long lLJIIIIZZ2;
        String json = "";
        if (rollBackInfoWrapper != null) {
            RollBackInfoWrapper rollBackInfoWrapperG3 = g3();
            long jLongValue2 = 0;
            if (rollBackInfoWrapperG3 != null && (rollbackInfoLIZLLL = rollBackInfoWrapperG3.LIZLLL()) != null && (lLJIIIIZZ2 = rollbackInfoLIZLLL.LJIIIIZZ()) != null) {
                jLongValue = lLJIIIIZZ2.longValue();
            } else {
                jLongValue = 0;
            }
            RollbackInfo rollbackInfoLIZLLL2 = rollBackInfoWrapper.LIZLLL();
            if (rollbackInfoLIZLLL2 != null && (lLJIIIIZZ = rollbackInfoLIZLLL2.LJIIIIZZ()) != null) {
                jLongValue2 = lLJIIIIZZ.longValue();
            }
            if (jLongValue > jLongValue2) {
                logi("updateRollVersion failed! localRollVersion: " + jLongValue + " rollVersion:" + jLongValue2);
                return;
            }
            try {
                json = GsonUtil.getGson().toJson(rollBackInfoWrapper);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.rol.rol1", "ulocrolbaciwra1", "java/lang/Exception", ProfileManager.VERSION);
                logi("Rollback to json failed ! e:" + e);
            }
            getSPUtils().O4(json);
            return;
        }
        getSPUtils().O4("");
    }

    public final void j3(final String str) {
        List<String> listLJII;
        List<String> listLJII2;
        List<Integer> listLIZ;
        Long longOrNull;
        RollBackInfoWrapper rollBackInfoWrapperG3 = g3();
        if (rollBackInfoWrapperG3 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startRollBack() handleTimes:");
            sb.append(rollBackInfoWrapperG3.LIZIZ());
            sb.append(" maxTimes:");
            sb.append(this.imSdkContext.getOptions().rollBackMsgConfig.LJ());
            logi(StringBuilderCache.release(sb));
            Long longOrNull2 = null;
            if (rollBackInfoWrapperG3.LIZIZ() > this.imSdkContext.getOptions().rollBackMsgConfig.LJ()) {
                logi("startRollBack() handleTime is bigger than tryLimit return!");
                RollbackMonitor rollbackMonitor = RollbackMonitor.LIZ;
                IMSdkContext iMSdkContext = this.imSdkContext;
                rollbackMonitor.getClass();
                RollbackMonitor.LIZ(iMSdkContext, str, rollBackInfoWrapperG3, false);
                k3(null);
                return;
            }
            rollBackInfoWrapperG3.LJI(rollBackInfoWrapperG3.LIZIZ() + 1);
            k3(rollBackInfoWrapperG3);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("wrapper:");
            sb2.append(rollBackInfoWrapperG3);
            sb2.append(' ');
            logi(StringBuilderCache.release(sb2));
            RollbackInfo rollbackInfoLIZLLL = rollBackInfoWrapperG3.LIZLLL();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("curPlatform:android rollbackPlatformList: ");
            if (rollbackInfoLIZLLL != null) {
                listLJII = rollbackInfoLIZLLL.LJII();
            } else {
                listLJII = null;
            }
            sb3.append(listLJII);
            logi(StringBuilderCache.release(sb3));
            if (rollbackInfoLIZLLL == null || rollbackInfoLIZLLL.LJII() == null || ((listLJII2 = rollbackInfoLIZLLL.LJII()) != null && !listLJII2.contains("android"))) {
                logi("platform invalid! return!");
                return;
            }
            int appId = getIMClient().getBridge().getAppId();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("curAppId:");
            sb4.append(appId);
            sb4.append(" rollbackAppList:");
            sb4.append(rollbackInfoLIZLLL.LIZ());
            logi(StringBuilderCache.release(sb4));
            if (rollbackInfoLIZLLL.LIZ() == null || ((listLIZ = rollbackInfoLIZLLL.LIZ()) != null && !listLIZ.contains(Integer.valueOf(appId)))) {
                logi("appId invalid! return!");
                return;
            }
            String strLJFF = rollbackInfoLIZLLL.LJFF();
            if (strLJFF != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJFF);
            } else {
                longOrNull = null;
            }
            String strLJ = rollbackInfoLIZLLL.LJ();
            if (strLJ != null) {
                longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJ);
            }
            int appVersion = getIMClient().getBridge().getAppVersion();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("curVersion:");
            sb5.append(appVersion);
            sb5.append(" rollbackMinVersion:");
            sb5.append(longOrNull);
            sb5.append(" rollbackMaxVersion:");
            sb5.append(longOrNull2);
            logi(StringBuilderCache.release(sb5));
            if (longOrNull != null && longOrNull2 != null) {
                long j = appVersion;
                if (j >= longOrNull.longValue() && j <= longOrNull2.longValue()) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("earliestTimestamp:");
                    sb6.append(rollbackInfoLIZLLL.LIZJ());
                    sb6.append(" rollbackInfo.latestTimestamp:");
                    sb6.append(rollbackInfoLIZLLL.LIZLLL());
                    sb6.append(" rollbackInfo.pageSize:");
                    sb6.append(rollbackInfoLIZLLL.LJI());
                    logi(StringBuilderCache.release(sb6));
                    if (rollbackInfoLIZLLL.LIZJ() != null && rollbackInfoLIZLLL.LIZLLL() != null && rollbackInfoLIZLLL.LJI() != null) {
                        RollbackWorker rollbackWorker = new RollbackWorker(this.imSdkContext, str, rollBackInfoWrapperG3, new InterfaceC20415514nm() { // from class: com.bytedance.im.core.rollback.RollbackMsgManager$realRollBack$1
                            @Override // X.InterfaceC20415514nm
                            public final void LIZ(final boolean z, final long j2, final int i, final Range range, final int i2, final Range range2, final RollBackInfoWrapper wrapper) {
                                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                                final RollbackMsgManager rollbackMsgManager = this.LIZ;
                                final String str2 = str;
                                rollbackMsgManager.i3("RollbackMsgManager_onEachConvRollback", new ITaskRunnable() { // from class: com.bytedance.im.core.rollback.RollbackMsgManager$realRollBack$1$onEachConvRollback$1
                                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                    public final Object LJLJLLL() {
                                        RollbackMsgManager rollbackMsgManager2 = rollbackMsgManager;
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("onEachConvRollback() isSuccess:");
                                        sb7.append(z);
                                        sb7.append(" conversationShortId:");
                                        sb7.append(j2);
                                        sb7.append(" savedMsgCount:");
                                        sb7.append(i);
                                        sb7.append(" savedRange:");
                                        sb7.append(range);
                                        sb7.append(" totalLocalCount:");
                                        sb7.append(i2);
                                        sb7.append(" localRange:");
                                        sb7.append(range2);
                                        sb7.append(" waitConversationSize: ");
                                        sb7.append(wrapper.LJ().size());
                                        sb7.append(" totalCompleteConversationSize:");
                                        sb7.append(wrapper.LIZ());
                                        sb7.append(" totalSavedMsgSize:");
                                        sb7.append(wrapper.LIZJ());
                                        rollbackMsgManager2.logi(StringBuilderCache.release(sb7));
                                        if (wrapper.LJ().isEmpty()) {
                                            rollbackMsgManager.logi("rollback all success!");
                                            rollbackMsgManager.k3(null);
                                            RollbackMonitor rollbackMonitor2 = RollbackMonitor.LIZ;
                                            IMSdkContext iMSdkContext2 = rollbackMsgManager.imSdkContext;
                                            String str3 = str2;
                                            RollBackInfoWrapper rollBackInfoWrapper = wrapper;
                                            rollbackMonitor2.getClass();
                                            RollbackMonitor.LIZ(iMSdkContext2, str3, rollBackInfoWrapper, true);
                                        } else {
                                            rollbackMsgManager.k3(wrapper);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        });
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("start from:");
                        sb7.append(rollbackWorker.a);
                        rollbackWorker.logi(StringBuilderCache.release(sb7));
                        rollbackWorker.g3();
                        return;
                    }
                    logi("rollInfo valid! return!");
                    return;
                }
            }
            logi("version invalid! return!");
            return;
        }
        logi("startRollBack() wrapper is null return!");
    }

    public final void i3(String taskName, ITaskRunnable<Unit> runnable) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        execute(taskName, runnable, null, ExecutorType.NORM_PRIORITY_SINGLE.getExecutor(this.imSdkContext));
    }
}
