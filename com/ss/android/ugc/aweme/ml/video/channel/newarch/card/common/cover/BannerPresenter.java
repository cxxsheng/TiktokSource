package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.cover;

import X.AbstractC2204171B8i;
import X.C1B63;
import X.C1B73;
import X.C1BCQ;
import X.C2203431B5m;
import X.C2203771B6u;
import X.C2203791B6w;
import X.InterfaceC2221808gP;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.DuxBanner;
import com.bytedance.dux.indicator.DuxCarouselIndicator;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.banner.BigBannerViewHolder;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLC2FeedAttachFixExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVBannerListExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.cover.BannerPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLListBannerUtils;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.MediumVideoBannerStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class BannerPresenter extends AbstractC2204171B8i {
    public View a;
    public DuxBanner b;
    public DuxCarouselIndicator c;
    public boolean d;
    public Job f;
    public List<MediumVideoBannerStruct> g;
    public C1B73 i;
    public boolean e = true;
    public int h = -1;
    public final C2203791B6w j = new LifecycleEventObserver() { // from class: X.1B6w
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
            Intrinsics.checkNotNullParameter(event, "event");
            int i = C09AZ.LIZ[event.ordinal()];
            DuxBanner duxBanner = null;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        DuxBanner duxBanner2 = this.a.b;
                        if (duxBanner2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                        } else {
                            duxBanner = duxBanner2;
                        }
                        duxBanner.release();
                        return;
                    }
                    return;
                }
                this.a.LIZLLL();
                C1B73 c1b73 = this.a.i;
                if (c1b73 != null) {
                    c1b73.run();
                }
                this.a.i = null;
                return;
            }
            Job job = this.a.f;
            if (job == null) {
                return;
            }
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    };

    public final void LIZIZ() {
        Job job = this.f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f = BuildersKt__Builders_commonKt.launch$default(getPageContext().LLJIJIL(), null, null, new BannerPresenter$playDone$1(this, null), 3, null);
    }

    public final void LIZLLL() {
        DuxBanner duxBanner = this.b;
        if (duxBanner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            duxBanner = null;
        }
        if (duxBanner.getItemCount() > 1) {
            Job job = this.f;
            if (job == null || !job.isActive()) {
                LIZIZ();
            }
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewDetached() {
        super.onViewDetached();
        this.e = false;
        Job job = this.f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        getPageContext().getLifecycle().removeObserver(this.j);
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewAttached() {
        super.onViewAttached();
        this.e = true;
        LIZLLL();
        getPageContext().getLifecycle().removeObserver(this.j);
        getPageContext().getLifecycle().addObserver(this.j);
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() {
        super.onViewRecycled();
        DuxBanner duxBanner = this.b;
        DuxBanner duxBanner2 = null;
        if (duxBanner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            duxBanner = null;
        }
        int currentItem = duxBanner.getViewPager2().getCurrentItem();
        DuxBanner duxBanner3 = this.b;
        if (duxBanner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
        } else {
            duxBanner2 = duxBanner3;
        }
        duxBanner2.setTag(R.id.rge, Integer.valueOf(currentItem));
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardDisplay(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardDisplay(contextState);
        LIZLLL();
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardGone(contextState);
        Job job = this.f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final void LIZ(int i) {
        MediumVideoBannerStruct mediumVideoBannerStruct;
        boolean z;
        float fFloatValue = getCardContext().f8796m.invoke().floatValue();
        DuxBanner duxBanner = this.b;
        DuxBanner duxBanner2 = null;
        if (duxBanner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            duxBanner = null;
        }
        int currentItem = duxBanner.getCurrentItem();
        int i2 = this.h;
        int i3 = currentItem - i2;
        if (i2 == -1) {
            fFloatValue = 1.0f;
            i3 = 0;
        }
        List<MediumVideoBannerStruct> list = this.g;
        if (list == null || list.size() <= 1) {
            i3 = 0;
        }
        List<MediumVideoBannerStruct> list2 = this.g;
        if (list2 != null) {
            mediumVideoBannerStruct = list2.get(i);
        } else {
            mediumVideoBannerStruct = null;
        }
        LIZIZ();
        if (mediumVideoBannerStruct != null) {
            if (fFloatValue >= 0.5d) {
                z = true;
            } else {
                z = false;
            }
            getCardContext().M70(new C2203431B5m(i, i3, this.d, z, mediumVideoBannerStruct), IDispatcher.EventType.NONE);
        }
        DuxBanner duxBanner3 = this.b;
        if (duxBanner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
        } else {
            duxBanner2 = duxBanner3;
        }
        this.h = duxBanner2.getCurrentItem();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.dux.banner.DuxBanner] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        ?? EmptyList;
        Integer num;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        MLListBannerUtils mLListBannerUtils = MLListBannerUtils.LIZ;
        List<MediumVideoBannerStruct> listLJ = MLListBannerUtils.LJ(aweme);
        this.g = listLJ;
        DuxBanner duxBanner = null;
        if (listLJ != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
            Iterator it = listLJ.iterator();
            while (it.hasNext()) {
                C2203771B6u c2203771B6u = new C2203771B6u(aweme, (MediumVideoBannerStruct) it.next());
                c2203771B6u.c = getCardContext();
                c2203771B6u.d = getPageContext();
                EmptyList.add(c2203771B6u);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        DuxBanner duxBanner2 = this.b;
        ?? r0 = duxBanner2;
        if (duxBanner2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            r0 = 0;
        }
        r0.setData(EmptyList);
        DuxBanner duxBanner3 = this.b;
        if (duxBanner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            duxBanner3 = null;
        }
        Object tag = duxBanner3.getTag(R.id.rge);
        if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
            int iIntValue = num.intValue();
            DuxBanner duxBanner4 = this.b;
            if (duxBanner4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                duxBanner4 = null;
            }
            duxBanner4.LJIILIIL(iIntValue, false);
        }
        DuxCarouselIndicator duxCarouselIndicator = this.c;
        if (duxCarouselIndicator != null) {
            DuxBanner duxBanner5 = this.b;
            if (duxBanner5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            } else {
                duxBanner = duxBanner5;
            }
            duxCarouselIndicator.setViewPager2(duxBanner.getViewPager2(), EmptyList.size());
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(final View itemView) {
        C1B63 c1b63;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        this.a = itemView;
        View rootView = getRootView();
        Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type com.bytedance.dux.banner.DuxBanner");
        DuxBanner duxBanner = (DuxBanner) rootView;
        this.b = duxBanner;
        DuxBanner duxBanner2 = null;
        if (duxBanner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            duxBanner = null;
        }
        ViewGroup.LayoutParams layoutParams = duxBanner.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.height = -1;
            marginLayoutParams.width = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBanner, marginLayoutParams);
            this.c = (DuxCarouselIndicator) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.indicator);
            DuxBanner duxBanner3 = this.b;
            if (duxBanner3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                duxBanner3 = null;
            }
            duxBanner3.setTag(R.id.rge, null);
            DuxBanner duxBanner4 = this.b;
            if (duxBanner4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                duxBanner4 = null;
            }
            duxBanner4.registerViewHolder(BigBannerViewHolder.k);
            DuxBanner duxBanner5 = this.b;
            if (duxBanner5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                duxBanner5 = null;
            }
            duxBanner5.setInfiniteSwitchEnabled(true);
            DuxBanner duxBanner6 = this.b;
            if (duxBanner6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                duxBanner6 = null;
            }
            duxBanner6.LJ();
            DuxBanner duxBanner7 = this.b;
            if (duxBanner7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                duxBanner7 = null;
            }
            duxBanner7.setDelayAfterUserTouch(MLVBannerListExp.LIZIZ().LIZJ());
            DuxBanner duxBanner8 = this.b;
            if (duxBanner8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                duxBanner8 = null;
            }
            duxBanner8.initViewPager2();
            if (MLVBannerListExp.LIZIZ().LJII() > 0) {
                DuxBanner duxBanner9 = this.b;
                if (duxBanner9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                    duxBanner9 = null;
                }
                duxBanner9.setCustomSwitchDuration(MLVBannerListExp.LIZIZ().LJII());
            }
            DuxBanner duxBanner10 = this.b;
            if (duxBanner10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                duxBanner10 = null;
            }
            duxBanner10.setBannerItemClickListener(new InterfaceC2221808gP() { // from class: X.1B6s
                @Override // X.InterfaceC2221808gP
                public final void LIZ(int i, BannerData data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    DuxBanner duxBanner11 = this.LIZ.b;
                    if (duxBanner11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                        duxBanner11 = null;
                    }
                    if (NoDoubleClickUtils.isDoubleClick(duxBanner11)) {
                        return;
                    }
                    this.LIZ.getCardContext().M70(new C2203441B5n(i, ((C2203771B6u) data).b), IDispatcher.EventType.NONE);
                }
            });
            DuxBanner duxBanner11 = this.b;
            if (duxBanner11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            } else {
                duxBanner2 = duxBanner11;
            }
            duxBanner2.setOnPageChangeListener(new ViewPager2.OnPageChangeCallback() { // from class: X.1B72
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageScrollStateChanged(int i) {
                    if (i != 0) {
                        if (i == 1) {
                            this.a.d = true;
                            return;
                        }
                        return;
                    }
                    this.a.d = false;
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageSelected(int i) {
                    super.onPageSelected(i);
                    if (C1292660jdN.LIZ()) {
                        this.a.LIZ(i);
                    } else {
                        BannerPresenter bannerPresenter = this.a;
                        bannerPresenter.i = new C1B73(bannerPresenter, i);
                    }
                }
            });
            ViewGroup.LayoutParams layoutParams2 = itemView.getLayoutParams();
            if (((Boolean) MLC2FeedAttachFixExp.LIZ.getValue()).booleanValue() && (layoutParams2 instanceof GridLayoutManager.LayoutParams) && (c1b63 = getPageContext().getViewContext().LIZ) != null) {
                c1b63.LJII(new C1BCQ() { // from class: X.1B6z
                    @Override // X.C1BCQ
                    public final void LIZIZ(C2ItemViewHolder vh) {
                        Intrinsics.checkNotNullParameter(vh, "vh");
                    }

                    @Override // X.C1BCQ
                    public final void LIZ(RecyclerView.ViewHolder vh) {
                        Intrinsics.checkNotNullParameter(vh, "vh");
                        if (Intrinsics.areEqual(itemView, vh.itemView)) {
                            this.onViewDetached();
                        }
                    }

                    @Override // X.C1BCQ
                    public final void LIZJ(RecyclerView.ViewHolder vh) {
                        Intrinsics.checkNotNullParameter(vh, "vh");
                        if (Intrinsics.areEqual(vh.itemView, itemView)) {
                            this.onViewAttached();
                        }
                    }

                    @Override // X.C1BCQ
                    public final void onViewRecycled(RecyclerView.ViewHolder vh) {
                        Intrinsics.checkNotNullParameter(vh, "vh");
                        if (Intrinsics.areEqual(itemView, vh.itemView)) {
                            View view = itemView;
                            final BannerPresenter bannerPresenter = this;
                            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1B70
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1B63 c1b632 = bannerPresenter.getPageContext().getViewContext().LIZ;
                                    if (c1b632 != null) {
                                        c1b632.LIZIZ(this);
                                    }
                                }
                            });
                        }
                    }

                    @Override // X.C1BCQ
                    public final void LIZLLL(RecyclerView.ViewHolder vh, C2Model c2Model, int i) {
                        Intrinsics.checkNotNullParameter(vh, "vh");
                    }
                });
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }
}
