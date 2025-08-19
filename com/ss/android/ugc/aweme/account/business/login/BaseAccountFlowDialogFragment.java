package com.ss.android.ugc.aweme.account.business.login;

import X.C0VD8;
import X.C0VDD;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class BaseAccountFlowDialogFragment<T extends BaseAccountFlowDialog<?>> extends BaseAccountFlowFragment {
    public T L;
    public View M;
    public C0VD8 N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f8390O = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19((BaseAccountFlowDialogFragment) this, NitaOptAB.OPEN_ALL));

    public abstract T YV(FragmentManager fragmentManager, Bundle bundle);

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getPanelType() {
        return "window";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/login/BaseAccountFlowDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseAccountFlowDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        T t2 = this.L;
        if (t2 != null) {
            return t2.onBackPressed();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        C0VD8 c0vd8;
        super.onPause();
        T t2 = this.L;
        if (t2 != null && t2.keyboardWatch() && (c0vd8 = this.N) != null) {
            c0vd8.h = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        C0VD8 c0vd8;
        super.onResume();
        T t2 = this.L;
        if (t2 != null && t2.keyboardWatch() && (c0vd8 = this.N) != null) {
            c0vd8.h = (C0VDD) this.f8390O.getValue();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        T t2 = this.L;
        if (t2 != null) {
            return t2.onInterceptError(extra);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        T t2 = this.L;
        if (t2 != null) {
            t2.showErrorToast(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.L == null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            this.L = (T) YV(childFragmentManager, arguments);
        }
        T t2 = this.L;
        if (t2 != null && t2.keyboardWatch()) {
            this.N = new C0VD8(this, this.M);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.M == null) {
            super.onCreateView(inflater, viewGroup, bundle);
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            FrameLayout frameLayout = new FrameLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
            this.M = frameLayout;
        }
        View view = this.M;
        Intrinsics.checkNotNull(view);
        return view;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        T t2 = this.L;
        if (t2 != null) {
            return t2.onInterceptError(i, errorMsg, scene, step, extra);
        }
        return false;
    }
}
