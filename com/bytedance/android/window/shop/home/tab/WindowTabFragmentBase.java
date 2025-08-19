package com.bytedance.android.window.shop.home.tab;

import X.C609560Nol;
import X.C609940NpN;
import X.C609960NpP;
import X.InterfaceC607640Nlf;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.tab.module.ECWindowTabModule;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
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
public final class WindowTabFragmentBase extends Fragment implements QViewModelOwner, SceneInterface {
    public static final /* synthetic */ int f = 0;
    public QUIManager c;
    public final ViewModelLazy d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(WindowTabViewModel.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 693), (Function0<Unit>) 694), new ALambdaS845S0100000_14(this, 695));
    public final QLiveData<InterfaceC607640Nlf> e;

    static {
        new C609940NpN();
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/window/shop/home/tab/WindowTabFragmentBase";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "WindowTabFragmentBase";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        QUIManager qUIManager = this.c;
        if (qUIManager != null) {
            qUIManager.unbind(ECWindowTabModule.class);
        }
        super.onDestroy();
    }

    public WindowTabFragmentBase() {
        QLiveData<InterfaceC607640Nlf> qLiveData = new QLiveData<>();
        qLiveData.setValue(null);
        this.e = qLiveData;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putInt("SHOP_WINDOW_ITEM_TYPE", ((BaseWindowTabViewModel) this.d.getValue()).h.LIZ);
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        String string2;
        int i;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("window_tab_pre_create")) {
            Bundle arguments2 = getArguments();
            if (arguments2 == null || (string = arguments2.getString("window_tab_category_id")) == null) {
                string = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            Bundle arguments3 = getArguments();
            if (arguments3 == null || (string2 = arguments3.getString("window_tab_category_name")) == null) {
                string2 = "";
            }
            Bundle arguments4 = getArguments();
            if (arguments4 != null) {
                i = arguments4.getInt("window_tab_type");
            } else {
                i = 100;
            }
            ((BaseWindowTabViewModel) this.d.getValue()).e = string2;
            ((WindowTabViewModel) this.d.getValue()).el1(Integer.valueOf(i), string);
        }
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            long jLongValue = Long.valueOf(arguments5.getLong("lifecycleMonitorId")).longValue();
            C609560Nol c609560NolLIZ = C609960NpP.LIZ(jLongValue);
            if (c609560NolLIZ != null) {
                c609560NolLIZ.LJIJ();
            }
            ((WindowTabViewModel) this.d.getValue()).f7337t = jLongValue;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        QUIManager qUIManager = this.c;
        if (qUIManager != null) {
            qUIManager.bind(ECWindowTabModule.class, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r9, android.view.ViewGroup r10, android.os.Bundle r11) {
        /*
            r8 = this;
            java.lang.String r3 = "requireContext(...)"
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = r8.c
            if (r0 == 0) goto L10
            android.view.View r0 = r0.rootView()
            return r0
        L10:
            r6 = 2131571820(0x7f0d346c, float:1.8769334E38)
            r4 = 0
            androidx.fragment.app.FragmentActivity r0 = r8.requireActivity()     // Catch: java.lang.Exception -> L21
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)     // Catch: java.lang.Exception -> L21
            android.view.View r5 = r0.inflate(r6, r4)     // Catch: java.lang.Exception -> L21
            goto L57
        L21:
            r7 = move-exception
            java.lang.String r5 = "c.b.a.wi.sho1.hom.tab.win20"
            java.lang.String r2 = "ocv"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r5, r2, r1, r0)
            android.content.Context r5 = r8.requireContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)
            com.bytedance.android.ec.sdk.helper.ECALogService r2 = com.bytedance.android.ec.sdk.helper.ECALogService.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "window requireContext:"
            r1.append(r0)
            java.lang.Class r0 = r5.getClass()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "WINDOW"
            r2.logINFO(r0, r1)
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r5)
            android.view.View r5 = r0.inflate(r6, r4)
        L57:
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = new com.ss.android.ugc.aweme.kiwi.ui.QUIManager
            r0.<init>()
            r8.c = r0
            android.os.Bundle r1 = r8.getArguments()
            if (r1 == 0) goto La2
            java.lang.String r0 = "window_tab_pre_create"
            boolean r1 = r1.getBoolean(r0)
            r0 = 1
            if (r1 != r0) goto La2
        L6d:
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r2 = r8.c
            if (r2 == 0) goto L87
            com.bytedance.android.window.shop.home.tab.module.ECWindowTabModule r1 = new com.bytedance.android.window.shop.home.tab.module.ECWindowTabModule
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<X.0Nlf> r0 = r8.e
            r1.<init>(r5, r0)
            android.content.Context r0 = r8.requireContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            X.C0NMK.LIZ(r2, r1, r0, r8)
        L87:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            return r5
        L8b:
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r2 = r8.c
            if (r2 == 0) goto L87
            com.bytedance.android.window.shop.home.tab.module.ECWindowTabModule r1 = new com.bytedance.android.window.shop.home.tab.module.ECWindowTabModule
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r1.<init>(r5, r4)
            android.content.Context r0 = r8.requireContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            X.C0NMK.LIZ(r2, r1, r0, r8)
            goto L87
        La2:
            r0 = 0
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.home.tab.WindowTabFragmentBase.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
