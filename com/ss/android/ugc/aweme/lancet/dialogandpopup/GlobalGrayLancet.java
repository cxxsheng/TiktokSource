package com.ss.android.ugc.aweme.lancet.dialogandpopup;

import android.app.Dialog;
import android.view.View;
import android.widget.PopupWindow;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import kotlin.jvm.internal.Intrinsics;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public final class GlobalGrayLancet {
    public final void show() {
        Object obj = This.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.app.Dialog");
        Dialog dialog = (Dialog) obj;
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        Origin.callVoid();
    }

    public final void showAsDropDown(View view) {
        Object obj = This.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.widget.PopupWindow");
        PopupWindow popupWindow = (PopupWindow) obj;
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        Origin.callVoid();
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    public final void showAsDropDown(View view, int i, int i2) {
        Object obj = This.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.widget.PopupWindow");
        PopupWindow popupWindow = (PopupWindow) obj;
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        Origin.callVoid();
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    public final void showAsDropDown(View view, int i, int i2, int i3) {
        Object obj = This.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.widget.PopupWindow");
        PopupWindow popupWindow = (PopupWindow) obj;
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        Origin.callVoid();
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    public final void showAtLocation(View view, int i, int i2, int i3) {
        Object obj = This.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.widget.PopupWindow");
        PopupWindow popupWindow = (PopupWindow) obj;
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        Origin.callVoid();
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }
}
