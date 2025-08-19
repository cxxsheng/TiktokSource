package com.ss.android.sdk.app;

import O.O;
import X.C1270710j3y;
import X.C610102Jk;
import X.C610502Jo;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.IExposureService;
import com.bytedance.dataplatform.INetService;
import com.bytedance.dataplatform.ISerializationService;
import com.bytedance.dataplatform.ISettings;
import com.bytedance.ies.abmock.debugtool.mock.ConfigMock;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.constants.CommonConstants;
import com.ss.android.sdk.app.ABVidStrategyExp;
import com.ss.android.sdk.app.AbTestApi;
import com.ss.android.sdk.app.AbTestSdkInitTask;
import com.ss.android.ugc.aweme.ab.BgTaskOptAB;
import com.ss.android.ugc.aweme.ab.BooleanLockOpt;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kotlin.Pair;

/* loaded from: classes21.dex */
public class AbTestSdkInitTask extends LegoRunStateTask {
    public volatile String a;

    @Override // com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 524289;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    public AbTestSdkInitTask() {
        new CompositeDisposable();
        this.a = "";
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        CrashlyticsWrapper.log("AbTestSdkInitTask");
        C610102Jk c610102JkLIZIZ = C610102Jk.LIZIZ();
        C610502Jo c610502Jo = new C610502Jo() { // from class: X.0j3v
            @Override // X.C02EK
            public final boolean LJ() {
                return true;
            }

            @Override // X.C02EK
            public final ConfigMock LIZJ() {
                return ConfigMock.INSTANCE;
            }
        };
        c610102JkLIZIZ.LIZJ = c610502Jo;
        if (ConfigMock.INSTANCE != null) {
            c610502Jo.LIZJ().init(context);
        }
        ExperimentManager.init((Application) context, "https://abtest-ch.snssdk.com/common", false, new ISettings() { // from class: X.0AzC
            @Override // com.bytedance.dataplatform.ISettings
            public final Object ig(String str, Type type) {
                new SharePrefCacheItem(str, type);
                SharedPreferences sharedPreferencesLIZ = SharePrefCacheItem.LIZ();
                try {
                    if (type instanceof Class) {
                        Class cls = (Class) type;
                        if (sharedPreferencesLIZ.contains(str)) {
                            if (cls == String.class) {
                                return sharedPreferencesLIZ.getString(str, "");
                            }
                            if (cls == Integer.class) {
                                return Integer.valueOf(sharedPreferencesLIZ.getInt(str, -1000));
                            }
                            if (cls == Float.class) {
                                return Float.valueOf(sharedPreferencesLIZ.getFloat(str, -1000.0f));
                            }
                            if (cls == Long.class) {
                                return Long.valueOf(sharedPreferencesLIZ.getLong(str, -1000L));
                            }
                            if (cls == Boolean.class) {
                                return Boolean.valueOf(sharedPreferencesLIZ.getBoolean(str, false));
                            }
                            if (Set.class.isAssignableFrom(cls)) {
                                return sharedPreferencesLIZ.getStringSet(str, new HashSet());
                            }
                            throw new AssertionError();
                        }
                        return null;
                    }
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.sha21", "gcabcla", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
        }, new ISerializationService() { // from class: X.0Asf
            public final Gson LIZ = new Gson();

            @Override // com.bytedance.dataplatform.ISerializationService
            public final String object2Json(Object obj) {
                return GsonProtectorUtils.toJson(this.LIZ, obj);
            }

            @Override // com.bytedance.dataplatform.ISerializationService
            public final <T> T parseObject(String str, Type type) {
                return (T) GsonProtectorUtils.fromJson(this.LIZ, str, type);
            }
        }, new IExposureService() { // from class: X.0j3z
            @Override // com.bytedance.dataplatform.IExposureService
            public final void LIZ(String str) {
                if (ABVidStrategyExp.LIZIZ()) {
                    if (str != null) {
                        C02EF c02ef = C02EF.LJIIIIZZ;
                        C02EF.LJFF(str);
                    }
                    C02EF c02ef2 = C02EF.LJIIIIZZ;
                    String strLIZJ = C02EF.LIZJ();
                    TeaAgent.setAbSDKVersion(strLIZJ);
                    this.LIZ.a = strLIZJ;
                    CrashlyticsWrapper.log(O.C("ABSDK_COMMERCE_LOG init ", strLIZJ));
                }
            }

            @Override // com.bytedance.dataplatform.IExposureService
            public final void LIZIZ(String str, String str2, String str3) {
                if (ABVidStrategyExp.LIZ() == 1 || ABVidStrategyExp.LIZ() == 2) {
                    if (str3 != null) {
                        C02EF.LJIIIIZZ.getClass();
                        C02EF.LJFF(str3);
                    }
                    AbTestSdkInitTask abTestSdkInitTask = this.LIZ;
                    C02EF.LJIIIIZZ.getClass();
                    abTestSdkInitTask.a = C02EF.LIZJ();
                    C02EF.LIZIZ(new Pair(str, str2));
                }
            }
        }, new INetService() { // from class: X.0VpN
            @Override // com.bytedance.dataplatform.INetService
            public final String request(String str) {
                this.LIZ.getClass();
                try {
                    return ((AbTestApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(AbTestApi.class)).doGet(str, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.sdk.app.AbTestSdkInitTask.4
                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return 0;
                        }
                    }).second).get();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.sd.ap.abt3", "lam137", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
        });
        ExperimentManager.LJIIIIZZ = ((Boolean) BooleanLockOpt.LIZLLL.getValue()).booleanValue();
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (!TextUtils.isEmpty(curUserId)) {
            if (ExperimentManager.LJFF) {
                ExperimentManager.LIZIZ.LJFF(curUserId);
            } else {
                ExperimentManager.LJI = curUserId;
            }
        }
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0j3x
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "AbTestSdkInitTask";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) throws ExecutionException, InterruptedException {
                if (!((Boolean) BgTaskOptAB.LIZJ.getValue()).booleanValue()) {
                    return;
                }
                if (user == null) {
                    this.a.a = "";
                    return;
                }
                String strLIZLLL = ExperimentManager.LIZLLL(user.getUid());
                if (strLIZLLL != null) {
                    C02EF.LJIIIIZZ.getClass();
                    C02EF.LJFF(strLIZLLL);
                }
                AbTestSdkInitTask abTestSdkInitTask = this.a;
                C02EF.LJIIIIZZ.getClass();
                abTestSdkInitTask.a = C02EF.LIZJ();
            }
        });
        AppLog.registerAbSdkVersionCallback(new C1270710j3y(this));
        LocalTest.get().checkAppLogABMockForAutotestLock(context);
    }
}
