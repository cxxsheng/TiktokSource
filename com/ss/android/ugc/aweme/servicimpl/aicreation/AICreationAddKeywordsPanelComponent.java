package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.AbstractC2274651Dts;
import X.C08I5;
import X.C08I7;
import X.C0GR1;
import X.C0GV6;
import X.C0GVC;
import X.C0GVN;
import X.C0GY5;
import X.C2268861DkX;
import X.C420990GVy;
import X.C421000GVz;
import X.C680150QfK;
import X.C680170QfM;
import X.C703150RbK;
import X.InterfaceC680210QfQ;
import android.animation.Animator;
import android.animation.ValueAnimator;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class AICreationAddKeywordsPanelComponent extends UIStateComponent<C0GV6, C421000GVz, C420990GVy> implements C0GV6, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final boolean c;
    public final Lazy d;
    public final C680150QfK e;
    public final C08I7 f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C420990GVy> getSceneActions() {
        return new ALambdaS840S0100000_9(this, 91);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C421000GVz> getDefaultStates() {
        return AFLambdaS305S0000000_9.get$arr$(465);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AICreationAddKeywordsPanelComponent.class, "aiCreationCreatePanelApi", "getAiCreationCreatePanelApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/AICreationPanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C0GV6
    public final void X70(List list) {
        NavigationScene navigationSceneLIZ = C0GY5.LIZ(this.a);
        if (navigationSceneLIZ == null) {
            return;
        }
        if (!C703150RbK.LIZ(navigationSceneLIZ, (Scene) this.d.getValue())) {
            Scene scene = (Scene) this.d.getValue();
            C2268861DkX c2268861DkX = new C2268861DkX();
            c2268861DkX.LIZ = true;
            c2268861DkX.LIZJ = this.f;
            navigationSceneLIZ.LLLILZLLLI(scene, c2268861DkX.LIZ());
            setState(new ALambdaS893S0100000_9(list, 308));
            return;
        }
        if (!C703150RbK.LIZ(navigationSceneLIZ, (Scene) this.d.getValue())) {
            return;
        }
        navigationSceneLIZ.onBackPressed();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.08I7] */
    public AICreationAddKeywordsPanelComponent(C0GVN parentScene, ObjectContainer diContainer) {
        boolean z;
        C0GR1 c0gr1;
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        if ((parentScene instanceof C0GVN) && (c0gr1 = parentScene.c) != null) {
            z = c0gr1.LIZIZ;
        } else {
            z = false;
        }
        this.c = z;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 90));
        this.e = C680170QfM.LIZ(diContainer, C0GVC.class);
        this.f = new C08I5() { // from class: X.08I7
            @Override // X.C08I5, X.AbstractC2275221Dun
            public final Animator LJII(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f);
                valueAnimatorOfFloat.setDuration(50L);
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                return valueAnimatorOfFloat;
            }

            @Override // X.C08I5, X.AbstractC2275221Dun
            public final Animator LJIIIIZZ(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f);
                valueAnimatorOfFloat.setDuration(50L);
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                return valueAnimatorOfFloat;
            }
        };
        new MutableLiveData();
    }
}
