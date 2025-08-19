package com.ss.android.ugc.aweme.pad_impl.feed.presenter;

import X.C1025120cfr;
import X.InterfaceC1659530tB6;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.util.BarrageCleanModeManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class PadFeedItemLeftBreakPointPresenter extends QPresenter {
    public boolean a;
    public C1025120cfr d;
    public boolean k;
    public VideoItemParams l;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(443));
    public final Lazy c = LazyKt__LazyJVMKt.lazy((PadFeedItemLeftBreakPointPresenter$itemLeftCleanWhiteList$2) new Function0<List<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.pad_impl.feed.presenter.PadFeedItemLeftBreakPointPresenter$itemLeftCleanWhiteList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Integer> invoke() {
            return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.id.bh4));
        }
    });
    public final long e = 500;
    public final int f = 375;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(442));
    public final Lazy h = LazyKt__LazyJVMKt.lazy((PadFeedItemLeftBreakPointPresenter$introInfoCleanWhiteList$2) new Function0<List<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.pad_impl.feed.presenter.PadFeedItemLeftBreakPointPresenter$introInfoCleanWhiteList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Integer> invoke() {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.nv7), Integer.valueOf(R.id._4lb_res_0x7f0ac672)});
        }
    });
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(441));
    public final Lazy j = LazyKt__LazyJVMKt.lazy((PadFeedItemLeftBreakPointPresenter$bottomCleanWhiteList$2) new Function0<List<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.pad_impl.feed.presenter.PadFeedItemLeftBreakPointPresenter$bottomCleanWhiteList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Integer> invoke() {
            return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.id.ig2));
        }
    });

    public final void U() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ig__res_0x7f0a3aac);
        if (viewGroup2 != null) {
            ((BarrageCleanModeManager) this.b.getValue()).LIZIZ((List) this.c.getValue(), viewGroup2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.bh4);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                ((BarrageCleanModeManager) this.g.getValue()).LIZIZ((List) this.h.getValue(), viewGroup);
            }
            ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.b4a);
            if (viewGroup3 != null) {
                ((BarrageCleanModeManager) this.i.getValue()).LIZIZ((List) this.j.getValue(), viewGroup3);
            }
            this.a = false;
        }
    }

    public final void T() {
        ViewGroup viewGroup;
        Aweme aweme;
        String eventType;
        IFeedViewHolder currentViewHolderP;
        Aweme aweme2;
        String eventType2;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        ViewGroup viewGroup2;
        Aweme aweme3;
        String eventType3;
        IFeedViewHolder currentViewHolderP2;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        InterfaceC1659530tB6 interfaceC1659530tB63;
        Aweme aweme4;
        VideoItemParams videoItemParams = this.l;
        if (videoItemParams != null && (aweme4 = videoItemParams.getAweme()) != null && aweme4.isAd()) {
            if (this.a) {
                U();
                return;
            }
            return;
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        IFeedViewHolder currentViewHolderP3 = null;
        if (DuxWindowAdaptManager.LJI(null).getHeight() < this.f) {
            if (this.a) {
                U();
            }
            if (this.a || (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ig__res_0x7f0a3aac)) == null) {
                return;
            }
            BarrageCleanModeManager barrageCleanModeManager = (BarrageCleanModeManager) this.b.getValue();
            List<Integer> list = (List) this.c.getValue();
            VideoItemParams videoItemParams2 = this.l;
            if (videoItemParams2 != null) {
                aweme = videoItemParams2.getAweme();
            } else {
                aweme = null;
            }
            VideoItemParams videoItemParams3 = this.l;
            if (videoItemParams3 != null) {
                eventType = videoItemParams3.getEventType();
            } else {
                eventType = null;
            }
            VideoItemParams videoItemParams4 = this.l;
            if (videoItemParams4 != null && (interfaceC1659530tB63 = videoItemParams4.mFeedContext) != null) {
                currentViewHolderP = interfaceC1659530tB63.getCurrentViewHolderP();
            } else {
                currentViewHolderP = null;
            }
            barrageCleanModeManager.LIZJ(viewGroup, list, aweme, eventType, currentViewHolderP);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bh4);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) && (viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                BarrageCleanModeManager barrageCleanModeManager2 = (BarrageCleanModeManager) this.g.getValue();
                List<Integer> list2 = (List) this.h.getValue();
                VideoItemParams videoItemParams5 = this.l;
                if (videoItemParams5 != null) {
                    aweme3 = videoItemParams5.getAweme();
                } else {
                    aweme3 = null;
                }
                VideoItemParams videoItemParams6 = this.l;
                if (videoItemParams6 != null) {
                    eventType3 = videoItemParams6.getEventType();
                } else {
                    eventType3 = null;
                }
                VideoItemParams videoItemParams7 = this.l;
                if (videoItemParams7 != null && (interfaceC1659530tB62 = videoItemParams7.mFeedContext) != null) {
                    currentViewHolderP2 = interfaceC1659530tB62.getCurrentViewHolderP();
                } else {
                    currentViewHolderP2 = null;
                }
                barrageCleanModeManager2.LIZJ(viewGroup2, list2, aweme3, eventType3, currentViewHolderP2);
            }
            ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.b4a);
            if (viewGroup3 != null) {
                BarrageCleanModeManager barrageCleanModeManager3 = (BarrageCleanModeManager) this.i.getValue();
                List<Integer> list3 = (List) this.j.getValue();
                VideoItemParams videoItemParams8 = this.l;
                if (videoItemParams8 != null) {
                    aweme2 = videoItemParams8.getAweme();
                } else {
                    aweme2 = null;
                }
                VideoItemParams videoItemParams9 = this.l;
                if (videoItemParams9 != null) {
                    eventType2 = videoItemParams9.getEventType();
                } else {
                    eventType2 = null;
                }
                VideoItemParams videoItemParams10 = this.l;
                if (videoItemParams10 != null && (interfaceC1659530tB6 = videoItemParams10.mFeedContext) != null) {
                    currentViewHolderP3 = interfaceC1659530tB6.getCurrentViewHolderP();
                }
                barrageCleanModeManager3.LIZJ(viewGroup3, list3, aweme2, eventType2, currentViewHolderP3);
            }
            this.a = true;
            return;
        }
        if (!this.a) {
            return;
        }
        U();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        if ((qModel instanceof VideoItemParams) && (c1025120cfr = (videoItemParams = (VideoItemParams) qModel).feedItemFragment) != null) {
            this.d = c1025120cfr;
            this.l = videoItemParams;
            if (!this.k) {
                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                C1025120cfr c1025120cfr2 = this.d;
                Intrinsics.checkNotNull(c1025120cfr2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) c1025120cfr2);
                breakPointConfig.setOrientation(2);
                OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.1DEq
                    @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                    public final void onChange(BreakPointUpdate breakPointUpdate) {
                        Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                        this.a.T();
                    }
                };
                duxWindowAdaptManager.getClass();
                DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
                this.k = true;
            }
            TimonTransmit.android_view_View_postDelayed(getView(), new Runnable() { // from class: X.1DEr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.T();
                }
            }, this.e);
        }
    }
}
