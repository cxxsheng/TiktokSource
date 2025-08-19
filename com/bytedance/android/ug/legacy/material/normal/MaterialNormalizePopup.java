package com.bytedance.android.ug.legacy.material.normal;

import X.C810800VkZ;
import X.C810860Vkf;
import X.C856560XcB;
import Y.ADListenerS707S0100000_19;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.legacy.material.normal.MaterialNormalizePopup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.image.IDuxImageLoadDelegate;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class MaterialNormalizePopup {
    public MaterialNormalizePopup(final String taskId, final String enterFrom, final Context context, final C810860Vkf popupInfo, final Function0<Unit> onShow, Function0<Unit> onDismiss, final Function0<Unit> onFailed) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(popupInfo, "popupInfo");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 280, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 210, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        String strLJIIIIZZ = popupInfo.LJIIIIZZ();
        String strLIZJ = popupInfo.LIZJ();
        String strLIZIZ = popupInfo.LIZIZ();
        strLIZIZ = strLIZIZ == null ? "" : strLIZIZ;
        String strLJII = popupInfo.LJII();
        final String str = strLJII != null ? strLJII : "";
        final String strLIZ = popupInfo.LIZ();
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(strLJIIIIZZ);
        duxAlertDialogBuilder.message(strLIZJ);
        duxAlertDialogBuilder.banner(str, new IDuxImageLoadDelegate() { // from class: X.08cH
            @Override // com.bytedance.dux.image.IDuxImageLoadDelegate
            public final void load(final ImageView imageView, String url) {
                Intrinsics.checkNotNullParameter(imageView, "imageView");
                Intrinsics.checkNotNullParameter(url, "url");
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsKt.arrayListOf(url)));
                lightenImageRequestBuilderLoad.with(context);
                final String str2 = str;
                final Function0<Unit> function0 = onFailed;
                lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.08bz
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onProgress(float f) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCanceled() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bannerUrl = ");
                        sb.append(str2);
                        sb.append(" onCanceled.");
                        ALog.e("MaterialNormalizePopup", StringBuilderCache.release(sb));
                        function0.invoke();
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        C1275970jCS.LIZ(bitmap);
                        if (bitmap != null) {
                            imageView.setImageBitmap(bitmap);
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        String message;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bannerUrl = ");
                        sb.append(str2);
                        sb.append(" onFailed, error msg = ");
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        sb.append(message);
                        sb.append('.');
                        ALog.e("MaterialNormalizePopup", StringBuilderCache.release(sb));
                        function0.invoke();
                    }
                });
            }
        });
        duxAlertDialogBuilder.imageSize(iRoundToInt, iRoundToInt2);
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, strLIZIZ, new DialogInterface.OnClickListener() { // from class: X.0VkW
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                String str2;
                ALog.i("MaterialNormalizePopup", "positiveButton is clicked.");
                Map<String, String> mapLIZLLL = popupInfo.LIZLLL();
                if (mapLIZLLL == null || (str2 = mapLIZLLL.get("activity_name")) == null) {
                    str2 = "";
                }
                C810800VkZ.LIZIZ(str2, enterFrom, "major");
                C856560XcB.LIZIZ.LIZIZ(taskId, PopViewClickType.ACCEPT);
                MaterialNormalizePopup materialNormalizePopup = this;
                C810860Vkf c810860Vkf = popupInfo;
                final Context context2 = context;
                final String str3 = strLIZ;
                materialNormalizePopup.getClass();
                Map<String, Integer> mapLJ = c810860Vkf.LJ();
                if (mapLJ == null) {
                    mapLJ = new HashMap<>();
                }
                Integer num = mapLJ.get("check_login");
                if (num != null && num.intValue() == 1) {
                    if (!AccountProxyService.userService().isLogin()) {
                        AccountProxyService.showLogin(context2, "MaterialNormalizePopup", "MaterialNormalizePopup", null, new AccountProxyService.OnLoginCallback() { // from class: X.0VkX
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultCancelled(Bundle bundle) {
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                SmartRouter.buildRoute(context2, str3).open();
                            }
                        });
                        return;
                    } else {
                        SmartRouter.buildRoute(context2, str3).open();
                        return;
                    }
                }
                SmartRouter.buildRoute(context2, str3).open();
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.primaryButton();
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X.0VkV
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC810760VkV.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC810760VkV viewOnClickListenerC810760VkV, View view) {
                String str2;
                String simpleName;
                viewOnClickListenerC810760VkV.getClass();
                C856560XcB.LIZIZ.LIZIZ(taskId, PopViewClickType.CLOSE);
                Map<String, String> mapLIZLLL = popupInfo.LIZLLL();
                if (mapLIZLLL == null || (str2 = mapLIZLLL.get("activity_name")) == null) {
                    str2 = "";
                }
                C810800VkZ.LIZIZ(str2, enterFrom, "close");
                ALog.i("MaterialNormalizePopup", "closeIcon is clicked.");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ2 = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC810760VkV.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ2);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.mat.nor.MaterialNormalizePopup$dialog$1$3", "com_bytedance_android_ug_legacy_material_normal_MaterialNormalizePopup$dialog$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        duxAlertDialogBuilder.LJI = true;
        duxAlertDialogBuilder.LIZJ = onClickListener;
        duxAlertDialogBuilder.LIZIZ = new DialogInterface.OnShowListener() { // from class: X.0VkY
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                String str2;
                String str3;
                String queryParameter;
                ALog.i("MaterialNormalizePopup", "onShow is called.");
                Map<String, String> mapLIZLLL = popupInfo.LIZLLL();
                String str4 = "";
                if (mapLIZLLL == null || (str2 = mapLIZLLL.get("activity_name")) == null) {
                    str2 = "";
                }
                String enterFrom2 = enterFrom;
                Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                try {
                    C1251120iYN c1251120iYNLIZ = C810800VkZ.LIZ();
                    if (c1251120iYNLIZ == null || (str3 = c1251120iYNLIZ.LJ) == null) {
                        str3 = "";
                    }
                    Uri uri = Uri.parse(str3);
                    if (uri != null && (queryParameter = uri.getQueryParameter("gd_label")) != null) {
                        str4 = queryParameter;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("activity_name", str2);
                    jSONObject.put("enter_from", enterFrom2);
                    jSONObject.put("url", str3);
                    jSONObject.put("gd_label", str4);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("advertising_popup_show", jSONObject, "com.bytedance.android.ug.legacy.material.normal.MaterialNormalizeMobHelper", "com.bytedance.android.ug.legacy.material.normal.MaterialNormalizeMobHelper", "mobAdvertisingPopupShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.mat.nor.MaterialNormalizeMobHelper", "mobAdvertisingPopupShow", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                onShow.invoke();
            }
        };
        duxAlertDialogBuilder.LJ = new Function0<Boolean>() { // from class: com.bytedance.android.ug.legacy.material.normal.MaterialNormalizePopup$dialog$1$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                String str2;
                C856560XcB.LIZIZ.LIZ(taskId, PopViewCloseType.CLOSE_BY_SYSTEM_BACK);
                Map<String, String> mapLIZLLL = popupInfo.LIZLLL();
                if (mapLIZLLL == null || (str2 = mapLIZLLL.get("activity_name")) == null) {
                    str2 = "";
                }
                C810800VkZ.LIZIZ(str2, enterFrom, "back");
                ALog.i("MaterialNormalizePopup", "onBackPressed is called.");
                return Boolean.FALSE;
            }
        };
        duxAlertDialogBuilder.cancelable(true);
        duxAlertDialogBuilder.onCancel(new DialogInterface.OnCancelListener() { // from class: X.0Vka
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                ALog.i("MaterialNormalizePopup", "onCancel is called.");
            }
        });
        duxAlertDialogBuilder.onDismiss(new ADListenerS707S0100000_19(onDismiss, 1));
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        duxAlertDialogBuild.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
    }
}
