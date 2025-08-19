package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter;

import X.C0Z8X;
import X.C1203130hIy;
import X.C1205140hMD;
import X.C1206230hNy;
import X.C901220ZGz;
import X.InterfaceC1204180hKf;
import X.InterfaceC1206070hNi;
import Y.ACListenerS39S0200000_26;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.QueryCardRootLayout;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryCardState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.viewmodule.QueryBindingStateViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class QuerySelectIconPresenter extends BaseQueryCardPresenter {
    public final boolean g;
    public ImageView h;
    public ImageView i;
    public QueryCardRootLayout j;
    public ViewGroup k;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 631));

    /* renamed from: m, reason: collision with root package name */
    public boolean f12023m;

    public QuerySelectIconPresenter(boolean z) {
        this.g = z;
    }

    public final boolean Z(SearchAiQueryData searchAiQueryData) {
        AiQueryCardState aiQueryCardStateLJJIL;
        C1205140hMD c1205140hMDLJJJJIZL;
        InterfaceC1204180hKf interfaceC1204180hKfLJIIL;
        InterfaceC1206070hNi interfaceC1206070hNiV = V();
        if (interfaceC1206070hNiV != null) {
            aiQueryCardStateLJJIL = interfaceC1206070hNiV.LJJIL();
        } else {
            aiQueryCardStateLJJIL = null;
        }
        if (aiQueryCardStateLJJIL != AiQueryCardState.SUCCESS) {
            return false;
        }
        InterfaceC1206070hNi interfaceC1206070hNiV2 = V();
        if (interfaceC1206070hNiV2 != null && (c1205140hMDLJJJJIZL = interfaceC1206070hNiV2.LJJJJIZL()) != null && (interfaceC1204180hKfLJIIL = c1205140hMDLJJJJIZL.LJIIL()) != null) {
            return interfaceC1204180hKfLJIIL.z0(searchAiQueryData);
        }
        return true;
    }

    public final void a0(SearchAiQueryData searchAiQueryData) {
        Context context;
        int i;
        int i2;
        ImageView imageView = this.h;
        if (imageView != null) {
            context = imageView.getContext();
        } else {
            context = null;
        }
        if (C0Z8X.LIZ(context)) {
            i = R.drawable.__res_0x7f085557;
            i2 = R.drawable.__res_0x7f08555f;
        } else {
            i = R.drawable.__res_0x7f085556;
            i2 = R.drawable.__res_0x7f08555e;
        }
        if (!Z(searchAiQueryData)) {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                imageView2.setImageResource(i);
            }
            ImageView imageView3 = this.i;
            if (imageView3 != null) {
                imageView3.setImageResource(i);
                return;
            }
            return;
        }
        if (searchAiQueryData.isSelected()) {
            ImageView imageView4 = this.h;
            if (imageView4 != null) {
                imageView4.setImageResource(R.drawable.__res_0x7f08555d);
            }
            ImageView imageView5 = this.i;
            if (imageView5 != null) {
                imageView5.setImageResource(R.drawable.__res_0x7f08555d);
                return;
            }
            return;
        }
        ImageView imageView6 = this.h;
        if (imageView6 != null) {
            imageView6.setImageResource(i2);
        }
        ImageView imageView7 = this.i;
        if (imageView7 == null) {
            return;
        }
        imageView7.setImageResource(i2);
    }

    public final void b0(boolean z) {
        C1206230hNy c1206230hNy;
        if (z) {
            if (this.g && (c1206230hNy = (C1206230hNy) this.c.getValue()) != null && c1206230hNy.a) {
                ImageView imageView = this.i;
                if (imageView != null) {
                    ViewExtensionsKt.LJIIIIZZ(imageView);
                }
                ImageView imageView2 = this.h;
                if (imageView2 != null) {
                    ViewExtensionsKt.makeGone(imageView2);
                    return;
                }
                return;
            }
            ImageView imageView3 = this.i;
            if (imageView3 != null) {
                ViewExtensionsKt.makeGone(imageView3);
            }
            ImageView imageView4 = this.h;
            if (imageView4 == null) {
                return;
            }
            ViewExtensionsKt.LJIIIIZZ(imageView4);
            return;
        }
        ImageView imageView5 = this.h;
        if (imageView5 != null) {
            ViewExtensionsKt.makeGone(imageView5);
        }
        ImageView imageView6 = this.i;
        if (imageView6 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(imageView6);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.BaseQueryCardPresenter
    public final void Y(QueryBindingStateViewModel.BindStat data) {
        SearchAiQueryData searchAiQueryDataU;
        ImageView imageView;
        C1203130hIy c1203130hIy;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data == QueryBindingStateViewModel.BindStat.ON_BIND && (searchAiQueryDataU = U()) != null) {
            View view = getView();
            Intrinsics.checkNotNullParameter(view, "view");
            this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.abi);
            this.j = (QueryCardRootLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w28);
            this.k = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w2__res_0x7f0a96b8);
            this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.abh);
            if (!C901220ZGz.LIZ) {
                C1203130hIy c1203130hIy2 = (C1203130hIy) this.l.getValue();
                if (c1203130hIy2 != null && c1203130hIy2.Zk1() && (c1203130hIy = (C1203130hIy) this.l.getValue()) != null) {
                    c1203130hIy.Yk1(null, false);
                }
                b0(false);
                QueryCardRootLayout queryCardRootLayout = this.j;
                if (queryCardRootLayout != null) {
                    queryCardRootLayout.setInterceptTouchEvent(false);
                    return;
                }
                return;
            }
            C1203130hIy c1203130hIy3 = (C1203130hIy) this.l.getValue();
            if (c1203130hIy3 != null && c1203130hIy3.Zk1()) {
                b0(true);
                a0(searchAiQueryDataU);
                QueryCardRootLayout queryCardRootLayout2 = this.j;
                if (queryCardRootLayout2 != null) {
                    queryCardRootLayout2.setInterceptTouchEvent(true);
                }
                QueryCardRootLayout queryCardRootLayout3 = this.j;
                if (queryCardRootLayout3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(queryCardRootLayout3, new ACListenerS39S0200000_26(this, searchAiQueryDataU, 21));
                }
            } else {
                b0(false);
                QueryCardRootLayout queryCardRootLayout4 = this.j;
                if (queryCardRootLayout4 != null) {
                    queryCardRootLayout4.setInterceptTouchEvent(false);
                }
                QueryCardRootLayout queryCardRootLayout5 = this.j;
                if (queryCardRootLayout5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(queryCardRootLayout5, null);
                }
            }
            if (this.f12023m != searchAiQueryDataU.isSelected() && (imageView = this.h) != null) {
                TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0hNp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        QueryBindingStateViewModel queryBindingStateViewModelW = this.a.W();
                        if (queryBindingStateViewModelW != null) {
                            QueryBindingStateViewModel.BindStat newState = QueryBindingStateViewModel.BindStat.REFRESH_SELECT_TEXT_SIZE;
                            Intrinsics.checkNotNullParameter(newState, "newState");
                            queryBindingStateViewModelW.e.setValue(newState);
                        }
                    }
                });
            }
            this.f12023m = searchAiQueryDataU.isSelected();
        }
    }
}
