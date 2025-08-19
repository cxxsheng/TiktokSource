package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC2377509De;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;

/* loaded from: classes14.dex */
public final class ArticleHandleBackPressPresenter extends AbstractC2377509De {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 684));

    @Override // X.AbstractC2377409Dd
    public final void V() {
        getQContext().activity().getOnBackPressedDispatcher().addCallback(getFragment(), new OnBackPressedCallback() { // from class: X.0Xg2
            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackPressed() {
                CommentService.LIZ.getClass();
                if (!CommentServiceImpl.LLLL().LJJLJ(this.LIZ.getQContext().context())) {
                    C565630M0g c565630M0g = AbstractC21647719h2.w;
                    FragmentActivity fragmentActivityActivity = this.LIZ.getQContext().activity();
                    c565630M0g.getClass();
                    AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityActivity);
                    if (abstractC21647719h2LIZ.isCurrentPager("page_feed")) {
                        C1068460dnl c1068460dnl = (C1068460dnl) this.LIZ.b.getValue();
                        c1068460dnl.getClass();
                        c1068460dnl.n.setValue("system_back");
                    } else {
                        abstractC21647719h2LIZ.Hl1(C1BQP.LIZ(), "page_feed", true);
                    }
                }
                try {
                    C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.searcharticle.de.pre.ArticleHandleBackPressPresenter$registerEvent$1", "com_ss_android_ugc_aweme_searcharticle_detail_presenter_ArticleHandleBackPressPresenter$registerEvent$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                super(true);
            }
        });
    }
}
