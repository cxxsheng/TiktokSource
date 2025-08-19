package com.ss.android.ugc.aweme.pay;

import X.C1484870odO;
import X.C1484880odP;
import X.C1484890odQ;
import X.InterfaceC1416290mqm;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.appointment.view.dux.DuxBottomSheetDialog;
import com.ss.android.ugc.aweme.appointment.view.dux.DuxExpandableSheet;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveBrowserExpandableSheet extends DuxExpandableSheet {
    public static final C1484870odO Companion = new Object() { // from class: X.0odO
    };
    public final C1484880odP builder;
    public InterfaceC1416290mqm mBrowserFragment;
    public Function0<Unit> destroyCallback = AFLambdaS328S0000000_30.get$arr$(474);
    public final C1484890odQ pageLoadListener = new Object() { // from class: X.0odQ
    };

    public final Function0<Unit> getDestroyCallback() {
        return this.destroyCallback;
    }

    private final Bundle provideBrowserArgs() {
        new Bundle();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Function0<Unit> function0 = this.destroyCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setDestroyCallback(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.destroyCallback = function0;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0odQ] */
    public LiveBrowserExpandableSheet(C1484880odP c1484880odP) {
    }

    @Override // com.ss.android.ugc.aweme.appointment.view.dux.DuxExpandableSheet, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        DuxBottomSheetDialog duxBottomSheetDialog = new DuxBottomSheetDialog(requireContext(), R.style.__res_0x7f120937);
        duxBottomSheetDialog.setDismissWithAnimation(false);
        duxBottomSheetDialog.getBehavior().setSkipCollapsed(true);
        duxBottomSheetDialog.getBehavior().setFitToContents(true);
        duxBottomSheetDialog.setIs69Expandable(true);
        return duxBottomSheetDialog;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        super.show(manager, str);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        InterfaceC1416290mqm interfaceC1416290mqmCreateLiveBrowserFragment;
        HybridFragment fragment;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d21f9, viewGroup, false);
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null) {
            interfaceC1416290mqmCreateLiveBrowserFragment = liveService.createLiveBrowserFragment(provideBrowserArgs());
        } else {
            interfaceC1416290mqmCreateLiveBrowserFragment = null;
        }
        this.mBrowserFragment = interfaceC1416290mqmCreateLiveBrowserFragment;
        if (interfaceC1416290mqmCreateLiveBrowserFragment != null) {
            interfaceC1416290mqmCreateLiveBrowserFragment.LIZIZ();
        }
        InterfaceC1416290mqm interfaceC1416290mqm = this.mBrowserFragment;
        if (interfaceC1416290mqm != null) {
            interfaceC1416290mqm.LIZ();
        }
        InterfaceC1416290mqm interfaceC1416290mqm2 = this.mBrowserFragment;
        if (interfaceC1416290mqm2 != null && (fragment = interfaceC1416290mqm2.getFragment()) != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.hkp, fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
