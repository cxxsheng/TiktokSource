package com.ss.android.ugc.aweme.kiwi.presenter;

import X.C565130LzI;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class QPresenterKt {
    public static final LifecycleCoroutineScope LIZ(QPresenter qPresenter) {
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        return C565130LzI.LIZ(qPresenter.getQContext());
    }

    public static final FragmentActivity getActivity(QPresenter qPresenter) {
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        return qPresenter.getQContext().activity();
    }

    public static final Context getContext(QPresenter qPresenter) {
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        return qPresenter.getQContext().context();
    }

    public static final Fragment getFragment(QPresenter qPresenter) {
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        return qPresenter.getQContext().getFragment();
    }
}
