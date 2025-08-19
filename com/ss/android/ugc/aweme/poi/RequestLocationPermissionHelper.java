package com.ss.android.ugc.aweme.poi;

import X.C0X5G;
import X.C1002310c54;
import X.C15LT;
import X.C15LU;
import X.C15LY;
import X.C15LZ;
import X.C1794060wg5;
import X.C20545315Ku;
import X.C20545615Kx;
import X.C20545915La;
import X.C2401111IsM;
import X.C979750bUg;
import X.C990250blc;
import X.FragmentC1794040wg3;
import X.InterfaceC1794050wg4;
import X.InterfaceC20545415Kv;
import Y.ACListenerS261S0200000_42;
import Y.ACListenerS9S1400000_42;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.collect.setting.PoiCollectPageLocationSetting;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.AwemeLocationException;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.location.permission.DialogFragment;
import com.ss.android.ugc.aweme.location.permission.LocationCommonClickOutsideTimeDiffForMobSetting;
import com.ss.android.ugc.aweme.location.permission.bottombarv2.BottomBarV2Fragment;
import com.ss.android.ugc.aweme.location.permission.guide.FloatGuideInSettingActivity;
import com.ss.android.ugc.aweme.location.permission.guide.GuideAnimUtil;
import com.ss.android.ugc.aweme.poi.RequestLocationPermissionHelper;
import com.ss.android.ugc.aweme.poi.bean.InAppDialogStyle;
import com.ss.android.ugc.aweme.poi.experiment.InAppPermissionStyleExperiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import defpackage.h2;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes38.dex */
public final class RequestLocationPermissionHelper {
    public static final Lazy<RequestLocationPermissionHelper> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS340S0000000_42.get$arr$(233));
    public boolean LIZ;
    public long LIZIZ;

    public static EventMapBuilder LIZJ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("extra_report_params", str);
        }
        return eventMapBuilderNewBuilder;
    }

    public static boolean LJIIJJI(C20545615Kx c20545615Kx) {
        C20545915La c20545915La = c20545615Kx.LIZ;
        if (c20545915La != null && c20545915La.LJ) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(float f) {
        long j = Keva.getRepo("poi_repo").getLong("keva_key_location_service_switch_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j > 0 && (jCurrentTimeMillis - j) / 3600000.0f <= f) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (!HeliosOptimize.shouldSkip(102609, activity)) {
            Object[] objArr = {"android.permission.ACCESS_FINE_LOCATION"};
            if (!HeliosOptimize.shouldSkip(102609, activity, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Z");
                extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-894521153));
                extraInfo.setHashTokenValue(-894521153);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102609, "android/app/Activity", "shouldShowRequestPermissionRationale", activity, objArr, "boolean", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    return ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                }
            }
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION");
    }

    public static boolean LIZ(float f, String str) {
        long j = Keva.getRepo("poi_repo").getLong(str, 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j > 0 && (jCurrentTimeMillis - j) / 3600000.0f <= f) {
            return false;
        }
        return true;
    }

    public static boolean LJIIL(String str, InAppDialogStyle inAppDialogStyle) {
        NearbyPageType nearbyPageTypeLIZ;
        if (inAppDialogStyle != InAppDialogStyle.BOTTOM_BAR) {
            h2 h2Var = InAppPermissionStyleExperiment.LIZ;
            if (str != null) {
                nearbyPageTypeLIZ = C979750bUg.LIZ(str);
            } else {
                nearbyPageTypeLIZ = null;
            }
            if (((h2) InAppPermissionStyleExperiment.LIZIZ.getValue()).LIZIZ()) {
                if (nearbyPageTypeLIZ != NearbyPageType.TAB_GROUP_BUY && nearbyPageTypeLIZ != NearbyPageType.PAGE_GROUP_BUY) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public final void LJFF(Activity activity, String enterFrom, Continuation continuation) {
        this.LIZ = true;
        Boolean bool = Boolean.TRUE;
        kotlin.Result.m1866constructorimpl(bool);
        continuation.resumeWith(bool);
        this.LIZIZ = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        FloatGuideInSettingActivity.Companion.LIZ(activity, GuideAnimUtil.AnimType.PERMISSION, enterFrom);
    }

    public static void LJI(int i, String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(str3);
        eventMapBuilderLIZJ.appendParam("cert_token", str2);
        eventMapBuilderLIZJ.appendParam("enter_from", str);
        eventMapBuilderLIZJ.appendParam("is_identified_by_time", i);
        Map<String, String> mapBuilder = eventMapBuilderLIZJ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("location_sys_pop_up_show", mapBuilder);
    }

    public final void LJ(Activity activity, String str, final C15LU c15lu, final C20545615Kx c20545615Kx) {
        FragmentActivity fragmentActivity;
        String str2;
        this.LIZ = true;
        this.LIZIZ = System.currentTimeMillis();
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        C1794060wg5 c1794060wg5 = new C1794060wg5(fragmentActivity);
        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        RouteOutCertDataHelper routeOutCertDataHelper = RouteOutCertDataHelper.INSTANCE;
        routeOutCertDataHelper.injectRouteOutCertIdToIntent("137335298", intent);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        routeOutCertDataHelper.injectBizReportParamsToIntent(intent, MapsKt__MapsKt.toMap(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", str2))));
        InterfaceC1794050wg4 interfaceC1794050wg4 = new InterfaceC1794050wg4() { // from class: X.15LX
            @Override // X.InterfaceC1794050wg4
            public final void LIZ(int i) {
                String str3;
                Activity activity2;
                if (i == 309) {
                    this.LIZ.LIZ = false;
                    WeakReference<Activity> weakReference = FloatGuideInSettingActivity.f;
                    if (weakReference != null && (activity2 = weakReference.get()) != null) {
                        activity2.finish();
                    }
                    C20545615Kx c20545615Kx2 = c20545615Kx;
                    SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
                    if (companion.isLocationServiceEnabled()) {
                        str3 = "on";
                    } else {
                        str3 = "off";
                    }
                    C15LY.LIZJ("location_inapp_serve_status", c20545615Kx2, str3, new ALambdaS926S0100000_42(this.LIZ, 376));
                    if (companion.isLocationServiceEnabled()) {
                        C15LU c15lu2 = c15lu;
                        if (c15lu2 != null) {
                            c15lu2.onPermissionGranted();
                            return;
                        }
                        return;
                    }
                    C15LU c15lu3 = c15lu;
                    if (c15lu3 == null) {
                        return;
                    }
                    c15lu3.LIZ(10006, "在设置页打开定位服务开关失败");
                }
            }
        };
        FragmentC1794040wg3 fragmentC1794040wg3 = c1794060wg5.LIZ;
        fragmentC1794040wg3.a.put(309, interfaceC1794050wg4);
        fragmentC1794040wg3.startActivityForResult(intent, 309);
        if (str != null) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            FloatGuideInSettingActivity.Companion.LIZ(activity, GuideAnimUtil.AnimType.SERVICE, str);
        }
    }

    @Deprecated(message = "请不要使用该方法，如果需要使用该方法请联系@cassie.wang")
    public final void LJII(Activity activity, Cert certification, C20545915La c20545915La, C15LU c15lu, String enterFrom, String str) {
        boolean z;
        C15LT c15lt;
        boolean z2;
        C15LT c15lt2;
        Intrinsics.checkNotNullParameter(certification, "certification");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (companion.isLocationEnabled()) {
            c15lu.onPermissionGranted();
            return;
        }
        C20545615Kx c20545615Kx = new C20545615Kx(c20545915La, enterFrom, certification);
        c20545615Kx.LIZLLL = c15lu;
        c20545615Kx.LJ = str;
        c20545615Kx.LJI = activity;
        C15LZ c15lz = null;
        boolean z3 = true;
        if (companion.isLocationPermissionsGranted() && !companion.isLocationServiceEnabled()) {
            String strCertToken = certification.certToken();
            if (c20545915La != null) {
                z3 = c20545915La.LIZIZ;
                c15lz = c20545915La.LIZLLL;
            }
            LJIIIIZZ(activity, enterFrom, c15lu, strCertToken, 0.0f, z3, c15lz, str, c20545615Kx);
            return;
        }
        if (companion.isLocationServiceEnabled() && !companion.isLocationPermissionsGranted()) {
            if (c20545915La != null) {
                z2 = c20545915La.LIZ;
                z3 = c20545915La.LIZIZ;
                c15lz = c20545915La.LIZLLL;
                c15lt2 = c20545915La.LIZJ;
            } else {
                z2 = true;
                c15lt2 = null;
            }
            LJIIJ(activity, certification, enterFrom, c15lu, z2, z3, true, 0.0f, 0.0f, c15lz, c15lt2, str, c20545615Kx);
            return;
        }
        if (c20545915La != null) {
            z = c20545915La.LIZ;
            z3 = c20545915La.LIZIZ;
            c15lz = c20545915La.LIZLLL;
            c15lt = c20545915La.LIZJ;
        } else {
            z = true;
            c15lt = null;
        }
        LJIIJ(activity, certification, enterFrom, c15lu, z, z3, false, 0.0f, 0.0f, c15lz, c15lt, str, c20545615Kx);
    }

    public final void LJIIIZ(Activity activity, Cert certification, String enterFrom, C15LU c15lu, C20545915La c20545915La, Boolean bool) {
        String str;
        boolean zIsLocationEnabled;
        String str2;
        boolean zIsLocationPermissionsGranted;
        boolean z;
        C15LT c15lt;
        String str3;
        boolean z2;
        C15LT c15lt2;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(certification, "certification");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C15LZ c15lz = null;
        if (c20545915La != null) {
            str = c20545915La.LJIIIIZZ;
        } else {
            str = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, "scene_type_collect_full_page");
        if (zAreEqual) {
            zIsLocationEnabled = C2401111IsM.LIZIZ.LJL((String) PoiCollectPageLocationSetting.LIZLLL.getValue());
        } else if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabledAllowCache();
        } else {
            zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        }
        if (zIsLocationEnabled) {
            if (c15lu != null) {
                c15lu.onPermissionGranted();
                return;
            }
            return;
        }
        if (c20545915La != null) {
            str2 = c20545915La.LJI;
        } else {
            str2 = null;
        }
        C20545615Kx c20545615Kx = new C20545615Kx(c20545915La, enterFrom, certification);
        c20545615Kx.LIZLLL = c15lu;
        c20545615Kx.LJ = str2;
        c20545615Kx.LJI = activity;
        if (zAreEqual) {
            zIsLocationPermissionsGranted = C2401111IsM.LIZIZ.LLJLLIL((String) PoiCollectPageLocationSetting.LIZLLL.getValue());
        } else if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            zIsLocationPermissionsGranted = SimpleLocationHelper.Companion.isLocationPermissionsGrantedAllowCache();
        } else {
            zIsLocationPermissionsGranted = SimpleLocationHelper.Companion.isLocationPermissionsGranted();
        }
        boolean z3 = true;
        if (zIsLocationPermissionsGranted && !SimpleLocationHelper.Companion.isLocationServiceEnabled()) {
            String strCertToken = certification.certToken();
            if (c20545915La != null) {
                z3 = c20545915La.LIZIZ;
                c15lz = c20545915La.LIZLLL;
                str5 = c20545915La.LJI;
            } else {
                str5 = null;
            }
            LJIIIIZZ(activity, enterFrom, c15lu, strCertToken, 48.0f, z3, c15lz, str5, c20545615Kx);
            return;
        }
        if (SimpleLocationHelper.Companion.isLocationServiceEnabled() && !zIsLocationPermissionsGranted) {
            if (c20545915La != null) {
                z2 = c20545915La.LIZ;
                z3 = c20545915La.LIZIZ;
                c15lz = c20545915La.LIZLLL;
                c15lt2 = c20545915La.LIZJ;
                str4 = c20545915La.LJI;
            } else {
                z2 = true;
                c15lt2 = null;
                str4 = null;
            }
            LJIIJ(activity, certification, enterFrom, c15lu, z2, z3, true, 48.0f, 48.0f, c15lz, c15lt2, str4, c20545615Kx);
            return;
        }
        if (c20545915La != null) {
            z = c20545915La.LIZ;
            z3 = c20545915La.LIZIZ;
            c15lz = c20545915La.LIZLLL;
            c15lt = c20545915La.LIZJ;
            str3 = c20545915La.LJI;
        } else {
            z = true;
            c15lt = null;
            str3 = null;
        }
        LJIIJ(activity, certification, enterFrom, c15lu, z, z3, false, 48.0f, 48.0f, c15lz, c15lt, str3, c20545615Kx);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [com.ss.android.ugc.aweme.poi.RequestLocationPermissionHelper$openInAppLocationSwitchDialog$1, kotlin.jvm.internal.Lambda] */
    public final void LJIIIIZZ(final Activity activity, final String str, final C15LU c15lu, final String str2, float f, boolean z, C15LZ c15lz, final String str3, final C20545615Kx c20545615Kx) {
        AwemeLocationException awemeLocationException;
        LocationException exceptionInfo;
        InAppDialogStyle inAppDialogStyle;
        String str4;
        String string;
        String str5;
        String string2;
        String str6;
        String string3;
        String str7;
        String string4;
        C15LZ c15lz2;
        C15LZ c15lz3;
        if (activity == null) {
            return;
        }
        try {
            if (SimpleLocationHelper.Companion.isLocationServiceEnabledWithException()) {
                if (c15lu != null) {
                    c15lu.onPermissionGranted();
                    return;
                }
                return;
            }
            if (!LJIIJJI(c20545615Kx) && !LIZIZ(f)) {
                if (c15lu != null) {
                    c15lu.LIZ(10000, "在48小时内已经询问过打开位置服务弹窗");
                    return;
                }
                return;
            }
            if (z) {
                c20545615Kx.LJII = true;
                if (!LJIIJJI(c20545615Kx)) {
                    Keva.getRepo("poi_repo").storeLong("keva_key_location_service_switch_time", System.currentTimeMillis());
                }
                C20545915La c20545915La = c20545615Kx.LIZ;
                if (c20545915La != null && (c15lz3 = c20545915La.LIZLLL) != null && c15lz3.LJ) {
                    LJ(activity, str, c15lu, c20545615Kx);
                    return;
                }
                if (c15lu != null) {
                    c15lu.onPermissionEvent(3, "将展示定位开关InApp弹窗");
                }
                InAppDialogStyle inAppDialogStyle2 = InAppDialogStyle.BOTTOM;
                C20545915La c20545915La2 = c20545615Kx.LIZ;
                if (c20545915La2 != null && (c15lz2 = c20545915La2.LIZLLL) != null) {
                    inAppDialogStyle = c15lz2.LJFF;
                } else {
                    inAppDialogStyle = null;
                }
                if (inAppDialogStyle2 == inAppDialogStyle) {
                    c20545615Kx.LJFF = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.poi.RequestLocationPermissionHelper$openInAppLocationSwitchDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            this.this$0.LJ(activity, str, c15lu, c20545615Kx);
                            return Unit.INSTANCE;
                        }
                    };
                    DialogFragment.Companion.getClass();
                    DialogFragment.Companion.LIZJ(c20545615Kx);
                    return;
                }
                DmtDialog.Builder builder = new DmtDialog.Builder(activity);
                if (c15lz != null) {
                    str4 = c15lz.LIZ;
                } else {
                    str4 = null;
                }
                if (TextUtils.isEmpty(str4)) {
                    string = activity.getString(R.string.__res_0x7f1169e9);
                } else if (c15lz != null) {
                    string = c15lz.LIZ;
                } else {
                    string = null;
                }
                builder.setTitle(string);
                if (c15lz != null) {
                    str5 = c15lz.LIZIZ;
                } else {
                    str5 = null;
                }
                if (TextUtils.isEmpty(str5)) {
                    string2 = activity.getString(R.string.__res_0x7f1169e8);
                } else if (c15lz != null) {
                    string2 = c15lz.LIZIZ;
                } else {
                    string2 = null;
                }
                builder.setMessage(string2);
                if (c15lz != null) {
                    str6 = c15lz.LIZJ;
                } else {
                    str6 = null;
                }
                if (TextUtils.isEmpty(str6)) {
                    string3 = activity.getString(R.string.__res_0x7f1169e7);
                } else if (c15lz != null) {
                    string3 = c15lz.LIZJ;
                } else {
                    string3 = null;
                }
                builder.setPositiveButton(string3, new ACListenerS9S1400000_42(this, activity, str, c15lu, str2, str3, c20545615Kx, 0));
                if (c15lz != null) {
                    str7 = c15lz.LIZLLL;
                } else {
                    str7 = null;
                }
                if (TextUtils.isEmpty(str7)) {
                    string4 = activity.getString(R.string.__res_0x7f1169e6);
                } else if (c15lz != null) {
                    string4 = c15lz.LIZLLL;
                } else {
                    string4 = null;
                }
                builder.setNegativeButton(string4, new ACListenerS261S0200000_42(c15lu, c20545615Kx, 3));
                InterfaceC20545415Kv interfaceC20545415Kv = C20545315Ku.LIZ;
                Intrinsics.checkNotNull(builder);
                C20545315Ku.LIZJ(activity, new C0X5G(activity, builder), c20545615Kx);
                DmtDialog dmtDialogCreate = builder.create();
                Intrinsics.checkNotNullExpressionValue(dmtDialogCreate, "create(...)");
                C15LY.LIZJ("location_inapp_serve_show", c20545615Kx, null, null);
                Dialog dialogShowDmtDialog = dmtDialogCreate.showDmtDialog();
                dialogShowDmtDialog.setCanceledOnTouchOutside(false);
                dialogShowDmtDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.15JC
                    @Override // android.content.DialogInterface.OnKeyListener
                    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                        if (i == 4 && keyEvent != null && keyEvent.getAction() == 1) {
                            C15LY.LIZJ("location_inapp_serve_click", c20545615Kx, "back", null);
                            C15LU c15lu2 = c15lu;
                            if (c15lu2 != null) {
                                c15lu2.LIZ(10008, "用户在打开定位服务的inapp弹窗后通过back关闭弹窗");
                            }
                        }
                        return false;
                    }
                });
                return;
            }
            if (c15lu == null) {
                return;
            }
            c15lu.LIZ(10007, "业务方并没有传打开位置开关");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.req21", "oploc1ser", "java/lang/Exception", ProfileManager.VERSION);
            if (c15lu != null) {
                c15lu.LIZ(10017, "检测系统定位服务开关状态失败");
            }
            if ((e instanceof AwemeLocationException) && (awemeLocationException = (AwemeLocationException) e) != null && (exceptionInfo = awemeLocationException.getExceptionInfo()) != null) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("desc", exceptionInfo.getDetailMessage());
                eventMapBuilder.appendParam(Scene.SCENE_SERVICE, "RequestLocationPermissionHelper");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("location_check_service_status_failed", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.poi.location.permission.LocationMobUtil", "com.ss.android.ugc.aweme.poi.location.permission.LocationMobUtil", "mobServiceStatusException", "(Ljava/lang/String;Ljava/lang/Exception;)V", "0");
            }
        }
    }

    public final void LJIIJ(final Activity activity, final Cert cert, final String str, final C15LU c15lu, final boolean z, final boolean z2, final boolean z3, float f, final float f2, final C15LZ c15lz, final C15LT c15lt, final String str2, final C20545615Kx c20545615Kx) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean zLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestInner: shouldShowPermissionInAppDialog = ");
        sb.append(z);
        sb.append(", shouldShowServiceInAppDialog = ");
        sb.append(z2);
        sb.append(", isOpenLocationSwitch = ");
        sb.append(z3);
        sb.append(", locationPermissionTimeInterval = ");
        sb.append(f);
        sb.append(", locationServiceTimeInterval = ");
        sb.append(f2);
        sb.append(", serviceShouldDirectlyJump = ");
        InAppDialogStyle inAppDialogStyle = null;
        if (c15lz != null) {
            boolValueOf = Boolean.valueOf(c15lz.LJ);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", inAppShouldDirectlyJump = ");
        if (c15lt != null) {
            boolValueOf2 = Boolean.valueOf(c15lt.LJII);
        } else {
            boolValueOf2 = null;
        }
        sb.append(boolValueOf2);
        StringBuilderCache.release(sb);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (!LJIIJJI(c20545615Kx)) {
            if (c15lt != null) {
                inAppDialogStyle = c15lt.LJI;
            }
            if (LJIIL(str, inAppDialogStyle)) {
                zLIZ = LIZ(f, "keva_key_location_permission_bottom_bar_show_time");
            } else {
                zLIZ = LIZ(f, "keva_key_location_permission_dialog_show_time");
            }
            if (!zLIZ) {
                if (c15lu != null) {
                    c15lu.LIZ(10001, "在48小时内已经询问过打开定位权限");
                    return;
                }
                return;
            }
        }
        if (activity == null) {
            return;
        }
        if (c15lu != null) {
            c15lu.onPermissionEvent(1, "将立即开始请求权限");
        }
        final boolean zLIZLLL = LIZLLL(activity);
        if (zLIZLLL) {
            LJI(0, str, cert.certToken(), str2);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, cert);
        ezPermissionRequestBuilderWith.permissions(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}));
        ezPermissionRequestBuilderWith.onPermanentDenied(new PermissionOnPermanentDeniedListener() { // from class: X.15LR
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v111, types: [com.ss.android.ugc.aweme.poi.RequestLocationPermissionHelper$openInAppPermissionDialog$1, kotlin.jvm.internal.Lambda] */
            /* JADX WARN: Type inference failed for: r10v3, types: [X.15JE] */
            @Override // com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener
            public final void onPermanentDenied(List<String> deniedList, final Continuation<? super Boolean> continuation) {
                InAppDialogStyle inAppDialogStyle2;
                InAppDialogStyle inAppDialogStyle3;
                String str3;
                String string;
                String str4;
                String string2;
                String str5;
                String string3;
                String str6;
                String string4;
                String str7;
                String str8;
                String str9;
                String str10;
                int iIntValue;
                String str11;
                String str12;
                Object objCreateFailure;
                C15LT c15lt2;
                C15LT c15lt3;
                C15LT c15lt4;
                InAppDialogStyle inAppDialogStyle4;
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                RequestLocationPermissionHelper requestLocationPermissionHelper = this.LIZ;
                Activity activity2 = activity;
                requestLocationPermissionHelper.getClass();
                boolean zLIZLLL2 = RequestLocationPermissionHelper.LIZLLL(activity2);
                if (!zLIZLLL) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("requestInner: denied, timeDiff = ");
                    sb2.append(jCurrentTimeMillis2);
                    CrashlyticsWrapper.log("LocPermission", StringBuilderCache.release(sb2));
                    Lazy lazy = LocationCommonClickOutsideTimeDiffForMobSetting.LIZ;
                    if (jCurrentTimeMillis2 > ((Number) lazy.getValue()).longValue() && !zLIZLLL2) {
                        RequestLocationPermissionHelper requestLocationPermissionHelper2 = this.LIZ;
                        String str13 = str;
                        String strCertToken = cert.certToken();
                        String str14 = str2;
                        requestLocationPermissionHelper2.getClass();
                        RequestLocationPermissionHelper.LJI(1, str13, strCertToken, str14);
                        RequestLocationPermissionHelper requestLocationPermissionHelper3 = this.LIZ;
                        String str15 = str2;
                        requestLocationPermissionHelper3.getClass();
                        EventMapBuilder eventMapBuilderLIZJ = RequestLocationPermissionHelper.LIZJ(str15);
                        eventMapBuilderLIZJ.appendParam("enter_from", str);
                        eventMapBuilderLIZJ.appendParam("cert_token", cert.certToken());
                        eventMapBuilderLIZJ.appendParam("is_identified_by_time", 1);
                        eventMapBuilderLIZJ.appendParam("status", "blank");
                        Map<String, String> mapBuilder = eventMapBuilderLIZJ.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        C1002310c54.LIZJ("location_sys_pop_up_click", mapBuilder);
                    }
                    RequestLocationPermissionHelper requestLocationPermissionHelper4 = this.LIZ;
                    String str16 = str2;
                    requestLocationPermissionHelper4.getClass();
                    EventMapBuilder eventMapBuilderLIZJ2 = RequestLocationPermissionHelper.LIZJ(str16);
                    eventMapBuilderLIZJ2.appendParam("enter_from", str);
                    eventMapBuilderLIZJ2.appendParam("cert_token", cert.certToken());
                    eventMapBuilderLIZJ2.appendParam("time_diff", jCurrentTimeMillis2);
                    eventMapBuilderLIZJ2.appendParam("time_diff_threshold", ((Number) lazy.getValue()).longValue());
                    Map<String, String> mapBuilder2 = eventMapBuilderLIZJ2.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                    C1002310c54.LIZJ("location_sys_pop_up_special_callback_time_diff", mapBuilder2);
                } else if (!zLIZLLL2) {
                    RequestLocationPermissionHelper requestLocationPermissionHelper5 = this.LIZ;
                    String str17 = str2;
                    requestLocationPermissionHelper5.getClass();
                    EventMapBuilder eventMapBuilderLIZJ3 = RequestLocationPermissionHelper.LIZJ(str17);
                    eventMapBuilderLIZJ3.appendParam("enter_from", str);
                    eventMapBuilderLIZJ3.appendParam("cert_token", cert.certToken());
                    eventMapBuilderLIZJ3.appendParam("status", "refuse_and_never_ask");
                    eventMapBuilderLIZJ3.appendParam("is_identified_by_time", 0);
                    Map<String, String> mapBuilder3 = eventMapBuilderLIZJ3.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder3, "builder(...)");
                    C1002310c54.LIZJ("location_sys_pop_up_click", mapBuilder3);
                }
                if (z) {
                    RequestLocationPermissionHelper requestLocationPermissionHelper6 = this.LIZ;
                    C20545615Kx c20545615Kx2 = c20545615Kx;
                    requestLocationPermissionHelper6.getClass();
                    C20305714Qq c20305714Qq = null;
                    if (!RequestLocationPermissionHelper.LJIIJJI(c20545615Kx2)) {
                        RequestLocationPermissionHelper requestLocationPermissionHelper7 = this.LIZ;
                        String str18 = str;
                        C15LT c15lt5 = c15lt;
                        if (c15lt5 != null) {
                            inAppDialogStyle4 = c15lt5.LJI;
                        } else {
                            inAppDialogStyle4 = null;
                        }
                        requestLocationPermissionHelper7.getClass();
                        if (!RequestLocationPermissionHelper.LJIIL(str18, inAppDialogStyle4)) {
                            this.LIZ.getClass();
                            Keva.getRepo("poi_repo").storeLong("keva_key_location_permission_dialog_show_time", System.currentTimeMillis());
                        }
                    }
                    if (zLIZLLL && !zLIZLLL2) {
                        C15LU c15lu2 = c15lu;
                        if (c15lu2 != null) {
                            c15lu2.LIZ(10003, "永久拒绝授权定位权限");
                            return;
                        }
                        return;
                    }
                    booleanRef.element = true;
                    C20545915La c20545915La = c20545615Kx.LIZ;
                    if (c20545915La != null && (c15lt4 = c20545915La.LIZJ) != null && c15lt4.LJII) {
                        this.LIZ.LJFF(activity, str, continuation);
                        return;
                    }
                    RequestLocationPermissionHelper requestLocationPermissionHelper8 = this.LIZ;
                    String str19 = str;
                    requestLocationPermissionHelper8.getClass();
                    if (RequestLocationPermissionHelper.LJIIL(str19, null)) {
                        final RequestLocationPermissionHelper requestLocationPermissionHelper9 = this.LIZ;
                        final Activity activity3 = activity;
                        final String str20 = str;
                        final C15LU c15lu3 = c15lu;
                        cert.certToken();
                        final C20545615Kx c20545615Kx3 = c20545615Kx;
                        requestLocationPermissionHelper9.getClass();
                        if (activity3 != null) {
                            if (c15lu3 != null) {
                                c15lu3.onPermissionEvent(2, "将展示请求定位授权InApp弹窗");
                            }
                            C15LY.LIZJ("location_inapp_permission_show", c20545615Kx3, null, null);
                            C2401111IsM.LIZIZ.LJIILIIL(activity3, new C0CZG(str20), new InterfaceC990290blg() { // from class: X.15JE
                                @Override // X.InterfaceC990290blg
                                public final void onShow() {
                                }

                                @Override // X.InterfaceC990290blg
                                public final void onClick() {
                                    C15LY.LIZJ("location_inapp_permission_click", c20545615Kx3, "open", null);
                                    RequestLocationPermissionHelper requestLocationPermissionHelper10 = requestLocationPermissionHelper9;
                                    Continuation<Boolean> continuation2 = continuation;
                                    Activity activity4 = activity3;
                                    String str21 = str20;
                                    if (str21 == null) {
                                        str21 = "undefined";
                                    }
                                    requestLocationPermissionHelper10.LJFF(activity4, str21, continuation2);
                                }

                                @Override // X.InterfaceC990290blg
                                public final void onClose(String str21) {
                                    C15LY.LIZJ("location_inapp_permission_click", c20545615Kx3, "later", null);
                                    if (Intrinsics.areEqual(str21, "other_granted")) {
                                        C15LU c15lu4 = c15lu3;
                                        if (c15lu4 != null) {
                                            c15lu4.onPermissionGranted();
                                        }
                                    } else {
                                        C15LU c15lu5 = c15lu3;
                                        if (c15lu5 != null) {
                                            c15lu5.LIZ(10004, "在永久拒绝权限时，在弹起的inapp弹窗上，用户点击取消");
                                        }
                                    }
                                    if (Intrinsics.areEqual(str21, "close") || Intrinsics.areEqual(str21, "auto")) {
                                        requestLocationPermissionHelper9.getClass();
                                        Keva.getRepo("poi_repo").storeLong("keva_key_location_permission_bottom_bar_show_time", System.currentTimeMillis());
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    final RequestLocationPermissionHelper requestLocationPermissionHelper10 = this.LIZ;
                    final Activity activity4 = activity;
                    final String str21 = str;
                    final C15LU c15lu4 = c15lu;
                    String strCertToken2 = cert.certToken();
                    C15LT c15lt6 = c15lt;
                    String str22 = str2;
                    final C20545615Kx c20545615Kx4 = c20545615Kx;
                    requestLocationPermissionHelper10.getClass();
                    if (activity4 != null) {
                        if (c15lu4 != null) {
                            c15lu4.onPermissionEvent(2, "将展示请求定位授权InApp弹窗");
                        }
                        InAppDialogStyle inAppDialogStyle5 = InAppDialogStyle.BOTTOM;
                        C20545915La c20545915La2 = c20545615Kx4.LIZ;
                        if (c20545915La2 != null && (c15lt3 = c20545915La2.LIZJ) != null) {
                            inAppDialogStyle2 = c15lt3.LJI;
                        } else {
                            inAppDialogStyle2 = null;
                        }
                        if (inAppDialogStyle5 == inAppDialogStyle2) {
                            c20545615Kx4.LJFF = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.poi.RequestLocationPermissionHelper$openInAppPermissionDialog$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    RequestLocationPermissionHelper requestLocationPermissionHelper11 = requestLocationPermissionHelper10;
                                    Continuation<Boolean> continuation2 = continuation;
                                    Activity activity5 = activity4;
                                    String str23 = str21;
                                    if (str23 == null) {
                                        str23 = "undefined";
                                    }
                                    requestLocationPermissionHelper11.LJFF(activity5, str23, continuation2);
                                    return Unit.INSTANCE;
                                }
                            };
                            DialogFragment.Companion.getClass();
                            DialogFragment.Companion.LIZIZ(c20545615Kx4);
                            return;
                        }
                        InAppDialogStyle inAppDialogStyle6 = InAppDialogStyle.BOTTOM_BAR;
                        if (c20545915La2 != null && (c15lt2 = c20545915La2.LIZJ) != null) {
                            inAppDialogStyle3 = c15lt2.LJI;
                        } else {
                            inAppDialogStyle3 = null;
                        }
                        if (inAppDialogStyle6 == inAppDialogStyle3 && c15lt6 != null && c15lt6.LJ != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("openInAppPermissionDialog: ");
                            C20545915La c20545915La3 = c20545615Kx4.LIZ;
                            if (c20545915La3 != null) {
                                str7 = c20545915La3.LJIIJ;
                            } else {
                                str7 = null;
                            }
                            sb3.append(str7);
                            sb3.append("   ");
                            C20545915La c20545915La4 = c20545615Kx4.LIZ;
                            if (c20545915La4 != null) {
                                str8 = c20545915La4.LJIIIZ;
                            } else {
                                str8 = null;
                            }
                            sb3.append(str8);
                            sb3.append("  ");
                            StringBuilderCache.release(sb3);
                            if (c15lt6 != null) {
                                c20305714Qq = c15lt6.LJ;
                            }
                            if (strCertToken2 != null && str21 != null && c20305714Qq != null) {
                                InterfaceC20546415Lf interfaceC20546415Lf = new InterfaceC20546415Lf() { // from class: X.15JF
                                    @Override // X.InterfaceC20546415Lf
                                    public final void LIZIZ() {
                                    }

                                    @Override // X.InterfaceC20546415Lf
                                    public final void onPermissionDenied() {
                                    }

                                    @Override // X.InterfaceC20546415Lf
                                    public final void onPermissionGranted() {
                                    }

                                    @Override // X.InterfaceC20546415Lf
                                    public final void LIZ() {
                                        RequestLocationPermissionHelper requestLocationPermissionHelper11 = requestLocationPermissionHelper10;
                                        Continuation<Boolean> continuation2 = continuation;
                                        Activity activity5 = activity4;
                                        String str23 = str21;
                                        if (str23 == null) {
                                            str23 = "undefined";
                                        }
                                        requestLocationPermissionHelper11.LJFF(activity5, str23, continuation2);
                                    }

                                    @Override // X.InterfaceC20546415Lf
                                    public final void LIZJ(boolean z4, boolean z5) {
                                        if (z4 || z5) {
                                            C15LU c15lu5 = c15lu4;
                                            if (c15lu5 != null) {
                                                c15lu5.LIZ(10005, "用户选择拒绝授权");
                                            }
                                            requestLocationPermissionHelper10.getClass();
                                            Keva.getRepo("poi_repo").storeLong("keva_key_location_permission_bottom_bar_show_time", System.currentTimeMillis());
                                            if (z4) {
                                                EventBusWrapper.post(new C990250blc(false, true));
                                            }
                                        }
                                    }

                                    @Override // X.InterfaceC20546415Lf
                                    public void onBottomBarEvent(boolean z4, boolean z5) {
                                        C15LU c15lu5 = c15lu4;
                                        Continuation<Boolean> continuation2 = continuation;
                                        try {
                                            if (z4) {
                                                if (c15lu5 != null) {
                                                    c15lu5.LIZ(10005, "用户选择拒绝授权");
                                                }
                                            } else if (z5 && c15lu5 != null) {
                                                c15lu5.onPermissionGranted();
                                            }
                                            Boolean bool = Boolean.FALSE;
                                            kotlin.Result.m1866constructorimpl(bool);
                                            continuation2.resumeWith(bool);
                                            kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.RequestLocationPermissionHelper$showBottomBar$callBack$1", "onBottomBarEvent", "java/lang/Throwable", ProfileManager.VERSION);
                                            kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        }
                                    }
                                };
                                TokenCert cert2 = TokenCert.Companion.with(strCertToken2);
                                C20545915La c20545915La5 = c20545615Kx4.LIZ;
                                Intrinsics.checkNotNullParameter(cert2, "cert");
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("buildFromConfig: ");
                                if (c20545915La5 != null) {
                                    str9 = c20545915La5.LJIIIZ;
                                } else {
                                    str9 = null;
                                }
                                sb4.append(str9);
                                sb4.append("   ");
                                if (c20545915La5 != null) {
                                    str10 = c20545915La5.LJIIJ;
                                } else {
                                    str10 = null;
                                }
                                sb4.append(str10);
                                StringBuilderCache.release(sb4);
                                C15LS c15ls = new C15LS(str21, cert2);
                                c15ls.LIZJ = c20305714Qq.LIZ;
                                c15ls.LIZLLL = c20305714Qq.LIZIZ;
                                Integer num = c20305714Qq.LIZJ;
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 34;
                                }
                                c15ls.LJFF = Integer.valueOf(DimensUtilKt.LIZIZ(Integer.valueOf(iIntValue)));
                                c15ls.LJ = c20305714Qq.LIZLLL;
                                c15ls.LJI = str22;
                                if (c20545915La5 != null) {
                                    str11 = c20545915La5.LJIIIZ;
                                } else {
                                    str11 = null;
                                }
                                c15ls.LJII = str11;
                                if (c20545915La5 != null) {
                                    str12 = c20545915La5.LJIIJ;
                                } else {
                                    str12 = null;
                                }
                                c15ls.LJIIIIZZ = str12;
                                BottomBarV2Fragment.Companion.getClass();
                                BottomBarV2Fragment bottomBarV2Fragment = new BottomBarV2Fragment();
                                bottomBarV2Fragment.data = c15ls;
                                bottomBarV2Fragment.callback = interfaceC20546415Lf;
                                if (activity4 instanceof FragmentActivity) {
                                    try {
                                        bottomBarV2Fragment.show(((FragmentActivity) activity4).getSupportFragmentManager(), "BottomBarV2Fragment");
                                        objCreateFailure = Unit.INSTANCE;
                                        kotlin.Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.req21", "showBottomBar", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        kotlin.Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    if (kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure) != null && c15lu4 != null) {
                                        c15lu4.LIZ(10005, "用户选择拒绝授权");
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        DmtDialog.Builder builder = new DmtDialog.Builder(activity4);
                        if (c15lt6 != null) {
                            str3 = c15lt6.LIZ;
                        } else {
                            str3 = null;
                        }
                        if (TextUtils.isEmpty(str3)) {
                            string = activity4.getString(R.string.__res_0x7f1169e1);
                        } else if (c15lt6 != null) {
                            string = c15lt6.LIZ;
                        } else {
                            string = null;
                        }
                        builder.setTitle(string);
                        if (c15lt6 != null) {
                            str4 = c15lt6.LIZIZ;
                        } else {
                            str4 = null;
                        }
                        if (TextUtils.isEmpty(str4)) {
                            string2 = activity4.getString(R.string.__res_0x7f1169e0);
                        } else if (c15lt6 != null) {
                            string2 = c15lt6.LIZIZ;
                        } else {
                            string2 = null;
                        }
                        builder.setMessage(string2);
                        if (c15lt6 != null) {
                            str5 = c15lt6.LIZJ;
                        } else {
                            str5 = null;
                        }
                        if (TextUtils.isEmpty(str5)) {
                            string3 = activity4.getString(R.string.__res_0x7f1169e2);
                        } else if (c15lt6 != null) {
                            string3 = c15lt6.LIZJ;
                        } else {
                            string3 = null;
                        }
                        builder.setPositiveButton(string3, new ACListenerS9S1400000_42(c20545615Kx4, requestLocationPermissionHelper10, continuation, activity4, str21, 1));
                        if (c15lt6 != null) {
                            str6 = c15lt6.LIZLLL;
                        } else {
                            str6 = null;
                        }
                        if (TextUtils.isEmpty(str6)) {
                            string4 = activity4.getString(R.string.__res_0x7f1169b2);
                        } else if (c15lt6 != null) {
                            string4 = c15lt6.LIZLLL;
                        } else {
                            string4 = null;
                        }
                        builder.setNegativeButton(string4, new ACListenerS261S0200000_42(c15lu4, c20545615Kx4, 4));
                        InterfaceC20545415Kv interfaceC20545415Kv = C20545315Ku.LIZ;
                        Intrinsics.checkNotNull(builder);
                        C20545315Ku.LIZIZ(activity4, new C0X5G(activity4, builder), c20545615Kx4);
                        DmtDialog dmtDialogCreate = builder.create();
                        Intrinsics.checkNotNullExpressionValue(dmtDialogCreate, "create(...)");
                        C15LY.LIZJ("location_inapp_permission_show", c20545615Kx4, null, null);
                        Dialog dialogShowDmtDialog = dmtDialogCreate.showDmtDialog();
                        dialogShowDmtDialog.setCanceledOnTouchOutside(false);
                        dialogShowDmtDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.15JB
                            @Override // android.content.DialogInterface.OnKeyListener
                            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                                if (i == 4 && keyEvent != null && keyEvent.getAction() == 1) {
                                    C15LU c15lu5 = c15lu4;
                                    if (c15lu5 != null) {
                                        c15lu5.LIZ(10009, "在永久拒绝权限时，在弹起的inapp弹窗后，用户back关闭弹窗");
                                    }
                                    C15LY.LIZJ("location_inapp_permission_click", c20545615Kx4, "back", null);
                                }
                                return false;
                            }
                        });
                        return;
                    }
                    return;
                }
                C15LU c15lu5 = c15lu;
                if (c15lu5 != null) {
                    c15lu5.LIZ(10003, "永久拒绝授权定位权限");
                }
            }
        });
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: com.ss.android.ugc.aweme.poi.RequestLocationPermissionHelper$requestLocationPermission$1$1$2
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z4, List<String> grantedList, List<String> deniedList) {
                String str3;
                Activity activity2;
                Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                RequestLocationPermissionHelper requestLocationPermissionHelper = this.a;
                Activity activity3 = activity;
                requestLocationPermissionHelper.getClass();
                boolean zLIZLLL2 = RequestLocationPermissionHelper.LIZLLL(activity3);
                this.a.LIZ = false;
                WeakReference<Activity> weakReference = FloatGuideInSettingActivity.f;
                if (weakReference != null && (activity2 = weakReference.get()) != null) {
                    activity2.finish();
                }
                if (booleanRef.element) {
                    C20545615Kx c20545615Kx2 = c20545615Kx;
                    if (z4) {
                        str3 = "on";
                    } else {
                        str3 = "off";
                    }
                    C15LY.LIZJ("location_inapp_permission_status", c20545615Kx2, str3, new ALambdaS926S0100000_42(this.a, 377));
                } else if (z4) {
                    if (!zLIZLLL) {
                        RequestLocationPermissionHelper requestLocationPermissionHelper2 = this.a;
                        String str4 = str;
                        String strCertToken = cert.certToken();
                        String str5 = str2;
                        requestLocationPermissionHelper2.getClass();
                        RequestLocationPermissionHelper.LJI(0, str4, strCertToken, str5);
                    }
                    RequestLocationPermissionHelper requestLocationPermissionHelper3 = this.a;
                    String str6 = str2;
                    requestLocationPermissionHelper3.getClass();
                    EventMapBuilder eventMapBuilderLIZJ = RequestLocationPermissionHelper.LIZJ(str6);
                    eventMapBuilderLIZJ.appendParam("enter_from", str);
                    eventMapBuilderLIZJ.appendParam("cert_token", cert.certToken());
                    eventMapBuilderLIZJ.appendParam("status", "allow");
                    eventMapBuilderLIZJ.appendParam("is_identified_by_time", 0);
                    Map<String, String> mapBuilder = eventMapBuilderLIZJ.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("location_sys_pop_up_click", mapBuilder);
                } else {
                    if (!zLIZLLL && zLIZLLL2) {
                        RequestLocationPermissionHelper requestLocationPermissionHelper4 = this.a;
                        String str7 = str;
                        String strCertToken2 = cert.certToken();
                        String str8 = str2;
                        requestLocationPermissionHelper4.getClass();
                        RequestLocationPermissionHelper.LJI(0, str7, strCertToken2, str8);
                    }
                    if (zLIZLLL && zLIZLLL2) {
                        RequestLocationPermissionHelper requestLocationPermissionHelper5 = this.a;
                        String str9 = str2;
                        requestLocationPermissionHelper5.getClass();
                        EventMapBuilder eventMapBuilderLIZJ2 = RequestLocationPermissionHelper.LIZJ(str9);
                        eventMapBuilderLIZJ2.appendParam("enter_from", str);
                        eventMapBuilderLIZJ2.appendParam("cert_token", cert.certToken());
                        eventMapBuilderLIZJ2.appendParam("status", "blank");
                        eventMapBuilderLIZJ2.appendParam("is_identified_by_time", 0);
                        Map<String, String> mapBuilder2 = eventMapBuilderLIZJ2.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                        C1002310c54.LIZJ("location_sys_pop_up_click", mapBuilder2);
                    } else {
                        RequestLocationPermissionHelper requestLocationPermissionHelper6 = this.a;
                        String str10 = str2;
                        requestLocationPermissionHelper6.getClass();
                        EventMapBuilder eventMapBuilderLIZJ3 = RequestLocationPermissionHelper.LIZJ(str10);
                        eventMapBuilderLIZJ3.appendParam("enter_from", str);
                        eventMapBuilderLIZJ3.appendParam("cert_token", cert.certToken());
                        eventMapBuilderLIZJ3.appendParam("status", "refuse");
                        eventMapBuilderLIZJ3.appendParam("is_identified_by_time", 0);
                        Map<String, String> mapBuilder3 = eventMapBuilderLIZJ3.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder3, "builder(...)");
                        C1002310c54.LIZJ("location_sys_pop_up_click", mapBuilder3);
                    }
                }
                InAppDialogStyle inAppDialogStyle2 = null;
                if (z4) {
                    if (z3) {
                        C15LU c15lu2 = c15lu;
                        if (c15lu2 != null) {
                            c15lu2.onPermissionGranted();
                        }
                        RequestLocationPermissionHelper requestLocationPermissionHelper7 = this.a;
                        C15LT c15lt2 = c15lt;
                        requestLocationPermissionHelper7.getClass();
                        if (c15lt2 != null) {
                            inAppDialogStyle2 = c15lt2.LJI;
                        }
                        if (inAppDialogStyle2 == InAppDialogStyle.BOTTOM_BAR || (c15lt2 != null && c15lt2.LJFF)) {
                            EventBusWrapper.post(new C990250blc(true, false));
                            return;
                        }
                        return;
                    }
                    this.a.LJIIIIZZ(activity, str, c15lu, cert.certToken(), f2, z2, c15lz, str2, c20545615Kx);
                    return;
                }
                RequestLocationPermissionHelper requestLocationPermissionHelper8 = this.a;
                C20545615Kx c20545615Kx3 = c20545615Kx;
                requestLocationPermissionHelper8.getClass();
                if (!RequestLocationPermissionHelper.LJIIJJI(c20545615Kx3)) {
                    C15LT c15lt3 = c15lt;
                    if (c15lt3 != null) {
                        inAppDialogStyle2 = c15lt3.LJI;
                    }
                    if (inAppDialogStyle2 != InAppDialogStyle.BOTTOM_BAR) {
                        this.a.getClass();
                        Keva.getRepo("poi_repo").storeLong("keva_key_location_permission_dialog_show_time", System.currentTimeMillis());
                    }
                }
                C15LU c15lu3 = c15lu;
                if (c15lu3 == null) {
                    return;
                }
                c15lu3.LIZ(10005, "用户选择拒绝授权");
            }
        });
    }
}
