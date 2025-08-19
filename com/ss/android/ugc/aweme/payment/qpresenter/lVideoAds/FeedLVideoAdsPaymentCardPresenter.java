package com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds;

import X.C1102804Cx;
import X.C1684710tpi;
import X.C1691750u14;
import X.C1692470u2E;
import X.C1692520u2J;
import X.C1694220u53;
import X.C960790b06;
import X.C960800b07;
import X.InterfaceC1685090tqK;
import X.InterpolatorC1218690hi4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.FeedLVideoAdsPaymentCardPresenter;
import com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentCardStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ActorInfoStruct;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedLVideoAdsPaymentCardPresenter extends AbsLVideoAdsPaymentPresenter {
    public final View E;
    public final View F;
    public View G;
    public SmartImageView H;
    public DuxImageView I;

    /* renamed from: J, reason: collision with root package name */
    public DuxTextView f11541J;
    public boolean L;

    /* renamed from: O, reason: collision with root package name */
    public boolean f11542O;
    public volatile boolean K = true;
    public int M = 1;
    public final Lazy N = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 255));

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1348700l5l
    public final void LJJIZ() {
        super.LJJIZ();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 809));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter
    public final void LJJJJ() {
        super.LJJJJ();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 807));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter
    public final void LJJJIL() {
        MutableLiveData<AdsPaymentCardStatus> mutableLiveData;
        super.LJJJIL();
        this.K = true;
        C1691750u14 c1691750u14 = (C1691750u14) this.N.getValue();
        if (c1691750u14 != null && (mutableLiveData = c1691750u14.a) != null) {
            mutableLiveData.postValue(AdsPaymentCardStatus.HIDE);
        }
    }

    public final void LJJJZ() {
        View view = this.E;
        if (view != null && this.G != null) {
            this.f11542O = false;
            ViewExtensionsKt.LJIIIIZZ(view);
            View view2 = this.G;
            if (view2 != null) {
                ViewExtensionsKt.makeGone(view2);
            }
        }
    }

    public final Map<String, String> LJJJLL() {
        CePaidEntrance cePaidEntrance;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_double_list", "0");
        linkedHashMap.put("ce_button_status", CeButtonStatus.EMPHASIZE.getValue());
        if (this.M == 2) {
            cePaidEntrance = CePaidEntrance.AGAIN_BLOCK;
        } else {
            cePaidEntrance = CePaidEntrance.BLOCK_BUTTON;
        }
        linkedHashMap.put("ce_paid_entrance", cePaidEntrance.getValue());
        return linkedHashMap;
    }

    public final void LJJL() {
        View view = this.F;
        if (view != null) {
            view.setTranslationY(0.0f);
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }
        View view2 = this.E;
        if (view2 != null) {
            view2.setTranslationY(0.0f);
            view2.setAlpha(1.0f);
            view2.setVisibility(0);
        }
        View view3 = this.G;
        if (view3 != null) {
            view3.setTranslationY(0.0f);
            view3.setAlpha(1.0f);
            view3.setVisibility(8);
        }
    }

    public final void LJJLIIIIJ() {
        if (this.E != null && this.G != null && !this.L) {
            this.f11542O = true;
            Map<String, String> mapLJJJLL = LJJJLL();
            InterfaceC1685090tqK interfaceC1685090tqKLJJJJZ = LJJJJZ();
            if (interfaceC1685090tqKLJJJJZ != null) {
                String mEventType = this.i;
                Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
                interfaceC1685090tqKLJJJJZ.LJIJ(mEventType, "ce_iaacontent_button_show", mapLJJJLL);
            }
            LJJJJLI("###showPaymentCard### 展示付费卡片");
            ViewExtensionsKt.makeGone(this.E);
            View view = this.G;
            if (view != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
            }
            if (this.u != null) {
                LJJLI();
            }
        }
    }

    public final void LJJLI() {
        List<String> listEmptyList;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String strJoinToString$default;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct2;
        List<ActorInfoStruct> list;
        LVideoBriefStruct lVideoBriefStruct3;
        AlbumInfoStruct albumInfoStruct3;
        TextView textView = (TextView) getQuery().LJIIJ(R.id.uqu).LJJIJL();
        if (textView != null) {
            ArrayList arrayList = new ArrayList();
            Aweme aweme2 = this.u;
            if (aweme2 == null || (lVideoBriefStruct3 = aweme2.lvideoBrief) == null || (albumInfoStruct3 = lVideoBriefStruct3.albumInfo) == null || (listEmptyList = albumInfoStruct3.categoryStrType) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if ((listEmptyList == null || listEmptyList.isEmpty()) && ((aweme = this.u) == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (listEmptyList = albumInfoStruct.categoryStrTopic) == null)) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!listEmptyList.isEmpty()) {
                arrayList.add(CollectionsKt___CollectionsKt.joinToString$default(listEmptyList, " ", null, null, 0, null, null, 62, null));
            }
            Aweme aweme3 = this.u;
            if (aweme3 != null && (lVideoBriefStruct2 = aweme3.lvideoBrief) != null && (albumInfoStruct2 = lVideoBriefStruct2.albumInfo) != null && (list = albumInfoStruct2.actorList) != null) {
                ArrayList arrayList2 = new ArrayList();
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    } else {
                        if (i < 3) {
                        }
                        i = i2;
                    }
                    arrayList2.add(obj);
                    i = i2;
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((ActorInfoStruct) it.next()).name);
                }
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, " ", null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            arrayList.add(strJoinToString$default);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable drawable = getQContext().context().getDrawable(R.drawable.__res_0x7f084403);
            if (drawable != null) {
                drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                String str = (String) next;
                if (str != null && str.length() != 0) {
                    arrayList4.add(next);
                }
            }
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                String str2 = (String) it3.next();
                if (spannableStringBuilder.length() != 0 && drawable != null) {
                    spannableStringBuilder.append('|');
                    spannableStringBuilder.setSpan(new CenterImageSpan(drawable), StringsKt__StringsKt.getLastIndex(spannableStringBuilder), spannableStringBuilder.length(), 17);
                }
                spannableStringBuilder.append((CharSequence) str2);
            }
            textView.setText(spannableStringBuilder);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJII(C960790b06 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        View view = this.G;
        if (view != null && view.getVisibility() == 0) {
            this.L = true;
        }
        LJJJZ();
        this.K = true;
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJFF(C1694220u53 params) {
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        List<EpisodeHighlight> list;
        Intrinsics.checkNotNullParameter(params, "params");
        this.L = true;
        LJJJZ();
        Aweme aweme2 = this.u;
        if (aweme2 != null && aweme2.isCopyRightLongVideo() && CoCreatorUtils.LJI(this.u) == -1 && (aweme = this.u) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (list = episodeInfoStructNew.highlights) != null && list.size() >= 3 && !C1692520u2J.LIZIZ.LJ(this.u)) {
            ILongVideoPlusService.LIZ.getClass();
            Class<? extends QUIModule> clsLIZ = ILongVideoPlusService.Companion.LIZ().LIZ();
            if (clsLIZ != null) {
                getQContext().getUiManager().setVisibility(clsLIZ, 0);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJIILIIL(C1684710tpi params) {
        MutableLiveData<AdsPaymentCardStatus> mutableLiveData;
        View view;
        MutableLiveData<AdsPaymentCardStatus> mutableLiveData2;
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.L) {
            LJJJJLI("onBlockShow not show card because of hasClosedCard");
            return;
        }
        this.M = params.LIZ;
        if (this.f11542O) {
            LJJJJLI("onBlockShow not show card because of already shown");
            return;
        }
        if (this.K && (view = this.G) != null && !CJPayKotlinExtensionsKt.isVisible(view)) {
            LJJJJLI("### 展示付费卡片");
            this.K = false;
            this.f11542O = true;
            if (this.F != null && this.E != null && this.G != null) {
                InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.F, "translationY", 0.0f, C1102804Cx.LIZIZ(getView().getContext(), 20));
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0ty7
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        ViewExtensionsKt.makeGone(this.a.E);
                        View view2 = this.a.G;
                        if (view2 != null) {
                            ViewExtensionsKt.LJIIIIZZ(view2);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        ViewExtensionsKt.LJIIIIZZ(this.a.E);
                        ViewExtensionsKt.LJIIIIZZ(this.a.F);
                    }
                });
                View view2 = this.F;
                Intrinsics.checkNotNull(view2);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat2.setDuration(300L);
                objectAnimatorOfFloat2.setInterpolator(interpolatorC1218690hi4);
                View view3 = this.E;
                Intrinsics.checkNotNull(view3);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view3, "translationY", 0.0f, C1102804Cx.LIZIZ(getView().getContext(), 20));
                objectAnimatorOfFloat3.setDuration(300L);
                objectAnimatorOfFloat3.setInterpolator(interpolatorC1218690hi4);
                View view4 = this.E;
                Intrinsics.checkNotNull(view4);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view4, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat4.setDuration(300L);
                objectAnimatorOfFloat4.setInterpolator(interpolatorC1218690hi4);
                View view5 = this.G;
                Intrinsics.checkNotNull(view5);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view5, "translationY", C1102804Cx.LIZIZ(getView().getContext(), 30), 0.0f);
                objectAnimatorOfFloat5.setDuration(300L);
                objectAnimatorOfFloat5.setStartDelay(300L);
                objectAnimatorOfFloat5.setInterpolator(interpolatorC1218690hi4);
                View view6 = this.G;
                Intrinsics.checkNotNull(view6);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view6, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat6.setDuration(300L);
                objectAnimatorOfFloat6.setStartDelay(300L);
                objectAnimatorOfFloat6.setInterpolator(interpolatorC1218690hi4);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0ty4
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Float fValueOf;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        FeedLVideoAdsPaymentCardPresenter feedLVideoAdsPaymentCardPresenter = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("doShowAnimation onAnimationEnd1-> leftRootView.translationY=");
                        sb.append(this.a.E.getTranslationY());
                        sb.append(", rootView.translationY=");
                        View view7 = this.a.G;
                        Float fValueOf2 = null;
                        if (view7 != null) {
                            fValueOf = Float.valueOf(view7.getTranslationY());
                        } else {
                            fValueOf = null;
                        }
                        sb.append(fValueOf);
                        sb.append(", paymentTagView.translationY=");
                        sb.append(this.a.F.getTranslationY());
                        feedLVideoAdsPaymentCardPresenter.LJJJJLI(StringBuilderCache.release(sb));
                        this.a.LJJL();
                        this.a.LJJJJLI("###show动画结束###，展示付费卡片");
                        this.a.LJJLIIIIJ();
                        FeedLVideoAdsPaymentCardPresenter feedLVideoAdsPaymentCardPresenter2 = this.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("doShowAnimation onAnimationEnd2-> leftRootView.translationY=");
                        sb2.append(this.a.E.getTranslationY());
                        sb2.append(", rootView.translationY=");
                        View view8 = this.a.G;
                        if (view8 != null) {
                            fValueOf2 = Float.valueOf(view8.getTranslationY());
                        }
                        sb2.append(fValueOf2);
                        sb2.append(", paymentTagView.translationY=");
                        sb2.append(this.a.F.getTranslationY());
                        feedLVideoAdsPaymentCardPresenter2.LJJJJLI(StringBuilderCache.release(sb2));
                    }
                });
                animatorSet.start();
            }
            C1691750u14 c1691750u14 = (C1691750u14) this.N.getValue();
            if (c1691750u14 != null && (mutableLiveData2 = c1691750u14.a) != null) {
                mutableLiveData2.postValue(AdsPaymentCardStatus.SHOW);
                return;
            }
            return;
        }
        LJJJJLI("### 展示付费卡片 不需要动画");
        this.f11542O = true;
        this.K = false;
        LJJLIIIIJ();
        C1691750u14 c1691750u142 = (C1691750u14) this.N.getValue();
        if (c1691750u142 == null || (mutableLiveData = c1691750u142.a) == null) {
            return;
        }
        mutableLiveData.postValue(AdsPaymentCardStatus.SHOW);
    }

    public FeedLVideoAdsPaymentCardPresenter(View view, View view2) {
        this.E = view;
        this.F = view2;
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        super.LJJIL(view, videoItemParams);
        Aweme aweme = this.u;
        if (aweme != null && videoItemParams != null && C1692470u2E.LJII(aweme) && !C1692470u2E.LIZIZ(this.u)) {
            this.K = true;
            this.L = false;
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 808));
        }
    }
}
