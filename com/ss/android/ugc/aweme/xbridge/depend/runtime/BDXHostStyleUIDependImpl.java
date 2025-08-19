package com.ss.android.ugc.aweme.xbridge.depend.runtime;

import X.C1152650fzY;
import X.C1545820qDh;
import Y.ADListenerS715S0100000_31;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.view.TitleBarConfig;
import com.bytedance.ies.bullet.ui.common.view.TitleBarRightBtn;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.base.runtime.model.XShowLoadingParams;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.runtime.depend.ActionSheetBuilder;
import com.bytedance.sdk.xbridge.cn.runtime.depend.ActionSheetBuilderAction;
import com.bytedance.sdk.xbridge.cn.runtime.depend.DialogBuilder;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.PageTitleBar;
import com.bytedance.sdk.xbridge.cn.runtime.depend.ShowActionSheetListener;
import com.bytedance.sdk.xbridge.cn.runtime.depend.ToastBuilder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS205S0101000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BDXHostStyleUIDependImpl implements IHostStyleUIDepend {
    public final String LIZ = BDXHostStyleUIDependImpl.class.getSimpleName();

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend
    public final Boolean hideLoading(IBDXBridgeContext iBDXBridgeContext) {
        Activity ownerActivity;
        if (iBDXBridgeContext != null && (ownerActivity = iBDXBridgeContext.getOwnerActivity()) != null) {
            IBulletContainer iBulletContainer = (IBulletContainer) C1152650fzY.LIZIZ(iBDXBridgeContext, IBulletContainer.class);
            if (iBulletContainer == null) {
                return Boolean.FALSE;
            }
            if (iBulletContainer instanceof BulletContainerView) {
                if (!ownerActivity.isFinishing()) {
                    ((BulletContainerView) iBulletContainer).dispatchHideLoading();
                }
                return Boolean.TRUE;
            }
            if (ownerActivity instanceof AbsBulletContainerActivity) {
                AbsBulletContainerActivity absBulletContainerActivity = (AbsBulletContainerActivity) ownerActivity;
                if (!absBulletContainerActivity.isFinishing()) {
                    absBulletContainerActivity.hideLoading();
                }
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        return Boolean.FALSE;
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend
    public final Boolean showLoading(IBDXBridgeContext iBDXBridgeContext) {
        Activity ownerActivity;
        if (iBDXBridgeContext != null && (ownerActivity = iBDXBridgeContext.getOwnerActivity()) != null) {
            IBulletContainer iBulletContainer = (IBulletContainer) C1152650fzY.LIZIZ(iBDXBridgeContext, IBulletContainer.class);
            if (iBulletContainer == null) {
                return Boolean.FALSE;
            }
            if (iBulletContainer instanceof BulletContainerView) {
                if (!ownerActivity.isFinishing()) {
                    ((BulletContainerView) iBulletContainer).dispatchShowLoading();
                }
                return Boolean.TRUE;
            }
            if (ownerActivity instanceof AbsBulletContainerActivity) {
                AbsBulletContainerActivity absBulletContainerActivity = (AbsBulletContainerActivity) ownerActivity;
                if (!absBulletContainerActivity.isFinishing()) {
                    absBulletContainerActivity.showLoading();
                }
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        return Boolean.FALSE;
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend
    public final Boolean showDialog(DialogBuilder dialogBuilder) {
        boolean z;
        Intrinsics.checkNotNullParameter(dialogBuilder, "dialogBuilder");
        Context actContext = XBridgeMethodHelper.INSTANCE.getActContext(dialogBuilder.getContext());
        if (actContext == null) {
            return Boolean.FALSE;
        }
        boolean cancelOnTouchOutside = dialogBuilder.getCancelOnTouchOutside();
        String positiveBtnText = dialogBuilder.getPositiveBtnText();
        if (dialogBuilder.getNegativeBtnText() != null && dialogBuilder.getNegativeClickListener() != null) {
            z = true;
        } else {
            z = false;
        }
        if (ABManager.getInstance().getBooleanValue(true, "ui_xbridge_use_dux", 31744, false)) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(actContext);
            duxAlertDialogBuilder.title(dialogBuilder.getTitle());
            duxAlertDialogBuilder.LJI(dialogBuilder.getMessage());
            Intrinsics.checkNotNull(positiveBtnText);
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, positiveBtnText, dialogBuilder.getPositiveClickListener(), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            if (z && !TextUtils.isEmpty(dialogBuilder.getNegativeBtnText())) {
                String negativeBtnText = dialogBuilder.getNegativeBtnText();
                Intrinsics.checkNotNull(negativeBtnText);
                DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, negativeBtnText, dialogBuilder.getNegativeClickListener(), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            }
            if (cancelOnTouchOutside && dialogBuilder.getCancelListener() != null) {
                DialogInterface.OnCancelListener cancelListener = dialogBuilder.getCancelListener();
                Intrinsics.checkNotNull(cancelListener);
                duxAlertDialogBuilder.onCancel(cancelListener);
            }
            duxAlertDialogBuilder.cancelable(cancelOnTouchOutside);
            duxAlertDialogBuilder.show();
            return Boolean.TRUE;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(actContext);
        builder.setTitle(dialogBuilder.getTitle());
        builder.setMessage(dialogBuilder.getMessage());
        builder.setPositiveButton(positiveBtnText, dialogBuilder.getPositiveClickListener());
        if (z) {
            builder.setNegativeButton(dialogBuilder.getNegativeBtnText(), dialogBuilder.getNegativeClickListener());
        }
        if (cancelOnTouchOutside) {
            builder.setOnCancelListener(dialogBuilder.getCancelListener());
        }
        Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
        dialogShowDmtDialog.setCancelable(cancelOnTouchOutside);
        dialogShowDmtDialog.setCanceledOnTouchOutside(cancelOnTouchOutside);
        return Boolean.TRUE;
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend
    public final Boolean showToast(ToastBuilder toastBuilder) {
        Intrinsics.checkNotNullParameter(toastBuilder, "toastBuilder");
        if (ABManager.getInstance().getBooleanValue(true, "ui_xbridge_use_dux", 31744, false)) {
            String str = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("context:");
            sb.append(toastBuilder.getContext());
            sb.append(", message:");
            sb.append(toastBuilder.getMessage());
            sb.append(", type: ");
            sb.append(toastBuilder.getType());
            sb.append(", duration:");
            sb.append(toastBuilder.getDuration());
            CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(toastBuilder.getType(), "success") && !Intrinsics.areEqual(toastBuilder.getType(), "error")) {
                return Boolean.FALSE;
            }
            if (ABManager.getInstance().getBooleanValue(true, "ui_xbridge_dux_newtoast", 31744, true)) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, toastBuilder.getContext(), toastBuilder.getMessage(), null, null, 0, false, null, false, 252, null);
            } else {
                DuxToast.showText(toastBuilder.getContext(), toastBuilder.getMessage());
            }
            return Boolean.TRUE;
        }
        String type = toastBuilder.getType();
        if (Intrinsics.areEqual(type, "success")) {
            DmtToast.makePositiveToast(toastBuilder.getContext(), toastBuilder.getMessage(), 0).show();
            return Boolean.TRUE;
        }
        if (Intrinsics.areEqual(type, "error")) {
            DmtToast.makeNegativeToast(toastBuilder.getContext(), toastBuilder.getMessage(), 0).show();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend
    public final Boolean showLoading(XShowLoadingParams xShowLoadingParams, IBDXBridgeContext iBDXBridgeContext) {
        return IHostStyleUIDepend.DefaultImpls.showLoading(this, xShowLoadingParams, iBDXBridgeContext);
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend
    public final Boolean showActionSheet(ActionSheetBuilder actionSheetBuilder, ShowActionSheetListener showActionSheetListener) {
        Intrinsics.checkNotNullParameter(actionSheetBuilder, "actionSheetBuilder");
        Intrinsics.checkNotNullParameter(showActionSheetListener, "showActionSheetListener");
        Context context = actionSheetBuilder.getContext();
        if (!(context instanceof FragmentActivity)) {
            return Boolean.FALSE;
        }
        DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
        String title = actionSheetBuilder.getTitle();
        String subtitle = actionSheetBuilder.getSubtitle();
        duxActionSheetBuilder.LIZ = title;
        duxActionSheetBuilder.LIZIZ = subtitle;
        Iterator<T> it = actionSheetBuilder.getActions().iterator();
        int i = 0;
        while (true) {
            String str = "";
            if (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ActionSheetBuilderAction actionSheetBuilderAction = (ActionSheetBuilderAction) next;
                if (Intrinsics.areEqual(actionSheetBuilderAction.getType(), "default")) {
                    duxActionSheetBuilder.addAction(actionSheetBuilderAction.getTitle(), actionSheetBuilderAction.getSubtitle(), new ALambdaS205S0101000_31(showActionSheetListener, i, 0));
                } else if (Intrinsics.areEqual(actionSheetBuilderAction.getType(), "warn")) {
                    String title2 = actionSheetBuilderAction.getTitle();
                    if (title2 != null) {
                        str = title2;
                    }
                    duxActionSheetBuilder.addHighlightAction(str, new ALambdaS205S0101000_31(showActionSheetListener, i, 1));
                }
                i = i2;
            } else {
                DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
                duxActionSheetBuild.addOnDismissListener(new ADListenerS715S0100000_31(showActionSheetListener, 1));
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                Intrinsics.checkNotNull(supportFragmentManager);
                duxActionSheetBuild.show(supportFragmentManager, "");
                return Boolean.TRUE;
            }
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend
    public final void setPageNaviStyle(IBDXBridgeContext iBDXBridgeContext, Activity activity, PageTitleBar pageTitleBar) {
        String title;
        String titleColor;
        String navBarColor;
        if (activity instanceof AbsBulletContainerActivity) {
            AbsBulletContainerActivity absBulletContainerActivity = (AbsBulletContainerActivity) activity;
            TitleBarRightBtn titleBarRightBtnLIZ = null;
            if (pageTitleBar != null) {
                title = pageTitleBar.getTitle();
                titleColor = pageTitleBar.getTitleColor();
                navBarColor = pageTitleBar.getNavBarColor();
                String navBtnType = pageTitleBar.getNavBtnType();
                if (navBtnType != null) {
                    TitleBarRightBtn.Companion.getClass();
                    titleBarRightBtnLIZ = C1545820qDh.LIZ(navBtnType);
                }
            } else {
                title = null;
                titleColor = null;
                navBarColor = null;
            }
            absBulletContainerActivity.setTitleBarStatus(new TitleBarConfig(title, titleColor, navBarColor, titleBarRightBtnLIZ));
        }
    }
}
