package com.ss.android.ugc.aweme.dsp.bridge;

import X.C18HV;
import X.C18HW;
import X.C2293861Ejl;
import X.DialogInterfaceOnDismissListenerC1013090cMS;
import X.InterfaceC21297618Gd;
import X.InterfaceC21297718Ge;
import Y.ACListenerS41S0100000_3;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.dux.dialog.base.AbstractDialogBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class DspShowDuxAlertDialogMethod extends C18HV {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(445));

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
        C18HW params = (C18HW) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity not found", null, 4, null);
        }
        Intrinsics.checkNotNull(topActivity);
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(topActivity);
        Number iconStyle = params.getIconStyle();
        String iconDataUrl = params.getIconDataUrl();
        if (iconDataUrl != null) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) iconDataUrl, new char[]{','}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 2) {
                String str = (String) listSplit$default.get(0);
                if (StringsKt__StringsJVMKt.startsWith$default(str, "data:image", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(str, ";base64", false, 2, null)) {
                    try {
                        byte[] bArrDecode = Base64.decode((String) listSplit$default.get(1), 0);
                        if (bArrDecode != null && bArrDecode.length != 0) {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
                        } else {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = null;
                        }
                        Drawable drawableLIZ = C2293861Ejl.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
                        if (drawableLIZ != null) {
                            if (Intrinsics.areEqual((Object) iconStyle, (Object) 0)) {
                                duxAlertDialogBuilder.LJFF(drawableLIZ);
                            } else if (Intrinsics.areEqual((Object) iconStyle, (Object) 1)) {
                                duxAlertDialogBuilder.banner(drawableLIZ);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.br.dsp4", "durtdra1", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "icon data url parse failed", null, 4, null);
            return;
        }
        String title = params.getTitle();
        if (title != null) {
            duxAlertDialogBuilder.title(title);
        }
        String content = params.getContent();
        if (content != null) {
            if (Intrinsics.areEqual(params.getContentMoreThanTwoLines(), Boolean.TRUE)) {
                duxAlertDialogBuilder.LJI(content);
            } else {
                duxAlertDialogBuilder.message(content);
            }
        }
        String cancelText = params.getCancelText();
        if (cancelText != null) {
            duxAlertDialogBuilder.negativeButton(cancelText, new ALambdaS940S0100000_3(this, 26));
        }
        String confirmText = params.getConfirmText();
        if (confirmText != null) {
            duxAlertDialogBuilder.positiveButton(confirmText, new ALambdaS940S0100000_3(this, 27));
        }
        String neutralText = params.getNeutralText();
        if (neutralText != null) {
            duxAlertDialogBuilder.neutralButton(neutralText, new ALambdaS940S0100000_3(this, 28));
        }
        Number buttonStyle = params.getButtonStyle();
        if (Intrinsics.areEqual((Object) buttonStyle, (Object) 0)) {
            duxAlertDialogBuilder.horizontalButton();
        } else if (Intrinsics.areEqual((Object) buttonStyle, (Object) 1)) {
            duxAlertDialogBuilder.verticalButton();
        } else if (Intrinsics.areEqual((Object) buttonStyle, (Object) 2)) {
            duxAlertDialogBuilder.primaryButton();
        }
        InterfaceC21297618Gd imageSize = params.getImageSize();
        if (imageSize != null) {
            duxAlertDialogBuilder.imageSize(imageSize.getWidth().intValue(), imageSize.getHeight().intValue());
        }
        duxAlertDialogBuilder.cancelable(params.getCancelable());
        boolean showCloseIcon = params.getShowCloseIcon();
        ACListenerS41S0100000_3 aCListenerS41S0100000_3 = new ACListenerS41S0100000_3(this, 315);
        duxAlertDialogBuilder.LJI = showCloseIcon;
        duxAlertDialogBuilder.LIZJ = aCListenerS41S0100000_3;
        Number closeIconStyle = params.getCloseIconStyle();
        if (Intrinsics.areEqual((Object) closeIconStyle, (Object) 0)) {
            AbstractDialogBuilder.LIZIZ(duxAlertDialogBuilder, AbstractDialog.CloseIconStyle.DARK);
        } else if (Intrinsics.areEqual((Object) closeIconStyle, (Object) 1)) {
            AbstractDialogBuilder.LIZIZ(duxAlertDialogBuilder, AbstractDialog.CloseIconStyle.LIGHT);
        }
        duxAlertDialogBuilder.forceHideCloseIcon(params.getForceHideCloseIcon());
        Boolean bodyHeightMatchParent = params.getBodyHeightMatchParent();
        if (bodyHeightMatchParent != null) {
            duxAlertDialogBuilder.LJJIJ = bodyHeightMatchParent.booleanValue();
        }
        duxAlertDialogBuilder.onDismiss((DialogInterfaceOnDismissListenerC1013090cMS) this.d.getValue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC21297718Ge.class), null, 2, null);
    }
}
