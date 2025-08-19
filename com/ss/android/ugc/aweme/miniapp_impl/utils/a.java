package com.ss.android.ugc.aweme.miniapp_impl.utils;

import X.C1267810izI;
import X.C2351621Guj;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.MiniAppPreloadCheckAB;
import com.ss.android.ugc.aweme.experiment.MiniAppPreloadDelayAB;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment.BdpPreloadMiniAppAfterBootFinishAB;
import com.ss.android.ugc.aweme.miniapp_impl.utils.a;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;

/* loaded from: classes48.dex */
public final class a {
    public static int LIZ;

    public static void LIZIZ(final int i, final String str, final Map map) {
        if (!TextUtils.equals(str, C2351621Guj.LIZ) && C1267810izI.LIZ) {
            Lazy lazy = MiniAppPreloadCheckAB.LIZ;
            if (((Number) lazy.getValue()).intValue() != 1) {
                if (((Number) lazy.getValue()).intValue() == 2) {
                    int iIntValue = ((Number) MiniAppPreloadDelayAB.LIZ.getValue()).intValue();
                    if (iIntValue > 0) {
                        C2351621Guj.LIZ = str;
                        ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.1Guh
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                a.LIZ(i, str, map);
                            }
                        }, iIntValue, TimeUnit.MILLISECONDS);
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ISettingsDepend settingsDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getSettingsDepend();
        if (settingsDepend.enablePreloadMini()) {
            if (BdpApiUtils.isBdpPreloadType(i) && !settingsDepend.enablePreloadLynxMini()) {
                return;
            }
            if (i == 3) {
                i = 1;
            }
            SchemaInfo.Builder builder = new SchemaInfo.Builder();
            builder.appId(str);
            builder.customField("tech_type", String.valueOf(i));
            final BdpAppPreloadEntity bdpAppPreloadEntity = new BdpAppPreloadEntity(builder.build(), 0);
            BdpPool.runOnAsyncIfMain(new Runnable() { // from class: X.0IcS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).preload(bdpAppPreloadEntity, map, null);
                }
            });
        }
    }

    public static void LIZ(final int i, final String str, final Map map) {
        Boolean bool;
        BdpPreloadMiniAppAfterBootFinishAB bdpPreloadMiniAppAfterBootFinishAB = BdpPreloadMiniAppAfterBootFinishAB.LIZ;
        bdpPreloadMiniAppAfterBootFinishAB.getClass();
        if (BdpPreloadMiniAppAfterBootFinishAB.LIZ().LJ()) {
            Lego lego = Lego.INSTANCE;
            if (!lego.isBootFinish() && i == 1) {
                if (map == null) {
                    bool = Boolean.FALSE;
                } else {
                    String str2 = (String) map.get("entrance_form");
                    String str3 = (String) map.get("enter_from_merge");
                    String str4 = (String) map.get("enter_position");
                    bdpPreloadMiniAppAfterBootFinishAB.getClass();
                    ArrayList<String> arrayListLJII = BdpPreloadMiniAppAfterBootFinishAB.LIZ().LJII();
                    if (arrayListLJII != null && !arrayListLJII.isEmpty() && (str2 == null || str2.isEmpty() || !arrayListLJII.contains(str2))) {
                        bool = Boolean.FALSE;
                    } else {
                        ArrayList<String> arrayListLJFF = BdpPreloadMiniAppAfterBootFinishAB.LIZ().LJFF();
                        if (arrayListLJFF != null && !arrayListLJFF.isEmpty() && (str3 == null || str3.isEmpty() || !arrayListLJFF.contains(str3))) {
                            bool = Boolean.FALSE;
                        } else {
                            ArrayList<String> arrayListLJI = BdpPreloadMiniAppAfterBootFinishAB.LIZ().LJI();
                            if (arrayListLJI != null && !arrayListLJI.isEmpty() && (str4 == null || str4.isEmpty() || !arrayListLJI.contains(str4))) {
                                bool = Boolean.FALSE;
                            } else {
                                ArrayList<String> arrayListLIZJ = BdpPreloadMiniAppAfterBootFinishAB.LIZ().LIZJ();
                                if (arrayListLIZJ != null && !arrayListLIZJ.isEmpty() && str2 != null && !str2.isEmpty() && arrayListLIZJ.contains(str2)) {
                                    bool = Boolean.FALSE;
                                } else {
                                    ArrayList<String> arrayListLIZ = BdpPreloadMiniAppAfterBootFinishAB.LIZ().LIZ();
                                    if (arrayListLIZ != null && !arrayListLIZ.isEmpty() && str3 != null && !str3.isEmpty() && arrayListLIZ.contains(str3)) {
                                        bool = Boolean.FALSE;
                                    } else {
                                        ArrayList<String> arrayListLIZIZ = BdpPreloadMiniAppAfterBootFinishAB.LIZ().LIZIZ();
                                        if (arrayListLIZIZ != null && !arrayListLIZIZ.isEmpty() && str4 != null && !str4.isEmpty() && arrayListLIZIZ.contains(str4)) {
                                            bool = Boolean.FALSE;
                                        } else {
                                            bool = Boolean.TRUE;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (bool.booleanValue()) {
                    bdpPreloadMiniAppAfterBootFinishAB.getClass();
                    if (!BdpPreloadMiniAppAfterBootFinishAB.LIZ().LJIIIIZZ()) {
                        Lego.TaskTransaction taskTransaction = lego.taskTransaction();
                        taskTransaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.miniapp_impl.utils.BdpAppHelper$1
                            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                            public final /* synthetic */ Worker.Result doWork() {
                                return LegoTask.CC.$default$doWork(this);
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                            public final /* synthetic */ Condition getCondition() {
                                return LegoTask.CC.$default$getCondition(this);
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                            public final /* synthetic */ int getPriority() {
                                return LegoTask.CC.$default$getPriority(this);
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                            public final /* synthetic */ ResourceType getResourceType() {
                                return LegoTask.CC.$default$getResourceType(this);
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                            public final /* synthetic */ ScheduleType getScheduleType() {
                                return LegoTask.CC.$default$getScheduleType(this);
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoTask
                            public final /* synthetic */ int getState() {
                                return LegoTask.CC.$default$getState(this);
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                            public final /* synthetic */ Worker getWorker() {
                                LegoComponent.CC.$default$getWorker(this);
                                return this;
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                            public final /* synthetic */ String key() {
                                return getClass().getSimpleName();
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoTask
                            public final /* synthetic */ ProcessType process() {
                                return ProcessType.MAIN;
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoTask
                            public final /* synthetic */ boolean serialExecute() {
                                return LegoTask.CC.$default$serialExecute(this);
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                            public final /* synthetic */ int targetProcess() {
                                return LegoComponent.CC.$default$targetProcess(this);
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                            public final /* synthetic */ TriggerType triggerType() {
                                return TriggerType.TASK_BOOT_FINISH;
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoTask
                            public final WorkType type() {
                                return WorkType.BOOT_FINISH;
                            }

                            public class a implements Runnable {
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    BdpAppHelper$1 bdpAppHelper$1 = BdpAppHelper$1.this;
                                    com.ss.android.ugc.aweme.miniapp_impl.utils.a.LIZIZ(i, str, map);
                                }

                                public a() {
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                            public final void run(Context context) {
                                BdpPreloadMiniAppAfterBootFinishAB.LIZ.getClass();
                                int iLIZLLL = BdpPreloadMiniAppAfterBootFinishAB.LIZ().LIZLLL();
                                ThreadUtils.LIZJ(iLIZLLL + com.ss.android.ugc.aweme.miniapp_impl.utils.a.LIZ, new a());
                                com.ss.android.ugc.aweme.miniapp_impl.utils.a.LIZ += 3000;
                            }
                        });
                        taskTransaction.commit();
                        return;
                    }
                    return;
                }
            }
            LIZIZ(i, str, map);
            return;
        }
        LIZIZ(i, str, map);
    }
}
