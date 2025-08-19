package com.ss.android.ugc.aweme.adaptation.singlecreation;

import X.C2274461DtZ;
import X.C703120RbH;
import X.InterfaceC2269471DlW;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS322S0300000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class SCreationPreventionActivity extends AppCompatActivity implements InterfaceC2269471DlW {
    public SCHandleActivityMethods a;

    public boolean X3() {
        return false;
    }

    public boolean Y3() {
        return false;
    }

    public boolean Z3() {
        return false;
    }

    public void a4(Throwable throwable, String str) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC2269471DlW
    public final void L3() {
        SCHandleActivityMethods sCHandleActivityMethodsC4 = c4();
        if (sCHandleActivityMethodsC4 != null) {
            sCHandleActivityMethodsC4.LIZLLL();
        }
    }

    @Override // X.InterfaceC2269471DlW
    public final void x0() {
        SCHandleActivityMethods sCHandleActivityMethodsC4 = c4();
        if (sCHandleActivityMethodsC4 != null) {
            sCHandleActivityMethodsC4.LIZ();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        SCHandleActivityMethods sCHandleActivityMethodsC4;
        if (X3() && (sCHandleActivityMethodsC4 = c4()) != null) {
            sCHandleActivityMethodsC4.LJ(SCForbiddenMethods.FINISH, "Use SCreativeRootGroupScene.finish instead.");
        }
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        SCHandleActivityMethods sCHandleActivityMethodsC4;
        if (Y3() && (sCHandleActivityMethodsC4 = c4()) != null) {
            sCHandleActivityMethodsC4.LJ(SCForbiddenMethods.GET_LIFECYCLE, "Use Scene.getLifecycle() instead.");
        }
        Lifecycle lifecycle = super.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @Override // androidx.activity.ComponentActivity, androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        SCHandleActivityMethods sCHandleActivityMethodsC4;
        if (Z3() && (sCHandleActivityMethodsC4 = c4()) != null) {
            sCHandleActivityMethodsC4.LJ(SCForbiddenMethods.GET_VIEW_MODEL_STORE, "Use SCViewModelProvidersAB instead.");
        }
        ViewModelStore viewModelStore = super.getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "<get-viewModelStore>(...)");
        return viewModelStore;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ada1.singlecreation.SCreationPreventionActivity", "com_ss_android_ugc_aweme_adaptation_singlecreation_SCreationPreventionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final SCHandleActivityMethods c4() {
        if (this.a == null) {
            Lazy lazy = SCreationConfig.LIZ;
            if (SCreationConfig.LIZ() && (Z3() || Y3() || X3())) {
                this.a = new SCHandleActivityMethods();
            }
        }
        return this.a;
    }

    public final void d4(NavigationScene navigationScene) {
        Intrinsics.checkNotNullParameter(navigationScene, "navigationScene");
        final SCHandleActivityMethods sCHandleActivityMethodsC4 = c4();
        if (sCHandleActivityMethodsC4 != null) {
            sCHandleActivityMethodsC4.LJ = this;
            navigationScene.registerChildSceneLifecycleCallbacks(new C703120RbH() { // from class: X.1DtY
                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LIZ(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZIZ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJ(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZJ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJFF(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZIZ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJI(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZIZ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJIIIZ(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZJ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJIIJ(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZIZ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJIIL(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZIZ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJIILIIL(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZJ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJIILL(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZJ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJIIZILJ(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZJ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJIJJ(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZIZ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJJ(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZIZ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJJI(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZJ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJJIFFI(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZIZ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJJII(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZJ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJJIII(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZIZ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJJIIJ(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZJ();
                }

                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJJIIJZLJL(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    sCHandleActivityMethodsC4.LIZJ();
                }
            }, true);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle, PersistableBundle persistableBundle) {
        SCHandleActivityMethods sCHandleActivityMethodsC4 = c4();
        if (sCHandleActivityMethodsC4 != null) {
            sCHandleActivityMethodsC4.LIZJ = 0;
        }
        super.onCreate(bundle, persistableBundle);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        C2274461DtZ.LIZJ(this, SCForbiddenMethods.GET_LIFECYCLE, new ALambdaS322S0300000_49(this, outState, outPersistentState, 3));
    }
}
