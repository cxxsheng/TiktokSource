package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.AbstractC1654190t2U;
import X.C03EB;
import X.C2397141Ilx;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.ALambdaS906S0100000_22;

/* loaded from: classes12.dex */
public final class FollowTabSkyLightPhotosTouchPresenter extends AbstractC1654190t2U {
    @Override // X.AbstractC1654190t2U
    public final boolean T() {
        FragmentActivity fragmentActivity;
        Context context = getQContext().context();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            return C2397141Ilx.LIZIZ.LJIJJ(fragmentActivity);
        }
        return false;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        FragmentActivity fragmentActivity;
        if (fragment == null) {
            return;
        }
        Context context = getQContext().context();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C2397141Ilx.LIZIZ.LJJIJ(fragmentActivity).observe(fragment, new C03EB(new ALambdaS906S0100000_22(this, 364)));
        }
    }
}
