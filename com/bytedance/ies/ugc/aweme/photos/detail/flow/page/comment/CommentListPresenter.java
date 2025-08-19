package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment;

import X.AbstractC1071370dsS;
import X.C03B7;
import X.C1013860cNh;
import X.C1033270ct0;
import X.C1048150dH0;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C1068160dnH;
import X.C1068170dnI;
import X.C1068520dnr;
import X.C1071660dsv;
import X.C1076210e0G;
import X.C1HGI;
import X.C964050b5M;
import X.InterfaceC1049260dIn;
import X.InterfaceC1051350dMA;
import X.InterfaceC1057810dWa;
import X.InterfaceC1068150dnG;
import X.InterfaceC1068180dnJ;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.ab.AlbumDetailFontSizeChangeAB;
import com.bytedance.ies.ugc.aweme.ab.PhotoDetailPageRelatedRecommendExperiment;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.ab.FlowPageOpenOpt4AB;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.CommentListPresenter;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.bytedance.ies.ugc.aweme.slides.minidetail.utils.PhotosFlowMonitor;
import com.bytedance.ies.ugc.aweme.slides.minidetail.utils.StepType;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.param.SlidesDetailCommentParams;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForListFragmentAbilityCoupling;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class CommentListPresenter extends AbstractC1071370dsS implements ICommentListPageContainer {
    public Fragment k;
    public Runnable l;

    /* renamed from: m, reason: collision with root package name */
    public C1068160dnH f7768m;
    public InterfaceC1068180dnJ n;
    public boolean p;
    public boolean q;
    public boolean r;
    public TextView s;
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 112), null);
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1068520dnr.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 113), null);
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(PhotosFlowMonitor.class), new ALambdaS855S0100000_24(this, 111), null);
    public final C1068170dnI o = new InterfaceC1049260dIn() { // from class: X.0dnI
        @Override // X.InterfaceC1049260dIn
        public final void LIZ() {
            InterfaceC1068180dnJ interfaceC1068180dnJ = this.LIZ.n;
            if (interfaceC1068180dnJ != null) {
                interfaceC1068180dnJ.LIZ();
            }
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7769t = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(25));

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer
    public final boolean F9() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer
    public final void Lo(InterfaceC1057810dWa pageItem) {
        Intrinsics.checkNotNullParameter(pageItem, "pageItem");
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer
    public final LifecycleOwner Ry() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer
    public final boolean isShowing() {
        return true;
    }

    public final C1071660dsv LJJJI() {
        return (C1071660dsv) this.h.getValue();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        C964050b5M c964050b5M = PhotoDetailPageRelatedRecommendExperiment.LIZ;
        if (PhotoDetailPageRelatedRecommendExperiment.LIZ(LJJJI().a)) {
            LJJJI().A.LIZLLL(getOwner(), new C1033270ct0(new ALambdaS908S0100000_24(this, 61)));
        } else {
            LJJIZ();
        }
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        Runnable runnable = this.l;
        if (runnable != null) {
            ThreadUtils.LIZ(runnable);
            this.l = null;
        }
        C1068160dnH c1068160dnH = this.f7768m;
        if (c1068160dnH != null) {
            LifecycleOwner lifecycleOwnerLIZIZ = C1076210e0G.LIZIZ(getOwner());
            Intrinsics.checkNotNull(lifecycleOwnerLIZIZ, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            FragmentManager fragmentManagerLJJJ = LJJJ((Fragment) lifecycleOwnerLIZIZ);
            if (fragmentManagerLJJJ != null) {
                fragmentManagerLJJJ.unregisterFragmentLifecycleCallbacks(c1068160dnH);
            }
            this.f7768m = null;
        }
    }

    public final void LJJIZ() {
        long commentCount;
        LJJJI().g.LIZLLL(getOwner(), new C1033270ct0(new ALambdaS908S0100000_24(this, 58)));
        TextView textView = (TextView) LJJIII(R.id.kli);
        if (textView != null) {
            if (AlbumDetailFontSizeChangeAB.LIZ()) {
                Context context = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setTextColor(ViewUtilsKt.LIZIZ(R.color.TextPrimary, context));
            }
            Intrinsics.checkNotNullExpressionValue(textView.getContext(), "getContext(...)");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            ViewUtilsKt.LJIIIZ(textView, Integer.valueOf(((Number) LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))))).intValue()));
            C964050b5M c964050b5M = PhotoDetailPageRelatedRecommendExperiment.LIZ;
            if (PhotoDetailPageRelatedRecommendExperiment.LIZ(LJJJI().a)) {
                ViewExtensionsKt.makeGone(textView);
            }
        } else {
            textView = null;
        }
        this.s = textView;
        AwemeStatistics statistics = LJJIJLIJ().getStatistics();
        if (statistics != null) {
            commentCount = statistics.getCommentCount();
        } else {
            commentCount = 0;
        }
        LJJJJ(commentCount);
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJ();
        C1048150dH0.LIZ.LIZJ(getOwner(), new AObjectS162S0100000_24(this, 3));
        Runnable runnable = new Runnable() { // from class: X.0dms
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [X.0dnH, androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks] */
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1056080dTn interfaceC1056080dTn;
                CommentService commentServiceLLLL;
                InterfaceC1057810dWa interfaceC1057810dWa;
                VideoCommentPageParam videoCommentPageParam;
                final CommentListPresenter commentListPresenter = this.a;
                commentListPresenter.l = null;
                boolean z = true;
                SlidesDetailCommentParams slidesDetailCommentParams = new SlidesDetailCommentParams(true, -1);
                LifecycleOwner lifecycleOwnerLIZIZ = C1076210e0G.LIZIZ(commentListPresenter.getOwner());
                Intrinsics.checkNotNull(lifecycleOwnerLIZIZ, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                final FragmentManager fragmentManagerLJJJ = commentListPresenter.LJJJ((Fragment) lifecycleOwnerLIZIZ);
                if (fragmentManagerLJJJ != 0) {
                    ?? r0 = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0dnH
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                        public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
                            Intrinsics.checkNotNullParameter(fm, "fm");
                            Intrinsics.checkNotNullParameter(f, "f");
                            Intrinsics.checkNotNullParameter(v, "v");
                            if (f instanceof InterfaceC1056080dTn) {
                                InterfaceC1056080dTn interfaceC1056080dTn2 = (InterfaceC1056080dTn) f;
                                commentListPresenter.n = interfaceC1056080dTn2.mS();
                                interfaceC1056080dTn2.Nm(commentListPresenter.o);
                                f.setUserVisibleHint(commentListPresenter.p);
                                C1071660dsv c1071660dsvLJJJI = commentListPresenter.LJJJI();
                                c1071660dsvLJJJI.getClass();
                                c1071660dsvLJJJI.z.setValue(new SoftReference<>(f));
                                CommentListPresenter commentListPresenter2 = commentListPresenter;
                                C1068160dnH c1068160dnH = commentListPresenter2.f7768m;
                                if (c1068160dnH != null) {
                                    fragmentManagerLJJJ.unregisterFragmentLifecycleCallbacks(c1068160dnH);
                                    commentListPresenter2.f7768m = null;
                                }
                            }
                        }
                    };
                    commentListPresenter.f7768m = r0;
                    fragmentManagerLJJJ.registerFragmentLifecycleCallbacks(r0, false);
                    Fragment fragmentFindFragmentByTag = fragmentManagerLJJJ.findFragmentByTag("comment_fragment");
                    commentListPresenter.k = fragmentFindFragmentByTag;
                    if (fragmentFindFragmentByTag == null && (videoCommentPageParam = commentListPresenter.LJJIJIL().LIZ.getVideoCommentPageParam()) != null) {
                        videoCommentPageParam.setQueryCount(FlowPageOpenOpt4AB.LIZ.getCommentCnt());
                        videoCommentPageParam.setSlidesDetailCommentParams(slidesDetailCommentParams);
                        videoCommentPageParam.setCustomEmptyStatusViewHeight(Integer.valueOf(slidesDetailCommentParams.getEmptyStatusViewHeight()));
                        CommentService.LIZ.getClass();
                        CommentListFragment commentListFragmentLJIJJ = CommentServiceImpl.LLLL().LJIJJ(videoCommentPageParam, commentListPresenter.LJJIJIL().LIZIZ, false);
                        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManagerLJJJ.beginTransaction();
                        fragmentTransactionBeginTransaction.replace(R.id.comment_container, commentListFragmentLJIJJ, "comment_fragment");
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        commentListPresenter.k = commentListFragmentLJIJJ;
                        C1054560dRL.LIZ(videoCommentPageParam, new InterfaceC1051350dMA() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.CommentListPresenter$realAddCommentListFragment$3$2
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
                                C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS549S0200000_24(commentListPresenter, params, 11));
                                c1060860dbVLIZ.LIZIZ = eventName;
                                c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.SHOW_MORE_REPLY);
                            }
                        });
                    }
                    ViewGroup viewGroup = (ViewGroup) commentListPresenter.LJJIII(R.id.eaa);
                    ActivityResultCaller activityResultCaller = commentListPresenter.k;
                    if ((activityResultCaller instanceof InterfaceC1057810dWa) && (interfaceC1057810dWa = (InterfaceC1057810dWa) activityResultCaller) != null) {
                        interfaceC1057810dWa.setCommentListPageContainer(commentListPresenter);
                    }
                    if (CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
                        CommentService.LIZ.getClass();
                        InterfaceC1041800d6l interfaceC1041800d6l = (InterfaceC1041800d6l) CommentServiceImpl.LLLL().LLLILZJ(InterfaceC1041800d6l.class, commentListPresenter.k);
                        if (interfaceC1041800d6l != null) {
                            interfaceC1041800d6l.p4(viewGroup);
                        }
                    } else {
                        ActivityResultCaller activityResultCaller2 = commentListPresenter.k;
                        if ((activityResultCaller2 instanceof InterfaceC1056080dTn) && (interfaceC1056080dTn = (InterfaceC1056080dTn) activityResultCaller2) != null) {
                            interfaceC1056080dTn.p4(viewGroup);
                        }
                    }
                    VideoCommentPageParam videoCommentPageParam2 = commentListPresenter.LJJIJIL().LIZ.getVideoCommentPageParam();
                    if (videoCommentPageParam2 != null && (commentServiceLLLL = CommentServiceImpl.LLLL()) != null) {
                        String eventType = videoCommentPageParam2.getEventType();
                        if (eventType == null) {
                            eventType = "";
                        }
                        commentServiceLLLL.LLJI(eventType, commentListPresenter.LJJIJIL().LIZIZ, videoCommentPageParam2, new InterfaceC1059050dYa() { // from class: X.0dmy
                            @Override // X.InterfaceC1059050dYa
                            public final void LIZ(boolean z2, C1059030dYY c1059030dYY) {
                                String str = c1059030dYY.LIZIZ;
                                if (str == null) {
                                    str = "refresh";
                                }
                                if (Intrinsics.areEqual(str, "refresh")) {
                                    ((PhotosFlowMonitor) commentListPresenter.j.getValue()).bl1(StepType.COMMENT_NETWORK_FINISHED, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_comment_successful", C404380Fmb.LJFF(z2))));
                                }
                            }
                        });
                    }
                    if (!commentListPresenter.q || !commentListPresenter.r) {
                        z = false;
                    }
                    commentListPresenter.LJJJIL(z);
                }
            }
        };
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 110));
        PhotosFlowPageOpenOpt3AB.Config config = PhotosFlowPageOpenOpt3AB.LIZ;
        if (config.getDelayCommentList() && LJJIJL().getTransitionAnimationType() == 2 && (config.getDelayCommentIgnoreHeight() || ((Boolean) lazy2.getValue()).booleanValue())) {
            C1013860cNh.LIZ(LJJIFFI(), new ALambdaS549S0200000_24(runnable, this, 10));
        } else {
            runnable.run();
        }
        ((C1068520dnr) this.i.getValue()).a.LIZLLL(getOwner(), new C1033270ct0(new ALambdaS908S0100000_24(this, 59)));
        LJJJI().z.LIZLLL(getOwner(), new C1033270ct0(new ALambdaS908S0100000_24(this, 60)));
    }

    public final void LJJJIL(boolean z) {
        if (this.p == z) {
            return;
        }
        this.p = z;
        Fragment fragment = this.k;
        if (fragment != null) {
            fragment.setUserVisibleHint(z);
        }
        LJJJI().s = z;
    }

    public final FragmentManager LJJJ(Fragment fragment) {
        Object objCreateFailure;
        try {
            objCreateFailure = fragment.getChildFragmentManager();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.flo.pag.com4.com304", "gchi1frmansaf1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (FragmentManager) objCreateFailure;
    }

    public final void LJJJJ(long j) {
        TabLayout.Tab tabAt;
        C964050b5M c964050b5M = PhotoDetailPageRelatedRecommendExperiment.LIZ;
        String strRelease = "评论";
        if (PhotoDetailPageRelatedRecommendExperiment.LIZ(LJJJI().a)) {
            TabLayout tabLayout = (TabLayout) LJJIII(R.id.s_9_res_0x7f0a7f26);
            if (tabLayout != null && (tabAt = tabLayout.getTabAt(0)) != null) {
                if (j > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("评论");
                    sb.append(C1HGI.LIZIZ(j));
                    strRelease = StringBuilderCache.release(sb);
                }
                tabAt.setText(strRelease);
                return;
            }
            return;
        }
        if (j <= 0) {
            TextView textView = this.s;
            if (textView != null) {
                textView.setText("评论");
                return;
            }
            return;
        }
        TextView textView2 = this.s;
        if (textView2 == null) {
            return;
        }
        textView2.setText(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11841f, C1HGI.LIZIZ(j)));
    }
}
