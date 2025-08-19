package com.ss.android.ugc.aweme.adaptation.singlecreation.util;

import X.C1AO0;
import X.C1ATG;
import X.C680410Qfk;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SCJediViewModelProviders {
    static {
        new SCJediViewModelProviders();
    }

    @JvmStatic
    public static final C1ATG of(FragmentActivity activity, View view) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (SCViewModelProviders.LIZLLL(activity)) {
            C1ATG c1atgLIZ = C1AO0.LIZ(activity);
            Intrinsics.checkNotNullExpressionValue(c1atgLIZ, "of(...)");
            return c1atgLIZ;
        }
        Scene sceneLIZ = C680410Qfk.LIZ(view);
        if (sceneLIZ != null) {
            return of(activity, sceneLIZ);
        }
        throw new IllegalArgumentException("Scene not found");
    }

    @JvmStatic
    public static final C1ATG of(FragmentActivity activity, Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewModelStoreOwner viewModelStoreOwnerLIZJ = SCViewModelProviders.LIZJ(activity, scene);
        if (viewModelStoreOwnerLIZJ instanceof FragmentActivity) {
            C1ATG c1atgLIZ = C1AO0.LIZ((FragmentActivity) viewModelStoreOwnerLIZJ);
            Intrinsics.checkNotNullExpressionValue(c1atgLIZ, "of(...)");
            return c1atgLIZ;
        }
        C1ATG c1atgLIZIZ = C1AO0.LIZIZ(viewModelStoreOwnerLIZJ);
        Intrinsics.checkNotNullExpressionValue(c1atgLIZIZ, "of(...)");
        return c1atgLIZIZ;
    }

    @JvmStatic
    public static final C1ATG of(ObjectContainer diContainer, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (SCViewModelProviders.LIZLLL(activity)) {
            C1ATG c1atgLIZ = C1AO0.LIZ(activity);
            Intrinsics.checkNotNullExpressionValue(c1atgLIZ, "of(...)");
            return c1atgLIZ;
        }
        C1ATG c1atgLIZIZ = C1AO0.LIZIZ((ViewModelStoreOwner) diContainer.LJII(null, ViewModelStoreOwner.class));
        Intrinsics.checkNotNullExpressionValue(c1atgLIZIZ, "of(...)");
        return c1atgLIZIZ;
    }
}
