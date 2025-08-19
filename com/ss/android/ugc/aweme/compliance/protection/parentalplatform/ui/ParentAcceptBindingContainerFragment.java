package com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ui;

import X.C1170204bB;
import X.C1238004m7;
import X.InterfaceC1237904m6;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ParentAcceptBindingContainerFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1238004m7 Companion = new Object() { // from class: X.04m7
    };
    public final InterfaceC1237904m6 checkPasswordListener;
    public final ParentAcceptBindingFragment childFragment;
    public final long objectId;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/parentalplatform/ui/ParentAcceptBindingContainerFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ParentAcceptBindingContainerFragment";
    }

    public final InterfaceC1237904m6 getCheckPasswordListener() {
        return this.checkPasswordListener;
    }

    public final ParentAcceptBindingFragment getChildFragment() {
        return this.childFragment;
    }

    public final long getObjectId() {
        return this.objectId;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        AppCompatDialog appCompatDialog;
        AppCompatDelegate delegate;
        View viewFindViewById;
        final BottomSheetBehavior bottomSheetBehaviorFrom;
        super.onStart();
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (delegate = appCompatDialog.getDelegate()) != null && (viewFindViewById = delegate.findViewById(R.id.ehu)) != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) != null) {
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04m8
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i == 1) {
                        bottomSheetBehaviorFrom.setState(4);
                    }
                }
            });
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new BottomSheetDialog(requireContext(), R.style.__res_0x7f1209d1);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dismissFor(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "reason"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r1 = r3.hashCode()
            r0 = -1593731409(0xffffffffa10196af, float:-4.390633E-19)
            if (r1 == r0) goto L32
            r0 = 435962763(0x19fc438b, float:2.608347E-23)
            if (r1 == r0) goto L29
            r0 = 1001776701(0x3bb5e63d, float:0.005551128)
            if (r1 != r0) goto L25
            java.lang.String r0 = "verify_success"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L25
            X.04m6 r0 = r2.checkPasswordListener
            r0.LIZ()
        L25:
            r2.dismiss()
            return
        L29:
            java.lang.String r0 = "close_password_check"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L3a
            goto L25
        L32:
            java.lang.String r0 = "password_check_failure"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L25
        L3a:
            X.04m6 r0 = r2.checkPasswordListener
            r0.LIZIZ(r3)
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ui.ParentAcceptBindingContainerFragment.dismissFor(java.lang.String):void");
    }

    public ParentAcceptBindingContainerFragment(InterfaceC1237904m6 checkPasswordListener, long j) {
        Intrinsics.checkNotNullParameter(checkPasswordListener, "checkPasswordListener");
        this.checkPasswordListener = checkPasswordListener;
        this.objectId = j;
        this.childFragment = new ParentAcceptBindingFragment(j);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dwy);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1742));
        }
        this.childFragment.h.observe(this, new C1170204bB(new ALambdaS886S0100000_2(this, 192)));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.qq, this.childFragment);
        fragmentTransactionBeginTransaction.commit();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a60, viewGroup, false);
    }
}
