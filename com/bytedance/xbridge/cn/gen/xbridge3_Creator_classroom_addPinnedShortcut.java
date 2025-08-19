package com.bytedance.xbridge.cn.gen;

import X.AbstractC1504140p8T;
import Y.ACListenerS245S0200000_10;
import Y.ACListenerS29S1100000_2;
import Y.ACListenerS555S0100000_31;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.widget.FrameLayout;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.content.pm.ShortcutManagerCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.dialog.alert.view.DialogEntranceView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.classroom_host_impl.utils.shortcut_permmission.ShortcutPermissionStatus;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_classroom_addPinnedShortcut {
    public static IDLXBridgeMethod create() {
        return new AbstractC1504140p8T() { // from class: X.0p8Z
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                final InterfaceC1504150p8U params = (InterfaceC1504150p8U) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final Activity ownerActivity = bridgeContext.getOwnerActivity();
                Integer numValueOf = null;
                if (ownerActivity != null && Build.VERSION.SDK_INT >= 26) {
                    if (C441310HCc.LIZ(ownerActivity, params.getId())) {
                        DuxToast.showText(ownerActivity, "您已创建快捷方式，无需重复添加");
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1504170p8W.class);
                        ((InterfaceC1504170p8W) xBaseModelCreateXModel).setAction("had_added");
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        return;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(params.getIcon());
                    lightenImageRequestBuilderLoad.LIZLLL = ownerActivity;
                    lightenImageRequestBuilderLoad.callerId("classroom.addPinShortcut");
                    lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0p8X
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            String message;
                            CompletionBlock<InterfaceC1504170p8W> completionBlock = callback;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("icon download fail , throwable = ");
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            sb.append(message);
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, StringBuilderCache.release(sb), null, 4, null);
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            if (bitmap != null) {
                                Activity activity = ownerActivity;
                                String id = params.getId();
                                String name = params.getName();
                                String schema = params.getSchema();
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                Intrinsics.checkNotNullParameter(id, "id");
                                Intrinsics.checkNotNullParameter(name, "name");
                                Intrinsics.checkNotNullParameter(schema, "schema");
                                C439810H6i.LIZ.getClass();
                                try {
                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(schema));
                                    ShortcutInfoCompat.Builder builder = new ShortcutInfoCompat.Builder(activity, id);
                                    builder.setShortLabel(name);
                                    builder.setIcon(IconCompat.createWithBitmap(bitmap));
                                    builder.setIntent(intent);
                                    ShortcutInfoCompat shortcutInfoCompatBuild = builder.build();
                                    Intrinsics.checkNotNullExpressionValue(shortcutInfoCompatBuild, "build(...)");
                                    Result.m1866constructorimpl(Boolean.valueOf(ShortcutManagerCompat.requestPinShortcut(activity, shortcutInfoCompatBuild, null)));
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.u.cla3.ut.sho7.PinedShortcutPermissionHelper", "addPinnedShortcut", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                                InterfaceC1504190p8Y pacifyDialogConfig = params.getPacifyDialogConfig();
                                if (pacifyDialogConfig != null && pacifyDialogConfig.getEnable() && !C441310HCc.LIZ(ownerActivity, params.getId())) {
                                    Activity context = ownerActivity;
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    C439810H6i.LIZ.getClass();
                                    if (C439810H6i.LIZ().LIZIZ(context) != ShortcutPermissionStatus.GRANTED) {
                                        final Activity activity2 = ownerActivity;
                                        String title = pacifyDialogConfig.getTitle();
                                        if (title == null) {
                                            title = "已尝试添加入口到桌面";
                                        }
                                        String des = pacifyDialogConfig.getDes();
                                        if (des == null) {
                                            des = "若添加失败，请前往系统设置，为本应用打开\"创建桌面快捷方式\"的权限";
                                        }
                                        final String guideDes = pacifyDialogConfig.getGuideDes();
                                        final String str = "";
                                        if (guideDes == null) {
                                            guideDes = "";
                                        }
                                        String guideSchema = pacifyDialogConfig.getGuideSchema();
                                        if (guideSchema != null) {
                                            str = guideSchema;
                                        }
                                        String negativeBtn = pacifyDialogConfig.getNegativeBtn();
                                        if (negativeBtn == null) {
                                            negativeBtn = "我知道了";
                                        }
                                        String positiveBtn = pacifyDialogConfig.getPositiveBtn();
                                        if (positiveBtn == null) {
                                            positiveBtn = "前往设置";
                                        }
                                        CompletionBlock<InterfaceC1504170p8W> completionBlock = callback;
                                        ACListenerS555S0100000_31 aCListenerS555S0100000_31 = new ACListenerS555S0100000_31(completionBlock, 8);
                                        ACListenerS555S0100000_31 aCListenerS555S0100000_312 = new ACListenerS555S0100000_31(completionBlock, 9);
                                        Intrinsics.checkNotNullParameter(activity2, "activity");
                                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity2);
                                        duxAlertDialogBuilder.message(des);
                                        duxAlertDialogBuilder.title(title);
                                        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, negativeBtn, new ACListenerS555S0100000_31(aCListenerS555S0100000_312, 10), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                                        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, positiveBtn, new ACListenerS245S0200000_10(activity2, aCListenerS555S0100000_31, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                                        if (StringUtilsKt.isNonNullOrEmpty(guideDes) && StringUtilsKt.isNonNullOrEmpty(str)) {
                                            duxAlertDialogBuilder.body(new StyleController() { // from class: X.05NY
                                                @Override // com.bytedance.dux.dialog.alert.StyleController
                                                public final void attachToDialog(DuxAlertDialog dialog) {
                                                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                                                }

                                                @Override // com.bytedance.dux.dialog.alert.StyleController
                                                public final void attachToParent(Context context2, FrameLayout parent) {
                                                    Intrinsics.checkNotNullParameter(context2, "context");
                                                    Intrinsics.checkNotNullParameter(parent, "parent");
                                                    DialogEntranceView dialogEntranceView = new DialogEntranceView(activity2, null, false, 6, null);
                                                    String str2 = guideDes;
                                                    Activity activity3 = activity2;
                                                    String str3 = str;
                                                    dialogEntranceView.getTextView().setText(str2);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dialogEntranceView, new ACListenerS29S1100000_2(activity3, str3, 52));
                                                    parent.addView(dialogEntranceView);
                                                }
                                            });
                                        }
                                        duxAlertDialogBuilder.autoDismiss(true);
                                        duxAlertDialogBuilder.show();
                                        return;
                                    }
                                }
                                CompletionBlock<InterfaceC1504170p8W> completionBlock2 = callback;
                                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1504170p8W.class);
                                ((InterfaceC1504170p8W) xBaseModelCreateXModel2).setAction("add");
                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                                return;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "icon download complete , bitmap is null}", null, 4, null);
                        }
                    });
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("version : ");
                sb.append(Build.VERSION.SDK_INT);
                sb.append(" , activity : ");
                if (ownerActivity != null) {
                    numValueOf = Integer.valueOf(ownerActivity.hashCode());
                }
                sb.append(numValueOf);
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb), null, 4, null);
            }
        };
    }
}
