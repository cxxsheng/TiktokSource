package com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter;

import X.AbstractC1320670kMY;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS415S0100000_28;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.FeedBottomHotListBasePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlinx.android.extensions.LayoutContainer;

/* loaded from: classes22.dex */
public abstract class FeedBottomHotListBasePresenter extends AbstractC1320670kMY implements LayoutContainer {
    public final String n = "";
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 333));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 335));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 337));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 336));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 338));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10434t = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 339));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 334));

    public abstract int LJJIZ();

    public abstract void LJJJ();

    public abstract void LJJJI();

    public String LJJIJLIJ() {
        return this.n;
    }

    @Override // X.AbstractC1320670kMY
    public final void LJJIJL() {
        QExecutor.INSTANCE.main().post(new Runnable() { // from class: X.0kMV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = this.a.getQuery().LJJIJIL();
                if (viewLJJIJIL != null && viewLJJIJIL.getVisibility() == 0) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final FeedBottomHotListBasePresenter feedBottomHotListBasePresenter = this.a;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0kMU
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String aid;
                            Long l;
                            feedBottomHotListBasePresenter.LJJJI();
                            FeedBottomHotListBasePresenter feedBottomHotListBasePresenter2 = feedBottomHotListBasePresenter;
                            String strLIZLLL = LeftBottomBarHelper.LIZLLL((TextView) feedBottomHotListBasePresenter2.f10434t.getValue());
                            String strLJJIIZ = C16EO.LJJIIZ(0, feedBottomHotListBasePresenter2.g);
                            String str = "";
                            if (strLJJIIZ == null) {
                                strLJJIIZ = "";
                            }
                            String str2 = feedBottomHotListBasePresenter2.h;
                            if (str2 != null) {
                                str = str2;
                            }
                            String strLJJIJLIJ = feedBottomHotListBasePresenter2.LJJIJLIJ();
                            Aweme aweme = feedBottomHotListBasePresenter2.g;
                            if (aweme == null || (aid = aweme.getAid()) == null) {
                                aid = GeckoXAdapter.INVALID_BUCKET_ID;
                            }
                            Aweme aweme2 = feedBottomHotListBasePresenter2.g;
                            if (aweme2 != null) {
                                l = aweme2.authorUserId;
                            } else {
                                l = null;
                            }
                            C1320800kMl.LJ(str, strLJJIJLIJ, aid, String.valueOf(l), strLIZLLL, strLJJIIZ, null, null);
                        }
                    });
                }
            }
        });
    }

    public final DmtTextView LJJIL() {
        return (DmtTextView) this.s.getValue();
    }

    @Override // kotlinx.android.extensions.LayoutContainer
    public final View getContainerView() {
        View view = getView();
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        return view;
    }

    public void onClick(View view) {
        Task.call(new ACallableS415S0100000_28(this, 16), MobClickHelper.getExecutorService());
    }

    @Override // X.AbstractC1320670kMY
    public void LJJIJIL(QModel qModel) {
        View view = (View) this.o.getValue();
        if (view != null) {
            view.setVisibility(0);
        }
        ImageView imageView = (ImageView) this.p.getValue();
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = (ImageView) this.q.getValue();
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        DmtTextView dmtTextViewLJJIL = LJJIL();
        if (dmtTextViewLJJIL != null) {
            dmtTextViewLJJIL.setVisibility(8);
        }
        DmtTextView dmtTextViewLJJIL2 = LJJIL();
        if (dmtTextViewLJJIL2 != null) {
            dmtTextViewLJJIL2.requestLayout();
        }
        View view2 = (View) this.r.getValue();
        if (view2 != null) {
            view2.requestLayout();
        }
        View view3 = (View) this.f10434t.getValue();
        if (view3 != null) {
            view3.requestLayout();
        }
        View view4 = (View) this.o.getValue();
        if (view4 != null) {
            view4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), R.color.__res_0x7f060035));
        }
        TextView textView = (TextView) this.r.getValue();
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), LJJIZ()));
        }
        TextView textView2 = (TextView) this.f10434t.getValue();
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), LJJIZ()));
        }
        DmtTextView dmtTextViewLJJIL3 = LJJIL();
        if (dmtTextViewLJJIL3 != null) {
            dmtTextViewLJJIL3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), LJJIZ()));
        }
        View view5 = (View) this.q.getValue();
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS40S0100000_2(this, 2341));
        }
        View containerView = getContainerView();
        if (containerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(containerView, new ACListenerS40S0100000_2(this, 2342));
        }
    }
}
