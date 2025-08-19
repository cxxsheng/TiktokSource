package com.ss.android.ugc.aweme.ml.video.channel.card;

import X.C09CB;
import X.C0M4N;
import X.C1687080ttX;
import X.C1701930uHU;
import X.C1702030uHe;
import X.C1B52;
import X.C1B85;
import X.C2203771B6u;
import X.InterfaceC2221808gP;
import Y.ACListenerS26S0200000_13;
import android.util.Range;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.DuxBanner;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.indicator.DuxCarouselIndicator;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.ml.video.channel.banner.BigBannerViewHolder;
import com.ss.android.ugc.aweme.ml.video.channel.card.MLChannelBannerListBigCard;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLC2FeedAttachFixExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVBannerListExp;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.utils.RealTimeBannerUtils;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLListBannerUtils;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.GofeedBizStruct;
import com.ss.ugc.aweme.MediumVideoBannerStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class MLChannelBannerListBigCard extends C09CB {
    public final Fragment d;
    public FixedRatioFrameLayout e;
    public DuxBanner f;
    public DuxImageView g;
    public DuxCarouselIndicator h;
    public boolean i;
    public Job j;
    public List<MediumVideoBannerStruct> k;
    public boolean l;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d25c6;
    }

    public final void LJ() {
        Job job = this.j;
        if (job == null || !job.isActive()) {
            LIZLLL();
        }
    }

    public final void LIZLLL() {
        Job job = this.j;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Lifecycle lifecycle = this.d.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        this.j = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), null, null, new MLChannelBannerListBigCard$playDone$1(this, null), 3, null);
    }

    public MLChannelBannerListBigCard(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = fragment;
        this.l = true;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        if ((c2Model instanceof C1687080ttX) && MLVBannerListExp.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardGone(contextState);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onCreateCard(final View itemView) {
        C2Feed c2Feed;
        C2Adapter c2Adapter;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCreateCard(itemView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bnh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (FixedRatioFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rgd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (DuxBanner) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bnb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.indicator);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = (DuxCarouselIndicator) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        MLChannelFirstBannerUtils.LIZIZ("banner_big_card_has_created", "");
        FixedRatioFrameLayout fixedRatioFrameLayout = this.e;
        if (fixedRatioFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerContainer");
            fixedRatioFrameLayout = null;
        }
        fixedRatioFrameLayout.setFixRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        DuxBanner duxBanner = this.f;
        if (duxBanner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            duxBanner = null;
        }
        duxBanner.registerViewHolder(BigBannerViewHolder.k);
        DuxBanner duxBanner2 = this.f;
        if (duxBanner2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            duxBanner2 = null;
        }
        duxBanner2.setInfiniteSwitchEnabled(true);
        DuxBanner duxBanner3 = this.f;
        if (duxBanner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            duxBanner3 = null;
        }
        duxBanner3.LJ();
        DuxBanner duxBanner4 = this.f;
        if (duxBanner4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            duxBanner4 = null;
        }
        duxBanner4.setDelayAfterUserTouch(MLVBannerListExp.LIZIZ().LIZJ());
        DuxBanner duxBanner5 = this.f;
        if (duxBanner5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            duxBanner5 = null;
        }
        duxBanner5.initViewPager2();
        DuxBanner duxBanner6 = this.f;
        if (duxBanner6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            duxBanner6 = null;
        }
        duxBanner6.setBannerItemClickListener(new InterfaceC2221808gP() { // from class: X.1B5l
            @Override // X.InterfaceC2221808gP
            public final void LIZ(int i, BannerData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                C2203771B6u c2203771B6u = (C2203771B6u) data;
                MLChannelBannerListBigCard mLChannelBannerListBigCard = this.LIZ;
                Aweme aweme = c2203771B6u.a;
                MediumVideoBannerStruct mediumVideoBannerStruct = c2203771B6u.b;
                DuxBanner duxBanner7 = mLChannelBannerListBigCard.f;
                if (duxBanner7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                    duxBanner7 = null;
                }
                SmartRouter.buildRoute(duxBanner7.getContext(), mediumVideoBannerStruct.landingSchema).open();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
                eventMapBuilderNewBuilder.appendParam("config_id", mediumVideoBannerStruct.confId);
                eventMapBuilderNewBuilder.appendParam("config_source", "gaia");
                eventMapBuilderNewBuilder.appendParam("show_order", "0");
                eventMapBuilderNewBuilder.appendParam("config_show_order", i);
                eventMapBuilderNewBuilder.appendParam("video_source", "op_config");
                eventMapBuilderNewBuilder.appendParam("is_medium_video_page", ProfileManager.VERSION);
                eventMapBuilderNewBuilder.appendParam("card_type", "large");
                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_mediumvideo");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_client_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.card.MLChannelBannerListBigCard", "com.ss.android.ugc.aweme.ml.video.channel.card.MLChannelBannerListBigCard", "onBannerRoute", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/ugc/aweme/MediumVideoBannerStruct;I)V", "0");
            }
        });
        if (MLVBannerListExp.LIZIZ().LJII() > 0) {
            DuxBanner duxBanner7 = this.f;
            if (duxBanner7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                duxBanner7 = null;
            }
            duxBanner7.setCustomSwitchDuration(MLVBannerListExp.LIZIZ().LJII());
        }
        DuxBanner duxBanner8 = this.f;
        if (duxBanner8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
            duxBanner8 = null;
        }
        duxBanner8.setTag(R.id.rge, null);
        if ((itemView.getLayoutParams() instanceof GridLayoutManager.LayoutParams) && ((Boolean) MLC2FeedAttachFixExp.LIZ.getValue()).booleanValue() && (c2Feed = getC2Feed()) != null && (c2Adapter = c2Feed.n) != null) {
            c2Adapter.LLLLIL(new C1B85() { // from class: X.1B6x
                @Override // X.C1B85
                public final void LIZIZ(C2ItemViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                }

                @Override // X.C1B85
                public final void LIZLLL(RecyclerView.ViewHolder vh, C2Model c2Model) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                }

                @Override // X.C1B85
                public final void LIZ(RecyclerView.ViewHolder vh) {
                    Job job;
                    Intrinsics.checkNotNullParameter(vh, "vh");
                    if (Intrinsics.areEqual(itemView, vh.itemView) && (job = this.j) != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                }

                @Override // X.C1B85
                public final void LIZJ(RecyclerView.ViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                    if (Intrinsics.areEqual(itemView, vh.itemView)) {
                        this.LJ();
                    }
                }

                @Override // X.C1B85
                public final void onViewRecycled(RecyclerView.ViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                    if (Intrinsics.areEqual(itemView, vh.itemView)) {
                        View view = itemView;
                        final MLChannelBannerListBigCard mLChannelBannerListBigCard = this;
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1B71
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C2Adapter c2Adapter2;
                                C2Feed c2Feed2 = mLChannelBannerListBigCard.getC2Feed();
                                if (c2Feed2 != null && (c2Adapter2 = c2Feed2.n) != null) {
                                    c2Adapter2.LLLLLLL(this);
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardDisplay(contextState, c2ItemViewHolder);
        LJ();
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onHolderCreated(View itemView, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onHolderCreated(itemView, holder);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onViewAttachedToWindow(C2Model c2Model, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(c2Model, holder);
        LJ();
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onViewDetachedFromWindow(C2Model c2Model, C2ItemViewHolder holder) {
        Job job;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(c2Model, holder);
        if (holder.itemView.getParent() != null && (job = this.j) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardDisplayRange(Range<Float> range, C2ItemViewHolder holder) {
        boolean z;
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(holder, "holder");
        float fFloatValue = ((Number) range.getUpper()).floatValue();
        Object lower = range.getLower();
        Intrinsics.checkNotNullExpressionValue(lower, "getLower(...)");
        if (Math.abs(fFloatValue - ((Number) lower).floatValue()) > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.l = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.bytedance.dux.banner.DuxBanner] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        C1687080ttX c1687080ttX;
        final Aweme aweme;
        Class<?> cls;
        ?? EmptyList;
        QStateViewModel qStateViewModel;
        int adapterPosition;
        Integer num;
        if ((c2Model instanceof C1687080ttX) && (c1687080ttX = (C1687080ttX) c2Model) != null && (aweme = c1687080ttX.a) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBind卡片 holder:");
            if (c2ItemViewHolder != null) {
                cls = c2ItemViewHolder.getClass();
            } else {
                cls = null;
            }
            sb.append(cls);
            sb.append(", ");
            sb.append(c2ItemViewHolder);
            Logger.d("MLChannelFirstBannerUtils", StringBuilderCache.release(sb));
            DuxBanner duxBanner = this.f;
            if (duxBanner == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                duxBanner = null;
            }
            duxBanner.setOnPageChangeListener(new ViewPager2.OnPageChangeCallback() { // from class: X.1B5k
                public int a = -1;

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageScrollStateChanged(int i) {
                    if (i != 0) {
                        if (i == 1) {
                            this.b.i = true;
                            return;
                        }
                        return;
                    }
                    this.b.i = false;
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageSelected(int i) {
                    MediumVideoBannerStruct mediumVideoBannerStruct;
                    String str;
                    int size;
                    String str2;
                    String str3;
                    List<MediumVideoBannerStruct> list;
                    List<MediumVideoBannerStruct> list2;
                    this.b.LIZLLL();
                    GofeedBizStruct gofeedBizStruct = aweme.gofeedBizFields;
                    if (gofeedBizStruct != null && (list2 = gofeedBizStruct.mediumBannerList) != null) {
                        mediumVideoBannerStruct = list2.get(i);
                    } else {
                        mediumVideoBannerStruct = null;
                    }
                    MLChannelBannerListBigCard mLChannelBannerListBigCard = this.b;
                    if (mLChannelBannerListBigCard.l) {
                        Aweme aweme2 = aweme;
                        int i2 = this.a;
                        boolean z = mLChannelBannerListBigCard.i;
                        if (i2 >= 0) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            GofeedBizStruct gofeedBizStruct2 = aweme2.gofeedBizFields;
                            if (gofeedBizStruct2 != null && (list = gofeedBizStruct2.mediumBannerList) != null) {
                                size = list.size();
                            } else {
                                size = -1;
                            }
                            if (i2 < i || (i2 == size - 1 && i == 0)) {
                                str2 = "right";
                            } else {
                                str2 = "left";
                            }
                            MLVideoCommonMobExtentionsKt.LIZ(aweme2, "homepage_mediumvideo", eventMapBuilderNewBuilder);
                            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_mediumvideo");
                            if (z) {
                                str3 = "slide";
                            } else {
                                str3 = "auto";
                            }
                            eventMapBuilderNewBuilder.appendParam("action_type", str3);
                            eventMapBuilderNewBuilder.appendParam("direction", str2);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_client_banner_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.card.MLChannelBannerListBigCard", "com.ss.android.ugc.aweme.ml.video.channel.card.MLChannelBannerListBigCard", "onBannerSwitch", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;IIZ)V", "0");
                        }
                        MLChannelBannerListBigCard mLChannelBannerListBigCard2 = this.b;
                        Aweme aweme3 = aweme;
                        mLChannelBannerListBigCard2.getClass();
                        if (mediumVideoBannerStruct != null && (str = mediumVideoBannerStruct.confId) != null) {
                            C1688560tvv c1688560tvvLIZ = C1688550tvu.LIZ("homepage_mediumvideo_banner");
                            C1B0L.LIZIZ(str);
                            Keva keva = RealTimeBannerUtils.LIZ;
                            RealTimeBannerUtils.LIZJ(mediumVideoBannerStruct.confId);
                            if (CollectionsKt___CollectionsKt.contains(c1688560tvvLIZ.LIZ, str)) {
                                C21331418Td.LIZIZ("can't trigger mob card display, aid = ".concat(str));
                            } else {
                                c1688560tvvLIZ.LIZ.add(str);
                                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                MLVideoCommonMobExtentionsKt.LIZ(aweme3, "homepage_mediumvideo", eventMapBuilderNewBuilder2);
                                eventMapBuilderNewBuilder2.appendParam("config_id", str);
                                eventMapBuilderNewBuilder2.appendParam("config_source", "gaia");
                                eventMapBuilderNewBuilder2.appendParam("show_order", "0");
                                eventMapBuilderNewBuilder2.appendParam("config_show_order", i);
                                eventMapBuilderNewBuilder2.appendParam("video_source", "op_config");
                                eventMapBuilderNewBuilder2.appendParam("is_medium_video_page", ProfileManager.VERSION);
                                eventMapBuilderNewBuilder2.appendParam("card_type", "large");
                                eventMapBuilderNewBuilder2.appendParam("enter_from", "homepage_mediumvideo");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_client_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.ml.video.channel.card.MLChannelBannerListBigCard", "com.ss.android.ugc.aweme.ml.video.channel.card.MLChannelBannerListBigCard", "onBannerDisplay", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/ugc/aweme/MediumVideoBannerStruct;I)V", "0");
                            }
                        }
                    }
                    this.a = i;
                }
            });
            MLListBannerUtils mLListBannerUtils = MLListBannerUtils.LIZ;
            List<MediumVideoBannerStruct> listLJ = MLListBannerUtils.LJ(aweme);
            this.k = listLJ;
            if (listLJ != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
                Iterator it = listLJ.iterator();
                while (it.hasNext()) {
                    EmptyList.add(new C2203771B6u(aweme, (MediumVideoBannerStruct) it.next()));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            DuxBanner duxBanner2 = this.f;
            ?? r0 = duxBanner2;
            if (duxBanner2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                r0 = 0;
            }
            r0.setData(EmptyList);
            DuxBanner duxBanner3 = this.f;
            if (duxBanner3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                duxBanner3 = null;
            }
            Object tag = duxBanner3.getTag(R.id.rge);
            if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
                int iIntValue = num.intValue();
                DuxBanner duxBanner4 = this.f;
                if (duxBanner4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                    duxBanner4 = null;
                }
                duxBanner4.LJIILIIL(iIntValue, false);
            }
            DuxCarouselIndicator duxCarouselIndicator = this.h;
            if (duxCarouselIndicator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicator");
                duxCarouselIndicator = null;
            }
            DuxBanner duxBanner5 = this.f;
            if (duxBanner5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duxBanner");
                duxBanner5 = null;
            }
            duxCarouselIndicator.setViewPager2(duxBanner5.getViewPager2(), EmptyList.size());
            DuxImageView duxImageView = this.g;
            if (duxImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeView");
                duxImageView = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS26S0200000_13(this, aweme, 70));
            PageMonitor.LIZIZ(c2Model);
            C0M4N dispatcher = getDispatcher();
            if ((dispatcher instanceof C1B52) && (qStateViewModel = (QStateViewModel) dispatcher) != null) {
                C1702030uHe c1702030uHe = C1702030uHe.LIZ;
                if (c2ItemViewHolder != null) {
                    adapterPosition = c2ItemViewHolder.getAdapterPosition();
                } else {
                    adapterPosition = -1;
                }
                c1702030uHe.LIZ(c2Model, adapterPosition, ((C1701930uHU) qStateViewModel.al1()).LIZJ);
            }
        }
    }
}
