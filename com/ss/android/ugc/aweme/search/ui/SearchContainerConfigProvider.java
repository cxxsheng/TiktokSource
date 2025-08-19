package com.ss.android.ugc.aweme.search.ui;

import X.InterfaceC1163540gH7;
import X.InterfaceC1177480gdb;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.utils.scrollcontroller.SearchStaggeredScrollViewController;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchContainerConfigProvider extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final InterfaceC1163540gH7 a;
    public final Lazy b;
    public final Lazy c;
    public InterfaceC1177480gdb d;

    public SearchContainerConfigProvider() {
        InterfaceC1163540gH7 interfaceC1163540gH7;
        if (MixMultiColumnExperiment.LIZIZ) {
            interfaceC1163540gH7 = new InterfaceC1163540gH7() { // from class: X.0gHC
                @Override // X.InterfaceC1163540gH7
                public final void LIZIZ(FragmentActivity context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // X.InterfaceC1163540gH7
                public final Map<String, Object> LIZJ() {
                    return new LinkedHashMap();
                }

                @Override // X.InterfaceC1163540gH7
                public final InterfaceC1163550gH8 LIZLLL() {
                    return new InterfaceC1163550gH8() { // from class: X.0gHD
                    };
                }

                @Override // X.InterfaceC1163540gH7
                public final int LIZ() {
                    int i = ScrollHeadBgHelper.N;
                    if (C860140Xhx.LIZ()) {
                        return ScrollHeadBgHelper.f10356O;
                    }
                    return ScrollHeadBgHelper.N;
                }

                @Override // X.InterfaceC1163540gH7
                public final InterfaceC1177480gdb LJ(FragmentActivity ac) {
                    Intrinsics.checkNotNullParameter(ac, "ac");
                    return (C0ZIT) ViewModelProviders.of(ac).get("search_mix_feed", SearchStaggeredScrollViewController.class);
                }
            };
        } else {
            interfaceC1163540gH7 = new InterfaceC1163540gH7() { // from class: X.0gHB
                @Override // X.InterfaceC1163540gH7
                public final void LIZIZ(FragmentActivity context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // X.InterfaceC1163540gH7
                public final Map<String, Object> LIZJ() {
                    return null;
                }

                @Override // X.InterfaceC1163540gH7
                public final InterfaceC1163550gH8 LIZLLL() {
                    return null;
                }

                @Override // X.InterfaceC1163540gH7
                public final int LIZ() {
                    int i = ScrollHeadBgHelper.N;
                    if (C860140Xhx.LIZ()) {
                        return ScrollHeadBgHelper.f10356O;
                    }
                    return ScrollHeadBgHelper.N;
                }

                @Override // X.InterfaceC1163540gH7
                public final InterfaceC1177480gdb LJ(FragmentActivity ac) {
                    Intrinsics.checkNotNullParameter(ac, "ac");
                    return C0Z44.LIZ(ac, "search_mix_feed");
                }
            };
        }
        this.a = interfaceC1163540gH7;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 957));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 956));
    }

    public static Pair Yk1(SearchDynamicPatch searchDynamicPatch) {
        int width;
        int height = -1;
        if (searchDynamicPatch != null) {
            width = searchDynamicPatch.getWidth();
        } else {
            width = -1;
        }
        Integer numValueOf = Integer.valueOf(width);
        if (searchDynamicPatch != null) {
            height = searchDynamicPatch.getHeight();
        }
        return new Pair(numValueOf, Integer.valueOf(height));
    }
}
