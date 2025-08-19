package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter;

import X.C0Z8X;
import X.C10838045p;
import X.C862590Xlu;
import X.C866160Xrf;
import X.C866170Xrg;
import X.C866180Xrh;
import X.InterfaceC1971307h6;
import Y.AObserverS251S0100000_21;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardMaskPresenter;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class SearchCardMaskPresenter extends SearchCardBasePresenter {
    public static final Lazy<Double> p = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(277));
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9460m = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 471));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 470));
    public final C866160Xrf o = new InterfaceC1971307h6() { // from class: X.0Xrf
        @Override // X.InterfaceC1971307h6
        public final void LLLLLJLJLL(Set<String> aidSet) {
            String aid;
            Aweme aweme;
            Aweme aweme2;
            Intrinsics.checkNotNullParameter(aidSet, "aidSet");
            SearchCardMaskPresenter searchCardMaskPresenter = this.a;
            searchCardMaskPresenter.getClass();
            if (!CollectionUtils.isEmpty(aidSet)) {
                SearchCardStaggerModel searchCardStaggerModel = searchCardMaskPresenter.i;
                if (searchCardStaggerModel != null && (aweme2 = searchCardStaggerModel.f8617m) != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (CollectionsKt___CollectionsKt.contains(aidSet, aid)) {
                    searchCardMaskPresenter.o0();
                    SearchCardStaggerModel searchCardStaggerModel2 = searchCardMaskPresenter.i;
                    if (searchCardStaggerModel2 != null && (aweme = searchCardStaggerModel2.f8617m) != null) {
                        aweme.setSearchRecalled(true);
                    }
                }
            }
        }
    };

    public void c0(SmartImageView smartImageView, SearchMixFeed searchMixFeed, Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public void d0(Aweme aweme, SearchMixFeed searchMixFeed) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public final SmartImageView f0() {
        Object value = this.f9460m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
        C866160Xrf c866160Xrf = this.o;
        feedRecallHelper.getClass();
        FeedRecallHelper.LJIIIZ(c866160Xrf);
    }

    public void m0() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        View view = (View) value;
        if (view != null) {
            view.setOutlineProvider(new C10838045p(UnitUtils.dp2px(C866180Xrh.LIZ())));
            view.setClipToOutline(true);
        }
    }

    public final void o0() {
        QLiveData<Boolean> qLiveData;
        C866170Xrg c866170XrgU = U();
        if (c866170XrgU != null && (qLiveData = c866170XrgU.c) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
        final ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vi1);
        if (viewStub != null) {
            TimonTransmit.android_view_View_post(viewStub, new Runnable() { // from class: X.0Xlr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (this.a.l == null) {
                        viewStub.setLayoutResource(R.layout.__res_0x7f0d11a2);
                        SearchCardMaskPresenter searchCardMaskPresenter = this.a;
                        if (viewStub.getParent() == null) {
                            return;
                        } else {
                            searchCardMaskPresenter.l = viewStub.inflate();
                        }
                    }
                    View view = this.a.l;
                    if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ofj)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    }
                }
            });
        }
    }

    public final boolean e0(Aweme item) {
        Aweme aweme;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!item.getSearchRecalled()) {
            FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
            String aid = item.getAid();
            feedRecallHelper.getClass();
            if (!FeedRecallHelper.LIZIZ(aid)) {
                if (getView() instanceof ViewGroup) {
                    C866170Xrg c866170XrgU = U();
                    if (c866170XrgU != null && (qLiveData = c866170XrgU.c) != null) {
                        qLiveData.postValue(Boolean.FALSE);
                    }
                    View view = getView();
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ofj);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                        return false;
                    }
                    return false;
                }
                return false;
            }
        }
        SearchCardStaggerModel searchCardStaggerModel = this.i;
        if (searchCardStaggerModel != null && (aweme = searchCardStaggerModel.f8617m) != null) {
            aweme.setSearchRecalled(true);
        }
        o0();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public void Y(SearchCardStaggerModel model) {
        Aweme aweme;
        QLiveData<Integer> qLiveData;
        QLiveData<Pair<Integer, Integer>> qLiveData2;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme2 = model.f8617m;
        if (aweme2 != null) {
            e0(aweme2);
            m0();
            c0(f0(), V(), aweme2);
            d0(aweme2, V());
            C862590Xlu c862590Xlu = (C862590Xlu) this.b.getValue();
            if (c862590Xlu != null && (qLiveData2 = c862590Xlu.a) != null) {
                qLiveData2.setValue(new Pair<>(Integer.valueOf(f0().getWidth()), Integer.valueOf(f0().getHeight())));
            }
            C866170Xrg c866170XrgU = U();
            if (c866170XrgU != null && (qLiveData = c866170XrgU.a) != null) {
                qLiveData.setValue(Integer.valueOf(f0().getWidth()));
            }
            SearchCardStaggerModel searchCardStaggerModel = this.i;
            if (searchCardStaggerModel == null || (aweme = searchCardStaggerModel.f8617m) == null || !aweme.getSearchRecalled()) {
                FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
                C866160Xrf c866160Xrf = this.o;
                feedRecallHelper.getClass();
                FeedRecallHelper.LJII(c866160Xrf);
            }
        }
        C866170Xrg c866170XrgU2 = U();
        if (c866170XrgU2 != null) {
            c866170XrgU2.b.observe(getQContext().lifecycleOwner(), new AObserverS251S0100000_21(this, 8));
        }
    }

    public final void i0(View view, SmartImageView smartImageView) {
        if (smartImageView != null) {
            smartImageView.setVisibility(4);
        }
        k0(view, false);
    }

    public final void n0(View view, SmartImageView smartImageView) {
        if (smartImageView != null) {
            smartImageView.setVisibility(0);
        }
        k0(view, true);
    }

    public final void k0(View view, boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (z) {
            if (C0Z8X.LIZ(getView().getContext())) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getView().getContext(), R.color.__res_0x7f06010e);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1A161823");
            }
            if (view != null) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor});
                gradientDrawable.setShape(0);
                gradientDrawable.setGradientType(0);
                view.setBackground(gradientDrawable);
                view.setVisibility(0);
                return;
            }
            return;
        }
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }
}
