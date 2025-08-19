package com.bytedance.ies.ugc.aweme.photos.detail.flow.page;

import X.AbstractC1054570dRM;
import X.AbstractC1072290dtw;
import X.C03B7;
import X.C0CVR;
import X.C1051150dLq;
import X.C1054560dRL;
import X.C1054880dRr;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C1068520dnr;
import X.C1068860doP;
import X.C1070740drR;
import X.C1071310dsM;
import X.C1071410dsW;
import X.C1071640dst;
import X.C1071660dsv;
import X.C1072200dtn;
import X.C2082707z4;
import X.C209000kX;
import X.C216300li;
import X.C826380WNd;
import X.C964050b5M;
import X.InterfaceC1051180dLt;
import X.InterfaceC1051350dMA;
import X.InterfaceC1067450dm8;
import X.InterfaceC1071550dsk;
import X.InterfaceC1071960dtP;
import X.InterfaceC1072050dtY;
import X.InterfaceC1079350e5K;
import X.InterfaceC1296730jjw;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.ugc.aweme.ab.AlbumDetailFontSizeChangeAB;
import com.bytedance.ies.ugc.aweme.ab.PhotoDetailPageRelatedRecommendExperiment;
import com.bytedance.ies.ugc.aweme.category.component.common.RootUIModule;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.PhotosPageFragment;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.BtmFloatBarUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.StatusBarPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.TopOneBarPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.CommentListPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter2;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.PageCmtPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.component.FlowPageComponentsRoot;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core.AppBarScrollPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core.CardCorePresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core.CardDeletePresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core.LargeScreenAdaptPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core.PageMutePresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core.SavePhotosStatePresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core.ScreenshotPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.PhotosPage;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape.LandscapeLeftPageUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchStableUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.PageMobPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.SequencePresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.SubPlayTimePresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.VisualCenterUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.viewpager.PhotoPageViewPagerPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.CustomCoordinatorLayout;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.bytedance.ies.ugc.aweme.slides.minidetail.utils.PhotosFlowMonitor;
import com.bytedance.ies.ugc.aweme.slides.minidetail.utils.StepType;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes18.dex */
public final class PhotosPageFragment extends CommonPageFragment implements ChainLifecycleOwner, InterfaceC1071550dsk, InterfaceC1079350e5K, InterfaceC1071960dtP, InterfaceC1072050dtY {
    public boolean n;
    public final QUIManager c = new QUIManager();
    public final Lazy d = CommonUtilsKt.LJJIIZ(new ALambdaS855S0100000_24(this, 82));
    public final Lazy e = CommonUtilsKt.LJJIIZ(new ALambdaS855S0100000_24(this, 80));
    public final Lazy f = CommonUtilsKt.LJJIIZ(new ALambdaS855S0100000_24(this, 84));
    public final Lazy g = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS838S0100000_7((Fragment) this, 1049), null);
    public final Lazy h = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(PhotosFlowMonitor.class), new ALambdaS838S0100000_7((Fragment) this, 1050), null);
    public final Lazy j = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1068520dnr.class), new ALambdaS855S0100000_24(new ALambdaS855S0100000_24((Fragment) this, 86), 87), null);
    public final Lazy k = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1072200dtn.class), new ALambdaS855S0100000_24(new ALambdaS855S0100000_24((Fragment) this, 88), 89), null);
    public final Lazy l = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24(new ALambdaS855S0100000_24((Fragment) this, 90), 91), null);

    /* renamed from: m, reason: collision with root package name */
    public boolean f7761m = true;
    public final Lazy o = CommonUtilsKt.LJJIIZ(new ALambdaS855S0100000_24(this, 81));
    public final PhotosPage p = PhotosPage.DETAIL_NEW;

    @Override // X.InterfaceC1071960dtP
    public final Fragment getFragment() {
        return this;
    }

    @Override // X.InterfaceC1071960dtP
    public final ChainLifecycleOwner getOwner() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/photos/detail/flow/page/PhotosPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PhotosPageFragment";
    }

    @Override // X.InterfaceC1071960dtP
    public final PhotosPage getPage() {
        return this.p;
    }

    @Override // com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner
    public final ChainLifecycleOwner.Scope kL() {
        return ChainLifecycleOwner.Scope.FRAGMENT;
    }

    @Override // X.InterfaceC1071960dtP
    public final C1068860doP getPageData() {
        return wV().a;
    }

    @Override // X.InterfaceC1072050dtY
    public final void onFinish() {
        uV().onFinish();
    }

    public final FlowPageComponentsRoot uV() {
        return (FlowPageComponentsRoot) this.d.getValue();
    }

    public final C1068520dnr vV() {
        return (C1068520dnr) this.j.getValue();
    }

    public final C1071660dsv wV() {
        return (C1071660dsv) this.g.getValue();
    }

    @Override // com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner
    public final ChainLifecycleOwner SR() {
        ActivityResultCaller activityResultCaller = (Fragment) this.e.getValue();
        if (activityResultCaller instanceof ChainLifecycleOwner) {
            return (ChainLifecycleOwner) activityResultCaller;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        vV().Yk1(Lifecycle.Event.ON_DESTROY);
        super.onDestroy();
        uV().onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        this.c.unbind(RootUIModule.class);
        super.onDestroyView();
        uV().onDestroyView();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        vV().Yk1(Lifecycle.Event.ON_START);
        uV().onStart();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        vV().Yk1(Lifecycle.Event.ON_STOP);
        super.onStop();
        uV().onStop();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        this.n = false;
        if (!isDetached() && this.f7761m) {
            vV().Yk1(Lifecycle.Event.ON_PAUSE);
            uV().onPause();
        }
        super.onPause();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.n = true;
        if (!isDetached() && this.f7761m) {
            vV().Yk1(Lifecycle.Event.ON_RESUME);
            uV().onResume();
        }
    }

    @Override // X.InterfaceC1071550dsk
    public final List<QUIModule> subModules() {
        List<QUIModule> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new VisualCenterUIModule());
        listMutableListOf.add(new BtmFloatBarUIModule(-1));
        if (PhotosService.LIZIZ.LJJJI()) {
            listMutableListOf.add(new LandscapeLeftPageUIModule());
        }
        listMutableListOf.add(new PinchStableUIModule(wV().a.LIZ.getEventType()));
        C964050b5M c964050b5M = PhotoDetailPageRelatedRecommendExperiment.LIZ;
        if (true ^ PhotoDetailPageRelatedRecommendExperiment.LIZ(wV().a)) {
            listMutableListOf.add(new FastCommentModule());
        }
        return listMutableListOf;
    }

    @Override // X.InterfaceC1071550dsk
    public final QIPresenter uN() {
        QIPresenter fastCommentPresenter;
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        if (PhotosService.LIZIZ.LJJJI()) {
            qGroupPresenter.add(new LargeScreenAdaptPresenter());
        }
        qGroupPresenter.add(new StatusBarPresenter());
        qGroupPresenter.add(new PageMobPresenter());
        qGroupPresenter.add(new PageMutePresenter());
        qGroupPresenter.add(new TopOneBarPresenter());
        qGroupPresenter.add(new CardCorePresenter());
        qGroupPresenter.add(new PageCmtPresenter());
        qGroupPresenter.add(new SequencePresenter());
        qGroupPresenter.add(new AppBarScrollPresenter());
        C964050b5M c964050b5M = PhotoDetailPageRelatedRecommendExperiment.LIZ;
        if (PhotoDetailPageRelatedRecommendExperiment.LIZ(wV().a)) {
            qGroupPresenter.add(new PhotoPageViewPagerPresenter());
        }
        qGroupPresenter.add(new CommentListPresenter());
        if (PhotoDetailPageRelatedRecommendExperiment.LIZ(wV().a)) {
            if (C209000kX.LIZ) {
                fastCommentPresenter = new FastCommentPresenter2();
            } else {
                fastCommentPresenter = new FastCommentPresenter();
            }
            qGroupPresenter.add(fastCommentPresenter);
        }
        qGroupPresenter.add(new CardDeletePresenter());
        qGroupPresenter.add(new SubPlayTimePresenter());
        qGroupPresenter.add(new ScreenshotPresenter());
        boolean z = C826380WNd.LIZ;
        if (C826380WNd.LIZ(wV().a.LIZ.getEventType())) {
            qGroupPresenter.add(new SavePhotosStatePresenter());
        }
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        vV().Yk1(Lifecycle.Event.ON_CREATE);
    }

    @Override // X.InterfaceC1079350e5K
    public final InterfaceC1067450dm8 hQ0(String str, String str2) {
        C1068860doP c1068860doP = wV().a;
        if (str != null && str.length() != 0 && Intrinsics.areEqual(str, c1068860doP.LIZ.getEventType()) && Intrinsics.areEqual(str2, c1068860doP.LIZIZ.getAid())) {
            return (AbstractC1072290dtw) this.o.getValue();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s___res_0x7f0a7f27);
        if (viewStub != null) {
            if (AlbumDetailFontSizeChangeAB.LIZ()) {
                int i2 = C1071410dsW.LIZ[LargeFontStyleHelper.LIZIZ.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            i = R.layout.__res_0x7f0d27bb;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        i = R.layout.__res_0x7f0d27bd;
                    }
                } else {
                    i = R.layout.__res_0x7f0d27be;
                }
                viewStub.setLayoutResource(i);
            }
            viewStub.inflate();
        }
        final C1068860doP c1068860doP = wV().a;
        SlidesDetailParams slidesDetailParams = c1068860doP.LIZ;
        Aweme aweme = c1068860doP.LIZIZ;
        if (slidesDetailParams.getVideoCommentPageParam() == null) {
            VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(slidesDetailParams.getAwemeId(), slidesDetailParams.getEventType(), slidesDetailParams.getPageType(), CommentListScene.IMAGE_DETAIL);
            videoCommentPageParam.setEnterFrom(slidesDetailParams.getEventType());
            videoCommentPageParam.setAuthorUid(aweme.getAuthorUid());
            boolean z = false;
            videoCommentPageParam.setSource(0);
            videoCommentPageParam.setEnableComment(!aweme.isCmtSwt());
            CommentService.LIZ.getClass();
            videoCommentPageParam.setCommentClose(CommentServiceImpl.LLLL().LLII(aweme));
            if (!CommentServiceImpl.LLLL().LLII(aweme) && !CommentServiceImpl.LLLL().LLILL(aweme)) {
                z = true;
            }
            videoCommentPageParam.setCommentLimited(z);
            videoCommentPageParam.forceRefresh(true);
            videoCommentPageParam.setForceHideKeyboard(true);
            videoCommentPageParam.setPreviousPage(slidesDetailParams.getPreviousPage());
            videoCommentPageParam.setOpenFromType(4);
            videoCommentPageParam.setSlidesPhotoPosition(slidesDetailParams.getPosition());
            videoCommentPageParam.setCustomColorMode(CommentColorMode.MODE_LIGHT_OR_DARK);
            videoCommentPageParam.setCommentHostAwemePlayerDelegate(((C1072200dtn) this.k.getValue()).h);
            videoCommentPageParam.setFromPage("graphic_minidetail");
            videoCommentPageParam.setSearchParams(slidesDetailParams.getSearchParams());
            videoCommentPageParam.setExternalAbility(new InterfaceC1051180dLt() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.PhotosPageFragment$initCommentParam$1$1
                @Override // X.InterfaceC1051180dLt
                public final Function1<Boolean, Unit> LJJJJL() {
                    return null;
                }

                @Override // X.InterfaceC1051180dLt
                public final Function1<C2082707z4, Unit> LL() {
                    return null;
                }

                @Override // X.InterfaceC1051180dLt
                public final Function0<Unit> LLIIZ() {
                    return null;
                }

                @Override // X.InterfaceC1051180dLt
                public final Function1<C0CVR, Unit> LLLLJ() {
                    return null;
                }

                @Override // X.InterfaceC1051180dLt
                public final Function0<Unit> LLLZZIL() {
                    return null;
                }

                @Override // X.InterfaceC1051180dLt
                public final Function0<Unit> LLZL() {
                    return null;
                }

                @Override // X.InterfaceC1051180dLt
                public final Function0<Unit> f() {
                    return null;
                }

                @Override // X.InterfaceC1051180dLt
                public final Function1<C1051150dLq, Unit> LLFZ() {
                    return new ALambdaS908S0100000_24(this.a, 43);
                }

                @Override // X.InterfaceC1051180dLt
                public final Function0<Unit> LLLJIL() {
                    return new ALambdaS855S0100000_24(this.a, 83);
                }
            });
            videoCommentPageParam.setCommentTrackNode(new InterfaceC1051350dMA() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.PhotosPageFragment$initCommentParam$1$2
                @Override // X.InterfaceC1051350dMA
                public final InterfaceC1051350dMA SE() {
                    return null;
                }

                @Override // X.InterfaceC1051350dMA
                public final ITrackContext mh() {
                    return null;
                }

                @Override // X.InterfaceC1051350dMA
                public final InterfaceC1051350dMA referrerTrackNode() {
                    return null;
                }

                @Override // X.InterfaceC1051350dMA
                public final void nh(C03B7 params, String eventName) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS549S0200000_24(params, this.a, 7));
                    c1060860dbVLIZ.LIZIZ = eventName;
                    c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.ENTER_TEXT, SupportedCmtTrackChainEvents.POST_COMMENT);
                }
            });
            C1054560dRL.LIZ(videoCommentPageParam, new AbstractC1054570dRM() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.PhotosPageFragment$initCommentParam$1$3
                @Override // X.InterfaceC1051350dMA
                public final void nh(C03B7 params, String eventName) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS549S0200000_24(params, c1068860doP, 8));
                    c1060860dbVLIZ.LIZIZ = eventName;
                    c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.LIKE_COMMENT, SupportedCmtTrackChainEvents.CANCEL_LIKE_COMMENT, SupportedCmtTrackChainEvents.DISLIKE_COMMENT, SupportedCmtTrackChainEvents.CANCEL_DISLIKE_COMMENT, SupportedCmtTrackChainEvents.CLOSE_COMMENT, SupportedCmtTrackChainEvents.CLICK_COMMENT_BUTTON, SupportedCmtTrackChainEvents.POST_COMMENT, SupportedCmtTrackChainEvents.COMMENT_DURATION, SupportedCmtTrackChainEvents.TAP_COMMENT, SupportedCmtTrackChainEvents.DELETE_COMMENT, SupportedCmtTrackChainEvents.REPORT_COMMENT, SupportedCmtTrackChainEvents.COPY_COMMENT, SupportedCmtTrackChainEvents.SEARCH_COMMENT, SupportedCmtTrackChainEvents.ENTER_TEXT, SupportedCmtTrackChainEvents.POST_COMMENT_FINISH, SupportedCmtTrackChainEvents.CMT_EMOJI_BUTTON_CLICK, SupportedCmtTrackChainEvents.CHANGE_COMMENT_PANEL, SupportedCmtTrackChainEvents.SHARE_COMMENT, SupportedCmtTrackChainEvents.VIDEO_REPLY, SupportedCmtTrackChainEvents.GENERAL_EMOJI_CLICK);
                }
            });
            Aweme aweme2 = wV().a.LIZIZ;
            Intrinsics.checkNotNullParameter(aweme2, "aweme");
            if (C216300li.LIZ) {
                C1054560dRL.LIZ(videoCommentPageParam, new C1054880dRr(aweme2));
            }
            slidesDetailParams.setVideoCommentPageParam(videoCommentPageParam);
        }
        super.onViewCreated(view, bundle);
        wV().b.setValue(Unit.INSTANCE);
        ((PhotosFlowMonitor) this.h.getValue()).bl1(StepType.BEFORE_BIND_DATE, null);
        QUIManager qUIManager = this.c;
        C1071310dsM c1071310dsM = new C1071310dsM(this, wV().a);
        c1071310dsM.c = new C1070740drR(c1071310dsM.b);
        qUIManager.bind(RootUIModule.class, c1071310dsM);
        ((PhotosFlowMonitor) this.h.getValue()).bl1(StepType.AFTER_BIND_DATE, null);
        uV().onViewCreated(view, bundle);
        CustomCoordinatorLayout customCoordinatorLayout = (CustomCoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fht);
        if (customCoordinatorLayout != null) {
            customCoordinatorLayout.f = wV().a.LIZ.getEventType();
        }
        InterfaceC1296730jjw interfaceC1296730jjw = (InterfaceC1296730jjw) this.f.getValue();
        if (interfaceC1296730jjw != null) {
            interfaceC1296730jjw.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0drS
                public boolean a;

                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i3) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            this.a = true;
                            return;
                        }
                        return;
                    }
                    this.a = false;
                }

                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i3) {
                    boolean z2;
                    String uid;
                    PhotosPageFragment photosPageFragment = this.b;
                    int followStatus = 0;
                    if (i3 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    photosPageFragment.f7761m = z2;
                    if (photosPageFragment.n) {
                        if (z2) {
                            photosPageFragment.vV().Yk1(Lifecycle.Event.ON_RESUME);
                            photosPageFragment.uV().onResume();
                        } else {
                            photosPageFragment.vV().Yk1(Lifecycle.Event.ON_PAUSE);
                            photosPageFragment.uV().onPause();
                        }
                    }
                    if (i3 == 1 && this.a) {
                        PhotosPageFragment photosPageFragment2 = this.b;
                        Aweme aweme3 = photosPageFragment2.wV().a.LIZIZ;
                        SlidesDetailParams slidesDetailParams2 = photosPageFragment2.wV().a.LIZ;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        User author = aweme3.getAuthor();
                        if (author != null) {
                            uid = author.getUid();
                        } else {
                            uid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                        User author2 = aweme3.getAuthor();
                        if (author2 != null) {
                            followStatus = author2.getFollowStatus();
                        }
                        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
                        eventMapBuilderNewBuilder.appendParam("enter_method", "slide_left");
                        C1028470clG.LIZ(eventMapBuilderNewBuilder, aweme3, "enter_personal_detail", slidesDetailParams2.getEventType(), true);
                        C1068800doJ.LJFF(eventMapBuilderNewBuilder, (AbstractC1072290dtw) photosPageFragment2.o.getValue(), CollectionsKt__CollectionsKt.emptyList());
                        eventMapBuilderNewBuilder.appendParam(new HashMap<>(CoCreatorUtils.LIZ(aweme3)));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.PhotosPageFragment", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.PhotosPageFragment", "mobEnterPersonDetail", "()V", "0");
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r6, android.view.ViewGroup r7, android.os.Bundle r8) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB$Config r0 = com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB.LIZ
            com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB$Config r0 = com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB.LIZ
            boolean r0 = r0.getNitaPreloadInflateOpt()
            r2 = 2131568624(0x7f0d27f0, float:1.8762851E38)
            if (r0 == 0) goto L23
            androidx.fragment.app.FragmentActivity r1 = r5.requireActivity()
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "flow_page_normal_nita_view_v3"
            android.view.View r4 = X.C1688480tvn.LIZ(r1, r2, r0)
            if (r4 != 0) goto L28
        L23:
            r0 = 0
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r6, r2, r7, r0)
        L28:
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r3 = r5.c
            com.bytedance.ies.ugc.aweme.category.component.common.RootUIModule r2 = new com.bytedance.ies.ugc.aweme.category.component.common.RootUIModule
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r2.<init>(r4, r5)
            android.content.Context r1 = r5.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r0 = 1
            r3.init(r2, r1, r5, r0)
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = r5.c
            android.view.View r1 = r0.rootView()
            X.0dsL r0 = new X.0dsL
            r0.<init>()
            androidx.core.view.OneShotPreDrawListener.add(r1, r0)
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = r5.c
            android.view.View r2 = r0.rootView()
            kotlin.jvm.internal.ALambdaS855S0100000_24 r1 = new kotlin.jvm.internal.ALambdaS855S0100000_24
            r0 = 85
            r1.<init>(r5, r0)
            X.C1013860cNh.LIZ(r2, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.PhotosPageFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
