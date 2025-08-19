package com.ss.android.ugc.campaign.host;

import X.AbstractC1506330pC0;
import X.C0KTH;
import X.C0KTJ;
import X.C0UKK;
import X.C1039703vE;
import X.C1104750ekI;
import X.C1104920ekZ;
import X.C1106020emL;
import X.C1106030emM;
import X.C1106780enZ;
import X.C1107550eoo;
import X.C1107600eot;
import X.C1145490fo0;
import X.C18IO;
import X.C1GSA;
import X.InterfaceC1103330ei0;
import X.InterfaceC1107320eoR;
import Y.ACallableS389S0100000_1;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.specact.f2.KproActivityResponse;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.campaign.api.coin.ICoinService;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService;
import com.ss.android.ugc.campaign.coin.incentive.x.UGColdStartApiManager;
import com.ss.android.ugc.campaign.coin.task.CoinShareTaskResponse;
import com.ss.android.ugc.campaign.host.net.CampaignVersionHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class CoinServiceImpl implements ICoinService {
    public static volatile CoinServiceImpl LIZIZ;
    public InterfaceC1107320eoR LIZ;

    public static CoinServiceImpl LJIIJ() {
        if (LIZIZ == null) {
            synchronized (CoinServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CoinServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinService
    public final CampaignVersionHandler LIZLLL() {
        return CampaignVersionHandler.LIZ;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinService
    public final List<Class<? extends IDLXBridgeMethod>> LJIIIIZZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C1GSA.class);
        arrayList.add(C18IO.class);
        return arrayList;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinService
    public final String getCoinVersion() {
        String coinVersion;
        InterfaceC1107320eoR interfaceC1107320eoR = this.LIZ;
        if (interfaceC1107320eoR == null || (coinVersion = interfaceC1107320eoR.getCoinVersion()) == null) {
            return "";
        }
        return coinVersion;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinService
    public final JsonObject getGoldFeature() {
        InterfaceC1107320eoR interfaceC1107320eoR = this.LIZ;
        if (interfaceC1107320eoR != null) {
            return interfaceC1107320eoR.getGoldFeature();
        }
        return null;
    }

    public static ICoinService LJIIIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICoinService.class, false);
        if (serviceFromMap != null) {
            return (ICoinService) serviceFromMap;
        }
        return LJIIJ();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinService
    public final String LJ() {
        CoinShareTaskResponse value;
        CoinReplaceTaskData data;
        C1104750ekI c1104750ekILIZIZ;
        List<C1104920ekZ> listLJ;
        C1104920ekZ c1104920ekZ;
        UGColdStartApiManager.LIZ.getClass();
        MutableLiveData<CoinShareTaskResponse> mutableLiveData = UGColdStartApiManager.LIZJ;
        if (mutableLiveData == null || (value = mutableLiveData.getValue()) == null || (data = value.getData()) == null || (c1104750ekILIZIZ = data.LIZIZ()) == null || (listLJ = c1104750ekILIZIZ.LJ()) == null || (c1104920ekZ = (C1104920ekZ) CollectionsKt___CollectionsKt.firstOrNull((List) listLJ)) == null) {
            return null;
        }
        return c1104920ekZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinService
    public final void LJII(InterfaceC1107320eoR interfaceC1107320eoR) {
        this.LIZ = interfaceC1107320eoR;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinService
    public final void requestInStart(Function1<? super CoinShareTaskResponse, Unit> function1) {
        UGColdStartApiManager.LIZ.getClass();
        UGColdStartApiManager.LIZ(function1);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinService
    public final void LIZIZ(KproActivityResponse kRes) {
        Intrinsics.checkNotNullParameter(kRes, "kRes");
        CoinPendantConf coinPendantConf = CrowdIncentiveService.LIZ;
        Task.callInBackground(new ACallableS389S0100000_1(kRes, 28));
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinService
    public final void LIZ(final C1107550eoo bubbleData) {
        final Application application;
        Intrinsics.checkNotNullParameter(bubbleData, "bubbleData");
        if (Intrinsics.areEqual(ActivityStack.getTopActivity(), ActivityStack.getMainActivity())) {
            InterfaceC1107320eoR interfaceC1107320eoR = this.LIZ;
            if (interfaceC1107320eoR != null) {
                interfaceC1107320eoR.tryShowBubble(bubbleData);
                return;
            }
            return;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (!(applicationContext instanceof Application) || (application = (Application) applicationContext) == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0emC
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (Intrinsics.areEqual(activity, ActivityStack.getMainActivity())) {
                    InterfaceC1107320eoR interfaceC1107320eoR2 = this.a.LIZ;
                    if (interfaceC1107320eoR2 != null) {
                        interfaceC1107320eoR2.tryShowBubble(bubbleData);
                    }
                    application.unregisterActivityLifecycleCallbacks(this);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinService
    public final List<IBridgeMethod> LIZJ(final ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return CollectionsKt__CollectionsKt.mutableListOf(new C0KTH(providerFactory), new C1106020emL(providerFactory), new C1106030emM(providerFactory), new C0KTJ(providerFactory), new C1145490fo0(providerFactory), new AbstractC1506330pC0(providerFactory) { // from class: X.0emN
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "campaign.getCurrentTime";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
                try {
                    TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ts", MathKt__MathJVMKt.roundToInt(r1.getCurrentTime() / 1000.0d));
                    CampaignLogger.INSTANCE.i("campaign.getCurrentTime", "handle: " + jSONObject);
                    iReturn.onSuccess(jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.cam.hos.br.get54", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CampaignLogger.INSTANCE.e("campaign.getCurrentTime", "handle: " + e);
                    iReturn.onFailed(0, e.getMessage());
                }
            }
        });
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinService
    public final void addColdStartListener(Function1<? super CoinShareTaskResponse, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        UGColdStartApiManager.LIZ.getClass();
        if (UGColdStartApiManager.LIZLLL.get()) {
            if (UGColdStartApiManager.LIZJ.getValue() != null) {
                callback.invoke(UGColdStartApiManager.LIZJ.getValue());
                return;
            } else {
                UGColdStartApiManager.LJ.add(callback);
                return;
            }
        }
        UGColdStartApiManager.LJ.add(callback);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinService
    public final void LJFF(C1107600eot c1107600eot) {
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof C0UKK)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null) {
            interfaceC1103330ei0.setValue(c1107600eot);
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.ICoinService
    public final void LJI(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        C1106780enZ c1106780enZ = C1106780enZ.a;
        c1106780enZ.getClass();
        try {
            C1106780enZ.LIZ(fragmentActivity);
            C1106780enZ.LIZJ(fragmentActivity);
            C1106780enZ.LIZIZ(fragmentActivity);
            fragmentActivity.getLifecycle().addObserver(c1106780enZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.hos.cam45", "in", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("CampaignDependency", "init: ", e);
            CrashlyticsWrapper.log("CampaignDependency", "init : " + e);
        }
    }
}
