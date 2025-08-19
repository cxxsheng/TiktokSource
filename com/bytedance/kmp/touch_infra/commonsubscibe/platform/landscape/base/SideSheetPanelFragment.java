package com.bytedance.kmp.touch_infra.commonsubscibe.platform.landscape.base;

import O.O;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class SideSheetPanelFragment extends AppCompatDialogFragment implements SceneInterface {
    public static final int $stable = 8;
    public Function1<? super MotionEvent, Boolean> dispatchTouchEvent;
    public Function0<Boolean> interceptDialogCancelCallback;
    public Function0<Boolean> onDialogBackPressCallback;
    public DialogInterface.OnDismissListener onDismissListener;
    public View.OnClickListener outsideClickListener;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/kmp/touch_infra/commonsubscibe/platform/landscape/base/SideSheetPanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SideSheetPanelFragment";
    }

    public final Function1<MotionEvent, Boolean> getDispatchTouchEvent() {
        return this.dispatchTouchEvent;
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

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.km.touch_infra.commonsubscibe.pla.lan.ba.sid14", "dis", "java/lang/Exception", ProfileManager.VERSION);
            ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
        }
    }

    public final void setDispatchTouchEvent(Function1<? super MotionEvent, Boolean> function1) {
        this.dispatchTouchEvent = function1;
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
        SideSheetPanelDialog sideSheetPanelDialog = new SideSheetPanelDialog(contextRequireContext, R.style.__res_0x7f12033a);
        sideSheetPanelDialog.setOnDialogBackPressCallback(this.onDialogBackPressCallback);
        sideSheetPanelDialog.setDispatchTouchEvent(this.dispatchTouchEvent);
        sideSheetPanelDialog.setOutsideClickListener(this.outsideClickListener);
        sideSheetPanelDialog.setInterceptDialogCancelCallback(this.interceptDialogCancelCallback);
        return sideSheetPanelDialog;
    }
}
