package com.bytedance.ies.ugc.aweme.dito.core;

import X.C1334430kik;
import X.DialogInterfaceOnCancelListenerC1334350kic;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DitoCommonDialogFragment extends DialogInterfaceOnCancelListenerC1334350kic {
    public static final C1334430kik Companion = new Object() { // from class: X.0kik
    };
    public Fragment mChildFragment;

    @Override // X.DialogInterfaceOnCancelListenerC1334350kic, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/dito/core/DitoCommonDialogFragment";
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334350kic, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DitoCommonDialogFragment";
    }

    public final void setChildFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.mChildFragment = fragment;
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334350kic, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Fragment fragment;
        super.onActivityCreated(bundle);
        if (getChildFragmentManager().findFragmentByTag("child_fragment_tag") == null && (fragment = this.mChildFragment) != null && !fragment.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.tzy, fragment, "child_fragment_tag");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d28e1, viewGroup, false);
    }
}
