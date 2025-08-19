package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter;

import X.AnonymousClass0933;
import X.AnonymousClass0944;
import X.C092P;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS144S0100000_4;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.utils.LongVideoMetaContainer;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class OEpisodePanelPresenter extends LandscapeFragmentBasePresenter {
    public LandscapeFeedItem A;
    public final CompositeDisposable B;
    public AnonymousClass0933 C;
    public FrameLayout u;
    public DmtStatusView v;
    public LinearLayout w;
    public DuxTextView x;
    public DuxTextView y;
    public RecyclerView z;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.B.dispose();
    }

    public final void LLLIL() {
        LinearLayout linearLayout = this.w;
        DmtStatusView dmtStatusView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
            linearLayout = null;
        }
        ViewExtensionsKt.makeGone(linearLayout);
        DmtStatusView dmtStatusView2 = this.v;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            dmtStatusView2 = null;
        }
        ViewExtensionsKt.LJIIIIZZ(dmtStatusView2);
        DmtStatusView dmtStatusView3 = this.v;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            dmtStatusView = dmtStatusView3;
        }
        dmtStatusView.showError(false);
    }

    public final void hideLoading() {
        LinearLayout linearLayout = this.w;
        DmtStatusView dmtStatusView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
            linearLayout = null;
        }
        ViewExtensionsKt.LJIIIIZZ(linearLayout);
        DmtStatusView dmtStatusView2 = this.v;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            dmtStatusView2 = null;
        }
        ViewExtensionsKt.makeGone(dmtStatusView2);
        DmtStatusView dmtStatusView3 = this.v;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            dmtStatusView = dmtStatusView3;
        }
        dmtStatusView.reset();
    }

    public final void LLLIILIL() {
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str;
        if (LLJZ().D.getValue() != null) {
            return;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DuxToast.showText(getQContext().context(), R.string.__res_0x7f11555e);
            return;
        }
        DmtStatusView dmtStatusView = this.v;
        LinearLayout linearLayout = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            dmtStatusView = null;
        }
        dmtStatusView.showLoading();
        LinearLayout linearLayout2 = this.w;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
        } else {
            linearLayout = linearLayout2;
        }
        ViewExtensionsKt.makeGone(linearLayout);
        LandscapeFeedItem landscapeFeedItem = this.A;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str = albumInfoStruct.albumId) != null) {
            AnonymousClass0944 anonymousClass0944LIZJ = C092P.LIZJ(str);
            if (anonymousClass0944LIZJ != null) {
                LLJZ().D.postValue(anonymousClass0944LIZJ);
                hideLoading();
            } else {
                Disposable disposableLIZ = LongVideoMetaContainer.LIZ(this.A, LLJZ().v1, new ALambdaS130S1100000_4(this, str, 26), new ALambdaS888S0100000_4(this, 338));
                if (disposableLIZ != null) {
                    this.B.add(disposableLIZ);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OEpisodePanelPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.B = new CompositeDisposable();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Intrinsics.checkNotNullParameter(view, "view");
        DmtStatusView dmtStatusView = null;
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        this.A = landscapeFeedItem;
        View view2 = getView();
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) view2;
        this.u = frameLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            frameLayout = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.x = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout frameLayout2 = this.u;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            frameLayout2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id._0ob_res_0x7f0aada7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.y = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        FrameLayout frameLayout3 = this.u;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            frameLayout3 = null;
        }
        this.z = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.s26);
        FrameLayout frameLayout4 = this.u;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            frameLayout4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout4, new ACListenerS16S0200000_2(frameLayout4, this, 745));
        FrameLayout frameLayout5 = this.u;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            frameLayout5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout5, R.id.content_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.w = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        FrameLayout frameLayout6 = this.u;
        if (frameLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            frameLayout6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout6, R.id.loading_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.v = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getQContext().context());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getQContext().context());
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3075));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        FrameLayout frameLayout7 = this.u;
        if (frameLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            frameLayout7 = null;
        }
        frameLayout7.setClickable(true);
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        DmtStatusView dmtStatusView2 = this.v;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            dmtStatusView = dmtStatusView2;
        }
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        LLLIILIL();
        LLJZ().D.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 100));
        LLJZ().C.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 101));
        LLJLLL().x.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 102));
        LLJZ().f11116X.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 103));
    }
}
