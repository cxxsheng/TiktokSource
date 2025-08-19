package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module;

import X.C0ZHJ;
import X.C0ZHL;
import X.C1183050gma;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* loaded from: classes15.dex */
public abstract class BaseModule implements IModule, C0ZHJ {
    public C0ZHL a;
    public C1183050gma b;
    public boolean c = true;

    @Override // X.C0ZHJ
    public void LJ(boolean z) {
    }

    public void onCreate(Bundle bundle) {
    }

    public void onDestroy() {
    }

    public void onDestroyView() {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void onDetach() {
        this.c = false;
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public void setUserVisibleHint(boolean z) {
    }

    public final C0ZHL B0() {
        return this.a;
    }

    public final boolean C0() {
        return this.c;
    }

    public final C1183050gma D0() {
        return this.b;
    }

    public final boolean E0() {
        new MutablePropertyReference0Impl(this) { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule$isModuleContextInitialized$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((BaseModule) this.receiver).B0();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((BaseModule) this.receiver).F0((C0ZHL) obj);
            }
        };
        return true;
    }

    public final void F0(C0ZHL c0zhl) {
        this.a = c0zhl;
    }

    public final void G0(boolean z) {
        this.c = z;
    }

    public final void H0(C1183050gma c1183050gma) {
        this.b = c1183050gma;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        this.a = moduleContext;
        this.b = new C1183050gma(moduleContext.LIZIZ.hashCode());
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
