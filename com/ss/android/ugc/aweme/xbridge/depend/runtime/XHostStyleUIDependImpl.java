package com.ss.android.ugc.aweme.xbridge.depend.runtime;

import X.C1152650fzY;
import X.C1500930p3I;
import X.C1545820qDh;
import Y.ADListenerS715S0100000_31;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.view.TitleBarConfig;
import com.bytedance.ies.bullet.ui.common.view.TitleBarRightBtn;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.xbridge.base.runtime.depend.ActionSheetBuilder;
import com.bytedance.ies.xbridge.base.runtime.depend.ActionSheetBuilderAction;
import com.bytedance.ies.xbridge.base.runtime.depend.DialogBuilder;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.PageTitleBar;
import com.bytedance.ies.xbridge.base.runtime.depend.ShowActionSheetListener;
import com.bytedance.ies.xbridge.base.runtime.depend.ToastBuilder;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS205S0101000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XHostStyleUIDependImpl implements IHostStyleUIDepend {
    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend
    public final Boolean hideLoading(XContextProviderFactory xContextProviderFactory) {
        Context context = (Context) C1152650fzY.LIZ(xContextProviderFactory, Context.class);
        if (context == null) {
            return Boolean.FALSE;
        }
        XBridgeMethodHelper.INSTANCE.getClass();
        Activity activityLIZ = XBridgeMethodHelper.LIZ(context);
        if (activityLIZ == null) {
            return Boolean.FALSE;
        }
        IBulletContainer iBulletContainer = (IBulletContainer) C1152650fzY.LIZ(xContextProviderFactory, IBulletContainer.class);
        if (iBulletContainer == null) {
            return Boolean.FALSE;
        }
        if (iBulletContainer instanceof BulletContainerView) {
            if (!activityLIZ.isFinishing()) {
                ((BulletContainerView) iBulletContainer).dispatchHideLoading();
            }
            return Boolean.TRUE;
        }
        if (activityLIZ instanceof AbsBulletContainerActivity) {
            AbsBulletContainerActivity absBulletContainerActivity = (AbsBulletContainerActivity) activityLIZ;
            if (!absBulletContainerActivity.isFinishing()) {
                absBulletContainerActivity.hideLoading();
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend
    public final Boolean showDialog(DialogBuilder dialogBuilder) {
        Intrinsics.checkNotNullParameter(dialogBuilder, "dialogBuilder");
        Context actContext = XBridgeMethodHelper.INSTANCE.getActContext(dialogBuilder.getContext());
        if (actContext == null) {
            return Boolean.FALSE;
        }
        boolean cancelOnTouchOutside = dialogBuilder.getCancelOnTouchOutside();
        String positiveBtnText = dialogBuilder.getPositiveBtnText();
        DmtDialog.Builder builder = new DmtDialog.Builder(actContext);
        builder.setTitle(dialogBuilder.getTitle());
        builder.setMessage(dialogBuilder.getMessage());
        builder.setPositiveButton(positiveBtnText, dialogBuilder.getPositiveClickListener());
        if (dialogBuilder.getNegativeBtnText() != null && dialogBuilder.getNegativeClickListener() != null) {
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

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend
    public final Boolean showLoading(XContextProviderFactory xContextProviderFactory) {
        Context context = (Context) C1152650fzY.LIZ(xContextProviderFactory, Context.class);
        if (context == null) {
            return Boolean.FALSE;
        }
        XBridgeMethodHelper.INSTANCE.getClass();
        Activity activityLIZ = XBridgeMethodHelper.LIZ(context);
        if (activityLIZ == null) {
            return Boolean.FALSE;
        }
        IBulletContainer iBulletContainer = (IBulletContainer) C1152650fzY.LIZ(xContextProviderFactory, IBulletContainer.class);
        if (iBulletContainer == null) {
            return Boolean.FALSE;
        }
        if (iBulletContainer instanceof BulletContainerView) {
            if (!activityLIZ.isFinishing()) {
                ((BulletContainerView) iBulletContainer).dispatchShowLoading();
            }
            return Boolean.TRUE;
        }
        if (activityLIZ instanceof AbsBulletContainerActivity) {
            AbsBulletContainerActivity absBulletContainerActivity = (AbsBulletContainerActivity) activityLIZ;
            if (!absBulletContainerActivity.isFinishing()) {
                absBulletContainerActivity.showLoading();
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend
    public final Boolean showToast(ToastBuilder toastBuilder) {
        Intrinsics.checkNotNullParameter(toastBuilder, "toastBuilder");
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

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend
    public final Boolean showLoading(C1500930p3I showLoadingParams, XContextProviderFactory xContextProviderFactory) {
        Intrinsics.checkNotNullParameter(showLoadingParams, "showLoadingParams");
        return null;
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend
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
                    duxActionSheetBuilder.addAction(actionSheetBuilderAction.getTitle(), actionSheetBuilderAction.getSubtitle(), new ALambdaS205S0101000_31(showActionSheetListener, i, 2));
                } else if (Intrinsics.areEqual(actionSheetBuilderAction.getType(), "warn")) {
                    String title2 = actionSheetBuilderAction.getTitle();
                    if (title2 != null) {
                        str = title2;
                    }
                    duxActionSheetBuilder.addHighlightAction(str, new ALambdaS205S0101000_31(showActionSheetListener, i, 3));
                }
                i = i2;
            } else {
                DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
                duxActionSheetBuild.addOnDismissListener(new ADListenerS715S0100000_31(showActionSheetListener, 2));
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                Intrinsics.checkNotNull(supportFragmentManager);
                duxActionSheetBuild.show(supportFragmentManager, "");
                return Boolean.TRUE;
            }
        }
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend
    public final void setPageNaviStyle(XContextProviderFactory xContextProviderFactory, Activity activity, PageTitleBar pageTitleBar) {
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
