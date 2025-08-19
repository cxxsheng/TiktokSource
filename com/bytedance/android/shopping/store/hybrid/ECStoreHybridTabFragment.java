package com.bytedance.android.shopping.store.hybrid;

import X.C0NNL;
import X.C0NS5;
import X.C0NXQ;
import X.C0NYP;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ECStoreHybridTabFragment extends ECStoreModuleBinderFragment implements QViewModelOwner {
    public static final /* synthetic */ int q = 0;
    public boolean k;
    public final Lazy l = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C0NS5.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 437), (Function0<Unit>) 438), new ALambdaS845S0100000_14(this, 439));

    /* renamed from: m, reason: collision with root package name */
    public final QUIManager f7252m = new QUIManager();
    public StoreTabConfig n;
    public View o;
    public String p;

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/hybrid/ECStoreHybridTabFragment";
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECStoreHybridTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        this.k = false;
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment
    public final void BV() {
        this.f7252m.bind(ECStoreHybridTabModule.class, null);
    }

    public final C0NS5 EV() {
        return (C0NS5) this.l.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        this.f7252m.unbind(ECStoreHybridTabModule.class);
        String str = this.p;
        if (str != null) {
            C0NNL.LIZJ(str);
        }
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (Intrinsics.areEqual(EV().j.getValue(), Boolean.TRUE)) {
            EV().j.setValue(Boolean.FALSE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (Intrinsics.areEqual(EV().j.getValue(), Boolean.FALSE)) {
            ECShopABSettings.LIZ.getClass();
            if (ECShopABSettings.LJIIJJI()) {
                if (AV()) {
                    EV().j.setValue(Boolean.TRUE);
                    return;
                }
                return;
            }
            EV().j.setValue(Boolean.TRUE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.k = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && !arguments.getBoolean("auto_bind_module", true)) {
            return;
        }
        bindModule();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    @Deprecated(message = "Deprecated in Java")
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (this.k && !Intrinsics.areEqual(EV().j.getValue(), Boolean.valueOf(z))) {
            EV().j.setValue(Boolean.valueOf(z));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        String strLJ;
        Map<String, String> map;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("store_tab_config_key");
        } else {
            string = null;
        }
        this.p = string;
        if (string != null) {
            this.n = C0NNL.LIZ(string);
        }
        C0NS5 c0ns5EV = EV();
        ECStoreParam storeParam = CV().f;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            strLJ = C0NYP.LJ(activity);
        } else {
            strLJ = null;
        }
        C0NXQ value = CV().f7288m.getValue();
        if (value != null) {
            map = value.LJIIL;
        } else {
            map = null;
        }
        c0ns5EV.getClass();
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        c0ns5EV.f = storeParam;
        c0ns5EV.k = map;
        c0ns5EV.bindMonitorId(Long.valueOf(storeParam.getLifecycleMonitorId()));
        Pair<String, String>[] pairArr = new Pair[12];
        pairArr[0] = TuplesKt.to("author_id", c0ns5EV.Zk1().getStoreAccountParam().getUserId());
        pairArr[1] = TuplesKt.to("shop_id", c0ns5EV.Zk1().getShopId());
        pairArr[2] = TuplesKt.to("sec_shop_id", c0ns5EV.Zk1().getSecShopId());
        pairArr[3] = TuplesKt.to("entrance_location", c0ns5EV.Zk1().getEntranceLocation());
        pairArr[4] = TuplesKt.to("store_source_page", c0ns5EV.Zk1().getStoreSourcePage());
        pairArr[5] = TuplesKt.to("store_source_method", c0ns5EV.Zk1().getStoreSourceMethod());
        pairArr[6] = TuplesKt.to("store_group_type", c0ns5EV.Zk1().getStoreGroupType());
        Integer followStatus = c0ns5EV.Zk1().getFollowStatus();
        if (followStatus != null) {
            string2 = followStatus.toString();
        }
        pairArr[7] = TuplesKt.to("follow_status", string2);
        pairArr[8] = TuplesKt.to("which_account", c0ns5EV.Zk1().getWhichAccount());
        pairArr[9] = TuplesKt.to("page_name", c0ns5EV.Zk1().getPageName());
        pairArr[10] = TuplesKt.to("temp_id", c0ns5EV.Zk1().getTempId());
        pairArr[11] = TuplesKt.to("entrance_info", strLJ);
        c0ns5EV.initEventContext(pairArr);
    }

    @Override // com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ECShopABSettings.LIZ.getClass();
        if (ECShopABSettings.LJIIJJI()) {
            uH().k.observe(getViewLifecycleOwner(), new AObjectS152S0100000_14(this, 212));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0128, code lost:
    
        if (r3.intValue() == r1) goto L60;
     */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r10, android.view.ViewGroup r11, android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.hybrid.ECStoreHybridTabFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
