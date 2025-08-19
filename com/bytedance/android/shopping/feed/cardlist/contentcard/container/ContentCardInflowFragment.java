package com.bytedance.android.shopping.feed.cardlist.contentcard.container;

import X.C05E2;
import X.C05E3;
import X.C0DOW;
import X.C0DP0;
import X.C0DP4;
import X.C0DP5;
import X.C0DPA;
import X.C1392605Qj;
import X.C342570DOi;
import X.C342650DOq;
import X.InterfaceC342590DOk;
import Y.ACListenerS44S0100000_7;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.feed.cardlist.contentcard.model.ContentCardInflowInitParams;
import com.bytedance.android.shopping.feed.cardlist.framework.base.BaseInflowCardListContainer;
import com.bytedance.android.shopping.feed.cardlist.framework.model.InflowCardListResponse;
import com.bytedance.android.ui.ec.widget.loading.ECDuxLoadingAnimationView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ContentCardInflowFragment extends DialogFragment implements SceneInterface {
    public View backgroundView;
    public FrameLayout cardListContainer;
    public ECDuxLoadingAnimationView firstLoadAnimView;
    public TextView firstLoadErrorText;
    public C0DP0 inflowContainer;
    public ContentCardInflowInitParams initParams;
    public View rootView;
    public String sourceBtmToken;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/feed/cardlist/contentcard/container/ContentCardInflowFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ContentCardInflowFragment";
    }

    public final ContentCardInflowInitParams getInitParams$ec_biz_inner_flow_impl_release() {
        return this.initParams;
    }

    public final String getSourceBtmToken$ec_biz_inner_flow_impl_release() {
        return this.sourceBtmToken;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        C0DP0 c0dp0 = this.inflowContainer;
        if (c0dp0 != null) {
            Iterator it = ((ArrayList) c0dp0.LIZLLL).iterator();
            while (it.hasNext()) {
                ((C0DOW) it.next()).onDestroy();
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window2;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setLayout(-1, -1);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
    }

    public final void setInitParams$ec_biz_inner_flow_impl_release(ContentCardInflowInitParams contentCardInflowInitParams) {
        this.initParams = contentCardInflowInitParams;
    }

    public final void setSourceBtmToken$ec_biz_inner_flow_impl_release(String str) {
        this.sourceBtmToken = str;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b0438.c0.d0", this.sourceBtmToken);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.requestFeature(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 256);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 512);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            WindowCompat.setDecorFitsSystemWindows(window, false);
        }
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.0DOl] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0DOg] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0DP0, com.bytedance.android.shopping.feed.cardlist.framework.base.BaseInflowCardListContainer] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0DOt] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0DOh] */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View view2;
        ViewGroup viewGroup;
        final Integer numValueOf;
        final InflowCardListResponse inflowCardListResponseLIZJ;
        RecyclerView recyclerView;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ContentCardInflowInitParams contentCardInflowInitParams = this.initParams;
        if (contentCardInflowInitParams != null) {
            int iIntValue = Integer.valueOf(((Number) contentCardInflowInitParams.LJ.getValue()).intValue()).intValue();
            View view3 = this.backgroundView;
            if (view3 != null) {
                view3.setBackgroundColor(iIntValue);
            }
        }
        ?? r10 = new C0DPA() { // from class: X.0DOl
            @Override // X.C0DPA
            public final void close() {
                this.LIZ.dismissAllowingStateLoss();
            }
        };
        TextView textView = this.firstLoadErrorText;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS44S0100000_7(this, 28));
        }
        final ?? r3 = new InterfaceC342590DOk() { // from class: X.0DOg
            @Override // X.InterfaceC342590DOk
            public final void E2() {
                C0DP0 c0dp0 = this.LIZ.inflowContainer;
                if (c0dp0 != null) {
                    c0dp0.LIZIZ().f.LLLLIL();
                }
            }

            @Override // X.InterfaceC342590DOk
            public final void LIZ() {
                ECDuxLoadingAnimationView eCDuxLoadingAnimationView = this.LIZ.firstLoadAnimView;
                if (eCDuxLoadingAnimationView != null) {
                    eCDuxLoadingAnimationView.setVisibility(0);
                }
                TextView textView2 = this.LIZ.firstLoadErrorText;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            }

            @Override // X.InterfaceC342590DOk
            public final void LIZIZ() {
                TextView textView2 = this.LIZ.firstLoadErrorText;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                ECDuxLoadingAnimationView eCDuxLoadingAnimationView = this.LIZ.firstLoadAnimView;
                if (eCDuxLoadingAnimationView != null) {
                    eCDuxLoadingAnimationView.setVisibility(8);
                }
            }

            @Override // X.InterfaceC342590DOk
            public final void onLoadingMore() {
                C0DP0 c0dp0 = this.LIZ.inflowContainer;
                if (c0dp0 != null) {
                    c0dp0.LIZIZ().f.showLoadMoreLoading();
                }
            }

            @Override // X.InterfaceC342590DOk
            public final void onLoadSuccess() {
                TextView textView2 = this.LIZ.firstLoadErrorText;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                ECDuxLoadingAnimationView eCDuxLoadingAnimationView = this.LIZ.firstLoadAnimView;
                if (eCDuxLoadingAnimationView != null) {
                    eCDuxLoadingAnimationView.setVisibility(8);
                }
                C0DP0 c0dp0 = this.LIZ.inflowContainer;
                if (c0dp0 != null) {
                    c0dp0.LIZIZ().f.resetLoadMoreState();
                }
            }
        };
        final Context context = getContext();
        if (context != null && (view2 = this.rootView) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jm)) != null) {
            ContentCardInflowInitParams contentCardInflowInitParams2 = this.initParams;
            final Map<String, String> mapLIZIZ = null;
            if (contentCardInflowInitParams2 != null) {
                numValueOf = Integer.valueOf(((Number) contentCardInflowInitParams2.LJ.getValue()).intValue());
            } else {
                numValueOf = null;
            }
            ?? r6 = new C0DP5<C342650DOq>(context, this, numValueOf) { // from class: X.0DOt
                public final Context LIZ;
                public final LifecycleOwner LIZIZ;
                public final Integer LIZJ;

                @Override // X.C0DP5
                public final C0DP1 LIZ(C342740DOz host) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    return new C342650DOq(host, this.LIZ, this.LIZJ, this.LIZIZ);
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
                    this.LIZ = context;
                    this.LIZIZ = this;
                    this.LIZJ = numValueOf;
                }
            };
            ContentCardInflowInitParams contentCardInflowInitParams3 = this.initParams;
            if (contentCardInflowInitParams3 != null) {
                inflowCardListResponseLIZJ = contentCardInflowInitParams3.LIZJ();
            } else {
                inflowCardListResponseLIZJ = null;
            }
            ContentCardInflowInitParams contentCardInflowInitParams4 = this.initParams;
            if (contentCardInflowInitParams4 != null) {
                mapLIZIZ = contentCardInflowInitParams4.LIZIZ();
            }
            ?? r5 = new BaseInflowCardListContainer<C342570DOi, C342650DOq>(r6, new C0DP4<C342570DOi>(inflowCardListResponseLIZJ, mapLIZIZ, r3) { // from class: X.0DOh
                public final InflowCardListResponse LIZ;
                public final Map<String, String> LIZIZ;
                public final InterfaceC342590DOk LIZJ;

                @Override // X.C0DP4
                public final InterfaceC342610DOm LIZ(C342740DOz host) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    return new C342570DOi(host, this.LIZ, this.LIZIZ, this.LIZJ);
                }

                {
                    Intrinsics.checkNotNullParameter(r3, "loadListener");
                    this.LIZ = inflowCardListResponseLIZJ;
                    this.LIZIZ = mapLIZIZ;
                    this.LIZJ = r3;
                }
            }, CollectionsKt__CollectionsKt.listOf((Object[]) new C05E3[]{new C1392605Qj(), new C05E2()}), viewGroup, r10) { // from class: X.0DP0
                public final ViewGroup LJIIIIZZ;
                public final C0DPA LJIIIZ;

                @Override // com.bytedance.android.shopping.feed.cardlist.framework.base.BaseInflowCardListContainer
                public final ViewGroup LIZJ() {
                    return this.LJIIIIZZ;
                }

                @Override // com.bytedance.android.shopping.feed.cardlist.framework.base.BaseInflowCardListContainer
                public final void LJFF() {
                    this.LJIIIZ.close();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(r6, dataSourceFactory, widgetFactories);
                    Intrinsics.checkNotNullParameter(r6, "uiDelegateFactory");
                    Intrinsics.checkNotNullParameter(dataSourceFactory, "dataSourceFactory");
                    Intrinsics.checkNotNullParameter(widgetFactories, "widgetFactories");
                    Intrinsics.checkNotNullParameter(viewGroup, "widgetContainer");
                    Intrinsics.checkNotNullParameter(r10, "hostAbility");
                    this.LJIIIIZZ = viewGroup;
                    this.LJIIIZ = r10;
                }
            };
            this.inflowContainer = r5;
            r5.LIZLLL();
            C0DP0 c0dp0 = this.inflowContainer;
            if (c0dp0 != null) {
                c0dp0.LJ();
            }
            C0DP0 c0dp02 = this.inflowContainer;
            if (c0dp02 != null && (recyclerView = c0dp02.LIZIZ().e) != null && (frameLayout = this.cardListContainer) != null) {
                frameLayout.addView(recyclerView, new ViewGroup.LayoutParams(-1, -1));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0d98, viewGroup, false);
        this.rootView = viewInflate;
        this.backgroundView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ey2);
        this.cardListContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c5i);
        this.firstLoadAnimView = (ECDuxLoadingAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ir__res_0x7f0a3c64);
        this.firstLoadErrorText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.pv3);
        return viewInflate;
    }
}
