package com.bytedance.android.window.shop.home.tab;

import X.C0NMK;
import X.C606820NkL;
import X.C606890NkS;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.window.shop.home.tab.common.TabTypeRequestParamKey;
import com.bytedance.android.window.shop.home.tab.module.ECWindowTabModuleDeprecated;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class WindowTabFragment extends Fragment implements QViewModelOwner, SceneInterface {
    public static final /* synthetic */ int e = 0;
    public QUIManager c;
    public final ViewModelLazy d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(WindowTabViewModelDeprecated.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 690), (Function0<Unit>) 691), new ALambdaS845S0100000_14(this, 692));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/window/shop/home/tab/WindowTabFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "WindowTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        QUIManager qUIManager = this.c;
        if (qUIManager != null) {
            qUIManager.unbind(ECWindowTabModuleDeprecated.class);
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putInt("SHOP_WINDOW_ITEM_TYPE", ((WindowTabViewModelDeprecated) this.d.getValue()).k.LIZ);
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("SHOP_WINDOW_ITEM_TYPE");
        } else if (bundle != null) {
            i = bundle.getInt("SHOP_WINDOW_ITEM_TYPE");
        } else {
            i = C606820NkL.LIZJ.LIZ;
        }
        WindowTabViewModelDeprecated windowTabViewModelDeprecated = (WindowTabViewModelDeprecated) this.d.getValue();
        ConcurrentHashMap<Integer, C606820NkL> concurrentHashMap = C606820NkL.LIZIZ;
        C606820NkL c606820NkLLIZ = C606890NkS.LIZ(i);
        windowTabViewModelDeprecated.getClass();
        Intrinsics.checkNotNullParameter(c606820NkLLIZ, "<set-?>");
        windowTabViewModelDeprecated.k = c606820NkLLIZ;
        WindowTabViewModelDeprecated windowTabViewModelDeprecated2 = (WindowTabViewModelDeprecated) this.d.getValue();
        C606820NkL shopWindowItemType = ((WindowTabViewModelDeprecated) this.d.getValue()).k;
        windowTabViewModelDeprecated2.getClass();
        Intrinsics.checkNotNullParameter(shopWindowItemType, "shopWindowItemType");
        TabTypeRequestParamKey tabTypeRequestParamKey = new TabTypeRequestParamKey(shopWindowItemType.LIZ);
        windowTabViewModelDeprecated2.j = tabTypeRequestParamKey;
        windowTabViewModelDeprecated2.l.LIZLLL(tabTypeRequestParamKey, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        QUIManager qUIManager = this.c;
        if (qUIManager != null) {
            qUIManager.bind(ECWindowTabModuleDeprecated.class, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.c;
        if (qUIManager != null) {
            return qUIManager.rootView();
        }
        try {
            viewInflate = LayoutInflater.from(requireActivity()).inflate(R.layout.__res_0x7f0d346c, (ViewGroup) null);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.hom.tab.win18", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("WINDOW");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window requireContext:");
            sb.append(contextRequireContext.getClass());
            eCLoggerTag.i(StringBuilderCache.release(sb));
            viewInflate = LayoutInflater.from(contextRequireContext).inflate(R.layout.__res_0x7f0d346c, (ViewGroup) null);
        }
        QUIManager qUIManager2 = new QUIManager();
        this.c = qUIManager2;
        Intrinsics.checkNotNull(viewInflate);
        ECWindowTabModuleDeprecated eCWindowTabModuleDeprecated = new ECWindowTabModuleDeprecated(viewInflate);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        C0NMK.LIZ(qUIManager2, eCWindowTabModuleDeprecated, contextRequireContext2, this);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }
}
