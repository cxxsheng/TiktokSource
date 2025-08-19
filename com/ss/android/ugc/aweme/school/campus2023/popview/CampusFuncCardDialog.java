package com.ss.android.ugc.aweme.school.campus2023.popview;

import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.school.campus2023.utils.CampusGuideDialogHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CampusFuncCardDialog extends BottomSheetDialogFragment {
    public View closeBtn;
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public View confirmBtn;

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.compositeDisposable.clear();
        super.onDestroy();
    }

    public final void onDialogShow() {
        CampusGuideDialogHelper.LIZ.getClass();
        CampusGuideDialogHelper.LIZIZ();
        mobDialogShow();
    }

    private final void mobDialogShow() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", "show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("school_circle_homepage_function_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.campus2023.popview.CampusFuncCardDialog", "com.ss.android.ugc.aweme.school.campus2023.popview.CampusFuncCardDialog", "mobDialogShow", "()V", "0");
    }

    public final void mobDialogConfirmBtnClick() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("school_circle_homepage_function_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.campus2023.popview.CampusFuncCardDialog", "com.ss.android.ugc.aweme.school.campus2023.popview.CampusFuncCardDialog", "mobDialogConfirmBtnClick", "()V", "0");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View viewFindViewById;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            viewFindViewById.setContentDescription(getString(R.string.__res_0x7f11768c));
            viewFindViewById.setImportantForAccessibility(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3651));
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), R.style.__res_0x7f120d06);
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0lRj
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.confirmBtn;
        if (view2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view2, new ALambdaS913S0100000_29(this, 491));
        }
        View view3 = this.closeBtn;
        if (view3 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view3, new ALambdaS913S0100000_29(this, 492));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4583, viewGroup, false);
        this.confirmBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.be9);
        this.closeBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bex);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
