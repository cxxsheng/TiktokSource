package com.bytedance.android.livesdk.livecommerce.playback.card;

import X.C0OF1;
import X.C0OG0;
import X.C0OI2;
import X.C2308241FGp;
import X.C2330211G3c;
import X.C620230OEg;
import X.C620440OFb;
import X.C620450OFc;
import X.C621160OHv;
import X.InterfaceC621130OHs;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.ec.common.api.model.PlaybackSmallCardViewState;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.utils.LiveBstReport;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ExplainPlaybackCardPresenter extends QFragmentPresenter {
    public final Lazy a;
    public FrameLayout b;
    public FrameLayout c;
    public C0OI2 d;
    public int e;
    public int f;
    public int g;
    public int h;
    public ECUIPromotion i;
    public boolean j;
    public ILivePromotionCard k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6830m;
    public AnimatorSet n;
    public boolean o;

    public final ExplainPlaybackViewModel LLJJL() {
        return (ExplainPlaybackViewModel) this.a.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        ILivePromotionCard iLivePromotionCard = this.k;
        if (iLivePromotionCard != null) {
            iLivePromotionCard.release();
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackCardPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 141));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(163));
        this.f6830m = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 26));
    }

    public final void LLJLIL(boolean z) {
        if (this.j) {
            if (z) {
                FrameLayout frameLayout = this.b;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                C0OG0.LJI(null, "2", null, null, null);
                BstItemBuilder bstItemBuilder = new BstItemBuilder(getQuery().view());
                bstItemBuilder.setBtm("a1.b3390.c11834.d45925");
                bstItemBuilder.setEvent("livesdk_show_product");
                bstItemBuilder.setRuleKey("live_shopping");
                bstItemBuilder.setUniqueKey(this.i);
                bstItemBuilder.setReporter(new LiveBstReport((ExplainPlaybackCardPresenter$bindBst$1$1) new Function0<Map<String, ? extends String>>() { // from class: com.bytedance.android.livesdk.livecommerce.playback.card.ExplainPlaybackCardPresenter$bindBst$1$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                        return MapsKt__MapsKt.emptyMap();
                    }
                }, new ALambdaS951S0100000_14(this, 10)));
                BstSDK.INSTANCE.autoShowTrack(BtmUtilsKt.LJII(bstItemBuilder));
            }
            C0OI2 c0oi2 = this.d;
            if ((c0oi2 instanceof InterfaceC621130OHs) && c0oi2 != null) {
                c0oi2.LIZ(z, new C621160OHv(this.g, this.h, UtilityKotlinExtentionsKt.LIZJ(96)), new ALambdaS845S0100000_14(this, 140));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.b = (FrameLayout) getQuery().find(R.id.ei7).view();
        this.c = (FrameLayout) getQuery().find(R.id.ei6).view();
        C2308241FGp.LIZ(LLJJL(), C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.card.ExplainPlaybackCardPresenter.onBind.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0OF1) obj).LIZLLL;
            }
        }, new ALambdaS898S0100000_14(this, 82));
        C2330211G3c.LIZJ(LLJJL(), C620230OEg.LIZ(getQContext()), Reflection.getOrCreateKotlinClass(C620440OFb.class), new ALambdaS898S0100000_14(this, 83));
        C2330211G3c.LIZJ(LLJJL(), C620230OEg.LIZ(getQContext()), Reflection.getOrCreateKotlinClass(C620450OFc.class), new ALambdaS898S0100000_14(this, 84));
    }

    public final void LLJL(boolean z) {
        FrameLayout frameLayout;
        if (this.j) {
            if (z && (frameLayout = this.c) != null) {
                frameLayout.setVisibility(0);
            }
            ILivePromotionCard iLivePromotionCard = this.k;
            if (iLivePromotionCard != null) {
                View view$default = ILivePromotionCard.DefaultImpls.getView$default(iLivePromotionCard, null, 1, null);
                final View imageModuleView = iLivePromotionCard.getView(PromotionCardModuleName.ImageAreaModule);
                final PlaybackSmallCardViewState playbackSmallCardViewState = new PlaybackSmallCardViewState(this.e, this.f, PluginResourcesKt.pluginResources(getQContext().context()).getDimensionPixelSize(R.dimen.__res_0x7f07052f));
                AnimatorSet animatorSet = this.n;
                if (animatorSet == null || !animatorSet.isRunning()) {
                    final View rootView = ILivePromotionCard.DefaultImpls.getView$default(iLivePromotionCard, null, 1, null);
                    final int width = view$default.getWidth();
                    final int height = view$default.getHeight();
                    final int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(96.0f));
                    final ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(this, 139);
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                    Intrinsics.checkNotNullParameter(imageModuleView, "imageModuleView");
                    List<View> children = ViewKt.getChildren(rootView);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : children) {
                        if (!Intrinsics.areEqual(obj, imageModuleView)) {
                            arrayList.add(obj);
                        }
                    }
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    if (z) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(ObjectAnimator.ofFloat(it.next(), "alpha", 0.0f, 1.0f));
                        }
                        animatorSet2.playTogether(arrayList2);
                        animatorSet2.setDuration(200L);
                        animatorSet2.start();
                        rootView.getLayoutParams().height = -2;
                        rootView.getLayoutParams().width = -1;
                        imageModuleView.getLayoutParams().height = iLIZJ;
                        imageModuleView.getLayoutParams().width = UtilityKotlinExtentionsKt.LIZJ(20) + iLIZJ;
                        rootView.setVisibility(0);
                    } else {
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(ObjectAnimator.ofFloat(it2.next(), "alpha", 1.0f, 0.0f));
                        }
                        animatorSet2.playTogether(arrayList3);
                        animatorSet2.setDuration(200L);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.048L
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                int smallCardViewWidth = playbackSmallCardViewState.getSmallCardViewWidth();
                                int smallCardViewHeight = playbackSmallCardViewState.getSmallCardViewHeight();
                                int productImageSize = playbackSmallCardViewState.getProductImageSize();
                                if (smallCardViewWidth > 0 && smallCardViewHeight > 0 && productImageSize > 0) {
                                    final View view = rootView;
                                    int i = width;
                                    int i2 = height;
                                    View view2 = imageModuleView;
                                    int i3 = iLIZJ;
                                    PlaybackSmallCardViewState playbackSmallCardViewState2 = playbackSmallCardViewState;
                                    final Function0<Unit> function0 = aLambdaS845S0100000_14;
                                    AnimatorSet animatorSet3 = new AnimatorSet();
                                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i3, playbackSmallCardViewState2.getProductImageSize());
                                    valueAnimatorOfInt.setTarget(view2);
                                    valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view2, 369));
                                    ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i, playbackSmallCardViewState2.getSmallCardViewWidth());
                                    valueAnimatorOfInt2.setTarget(view);
                                    valueAnimatorOfInt2.addUpdateListener(new AUListenerS189S0100000_1(view, 370));
                                    ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(i2, playbackSmallCardViewState2.getSmallCardViewHeight());
                                    valueAnimatorOfInt3.setTarget(view);
                                    valueAnimatorOfInt3.addUpdateListener(new AUListenerS189S0100000_1(view, 371));
                                    animatorSet3.playTogether(valueAnimatorOfInt, valueAnimatorOfInt2, valueAnimatorOfInt3);
                                    animatorSet3.setDuration(300L);
                                    TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.03YW
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation2) {
                                            Intrinsics.checkNotNullParameter(animation2, "animation");
                                            view.setVisibility(8);
                                            Function0<Unit> function02 = function0;
                                            if (function02 != null) {
                                                function02.invoke();
                                            }
                                        }
                                    });
                                    animatorSet3.start();
                                }
                            }
                        });
                        animatorSet2.start();
                    }
                    this.n = animatorSet2;
                }
            }
            if (z) {
                C0OG0.LJI(null, ProfileManager.VERSION, null, null, null);
            }
        }
    }
}
