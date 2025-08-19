package com.bytedance.android.shopping.anchorv4.containers.page;

import X.C0B0T;
import X.C328640Cnj;
import X.C331740Csj;
import X.C333660Cvp;
import X.C334710CxW;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdContext {
    public static final Lazy<Boolean> LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(304));
    public final Context LIZ;
    public final C0B0T LIZIZ;
    public final AnchorV4VM LIZJ;
    public final AnchorV4Param LIZLLL;
    public final FragmentManager LJ;
    public C331740Csj LJFF;
    public final C333660Cvp LJI;
    public SlcContext LJII;
    public final PageFinder LJIIIIZZ;
    public final C328640Cnj LJIIIZ;
    public final C334710CxW LJIIJ;

    public final boolean LIZ() {
        V4NativeParams nativeParams;
        AnchorV4Param anchorV4Param = this.LIZLLL;
        if (anchorV4Param == null || (nativeParams = anchorV4Param.getNativeParams()) == null || !nativeParams.getFullMode()) {
            return false;
        }
        return true;
    }

    public PdContext(Context context, C0B0T lifecycleOwner, AnchorV4VM viewModel, AnchorV4Param anchorV4Param, FragmentManager fragmentManager, C333660Cvp components, PageFinder pageFinder, C328640Cnj abilityManager, C334710CxW bottomNavBarHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        Intrinsics.checkNotNullParameter(abilityManager, "abilityManager");
        Intrinsics.checkNotNullParameter(bottomNavBarHelper, "bottomNavBarHelper");
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = viewModel;
        this.LIZLLL = anchorV4Param;
        this.LJ = fragmentManager;
        this.LJFF = null;
        this.LJI = components;
        this.LJII = null;
        this.LJIIIIZZ = pageFinder;
        this.LJIIIZ = abilityManager;
        this.LJIIJ = bottomNavBarHelper;
        viewModel.L = this;
    }
}
