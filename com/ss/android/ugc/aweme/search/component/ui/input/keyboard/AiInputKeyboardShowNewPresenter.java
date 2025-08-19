package com.ss.android.ugc.aweme.search.component.ui.input.keyboard;

import X.C0K2O;
import X.C0ZCT;
import X.C1202650hIC;
import X.C1203170hJ2;
import X.C1203590hJi;
import X.C1203600hJj;
import X.C1203650hJo;
import X.C1203660hJp;
import X.C1204330hKu;
import X.C1204760hLb;
import X.C1204770hLc;
import X.InterfaceC1204310hKs;
import X.InterfaceC1204840hLj;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.AiInputKeyboardShowNewPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.item.MultiTypeInputPanel;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.BottomAnimatorOpt;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.KeyboardStatePopupWindow;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.SoftInputResizeFuncLayoutView;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiInputKeyboardShowNewPresenter extends BaseAiInputPresenter implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public View i;
    public SoftInputResizeFuncLayoutView j;
    public MultiTypeInputPanel k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public View f12083m;
    public SearchEditText n;
    public C1203650hJo o;
    public C1204770hLc q;
    public final C1203600hJj p = new InterfaceC1204310hKs() { // from class: X.0hJj
        @Override // X.InterfaceC1204310hKs
        public final void LIZ(int i, boolean z) {
            Iterator<InterfaceC1204310hKs> it = this.LIZ.s.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(i, z);
            }
        }

        @Override // X.InterfaceC1204310hKs
        public final void onPanelChange(int i, View view) {
            C1203590hJi c1203590hJi = this.LIZ.s;
            c1203590hJi.LIZ.setValue(Integer.valueOf(i));
            c1203590hJi.LIZIZ = i;
            Iterator it = ((ArrayList) this.LIZ.s.LIZJ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1204310hKs) it.next()).onPanelChange(i, view);
            }
        }
    };
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 857));
    public final C1203590hJi s = new C1203590hJi(this);

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QPresenterKt.getActivity(this).getLifecycle().removeObserver(this);
    }

    public final void b0() {
        if (this.k == null) {
            ViewGroup viewGroup = this.l;
            Intrinsics.checkNotNull(viewGroup);
            MultiTypeInputPanel multiTypeInputPanel = new MultiTypeInputPanel(viewGroup);
            this.k = multiTypeInputPanel;
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = this.j;
            if (softInputResizeFuncLayoutView != null) {
                softInputResizeFuncLayoutView.LIZIZ(multiTypeInputPanel.LIZ);
            }
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView2 = this.j;
            if (softInputResizeFuncLayoutView2 != null) {
                softInputResizeFuncLayoutView2.LIZ(2, this.k);
            }
        }
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView3 = this.j;
        if (softInputResizeFuncLayoutView3 != null) {
            softInputResizeFuncLayoutView3.LJ(2, "showMultiPanel", false);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C1204770hLc c1204770hLc = this.q;
        if (c1204770hLc != null) {
            c1204770hLc.LIZIZ();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C1204770hLc c1204770hLc = this.q;
        if (c1204770hLc != null) {
            c1204770hLc.LIZLLL = true;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C1204770hLc c1204770hLc = this.q;
        if (c1204770hLc != null) {
            c1204770hLc.LIZJ();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner owner) {
        KeyboardStatePopupWindow keyboardStatePopupWindow;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C1204770hLc c1204770hLc = this.q;
        if (c1204770hLc != null && (keyboardStatePopupWindow = c1204770hLc.LIZJ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(keyboardStatePopupWindow.getContentView().getViewTreeObserver(), keyboardStatePopupWindow);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        NextLiveData<Unit> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<Unit> nextLiveData3;
        this.o = new C1203650hJo(QPresenterKt.getActivity(this));
        QPresenterKt.getActivity(this).getLifecycle().addObserver(this);
        View viewRootView = getQContext().getUiManager().rootView();
        this.i = viewRootView;
        SearchEditText searchEditText = null;
        if (viewRootView != null) {
            softInputResizeFuncLayoutView = (SoftInputResizeFuncLayoutView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRootView, R.id.w2s);
        } else {
            softInputResizeFuncLayoutView = null;
        }
        this.j = softInputResizeFuncLayoutView;
        if (softInputResizeFuncLayoutView != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(softInputResizeFuncLayoutView, R.id._k_res_0x7f0a060b);
        } else {
            viewGroup = null;
        }
        this.l = viewGroup;
        View view = this.i;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._c_res_0x7f0a0603);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.f12083m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.i;
        if (view2 != null) {
            searchEditText = (SearchEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lwm);
        }
        this.n = searchEditText;
        C1204770hLc c1204770hLc = new C1204770hLc();
        this.q = c1204770hLc;
        FragmentActivity context = QPresenterKt.getActivity(this);
        C1203590hJi c1203590hJi = this.s;
        Intrinsics.checkNotNullParameter(context, "context");
        c1204770hLc.LIZ = context;
        c1204770hLc.LJ = c1203590hJi;
        View view3 = this.i;
        Intrinsics.checkNotNull(view3);
        ViewParent parent = view3.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        c1204770hLc.LIZ((ViewGroup) parent, QPresenterKt.getActivity(this).getWindow(), false);
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView2 = this.j;
        if (softInputResizeFuncLayoutView2 != null) {
            softInputResizeFuncLayoutView2.LIZJ(new C0ZCT(), this.p, BottomAnimatorOpt.LIZ());
        }
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView3 = this.j;
        if (softInputResizeFuncLayoutView3 != null) {
            softInputResizeFuncLayoutView3.LIZ(-1, new C1204330hKu());
        }
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView4 = this.j;
        if (softInputResizeFuncLayoutView4 != null) {
            softInputResizeFuncLayoutView4.LIZ(-2, new C1203660hJp());
        }
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView5 = this.j;
        if (softInputResizeFuncLayoutView5 != null) {
            View view4 = this.f12083m;
            InterfaceC1204840hLj interfaceC1204840hLj = new InterfaceC1204840hLj() { // from class: X.0hKt
                @Override // X.InterfaceC1204840hLj
                public final boolean LIZ() {
                    return false;
                }

                @Override // X.InterfaceC1204840hLj
                public final void LIZIZ() {
                }
            };
            C1204760hLb c1204760hLb = softInputResizeFuncLayoutView5.a;
            c1204760hLb.LIZJ = view4;
            c1204760hLb.LIZ = interfaceC1204840hLj;
            C1204760hLb c1204760hLb2 = softInputResizeFuncLayoutView5.a;
            c1204760hLb2.getClass();
            c1204760hLb2.LIZIZ = softInputResizeFuncLayoutView5;
        }
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView6 = this.j;
        if (softInputResizeFuncLayoutView6 != null) {
            softInputResizeFuncLayoutView6.setEditText(this.n);
        }
        ((ArrayList) this.s.LIZJ).add(new InterfaceC1204310hKs() { // from class: X.0hJ1
            public boolean LIZ;

            @Override // X.InterfaceC1204310hKs
            public final void LIZ(int i, boolean z) {
                NextLiveData<Boolean> nextLiveData4;
                NextLiveData<Boolean> nextLiveData5;
                MutableLiveData<Boolean> mutableLiveData;
                NextLiveData<Boolean> nextLiveData6;
                NextLiveData<Boolean> nextLiveData7;
                if (i != -2) {
                    if (i == -1 || i == 2) {
                        AiInputKeyboardShowNewPresenter aiInputKeyboardShowNewPresenter = this.LIZIZ;
                        C1202650hIC c1202650hIC = (C1202650hIC) aiInputKeyboardShowNewPresenter.r.getValue();
                        if (c1202650hIC != null && (nextLiveData7 = c1202650hIC.o) != null) {
                            nextLiveData7.setValue(Boolean.FALSE);
                        }
                        C1202650hIC c1202650hICZ = aiInputKeyboardShowNewPresenter.Z();
                        if (c1202650hICZ != null && (nextLiveData6 = c1202650hICZ.o) != null) {
                            nextLiveData6.setValue(Boolean.FALSE);
                        }
                    }
                } else {
                    AiInputKeyboardShowNewPresenter aiInputKeyboardShowNewPresenter2 = this.LIZIZ;
                    C1202650hIC c1202650hIC2 = (C1202650hIC) aiInputKeyboardShowNewPresenter2.r.getValue();
                    if (c1202650hIC2 != null && (nextLiveData5 = c1202650hIC2.o) != null) {
                        nextLiveData5.setValue(Boolean.TRUE);
                    }
                    C1202650hIC c1202650hICZ2 = aiInputKeyboardShowNewPresenter2.Z();
                    if (c1202650hICZ2 != null && (nextLiveData4 = c1202650hICZ2.o) != null) {
                        nextLiveData4.setValue(Boolean.TRUE);
                    }
                }
                C1202270hHa c1202270hHaY = this.LIZIZ.Y();
                if (c1202270hHaY != null) {
                    c1202270hHaY.e = false;
                }
                C1202270hHa c1202270hHaY2 = this.LIZIZ.Y();
                if (c1202270hHaY2 != null && (mutableLiveData = c1202270hHaY2.d) != null) {
                    mutableLiveData.setValue(Boolean.FALSE);
                }
            }

            @Override // X.InterfaceC1204310hKs
            public final void onPanelChange(int i, View view5) {
                boolean zAreEqual;
                C1203170hJ2 c1203170hJ2U;
                NextLiveData<Boolean> nextLiveData4;
                NextLiveData<Boolean> nextLiveData5;
                C1202270hHa c1202270hHaY;
                MutableLiveData<Boolean> mutableLiveData;
                C1202270hHa c1202270hHaY2;
                MutableLiveData<Boolean> mutableLiveData2;
                MutableLiveData<Boolean> mutableLiveData3;
                C1202270hHa c1202270hHaY3 = this.LIZIZ.Y();
                boolean z = false;
                if (c1202270hHaY3 != null && (mutableLiveData3 = c1202270hHaY3.a) != null) {
                    zAreEqual = Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                if (zAreEqual || (c1202270hHaY2 = this.LIZIZ.Y()) == null || (mutableLiveData2 = c1202270hHaY2.a) == null || mutableLiveData2.getValue() == null) {
                    z = true;
                }
                this.LIZ = z;
                if (i == -2) {
                    C1202270hHa c1202270hHaY4 = this.LIZIZ.Y();
                    if (c1202270hHaY4 != null) {
                        c1202270hHaY4.e = true;
                    }
                    if (this.LIZ && (c1202270hHaY = this.LIZIZ.Y()) != null && (mutableLiveData = c1202270hHaY.d) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                } else if (i != -2) {
                    if ((i != -1 && i != 2) || (c1203170hJ2U = this.LIZIZ.U()) == null || (nextLiveData4 = c1203170hJ2U.c) == null) {
                        return;
                    }
                    nextLiveData4.setValue(Boolean.TRUE);
                    return;
                }
                C1203170hJ2 c1203170hJ2U2 = this.LIZIZ.U();
                if (c1203170hJ2U2 != null && (nextLiveData5 = c1203170hJ2U2.b) != null) {
                    nextLiveData5.setValue(Boolean.TRUE);
                }
            }
        });
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData3 = c1202650hICZ.q) != null) {
            nextLiveData3.observe(getQContext().lifecycleOwner(), new C0K2O(new ALambdaS910S0100000_26(this, 478)));
        }
        C1203170hJ2 c1203170hJ2U = U();
        if (c1203170hJ2U != null && (nextLiveData2 = c1203170hJ2U.a) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C0K2O(new ALambdaS910S0100000_26(this, 479)));
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData = c1202650hICZ2.p) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C0K2O(new ALambdaS910S0100000_26(this, 480)));
        }
    }
}
