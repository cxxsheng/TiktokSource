package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.channel.hybrid;

import X.C0O4F;
import X.C582920Mmt;
import X.C593130N8a;
import X.C593180N8f;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.FragmentPageInstance;
import com.bytedance.android.btm.api.HybridContainerClass;
import com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage;
import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.bytedance.android.shopping.api.mall.multitab.SourceType;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponentGroup;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.channel.hybrid.component.ECMTHybridPageAnnieComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.channel.hybrid.component.ECMTHybridPageDataComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.channel.hybrid.component.ECMTHybridPageMobComponent;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class ECMultiTabWebcastFragment extends Fragment implements IECMultiTabPage, SceneInterface {
    public final C0O4F c = new C0O4F(CollectionsKt__CollectionsKt.mutableListOf(new MallBaseComponentGroup<C593130N8a, C582920Mmt>(this) { // from class: X.0N8g
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(this);
            Intrinsics.checkNotNullParameter(this, "fragment");
            LIZ(new ECMTHybridPageDataComponent());
            LIZ(new ECMTHybridPageAnnieComponent());
            LIZ(new ECMTHybridPageMobComponent());
        }
    }));
    public final ViewModelLazy d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C593130N8a.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14(this, 892), (Function0<Unit>) 893), AFLambdaS311S0000000_14.get$arr$(550));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/mall/multitab/channel/hybrid/ECMultiTabWebcastFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECMultiTabWebcastFragment";
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void updateMainPanelLayout(int i) {
    }

    static {
        BtmSDK.INSTANCE.getDepend().registerHybridContainer(new HybridContainerClass(ECMultiTabWebcastFragment.class, ""));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.c.LIZIZ(MallPageState.ON_DESTROY, null, null);
        this.c.LJ();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("btm_key")) != null && string.length() != 0) {
            BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(new FragmentPageInstance(this, string, true, true, true, null));
        }
        this.c.LIZ(this, "ECMultiTabWebcastFragment");
        this.c.LIZIZ(MallPageState.ON_CREATE, bundle, null);
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void onRefresh(RefreshType refreshType) {
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        if (isAdded() && !isDetached()) {
            this.c.LIZIZ(MallPageState.ON_REFRESH, null, new C593180N8f(null, null, null, refreshType, null, null, 55));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c.LIZIZ(MallPageState.ON_VIEW_CREATED, bundle, null);
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void onTabVisibilityChanged(boolean z, SourceType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (isAdded() && !isDetached() && ((C593130N8a) this.d.getValue()).g != z) {
            ((C593130N8a) this.d.getValue()).g = z;
            this.c.LIZIZ(MallPageState.VISIBILITY_CHANGED, null, new C593180N8f(null, null, null, null, Boolean.valueOf(z), type, 15));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        this.c.LIZLLL(frameLayout);
        this.c.LIZIZ(MallPageState.ON_CREATE_VIEW, bundle, null);
        return frameLayout;
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void setMultiTabContext(Map<String, ? extends Object> params, boolean z, String str) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (isAdded() && !isDetached()) {
            this.c.LIZIZ(MallPageState.CONTEXT_CHANGED, null, new C593180N8f(params, Boolean.valueOf(z), str, null, null, null, 56));
        }
    }
}
