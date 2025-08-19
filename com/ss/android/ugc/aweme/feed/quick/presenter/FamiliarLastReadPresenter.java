package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C021L;
import X.C1024430cek;
import X.C1024440cel;
import X.C1024490ceq;
import X.C1024530ceu;
import X.C21629519e6;
import X.C817760Vvn;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.familiar.innerview.toptip.update.UnreadTipsManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FamiliarLastReadPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.statistics.PageSelectStatistics;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FamiliarLastReadPresenter extends C1024530ceu {

    /* renamed from: t, reason: collision with root package name */
    public boolean f10014t;
    public TextView u;

    @Override // X.C1024530ceu
    public final void X() {
        c0();
    }

    static {
        new Object() { // from class: X.0ces
        };
    }

    public final void c0() {
        TextView textView;
        TextView textView2 = this.u;
        if ((textView2 == null || textView2.getVisibility() != 8) && (textView = this.u) != null) {
            textView.setVisibility(8);
            UIUtils.expandClickRegion(textView, 0, 0, 0, 0);
        }
    }

    @Override // X.C1024530ceu
    public final void V(boolean z) {
        View view = this.f2818m;
        if (view != null && view.getVisibility() == 0) {
            if (z) {
                C1024440cel.LIZIZ = -1;
                C1024440cel.LJII = null;
                C1024440cel.LJI = null;
            }
            super.V(z);
        }
    }

    @Override // X.C1024530ceu, X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new Observer() { // from class: X.0cer
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    Aweme awemeLJJJJI;
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    FamiliarLastReadPresenter familiarLastReadPresenter = this.a;
                    familiarLastReadPresenter.f10014t = zBooleanValue;
                    if (zBooleanValue && C1024440cel.LIZ.LIZIZ(familiarLastReadPresenter.h, familiarLastReadPresenter.W())) {
                        View view = this.a.f2818m;
                        if (view != null && view.getVisibility() == 0) {
                            return;
                        }
                        FamiliarLastReadPresenter familiarLastReadPresenter2 = this.a;
                        VideoItemParams videoItemParams = familiarLastReadPresenter2.videoItemParams;
                        if (videoItemParams != null) {
                            awemeLJJJJI = videoItemParams.LJJJJI();
                        } else {
                            awemeLJJJJI = null;
                        }
                        familiarLastReadPresenter2.Z(C21629519e6.LJJLIIIJLJLI(awemeLJJJJI));
                        return;
                    }
                    this.a.V(false);
                }
            });
        }
    }

    @Override // X.C1024530ceu, X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.initView(rootView);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1_x_res_0x7f0ab806);
        this.u = textView;
        if (textView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView, new ALambdaS907S0100000_23(this, 390));
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        String eventType;
        Aweme awemeLJJJJI;
        Aweme aweme;
        String aid;
        C1024440cel c1024440cel = C1024440cel.LIZ;
        String str = "";
        if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
            eventType = "";
        }
        Integer numValueOf = null;
        if (videoItemParams != null && (((awemeLJJJJI = videoItemParams.LJJJJI()) != null && (aid = awemeLJJJJI.getAid()) != null) || ((aweme = videoItemParams.getAweme()) != null && (aid = aweme.getAid()) != null))) {
            str = aid;
        }
        if (!c1024440cel.LIZIZ(eventType, str) || (C21629519e6.LJIJI(this.j) && !this.f10014t)) {
            View view = this.f2818m;
            if (view != null) {
                view.setVisibility(8);
            }
            c0();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowNewFamiliarLastReadView: position ");
        if (videoItemParams != null) {
            numValueOf = Integer.valueOf(videoItemParams.LJIJ());
        }
        sb.append(numValueOf);
        sb.append(" aid ");
        sb.append(W());
        sb.append(" show ");
        StringBuilderCache.release(sb);
    }

    @Override // X.C1024530ceu
    public final void Z(boolean z) {
        Pair pair;
        String strLJFF;
        C021L c021lLIZIZ;
        String aid;
        String aid2;
        C021L c021lLIZIZ2;
        super.Z(z);
        if (true == SettingsManager.getInstance().getBooleanValue("familiar_feed_fold_feed_enable", false)) {
            C1024430cek c1024430cek = C1024440cel.LIZLLL;
            if (c1024430cek != null && (c021lLIZIZ2 = c1024430cek.LIZIZ()) != null) {
                Integer numLIZ = c021lLIZIZ2.LIZ();
                if (numLIZ != null && numLIZ.intValue() == 1) {
                    pair = new Pair(Boolean.TRUE, "");
                } else {
                    pair = new Pair(Boolean.FALSE, "数据不满足，不能展示");
                }
            } else {
                pair = new Pair(Boolean.FALSE, "数据为空，不能展示");
            }
        } else {
            pair = new Pair(Boolean.FALSE, "实验未命中，不能展示");
        }
        if (!((Boolean) pair.getFirst()).booleanValue()) {
            pair.getSecond();
            c0();
        } else {
            TextView textView = this.u;
            if (textView == null || textView.getVisibility() != 0) {
                TextView textView2 = this.u;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                    C1024430cek c1024430cek2 = C1024440cel.LIZLLL;
                    if (c1024430cek2 != null && (c021lLIZIZ = c1024430cek2.LIZIZ()) != null) {
                        strLJFF = c021lLIZIZ.LIZLLL();
                    } else {
                        strLJFF = null;
                    }
                    if (TextUtils.isEmpty(strLJFF)) {
                        strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112ec0);
                    }
                    textView2.setText(strLJFF);
                    int iDp2px = UnitUtils.dp2px(8.0d);
                    int i = -iDp2px;
                    UIUtils.expandClickRegion(textView2, i, i, iDp2px, iDp2px);
                }
                C1024490ceq.LIZ("show");
            }
        }
        C1024440cel.LIZJ = true;
        C1024440cel.LJFF = C1024440cel.LIZIZ;
        Aweme aweme = C1024440cel.LJII;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C1024440cel.LJ = aid;
        if (z) {
            Aweme aweme2 = C1024440cel.LJII;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            C1024440cel.LJI = aid2;
        }
        ApmAgent.monitorEvent("familiar_feed_reach_end_guide", null, null, null);
        ((Keva) PageSelectStatistics.LIZ.getValue()).storeLong("familiar_last_show_last_read_view_time", System.currentTimeMillis() / 1000);
        UnreadTipsManager.LIZ = true;
    }
}
