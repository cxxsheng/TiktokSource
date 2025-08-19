package com.ss.android.ugc.aweme.setting.services;

import X.AnonymousClass1164;
import X.C038Z;
import X.C0HDD;
import X.C0W4A;
import X.C0W50;
import X.C0W5K;
import X.C0W5M;
import X.C0W66;
import X.C0W6A;
import X.C0W6B;
import X.C0W6C;
import X.C0W6E;
import X.C0W6F;
import X.C0W6G;
import X.C0W6I;
import X.C0XSN;
import X.C1046203wH;
import X.C1092020ePl;
import X.C1465105he;
import X.C1830590xd0;
import X.C19270310Kk;
import X.C19770412Gt;
import X.C2251331CxM;
import X.C2251411CxU;
import X.C2252561CzL;
import X.C236200ov;
import X.C237200p5;
import X.C2401081IsJ;
import X.C243400q5;
import X.C385001Uv;
import X.C407240FrD;
import X.C437401gH;
import X.C784950Ujy;
import X.C784960Ujz;
import X.C807920Vfv;
import X.C816080Vt5;
import X.C821640W4x;
import X.C855730Xaq;
import X.InterfaceC411460Fy1;
import X.InterfaceC820910W2c;
import Y.ACListenerS7S1201000_19;
import Y.ACListenerS9S1101000_19;
import Y.AConsumerS116S0100000_29;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.base.IComponent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.scene.Scene;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.api.IUserCreaterCenterSwitchService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.commercialize.douplus.DouPlusServiceDefaultImpl;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.exifpermission.ExifPermissionSettingManager;
import com.ss.android.ugc.aweme.experiment.UserCreaterCenterSwitchServiceDefaultImpl;
import com.ss.android.ugc.aweme.experiment.WatchHistoryUrlSetting;
import com.ss.android.ugc.aweme.lab.IDouLabService;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeABKt;
import com.ss.android.ugc.aweme.profile.ab.ListenAwemeInProfileSettingsAb;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.IPushFollowerCommentUtils;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ItemData;
import com.ss.android.ugc.aweme.setting.LoadingController;
import com.ss.android.ugc.aweme.setting.WatchHistoryPopupSchemaSetting;
import com.ss.android.ugc.aweme.setting.ab.IMOfflinePushShowDetailAb;
import com.ss.android.ugc.aweme.setting.param.DiggControlParam;
import com.ss.android.ugc.aweme.setting.serverpush.PushSettingsManager;
import com.ss.android.ugc.aweme.setting.serverpush.api.PushSettingsApiManager;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity;
import com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity;
import com.ss.android.ugc.aweme.setting.ui.EnableImGuideBottomSheetFragment;
import com.ss.android.ugc.aweme.setting.ui.LoadingStatusDialog;
import com.ss.android.ugc.aweme.setting.ui.LoginAuthLoadingDialog;
import com.ss.android.ugc.aweme.setting.ui.NoticeSettingCommonConfirmDialog;
import com.ss.android.ugc.aweme.setting.ui.SettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.utils.API;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.Observable;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class SettingServiceImpl extends BaseSettingServiceImpl {
    public static volatile SettingServiceImpl LIZ;

    public static SettingServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SettingServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SettingServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final C0XSN getActivityRouterUtils() {
        return C1092020ePl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final Class<? extends Activity> getDiskManagerClass() {
        return DiskManagerActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl
    public final IDouLabHelper getDouLabHelper() {
        return C0W6F.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final String getHasHelpDeskEntranceSettingsUrl() {
        return C243400q5.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl
    public final C0W6E getHighlightItemManager() {
        return C2251411CxU.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final IPushFollowerCommentUtils getPushFollowerCommentUtils() {
        return C821640W4x.a;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final IPushSettingManager getPushSettingsManager() {
        return PushSettingsManager.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final IVerifyActionManager getVerifyActionManager() {
        return new IVerifyActionManager() { // from class: X.0UhT
            public static final Keva LIZIZ;

            static {
                new Gson();
                LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), "VerifyActionManager", 0);
            }

            @Override // com.ss.android.ugc.aweme.setting.services.IVerifyActionManager
            public final void saveVerifyAction(JSONObject jSONObject) {
                Keva keva;
                if (jSONObject != null && !TextUtils.isEmpty(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) && (keva = LIZIZ) != null) {
                    keva.storeString("verify_action", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final InterfaceC411460Fy1 setSettingChecker() {
        return new InterfaceC411460Fy1() { // from class: X.0lxq
            @Override // X.InterfaceC411460Fy1
            public final void LIZ(C411480Fy3 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (SettingsManager.getInstance().getBooleanValue("privacy_setting_checker_downgrade", false)) {
                    return;
                }
                API api = API.LIZIZ;
                Pair[] pairArr = new Pair[4];
                String str = params.LIZ;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, str);
                String str3 = params.LIZIZ;
                if (str3 == null) {
                    str3 = "";
                }
                pairArr[1] = TuplesKt.to("field", str3);
                String str4 = params.LIZJ;
                if (str4 == null) {
                    str4 = "";
                }
                pairArr[2] = TuplesKt.to("value", str4);
                String str5 = params.LIZLLL;
                if (str5 != null) {
                    str2 = str5;
                }
                pairArr[3] = TuplesKt.to("log_id", str2);
                Intrinsics.checkNotNullExpressionValue(api.check(MapsKt__MapsKt.mapOf(pairArr)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(173), 109), new AConsumerS116S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(174), 109)), "subscribe(...)");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final IDouLabService getDouLabService() {
        C1830590xd0 c1830590xd0 = C1830590xd0.LIZLLL;
        return C1830590xd0.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl
    public final String getListenAwemeTitle() {
        return C816080Vt5.LIZ.getListenAwemeTitle();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final InterfaceC820910W2c getLoadingController() {
        return new InterfaceC820910W2c() { // from class: X.1IQQ
            public final LoadingController LIZ = new LoadingController();

            @Override // X.InterfaceC820910W2c
            public final void LIZ() {
                this.LIZ.setStatusFailed();
            }

            @Override // X.InterfaceC820910W2c
            public final void LIZJ() {
                this.LIZ.unBindContext();
            }

            @Override // X.InterfaceC820910W2c
            public final void LJ() {
                this.LIZ.setStatusLoaded();
            }

            @Override // X.InterfaceC820910W2c
            public final boolean isLoading() {
                return this.LIZ.isLoading();
            }

            @Override // X.InterfaceC820910W2c
            public final void LIZIZ(Context context) {
                this.LIZ.bindContext(context);
            }

            @Override // X.InterfaceC820910W2c
            public final void LIZLLL(long j) {
                this.LIZ.setStatusLoading(j);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final PushSettings getPushSettingsCache() {
        return C437401gH.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final String getUserInfoStr() {
        return C2252561CzL.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean isIMOfflinePushOpen() {
        return IMOfflinePushShowDetailAb.a.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean showOrNot() {
        boolean z = C236200ov.LIZ;
        return C236200ov.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean clipboardCloseDisplay() {
        if (C237200p5.LIZ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean clipboardNoDisplay() {
        if (C237200p5.LIZ() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean clipboardOpenDisplay() {
        if (C237200p5.LIZ() == 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final PushSettings fetchUserSettings() {
        return PushSettingsApiManager.LIZIZ("", false, null);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final int getCollectPushEnable() {
        return C855730Xaq.LIZJ.LIZ(0, "collect_push_enable");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final int getCommentFollowThemeType() {
        return C038Z.LIZ().getInt("sync_bg_to_comment", -1);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean getIMOfflinePushCheckStatus() {
        IMOfflinePushShowDetailAb iMOfflinePushShowDetailAb = IMOfflinePushShowDetailAb.a;
        if (IMOfflinePushShowDetailAb.c == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl
    public final int getReplaceSeriesCover() {
        return C855730Xaq.LIZJ.LIZ(1, "replace_series_cover");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final List<IInterceptor> getRouterInterceptors() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IInterceptor() { // from class: X.0Vym
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "ColorEffectModeSettingInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                Uri uri;
                Uri uri2;
                boolean z;
                if (routeIntent != null) {
                    uri = routeIntent.getUri();
                } else {
                    uri = null;
                }
                boolean zContains$default = StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(uri), (CharSequence) "//setting/color_correct", false, 2, (Object) null);
                if (routeIntent != null) {
                    uri2 = routeIntent.getUri();
                } else {
                    uri2 = null;
                }
                boolean zContains$default2 = StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(uri2), (CharSequence) "//setting/eye_protect", false, 2, (Object) null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("是否拦截=");
                if (!zContains$default && !zContains$default2) {
                    z = false;
                } else {
                    z = true;
                }
                sb.append(z);
                StringBuilderCache.release(sb);
                if (!zContains$default && !zContains$default2) {
                    return false;
                }
                return true;
            }

            public static void LIZ(String str, String str2) {
                ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                Bundle bundle = new Bundle();
                bundle.putString("login_title", str);
                bundle.putString("enter_method", str2);
                loginParamBuilder.LIZLLL = bundle;
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    loginParamBuilder.setActivity(currentActivity);
                }
                iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Uri uri;
                Uri uri2;
                if (routeIntent != null) {
                    uri = routeIntent.getUri();
                } else {
                    uri = null;
                }
                boolean zContains$default = StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(uri), (CharSequence) "//setting/color_correct", false, 2, (Object) null);
                if (routeIntent != null) {
                    uri2 = routeIntent.getUri();
                } else {
                    uri2 = null;
                }
                boolean zContains$default2 = StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(uri2), (CharSequence) "//setting/eye_protect", false, 2, (Object) null);
                if (zContains$default && !C01KL.LIZ()) {
                    if (context != null) {
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                        duxAlertDialogBuilder.title("该机型暂不支持色弱模式");
                        duxAlertDialogBuilder.verticalButton();
                        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "好的", (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                        duxAlertDialogBuilder.show();
                    }
                    return true;
                }
                if (zContains$default2 && !C01KM.LIZ()) {
                    if (context != null) {
                        DuxAlertDialogBuilder duxAlertDialogBuilder2 = new DuxAlertDialogBuilder(context);
                        duxAlertDialogBuilder2.title("该机型暂不支持护眼模式");
                        duxAlertDialogBuilder2.verticalButton();
                        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder2, "好的", (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                        duxAlertDialogBuilder2.show();
                    }
                    return true;
                }
                if (!AccountProxyService.userService().isLogin()) {
                    if (zContains$default) {
                        LIZ(ResUtilKt.getString(R.string.__res_0x7f117be6), "color_correct_setting_page");
                        return true;
                    }
                    if (zContains$default2) {
                        LIZ(ResUtilKt.getString(R.string.__res_0x7f117be7), "eye_protect_setting_page");
                        return true;
                    }
                }
                return false;
            }
        });
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final int getSearchSimilarSwitchStatus() {
        return C855730Xaq.LIZJ.LIZ(0, "search_same_style_permission");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl
    public final int getSeriesCoverUserDetected() {
        return C855730Xaq.LIZJ.LIZ(0, "series_cover_user_detected");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl
    public final int getSimilarCommoditySwitchValue() {
        return C855730Xaq.LIZJ.LIZ(0, "find_similar_items_permission");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean hasFrequentlyVisitedPermission() {
        if (C855730Xaq.LIZJ.LIZ(0, "key_frequently_visited_permission") != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean hasImageCommentSavedPermission() {
        if (C855730Xaq.LIZJ.LIZ(0, "disable_image_comment_saved") != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean hasViewHistoryPermission() {
        if (C855730Xaq.LIZJ.LIZ(0, "key_view_history_permission") != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean hasViewLiveHistoryPermission() {
        if (C855730Xaq.LIZJ.LIZ(0, "key_view_live_history_permission") != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl
    public final boolean isEnableShowHotSoonLogo() {
        return ABManager.getInstance().getBooleanValue(true, "vcd_account_show_hot_soon_logo", 31744, true);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean isQuickTeenDialogOpen() {
        if (C855730Xaq.LIZJ.LIZ(0, "quick_teen_switch_open_show") != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean isUserWithPlayHistory() {
        return ABManager.getInstance().getBooleanValue(true, "user_with_play_history", 31744, true);
    }

    public static ISettingService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISettingService.class, false);
        if (serviceFromMap != null) {
            return (ISettingService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean canReadClipBoard() {
        boolean booleanValue = true;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("enable_pasteboard_get", true);
            return booleanValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.rea42", "genareacli2", "java/lang/Throwable", ProfileManager.VERSION);
            return booleanValue;
        }
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean getAlbumScanPermissionEnable() {
        Keva repo = Keva.getRepo("scan_permission_setting");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        if (repo.getInt("disable_post_item_scan", 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final String getCommunityGuidelinesSchema() {
        String stringValue = SettingsManager.getInstance().getStringValue("community_policy_schema", "https://aweme.snssdk.com/falcon/douyin/policy_center/?hide_nav_bar=1&enter_from=sidebar_setting");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void getQuickTeenSettingValue() {
        C0W5K c0w5k = new C0W5K();
        c0w5k.LJJ(new C0W5M() { // from class: X.0W4q
            @Override // X.C0W5M
            public final void onFailed(Exception exc) {
                ALog.e("get Setting Value:", "fetch data fail");
            }

            @Override // X.C0W5M
            public final void onSuccess(PushSettings pushSettings) {
                C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
                c855730Xaq.LIZLLL(pushSettings.j(), "quick_teen_switch_open");
                c855730Xaq.LIZLLL(pushSettings.a(), "quick_teen_switch_open_show");
                ITeenModeService iTeenModeServiceTeenModeService = ComplianceServiceProvider.teenModeService();
                boolean z = true;
                if (pushSettings.j() != 1) {
                    z = false;
                }
                iTeenModeServiceTeenModeService.setTeenModeQuickSwitchEnable(z);
            }
        });
        c0w5k.sendRequest(new Object[0]);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final int getThemeSwitchShowValue() {
        return C385001Uv.LJ("ab_repo_cold_boot").LIZJ(1, "theme_switch_show", "com/ss/android/ugc/aweme/experiment/ThemeSwitchShowExperiment", "ExpGroup1");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl
    public final boolean getUseCreatorCenterExperimentValue() {
        IUserCreaterCenterSwitchService iUserCreaterCenterSwitchServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUserCreaterCenterSwitchService.class, false);
        if (serviceFromMap != null) {
            iUserCreaterCenterSwitchServiceLIZ = (IUserCreaterCenterSwitchService) serviceFromMap;
        } else {
            iUserCreaterCenterSwitchServiceLIZ = UserCreaterCenterSwitchServiceDefaultImpl.LIZ();
        }
        return iUserCreaterCenterSwitchServiceLIZ.isOpen();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl
    public final boolean isAdvertisingCenterOpen() {
        C784960Ujz c784960UjzLIZ = C784950Ujy.LIZ();
        if (!TextUtils.isEmpty(c784960UjzLIZ.LIZIZ()) && !TextUtils.isEmpty(c784960UjzLIZ.LIZ())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl
    public final boolean isListenAwemeInProfileSettingsAbEnable() {
        Lazy lazy = ListenAwemeInProfileSettingsAb.LIZ;
        if (((Boolean) ListenAwemeInProfileSettingsAb.LIZ.getValue()).booleanValue() && ListenAwemeABKt.LIZ()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        if (r8 == false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.playerkit.model.EffectInfo getColorEffectSettings() {
        /*
            r10 = this;
            com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectManager r0 = com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectManager.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isTeenModeON()
            r1 = 0
            if (r0 != 0) goto L30
            boolean r0 = X.C01KM.LIZ()
            r6 = 1
            r5 = 0
            if (r0 == 0) goto L33
            boolean r0 = com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectManager.LIZJ()
            if (r0 == 0) goto L33
            r9 = 1
        L1f:
            boolean r0 = X.C01KL.LIZ()
            if (r0 == 0) goto L31
            boolean r0 = com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectManager.LIZIZ()
            if (r0 == 0) goto L31
            r8 = 1
        L2c:
            if (r9 != 0) goto L35
            if (r8 != 0) goto L99
        L30:
            return r1
        L31:
            r8 = 0
            goto L2c
        L33:
            r9 = 0
            goto L1f
        L35:
            com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectResManager r0 = com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectResManager.LIZ
            com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectType r0 = com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectType.EFFECT_EYE_PROTECTION
            java.lang.String r2 = com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectResManager.LIZIZ(r0)
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r2)
            if (r0 != 0) goto L99
            android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r2)
            int r0 = X.C20642015jD.LIZIZ
            int r7 = X.C20641515j8.LIZJ(r0)
        L4d:
            if (r8 == 0) goto L97
            com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectResManager r0 = com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectResManager.LIZ
            com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectType r0 = com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectManager.LIZ()
            java.lang.String r2 = com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectResManager.LIZIZ(r0)
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r2)
            if (r0 != 0) goto L97
            android.graphics.Bitmap r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r2)
            int r0 = X.C20642015jD.LIZJ
            int r4 = X.C20641515j8.LIZJ(r0)
        L69:
            r2 = 2
            android.graphics.Bitmap[] r0 = new android.graphics.Bitmap[r2]
            r0[r5] = r3
            r0[r6] = r1
            java.util.List r3 = kotlin.collections.CollectionsKt.listOf(r0)
            java.lang.Float[] r2 = new java.lang.Float[r2]
            float r0 = (float) r7
            r1 = 1120403456(0x42c80000, float:100.0)
            float r0 = r0 / r1
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r2[r5] = r0
            float r0 = (float) r4
            float r0 = r0 / r1
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r2[r6] = r0
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r2)
            com.ss.android.ugc.playerkit.model.EffectInfo r1 = new com.ss.android.ugc.playerkit.model.EffectInfo
            if (r9 != 0) goto L92
            if (r8 == 0) goto L93
        L92:
            r5 = 1
        L93:
            r1.<init>(r6, r3, r0, r5)
            return r1
        L97:
            r4 = 0
            goto L69
        L99:
            r3 = r1
            r7 = 0
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.services.SettingServiceImpl.getColorEffectSettings():com.ss.android.ugc.playerkit.model.EffectInfo");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void cachePushSettings(PushSettings pushSettings) {
        C2401081IsJ.LIZIZ.cachePushSettings(pushSettings);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final Observable<BaseResponse> changeExifPermissionSettingTo(boolean z) {
        return ExifPermissionSettingManager.LIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean isLoginAuthLoadingDialog(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        return dialog instanceof LoginAuthLoadingDialog;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void openDouPlus(Context context) {
        DouPlusServiceDefaultImpl.LIZIZ().openDouPlus(context);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void setCollectPushEnable(int i) {
        C855730Xaq.LIZJ.LIZLLL(i, "collect_push_enable");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void setIMOfflinePushValue(boolean z) {
        IMOfflinePushShowDetailAb iMOfflinePushShowDetailAb = IMOfflinePushShowDetailAb.a;
        IMOfflinePushShowDetailAb.LIZIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void setReplaceSeriesCover(int i) {
        C855730Xaq.LIZJ.LIZLLL(i, "replace_series_cover");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void setSeriesCoverUserDetected(int i) {
        C855730Xaq.LIZJ.LIZLLL(i, "series_cover_user_detected");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void setState(boolean z) {
        boolean z2 = C236200ov.LIZ;
        C236200ov.LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final Intent getDouYinSettingNewVersionActivityIntent(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return new Intent(fragmentActivity, (Class<?>) DouYinSettingNewVersionActivity.class);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final Dialog getLoadingStatusDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LoadingStatusDialog(context);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean isNotificationEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C0HDD.LIZJ(context);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void openShareBackFlowSettingDialog(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        AnonymousClass1164.LIZIZ.LJIIJJI().openShareBackFlowSettingDialog(scene);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean shouldShowDouPlusEntry(User user) {
        DouPlusServiceDefaultImpl.LIZIZ().LIZ();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean shouldShowDouPlusHelper(User user) {
        return DouPlusServiceDefaultImpl.LIZIZ().shouldShowDouPlusHelper(user);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean shouldShowDouShopEntry(User user) {
        return DouPlusServiceDefaultImpl.LIZIZ().shouldShowDouShopEntry(user);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void updatePushSettingsCache(PushSettings pushSettings) {
        Intrinsics.checkNotNullParameter(pushSettings, "pushSettings");
        C437401gH.LIZJ(pushSettings);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final BottomSheetDialogFragment getEnableImGuideBottomSheet(ChatPermission chatPermission) {
        EnableImGuideBottomSheetFragment.Companion.getClass();
        EnableImGuideBottomSheetFragment enableImGuideBottomSheetFragment = new EnableImGuideBottomSheetFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_permission", chatPermission);
        enableImGuideBottomSheetFragment.setArguments(bundle);
        return enableImGuideBottomSheetFragment;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final String getFavoriteSettingText(Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getResources().getString(R.string.__res_0x7f117fb4);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return C407240FrD.LIZ("favorite_on_item_setting_text", string);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final String getFavoriteSettingTitle(Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getResources().getString(R.string.__res_0x7f117fb5);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return C407240FrD.LIZ("favorite_on_item_setting_title", string);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void getSettingValue(final Function1<? super C1465105he, Void> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0W5K c0w5k = new C0W5K();
        c0w5k.LJJ(new C0W5M() { // from class: X.0W5N
            @Override // X.C0W5M
            public final void onFailed(Exception exc) {
            }

            @Override // X.C0W5M
            public final void onSuccess(PushSettings pushSettings) {
                callback.invoke(new C1465105he(pushSettings.LLZLLIL(), Integer.valueOf(pushSettings.LLZLL())));
            }
        });
        c0w5k.sendRequest(new Object[0]);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl
    public final void openVideoHistoryNew(Context context) {
        if (context == null) {
            return;
        }
        SmartRouter.buildRoute(context, (String) WatchHistoryUrlSetting.LIZ.getValue()).open();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final Dialog showNoticeSettingWhenChangeDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return showNoticeSettingWhenChangeDialog(context, context.getResources().getString(R.string.__res_0x7f117ee1));
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void changeAlbumScanPermissionSettingTo(boolean z) {
        Keva repo = Keva.getRepo("scan_permission_setting");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        repo.storeInt("disable_post_item_scan", z ? 1 : 0);
        Iterator it = ((ArrayList) C0W6A.LIZ).iterator();
        while (it.hasNext()) {
            ((C0W6C) it.next()).onChange();
        }
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean openVideoHistoryNewPopWindow(Context context) {
        if (context == null || !Intrinsics.areEqual(C807920Vfv.LIZ.LIZ("visitedVideoHistory", "0"), "0")) {
            return false;
        }
        SmartRouter.buildRoute(context, WatchHistoryPopupSchemaSetting.INSTANCE.getSchema()).open();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean handleOuterTestScheme(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C19770412Gt.LIZ.LIZJ(context, uri);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void mobImPushDetailEvent(String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C0W6G.LIZ.getClass();
        C0W6G.LIZ(enterFrom, z);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final BaseResponse setPushSettingItem(String field, int i) {
        Intrinsics.checkNotNullParameter(field, "field");
        return PushSettingsApiManager.LJII(field, i);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final BaseResponse setSettings(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        BaseResponse baseResponseLJII = PushSettingsApiManager.LJII(key, i);
        Intrinsics.checkNotNullExpressionValue(baseResponseLJII, "setPushSettingItem(...)");
        return baseResponseLJII;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final BaseResponse syncSearchMobileSwitchStatus(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        BaseResponse baseResponseLJIIIZ = PushSettingsApiManager.LJIIIZ(i, from);
        Intrinsics.checkNotNullExpressionValue(baseResponseLJIIIZ, "syncSearchMobileSwitchStatus(...)");
        return baseResponseLJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void updateImPushShowDetail(boolean z, View imPushShowDetailView) {
        Intrinsics.checkNotNullParameter(imPushShowDetailView, "imPushShowDetailView");
        C0W6G.LIZ.getClass();
        C0W6G.LIZIZ(z, imPushShowDetailView);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void setSearchSimilarSwitchValue(final Context context, boolean z) throws Throwable {
        final int i;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        C19270310Kk.LIZIZ.LIZJ().LIZIZ(i, "search_same_style_permission").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0W53
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(BaseResponse baseResponse) {
                Intrinsics.checkNotNullParameter(baseResponse, "baseResponse");
                C855730Xaq.LIZJ.LIZLLL(i, "search_same_style_permission");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                DmtToast.makeNegativeToast(context, R.string.__res_0x7f117d7f).show();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void setSimilarCommoditySwitchValue(final Context context, boolean z) throws Throwable {
        final int i;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        C19270310Kk.LIZIZ.LIZJ().LIZIZ(i, "find_similar_items_permission").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0W5e
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(BaseResponse baseResponse) {
                Intrinsics.checkNotNullParameter(baseResponse, "baseResponse");
                C855730Xaq.LIZJ.LIZLLL(i, "find_similar_items_permission");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                DmtToast.makeNegativeToast(context, R.string.__res_0x7f117d7f).show();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final Dialog showNoticeSettingWhenChangeDialog(Context context, String str) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        C0W4A c0w4a = new C0W4A(context);
        c0w4a.LIZIZ = str;
        String string = context.getResources().getString(R.string.__res_0x7f117ee0);
        if (string != null) {
            c0w4a.LIZJ = string;
        }
        String string2 = context.getResources().getString(R.string.__res_0x7f117ec8);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        c0w4a.LJ = string2;
        String string3 = context.getResources().getString(R.string.__res_0x7f117ed7);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        c0w4a.LIZIZ(string3);
        c0w4a.LJI = new C1046203wH(context);
        c0w4a.LJFF = new ALambdaS886S0100000_2(context, 339);
        NoticeSettingCommonConfirmDialog noticeSettingCommonConfirmDialogLIZ = c0w4a.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(noticeSettingCommonConfirmDialogLIZ);
        C0W50.LIZJ("show");
        return noticeSettingCommonConfirmDialogLIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void landingFromSearch(IComponent iComponent, FrameLayout frameLayout, Intent intent) {
        C2251331CxM.LJ(iComponent, frameLayout, intent);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void sendLikeVideoControlMobEvent(int i, int i2, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C0W66.LIZ(i, i2, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final BottomSheetDialog getSettingControlItemDialog(final Activity activity, final int i, Integer num, final DiggControlParam param, final String enterFrom) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.layout.__res_0x7f0d328c;
        }
        ArrayList arrayList = new ArrayList();
        final SettingControlItemDialog settingControlItemDialog = new SettingControlItemDialog(activity, i, arrayList, iIntValue, param, enterFrom);
        final C0W6I c0w6i = new C0W6I();
        c0w6i.LJJ(new C0W6B() { // from class: X.0W2p
            @Override // X.C0W6B
            public final void onChangeFailed() {
                DmtToast.makeNegativeToast(activity, R.string.__res_0x7f116590).show();
            }

            @Override // X.C0W6B
            public final void onChangeSuccess() {
                C0W1N.LIZIZ.LIZJ(c0w6i.a, "favorite_on_item_permission");
                Activity activity2 = activity;
                DmtToast.makeNegativeToast(activity2, activity2.getResources().getString(R.string.__res_0x7f1150bc)).show();
                EventBusWrapper.post(new C0W2H());
            }
        });
        c0w6i.a = i;
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(settingControlItemDialog, new DialogInterface.OnCancelListener() { // from class: X.0W69
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                int i2 = i;
                C0W6I c0w6i2 = c0w6i;
                C0W66.LIZ(i2, c0w6i2.a, enterFrom);
            }
        });
        Resources resources = activity.getResources();
        String titlePublic = param.getTitlePublic();
        String titleFriends = param.getTitleFriends();
        String descFriends = param.getDescFriends();
        String titleNone = param.getTitleNone();
        String descNone = param.getDescNone();
        if (titlePublic == null) {
            titlePublic = C407240FrD.LIZ("button_sub_desc_all", resources.getString(R.string.__res_0x7f1105a1));
        }
        if (titleFriends == null) {
            titleFriends = C407240FrD.LIZ("button_sub_desc_mutual_follow", resources.getString(R.string.__res_0x7f1150b5));
        }
        if (descFriends == null) {
            descFriends = C407240FrD.LIZ("button_sub_desc_mutual_follow_second", resources.getString(R.string.__res_0x7f1150b6));
        }
        if (titleNone == null) {
            titleNone = C407240FrD.LIZ("button_sub_desc_nobody", resources.getString(R.string.__res_0x7f117e78));
        }
        if (descNone == null) {
            descNone = C407240FrD.LIZ("button_sub_desc_nobody_second_2", activity.getResources().getString(R.string.__res_0x7f1150b1));
        }
        ItemData.Builder builder = new ItemData.Builder();
        builder.withTitle(titlePublic);
        builder.withViewId(R.id.xxh);
        builder.withItemValue(0);
        builder.withItemOnClickListener(new ACListenerS7S1201000_19(settingControlItemDialog, c0w6i, i, enterFrom, 0));
        arrayList.add(builder.build());
        ItemData.Builder builder2 = new ItemData.Builder();
        builder2.withTitle(titleFriends);
        builder2.withDec(descFriends);
        builder2.withViewId(R.id.xxo);
        builder2.withItemValue(2);
        builder2.withItemOnClickListener(new ACListenerS7S1201000_19(settingControlItemDialog, c0w6i, i, enterFrom, 1));
        arrayList.add(builder2.build());
        ItemData.Builder builder3 = new ItemData.Builder();
        builder3.withTitle(titleNone);
        builder3.withDec(descNone);
        builder3.withViewId(R.id.xxt);
        builder3.withItemValue(1);
        builder3.withItemOnClickListener(new View.OnClickListener() { // from class: X.0W65
            @Override // android.view.View.OnClickListener
            public final void onClick(final View view) {
                String strLIZ;
                Activity activity2 = activity;
                DiggControlParam diggControlParam = param;
                final SettingControlItemDialog settingControlItemDialog2 = settingControlItemDialog;
                final C0W6I c0w6i2 = c0w6i;
                final int i2 = i;
                final String str = enterFrom;
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity2);
                duxAlertDialogBuilder.title(activity2.getResources().getString(R.string.__res_0x7f1150b4));
                if (StringUtilsKt.isNonNullOrEmpty(diggControlParam.getDescDialogClose())) {
                    strLIZ = diggControlParam.getDescDialogClose();
                } else {
                    strLIZ = C407240FrD.LIZ("button_sub_desc_nobody_toast_2", activity2.getResources().getString(R.string.__res_0x7f1150ba));
                }
                duxAlertDialogBuilder.message(strLIZ);
                duxAlertDialogBuilder.LJIIJJI(R.string.__res_0x7f111e60, new DialogInterface.OnClickListener() { // from class: X.0W67
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        SettingControlItemDialog settingControlItemDialog3 = settingControlItemDialog2;
                        View view2 = view;
                        C0W6I c0w6i3 = c0w6i2;
                        int i4 = i2;
                        String str2 = str;
                        settingControlItemDialog3.setChecked(view2);
                        c0w6i3.sendRequest("favorite_on_item_permission", 1);
                        C0W66.LIZ(i4, c0w6i3.a, str2);
                        settingControlItemDialog3.dismiss();
                    }
                });
                duxAlertDialogBuilder.LJII(R.string.__res_0x7f110cca, new ACListenerS9S1101000_19(i2, c0w6i2, str, 1));
                C0X1W.LIZJ(duxAlertDialogBuilder.build());
                settingControlItemDialog2.dismiss();
            }
        });
        arrayList.add(builder3.build());
        settingControlItemDialog.setNeedCancelButton(false);
        return settingControlItemDialog;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void startScrollAnimation(IComponent iComponent, ViewGroup viewGroup, RelativeLayout relativeLayout, boolean z, String str, boolean z2) {
        C2251331CxM.LJFF(iComponent, viewGroup, relativeLayout, z, str, z2);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.BaseSettingServiceImpl, com.ss.android.ugc.aweme.setting.services.ISettingService
    public final ISettingControlItemDialog createSettingControlItemDialog(Activity activity, int i, List<ItemData> itemData, Integer num, DiggControlParam diggControlParam, String str) {
        int iIntValue;
        String str2 = str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.layout.__res_0x7f0d328b;
        }
        if (str2 == null) {
            str2 = "setting";
        }
        return new SettingControlItemDialog(activity, i, itemData, iIntValue, diggControlParam, str2);
    }
}
