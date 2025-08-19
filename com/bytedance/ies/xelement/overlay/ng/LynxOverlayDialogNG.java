package com.bytedance.ies.xelement.overlay.ng;

import X.C1261570ipE;
import X.C14Q6;
import X.C14Q7;
import X.C2293001EiN;
import X.C818860VxZ;
import X.InterfaceC2292981EiL;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Window;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.lynx.tasm.behavior.TouchEventDispatcher;
import com.lynx.tasm.utils.ContextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LynxOverlayDialogNG extends Dialog {
    public static final C2293001EiN Companion = new Object() { // from class: X.1EiN
    };
    public String containerPopupTag;
    public final LynxOverlayViewNG overlay;
    public final Lazy statusBarHeight$delegate;
    public InterfaceC2292981EiL touchEventListener;

    public void com_bytedance_ies_xelement_overlay_ng_LynxOverlayDialogNG__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_ies_xelement_overlay_ng_LynxOverlayDialogNG__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_ies_xelement_overlay_ng_LynxOverlayDialogNG_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_ies_xelement_overlay_ng_LynxOverlayDialogNG__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_ies_xelement_overlay_ng_LynxOverlayDialogNG_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_ies_xelement_overlay_ng_LynxOverlayDialogNG_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_ies_xelement_overlay_ng_LynxOverlayDialogNG_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final String getContainerPopupTag() {
        return this.containerPopupTag;
    }

    private final int getStatusBarHeight() {
        return ((Number) this.statusBarHeight$delegate.getValue()).intValue();
    }

    public final int getSign() {
        return this.overlay.getProxy().getSign();
    }

    private final int getBelowContainerHeightOffset() {
        if (this.overlay.isStatusBarTranslucent() && this.overlay.isCutOutMode()) {
            return 0;
        }
        return -getStatusBarHeight();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (!isInvalidContext(context)) {
            super.dismiss();
        }
    }

    public final void setContainerPopupTag(String str) {
        this.containerPopupTag = str;
    }

    public final void setTouchListener(InterfaceC2292981EiL interfaceC2292981EiL) {
        this.touchEventListener = interfaceC2292981EiL;
    }

    public static void INVOKESPECIAL_com_bytedance_ies_xelement_overlay_ng_LynxOverlayDialogNG_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_ies_xelement_overlay_ng_LynxOverlayDialogNG_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LynxOverlayDialogNG lynxOverlayDialogNG) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(lynxOverlayDialogNG, false);
        }
        lynxOverlayDialogNG.com_bytedance_ies_xelement_overlay_ng_LynxOverlayDialogNG__hide$___twin___();
    }

    public static void com_bytedance_ies_xelement_overlay_ng_LynxOverlayDialogNG_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LynxOverlayDialogNG lynxOverlayDialogNG) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(lynxOverlayDialogNG, true);
        }
        lynxOverlayDialogNG.com_bytedance_ies_xelement_overlay_ng_LynxOverlayDialogNG__onStart$___twin___();
    }

    public static void com_bytedance_ies_xelement_overlay_ng_LynxOverlayDialogNG_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LynxOverlayDialogNG lynxOverlayDialogNG) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(lynxOverlayDialogNG, false);
        }
        lynxOverlayDialogNG.com_bytedance_ies_xelement_overlay_ng_LynxOverlayDialogNG__onStop$___twin___();
    }

    private final boolean isInvalidContext(Context context) {
        if (checkContextErrorCode(context) < 0) {
            return true;
        }
        return false;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }

    public final boolean superDispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.dispatchTouchEvent(ev);
    }

    public final int checkContextErrorCode(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing()) {
                return -1;
            }
            if (activity.isDestroyed()) {
                return -2;
            }
            return 0;
        }
        return 1;
    }

    public final int getStatusBarHeight(Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public final boolean innerDispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean z = false;
        if (handleTouchEvent(ev.getX(), ev.getY())) {
            float transLeft = this.overlay.getTransLeft();
            float transTop = this.overlay.getTransTop();
            ev.offsetLocation(-transLeft, -transTop);
            TouchEventDispatcher touchEventDispatcher = this.overlay.getTouchEventDispatcher();
            if (touchEventDispatcher != null && touchEventDispatcher.onTouchEvent(ev, this.overlay)) {
                z = true;
            }
            ev.offsetLocation(transLeft, transTop);
        }
        return z;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC2292981EiL interfaceC2292981EiL = this.touchEventListener;
        if (interfaceC2292981EiL != null && interfaceC2292981EiL.dispatchTouchEvent(ev)) {
            innerDispatchTouchEvent(ev);
            return false;
        }
        if (innerDispatchTouchEvent(ev)) {
            return super.dispatchTouchEvent(ev);
        }
        List<C14Q7> list = C14Q6.LIZ;
        Iterator it = ((ArrayList) C14Q6.LIZ).iterator();
        while (it.hasNext()) {
            C14Q7 c14q7 = (C14Q7) it.next();
            if (c14q7.LIZIZ.innerDispatchTouchEvent(ev) && !Intrinsics.areEqual(this, c14q7.LIZIZ)) {
                return c14q7.LIZIZ.superDispatchTouchEvent(ev);
            }
        }
        ArrayList arrayList = (ArrayList) C14Q6.LIZ;
        if (!(!arrayList.isEmpty())) {
            return false;
        }
        return ((C14Q7) arrayList.get(0)).LIZIZ.dispatchTouchEventToBelowContainer(ev);
    }

    public final boolean dispatchTouchEventToBelowContainer(MotionEvent event) {
        boolean z;
        ActivityResultCaller activityResultCallerFindFragmentByTag;
        Dialog dialog;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(event, "event");
        Activity activity = ContextUtils.getActivity(this.overlay.getLynxContext());
        String str = this.containerPopupTag;
        boolean zDispatchTouchEvent = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            DialogFragment dialogFragment = null;
            if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                activityResultCallerFindFragmentByTag = supportFragmentManager.findFragmentByTag(this.containerPopupTag);
            } else {
                activityResultCallerFindFragmentByTag = null;
            }
            if (activityResultCallerFindFragmentByTag instanceof DialogFragment) {
                dialogFragment = (DialogFragment) activityResultCallerFindFragmentByTag;
            }
            float belowContainerHeightOffset = getBelowContainerHeightOffset();
            event.offsetLocation(-0.0f, -belowContainerHeightOffset);
            if (dialogFragment != null && (dialog = dialogFragment.getDialog()) != null) {
                zDispatchTouchEvent = dialog.dispatchTouchEvent(event);
            }
            event.offsetLocation(0.0f, belowContainerHeightOffset);
        } else if (activity != null) {
            float belowContainerHeightOffset2 = getBelowContainerHeightOffset();
            event.offsetLocation(-0.0f, -belowContainerHeightOffset2);
            boolean zDispatchTouchEvent2 = activity.dispatchTouchEvent(event);
            event.offsetLocation(0.0f, belowContainerHeightOffset2);
            return zDispatchTouchEvent2;
        }
        return zDispatchTouchEvent;
    }

    private final boolean handleTouchEvent(float f, float f2) {
        return this.overlay.needHandleEvent(f, f2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxOverlayDialogNG(Context context, LynxOverlayViewNG overlay) {
        super(context, R.style.__res_0x7f1204d6);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        this.overlay = overlay;
        this.statusBarHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 98));
    }
}
