package com.ss.android.ugc.aweme.lancet.view;

import X.C1261570ipE;
import X.C1282220jMX;
import X.C822060W6n;
import X.C851540XLx;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.juggle.log.PermissionDialogMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class OperateLancet {
    public void dialogShow() {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
        } else {
            ModalEventMonitor.record(3, This.get().getClass().getName());
            Origin.callVoid();
        }
    }

    public void dismiss() {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ((PopupWindow) This.get());
        }
        Origin.callVoid();
    }

    public void toastShow() {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
            return;
        }
        ModalEventMonitor.record(1, This.get().getClass().getName());
        if (C1261570ipE.LIZIZ()) {
            C1261570ipE.LJ(C1282220jMX.LJIJ, System.currentTimeMillis(), This.get().getClass().getName(), null);
        }
        Origin.callVoid();
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return ((Boolean) Origin.call()).booleanValue();
        }
        boolean zBooleanValue = ((Boolean) Origin.call()).booleanValue();
        OperateMonitor.LIZJ(motionEvent);
        return zBooleanValue;
    }

    public void handlePauseP(Object obj) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
        } else {
            C822060W6n.LIZ(This.get().getClass().getSimpleName());
            Origin.callVoid();
        }
    }

    public void handleResumeP(Object obj) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
        } else {
            C822060W6n.LIZIZ(This.get().getClass().getSimpleName());
            Origin.callVoid();
        }
    }

    public void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
        } else {
            OperateMonitor.onClick(view, This.get().getClass().getName());
            Origin.callVoid();
        }
    }

    public boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return ((Boolean) Origin.call()).booleanValue();
        }
        OperateMonitor.onLongClick(view, This.get().getClass().getName());
        return ((Boolean) Origin.call()).booleanValue();
    }

    public void showAsDropDown(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
            return;
        }
        ModalEventMonitor.record(2, This.get().getClass().getName());
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZIZ((PopupWindow) This.get(), view);
        }
        Origin.callVoid();
    }

    public final void fragmentRequestPermissions(String[] strArr, int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
        } else {
            PermissionDialogMonitor.LIZ(strArr);
            Origin.callVoid();
        }
    }

    public void showAsDropDown(View view, int i, int i2) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
            return;
        }
        ModalEventMonitor.record(2, This.get().getClass().getName());
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZIZ((PopupWindow) This.get(), view);
        }
        Origin.callVoid();
    }

    public void showAtLocation(View view, int i, int i2, int i3) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
            return;
        }
        ModalEventMonitor.record(2, This.get().getClass().getName());
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZJ((PopupWindow) This.get(), view);
        }
        Origin.callVoid();
        PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner((PopupWindow) This.get());
    }

    public void showAsDropDown(View view, int i, int i2, int i3) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
            return;
        }
        ModalEventMonitor.record(2, This.get().getClass().getName());
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZIZ((PopupWindow) This.get(), view);
        }
        Origin.callVoid();
        PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner((PopupWindow) This.get());
    }
}
