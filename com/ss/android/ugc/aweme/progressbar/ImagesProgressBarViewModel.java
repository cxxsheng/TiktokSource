package com.ss.android.ugc.aweme.progressbar;

import X.C0R30;
import X.C694510R5y;
import X.C721440SBn;
import X.InterfaceC1374540llR;
import X.InterfaceC719760S5b;
import X.InterfaceC721410SBk;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.progressbar.ImagesProgressBarScene;
import com.ss.android.ugc.aweme.progressbar.ImagesProgressBarViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImagesProgressBarViewModel extends JediViewModel<ImagesProgressBarState> implements InterfaceC719760S5b, LifecycleOwner {
    public final C721440SBn a;
    public final Lifecycle b;
    public final Lazy c;
    public final C694510R5y<Integer> d;
    public final C694510R5y<Integer> e;
    public final C694510R5y<Boolean> f;

    @Override // X.InterfaceC719760S5b
    public final C694510R5y<Boolean> N71() {
        return this.f;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    @Override // X.InterfaceC719760S5b
    public final C694510R5y<Integer> qT() {
        return this.e;
    }

    @Override // X.InterfaceC719760S5b
    public final C694510R5y<Integer> qa() {
        return this.d;
    }

    @Override // X.InterfaceC719760S5b
    public final int getCurrentIndex() {
        return Yk1().j;
    }

    @Override // X.InterfaceC719760S5b
    public final void resume() {
        Yk1().resume();
    }

    public final ImagesProgressBarScene Yk1() {
        return (ImagesProgressBarScene) this.c.getValue();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ImagesProgressBarState(new C0R30());
    }

    @Override // X.InterfaceC719760S5b
    public final void hide() {
        setStateImmediate(AFLambdaS373S0000000_17.get$arr$(26));
    }

    @Override // X.InterfaceC719760S5b
    public final void show() {
        setStateImmediate(AFLambdaS373S0000000_17.get$arr$(27));
    }

    @Override // X.InterfaceC719760S5b
    public final void stop() {
        InterfaceC721410SBk interfaceC721410SBkLLJJIJIIJIL = Yk1().LLJJIJIIJIL();
        if (interfaceC721410SBkLLJJIJIIJIL != null) {
            interfaceC721410SBkLLJJIJIIJIL.fh();
        }
    }

    @Override // X.InterfaceC719760S5b
    public final void Yu0() {
        ImagesProgressBarScene imagesProgressBarSceneYk1 = Yk1();
        InterfaceC721410SBk interfaceC721410SBkLLJJIJIIJIL = imagesProgressBarSceneYk1.LLJJIJIIJIL();
        if (interfaceC721410SBkLLJJIJIIJIL != null) {
            interfaceC721410SBkLLJJIJIIJIL.UV(imagesProgressBarSceneYk1.isVisible());
        }
    }

    @Override // X.InterfaceC719760S5b
    public final void pause(boolean z) {
        Yk1().pause(z);
    }

    @Override // X.InterfaceC719760S5b
    public final void GZ0(int i) {
        if (Yk1().getView() != null) {
            Yk1().getView().setVisibility(i);
        }
    }

    @Override // X.InterfaceC719760S5b
    public final void J7(float f, int i) {
        Yk1().J7(f, i);
    }

    public ImagesProgressBarViewModel(C721440SBn component, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = component;
        this.b = lifecycle;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 166));
        C694510R5y<Integer> c694510R5y = new C694510R5y<>();
        C694510R5y<Integer> c694510R5y2 = new C694510R5y<>();
        C694510R5y<Boolean> c694510R5y3 = new C694510R5y<>();
        this.d = c694510R5y;
        this.e = c694510R5y2;
        this.f = c694510R5y3;
    }

    @Override // X.InterfaceC719760S5b
    public final void se(final int i, boolean z) {
        final ImagesProgressBarScene imagesProgressBarSceneYk1 = Yk1();
        imagesProgressBarSceneYk1.k = i;
        imagesProgressBarSceneYk1.j = 0;
        if (i == 1) {
            ImagesProgressGroupView imagesProgressGroupView = imagesProgressBarSceneYk1.i;
            if (imagesProgressGroupView != null) {
                imagesProgressGroupView.setVisibility(8);
            }
        } else {
            ImagesProgressGroupView imagesProgressGroupView2 = imagesProgressBarSceneYk1.i;
            if (imagesProgressGroupView2 != null) {
                imagesProgressGroupView2.setVisibility(0);
            }
            ImagesProgressGroupView imagesProgressGroupView3 = imagesProgressBarSceneYk1.i;
            if (imagesProgressGroupView3 != null) {
                imagesProgressGroupView3.se(i, true);
            }
            ImagesProgressGroupView imagesProgressGroupView4 = imagesProgressBarSceneYk1.i;
            if (imagesProgressGroupView4 != null) {
                imagesProgressGroupView4.setOnProgressClickListener(new InterfaceC1374540llR() { // from class: X.0SBm
                    @Override // X.InterfaceC1374540llR
                    public final void LIZ(int i2, int i3) {
                        ((ImagesProgressBarViewModel) imagesProgressBarSceneYk1.f11922m.getValue()).f.LJI(Boolean.TRUE);
                        if (i3 > i2) {
                            ImagesProgressBarScene imagesProgressBarScene = imagesProgressBarSceneYk1;
                            imagesProgressBarScene.j = (imagesProgressBarScene.j + 1) % i;
                            ((ImagesProgressBarViewModel) imagesProgressBarScene.f11922m.getValue()).d.LJI(Integer.valueOf(imagesProgressBarSceneYk1.j));
                        } else {
                            if (i3 >= i2) {
                                return;
                            }
                            ImagesProgressBarScene imagesProgressBarScene2 = imagesProgressBarSceneYk1;
                            int i4 = (imagesProgressBarScene2.j - 1) % i;
                            imagesProgressBarScene2.j = i4;
                            if (i4 < 0) {
                                imagesProgressBarScene2.j = 0;
                            }
                            ((ImagesProgressBarViewModel) imagesProgressBarScene2.f11922m.getValue()).d.LJI(Integer.valueOf(imagesProgressBarSceneYk1.j));
                        }
                    }
                });
            }
        }
        InterfaceC721410SBk interfaceC721410SBkLLJJIJIIJIL = imagesProgressBarSceneYk1.LLJJIJIIJIL();
        if (interfaceC721410SBkLLJJIJIIJIL != null) {
            interfaceC721410SBkLLJJIJIIJIL.im0(i, z);
        }
        InterfaceC721410SBk interfaceC721410SBkLLJJIJIIJIL2 = imagesProgressBarSceneYk1.LLJJIJIIJIL();
        if (interfaceC721410SBkLLJJIJIIJIL2 != null && !interfaceC721410SBkLLJJIJIIJIL2.T51()) {
            imagesProgressBarSceneYk1.J7(1.0f, 0);
        }
    }
}
