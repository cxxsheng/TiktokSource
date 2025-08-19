package com.ss.android.ugc.aweme.projectscreen_api.widget.sidepanel;

import O.O;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class SideSheetPanelFragment extends AppCompatDialogFragment implements SceneInterface {
    public boolean autoSwitchDayNight;
    public Function1<? super MotionEvent, Boolean> dispatchTouchEvent;
    public boolean floatHeader;
    public Function0<Boolean> interceptDialogCancelCallback;
    public Function0<Boolean> onDialogBackPressCallback;
    public DialogInterface.OnDismissListener onDismissListener;
    public View.OnClickListener outsideClickListener;
    public BasicPanelHeader panelHeader;
    public int styleId = R.style.__res_0x7f12033a;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/projectscreen_api/widget/sidepanel/SideSheetPanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SideSheetPanelFragment";
    }

    public final boolean getAutoSwitchDayNight() {
        return this.autoSwitchDayNight;
    }

    public final Function1<MotionEvent, Boolean> getDispatchTouchEvent() {
        return this.dispatchTouchEvent;
    }

    public final boolean getFloatHeader() {
        return this.floatHeader;
    }

    public final Function0<Boolean> getInterceptDialogCancelCallback() {
        return this.interceptDialogCancelCallback;
    }

    public final Function0<Boolean> getOnDialogBackPressCallback() {
        return this.onDialogBackPressCallback;
    }

    public final DialogInterface.OnDismissListener getOnDismissListener() {
        return this.onDismissListener;
    }

    public final View.OnClickListener getOutsideClickListener() {
        return this.outsideClickListener;
    }

    public final BasicPanelHeader getPanelHeader() {
        return this.panelHeader;
    }

    public final int getStyleId() {
        return this.styleId;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.w.sid13.sid14", "dis", "java/lang/Exception", ProfileManager.VERSION);
            ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
        }
    }

    public final void setAutoSwitchDayNight(boolean z) {
        this.autoSwitchDayNight = z;
    }

    public final void setDispatchTouchEvent(Function1<? super MotionEvent, Boolean> function1) {
        this.dispatchTouchEvent = function1;
    }

    public final void setFloatHeader(boolean z) {
        this.floatHeader = z;
    }

    public final void setInterceptDialogCancelCallback(Function0<Boolean> function0) {
        this.interceptDialogCancelCallback = function0;
    }

    public final void setOnDialogBackPressCallback(Function0<Boolean> function0) {
        this.onDialogBackPressCallback = function0;
    }

    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
    }

    public final void setOutsideClickListener(View.OnClickListener onClickListener) {
        this.outsideClickListener = onClickListener;
    }

    public final void setPanelHeader(BasicPanelHeader basicPanelHeader) {
        this.panelHeader = basicPanelHeader;
    }

    public final void setStyleId(int i) {
        this.styleId = i;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogInterface.OnDismissListener onDismissListener = this.onDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        SideSheetPanelDialog sideSheetPanelDialog = new SideSheetPanelDialog(contextRequireContext, this.styleId);
        sideSheetPanelDialog.setPanelHeader(this.panelHeader);
        sideSheetPanelDialog.setOnDialogBackPressCallback(this.onDialogBackPressCallback);
        sideSheetPanelDialog.setAutoSwitchDayNight(this.autoSwitchDayNight);
        sideSheetPanelDialog.setDispatchTouchEvent(this.dispatchTouchEvent);
        sideSheetPanelDialog.setOutsideClickListener(this.outsideClickListener);
        sideSheetPanelDialog.setInterceptDialogCancelCallback(this.interceptDialogCancelCallback);
        sideSheetPanelDialog.setFloatHeader(this.floatHeader);
        return sideSheetPanelDialog;
    }
}
