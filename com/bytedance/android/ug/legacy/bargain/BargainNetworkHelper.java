package com.bytedance.android.ug.legacy.bargain;

import X.C084H;
import X.C1522770pcW;
import X.C420701da;
import Y.ACallableS392S0100000_4;
import Y.AContinuationS95S1100000_25;
import android.content.Context;
import bolts.Task;
import com.bytedance.android.ug.legacy.bargain.BargainNetworkHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS986S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes19.dex */
public final class BargainNetworkHelper {
    public static Keva LIZIZ;
    public static String LIZ = "";
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static String LJ = "";
    public static String LJFF = "";
    public static String LJI = "";
    public static String LJII = "";
    public static String LJIIIIZZ = "";
    public static final BargainTaskApi LJIIIZ = (BargainTaskApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(BargainTaskApi.class);
    public static final Map<String, Integer> LJIIJ = new LinkedHashMap();

    public interface BargainTaskApi {
        @FormUrlEncoded
        @POST("/aweme/v2/startup/popups/")
        Observable<C420701da> getStartupPopupResponse(@Header("x-tt-request-tag") String str, @Field("launch_mode") String str2, @Field("req_from") String str3, @Field("launch_method") String str4, @Query("diversion_channel") String str5, @Query("diversion_user_type") String str6, @Query("luckydog_cross_token") String str7, @Query("luckydog_task_type") String str8, @Query("gd_label") String str9, @Query("diversion_channel_type") String str10);

        @POST("/activities/task/done/")
        Observable<C084H> uploadTaskDone(@Query("token") String str);
    }

    public static Keva LIZIZ() {
        IAccountUserService iAccountUserServiceUserService;
        String curUserId;
        IAccountService iAccountService = AccountProxyService.get();
        if (iAccountService != null) {
            iAccountUserServiceUserService = iAccountService.userService();
        } else {
            iAccountUserServiceUserService = null;
        }
        if (iAccountUserServiceUserService == null || (curUserId = iAccountUserServiceUserService.getCurUserId()) == null) {
            curUserId = "0";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BargainCountDownTask");
        sb.append(curUserId);
        String strRelease = StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(LIZ, "0")) {
            LIZ = curUserId;
            LIZIZ = Keva.getRepo(strRelease);
        } else if (!Intrinsics.areEqual(LIZ, curUserId)) {
            LIZIZ = Keva.getRepo(strRelease);
            LIZ = curUserId;
        }
        Keva keva = LIZIZ;
        if (keva == null) {
            Keva repo = Keva.getRepo(strRelease);
            Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
            return repo;
        }
        return keva;
    }

    public static void LIZ(C1522770pcW c1522770pcW) {
        String string = LIZIZ().getString("compensation", "");
        Intrinsics.checkNotNull(string);
        if (StringsKt__StringsKt.isBlank(string)) {
            ALog.e("bargain_count_down", "TaskHelper compensation: token name is blank");
            return;
        }
        Map<String, Integer> map = LJIIJ;
        if (map.containsKey(string)) {
            Integer num = (Integer) ((LinkedHashMap) map).get(string);
            if (num != null) {
                if (num.intValue() == 0) {
                    Task.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT).continueWith(new AContinuationS95S1100000_25(c1522770pcW, string, 0));
                    return;
                } else if (num.intValue() == 1) {
                    Task.delay(20000L).continueWith(new AContinuationS95S1100000_25(c1522770pcW, string, 1));
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TaskHelper compensation has retried max times, abort: ");
            sb.append(string);
            CrashlyticsWrapper.log(6, "bargain_count_down", StringBuilderCache.release(sb));
            map.remove(string);
            LIZIZ().storeString("compensation", "");
            return;
        }
        map.put(string, 0);
        LIZLLL(c1522770pcW, string, new ALambdaS986S0100000_50(c1522770pcW, 5));
    }

    public static void LIZLLL(final C1522770pcW c1522770pcW, final String token, final Function2 function2) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (StringsKt__StringsKt.isBlank(token)) {
            ALog.e("bargain_count_down", "TaskHelper upload: token is blank");
        } else {
            LJIIIZ.uploadTaskDone(token).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C084H>() { // from class: X.08CX
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    CrashlyticsWrapper.log(6, "bargain_count_down", "BargainNetworkHelper, Bargain UploadTaskDone Network failed");
                    BargainNetworkHelper.LIZIZ().storeString("compensation", token);
                    Task.callInBackground(new ACallableS392S0100000_4(c1522770pcW, 4));
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, null);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.Observer
                public final void onNext(C084H c084h) {
                    Integer numValueOf;
                    String strLIZJ;
                    String strLIZJ2;
                    C084H t2 = c084h;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    if (t2.LIZJ() == 0) {
                        C08CY c08cyLIZ = t2.LIZ();
                        Object objValueOf = null;
                        if (c08cyLIZ != null) {
                            numValueOf = Integer.valueOf(c08cyLIZ.LIZIZ());
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            if (numValueOf.intValue() == 0) {
                                try {
                                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                                    Context applicationContext = appContextManager.getApplicationContext();
                                    C08CY c08cyLIZ2 = t2.LIZ();
                                    if (c08cyLIZ2 == null || (strLIZJ2 = c08cyLIZ2.LIZJ()) == null) {
                                        strLIZJ2 = "";
                                    }
                                    DmtToast.makeNeutralToast(applicationContext, strLIZJ2, 0, 2, UIUtils.getScreenHeight(appContextManager.getApplicationContext()) / 2).show();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.bar1.BargainNetworkHelper$upload$1", "onex", "java/lang/Exception", ProfileManager.VERSION);
                                    Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                                    C08CY c08cyLIZ3 = t2.LIZ();
                                    if (c08cyLIZ3 == null || (strLIZJ = c08cyLIZ3.LIZJ()) == null) {
                                        strLIZJ = "";
                                    }
                                    DuxToast.showText(applicationContext2, strLIZJ);
                                }
                                BargainNetworkHelper.LIZIZ().storeString("compensation", "");
                                Function2<Boolean, String, Unit> function22 = function2;
                                if (function22 != 0) {
                                    Boolean bool = Boolean.TRUE;
                                    C08CY c08cyLIZ4 = t2.LIZ();
                                    if (c08cyLIZ4 != null) {
                                        objValueOf = c08cyLIZ4.LIZJ();
                                    }
                                    function22.invoke(bool, objValueOf);
                                    return;
                                }
                                return;
                            }
                            if (numValueOf.intValue() == 1) {
                                ALog.e("bargain_count_down", "BargainNetworkHelper, Bargain UploadTaskDone but failed, status = 1");
                                BargainNetworkHelper.LIZIZ().storeString("compensation", token);
                                Task.callInBackground(new ACallableS392S0100000_4(c1522770pcW, 5));
                                Function2<Boolean, String, Unit> function23 = function2;
                                if (function23 != null) {
                                    function23.invoke(Boolean.FALSE, null);
                                    return;
                                }
                                return;
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("BargainNetworkHelper, Bargain UploadTaskDone unknown, status = ");
                        C08CY c08cyLIZ5 = t2.LIZ();
                        if (c08cyLIZ5 != null) {
                            objValueOf = Integer.valueOf(c08cyLIZ5.LIZIZ());
                        }
                        sb.append(objValueOf);
                        StringBuilderCache.release(sb);
                    }
                }
            });
        }
    }

    public static void LIZJ(String diversionChannel, String diversionType, String crossToken, String taskType, String gdLabel, String diversionChannelType) {
        Intrinsics.checkNotNullParameter(diversionChannel, "diversionChannel");
        Intrinsics.checkNotNullParameter(diversionType, "diversionType");
        Intrinsics.checkNotNullParameter(crossToken, "crossToken");
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        Intrinsics.checkNotNullParameter(gdLabel, "gdLabel");
        Intrinsics.checkNotNullParameter(diversionChannelType, "diversionChannelType");
        LIZLLL = diversionChannel;
        LJI = diversionType;
        LJII = crossToken;
        LJIIIIZZ = taskType;
        LJFF = gdLabel;
        LJ = diversionChannelType;
        DiversionKeyStoreManager diversionKeyStoreManager = new DiversionKeyStoreManager();
        diversionKeyStoreManager.LIZ().storeString("channel", diversionChannel);
        diversionKeyStoreManager.LIZ().storeString("type", diversionType);
        diversionKeyStoreManager.LIZ().storeString("cross_token", crossToken);
        diversionKeyStoreManager.LIZ().storeString("task_type", taskType);
        diversionKeyStoreManager.LIZ().storeString("gd_label", gdLabel);
        diversionKeyStoreManager.LIZ().storeString("diversion_channel_type", diversionChannelType);
    }
}
