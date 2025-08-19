package com.ss.android.ugc.aweme.feed.recommenduser;

import X.C02Q0;
import X.C1025120cfr;
import X.InterfaceC1653140t0n;
import X.InterfaceC20219813xJ;
import android.content.Context;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.util.FollowQualityMonitorReporter;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class RecUserPagerViewHolder extends BaseFeedViewHolder {
    public final VideoViewHolderProducerParams h;
    public final int i;
    public final Fragment j;
    public final InterfaceC1653140t0n k;
    public Aweme l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10073m;
    public boolean n;
    public boolean o;

    @Override // X.InterfaceC1654930t3g
    public final void doAdaptation() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPause() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return this.h.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        InterfaceC1653140t0n interfaceC1653140t0n = this.k;
        if (interfaceC1653140t0n != null) {
            interfaceC1653140t0n.unbind();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        Context context = this.h.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPanelHandlePageResume() {
        this.n = true;
        this.f10073m = true;
        InterfaceC1653140t0n interfaceC1653140t0n = this.k;
        if (interfaceC1653140t0n != null) {
            interfaceC1653140t0n.LIZLLL(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        InterfaceC1653140t0n interfaceC1653140t0n = this.k;
        if (interfaceC1653140t0n != null) {
            interfaceC1653140t0n.LIZJ();
        }
        this.f10073m = false;
        InterfaceC1653140t0n interfaceC1653140t0n2 = this.k;
        if (interfaceC1653140t0n2 != null) {
            interfaceC1653140t0n2.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onDestroyView() {
        if (!ViewLeakFixV3.LIZ()) {
            return;
        }
        if (this.j.getActivity() != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = this.j.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.c);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        unBind();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onRecycle() {
        if (ViewLeakFixV3.LIZ()) {
            InterfaceC1653140t0n interfaceC1653140t0n = this.k;
            if (interfaceC1653140t0n != null) {
                interfaceC1653140t0n.onRecycle();
            }
            if (this.j.getActivity() != null && this.c != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.j.getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(this.c);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        if (aweme != null) {
            InterfaceC1653140t0n interfaceC1653140t0n = this.k;
            if (interfaceC1653140t0n != null) {
                interfaceC1653140t0n.LJFF(this.c, aweme);
            }
            this.l = aweme;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderResume(int i) {
        InterfaceC1653140t0n interfaceC1653140t0n;
        if (this.n && (interfaceC1653140t0n = this.k) != null) {
            interfaceC1653140t0n.LIZLLL(this.f10073m);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderPause(int i) {
        InterfaceC1653140t0n interfaceC1653140t0n = this.k;
        if (interfaceC1653140t0n != null) {
            interfaceC1653140t0n.LJIIIZ();
        }
        if (i != 4 && i != 5) {
            return;
        }
        this.n = false;
    }

    public RecUserPagerViewHolder(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.h = params;
        this.i = 5001;
        Fragment fragment = params.LJ;
        this.j = fragment;
        if (ViewLeakFixV3.LIZ()) {
            this.c = new C1025120cfr();
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            if (C02Q0.LIZ(childFragmentManager)) {
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(this.c, "VideoViewHolder");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            } else {
                FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction2.add(this.c, "VideoViewHolder");
                fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
            }
        }
        InterfaceC1653140t0n interfaceC1653140t0n = null;
        try {
            KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(params.LIZ, R.id.vim);
            if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof InterfaceC1653140t0n) {
                InterfaceC1653140t0n interfaceC1653140t0n2 = (InterfaceC1653140t0n) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (interfaceC1653140t0n2 != null) {
                    VideoViewHolderProducerParams videoViewHolderProducerParams = this.h;
                    interfaceC1653140t0n2.LIZ(videoViewHolderProducerParams.LJIIIIZZ, videoViewHolderProducerParams.LJ, this.c);
                    interfaceC1653140t0n = interfaceC1653140t0n2;
                }
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec18.rec83", "<i", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
        this.k = interfaceC1653140t0n;
        this.o = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        InterfaceC20219813xJ interfaceC20219813xJ;
        if (this.o) {
            this.o = false;
        }
        this.n = true;
        this.f10073m = true;
        InterfaceC1653140t0n interfaceC1653140t0n = this.k;
        if (interfaceC1653140t0n != null) {
            interfaceC1653140t0n.LIZIZ();
        }
        if (i == 0) {
            HashMap map = (HashMap) FollowQualityMonitorReporter.LIZLLL;
            if (map.containsKey(0)) {
                InterfaceC20219813xJ interfaceC20219813xJ2 = (InterfaceC20219813xJ) map.get(0);
                if (interfaceC20219813xJ2 != null) {
                    interfaceC20219813xJ2.LIZIZ();
                }
            } else if (map.containsKey(1) && (interfaceC20219813xJ = (InterfaceC20219813xJ) map.get(1)) != null) {
                interfaceC20219813xJ.LIZIZ();
            }
        }
        System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        if (aweme == null) {
            return;
        }
        bind(aweme);
    }
}
