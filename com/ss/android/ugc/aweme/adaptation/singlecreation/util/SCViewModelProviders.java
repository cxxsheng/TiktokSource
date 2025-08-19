package com.ss.android.ugc.aweme.adaptation.singlecreation.util;

import X.AbstractC2274651Dts;
import X.C0R64;
import X.C0R65;
import X.C2274461DtZ;
import X.C680410Qfk;
import X.InterfaceC693700R2v;
import X.InterfaceC699930RQu;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SCViewModelProviders {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZLLL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!(activity instanceof SCreationPreventionActivity)) {
            return true;
        }
        return !((SCreationPreventionActivity) activity).Z3();
    }

    public static boolean LIZ(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            CukaieManifest.LJFF().e("single_creation, RootScene lifecycle is DESTROYED, use activity create viewmodel!!!");
            if (!CukaieManifest.LIZJ()) {
                return true;
            }
            throw new IllegalArgumentException("RootScene lifecycle is DESTROYED, use activity create viewmodel!!!");
        }
        return false;
    }

    public static Scene LIZIZ(AbstractC2274651Dts abstractC2274651Dts) {
        if (abstractC2274651Dts == null) {
            return null;
        }
        for (Scene sceneLIZIZ : abstractC2274651Dts.getSceneList()) {
            if ((sceneLIZIZ instanceof InterfaceC693700R2v) || ((sceneLIZIZ instanceof AbstractC2274651Dts) && (sceneLIZIZ = LIZIZ((AbstractC2274651Dts) sceneLIZIZ)) != null && (sceneLIZIZ instanceof InterfaceC693700R2v))) {
                return sceneLIZIZ;
            }
        }
        return null;
    }

    @JvmStatic
    public static final ViewModelProvider LJ(Fragment fragment, ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Scene sceneLIZ = C680410Qfk.LIZ(fragment.getView());
        if (sceneLIZ != null) {
            FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            return LJFF(sceneLIZ, fragmentActivityRequireActivity, factory);
        }
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragment.requireActivity(), factory);
        Intrinsics.checkNotNull(viewModelProviderOf);
        return viewModelProviderOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final ViewModelStoreOwner LIZJ(FragmentActivity activity, Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (LIZLLL(activity)) {
            return activity;
        }
        Scene parentScene = scene;
        while (!(parentScene instanceof InterfaceC693700R2v)) {
            parentScene = parentScene.getParentScene();
            if (parentScene == null) {
                if (!CukaieManifest.LIZJ()) {
                    InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("single_creation, ISCRootScene not found, scene=");
                    sb.append(scene);
                    interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
                    if (activity instanceof C0R65) {
                        C0R65 c0r65 = (C0R65) activity;
                        if (c0r65.LJJJJZI()) {
                            Scene sceneLIZIZ = LIZIZ(c0r65.LLZLL());
                            if (sceneLIZIZ != null) {
                                return sceneLIZIZ;
                            }
                            throw new IllegalArgumentException("ISCRootScene not found");
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ISCRootScene not found, scene=");
                    sb2.append(scene);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ISCRootScene not found, scene=");
                sb3.append(scene);
                throw new IllegalArgumentException(StringBuilderCache.release(sb3));
            }
        }
        return parentScene;
    }

    @JvmStatic
    public static final ViewModelProvider LJFF(Scene scene, FragmentActivity activity, ViewModelProvider.Factory factory) {
        ViewModelProvider viewModelProviderLIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewModelStoreOwner viewModelStoreOwnerLIZJ = LIZJ(activity, scene);
        if (!LIZLLL(activity) && (viewModelStoreOwnerLIZJ instanceof Scene)) {
            if (LIZ(scene)) {
                Object objLIZ = C2274461DtZ.LIZ(activity, new ALambdaS541S0200000_16(activity, factory, 8));
                Intrinsics.checkNotNullExpressionValue(objLIZ, "safeInvoke(...)");
                return (ViewModelProvider) objLIZ;
            }
            if (factory != null) {
                viewModelProviderLIZ = new ViewModelProvider(((Scene) viewModelStoreOwnerLIZJ).getViewModelStore(), factory);
            } else {
                viewModelProviderLIZ = C0R64.LIZ((Scene) viewModelStoreOwnerLIZJ);
            }
            Intrinsics.checkNotNull(viewModelProviderLIZ);
            return viewModelProviderLIZ;
        }
        Intrinsics.checkNotNull(viewModelStoreOwnerLIZJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of((FragmentActivity) viewModelStoreOwnerLIZJ, factory);
        Intrinsics.checkNotNull(viewModelProviderOf);
        return viewModelProviderOf;
    }
}
