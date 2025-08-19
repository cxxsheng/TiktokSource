package com.ss.android.ugc.push.permission_dialog.dynamic;

import X.C050C;
import X.C0HDD;
import X.C0I1O;
import X.C15E7;
import X.C15GE;
import X.C15GI;
import X.C15GR;
import X.C20526815Dr;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.push.permission_dialog.PushPermissionGuideResponse;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class BasePermissionDynamicFragment extends DialogFragment implements C050C, SceneInterface {
    public HashMap<String, Object> dialogReportCommonData;
    public final Handler handler;
    public boolean hasReportShow;
    public boolean isPopupNotice;
    public RelativeLayout permissonDialogView;
    public IPushPermissionGuideData pushGuideParams;
    public C15GR pushPermissionDialogAttr;
    public IPushPermissionRequestCallback requestCallback;
    public String selectedImageUrl = "";
    public String unselectedImageUrl = "";
    public final Map<String, Integer> updateSettingsMap = new LinkedHashMap();
    public final String TAG = "PushPermissionDynamicFragment";

    public abstract String getNotifyType();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/push/permission_dialog/dynamic/BasePermissionDynamicFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BasePermissionDynamicFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction transaction, String str) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        return 0;
    }

    public final HashMap<String, Object> getDialogReportCommonData() {
        return this.dialogReportCommonData;
    }

    public final RelativeLayout getPermissonDialogView() {
        return this.permissonDialogView;
    }

    public final C15GR getPushPermissionDialogAttr() {
        return this.pushPermissionDialogAttr;
    }

    public final String getSelectedImageUrl() {
        return this.selectedImageUrl;
    }

    public final String getUnselectedImageUrl() {
        return this.unselectedImageUrl;
    }

    public final Map<String, Integer> getUpdateSettingsMap() {
        return this.updateSettingsMap;
    }

    public final boolean isPopupNotice() {
        return this.isPopupNotice;
    }

    public void reportDialogCancel() {
        reportDialogEvent("cancel");
    }

    public void reportDialogShow() {
        reportDialogEvent("show");
    }

    public void reportPermissionOpen() {
        reportDialogEvent("open");
    }

    public final IPushPermissionGuideData getPushGuideParams() {
        IPushPermissionGuideData iPushPermissionGuideData = this.pushGuideParams;
        if (iPushPermissionGuideData != null) {
            return iPushPermissionGuideData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pushGuideParams");
        return null;
    }

    @Override // X.C050C
    public void onBackPressed() {
        if (this.isPopupNotice) {
            requireActivity().onBackPressed();
            this.isPopupNotice = false;
        }
    }

    public void reportPositiveBtnClick() {
        reportDialogEvent("click");
        C15GE.LIZJ(getPushGuideParams());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C0I1O.LIZIZ(getPushGuideParams().getEnterFrom());
        if (!this.hasReportShow) {
            reportDialogShow();
            this.hasReportShow = true;
        }
    }

    public void reportDialogClose() {
        if (TextUtils.isEmpty(getPushGuideParams().LJIIIIZZ())) {
            showToast(R.string.__res_0x7f117268);
        }
        reportDialogEvent("close");
    }

    public final void tryOpenNotificationPermission() {
        C15GI.LJIIL(getPushGuideParams(), "dynamic_style", getNotifyType(), this.dialogReportCommonData, new IPushPermissionRequestCallback() { // from class: X.15Gg
            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
            public final void onPermissionDenied() {
                this.LIZ.showToast(R.string.__res_0x7f117268);
                this.LIZ.dismissAllowingStateLoss();
            }

            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
            public final void onPermissionGranted() {
                this.LIZ.showToast(R.string.__res_0x7f11726a);
                this.LIZ.dismissAllowingStateLoss();
            }
        });
    }

    public BasePermissionDynamicFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BasePermissionDynamicFragment_<init>_handler");
        this.handler = transmitHandler;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int i;
        IMiddlewareLiveService iMiddlewareLiveService;
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.handler, null);
        boolean zLIZJ = C0HDD.LIZJ(getContext());
        if (zLIZJ) {
            IPushPermissionRequestCallback iPushPermissionRequestCallback = this.requestCallback;
            if (iPushPermissionRequestCallback != null) {
                iPushPermissionRequestCallback.onPermissionGranted();
            }
            i = 2;
        } else {
            IPushPermissionRequestCallback iPushPermissionRequestCallback2 = this.requestCallback;
            if (iPushPermissionRequestCallback2 != null) {
                iPushPermissionRequestCallback2.onPermissionDenied();
            }
            i = 3;
        }
        EventBusWrapper.post(new C20526815Dr(getPushGuideParams().LJJJIL(), i));
        if (CollectionsKt__CollectionsKt.arrayListOf("live_appointment", "live_start_notice").contains(getPushGuideParams().LJJJIL()) && (iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class)) != null) {
            iMiddlewareLiveService.postDialogSuccess(zLIZJ);
        }
    }

    public final void setDialogReportCommonData(HashMap<String, Object> map) {
        this.dialogReportCommonData = map;
    }

    public final void setPermissonDialogView(RelativeLayout relativeLayout) {
        this.permissonDialogView = relativeLayout;
    }

    public final void setPopViewNotice(boolean z) {
        this.isPopupNotice = z;
    }

    public final void setPopupNotice(boolean z) {
        this.isPopupNotice = z;
    }

    public final void setPushPermissionDialogAttr(C15GR c15gr) {
        this.pushPermissionDialogAttr = c15gr;
    }

    public final void setPushGuideParams(IPushPermissionGuideData iPushPermissionGuideData) {
        Intrinsics.checkNotNullParameter(iPushPermissionGuideData, "<set-?>");
        this.pushGuideParams = iPushPermissionGuideData;
    }

    public final void setSelectedImageUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectedImageUrl = str;
    }

    public final void setUnselectedImageUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unselectedImageUrl = str;
    }

    public final void addReportVersionParam(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        HashMap<String, Object> map = this.dialogReportCommonData;
        if (map != null) {
            map.put("dynamic_style_version", version);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        reportDialogCancel();
    }

    public final void showToast(int i) {
        if (!getPushGuideParams().LJJIZ()) {
            return;
        }
        C15GI.LJIIJ(i);
    }

    public final void autoDismiss(long j) {
        final ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 613);
        this.handler.postDelayed(new Runnable(aLambdaS873S0100000_42) { // from class: X.15Fu
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS873S0100000_42, "function");
                this.a = aLambdaS873S0100000_42;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        }, j);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        CustomDialog customDialog = new CustomDialog(this, contextRequireContext, getTheme());
        customDialog.setCancelable(true);
        customDialog.setCanceledOnTouchOutside(true);
        return customDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        C15E7 c15e7LIZIZ;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C15GR c15gr = this.pushPermissionDialogAttr;
        if (c15gr != null && (c15e7LIZIZ = c15gr.LIZIZ()) != null) {
            c15e7LIZIZ.LIZ(this);
        }
    }

    public final void reportDialogEvent(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C15GE.LIZ(getPushGuideParams().getEnterFrom(), "dynamic_style", eventType, getNotifyType(), this.dialogReportCommonData);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.pushGuideParams == null) {
            setPushGuideParams(new PushPermissionGuideResponse());
            this.hasReportShow = true;
            dismissAllowingStateLoss();
        } else {
            this.dialogReportCommonData = C15GI.LIZJ(getPushGuideParams(), this.pushPermissionDialogAttr);
            addReportVersionParam("V1.1");
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (!C15GI.LIZ(manager, getPushGuideParams())) {
            return;
        }
        super.show(manager, str);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (!C15GI.LIZ(manager, getPushGuideParams())) {
            return;
        }
        super.showNow(manager, str);
    }

    public boolean onTouchOutSide(MotionEvent event, boolean z) {
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        MotionEvent motionEventObtain = MotionEvent.obtain(event.getDownTime(), event.getEventTime(), event.getAction(), event.getRawX(), event.getRawY(), event.getPressure(), event.getSize(), event.getMetaState(), event.getXPrecision(), event.getYPrecision(), event.getDeviceId(), event.getEdgeFlags());
        requireActivity().dispatchTouchEvent(motionEventObtain);
        if (motionEventObtain.getAction() == 0 && z && (view = getView()) != null) {
            view.setVisibility(8);
        }
        if (motionEventObtain.getAction() == 1) {
            reportDialogCancel();
            dismissAllowingStateLoss();
        }
        return true;
    }

    public final void setDialogParams(IPushPermissionGuideData pushGuideParams, C15GR c15gr, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        Intrinsics.checkNotNullParameter(pushGuideParams, "pushGuideParams");
        setPushGuideParams(pushGuideParams);
        this.pushPermissionDialogAttr = c15gr;
        this.requestCallback = iPushPermissionRequestCallback;
    }

    public static /* synthetic */ void setDialogParams$default(BasePermissionDynamicFragment basePermissionDynamicFragment, IPushPermissionGuideData iPushPermissionGuideData, C15GR c15gr, IPushPermissionRequestCallback iPushPermissionRequestCallback, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                iPushPermissionRequestCallback = null;
            }
            basePermissionDynamicFragment.setDialogParams(iPushPermissionGuideData, c15gr, iPushPermissionRequestCallback);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDialogParams");
    }
}
