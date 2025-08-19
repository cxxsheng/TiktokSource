package com.ss.android.ugc.aweme.share_fission.feed.feed_component;

import X.C0LML;
import X.C14HE;
import X.C992203nZ;
import X.C992703ne;
import X.C994103ns;
import X.C994303nu;
import X.InterfaceC1052670dOI;
import X.InterfaceC1054920dRv;
import X.InterfaceC1659530tB6;
import Y.AObserverS235S0100000_1;
import Y.AObserverS382S0200000_1;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ShareFissionFeedComponent extends AbsFeedComponent {
    public boolean j;
    public C0LML k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ShareFissionFeedComponent";
    }

    public final void LJJZ() {
        View view;
        View view2;
        FragmentManager fragmentManager;
        C992703ne c992703ne = ShareFissionFeedVM.s;
        ALog.i("ShareFissionFeedComponent", "showCommentFragment");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (this.k == null) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Fragment fragmentP = this.a.getFragmentP();
            if (fragmentP != null) {
                view2 = fragmentP.getView();
            } else {
                view2 = null;
            }
            Fragment fragmentP2 = this.a.getFragmentP();
            if (fragmentP2 != null) {
                fragmentManager = fragmentP2.getFragmentManager();
            } else {
                fragmentManager = null;
            }
            this.k = commentServiceLLLL.LJIIIIZZ(view2, fragmentManager, this.a.getFeedParamP().getEventType(), "", new InterfaceC1054920dRv() { // from class: X.0LNX
                @Override // X.InterfaceC1054920dRv
                public final VideoCommentPageParam ZA() {
                    return null;
                }

                @Override // X.InterfaceC1054920dRv
                public final void a9(int i) {
                }

                @Override // X.InterfaceC1054920dRv
                public final boolean fB() {
                    return true;
                }

                @Override // X.InterfaceC1054920dRv
                public final AbstractC1054300dQv getPublishService() {
                    return null;
                }

                @Override // X.InterfaceC1054920dRv
                public final Comment getReplyComment() {
                    return null;
                }

                @Override // X.InterfaceC1054920dRv, X.InterfaceC2238708j8
                public void onInternalEvent(C21629419e5 c21629419e5) {
                }

                @Override // X.InterfaceC1054920dRv
                public final BravoInputConfig vb() {
                    return null;
                }

                @Override // X.InterfaceC1054920dRv
                public final Object Em() {
                    return this.a.a.feedPlayerContext();
                }

                @Override // X.InterfaceC1054920dRv
                public final CommentRoot<?> LJIIJJI() {
                    Aweme currentAweme = this.a.getCurrentAweme();
                    if (currentAweme != null) {
                        return C1050820dLJ.LIZ(currentAweme);
                    }
                    return null;
                }

                @Override // X.InterfaceC1054920dRv
                public final String getEventType() {
                    return this.a.a.getFeedParamP().getEventType();
                }

                @Override // X.InterfaceC1054920dRv
                public final FeedParam h8() {
                    return this.a.a.getFeedParamP();
                }
            }, new InterfaceC1052670dOI() { // from class: X.03nt
                @Override // X.InterfaceC1052670dOI
                public final void LIZ() {
                }

                @Override // X.InterfaceC1052670dOI
                public final void LIZIZ() {
                }
            });
        }
        Fragment fragmentP3 = this.a.getFragmentP();
        if (fragmentP3 != null && (view = fragmentP3.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bottom_space);
        }
        int i = C14HE.LJIJ;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
        C0LML c0lml = this.k;
        if (c0lml != null) {
            c0lml.pK(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareFissionFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        QLiveData<Boolean> qLiveData;
        super.onPageSelected(i);
        if (!this.j && i > 0) {
            this.j = true;
        }
        if (this.j) {
            Activity activityP = this.a.getActivityP();
            C992703ne c992703ne = ShareFissionFeedVM.s;
            ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(activityP);
            boolean z = C994303nu.LIZIZ;
            C994103ns.LIZ();
            if (shareFissionFeedVMLIZ != null && (qLiveData = shareFissionFeedVMLIZ.b) != null) {
                qLiveData.setValue(Boolean.FALSE);
            }
        }
        LJJZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        ALog.i("ShareFissionFeedComponent", "onViewCreated");
        C992703ne c992703ne = ShareFissionFeedVM.s;
        ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(this.a.getActivityP());
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null) {
            activity = fragmentP.getActivity();
            if (activity != null && shareFissionFeedVMLIZ != null) {
                shareFissionFeedVMLIZ.g.observe(activity, new AObserverS382S0200000_1(this, shareFissionFeedVMLIZ, 9), false);
                shareFissionFeedVMLIZ.f12340m.observe(activity, new AObserverS235S0100000_1(this, 36), false);
                shareFissionFeedVMLIZ.b.observe(activity, new AObserverS235S0100000_1(this, 37), false);
                return;
            }
        } else {
            activity = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe share failed, shareFissionFeedVM=");
        sb.append(shareFissionFeedVMLIZ);
        sb.append(", lifecycleOwner=");
        sb.append(activity);
        ALog.e("ShareFissionFeedComponent", StringBuilderCache.release(sb));
    }
}
