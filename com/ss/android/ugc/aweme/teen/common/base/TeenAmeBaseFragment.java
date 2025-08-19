package com.ss.android.ugc.aweme.teen.common.base;

import X.InterfaceC1305120jxT;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class TeenAmeBaseFragment extends AmeBaseFragment implements InterfaceC1305120jxT, View.OnAttachStateChangeListener {
    public boolean c;
    public boolean d;
    public TeenAmeBaseFragment e;
    public List<InterfaceC1305120jxT> f;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/common/base/TeenAmeBaseFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenAmeBaseFragment";
    }

    public void initActions() {
    }

    public void initArguments(Bundle bundle) {
    }

    public void initViews(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.c = false;
        wV(false, false);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.c = true;
        wV(true, false);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        try {
            ImmersionBar.with(this).destroy();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.com.ba.tee74", "odesv", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        List<InterfaceC1305120jxT> list;
        TeenAmeBaseFragment teenAmeBaseFragment = this.e;
        if (teenAmeBaseFragment != null && (list = teenAmeBaseFragment.f) != null) {
            ((ArrayList) list).remove(this);
        }
        super.onDetach();
        wV(false, false);
        this.e = null;
    }

    public void S2(boolean z) {
        wV(z, false);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        wV(z, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        wV(!z, true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        wV(true, false);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.removeOnAttachStateChangeListener(this);
        wV(false, false);
    }

    public final void vV(final Function1<? super Boolean, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        uV(new InterfaceC1305120jxT() { // from class: X.0jwR
            @Override // X.InterfaceC1305120jxT
            public final void S2(boolean z) {
                block.invoke(Boolean.valueOf(z));
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null && (parentFragment instanceof TeenAmeBaseFragment)) {
            TeenAmeBaseFragment teenAmeBaseFragment = (TeenAmeBaseFragment) parentFragment;
            this.e = teenAmeBaseFragment;
            teenAmeBaseFragment.uV(this);
        }
        wV(true, false);
    }

    public final void uV(InterfaceC1305120jxT interfaceC1305120jxT) {
        List<InterfaceC1305120jxT> list;
        if (this.f == null) {
            this.f = new ArrayList();
        }
        if (interfaceC1305120jxT != null && (list = this.f) != null) {
            list.add(interfaceC1305120jxT);
        }
    }

    public void xV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS544S0200000_19(this, view, 86), AFLambdaS326S0000000_28.get$arr$(541));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        xV(view);
        view.addOnAttachStateChangeListener(this);
        initArguments(getArguments());
        initViews(view);
        initActions();
    }

    private final void wV(boolean z, boolean z2) {
        boolean z3;
        if (z == this.d) {
            return;
        }
        TeenAmeBaseFragment teenAmeBaseFragment = this.e;
        boolean z4 = false;
        if (teenAmeBaseFragment == null) {
            z3 = this.c;
        } else {
            z3 = teenAmeBaseFragment.d;
        }
        if (!z2) {
            z = isVisible();
        }
        boolean userVisibleHint = getUserVisibleHint();
        if (z3 && z && userVisibleHint) {
            z4 = true;
        }
        if (z4 != this.d) {
            this.d = z4;
            List<InterfaceC1305120jxT> list = this.f;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1305120jxT) it.next()).S2(z4);
                }
            }
        }
    }
}
