package com.ss.android.ugc.aweme.closefriends.moment3.feed;

import X.C1402880mV9;
import X.C1403150mVa;
import X.C1404570mXs;
import X.C1404610mXw;
import X.InterfaceC1400660mRZ;
import X.InterfaceC1403230mVi;
import X.InterfaceC1403360mVv;
import X.InterfaceC1403840mWh;
import X.InterfaceC1403950mWs;
import X.InterfaceC1404590mXu;
import X.InterfaceC1404620mXx;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentFeedContext implements InterfaceC1404590mXu {
    public final InterfaceC1403230mVi a;
    public final InterfaceC1659530tB6 b;
    public final C1404570mXs c;
    public final C1404610mXw d;
    public final C1403150mVa e;
    public final Lazy f;
    public final InterfaceC1403840mWh g;
    public final IMomentPageFloorViewModel h;
    public final InterfaceC1403950mWs i;
    public final InterfaceC1403360mVv j;
    public final MomentFeedPageParam k;

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1403840mWh LIZ() {
        return this.g;
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1403360mVv LIZLLL() {
        return this.j;
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1400660mRZ LJIIIIZZ() {
        return this.e;
    }

    @Override // X.InterfaceC1404590mXu
    public final MomentFeedPageParam LJIIJ() {
        return this.k;
    }

    @Override // X.InterfaceC1404590mXu
    public final IMomentPageFloorViewModel LJIILIIL() {
        return this.h;
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1404620mXx LJIILJJIL() {
        return this.d;
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1659530tB6 LJJIFFI() {
        return this.b;
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1403360mVv LJJIJ() {
        return this.c;
    }

    @Override // X.InterfaceC1404590mXu
    public final C1402880mV9 LJJLI() {
        return (C1402880mV9) this.f.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0mXw] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0mXs] */
    public MomentFeedContext(InterfaceC1403230mVi pageContext, InterfaceC1659530tB6 iFeedContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(iFeedContext, "iFeedContext");
        this.a = pageContext;
        this.b = iFeedContext;
        ?? r1 = new InterfaceC1403360mVv() { // from class: X.0mXs
            @Override // X.InterfaceC1403360mVv
            public final Context requireContext() {
                return LLFII();
            }

            @Override // X.InterfaceC1403360mVv
            public final ViewModelProvider LJJIJIIJI() {
                return this.a.a.LIZLLL().LJJIJIIJI();
            }

            @Override // X.InterfaceC1403360mVv
            public final Fragment LJLLILLLL() throws Exception {
                Fragment fragmentLLF = LLF();
                if (fragmentLLF != null) {
                    return fragmentLLF;
                }
                throw new Exception("fragment invalid");
            }

            @Override // X.InterfaceC1403360mVv
            public final FragmentManager fragmentManager() {
                Fragment fragmentLLF = LLF();
                if (fragmentLLF != null) {
                    return fragmentLLF.getChildFragmentManager();
                }
                return null;
            }

            @Override // X.InterfaceC1403360mVv
            public final ViewModelProvider LJJJJLL() {
                Fragment fragmentP = this.a.b.getFragmentP();
                if (fragmentP == null || !fragmentP.isAdded() || fragmentP.isDetached()) {
                    return null;
                }
                return ViewModelProviders.of(fragmentP);
            }

            @Override // X.InterfaceC1403360mVv
            public final Fragment LLF() {
                Fragment fragmentP = this.a.b.getFragmentP();
                if (fragmentP == null || !fragmentP.isAdded() || fragmentP.isDetached()) {
                    return null;
                }
                return fragmentP;
            }

            @Override // X.InterfaceC1403360mVv
            public final AppCompatActivity LLFII() throws Exception {
                AppCompatActivity appCompatActivity;
                Activity activityP = this.a.b.getActivityP();
                if ((activityP instanceof AppCompatActivity) && (appCompatActivity = (AppCompatActivity) activityP) != null) {
                    return appCompatActivity;
                }
                throw new Exception("activity invalid");
            }

            @Override // X.InterfaceC1403360mVv
            public final AppCompatActivity activity() {
                Activity activityP = this.a.b.getActivityP();
                if (activityP instanceof AppCompatActivity) {
                    return (AppCompatActivity) activityP;
                }
                return null;
            }

            @Override // X.InterfaceC1403360mVv
            public final LifecycleOwner lifecycleOwner() {
                LifecycleOwner viewLifecycleOwner;
                Fragment fragmentLLF = LLF();
                if (fragmentLLF == null || (viewLifecycleOwner = fragmentLLF.getViewLifecycleOwner()) == null) {
                    return new Widget() { // from class: X.0a5s
                        @Override // com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        {
                            onDestroy();
                        }
                    };
                }
                return viewLifecycleOwner;
            }
        };
        this.c = r1;
        this.d = new InterfaceC1404620mXx(this) { // from class: X.0mXw
            public final C1404560mXr LIZ;
            public final C1404650mY0 LIZIZ;
            public final C1404500mXl LIZJ;

            @Override // X.InterfaceC1404620mXx
            public final C1404500mXl LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC1404620mXx
            public final C1404560mXr LIZJ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1404620mXx
            public final C1404650mY0 s0() {
                return this.LIZIZ;
            }

            {
                Intrinsics.checkNotNullParameter(this, "momentFeedContext");
                this.LIZ = new C1404560mXr();
                this.LIZIZ = new C1404650mY0(this);
                this.LIZJ = new C1404500mXl();
            }
        };
        this.e = new C1403150mVa(r1);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 167));
        this.g = pageContext.LIZ();
        this.h = pageContext.LJIILIIL();
        this.i = pageContext.LJZ();
        this.j = pageContext.LIZLLL();
        this.k = pageContext.LJIIJ();
    }
}
