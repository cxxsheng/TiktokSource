package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view;

import X.InterfaceC593320N8t;
import Y.ASListenerS7S0100000_14;
import android.os.Bundle;
import androidx.activity.result.ActivityResultCaller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.api.mall.IECNativeHomeContainer;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage;
import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.bytedance.android.shopping.api.mall.multitab.SourceType;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ECMallSubChannelFragment extends ShoppingMallBottomEntranceFragment implements IECMultiTabPage {
    public static final /* synthetic */ int g2 = 0;
    public String V1 = "";
    public final ASListenerS7S0100000_14 b2 = new ASListenerS7S0100000_14(this, 33);

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment, com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final boolean GV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment
    public final void GW() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final void XV(String str, String str2, String str3, String str4, String str5, HashMap<String, String> extraParams, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment, com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final void ZV() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment, com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/mall/multitab/view/ECMallSubChannelFragment";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment, com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECMallSubChannelFragment";
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void onTabVisibilityChanged(boolean z, SourceType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment
    public final RecyclerView.OnScrollListener rW() {
        return this.b2;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment
    public final Bundle oW() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putString("mob_enter_from", this.r);
            return arguments;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment, com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void onNAStraightOutRenderEnd() {
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC593320N8t interfaceC593320N8tLJI = EzMallMultiTab.LJI();
        if (interfaceC593320N8tLJI != null) {
            interfaceC593320N8tLJI.rC();
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment
    public final boolean aD() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("load_mall_tab_only")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment, com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void firstScreenInteractive() {
        super.firstScreenInteractive();
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC593320N8t interfaceC593320N8tLJI = EzMallMultiTab.LJI();
        if (interfaceC593320N8tLJI != null) {
            interfaceC593320N8tLJI.rC();
        }
        InterfaceC593320N8t interfaceC593320N8tLJI2 = EzMallMultiTab.LJI();
        if (interfaceC593320N8tLJI2 != null) {
            interfaceC593320N8tLJI2.cO();
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment
    public final String nW() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("mall_scene_id")) == null) {
            return "";
        }
        return string;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment
    public final boolean wW() {
        Bundle arguments = getArguments();
        boolean z = false;
        if (arguments != null && arguments.getBoolean("load_mall_tab_only")) {
            z = true;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment
    public final int sW() {
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("load_mall_tab_only")) {
            return super.sW();
        }
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC593320N8t interfaceC593320N8tLJI = EzMallMultiTab.LJI();
        if (interfaceC593320N8tLJI == null) {
            return 0;
        }
        return interfaceC593320N8tLJI.Ss();
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void updateMainPanelLayout(int i) {
        IECNativeHomeContainer iECNativeHomeContainer;
        ActivityResultCaller activityResultCaller = this.M;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.Hx(i, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment, com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws JSONException {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("tab_id");
        } else {
            string = null;
        }
        this.V1 = string;
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void onRefresh(RefreshType refreshType) {
        IECNativeHomeContainer iECNativeHomeContainer;
        boolean z;
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        ActivityResultCaller activityResultCaller = this.M;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            if (refreshType != RefreshType.PULL && refreshType != RefreshType.BOTTOM_TAP) {
                z = false;
            } else {
                z = true;
            }
            iECNativeHomeContainer.uk(new LinkedHashMap(), true, false, false, z, new ALambdaS898S0100000_14(this, 566));
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage
    public final void setMultiTabContext(Map<String, ? extends Object> params, boolean z, String str) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!isDetached() && isAdded()) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            Iterator<T> it = params.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                arguments.putString((String) entry.getKey(), entry.getValue().toString());
            }
            if (z && str != null && str.length() != 0 && Intrinsics.areEqual(str, this.V1)) {
                AQ(arguments, Intrinsics.areEqual(params.get("has_on_view_created"), Boolean.TRUE));
            } else {
                vW(null, true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment, com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Pair<Boolean, String> LLLZIL(String name, Object bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
        IECNativeHomeContainer iECNativeHomeContainer;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        ActivityResultCaller activityResultCaller = this.M;
        if (!(activityResultCaller instanceof IECNativeHomeContainer) || (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) == null) {
            return null;
        }
        return iECNativeHomeContainer.LLLZIL(name, bridgeContext, params, result);
    }
}
