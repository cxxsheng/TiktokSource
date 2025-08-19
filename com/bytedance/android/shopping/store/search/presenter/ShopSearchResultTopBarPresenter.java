package com.bytedance.android.shopping.store.search.presenter;

import X.C0NYP;
import X.C598790NTu;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.CStatusBarUtils;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.store.search.activity.ECShopSearchActivity;
import com.bytedance.android.shopping.store.search.router.ECShopSearchParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ShopSearchResultTopBarPresenter extends QPresenter {
    public final Fragment a;
    public final Lazy b;

    public final C598790NTu T() {
        return (C598790NTu) this.b.getValue();
    }

    public final void U() {
        String queryParameter;
        String queryParameter2;
        T().Yk1().setSearchKeyword("");
        Intent intent = new Intent(getQContext().context(), (Class<?>) ECShopSearchActivity.class);
        ECShopSearchParam eCShopSearchParamYk1 = T().Yk1();
        Intrinsics.checkNotNull(eCShopSearchParamYk1, "null cannot be cast to non-null type java.io.Serializable");
        intent.putExtra("search_param", eCShopSearchParamYk1);
        Uri uri = T().e;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("entrance_info");
        } else {
            queryParameter = null;
        }
        Uri uri2 = T().e;
        if (uri2 != null) {
            queryParameter2 = uri2.getQueryParameter("ec_shop_inner_info");
        } else {
            queryParameter2 = null;
        }
        C0NYP.LJI(intent, queryParameter, StringExtensionsKt.toJSONObjectOrNull(queryParameter2));
        ContextCompat.startActivity(getQContext().context(), intent, null);
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(getQContext().context());
        if (activityFindActivity != null) {
            activityFindActivity.finish();
        }
    }

    public ShopSearchResultTopBarPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 133));
    }

    public final void V(int i) {
        T().getClass();
        T().c.putExtra("sug_gap_time", SystemClock.elapsedRealtime() - T().b);
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(getQContext().context());
        if (activityFindActivity != null) {
            activityFindActivity.setResult(i, T().c);
        }
        Activity activityFindActivity2 = ECUIExtensionsKt.findActivity(getQContext().context());
        if (activityFindActivity2 != null) {
            activityFindActivity2.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.eh__res_0x7f0a21b6), new ACListenerS40S0100000_2(this, 924));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.eh7);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 925));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.eh6);
        if (!ECAppInfoService.INSTANCE.isSaas()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            C598790NTu c598790NTuT = T();
            PageFinder pageFinderVia = PageFinder.via(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            c598790NTuT.doAnyEventActionWithBtm("a1.b7881.c59185.d28713", pageFinderVia, "photo_search_icon_show", MapsKt__MapsKt.mapOf(TuplesKt.to("entrance_info", T().Yk1().getEntranceInfo()), TuplesKt.to("current_page", "shop_search_page")), new Pair[0]);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 166));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.eh__res_0x7f0a21b5);
        textView.setText(T().Yk1().getSearchKeyword());
        T().c.putExtra("sug_enter_type", 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 926));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.status_bar);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            CStatusBarUtils.Companion.adjustStatusBar(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
    }
}
