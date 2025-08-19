package com.ss.android.ugc.aweme.teen.base.quick.ext;

import X.C0XUE;
import X.C2377609Df;
import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenQuickExtKt {
    public static final LifecycleOwner LIZLLL(QPresenter qPresenter) {
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        Fragment fragment = QPresenterKt.getFragment(qPresenter);
        if (fragment == null) {
            return UiExtKt.LJIIJ(QPresenterKt.getContext(qPresenter));
        }
        return fragment;
    }

    public static final TeenAmeBaseFragment LJ(QPresenter qPresenter) {
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        Fragment fragment = QPresenterKt.getFragment(qPresenter);
        if (fragment instanceof TeenAmeBaseFragment) {
            return (TeenAmeBaseFragment) fragment;
        }
        return null;
    }

    public static final Fragment LIZJ(View view) {
        Object obj;
        Intrinsics.checkNotNullParameter(view, "<this>");
        AFLambdaS356S0000000_4 pre = AFLambdaS356S0000000_4.get$arr$(593);
        Intrinsics.checkNotNullParameter(pre, "pre");
        while (true) {
            obj = null;
            if (view == null) {
                break;
            }
            Object objInvoke = pre.invoke(view);
            if (objInvoke != null) {
                obj = objInvoke;
                break;
            }
            Object parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        return (Fragment) obj;
    }

    public static final int LJFF(C2377609Df c2377609Df) {
        Activity activity;
        Resources resources;
        Configuration configuration;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(c2377609Df, "<this>");
        Fragment fragment = QPresenterKt.getFragment(c2377609Df);
        if (((fragment != null && (resources = fragment.getResources()) != null) || ((activity = UiExtKt.getActivity(QPresenterKt.getContext(c2377609Df))) != null && (resources = activity.getResources()) != null)) && (configuration = resources.getConfiguration()) != null && (numValueOf = Integer.valueOf(configuration.orientation)) != null && numValueOf.intValue() == 2) {
            return 1;
        }
        return 0;
    }

    public static final <T extends ViewModel> Lazy<T> LIZ(QPresenter qPresenter, Class<T> viewModelClass) {
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        return C0XUE.LIZJ(viewModelClass, new ALambdaS835S0100000_4(qPresenter, 663));
    }

    public static final <T extends ViewModel> Lazy<T> LIZIZ(QPresenter qPresenter, Class<T> viewModelClass) {
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        return C0XUE.LIZJ(viewModelClass, new ALambdaS835S0100000_4(qPresenter, 664));
    }
}
