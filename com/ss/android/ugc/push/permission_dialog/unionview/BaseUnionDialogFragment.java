package com.ss.android.ugc.push.permission_dialog.unionview;

import X.C0HDD;
import X.C1273204rn;
import X.C15E7;
import X.C15GE;
import X.C15GI;
import X.C15GR;
import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.awemepushapi.settings.FoldPhoneOptExperiment;
import com.ss.android.ugc.push.permission_dialog.PushPermissionGuideResponse;
import java.util.HashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class BaseUnionDialogFragment extends BottomSheetDialogFragment implements InterfaceC2256481DDn, SceneInterface {
    public final String TAG = "BaseUnionDialogFragment";
    public HashMap<String, Object> dialogReportCommonData;
    public boolean handleDownGrade;
    public IPushPermissionGuideData pushGuideParams;
    public C15GR pushPermissionDialogAttr;
    public IPushPermissionRequestCallback requestCallback;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public abstract String getNotifyType();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/push/permission_dialog/unionview/BaseUnionDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseUnionDialogFragment";
    }

    public void onNegativeClick() {
    }

    public void onPositiveClick() {
    }

    @Override // androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction transaction, String str) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        return 0;
    }

    public final HashMap<String, Object> getDialogReportCommonData() {
        return this.dialogReportCommonData;
    }

    public final boolean getHandleDownGrade() {
        return this.handleDownGrade;
    }

    public final C15GR getPushPermissionDialogAttr() {
        return this.pushPermissionDialogAttr;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    public void handlePermissionGranted() {
        showToast(R.string.__res_0x7f11726a);
    }

    public void reportDialogClick() {
        reportDialogEvent("click");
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

    public void reportDialogCancel() {
        showToast(R.string.__res_0x7f117268);
        reportDialogEvent("cancel");
    }

    public void reportPositiveBtnClick() {
        reportDialogClick();
        C15GE.LIZJ(getPushGuideParams());
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        try {
            super.dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.unionview.BaseUnionDialogFragment", "disall1sta1los", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, this.TAG, "fragmentManager is null");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        IMiddlewareLiveService iMiddlewareLiveService;
        super.onDestroy();
        if (this.handleDownGrade) {
            return;
        }
        boolean zLIZJ = C0HDD.LIZJ(getContext());
        if (CollectionsKt__CollectionsKt.arrayListOf("live_appointment", "live_start_notice").contains(getPushGuideParams().LJJJIL()) && (iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class)) != null) {
            iMiddlewareLiveService.postDialogSuccess(zLIZJ);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Dialog dialog;
        View viewFindViewById;
        super.onStart();
        if (FoldPhoneOptExperiment.LIZ() && (dialog = getDialog()) != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            BottomSheetBehavior.from(viewFindViewById).setState(3);
        }
    }

    public final void tryOpenNotificationPermission() {
        String str;
        IPushPermissionGuideData pushGuideParams = getPushGuideParams();
        if (getPushGuideParams().LJJJLL()) {
            str = "google_dialog";
        } else {
            str = "modal_view";
        }
        C15GI.LJIIL(pushGuideParams, str, getNotifyType(), this.dialogReportCommonData, new IPushPermissionRequestCallback() { // from class: X.15Gf
            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
            public final void onPermissionDenied() {
                this.LIZ.showToast(R.string.__res_0x7f117268);
                this.LIZ.dismissAllowingStateLoss();
            }

            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
            public final void onPermissionGranted() {
                this.LIZ.handlePermissionGranted();
                this.LIZ.dismissAllowingStateLoss();
            }
        });
    }

    public final void setDialogReportCommonData(HashMap<String, Object> map) {
        this.dialogReportCommonData = map;
    }

    public final void setHandleDownGrade(boolean z) {
        this.handleDownGrade = z;
    }

    public final void setPushPermissionDialogAttr(C15GR c15gr) {
        this.pushPermissionDialogAttr = c15gr;
    }

    public final void setPushGuideParams(IPushPermissionGuideData iPushPermissionGuideData) {
        Intrinsics.checkNotNullParameter(iPushPermissionGuideData, "<set-?>");
        this.pushGuideParams = iPushPermissionGuideData;
    }

    public final void setRequestCallback(IPushPermissionRequestCallback requestCallback) {
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        this.requestCallback = requestCallback;
    }

    public void reportDialogClose(boolean z) {
        showToast(R.string.__res_0x7f117268);
        reportDialogEvent("close");
    }

    public final void showToast(int i) {
        if (!getPushGuideParams().LJJIZ()) {
            return;
        }
        C15GI.LJIIJ(i);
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.pushGuideParams == null) {
            setPushGuideParams(new PushPermissionGuideResponse());
            dismissAllowingStateLoss();
        } else {
            this.dialogReportCommonData = C15GI.LIZJ(getPushGuideParams(), this.pushPermissionDialogAttr);
            setStyle(1, R.style.__res_0x7f120659);
        }
    }

    public final void reportDialogEvent(String eventType) {
        String str;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String enterFrom = getPushGuideParams().getEnterFrom();
        if (getPushGuideParams().LJJJLL()) {
            str = "google_dialog";
        } else {
            str = "modal_view";
        }
        C15GE.LIZ(enterFrom, str, eventType, getNotifyType(), this.dialogReportCommonData);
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

    public final void setDialogParams(IPushPermissionGuideData pushGuideParams, C15GR c15gr, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        Intrinsics.checkNotNullParameter(pushGuideParams, "pushGuideParams");
        setPushGuideParams(pushGuideParams);
        this.pushPermissionDialogAttr = c15gr;
        this.requestCallback = iPushPermissionRequestCallback;
    }

    public static /* synthetic */ void reportDialogClose$default(BaseUnionDialogFragment baseUnionDialogFragment, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            baseUnionDialogFragment.reportDialogClose(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportDialogClose");
    }

    public static /* synthetic */ void setDialogParams$default(BaseUnionDialogFragment baseUnionDialogFragment, IPushPermissionGuideData iPushPermissionGuideData, C15GR c15gr, IPushPermissionRequestCallback iPushPermissionRequestCallback, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                iPushPermissionRequestCallback = null;
            }
            baseUnionDialogFragment.setDialogParams(iPushPermissionGuideData, c15gr, iPushPermissionRequestCallback);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDialogParams");
    }
}
