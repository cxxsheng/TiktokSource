package com.bytedance.android.window.shop.search.presenter;

import X.C598810NTw;
import X.C608470Nn0;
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
import com.bytedance.android.ec.core.utils.CStatusBarUtils;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.window.shop.search.activity.ECWindowSearchActivity;
import com.bytedance.android.window.shop.search.router.ECWindowSearchParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class WindowSearchResultTopBarPresenter extends QPresenter {
    public final Fragment a;
    public final Lazy b;

    public final C598810NTw T() {
        return (C598810NTw) this.b.getValue();
    }

    public final void U() {
        String queryParameter;
        String queryParameter2;
        T().Yk1().setSearchKeyword("");
        Intent intent = new Intent(getQContext().context(), (Class<?>) ECWindowSearchActivity.class);
        ECWindowSearchParam eCWindowSearchParamYk1 = T().Yk1();
        Intrinsics.checkNotNull(eCWindowSearchParamYk1, "null cannot be cast to non-null type java.io.Serializable");
        intent.putExtra("search_param", eCWindowSearchParamYk1);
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
        C608470Nn0.LJFF(intent, queryParameter, StringExtensionsKt.toJSONObjectOrNull(queryParameter2));
        ContextCompat.startActivity(getQContext().context(), intent, null);
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(getQContext().context());
        if (activityFindActivity != null) {
            activityFindActivity.finish();
        }
    }

    public WindowSearchResultTopBarPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 142));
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.eh__res_0x7f0a21b6), new ACListenerS40S0100000_2(this, 973));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.eh7);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 974));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.eh6);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 176));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.eh__res_0x7f0a21b5);
        textView.setText(T().Yk1().getSearchKeyword());
        T().c.putExtra("sug_enter_type", 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 975));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.status_bar);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            CStatusBarUtils.Companion.adjustStatusBar(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
    }
}
