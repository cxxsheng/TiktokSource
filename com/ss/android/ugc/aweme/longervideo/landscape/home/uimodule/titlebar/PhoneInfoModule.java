package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.titlebar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextClock;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes12.dex */
public final class PhoneInfoModule extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PhoneInfoModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 0;
    }

    public PhoneInfoModule() {
        super(R.id.p7k, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new LandscapeFragmentBasePresenter(fragment) { // from class: X.0VvC
            public boolean u;

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLIIIIL() {
                this.j = true;
                if (!this.u) {
                    return;
                }
                LLLIILIL();
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
            public final void onUnBind() {
                super.onUnBind();
                this.u = false;
                EventBusWrapper.unregister(this);
            }

            public final void LLLIILIL() {
                Pair pair;
                if (NetworkUtils.LJFF(getQContext().context())) {
                    pair = TuplesKt.to(Integer.valueOf(R.drawable.__res_0x7f08443d), "WIFI");
                } else {
                    pair = TuplesKt.to(Integer.valueOf(R.drawable.__res_0x7f08442d), "流量");
                }
                int iIntValue = ((Number) pair.getFirst()).intValue();
                String str = (String) pair.getSecond();
                Query queryFind = getQuery().find(R.id.p7i);
                queryFind.image(iIntValue);
                queryFind.view().setContentDescription(str);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                new AnimatorListenerAdapter() { // from class: X.0VvD
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        View view;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (animation instanceof ObjectAnimator) {
                            Object target = ((ObjectAnimator) animation).getTarget();
                            if ((target instanceof View) && (view = (View) target) != null) {
                                ViewExtensionsKt.LJIIIIZZ(view);
                            }
                        }
                    }
                };
                new AnimatorListenerAdapter() { // from class: X.0VvE
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        View view;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (animation instanceof ObjectAnimator) {
                            Object target = ((ObjectAnimator) animation).getTarget();
                            if ((target instanceof View) && (view = (View) target) != null) {
                                ViewExtensionsKt.makeGone(view);
                            }
                        }
                    }
                };
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onNetStateChangeEvent(C459680Htb event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (!this.u || !this.j) {
                    return;
                }
                LLLIILIL();
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLFZ(View view, QModel qModel) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.u = true;
                EventBusWrapper.register(this);
                LLLIILIL();
                LLJZ().Z.observe(getQContext().lifecycleOwner(), new C03JH(new ALambdaS894S0100000_10(this, 23)));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p76);
        if (viewGroup == null) {
            return;
        }
        TextClock textClock = new TextClock(view.getContext());
        textClock.setTextColor(-1);
        textClock.setTextSize(1, 11.0f);
        textClock.setFormat12Hour("HH:mm");
        textClock.setFormat24Hour("HH:mm");
        viewGroup.addView(textClock);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2324, viewGroup, false);
    }
}
