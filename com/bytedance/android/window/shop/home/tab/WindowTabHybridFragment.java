package com.bytedance.android.window.shop.home.tab;

import X.C0NMK;
import X.C597450NOq;
import X.C605410Ni4;
import X.C609560Nol;
import X.C609960NpP;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.module.ECWindowBaseModule;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowHybridTabPresenter;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class WindowTabHybridFragment extends Fragment implements QViewModelOwner, SceneInterface {
    public static final /* synthetic */ int f = 0;
    public boolean c;
    public QUIManager d;
    public final ViewModelLazy e = new ViewModelLazy(Reflection.getOrCreateKotlinClass(WindowHybridTabViewModel.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 703), (Function0<Unit>) 704), new ALambdaS845S0100000_14(this, 705));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/window/shop/home/tab/WindowTabHybridFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "WindowTabHybridFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        QUIManager qUIManager = this.d;
        if (qUIManager != null) {
            qUIManager.unbind(ECWindowHybridTabModule.class);
        }
        super.onDestroy();
    }

    public static final class ECWindowHybridTabModule extends ECWindowBaseModule {
        public final View b;

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final String moduleName() {
            return "WindowTabHybridFragment$ECWindowHybridTabModule";
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final QIPresenter presenter() {
            Fragment fragment = getUiManager().getFragment();
            if (fragment != null) {
                return new ECWindowHybridTabPresenter(fragment);
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }

        @Override // com.bytedance.android.window.shop.home.module.ECWindowBaseModule
        public final View LJIIZILJ(ViewGroup viewGroup) {
            return this.b;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ECWindowHybridTabModule(View root) {
            super(-1);
            Intrinsics.checkNotNullParameter(root, "root");
            this.b = root;
        }
    }

    public WindowTabHybridFragment() {
        new QLiveData().setValue(null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        String string2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("window_tab_category_id")) == null) {
            string = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("window_tab_category_name")) == null) {
            string2 = "";
        }
        ((BaseWindowTabViewModel) this.e.getValue()).e = string2;
        ((BaseWindowTabViewModel) this.e.getValue()).dl1(string);
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            long jLongValue = Long.valueOf(arguments3.getLong("lifecycleMonitorId")).longValue();
            C609560Nol c609560NolLIZ = C609960NpP.LIZ(jLongValue);
            if (c609560NolLIZ != null) {
                c609560NolLIZ.LJIJ();
            }
            ((WindowHybridTabViewModel) this.e.getValue()).x = jLongValue;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
        C597450NOq c597450NOq = null;
        if (((Boolean) WindowConstDef.LJIILJJIL.getValue()).booleanValue()) {
            QUIManager qUIManager = this.d;
            if (qUIManager != null) {
                if (this.c) {
                    c597450NOq = C597450NOq.j;
                }
                qUIManager.bind(ECWindowHybridTabModule.class, c597450NOq);
            }
            this.c = false;
            return;
        }
        QUIManager qUIManager2 = this.d;
        if (qUIManager2 == null) {
            return;
        }
        qUIManager2.bind(ECWindowHybridTabModule.class, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.d;
        if (qUIManager != null) {
            return qUIManager.rootView();
        }
        try {
            C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
            if (((Boolean) WindowConstDef.LJI.getValue()).booleanValue()) {
                ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                viewInflate = IAsyncInflater.DefaultImpls.getView$default(companion.get(fragmentActivityRequireActivity), R.layout.__res_0x7f0d0f15, null, false, 4, null);
            } else {
                viewInflate = LayoutInflater.from(requireActivity()).inflate(R.layout.__res_0x7f0d0f15, (ViewGroup) null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hom.tab.win19", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            ECALogService eCALogService = ECALogService.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window requireContext:");
            sb.append(contextRequireContext.getClass());
            eCALogService.logINFO("WINDOW", StringBuilderCache.release(sb));
            viewInflate = LayoutInflater.from(contextRequireContext).inflate(R.layout.__res_0x7f0d0f15, (ViewGroup) null);
        }
        QUIManager qUIManager2 = new QUIManager();
        this.d = qUIManager2;
        Intrinsics.checkNotNull(viewInflate);
        ECWindowHybridTabModule eCWindowHybridTabModule = new ECWindowHybridTabModule(viewInflate);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        C0NMK.LIZ(qUIManager2, eCWindowHybridTabModule, contextRequireContext2, this);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }
}
