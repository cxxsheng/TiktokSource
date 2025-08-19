package com.bytedance.android.window.shop.home.tab;

import X.C0NMK;
import X.C1217210hfg;
import X.C595900NIr;
import X.C609560Nol;
import X.C609960NpP;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.ec.window.base.utils.quick.WindowGenericUniqueModule;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowTabH5Fragment extends Fragment implements QViewModelOwner, SceneInterface {
    public static final /* synthetic */ int f = 0;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 702));
    public final QUIManager d = new QUIManager();
    public boolean e;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/window/shop/home/tab/WindowTabH5Fragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "WindowTabH5Fragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        C595900NIr.LIZIZ(this.d);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        String string2;
        C609560Nol c609560NolLIZ;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("window_tab_category_id")) == null) {
            string = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("window_tab_category_name")) == null) {
            string2 = "";
        }
        ((BaseWindowTabViewModel) this.c.getValue()).e = string2;
        ((BaseWindowTabViewModel) this.c.getValue()).dl1(string);
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (c609560NolLIZ = C609960NpP.LIZ(Long.valueOf(arguments3.getLong("lifecycleMonitorId")).longValue())) != null) {
            c609560NolLIZ.LJIJ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C595900NIr.LIZ(null, this.d);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.e) {
            return this.d.rootView();
        }
        this.e = true;
        QUIManager qUIManager = this.d;
        AFLambdaS368S0000000_14 aFLambdaS368S0000000_14 = AFLambdaS368S0000000_14.get$arr$(221);
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1217210hfg c1217210hfg = new C1217210hfg(context);
        WindowGenericUniqueModule windowGenericUniqueModule = new WindowGenericUniqueModule(c1217210hfg, this, aFLambdaS368S0000000_14);
        Context context2 = c1217210hfg.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C0NMK.LIZ(qUIManager, windowGenericUniqueModule, context2, this);
        return this.d.rootView();
    }
}
