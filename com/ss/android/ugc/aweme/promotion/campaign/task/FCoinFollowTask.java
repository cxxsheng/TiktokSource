package com.ss.android.ugc.aweme.promotion.campaign.task;

import X.C0G0B;
import X.C1105470elS;
import X.C1105550ela;
import X.C1105560elb;
import X.C1105660ell;
import X.C1105700elp;
import X.InterfaceC1105190el0;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.promotion.campaign.api.SocialCampaignApi;
import com.ss.android.ugc.aweme.promotion.campaign.bean.FamiliarActivityTriggerParam;
import com.ss.android.ugc.aweme.promotion.campaign.bean.FamiliarActivityTriggerResponse;
import com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask;
import com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class FCoinFollowTask extends AbsSocialCampaignTask {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FCoinFollowTask(C1105700elp params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask
    public final void LIZLLL(Bundle bundle, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(owner, "owner");
        ALog.i("FCoinFollowTask", "init");
        super.LIZLLL(bundle, owner);
    }

    @Override // com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask
    public final void LIZIZ(Bundle bundle, Function2<? super String, ? super String, Unit> handleSchema, Function0<Unit> completeCallback) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(handleSchema, "handleSchema");
        Intrinsics.checkNotNullParameter(completeCallback, "completeCallback");
        final String string = bundle.getString("follow_target_uid");
        if (string == null) {
            string = bundle.getString("to_user_id");
        }
        final String string2 = bundle.getString("route");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TOPIC, this.a.LIZIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fcoin_follow_task_finish_task", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.promotion.campaign.task.FCoinFollowTask", "com.ss.android.ugc.aweme.promotion.campaign.task.FCoinFollowTask", "finishTask", "(Landroid/os/Bundle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "0");
        C1105660ell c1105660ell = new C1105660ell();
        C1105700elp c1105700elp = this.a;
        c1105660ell.LIZ = c1105700elp.LIZ;
        c1105660ell.LIZIZ = c1105700elp.LIZIZ;
        c1105660ell.LIZJ = c1105700elp.LIZJ;
        c1105660ell.LIZLLL = string;
        final FamiliarActivityTriggerParam params = c1105660ell.LIZ();
        final InterfaceC1105190el0 interfaceC1105190el0 = new InterfaceC1105190el0() { // from class: X.0el8
            @Override // X.InterfaceC1105190el0
            public final void onCoinFollowTaskSuccess(C1105470elS coinFollowTaskSuccessBean) {
                Intrinsics.checkNotNullParameter(coinFollowTaskSuccessBean, "coinFollowTaskSuccessBean");
                ICoinShareManagerService iCoinShareManagerServiceLJJIJLIJ = CoinShareManagerServiceImpl.LJJIJLIJ();
                if (iCoinShareManagerServiceLJJIJLIJ != null) {
                    iCoinShareManagerServiceLJJIJLIJ.onCoinFollowTaskSuccess(coinFollowTaskSuccessBean);
                }
            }

            @Override // X.InterfaceC1105190el0
            public final void onCoinFollowTaskFailed(int i, String str) {
                ICoinShareManagerService iCoinShareManagerServiceLJJIJLIJ = CoinShareManagerServiceImpl.LJJIJLIJ();
                if (iCoinShareManagerServiceLJJIJLIJ != null) {
                    iCoinShareManagerServiceLJJIJLIJ.onCoinFollowTaskFailed(-1, str);
                }
            }
        };
        final ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(completeCallback, (Function0<Unit>) 288);
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsSocialCampaignTask.finish: params=");
        sb.append(params);
        C1105550ela.LIZ(StringBuilderCache.release(sb));
        C0G0B.LIZ(SocialCampaignApi.LIZ(params)).subscribe(new AConsumerS112S0100000_25((Function1) new Function1<FamiliarActivityTriggerResponse, Unit>() { // from class: com.ss.android.ugc.aweme.promotion.campaign.task.FCoinFollowTask$finishCoinFollowTask$disposable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FamiliarActivityTriggerResponse familiarActivityTriggerResponse) {
                Set<Map.Entry<String, C1105560elb>> setEntrySet;
                C1105560elb c1105560elb;
                Map<String, C1105560elb> data = familiarActivityTriggerResponse.getData();
                if (data != null) {
                    setEntrySet = data.entrySet();
                } else {
                    setEntrySet = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("finish: entries=");
                sb2.append(setEntrySet);
                C1105550ela.LIZ(StringBuilderCache.release(sb2));
                if (setEntrySet != null && !setEntrySet.isEmpty()) {
                    FamiliarActivityTriggerParam familiarActivityTriggerParam = params;
                    Function0<Unit> function0 = aLambdaS856S0100000_25;
                    InterfaceC1105190el0 interfaceC1105190el02 = interfaceC1105190el0;
                    String str = string2;
                    String str2 = string;
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        String str3 = (String) entry.getKey();
                        if (str3 != null && !StringsKt__StringsKt.isBlank(str3) && (c1105560elb = (C1105560elb) entry.getValue()) != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("finish: topic=");
                            sb3.append(str3);
                            sb3.append(", topicResponseEntity=");
                            sb3.append(c1105560elb);
                            C1105550ela.LIZ(StringBuilderCache.release(sb3));
                            if (Intrinsics.areEqual(str3, familiarActivityTriggerParam.getTopic()) || Intrinsics.areEqual(familiarActivityTriggerParam.getTopic(), "fcoin_follow_profile")) {
                                if (familiarActivityTriggerParam.getClearTaskByBizCode()) {
                                    if (c1105560elb.LIZIZ() == 0) {
                                        if (Intrinsics.areEqual(str3, "fcoin_follow_recommend_friend_list")) {
                                            ALog.i("FCoinFollowTask", "not clear task");
                                        } else {
                                            ALog.i("FCoinFollowTask", "clear task");
                                            function0.invoke();
                                        }
                                    }
                                } else {
                                    function0.invoke();
                                }
                                Integer numLIZ = c1105560elb.LIZ();
                                if (interfaceC1105190el02 != null) {
                                    interfaceC1105190el02.onCoinFollowTaskSuccess(new C1105470elS(numLIZ, c1105560elb.LJFF(), str, str2, str3, c1105560elb.LIZLLL(), 32));
                                }
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, 101), new AConsumerS112S0100000_25((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.promotion.campaign.task.FCoinFollowTask$finishCoinFollowTask$disposable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                ApiServerException apiServerException;
                String errorMsg;
                Throwable th2 = th;
                CrashlyticsWrapper.log("FCoinFollowTask", "request /aweme/v1/familiar/activity/trigger/ error!");
                if ((th2 instanceof ApiServerException) && (apiServerException = (ApiServerException) th2) != null && (errorMsg = apiServerException.getErrorMsg()) != null) {
                    FCoinFollowTask fCoinFollowTask = this;
                    boolean remindUserWhenResponseBack = params.getRemindUserWhenResponseBack();
                    fCoinFollowTask.getClass();
                    if (remindUserWhenResponseBack) {
                        if (Intrinsics.areEqual("toast", "schema")) {
                            Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                            if (currentActivity == null) {
                                currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                            }
                            SmartRouter.buildRoute(currentActivity, errorMsg).open();
                        } else if (Intrinsics.areEqual("toast", "toast")) {
                            AbsSocialCampaignTask.Companion.LIZLLL(errorMsg);
                        }
                    }
                }
                InterfaceC1105190el0 interfaceC1105190el02 = interfaceC1105190el0;
                if (interfaceC1105190el02 != null) {
                    interfaceC1105190el02.onCoinFollowTaskFailed(-1, string);
                }
                return Unit.INSTANCE;
            }
        }, 101));
    }
}
