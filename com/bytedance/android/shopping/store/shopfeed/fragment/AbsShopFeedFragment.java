package com.bytedance.android.shopping.store.shopfeed.fragment;

import X.C0NO8;
import X.C0NSV;
import X.C0NTU;
import X.C1AJW;
import X.C598470NSo;
import X.C613810Nvc;
import X.C851740XMr;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.paging.LivePagedListBuilder;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.store.shopfeed.ShopFeedParam;
import com.bytedance.android.shopping.store.shopfeed.list.ShopFeedLynxCardDataSource;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.ttm.player.MediaPlayer;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes7.dex */
public abstract class AbsShopFeedFragment extends Fragment implements QViewModelOwner, SceneInterface {
    public final QUIManager c = new QUIManager();
    public final Lazy d = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C613810Nvc.class), new ALambdaS845S0100000_14(new ALambdaS845S0100000_14((Fragment) this, 512), (Function0<Unit>) MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID), new ALambdaS845S0100000_14(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));

    public String getSceneFullName() {
        return "com/bytedance/android/shopping/store/shopfeed/fragment/AbsShopFeedFragment";
    }

    public String getSceneSimpleName() {
        return "AbsShopFeedFragment";
    }

    public abstract int uV();

    public abstract String vV();

    public abstract Class<? extends QUIModule> wV();

    public abstract QUIModule xV(View view);

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        this.c.unbind(wV());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
        C851740XMr.LJI(activity);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        Serializable serializable;
        ShopFeedParam shopFeedParam;
        Long lValueOf;
        Integer tabType;
        String secShopId;
        String paginationParams;
        int preloadNum;
        super.onCreate(bundle);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        String strVV = vV();
        Bundle arguments = getArguments();
        String paginationParams2 = null;
        if (arguments != null) {
            string = arguments.getString("source_btm_token");
        } else {
            string = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, strVV, string);
        C613810Nvc c613810Nvc = (C613810Nvc) this.d.getValue();
        Bundle arguments2 = getArguments();
        c613810Nvc.getClass();
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("shop_feed_param");
        } else {
            serializable = null;
        }
        if (serializable instanceof ShopFeedParam) {
            shopFeedParam = (ShopFeedParam) serializable;
        } else {
            shopFeedParam = null;
        }
        c613810Nvc.c = shopFeedParam;
        if (arguments2 != null) {
            lValueOf = Long.valueOf(arguments2.getLong("router_start_time", 0L));
        } else {
            lValueOf = null;
        }
        c613810Nvc.d = lValueOf;
        C0NSV c0nsv = c613810Nvc.f;
        ShopFeedParam shopFeedParam2 = c613810Nvc.c;
        if (shopFeedParam2 != null) {
            tabType = shopFeedParam2.getTabType();
        } else {
            tabType = null;
        }
        c0nsv.LIZIZ = tabType;
        ShopFeedParam shopFeedParam3 = c613810Nvc.c;
        if (shopFeedParam3 == null || (secShopId = shopFeedParam3.getSecShopId()) == null) {
            secShopId = "";
        }
        c0nsv.LIZJ = secShopId;
        ShopFeedParam shopFeedParam4 = c613810Nvc.c;
        if (shopFeedParam4 != null) {
            paginationParams = shopFeedParam4.getPaginationParams();
        } else {
            paginationParams = null;
        }
        c0nsv.LIZLLL = paginationParams;
        C598470NSo c598470NSo = new C598470NSo(c613810Nvc, c613810Nvc.c, c613810Nvc.f, c613810Nvc.e);
        C0NTU c0ntu = new C0NTU();
        c0ntu.LIZIZ(5);
        c0ntu.LIZJ = 5;
        ShopFeedParam shopFeedParam5 = c613810Nvc.c;
        if (shopFeedParam5 != null) {
            preloadNum = shopFeedParam5.getPreloadNum();
        } else {
            preloadNum = 2;
        }
        c0ntu.LIZIZ = preloadNum;
        c0ntu.LIZLLL = false;
        C1AJW c1ajwLIZ = c0ntu.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1ajwLIZ, "build(...)");
        c613810Nvc.h = new LivePagedListBuilder(c598470NSo, c1ajwLIZ).LIZ();
        c613810Nvc.g = c598470NSo;
        C0NSV c0nsv2 = c613810Nvc.f;
        c0nsv2.LIZ = true;
        ShopFeedParam shopFeedParam6 = c613810Nvc.c;
        if (shopFeedParam6 != null) {
            paginationParams2 = shopFeedParam6.getPaginationParams();
        }
        c0nsv2.LIZLLL = paginationParams2;
        C598470NSo c598470NSo2 = c613810Nvc.g;
        if (c598470NSo2 != null) {
            c598470NSo2.LIZLLL.clearDisposable();
            ShopFeedLynxCardDataSource value = c598470NSo2.LJ.getValue();
            if (value != null) {
                value.LJFF();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c.bind(wV(), null);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        View viewInflate = PluginResourcesKt.inflate(contextRequireContext, R.layout.__res_0x7f0d0e45, null, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g3p);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(uV());
        }
        QUIManager qUIManager = this.c;
        QUIModule qUIModuleXV = xV(viewInflate);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        C0NO8.LIZ(qUIManager, qUIModuleXV, contextRequireContext2, this);
        return this.c.rootView();
    }
}
