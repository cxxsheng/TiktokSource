package com.ss.android.ugc.aweme.openplatform.bulletjsb;

import X.AbstractC19806312Uo;
import X.C0L2B;
import X.C0LIM;
import X.InterfaceC19806512Uq;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.openplatform.settings.OpenConfigAuthBean;
import com.vivo.push.BuildConfig;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS5S2210000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class OpenPlatformGetLocationMethod extends AbstractC19806312Uo {
    public static final Lazy<TokenCert> d = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(668));
    public static final Lazy<TokenCert> e = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(666));
    public static final Lazy<TokenCert> f = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(667));
    public static final long g;

    static {
        OpenConfigAuthBean openConfigAuthBean = C0LIM.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        OpenConfigAuthBean openConfigAuthBean2 = C0LIM.LIZ;
        OpenConfigAuthBean openConfigAuthBean3 = (OpenConfigAuthBean) settingsManager.getValueSafely("openplatform_auth_config", OpenConfigAuthBean.class, openConfigAuthBean2);
        if (openConfigAuthBean3 != null) {
            openConfigAuthBean2 = openConfigAuthBean3;
        }
        g = openConfigAuthBean2.getAlertFrequencyIntervalH() * 60 * 60 * 1000;
    }

    public static boolean LJFF(Activity activity) {
        long j = BdpAppKVUtil.getInstance().getSharedPreferences(activity, "sp_open_platform_get_location_method").getLong("key_last_show_dialog_time", 0L);
        long j2 = g;
        if (j2 != 0 && System.currentTimeMillis() - j < j2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0096 A[PHI: r2
      0x0096: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String), (r2v4 java.lang.String) binds: [B:30:0x0093, B:16:0x005e, B:18:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r12, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r13) {
        /*
            r10 = this;
            r3 = r12
            X.12Un r3 = (X.InterfaceC19806212Un) r3
            java.lang.String r0 = "bridgeContext"
            r2 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "callback"
            r4 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.jvm.internal.ALambdaS154S0400000_35 r6 = new kotlin.jvm.internal.ALambdaS154S0400000_35
            r5 = 8
            r1 = r10
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Class<com.bytedance.ies.bullet.core.model.context.ContextProviderFactory> r0 = com.bytedance.ies.bullet.core.model.context.ContextProviderFactory.class
            java.lang.Object r1 = r2.getService(r0)
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = (com.bytedance.ies.bullet.core.model.context.ContextProviderFactory) r1
            r3 = 0
            if (r1 == 0) goto L98
            java.lang.Class<com.bytedance.ies.bullet.core.container.IBulletContainer> r0 = com.bytedance.ies.bullet.core.container.IBulletContainer.class
            java.lang.Object r0 = r1.provideInstance(r0)
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = (com.bytedance.ies.bullet.core.container.IBulletContainer) r0
            if (r0 == 0) goto L98
            android.net.Uri r0 = r0.getCurrentUri()
            if (r0 == 0) goto L98
            java.lang.String r4 = r0.toString()
        L3c:
            if (r1 == 0) goto L92
            java.lang.Class<com.bytedance.ies.bullet.core.BulletContext> r0 = com.bytedance.ies.bullet.core.BulletContext.class
            java.lang.Object r0 = r1.provideInstance(r0)
            com.bytedance.ies.bullet.core.BulletContext r0 = (com.bytedance.ies.bullet.core.BulletContext) r0
            if (r0 == 0) goto L92
            java.lang.String r2 = r0.getBid()
        L4c:
            java.lang.Class<com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider> r0 = com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider.class
            java.lang.Object r5 = r1.provideInstance(r0)
            com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider r5 = (com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider) r5
            if (r5 != 0) goto L6e
            java.lang.Class<com.bytedance.ies.bullet.ui.common.BulletContainerView> r0 = com.bytedance.ies.bullet.ui.common.BulletContainerView.class
            java.lang.Object r0 = r1.provideInstance(r0)
            com.bytedance.ies.bullet.ui.common.BulletCardView r0 = (com.bytedance.ies.bullet.ui.common.BulletCardView) r0
            if (r0 == 0) goto L96
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r0.getProviderFactory()
            if (r1 == 0) goto L96
            java.lang.Class<com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider> r0 = com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider.class
            java.lang.Object r5 = r1.provideInstance(r0)
            com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider r5 = (com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider) r5
        L6e:
            java.lang.String r0 = "cjpay"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L9a
            java.lang.Class<com.bytedance.caijing.sdk.infra.base.api.trip.ICJTripService> r0 = com.bytedance.caijing.sdk.infra.base.api.trip.ICJTripService.class
            com.bytedance.caijing.sdk.infra.base.core.di.ICJService r3 = com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManagerKt.getCJService(r0)
            com.bytedance.caijing.sdk.infra.base.api.trip.ICJTripService r3 = (com.bytedance.caijing.sdk.infra.base.api.trip.ICJTripService) r3
            if (r3 == 0) goto L9a
            if (r4 == 0) goto L9a
            boolean r0 = kotlin.text.StringsKt.isBlank(r4)
            r0 = r0 ^ 1
            if (r0 == 0) goto L9a
            r7 = 0
            r8 = 8
            r9 = r7
            com.bytedance.caijing.sdk.infra.base.api.trip.ICJTripService.DefaultImpls.blockJSBInvoke$default(r3, r4, r5, r6, r7, r8, r9)
            return
        L92:
            r2 = r3
            if (r1 == 0) goto L96
            goto L4c
        L96:
            r5 = r3
            goto L6e
        L98:
            r4 = r3
            goto L3c
        L9a:
            r6.invoke()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenPlatformGetLocationMethod.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }

    public final void LIZJ(final CompletionBlock<InterfaceC19806512Uq> completionBlock, final String str, final String str2, final boolean z, final boolean z2) {
        TokenCert value;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (z) {
            value = f.getValue();
        } else {
            value = e.getValue();
        }
        SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(value, new LocationCallback() { // from class: X.12Yu
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                Intrinsics.checkNotNullParameter(locationException, "locationException");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InternalError: ");
                sb.append(locationException.getDetailMessage());
                sb.append(",code: ");
                sb.append(locationException.getCode());
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get location onLocationError, ");
                sb2.append(strRelease);
                ALog.e("OpenPlatformGetLocation", StringBuilderCache.release(sb2));
                this.a.LIZ(completionBlock, false, 0, -1000, strRelease, str, str2, z, jElapsedRealtime, "", "", z2);
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                if (locationResult != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get location success: ");
                    sb.append(locationResult);
                    ALog.i("OpenPlatformGetLocation", StringBuilderCache.release(sb));
                    this.a.LIZ(completionBlock, true, 1, 0, "success", str, str2, z, jElapsedRealtime, String.valueOf(locationResult.getLatitude()), String.valueOf(locationResult.getLongitude()), z2);
                    return;
                }
                ALog.e("OpenPlatformGetLocation", "get location error, location is null");
                this.a.LIZ(completionBlock, false, 0, -1000, "InternalError: location is null", str, str2, z, jElapsedRealtime, "", "", z2);
            }
        });
    }

    public final void LIZLLL(final Activity activity, final CompletionBlock<InterfaceC19806512Uq> completionBlock, final String str, final String str2, final boolean z, final boolean z2) {
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (companion.isLocationEnabled()) {
            LIZJ(completionBlock, str, str2, z, z2);
        } else {
            companion.getINSTANCE().requestLocationPermissionWithCertification(activity, d.getValue(), new C0L2B() { // from class: com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenPlatformGetLocationMethod$getLocationReal$1
                @Override // X.C0L2B
                public final void onPermissionGranted() {
                    this.LIZ.LIZJ(completionBlock, str, str2, z, z2);
                }

                @Override // X.C0L2B
                public final void onPermissionDenied() throws Resources.NotFoundException {
                    PackageManager packageManager;
                    this.LIZ.LIZ(completionBlock, false, 0, -3, "No Location Permission", str, str2, z, 0L, "", "", z2);
                    Activity activity2 = activity;
                    ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = null;
                    try {
                        packageManager = activity2.getApplicationContext().getPackageManager();
                    } catch (PackageManager.NameNotFoundException e2) {
                        e = e2;
                        packageManager = null;
                    }
                    try {
                        applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, activity2.getPackageName(), 0);
                    } catch (PackageManager.NameNotFoundException e3) {
                        e = e3;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.app29", "gapp2na", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                        CharSequence applicationLabel = packageManager.getApplicationLabel(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo);
                        String string = activity.getResources().getString(R.string.__res_0x7f11653f);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str3 = String.format(string, Arrays.copyOf(new Object[]{applicationLabel, applicationLabel}, 2));
                        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
                        duxAlertDialogBuilder.title(R.string.__res_0x7f11654a);
                        duxAlertDialogBuilder.message(str3);
                        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f11653b, new ALambdaS5S2210000_35(activity, this.LIZ, str, str2, z2, 1));
                        final OpenPlatformGetLocationMethod openPlatformGetLocationMethod = this.LIZ;
                        final String str4 = str;
                        final String str5 = str2;
                        final boolean z3 = z2;
                        duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f116515, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenPlatformGetLocationMethod$getLocationReal$1$onPermissionDenied$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                                DialogInterface dialog = dialogInterface;
                                num.intValue();
                                Intrinsics.checkNotNullParameter(dialog, "dialog");
                                OpenPlatformGetLocationMethod.LJ(openPlatformGetLocationMethod, "mp_location_confirm_click", str4, str5, false, 0L, 0, 0, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_position", "not_use")), z3, 248);
                                dialog.dismiss();
                                return Unit.INSTANCE;
                            }
                        });
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
                        OpenPlatformGetLocationMethod.LJ(this.LIZ, "mp_location_confirm_show", str, str2, false, 0L, 0, 0, null, null, z2, BuildConfig.VERSION_CODE);
                    }
                    CharSequence applicationLabel2 = packageManager.getApplicationLabel(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo);
                    String string2 = activity.getResources().getString(R.string.__res_0x7f11653f);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str32 = String.format(string2, Arrays.copyOf(new Object[]{applicationLabel2, applicationLabel2}, 2));
                    Intrinsics.checkNotNullExpressionValue(str32, "format(...)");
                    DuxAlertDialogBuilder duxAlertDialogBuilder2 = new DuxAlertDialogBuilder(activity);
                    duxAlertDialogBuilder2.title(R.string.__res_0x7f11654a);
                    duxAlertDialogBuilder2.message(str32);
                    duxAlertDialogBuilder2.LJIILIIL(R.string.__res_0x7f11653b, new ALambdaS5S2210000_35(activity, this.LIZ, str, str2, z2, 1));
                    final OpenPlatformGetLocationMethod openPlatformGetLocationMethod2 = this.LIZ;
                    final String str42 = str;
                    final String str52 = str2;
                    final boolean z32 = z2;
                    duxAlertDialogBuilder2.LJIIIIZZ(R.string.__res_0x7f116515, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenPlatformGetLocationMethod$getLocationReal$1$onPermissionDenied$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                            DialogInterface dialog = dialogInterface;
                            num.intValue();
                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                            OpenPlatformGetLocationMethod.LJ(openPlatformGetLocationMethod2, "mp_location_confirm_click", str42, str52, false, 0L, 0, 0, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_position", "not_use")), z32, 248);
                            dialog.dismiss();
                            return Unit.INSTANCE;
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder2.build());
                    OpenPlatformGetLocationMethod.LJ(this.LIZ, "mp_location_confirm_show", str, str2, false, 0L, 0, 0, null, null, z2, BuildConfig.VERSION_CODE);
                }
            });
        }
    }

    public final void LIZ(CompletionBlock<InterfaceC19806512Uq> completionBlock, boolean z, int i, int i2, String str, String str2, String str3, boolean z2, long j, String str4, String str5, boolean z3) {
        if (z) {
            LJ(this, "mp_location_jsb_result", str2, str3, z2, j, 1, i2, str, null, z3, 256);
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC19806512Uq.class);
            InterfaceC19806512Uq interfaceC19806512Uq = (InterfaceC19806512Uq) xBaseModelCreateXModel;
            interfaceC19806512Uq.setErrorCode(0);
            interfaceC19806512Uq.setErrorMsg(str);
            interfaceC19806512Uq.setLatitude(str4);
            interfaceC19806512Uq.setLongitude(str5);
            interfaceC19806512Uq.setCoordinateType("gcj02");
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            return;
        }
        LJ(this, "mp_location_jsb_result", str2, str3, z2, j, 0, i2, str, null, z3, 256);
        XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC19806512Uq.class);
        InterfaceC19806512Uq interfaceC19806512Uq2 = (InterfaceC19806512Uq) xBaseModelCreateXModel2;
        interfaceC19806512Uq2.setErrorCode(Integer.valueOf(i2));
        interfaceC19806512Uq2.setErrorMsg(str);
        completionBlock.onFailure(i, str, (XBaseResultModel) xBaseModelCreateXModel2);
    }

    public static void LJ(OpenPlatformGetLocationMethod openPlatformGetLocationMethod, String str, String str2, String str3, boolean z, long j, int i, int i2, String str4, Map map, boolean z2, int i3) {
        Object obj;
        Map map2 = map;
        String str5 = str4;
        int i4 = 0;
        if ((i3 & 8) != 0) {
            z = false;
        }
        if ((i3 & 16) != 0) {
            j = 0;
        }
        if ((i3 & 32) != 0) {
            i = 0;
        }
        if ((i3 & 64) == 0) {
            i4 = i2;
        }
        if ((i3 & 128) != 0) {
            str5 = "";
        }
        if ((i3 & 256) != 0) {
            map2 = new HashMap();
        }
        openPlatformGetLocationMethod.getClass();
        HashMap map3 = new HashMap();
        map3.put("_param_for_special", "micro_app");
        map3.put("client_key", str2);
        map3.put("client_name", str3);
        String str6 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map3.put("quick_positioning", obj);
        if (!z2) {
            str6 = "0";
        }
        map3.put("is_bdp_union_op_auth", str6);
        if (!Intrinsics.areEqual(str, "mp_location_jsb_call") && Intrinsics.areEqual(str, "mp_location_jsb_result")) {
            map3.put("result", String.valueOf(i));
            map3.put("error_code", String.valueOf(i4));
            map3.put("error_msg", str5);
            if (j > 0) {
                map3.put("duration", String.valueOf(SystemClock.elapsedRealtime() - j));
            }
        }
        map3.putAll(map2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map3, "com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenPlatformGetLocationMethod", "com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenPlatformGetLocationMethod", "report", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJIILjava/lang/String;Ljava/util/Map;Z)V", "0");
    }
}
