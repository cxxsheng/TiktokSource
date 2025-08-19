package com.ss.android.ugc.campaign.coin.alienation.not_login_guide;

import X.C04CE;
import X.C04CL;
import X.C1030803tn;
import X.C1034103uK;
import X.C1036803ul;
import X.C1036903um;
import X.C1039703vE;
import X.C1127350fKk;
import X.C1132900fTh;
import X.C1132940fTl;
import X.C1135130fXI;
import X.C21032085r;
import X.InterfaceC1028803tT;
import X.InterfaceC1039503vC;
import Y.ACallableS44S0300000_1;
import Y.AConsumerS89S0100000_1;
import Y.AContinuationS657S0100000_1;
import android.app.Activity;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantBackground;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCapsule;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.manager.CoinRemoteServer;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS30S0100100_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes12.dex */
public final class LoginGuideUIHandler implements C04CL {
    public final LoginGuideBusinessOwner LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    @Override // X.C04CL
    public final void LIZJ(float f, View view, View view2) {
    }

    @Override // X.C04CL
    public final void LIZLLL(int i, View view, View view2, View view3) {
    }

    @Override // X.C04CL
    public final boolean interceptCloseClick(View view) {
        return false;
    }

    public LoginGuideUIHandler(LoginGuideBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
    }

    @Override // X.C04CL
    public final boolean interceptPendantClick(View view) {
        List<C1132940fTl> textList;
        String string;
        final Activity currentActivity;
        CoinPendantCapsule pendantCapsule;
        CoinPendantConf coinPendantConf = this.LIZ.LIZ;
        if (coinPendantConf != null && (pendantCapsule = coinPendantConf.getPendantCapsule()) != null) {
            textList = pendantCapsule.getTextList();
        } else {
            textList = null;
        }
        if (textList != null && !textList.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator<T> it = textList.iterator();
            while (it.hasNext()) {
                sb.append(((C1132940fTl) it.next()).LIZJ());
            }
            string = sb.toString();
            Intrinsics.checkNotNull(string);
        } else {
            string = "";
        }
        if (!this.LIZIZ) {
            return false;
        }
        HashMap map = new HashMap();
        if (coinPendantConf != null) {
            try {
                Map<String, Object> logExtra = coinPendantConf.getLogExtra();
                if (logExtra != null) {
                    for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
                        if (entry.getValue() instanceof String) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                            map.put(key, (String) value);
                        } else {
                            map.put(entry.getKey(), String.valueOf(entry.getValue()));
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.not35.log44", "intpencl", "java/lang/Throwable", ProfileManager.VERSION);
                CampaignLogger.INSTANCE.e("LoginGuideUIHandler", "build map event e:" + th);
            }
        }
        map.put("bar_type", "capsule");
        map.put(Scene.SCENE_SERVICE, "guide");
        map.put("content_type", "login_get_coin");
        C04CE c04ce = C04CE.LIZIZ;
        c04ce.eventHelper().LJIIIZ(string, map);
        InterfaceC1028803tT interfaceC1028803tTEventHelper = c04ce.eventHelper();
        this.LIZ.getClass();
        interfaceC1028803tTEventHelper.LJFF(13, false, false);
        if ((view != null && (currentActivity = UIExtKt.getActivity(view)) != null) || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
            ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
            IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
            loginParamBuilder.setActivity(currentActivity);
            loginParamBuilder.setEnterFrom("video_redpacket_pendant");
            loginParamBuilder.setEnterMethod("click_pendant");
            loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: com.ss.android.ugc.campaign.coin.alienation.not_login_guide.LoginGuideUIHandler$interceptPendantClick$2$1
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                public final void onResult(int i, int i2, Object obj) {
                    if (i == 1 && i2 == 1) {
                        this.a.LIZ.LIZIZ(true);
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", "video_redpacket_pendant");
                        CampaignLogger.INSTANCE.i("LoginGuideUIHandler", "try finishGuideTask");
                        CoinRemoteServer.ICoinApi iCoinApi = CoinRemoteServer.LIZ;
                        Observable<C1036803ul> observableObserveOn = CoinRemoteServer.LIZ.finishGuideTask("unlogin_first_meet_pendant").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                        final Activity activity = currentActivity;
                        observableObserveOn.subscribe(new AConsumerS89S0100000_1(new Function1<C1036803ul, Unit>() { // from class: com.ss.android.ugc.campaign.coin.alienation.not_login_guide.LoginGuideUIHandler$interceptPendantClick$2$1$dispose$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C1036803ul c1036803ul) {
                                String strLIZIZ;
                                C1036803ul c1036803ul2 = c1036803ul;
                                if (c1036803ul2.LIZLLL()) {
                                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                                    campaignLogger.i("LoginGuideUIHandler", "finishGuideTask success");
                                    C1036903um c1036903umLIZIZ = c1036803ul2.LIZIZ();
                                    if (c1036903umLIZIZ != null && (strLIZIZ = c1036903umLIZIZ.LIZIZ()) != null) {
                                        Activity activity2 = activity;
                                        C1039703vE.LIZ.getClass();
                                        Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1039503vC.class));
                                        if (obj2 == null) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("inject not found: ");
                                            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1039503vC.class).getQualifiedName());
                                            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
                                        }
                                        if (!(obj2 instanceof InterfaceC1039503vC)) {
                                            obj2 = null;
                                        }
                                        InterfaceC1039503vC interfaceC1039503vC = (InterfaceC1039503vC) obj2;
                                        if (interfaceC1039503vC != null) {
                                            interfaceC1039503vC.LIZ(activity2, strLIZIZ, "coin_pendant_view", null, null);
                                        }
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("openSchema:");
                                        sb3.append(strLIZIZ);
                                        campaignLogger.i("LoginGuideUIHandler", StringBuilderCache.release(sb3));
                                    }
                                    eventMapBuilderNewBuilder.appendParam("status", "success");
                                } else {
                                    Task.delay(5000L).continueWith(new AContinuationS657S0100000_1(c1036803ul2, 8), Task.UI_THREAD_EXECUTOR);
                                    eventMapBuilderNewBuilder.appendParam("status", "fail");
                                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("finishGuideTask fail, statusCode=");
                                    sb4.append(c1036803ul2.LIZJ());
                                    campaignLogger2.i("LoginGuideUIHandler", StringBuilderCache.release(sb4));
                                }
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_reward_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.alienation.not_login_guide.LoginGuideUIHandler", "com.ss.android.ugc.campaign.coin.alienation.not_login_guide.LoginGuideUIHandler$interceptPendantClick$2$1$dispose$1", "invoke", "(Lcom/ss/android/ugc/campaign/coin/task/GuideTaskResponse;)V", "0");
                                int iLIZJ = c1036803ul2.LIZJ();
                                String strLIZ = c1036803ul2.LIZ();
                                if (strLIZ == null) {
                                    strLIZ = "";
                                }
                                C21032085r.LIZ(iLIZJ, System.currentTimeMillis() - jCurrentTimeMillis, "/aweme/ughun/incentive/feed/guide", strLIZ);
                                return Unit.INSTANCE;
                            }
                        }, 35), new AConsumerS89S0100000_1(new ALambdaS30S0100100_1(jCurrentTimeMillis, eventMapBuilderNewBuilder, 6), 35));
                    }
                }
            });
            iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
        }
        return true;
    }

    @Override // X.C04CL
    public final void LIZIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        this.LIZIZ = false;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHideBusiness reason:");
        sb.append(reason);
        sb.append(" preCenterUI:");
        sb.append(view2);
        sb.append(" reason:");
        sb.append(reason);
        campaignLogger.i("LoginGuideUIHandler", StringBuilderCache.release(sb));
        if (reason.LIZ == 1) {
            UIUtils.setViewVisibility(view2, 8);
        }
    }

    @Override // X.C04CL
    public final void LIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        CoinPendantCapsule pendantCapsule;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean z;
        PendantCapsuleView pendantCapsuleView;
        String color;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        CoinPendantConf coinPendantConf = this.LIZ.LIZ;
        Float fValueOf = null;
        if (coinPendantConf != null) {
            pendantCapsule = coinPendantConf.getPendantCapsule();
        } else {
            pendantCapsule = null;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowBusiness reason:");
        sb.append(reason);
        sb.append(" preCenterUI:");
        sb.append(view2);
        sb.append(" reason:");
        sb.append(reason);
        campaignLogger.i("LoginGuideUIHandler", StringBuilderCache.release(sb));
        if (pendantCapsule == null) {
            this.LIZ.LIZIZ(true);
            return;
        }
        UIUtils.setViewVisibility(view2, 0);
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.sau);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof PendantCapsuleView) && (pendantCapsuleView = (PendantCapsuleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            CoinPendantBackground background = pendantCapsule.getBackground();
            if (background != null) {
                color = background.getColor();
            } else {
                color = null;
            }
            CoinPendantBackground background2 = pendantCapsule.getBackground();
            if (background2 != null) {
                fValueOf = Float.valueOf(background2.getAlpha());
            }
            pendantCapsuleView.showCapsule(new C1127350fKk(new C1135130fXI(color, fValueOf, "#FFFFFF", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(100.0f)), new C1132900fTh(pendantCapsule.getTextList(), null, null, null, null, false, null, null, 222), null, null, 0, 0, 0, 0.0f, 0.0f, 0.0f, 60, null, null, 14332), false);
        }
        CoinPendantConf coinPendantConf2 = this.LIZ.LIZ;
        if (!this.LIZJ) {
            z = true;
            this.LIZJ = true;
            Task.callInBackground(new ACallableS44S0300000_1(pendantCapsule, coinPendantConf2, this, 3));
        } else {
            z = true;
        }
        this.LIZIZ = z;
    }
}
