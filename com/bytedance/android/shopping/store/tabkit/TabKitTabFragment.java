package com.bytedance.android.shopping.store.tabkit;

import X.C598070NRa;
import X.C603250Nea;
import X.C603390Neo;
import X.C603900Nfd;
import X.InterfaceC603750NfO;
import Y.AObjectS152S0100000_14;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class TabKitTabFragment extends Fragment implements SceneInterface {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 532));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 531));
    public boolean e;

    public String getSceneFullName() {
        return "com/bytedance/android/shopping/store/tabkit/TabKitTabFragment";
    }

    public String getSceneSimpleName() {
        return "TabKitTabFragment";
    }

    public final C603250Nea uH() {
        return (C603250Nea) this.c.getValue();
    }

    public final int wV() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getInt("tab_id");
        }
        return -1;
    }

    public final InterfaceC603750NfO xV() {
        return (InterfaceC603750NfO) this.d.getValue();
    }

    public final boolean AV() {
        C603390Neo c603390Neo;
        C603390Neo c603390NeoVV = vV();
        C598070NRa value = uH().k.getValue();
        if (value != null) {
            c603390Neo = value.LIZ;
        } else {
            c603390Neo = null;
        }
        return Intrinsics.areEqual(c603390NeoVV, c603390Neo);
    }

    public final C603390Neo vV() {
        return uH().il1(Integer.valueOf(wV()));
    }

    public final C603900Nfd zV() {
        return uH().ll1(Integer.valueOf(wV()));
    }

    public final Fragment uV(Fragment fragment) {
        Fragment parentFragment = fragment.getParentFragment();
        Intrinsics.checkNotNull(parentFragment);
        if (!(parentFragment instanceof InterfaceC603750NfO)) {
            return uV(parentFragment);
        }
        return parentFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        uH().k.observe(getViewLifecycleOwner(), new AObjectS152S0100000_14(this, 263));
    }
}
