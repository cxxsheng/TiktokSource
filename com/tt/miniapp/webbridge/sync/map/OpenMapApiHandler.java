package com.tt.miniapp.webbridge.sync.map;

import X.AbstractC1801410wrw;
import X.C0XNL;
import X.C1801420wrx;
import android.app.Activity;
import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.map.model.ThirdMapModel;
import com.tt.miniapp.map.utils.MapUtils;
import com.tt.miniapphost.util.CoordinateTransformUtil;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OpenMapApiHandler extends AbstractC1801410wrw {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenMapApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0075: INVOKE (r5 I:X.0wrw), (r0 I:java.lang.String) VIRTUAL call: X.0wrw.callbackParamsInvalid(java.lang.String):void A[MD:(java.lang.String):void (m)] (LINE:33882229), block:B:18:0x0066 */
    @Override // X.AbstractC1801410wrw
    public void handleApi(C1801420wrx paramParser, ApiInvokeInfo apiInvokeInfo) throws Exception {
        AbstractC1801410wrw abstractC1801410wrwCallbackParamsInvalid;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Double d = paramParser.LIZJ;
        Intrinsics.checkNotNullExpressionValue(d, "paramParser.latitude");
        final double dDoubleValue = d.doubleValue();
        Double d2 = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(d2, "paramParser.longitude");
        final double dDoubleValue2 = d2.doubleValue();
        final String str = paramParser.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.destination");
        try {
            if (CoordinateTransformUtil.isValidLatLng(dDoubleValue, 0.0d)) {
                if (CoordinateTransformUtil.isValidLatLng(0.0d, dDoubleValue2)) {
                    final List<String> localInstallMap = MapUtils.getLocalInstallMap(getContext().getApplicationContext());
                    if (localInstallMap.isEmpty()) {
                        callbackAppNotExist();
                        return;
                    } else {
                        BdpPool.postMain(new Function0<Unit>() { // from class: com.tt.miniapp.webbridge.sync.map.OpenMapApiHandler.handleApi.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                final Activity currentActivity = OpenMapApiHandler.this.getContext().getCurrentActivity();
                                if (currentActivity == null) {
                                    OpenMapApiHandler.this.callbackInternalError("activity not exist");
                                } else {
                                    final Dialog dialog = new Dialog(currentActivity, R.style.__res_0x7f120970);
                                    dialog.setCancelable(true);
                                    dialog.setCanceledOnTouchOutside(true);
                                    dialog.requestWindowFeature(1);
                                    View viewInflate = LayoutInflater.from(currentActivity).inflate(R.layout.__res_0x7f0d24f8, (ViewGroup) null);
                                    Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nst);
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn1);
                                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type android.widget.TextView");
                                    UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 8);
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn2);
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn3);
                                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "null cannot be cast to non-null type android.widget.TextView");
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn4);
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nnz);
                                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "null cannot be cast to non-null type android.widget.TextView");
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn0);
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nnx);
                                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "null cannot be cast to non-null type android.widget.TextView");
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nny);
                                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "null cannot be cast to non-null type android.widget.TextView");
                                    if (localInstallMap.contains(ResUtils.getResources().getString(R.string.__res_0x7f110ca6))) {
                                        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 0);
                                    } else {
                                        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 8);
                                        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 8);
                                    }
                                    if (localInstallMap.contains(ResUtils.getResources().getString(R.string.__res_0x7f110ca3))) {
                                        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, 0);
                                    } else {
                                        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, 8);
                                        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, 8);
                                    }
                                    if (localInstallMap.contains(ResUtils.getResources().getString(R.string.__res_0x7f110ca1))) {
                                        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, 0);
                                    } else {
                                        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, 8);
                                    }
                                    if (localInstallMap.isEmpty()) {
                                        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 8);
                                    }
                                    dialog.setContentView(viewInflate);
                                    Window window = dialog.getWindow();
                                    if (window != null) {
                                        window.setGravity(80);
                                        window.setDimAmount(0.0f);
                                        window.setBackgroundDrawableResource(R.color.__res_0x7f06136a);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                                        final ThirdMapModel thirdMapModel = new ThirdMapModel(str, new BdpLatLng(dDoubleValue, dDoubleValue2));
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.tt.miniapp.webbridge.sync.map.OpenMapApiHandler.handleApi.1.1
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                ViewEventTracker.onViewClick(view);
                                                com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                                            }

                                            public final void com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$1__onClick$___twin___(View view) {
                                                if (dialog.isShowing()) {
                                                    dialog.dismiss();
                                                }
                                            }

                                            public static void com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC04621 viewOnClickListenerC04621, View view) {
                                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                    com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC04621, view);
                                                } else {
                                                    OperateMonitor.onClick(view, viewOnClickListenerC04621.getClass().getName());
                                                    com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC04621, view);
                                                }
                                            }

                                            public static void com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC04621 viewOnClickListenerC04621, View view) {
                                                String simpleName;
                                                viewOnClickListenerC04621.com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$1__onClick$___twin___(view);
                                                try {
                                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                        String strLIZ = v2.LIZ();
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append(System.currentTimeMillis());
                                                        sb.append(",2,");
                                                        sb.append(viewOnClickListenerC04621.toString());
                                                        sb.append(',');
                                                        if (view == null) {
                                                            simpleName = null;
                                                        } else {
                                                            simpleName = view.getClass().getSimpleName();
                                                        }
                                                        sb.append(simpleName);
                                                        sb.append(',');
                                                        sb.append(strLIZ);
                                                        C0XNL.LIZJ.LIZ(sb.toString());
                                                    }
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.map.OpenMapApiHandler$handleApi$1$1", "com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                            }
                                        });
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new View.OnClickListener() { // from class: com.tt.miniapp.webbridge.sync.map.OpenMapApiHandler.handleApi.1.2
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                ViewEventTracker.onViewClick(view);
                                                com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                                            }

                                            public final void com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$2__onClick$___twin___(View view) {
                                                MapUtils.jumpToTencentMap(currentActivity, thirdMapModel);
                                                if (dialog.isShowing()) {
                                                    dialog.dismiss();
                                                }
                                            }

                                            public static void com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                    com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                                                } else {
                                                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                                                    com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                                                }
                                            }

                                            public static void com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                                                String simpleName;
                                                anonymousClass2.com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$2__onClick$___twin___(view);
                                                try {
                                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                        String strLIZ = v2.LIZ();
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append(System.currentTimeMillis());
                                                        sb.append(",2,");
                                                        sb.append(anonymousClass2.toString());
                                                        sb.append(',');
                                                        if (view == null) {
                                                            simpleName = null;
                                                        } else {
                                                            simpleName = view.getClass().getSimpleName();
                                                        }
                                                        sb.append(simpleName);
                                                        sb.append(',');
                                                        sb.append(strLIZ);
                                                        C0XNL.LIZJ.LIZ(sb.toString());
                                                    }
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.map.OpenMapApiHandler$handleApi$1$2", "com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                            }
                                        });
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new View.OnClickListener() { // from class: com.tt.miniapp.webbridge.sync.map.OpenMapApiHandler.handleApi.1.3
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                ViewEventTracker.onViewClick(view);
                                                com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                                            }

                                            public final void com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$3__onClick$___twin___(View view) {
                                                MapUtils.jumpToGaodeMap(currentActivity, thirdMapModel);
                                                if (dialog.isShowing()) {
                                                    dialog.dismiss();
                                                }
                                            }

                                            public static void com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                    com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                                                } else {
                                                    OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                                                    com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                                                }
                                            }

                                            public static void com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                                                String simpleName;
                                                anonymousClass3.com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$3__onClick$___twin___(view);
                                                try {
                                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                        String strLIZ = v2.LIZ();
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append(System.currentTimeMillis());
                                                        sb.append(",2,");
                                                        sb.append(anonymousClass3.toString());
                                                        sb.append(',');
                                                        if (view == null) {
                                                            simpleName = null;
                                                        } else {
                                                            simpleName = view.getClass().getSimpleName();
                                                        }
                                                        sb.append(simpleName);
                                                        sb.append(',');
                                                        sb.append(strLIZ);
                                                        C0XNL.LIZJ.LIZ(sb.toString());
                                                    }
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.map.OpenMapApiHandler$handleApi$1$3", "com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                            }
                                        });
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new View.OnClickListener() { // from class: com.tt.miniapp.webbridge.sync.map.OpenMapApiHandler.handleApi.1.4
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                ViewEventTracker.onViewClick(view);
                                                com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                                            }

                                            public final void com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$4__onClick$___twin___(View view) {
                                                MapUtils.jumpToBaiduMap(currentActivity, thirdMapModel);
                                                if (dialog.isShowing()) {
                                                    dialog.dismiss();
                                                }
                                            }

                                            public static void com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                    com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                                                } else {
                                                    OperateMonitor.onClick(view, anonymousClass4.getClass().getName());
                                                    com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                                                }
                                            }

                                            public static void com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                                                String simpleName;
                                                anonymousClass4.com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$4__onClick$___twin___(view);
                                                try {
                                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                        String strLIZ = v2.LIZ();
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append(System.currentTimeMillis());
                                                        sb.append(",2,");
                                                        sb.append(anonymousClass4.toString());
                                                        sb.append(',');
                                                        if (view == null) {
                                                            simpleName = null;
                                                        } else {
                                                            simpleName = view.getClass().getSimpleName();
                                                        }
                                                        sb.append(simpleName);
                                                        sb.append(',');
                                                        sb.append(strLIZ);
                                                        C0XNL.LIZJ.LIZ(sb.toString());
                                                    }
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.map.OpenMapApiHandler$handleApi$1$4", "com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                            }
                                        });
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, new View.OnClickListener() { // from class: com.tt.miniapp.webbridge.sync.map.OpenMapApiHandler.handleApi.1.5
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                ViewEventTracker.onViewClick(view);
                                                com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                                            }

                                            public final void com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$5__onClick$___twin___(View view) {
                                                if (dialog.isShowing()) {
                                                    dialog.dismiss();
                                                }
                                            }

                                            public static void com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass5 anonymousClass5, View view) {
                                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                    com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view);
                                                } else {
                                                    OperateMonitor.onClick(view, anonymousClass5.getClass().getName());
                                                    com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view);
                                                }
                                            }

                                            public static void com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass5 anonymousClass5, View view) {
                                                String simpleName;
                                                anonymousClass5.com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$5__onClick$___twin___(view);
                                                try {
                                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                        String strLIZ = v2.LIZ();
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append(System.currentTimeMillis());
                                                        sb.append(",2,");
                                                        sb.append(anonymousClass5.toString());
                                                        sb.append(',');
                                                        if (view == null) {
                                                            simpleName = null;
                                                        } else {
                                                            simpleName = view.getClass().getSimpleName();
                                                        }
                                                        sb.append(simpleName);
                                                        sb.append(',');
                                                        sb.append(strLIZ);
                                                        C0XNL.LIZJ.LIZ(sb.toString());
                                                    }
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.map.OpenMapApiHandler$handleApi$1$5", "com_tt_miniapp_webbridge_sync_map_OpenMapApiHandler$handleApi$1$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                            }
                                        });
                                        OpenMapApiHandler.this.callbackOk();
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                }
                throw new Exception("longitude");
            }
            throw new Exception("latitude");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.map.ope72", "hapi", "java/lang/Exception", ProfileManager.VERSION);
            abstractC1801410wrwCallbackParamsInvalid.callbackParamsInvalid(e.getMessage());
        }
    }
}
