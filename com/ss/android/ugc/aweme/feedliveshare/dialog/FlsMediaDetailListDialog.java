package com.ss.android.ugc.aweme.feedliveshare.dialog;

import X.C10KT;
import X.C19265210Il;
import X.C19265410In;
import X.C19273510Lq;
import X.InterfaceC1256904pA;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FlsMediaDetailListDialog extends BaseFlsDialogFragment {
    public static final C19265410In Companion = new Object() { // from class: X.10In
    };
    public boolean isViewValid;
    public final C10KT listener;
    public C19265210Il mediaDetailFragment;
    public final MixStruct mixStruct;
    public final C19273510Lq reportParam;

    public FlsMediaDetailListDialog() {
        this(null, null, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.isViewValid = false;
    }

    private final void initFragment() {
        C10KT c10kt;
        MixStruct mixStruct = this.mixStruct;
        if (mixStruct == null || (c10kt = this.listener) == null) {
            return;
        }
        C19265210Il c19265210Il = new C19265210Il(false, mixStruct, this.reportParam, c10kt, new InterfaceC1256904pA() { // from class: X.10Im
            @Override // X.InterfaceC1256904pA
            public final void onClickBack() {
                this.LIZ.dismissAllowingStateLoss();
            }

            @Override // X.InterfaceC1256904pA
            public final void onClickClose() {
                this.LIZ.dismissAllowingStateLoss();
            }
        });
        this.mediaDetailFragment = c19265210Il;
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.hkp, c19265210Il, "fls_media_detail_fragment");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.isViewValid = true;
        initFragment();
    }

    public FlsMediaDetailListDialog(MixStruct mixStruct, C19273510Lq c19273510Lq, C10KT c10kt) {
        this.mixStruct = mixStruct;
        this.reportParam = c19273510Lq;
        this.listener = c10kt;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.isViewValid = false;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d11b2, viewGroup, false);
    }
}
