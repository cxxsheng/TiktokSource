package com.ss.android.ugc.aweme.profile.quick.presenter;

import X.AbstractC1076190e0E;
import X.C098S;
import X.C1020003s3;
import X.C1341130ktY;
import X.C1341690kuS;
import X.C21621719cq;
import X.C536201wD;
import X.C997103oM;
import X.InterfaceC1341310ktq;
import Y.AObserverS249S0100000_19;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.aweme.profile.quick.FeedBottomCollectView;
import com.ss.android.ugc.aweme.utils.FeedBottomCollectKevaUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class ProfileFeedBottomCollectPresenter extends AbstractC1076190e0E {
    public static boolean u;
    public final Lazy r = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(478));
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public ValueAnimator f11841t;

    public final void LJJJJLI() {
        Boolean boolValueOf;
        final View viewLJJIJL = getQuery().LJIIJ(R.id._4qj_res_0x7f0ac743).LJJIJL();
        if (viewLJJIJL != null && ViewExtensionsKt.isVisibile(viewLJJIJL)) {
            ValueAnimator valueAnimator = this.f11841t;
            if (valueAnimator != null) {
                boolValueOf = Boolean.valueOf(valueAnimator.isRunning());
            } else {
                boolValueOf = null;
            }
            if (!C098S.LIZIZ(boolValueOf)) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(viewLJJIJL.getHeight(), 0.0f);
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(viewLJJIJL, 218));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0kuR
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        viewLJJIJL.setVisibility(8);
                        this.f11841t = null;
                    }
                });
                valueAnimatorOfFloat.start();
                this.f11841t = valueAnimatorOfFloat;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.b.observe(fragment, new AObserverS249S0100000_19(this, 41));
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        String aid;
        String strReplace$default;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String aid2;
        String desc;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        String desc2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (!C1341690kuS.LIZ) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("判断的aid=");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String aid3 = null;
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" desc=");
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (desc2 = awemeLJJIJLIJ2.getDesc()) != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(desc2, "\n", "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        sb.append(strReplace$default);
        StringBuilderCache.release(sb);
        if (u) {
            return false;
        }
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null) {
            boolValueOf = Boolean.valueOf(awemeLJJIJLIJ3.isLike());
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf) || !C1020003s3.LIZ(videoItemParams.LJJ().getTabName(), "like") || !Intrinsics.areEqual(videoItemParams.LJJ().getFrom(), "from_profile_self")) {
            return false;
        }
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null) {
            boolValueOf2 = Boolean.valueOf(awemeLJJIJLIJ4.isCollected());
        } else {
            boolValueOf2 = null;
        }
        if (C098S.LIZIZ(boolValueOf2)) {
            return false;
        }
        List<Long> list = C536201wD.LIZ;
        if (!C536201wD.LIZ(LJJIJLIJ()) || jCurrentTimeMillis > 30000) {
            return false;
        }
        Lazy lazy = FeedBottomCollectKevaUtil.LIZ;
        Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
        if (awemeLJJIJLIJ5 != null) {
            aid2 = awemeLJJIJLIJ5.getAid();
        } else {
            aid2 = null;
        }
        if (!FeedBottomCollectKevaUtil.LIZ(aid2) || C21621719cq.LJIIZILJ(videoItemParams)) {
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("可以出引导 desc=");
        Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
        if (awemeLJJIJLIJ6 != null) {
            desc = awemeLJJIJLIJ6.getDesc();
        } else {
            desc = null;
        }
        sb2.append(desc);
        StringBuilderCache.release(sb2);
        if (u) {
            return false;
        }
        Aweme awemeLJJIJLIJ7 = LJJIJLIJ();
        if (awemeLJJIJLIJ7 != null) {
            boolValueOf3 = Boolean.valueOf(awemeLJJIJLIJ7.isLike());
        } else {
            boolValueOf3 = null;
        }
        if (!C098S.LIZIZ(boolValueOf3) || !C1020003s3.LIZ(videoItemParams.LJJ().getTabName(), "like") || !Intrinsics.areEqual(videoItemParams.LJJ().getFrom(), "from_profile_self")) {
            return false;
        }
        Aweme awemeLJJIJLIJ8 = LJJIJLIJ();
        if (awemeLJJIJLIJ8 != null) {
            boolValueOf4 = Boolean.valueOf(awemeLJJIJLIJ8.isCollected());
        } else {
            boolValueOf4 = null;
        }
        if (!C098S.LIZ(boolValueOf4) || !C536201wD.LIZ(LJJIJLIJ())) {
            return false;
        }
        Aweme awemeLJJIJLIJ9 = LJJIJLIJ();
        if (awemeLJJIJLIJ9 != null) {
            aid3 = awemeLJJIJLIJ9.getAid();
        }
        if (!FeedBottomCollectKevaUtil.LIZ(aid3)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        String aid;
        String tabName;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4qj_res_0x7f0ac743);
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("planA 触发展示 ");
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            String desc = null;
            if (awemeLJJIJLIJ2 != null) {
                aid = awemeLJJIJLIJ2.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(" desc=");
            Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null) {
                desc = awemeLJJIJLIJ3.getDesc();
            }
            sb.append(desc);
            StringBuilderCache.release(sb);
            this.s = true;
            CollectClient collectClient = (CollectClient) this.r.getValue();
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            FeedBottomCollectView feedBottomCollectView = new FeedBottomCollectView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS475S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 47));
            FeedParam feedParamLJJ = LJJIZ().LJJ();
            if (feedParamLJJ == null || (tabName = feedParamLJJ.getTabName()) == null) {
                tabName = "";
            }
            feedBottomCollectView.LJI = tabName;
            collectClient.LIZ(feedBottomCollectView, new C1341130ktY(awemeLJJIJLIJ), "personal_homepage", "bottom_btn", getQContext().lifecycleOwner());
            ((CollectClient) this.r.getValue()).LJ(new InterfaceC1341310ktq() { // from class: X.0kuQ
                @Override // X.InterfaceC1341310ktq
                public final void LIZ(InterfaceC1340790kt0 interfaceC1340790kt0, ICollectEventManager.CollectEventReason reason, String from) {
                    String aid2;
                    C1341050ktQ collectData = (C1341050ktQ) interfaceC1340790kt0;
                    Intrinsics.checkNotNullParameter(collectData, "collectData");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    Intrinsics.checkNotNullParameter(from, "from");
                    String aid3 = collectData.LIZ.getAid();
                    Aweme awemeLJJIJLIJ4 = this.a.LJJIJLIJ();
                    if (awemeLJJIJLIJ4 != null) {
                        aid2 = awemeLJJIJLIJ4.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (C1020003s3.LIZ(aid3, aid2) && collectData.LIZ.isCollected()) {
                        this.a.LJJJJLI();
                    }
                }
            });
        }
    }
}
