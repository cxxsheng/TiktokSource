package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C039G;
import X.C0O4K;
import X.C1100704Cc;
import X.C1BN0;
import X.C2248671Ct4;
import X.C2248681Ct5;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.HpFeedSlideErrorTriggerConfig;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFErrorHandlerTriggerComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;

/* loaded from: classes44.dex */
public final class MFErrorHandlerTriggerComponent extends ViewBaseComponent<ViewModel> {
    public static final /* synthetic */ Collection j;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(199));
    public int e;
    public final int f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;

    static {
        ArrayList arrayList = new ArrayList(3);
        j = arrayList;
        arrayList.add(new C0O4K(201, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(202, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(203, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), j);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFErrorHandlerTriggerComponent";
    }

    public MFErrorHandlerTriggerComponent() {
        Lazy lazy = HpFeedSlideErrorTriggerConfig.LIZ;
        this.f = ((Number) HpFeedSlideErrorTriggerConfig.LIZ.getValue()).intValue();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(198));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 283));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 165));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 201) {
            ThreadUtils.LIZJ(5000L, new Runnable() { // from class: X.1Ct2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LifecycleOwner viewLifecycleOwner;
                    if (this.a.getActivity() != null && !this.a.getActivity().isFinishing() && !this.a.getActivity().isDestroyed()) {
                        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
                        if (mPFTabChangeAbility != null) {
                            mPFTabChangeAbility.yV((C2248681Ct5) this.a.d.getValue(), "homepage_home");
                        }
                        C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
                        if (mPFTabChangeAbility2 != null) {
                            mPFTabChangeAbility2.yV((C2248671Ct4) this.a.g.getValue(), "root");
                        }
                        C2002107m4.Yk1(this.a.getActivity(), this.a.getActivity(), (InterfaceC2137908Ja) this.a.i.getValue());
                        Fragment fragment = this.a.getFragment();
                        if (fragment != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null) {
                            MFErrorHandlerTriggerComponent mFErrorHandlerTriggerComponent = this.a;
                            C565630M0g c565630M0g = AbstractC21647719h2.w;
                            FragmentActivity activity = mFErrorHandlerTriggerComponent.getActivity();
                            c565630M0g.getClass();
                            C565630M0g.LIZ(activity).ul1(viewLifecycleOwner, (Observer) mFErrorHandlerTriggerComponent.h.getValue());
                        }
                    }
                }
            });
            return;
        }
        if (i == 202) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1FM8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<C1FME> list = C1FM2.LIZ;
                    C1FM2.LIZ(C1FMA.LIZ);
                }
            });
            return;
        }
        if (i == 203) {
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.zM0((C2248681Ct5) this.d.getValue(), "homepage_home");
            }
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.zM0((C2248671Ct4) this.g.getValue(), "root");
            }
        }
    }
}
