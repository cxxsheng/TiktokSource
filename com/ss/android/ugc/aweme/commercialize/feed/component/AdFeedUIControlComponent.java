package com.ss.android.ugc.aweme.commercialize.feed.component;

import X.C1074500dxV;
import X.C146D;
import X.C1672930tWi;
import X.C1673830tYA;
import X.C788780Uq9;
import X.C951690alQ;
import X.InterfaceC944310aZW;
import X.InterpolatorC836940Wld;
import X.ViewOnLayoutChangeListenerC1666360tM7;
import X.ViewOnLayoutChangeListenerC1666370tM8;
import Y.AObjectS170S0100000_33;
import Y.AUListenerS198S0100000_13;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.component.AdFeedUIControlComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class AdFeedUIControlComponent extends BaseAdFeedComponent {
    public final Map<String, WeakReference<View>> A;
    public FeedItemFragmentVM B;
    public final List<AnimatorSet> C;
    public final AObjectS170S0100000_33 D;
    public final AObjectS170S0100000_33 E;
    public final AObjectS170S0100000_33 F;
    public final AObjectS170S0100000_33 G;
    public final AObjectS170S0100000_33 H;
    public final AObjectS170S0100000_33 I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS170S0100000_33 f9143J;
    public final ViewOnLayoutChangeListenerC1666360tM7 K;
    public final ViewOnLayoutChangeListenerC1666370tM8 L;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AdFeedUIControlAnim {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AdFeedUIControlAnim[] $VALUES;
        public static final AdFeedUIControlAnim HIDE_ANIMATION_TYPE_TO_BOTTOM;
        public static final AdFeedUIControlAnim HIDE_ANIMATION_TYPE_TO_LEFT;
        public static final AdFeedUIControlAnim HIDE_ANIMATION_TYPE_TO_RIGHT;
        public static final AdFeedUIControlAnim SHOW_ANIMATION_TYPE_FROM_BOTTOM;
        public static final AdFeedUIControlAnim SHOW_ANIMATION_TYPE_FROM_LEFT;
        public static final AdFeedUIControlAnim SHOW_ANIMATION_TYPE_FROM_RIGHT;
        public final int enumValue;

        public static EnumEntries<AdFeedUIControlAnim> getEntries() {
            return $ENTRIES;
        }

        public final int getEnumValue() {
            return this.enumValue;
        }

        public static AdFeedUIControlAnim[] values() {
            return (AdFeedUIControlAnim[]) $VALUES.clone();
        }

        static {
            AdFeedUIControlAnim adFeedUIControlAnim = new AdFeedUIControlAnim("HIDE_ANIMATION_TYPE_TO_BOTTOM", 0, 101);
            HIDE_ANIMATION_TYPE_TO_BOTTOM = adFeedUIControlAnim;
            AdFeedUIControlAnim adFeedUIControlAnim2 = new AdFeedUIControlAnim("HIDE_ANIMATION_TYPE_TO_LEFT", 1, 102);
            HIDE_ANIMATION_TYPE_TO_LEFT = adFeedUIControlAnim2;
            AdFeedUIControlAnim adFeedUIControlAnim3 = new AdFeedUIControlAnim("HIDE_ANIMATION_TYPE_TO_RIGHT", 2, 103);
            HIDE_ANIMATION_TYPE_TO_RIGHT = adFeedUIControlAnim3;
            AdFeedUIControlAnim adFeedUIControlAnim4 = new AdFeedUIControlAnim("SHOW_ANIMATION_TYPE_FROM_BOTTOM", 3, 201);
            SHOW_ANIMATION_TYPE_FROM_BOTTOM = adFeedUIControlAnim4;
            AdFeedUIControlAnim adFeedUIControlAnim5 = new AdFeedUIControlAnim("SHOW_ANIMATION_TYPE_FROM_LEFT", 4, 202);
            SHOW_ANIMATION_TYPE_FROM_LEFT = adFeedUIControlAnim5;
            AdFeedUIControlAnim adFeedUIControlAnim6 = new AdFeedUIControlAnim("SHOW_ANIMATION_TYPE_FROM_RIGHT", 5, 203);
            SHOW_ANIMATION_TYPE_FROM_RIGHT = adFeedUIControlAnim6;
            AdFeedUIControlAnim[] adFeedUIControlAnimArr = {adFeedUIControlAnim, adFeedUIControlAnim2, adFeedUIControlAnim3, adFeedUIControlAnim4, adFeedUIControlAnim5, adFeedUIControlAnim6};
            $VALUES = adFeedUIControlAnimArr;
            $ENTRIES = EnumEntriesKt.enumEntries(adFeedUIControlAnimArr);
        }

        public static AdFeedUIControlAnim valueOf(String str) {
            return (AdFeedUIControlAnim) Enum.valueOf(AdFeedUIControlAnim.class, str);
        }

        public AdFeedUIControlAnim(String str, int i, int i2) {
            this.enumValue = i2;
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return CommonFeedComponentEnum.FeedUIControlCenter;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        ((LinkedHashMap) this.A).clear();
    }

    public final List<View> LJJLIIIJJIZ() {
        List<View> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.bh4), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.p___res_0x7f0a6c65));
        Map<String, WeakReference<View>> map = this.A;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Reference) ((Map.Entry) it.next()).getValue()).get());
        }
        listMutableListOf.addAll(arrayList);
        return listMutableListOf;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C1673830tYA<Integer> c1673830tYA;
        C1673830tYA<Integer> c1673830tYA2;
        QLiveData<C788780Uq9> qLiveData;
        QLiveData<C1074500dxV> qLiveData2;
        QArchLiveData<String> qArchLiveData;
        C1673830tYA<Boolean> c1673830tYA3;
        C1673830tYA<Integer> c1673830tYA4;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class);
        }
        this.B = feedItemFragmentVM;
        AdFeedUIControlVM adFeedUIControlVM = this.c;
        if (adFeedUIControlVM != null && (c1673830tYA4 = adFeedUIControlVM.a) != null) {
            c1673830tYA4.observe(fragment, this.D, false);
        }
        AdFeedUIControlVM adFeedUIControlVM2 = this.c;
        if (adFeedUIControlVM2 != null && (c1673830tYA3 = adFeedUIControlVM2.d) != null) {
            c1673830tYA3.observe(fragment, this.I, false);
        }
        AdFeedUIControlVM adFeedUIControlVM3 = this.c;
        if (adFeedUIControlVM3 != null && (qArchLiveData = adFeedUIControlVM3.k) != null) {
            qArchLiveData.observe(fragment, this.f9143J);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.B;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.z4) != null) {
            qLiveData2.observe(fragment, this.G);
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.B;
        if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.A4) != null) {
            qLiveData.observe(fragment, this.H);
        }
        AdFeedUIControlVM adFeedUIControlVM4 = this.c;
        if (adFeedUIControlVM4 != null && (c1673830tYA2 = adFeedUIControlVM4.b) != null) {
            c1673830tYA2.observe(fragment, this.E, false);
        }
        AdFeedUIControlVM adFeedUIControlVM5 = this.c;
        if (adFeedUIControlVM5 != null && (c1673830tYA = adFeedUIControlVM5.c) != null) {
            c1673830tYA.observe(fragment, this.F, false);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.ig__res_0x7f0a3aac);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener(this.K);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.v_3);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.addOnLayoutChangeListener(this.L);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<Integer> c1673830tYA;
        C1673830tYA<Integer> c1673830tYA2;
        QArchLiveData<String> qArchLiveData;
        QLiveData<C788780Uq9> qLiveData;
        QLiveData<C1074500dxV> qLiveData2;
        C1673830tYA<Boolean> c1673830tYA3;
        C1673830tYA<Integer> c1673830tYA4;
        super.LJJJJL();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.ig__res_0x7f0a3aac);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.removeOnLayoutChangeListener(this.K);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.v_3);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.removeOnLayoutChangeListener(this.L);
        }
        AdFeedUIControlVM adFeedUIControlVM = this.c;
        if (adFeedUIControlVM != null && (c1673830tYA4 = adFeedUIControlVM.a) != null) {
            c1673830tYA4.removeObserver(this.D);
        }
        AdFeedUIControlVM adFeedUIControlVM2 = this.c;
        if (adFeedUIControlVM2 != null && (c1673830tYA3 = adFeedUIControlVM2.d) != null) {
            c1673830tYA3.removeObserver(this.I);
        }
        FeedItemFragmentVM feedItemFragmentVM = this.B;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.z4) != null) {
            qLiveData2.removeObserver(this.G);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.B;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.A4) != null) {
            qLiveData.removeObserver(this.H);
        }
        AdFeedUIControlVM adFeedUIControlVM3 = this.c;
        if (adFeedUIControlVM3 != null && (qArchLiveData = adFeedUIControlVM3.k) != null) {
            qArchLiveData.removeObserver(this.f9143J);
        }
        AdFeedUIControlVM adFeedUIControlVM4 = this.c;
        if (adFeedUIControlVM4 != null && (c1673830tYA2 = adFeedUIControlVM4.b) != null) {
            c1673830tYA2.removeObserver(this.E);
        }
        AdFeedUIControlVM adFeedUIControlVM5 = this.c;
        if (adFeedUIControlVM5 != null && (c1673830tYA = adFeedUIControlVM5.c) != null) {
            c1673830tYA.removeObserver(this.F);
        }
        this.B = null;
    }

    public static void LJJLIIIJL(View view) {
        if (view != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getHeight(), 0);
            valueAnimatorOfInt.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
            valueAnimatorOfInt.addUpdateListener(new AUListenerS198S0100000_13(view, 3));
            valueAnimatorOfInt.setDuration(700L);
            valueAnimatorOfInt.start();
        }
    }

    public final void LJJLIIIJLJLI(AdFeedUIControlAnim adFeedUIControlAnim) {
        ((ArrayList) this.C).clear();
        List<View> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(LJJLIIIJJIZ());
        if (listFilterNotNull != null) {
            for (View view : listFilterNotNull) {
                ((ArrayList) this.C).add(LJJLIIJ(view, adFeedUIControlAnim));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0tM7] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0tM8] */
    public AdFeedUIControlComponent(final C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.A = new LinkedHashMap();
        this.C = new ArrayList();
        this.D = new AObjectS170S0100000_33(this, 74);
        this.E = new AObjectS170S0100000_33(this, 76);
        this.F = new AObjectS170S0100000_33(this, 75);
        this.G = new AObjectS170S0100000_33(this, 78);
        this.H = new AObjectS170S0100000_33(this, 77);
        this.I = new AObjectS170S0100000_33(this, 80);
        this.f9143J = new AObjectS170S0100000_33(this, 79);
        this.K = new View.OnLayoutChangeListener() { // from class: X.0tM7
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                FeedItemFragmentVM feedItemFragmentVM;
                MutableLiveData<Pair<String, Integer>> mutableLiveData;
                String aid;
                if ((i != i5 || i3 != i7 || i4 != i8 || i2 != i6) && (feedItemFragmentVM = this.a.B) != null && (mutableLiveData = feedItemFragmentVM.I6) != null) {
                    Aweme aweme = provider.getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    mutableLiveData.setValue(new Pair<>(aid, Integer.valueOf(i2)));
                }
            }
        };
        this.L = new View.OnLayoutChangeListener() { // from class: X.0tM8
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int width;
                MutableLiveData<Rect> mutableLiveData;
                if (i != i5 || i3 != i7 || i4 != i8 || i2 != i6) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.id__res_0x7f0a3a35);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
                    } else {
                        width = 0;
                    }
                    int i9 = i3 - width;
                    FeedItemFragmentVM feedItemFragmentVM = this.a.B;
                    if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.G6) != null) {
                        mutableLiveData.setValue(new Rect(i9, i2, i3, i4));
                    }
                }
            }
        };
    }

    public final void LJJLIIIJLLLLLLLZ(AdFeedUIControlAnim adFeedUIControlAnim) {
        ((ArrayList) this.C).clear();
        List<View> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(LJJLIIIJJIZ());
        if (listFilterNotNull != null) {
            for (View view : listFilterNotNull) {
                if (view.getVisibility() == 0 && view.getAlpha() == 1.0f) {
                    return;
                }
                view.setAlpha(0.0f);
                view.setVisibility(0);
                ((ArrayList) this.C).add(LJJLIIJ(view, adFeedUIControlAnim));
            }
        }
    }

    public static AnimatorSet LJJLIIJ(final View view, final AdFeedUIControlAnim adFeedUIControlAnim) {
        final boolean z;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        if (adFeedUIControlAnim.getEnumValue() > 200) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        }
        float width = (view.getWidth() * 3.0f) / 4.0f;
        switch (C1672930tWi.LIZ[adFeedUIControlAnim.ordinal()]) {
            case 1:
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", 0.0f, 15.0f);
                break;
            case 2:
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", 0.0f, (-1) * width);
                break;
            case 3:
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", 0.0f, width);
                break;
            case 4:
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", 15.0f, 0.0f);
                break;
            case 5:
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", (-1) * width, 0.0f);
                break;
            case 6:
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", width, 0.0f);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        objectAnimatorOfFloat.setDuration(460L);
        objectAnimatorOfFloat2.setDuration(460L);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
        objectAnimatorOfFloat2.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0tWh
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                int i;
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = view;
                if (z) {
                    i = 0;
                } else {
                    i = 4;
                }
                view2.setVisibility(i);
                if (adFeedUIControlAnim == AdFeedUIControlComponent.AdFeedUIControlAnim.HIDE_ANIMATION_TYPE_TO_BOTTOM && view.getVisibility() == 4) {
                    view.setTranslationY(0.0f);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
        return animatorSet;
    }
}
