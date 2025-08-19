package com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.page;

import X.AbstractC1023460cdB;
import X.C05KP;
import X.C0LML;
import X.C1005930cAu;
import X.C1012910cMA;
import X.C1027390cjW;
import X.C1065310dig;
import X.C1067650dmS;
import X.C1384070m0o;
import X.C140Z;
import X.C149I;
import X.C149U;
import X.C1679360th5;
import X.C1679660thZ;
import X.C1690660tzJ;
import X.C1994307ko;
import X.C202600149b;
import X.C562730LvQ;
import X.C822060W6n;
import X.InterfaceC1403770mWa;
import X.InterfaceC994480bsR;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS28S0100000_40;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.player.ECVideoPlayState;
import com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.host.feed.IFeedPageInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.page.model.KolFeedModel;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.page.model.KolFeedVideoViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.widget.KolCustomRecyclerView;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.model.KolVideoParamsV2;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class KolFeedFragment extends C140Z<C1005930cAu> implements LazyFragmentPagerAdapter.Laziable, InterfaceC994480bsR, IFeedPageInterface {
    public static final /* synthetic */ int G = 0;
    public C149I A;
    public KolFeedVideoViewModel B;
    public Aweme C;
    public final CleanModeCommand D;
    public float E;
    public ECVideoPlayState F;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(98));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(411));
    public KolVideoParamsV2 x;
    public C0LML y;
    public FrameLayout z;

    @Override // X.InterfaceC994480bsR
    public final String f1() {
        return "head_kol_video_page";
    }

    @Override // X.C1B2O
    public final String getEnterFrom() {
        return "head_kol_video_page";
    }

    @Override // X.C1B2O, X.C1BKF
    public final String getEventType() {
        return "head_kol_video_page";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/eckolvideo/head/page/KolFeedFragment";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "KolFeedFragment";
    }

    @Override // X.InterfaceC1700890uFo
    public final void onHide() {
    }

    @Override // X.C140Z
    public final BaseListPresenter GV() {
        return RV();
    }

    public final C1005930cAu RV() {
        return (C1005930cAu) this.w.getValue();
    }

    public final C1679360th5 SV() {
        return (C1679360th5) this.v.getValue();
    }

    @Override // X.InterfaceC1681770tky
    public final IFeedViewHolder getViewHolder() {
        return SV().getCurFeedViewHolder();
    }

    @Override // X.InterfaceC928370a9o
    public final void onLoadMore() {
        RV().b = false;
        TV();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        handlePageResume(false);
        SV().setUserVisibleHint(false);
    }

    @Override // X.C140Z
    public final boolean NV() {
        RV().b = true;
        TV();
        return RV().isLoading();
    }

    public final void TV() {
        RV().sendRequest(4);
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        IVideoPlayStateUpdateService iVideoPlayStateUpdateService;
        super.onDestroy();
        EventBusWrapper.unregister(this);
        ECVideoPlayState eCVideoPlayState = this.F;
        if (eCVideoPlayState != null && (iVideoPlayStateUpdateService = (IVideoPlayStateUpdateService) ECSdk.INSTANCE.getService(IVideoPlayStateUpdateService.class)) != null) {
            iVideoPlayStateUpdateService.updateVideoPlayState(eCVideoPlayState);
        }
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        SV().onDestroyView();
        RV().unBindView();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        setUserVisibleHint(true);
        SV().setUserVisibleHint(true);
        handlePageResume(true);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, SV());
        return sparseArrayRegisterComponents;
    }

    public KolFeedFragment() {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "clean_for_kol_page");
        cleanModeCommand.LJFF = false;
        this.D = cleanModeCommand;
        this.E = -1.0f;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        String aid;
        C1679360th5 c1679360th5SV = SV();
        c1679360th5SV.getFeedContext();
        boolean zLJIJJ = c1679360th5SV.feedPlayerContext().LJIJJ();
        C1679360th5 c1679360th5SV2 = SV();
        c1679360th5SV2.getFeedContext();
        long jLJFF = c1679360th5SV2.feedPlayerContext().LJFF();
        Aweme currentAweme = SV().getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        this.F = new ECVideoPlayState(zLJIJJ, jLJFF, aid);
        super.onPause();
    }

    public final void UV(boolean z) {
        CleanModeCommand cleanModeCommandLJ;
        ICleanModeService iCleanModeServiceLJJIIJZLJL = CleanModeServiceImpl.LJJIIJZLJL();
        if (z) {
            cleanModeCommandLJ = this.D;
        } else {
            cleanModeCommandLJ = this.D.LJ();
        }
        iCleanModeServiceLJJIIJZLJL.toggleCleanMode(this, "head_kol_video_page", cleanModeCommandLJ);
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        EventBusWrapper.post(new C1679660thZ(2, SV().getCurrentAweme(), SV()));
        EventBusWrapper.post(new C1384070m0o(2, SV().getCurrentAweme()));
        SV().handlePageStop(z);
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            SV().handlePauseP(c1690660tzJ);
        } else {
            C822060W6n.LIZ(KolFeedFragment.class.getSimpleName());
            SV().handlePauseP(c1690660tzJ);
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            SV().handleResumeP(c1690660tzJ);
        } else {
            C822060W6n.LIZIZ(KolFeedFragment.class.getSimpleName());
            SV().handleResumeP(c1690660tzJ);
        }
    }

    @Subscribe
    public final void onFollowEvent(FollowStatus followStatus) {
        if (followStatus == null) {
            return;
        }
        final String uid = followStatus.getUserId();
        final boolean z = true;
        if (followStatus.getFollowStatus() != 1) {
            z = false;
        }
        final C149I c149i = this.A;
        if (c149i != null) {
            Intrinsics.checkNotNull(uid);
            Intrinsics.checkNotNullParameter(uid, "uid");
            TimonTransmit.android_view_View_post(c149i.LIZ, new Runnable() { // from class: X.149J
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C202603149e c202603149e;
                    C202601149c c202601149c;
                    C202600149b c202600149b = c149i.LJFF;
                    if (c202600149b != null) {
                        String uid2 = uid;
                        boolean z2 = z;
                        Intrinsics.checkNotNullParameter(uid2, "uid");
                        Iterator<InterfaceC202605149g> it = c202600149b.c.iterator();
                        int i = 0;
                        while (it.hasNext()) {
                            InterfaceC202605149g next = it.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            InterfaceC202605149g interfaceC202605149g = next;
                            if ((interfaceC202605149g instanceof C202603149e) && (c202603149e = (C202603149e) interfaceC202605149g) != null && Intrinsics.areEqual(uid2, c202603149e.LJIIIZ)) {
                                c202603149e.LJIIL = z2;
                                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = c202600149b.b.findViewHolderForAdapterPosition(i);
                                if ((viewHolderFindViewHolderForAdapterPosition instanceof C202601149c) && (c202601149c = (C202601149c) viewHolderFindViewHolderForAdapterPosition) != null) {
                                    if (z2) {
                                        TextView textView = c202601149c.g;
                                        if (textView != null) {
                                            textView.setVisibility(0);
                                            return;
                                        }
                                        return;
                                    }
                                    TextView textView2 = c202601149c.g;
                                    if (textView2 == null) {
                                        return;
                                    }
                                    textView2.setVisibility(8);
                                    return;
                                }
                                return;
                            }
                            i = i2;
                        }
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.shopping.api.host.feed.IFeedPageInterface
    public final void onVisibilityChanged(boolean z) {
        if (z && this.C != null) {
            SV().feedPlayerContext().LJJIL(this.C);
            this.C = null;
            return;
        }
        Aweme currentAweme = SV().getCurrentAweme();
        if (currentAweme == null) {
            return;
        }
        SV().feedPlayerContext().LJJIJIL(currentAweme, true);
        this.C = currentAweme;
    }

    @Override // X.C140Z
    public final DmtStatusView EV(Context context) {
        if (context != null) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
            builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf));
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f11b489);
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 1642));
            builder.needLimitedRefreshWhenFestival();
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            builderCreateDefaultBuilder.setColorMode(1);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
            DmtStatusView dmtStatusView = new DmtStatusView(context);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            dmtStatusView.setUseScreenHeight(context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
            dmtStatusView.setForceDarkTheme(Boolean.TRUE);
            return dmtStatusView;
        }
        return null;
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        if (getUserVisibleHint() && isViewValid()) {
            super.handlePageResume(z);
            EventBusWrapper.post(new C1679660thZ(1, SV().getCurrentAweme(), SV()));
            EventBusWrapper.post(new C1384070m0o(1, SV().getCurrentAweme()));
            if (z) {
                SV().tryResumePlay();
            } else {
                if (((AbstractC1023460cdB) RV().mModel).isDataEmpty()) {
                    nf(false);
                }
                SV().handlePageResume();
            }
            IFeedViewHolder viewHolder = getViewHolder();
            if (viewHolder != null) {
                viewHolder.onPanelHandlePageResume();
            }
            xV();
        }
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        KolVideoParamsV2 kolVideoParamsV2;
        Iterator<String> itKeys;
        KolFeedVideoViewModel kolFeedVideoViewModel;
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        this.B = (KolFeedVideoViewModel) ViewModelProviders.of(this).get(KolFeedVideoViewModel.class);
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("kol_params");
        }
        if ((serializable instanceof KolVideoParamsV2) && (kolVideoParamsV2 = (KolVideoParamsV2) serializable) != null) {
            String productId = kolVideoParamsV2.getProductId();
            if (productId != null && (kolFeedVideoViewModel = this.B) != null) {
                String pinAwemeId = kolVideoParamsV2.getPinAwemeId();
                String dedupAwemeId = kolVideoParamsV2.getDedupAwemeId();
                kolFeedVideoViewModel.g = productId;
                kolFeedVideoViewModel.h = pinAwemeId;
                kolFeedVideoViewModel.i = dedupAwemeId;
            }
            this.x = kolVideoParamsV2;
            this.E = kolVideoParamsV2.getCurrentPlayProgress();
            KolVideoParamsV2 kolVideoParamsV22 = this.x;
            if (kolVideoParamsV22 != null) {
                C1067650dmS c1067650dmS = new C1067650dmS();
                JSONObject jSONObjectLJ = C1027390cjW.LJ(kolVideoParamsV22.getTracker());
                if (jSONObjectLJ != null && (itKeys = jSONObjectLJ.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (Intrinsics.areEqual("entrance_info", next)) {
                            c1067650dmS.LIZIZ = jSONObjectLJ.optString(next);
                        }
                        Intrinsics.checkNotNull(next);
                        C1067650dmS.LIZ(c1067650dmS, next, jSONObjectLJ.optString(next));
                    }
                }
                C1067650dmS.LIZ(c1067650dmS, "page_name", "kol_video_page");
                C1065310dig.LIZ(activity, c1067650dmS);
                C562730LvQ c562730LvQ = C1994307ko.b;
                FeedParam feedParam = new FeedParam();
                feedParam.setPreviousPage("product_detail");
                c562730LvQ.getClass();
                C562730LvQ.LIZIZ(activity, feedParam);
            }
            final FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: X.149N
                    @Override // androidx.activity.OnBackPressedCallback
                    public final void handleOnBackPressed() {
                        if (this.LIZ.SV().LLLZZ()) {
                            this.LIZ.SV().LLLZLZ();
                        } else {
                            setEnabled(false);
                            activity2.getOnBackPressedDispatcher().onBackPressed();
                        }
                        try {
                            C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.eck.hea5.pag.KolFeedFragment$addOnBackPressedCallback$callback$1", "com_ss_android_ugc_aweme_commerce_sdk_eckolvideo_head_page_KolFeedFragment$addOnBackPressedCallback$callback$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(true);
                    }
                });
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [X.149H] */
    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        LiveData liveData;
        LiveData liveData2;
        LiveData liveData3;
        LiveData liveData4;
        SimpleItemAnimator simpleItemAnimator;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventBusWrapper.register(this);
        final C1679360th5 c1679360th5SV = SV();
        c1679360th5SV.onViewCreated(view, bundle);
        c1679360th5SV.LLLLLLZ(this);
        c1679360th5SV.setCheckLoadMoreListener(this);
        c1679360th5SV.setDeleteItemListener(this);
        c1679360th5SV.g2 = this.x;
        c1679360th5SV.setSeekBar(Boolean.FALSE);
        c1679360th5SV.feedPlayerContext().observer(this, new FeedPlayContextObserver() { // from class: X.0mOa
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_RenderFirstFrame;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                Aweme currentAweme;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                if (this.a.E > 0.0f) {
                    IBaseListFragmentPanel listFragmentPanel = param.getListFragmentPanel();
                    if (listFragmentPanel != null) {
                        currentAweme = listFragmentPanel.getCurrentAweme();
                    } else {
                        currentAweme = null;
                    }
                    c1679360th5SV.feedPlayerContext().seek(currentAweme, this.a.E);
                    this.a.E = -1.0f;
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        });
        C1005930cAu c1005930cAuRV = RV();
        c1005930cAuRV.LJJ(SV());
        c1005930cAuRV.bindModel(new KolFeedModel(this));
        c1005930cAuRV.LJJJJL(SV());
        c1005930cAuRV.a = SV();
        VerticalViewPager viewPager = SV().getViewPager();
        if (viewPager != null) {
            viewPager.LJFF(new ViewPager.OnPageChangeListener() { // from class: X.149M
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    this.a.getClass();
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    C149I c149i = this.a.A;
                    if (c149i != null) {
                        c149i.LIZ(i);
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                    this.a.getClass();
                }
            });
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.o;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setCanTouch(false);
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = this.o;
        if (feedSwipeRefreshLayout2 != null) {
            feedSwipeRefreshLayout2.setEnabled(false);
        }
        RV().b = false;
        RV().sendRequest(1);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_v_res_0x7f0a2cfa);
        this.z = frameLayout;
        if (frameLayout != null) {
            C149I c149i = new C149I(frameLayout, new C149U() { // from class: X.149H
                @Override // X.C149U
                public final void LIZIZ() {
                    this.LIZ.VE();
                }

                @Override // X.C149U
                public final void LIZ(boolean z) {
                    this.LIZ.UV(!z);
                }

                @Override // X.C149U
                public final void LIZJ(int i, C202603149e data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    data.LJIIJJI = true;
                    C149I c149i2 = this.LIZ.A;
                    if (c149i2 != null) {
                        c149i2.LIZ(i);
                    }
                    this.LIZ.SV().setCurrentItem(i, true);
                }
            });
            this.A = c149i;
            Context context = c149i.LIZ.getContext();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0759, c149i.LIZ, true);
            c149i.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xhg);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1_v_res_0x7f0ab804);
            c149i.LIZLLL = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pij);
            c149i.LJ = (KolCustomRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wmh);
            c149i.LJI = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pk1);
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ivp);
            c149i.LJII = viewGroup;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(c149i, 20));
            }
            c149i.LJIIIIZZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.imx);
            c149i.LJIIIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rda);
            c149i.LJIIJ = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._45y_res_0x7f0ac9b3);
            c149i.LJIIL = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bee);
            c149i.LJIILIIL = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bef);
            c149i.LJIILJJIL = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.beg);
            c149i.LJIILL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b9s);
            final KolCustomRecyclerView kolCustomRecyclerView = c149i.LJ;
            if (kolCustomRecyclerView != null) {
                C202600149b c202600149b = new C202600149b(c149i.LIZIZ, kolCustomRecyclerView);
                c149i.LJFF = c202600149b;
                kolCustomRecyclerView.setAdapter(c202600149b);
                RecyclerView.ItemAnimator itemAnimator = kolCustomRecyclerView.getItemAnimator();
                if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                    simpleItemAnimator.setSupportsChangeAnimations(false);
                }
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
                linearLayoutManager.setOrientation(0);
                kolCustomRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Vj
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        int childAdapterPosition = parent.getChildAdapterPosition(view2);
                        if (childAdapterPosition == 0) {
                            outRect.left = C047S.LIZ(12);
                        } else {
                            outRect.left = C047S.LIZ(8);
                        }
                        RecyclerView.Adapter adapter = kolCustomRecyclerView.getAdapter();
                        if (adapter != null && childAdapterPosition + 1 == adapter.getItemCount()) {
                            outRect.right = C047S.LIZ(12);
                        }
                    }
                });
                kolCustomRecyclerView.addOnScrollListener(new ASListenerS28S0100000_40(c149i, 0));
                kolCustomRecyclerView.setLayoutManager(linearLayoutManager);
            }
            LinearLayout linearLayout = c149i.LIZLLL;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(c149i, 21));
            }
            ViewGroup viewGroup2 = c149i.LJIIIZ;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS40S0100000_2(c149i, 22));
            }
        }
        KolFeedVideoViewModel kolFeedVideoViewModel = this.B;
        if (kolFeedVideoViewModel != null && (liveData4 = (LiveData) kolFeedVideoViewModel.a.getValue()) != null) {
            liveData4.observe(this, new C05KP(new ALambdaS924S0100000_40(this, 35)));
        }
        KolFeedVideoViewModel kolFeedVideoViewModel2 = this.B;
        if (kolFeedVideoViewModel2 != null && (liveData3 = (LiveData) kolFeedVideoViewModel2.d.getValue()) != null) {
            liveData3.observe(this, new C05KP(new ALambdaS924S0100000_40(this, 36)));
        }
        KolFeedVideoViewModel kolFeedVideoViewModel3 = this.B;
        if (kolFeedVideoViewModel3 != null && (liveData2 = (LiveData) kolFeedVideoViewModel3.c.getValue()) != null) {
            liveData2.observe(this, new C05KP(new ALambdaS924S0100000_40(this, 37)));
        }
        KolFeedVideoViewModel kolFeedVideoViewModel4 = this.B;
        if (kolFeedVideoViewModel4 != null && (liveData = (LiveData) kolFeedVideoViewModel4.b.getValue()) != null) {
            liveData.observe(this, new C05KP(new ALambdaS924S0100000_40(this, 38)));
        }
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d075a, viewGroup, false);
    }
}
