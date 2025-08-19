package com.ss.android.ugc.aweme.localize.debug.history;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugTableFragment;
import com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LocalizeLogDatabaseInfoDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public final TableDataLoadVM vm;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/localize/debug/history/LocalizeLogDatabaseInfoDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LocalizeLogDatabaseInfoDialogFragment";
    }

    public final TableDataLoadVM getVm() {
        return this.vm;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        AppCompatDialog appCompatDialog;
        View viewFindViewById;
        super.onStart();
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (childFragmentManager.findFragmentById(R.id.p0y) == null) {
            String table = this.vm.LIZIZ;
            Intrinsics.checkNotNullParameter(table, "table");
            Bundle bundle = new Bundle();
            bundle.putString("table", table);
            bundle.putBoolean("hideSearch", true);
            LocalizeDebugTableFragment localizeDebugTableFragment = new LocalizeDebugTableFragment();
            localizeDebugTableFragment.setArguments(bundle);
            TableDataLoadVM tableDataLoadVM = this.vm;
            Intrinsics.checkNotNullParameter(tableDataLoadVM, "<set-?>");
            localizeDebugTableFragment.d = tableDataLoadVM;
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.add(R.id.p0y, localizeDebugTableFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
            BottomSheetBehavior.from(viewFindViewById).setPeekHeight((int) (requireActivity().getResources().getDisplayMetrics().heightPixels * 0.8d));
        }
    }

    public LocalizeLogDatabaseInfoDialogFragment(TableDataLoadVM vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.vm = vm;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d22bd, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
