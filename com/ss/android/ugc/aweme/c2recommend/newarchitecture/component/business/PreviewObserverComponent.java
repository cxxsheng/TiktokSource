package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C098S;
import X.C0ME7;
import X.C0MEN;
import X.C1373760lkB;
import X.C1B63;
import X.C1B8J;
import X.C1B9D;
import X.C1BBI;
import X.C1BBR;
import X.C1BCM;
import X.C1BFN;
import X.C1BFW;
import X.C2204461B9l;
import X.InterfaceC1231840i3H;
import X.InterpolatorC300840Bjz;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseViewHolder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.fragment.C2FeedHomeTabFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class PreviewObserverComponent extends C1B8J implements InterfaceC1231840i3H {
    public long h;
    public ViewPropertyAnimator i;
    public ViewPropertyAnimator j;
    public ObjectAnimator k;
    public boolean q;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 145));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 146));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 312));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 311));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 310));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 318));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8846m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 319));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 309));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 313));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 317));

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    public final FragmentActivity LJJIJ() {
        return (FragmentActivity) this.b.getValue();
    }

    public final C2PreviewViewModel LJJIJIIJI() {
        return (C2PreviewViewModel) this.f.getValue();
    }

    public final View LJJIJIIJIL() {
        return (View) this.o.getValue();
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        LJIILIIL().LJIIJ(new ALambdaS877S0100000_46(this, 314), "isInPreviewState");
    }

    public final boolean LJJIJIL() {
        MutableLiveData<Boolean> mutableLiveData;
        C2PreviewViewModel c2PreviewViewModelLJJIJIIJI = LJJIJIIJI();
        if (c2PreviewViewModelLJJIJIIJI != null && c2PreviewViewModelLJJIJIIJI.bl1()) {
            return true;
        }
        C2PreviewViewModel c2PreviewViewModelLJJIJIIJI2 = LJJIJIIJI();
        if (c2PreviewViewModelLJJIJIIJI2 != null && (mutableLiveData = c2PreviewViewModelLJJIJIIJI2.l) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public final void LJJIIZI() {
        MutableLiveData<Set<Pair<C1BBI, C2204461B9l>>> mutableLiveData;
        Set<Pair<C1BBI, C2204461B9l>> value;
        MutableLiveData<Set<Pair<C1BBI, C2204461B9l>>> mutableLiveData2;
        Set<Pair<C1BBI, C2204461B9l>> value2;
        List<C2ItemViewHolder> listLJI;
        C2FeedBaseViewHolder c2FeedBaseViewHolder;
        C2Card c2Card;
        Aweme aweme;
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (listLJI = c1b63.LJI()) != null) {
            for (C2ItemViewHolder c2ItemViewHolder : listLJI) {
                if ((c2ItemViewHolder instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder = (C2FeedBaseViewHolder) c2ItemViewHolder) != null && (c2Card = c2FeedBaseViewHolder.h) != null && (aweme = C1BBR.LJFF(c2Card).LIZ) != null) {
                    C1BCM.LJJIII(aweme, false);
                }
            }
        }
        C2PreviewViewModel c2PreviewViewModelLJJIJIIJI = LJJIJIIJI();
        if (c2PreviewViewModelLJJIJIIJI != null && (mutableLiveData2 = c2PreviewViewModelLJJIJIIJI.h) != null && (value2 = mutableLiveData2.getValue()) != null) {
            Iterator<T> it = value2.iterator();
            while (it.hasNext()) {
                Aweme aweme2 = ((C1BBI) ((Pair) it.next()).getFirst()).LIZ;
                if (aweme2 != null) {
                    C1BCM.LJJIII(aweme2, false);
                }
            }
        }
        C2PreviewViewModel c2PreviewViewModelLJJIJIIJI2 = LJJIJIIJI();
        if (c2PreviewViewModelLJJIJIIJI2 != null && (mutableLiveData = c2PreviewViewModelLJJIJIIJI2.k) != null && (value = mutableLiveData.getValue()) != null) {
            Iterator<T> it2 = value.iterator();
            while (it2.hasNext()) {
                Aweme aweme3 = ((C1BBI) ((Pair) it2.next()).getFirst()).LIZ;
                if (aweme3 != null) {
                    C1BCM.LJJIII(aweme3, false);
                }
            }
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
        Boolean boolValueOf;
        MutableLiveData<PreviewModeGesture> mutableLiveData;
        MutableLiveData<PreviewModeGesture> mutableLiveData2;
        C2PreviewViewModel c2PreviewViewModelLJJIJIIJI = LJJIJIIJI();
        if (c2PreviewViewModelLJJIJIIJI != null) {
            boolValueOf = Boolean.valueOf(c2PreviewViewModelLJJIJIIJI.bl1());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            if (num != null && num.intValue() == 4) {
                C2PreviewViewModel c2PreviewViewModelLJJIJIIJI2 = LJJIJIIJI();
                if (c2PreviewViewModelLJJIJIIJI2 != null && (mutableLiveData2 = c2PreviewViewModelLJJIJIIJI2.n) != null) {
                    mutableLiveData2.setValue(PreviewModeGesture.SWITCH_BOTTOM_TAB.INSTANCE);
                    return;
                }
                return;
            }
            C2PreviewViewModel c2PreviewViewModelLJJIJIIJI3 = LJJIJIIJI();
            if (c2PreviewViewModelLJJIJIIJI3 == null || (mutableLiveData = c2PreviewViewModelLJJIJIIJI3.n) == null) {
                return;
            }
            mutableLiveData.setValue(PreviewModeGesture.HANDLE_RESUME.INSTANCE);
        }
    }

    public final void LJJIJLIJ(final View view) {
        ViewPropertyAnimator listener = ((View) this.f8846m.getValue()).animate().alpha(0.0f).setDuration(200L).setListener(new AnimatorListenerAdapter() { // from class: X.0lHE
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                ViewGroup viewGroup;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                View view2 = view;
                if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) this.f8846m.getValue());
                }
            }
        });
        listener.start();
        this.j = listener;
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
        Boolean boolValueOf;
        MutableLiveData<PreviewModeGesture> mutableLiveData;
        MutableLiveData<PreviewModeGesture> mutableLiveData2;
        Log.d("PreviewOverLayer", "handlePauseP");
        C2PreviewViewModel c2PreviewViewModelLJJIJIIJI = LJJIJIIJI();
        if (c2PreviewViewModelLJJIJIIJI != null) {
            boolValueOf = Boolean.valueOf(c2PreviewViewModelLJJIJIIJI.bl1());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            if (num != null && num.intValue() == 4) {
                C2PreviewViewModel c2PreviewViewModelLJJIJIIJI2 = LJJIJIIJI();
                if (c2PreviewViewModelLJJIJIIJI2 != null && (mutableLiveData2 = c2PreviewViewModelLJJIJIIJI2.n) != null) {
                    mutableLiveData2.setValue(PreviewModeGesture.SWITCH_BOTTOM_TAB.INSTANCE);
                    return;
                }
                return;
            }
            C2PreviewViewModel c2PreviewViewModelLJJIJIIJI3 = LJJIJIIJI();
            if (c2PreviewViewModelLJJIJIIJI3 == null || (mutableLiveData = c2PreviewViewModelLJJIJIIJI3.n) == null) {
                return;
            }
            mutableLiveData.setValue(PreviewModeGesture.HANDLE_PAUSE.INSTANCE);
        }
    }

    public final void LJJIIJZLJL(View view, View view2) {
        ViewGroup viewGroup;
        ViewParent parent;
        ViewGroup viewGroup2;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && viewGroup.indexOfChild(view2) == -1) {
            if (view2 != null && (parent = view2.getParent()) != null && (parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view2);
            }
            viewGroup.addView(view2);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        LifecycleOwnerKt.getLifecycleScope(LJIILIIL().getFragment()).launchWhenCreated(new PreviewObserverComponent$observePreviewState$1$1(this, null));
        ((C0MEN) this.l.getValue()).d.observe(LJIILIIL().getFragment(), new C1373760lkB(new ALambdaS930S0100000_46(this, 166)));
        C2PreviewViewModel c2PreviewViewModelLJJIJIIJI = LJJIJIIJI();
        if (c2PreviewViewModelLJJIJIIJI != null && (mutableLiveData = c2PreviewViewModelLJJIJIIJI.i) != null) {
            mutableLiveData.observe(LJIILIIL().getFragment(), new C1373760lkB(new ALambdaS930S0100000_46(this, 165)));
        }
    }

    public final void LJJIJL(Long l, boolean z) {
        String str;
        C2FeedHomeTabFragment c2FeedHomeTabFragment;
        String str2;
        HashMap map = new HashMap();
        if (z) {
            map.put("use_fast_refresh", Boolean.FALSE);
            str = "square_preview_outoftime_refresh";
        } else {
            map.put("use_fast_refresh", Boolean.TRUE);
            str = "square_preview_cache_refresh";
        }
        if (l != null) {
            map.put("preview_fake_refresh_anim_duration", Long.valueOf(l.longValue()));
        }
        Fragment fragment = LJIILIIL().getFragment();
        if ((fragment instanceof C2FeedHomeTabFragment) && (c2FeedHomeTabFragment = (C2FeedHomeTabFragment) fragment) != null) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                bottomTabAbility.lm("HOME", false);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryRefresh isTriggeredByNav ");
            sb.append(true);
            sb.append(", reason ");
            sb.append("preview_auto_refresh");
            sb.append(", extras:");
            sb.append(map);
            C0ME7.LIZ(StringBuilderCache.release(sb));
            C2ComposerImpl c2ComposerImpl = c2FeedHomeTabFragment.p;
            if (c2ComposerImpl == null) {
                Intrinsics.throwUninitializedPropertyAccessException("composer");
                c2ComposerImpl = null;
            }
            ((C2FeedComponent) c2ComposerImpl.N20(Reflection.getOrCreateKotlinClass(C2FeedComponent.class))).LJJIJLIJ(true, true, map, "preview_auto_refresh");
            C1BFW.LIZ.put("homepage_square", 0L);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (LJJIJIL()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            linkedHashMap.put("is_from_home_view", str2);
            C1BFN.LIZIZ("homepage_square", str, null, linkedHashMap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final void LJJIL(float f, float f2, final Function0<Unit> function0) {
        MutableLiveData<Set<Pair<C1BBI, C2204461B9l>>> mutableLiveData;
        Set<Pair<C1BBI, C2204461B9l>> value;
        MutableLiveData<Set<Pair<C1BBI, C2204461B9l>>> mutableLiveData2;
        Set<Pair<C1BBI, C2204461B9l>> value2;
        List<C2ItemViewHolder> listLJI;
        C2FeedBaseViewHolder c2FeedBaseViewHolder;
        C2Card c2Card;
        Aweme aweme;
        List<C2ItemViewHolder> listLJI2;
        String aid;
        float scaleY;
        float f3;
        final ViewGroup viewGroup;
        C2FeedBaseViewHolder c2FeedBaseViewHolder2;
        C2Card c2Card2;
        MutableLiveData<Pair<Integer, String>> mutableLiveData3;
        float scaleX;
        C1B9D c1b9d;
        Aweme aweme2;
        MutableLiveData<Pair<Integer, String>> mutableLiveData4;
        char c = 0;
        this.q = false;
        C2PreviewViewModel c2PreviewViewModelLJJIJIIJI = LJJIJIIJI();
        int i = -1;
        if (c2PreviewViewModelLJJIJIIJI != null && (mutableLiveData4 = c2PreviewViewModelLJJIJIIJI.p) != null) {
            mutableLiveData4.setValue(new Pair<>(-1, ""));
        }
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        int i2 = 1;
        i2 = 1;
        i2 = 1;
        if (c1b63 != null && (listLJI2 = c1b63.LJI()) != null) {
            for (C2ItemViewHolder c2ItemViewHolder : listLJI2) {
                C2Model mCurrentData = c2ItemViewHolder.getMCurrentData();
                if (!(mCurrentData instanceof C1B9D) || (c1b9d = (C1B9D) mCurrentData) == null || (aweme2 = c1b9d.b) == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                View itemView = c2ItemViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(itemView, iArr);
                View view = (View) this.c.getValue();
                if (view != null) {
                    scaleY = view.getScaleY();
                } else {
                    scaleY = 1.0f;
                }
                View view2 = (View) this.c.getValue();
                if (view2 != null) {
                    float scaleX2 = view2.getScaleX();
                    View view3 = (View) this.d.getValue();
                    if (view3 != null) {
                        scaleX = view3.getScaleX();
                    } else {
                        scaleX = 1.0f;
                    }
                    f3 = scaleX2 * scaleX;
                } else {
                    f3 = 1.0f;
                }
                int i3 = iArr[c];
                int width = (int) (i3 + (itemView.getWidth() * f3));
                int i4 = (int) f;
                if (i3 <= i4 && i4 <= width) {
                    int i5 = iArr[i2];
                    int height = (int) (i5 + (itemView.getHeight() * scaleY));
                    int i6 = (int) f2;
                    if (i5 <= i6 && i6 <= height) {
                        C2PreviewViewModel c2PreviewViewModelLJJIJIIJI2 = LJJIJIIJI();
                        if (c2PreviewViewModelLJJIJIIJI2 != null && (mutableLiveData3 = c2PreviewViewModelLJJIJIIJI2.p) != null) {
                            mutableLiveData3.setValue(new Pair<>(Integer.valueOf(c2ItemViewHolder.getAdapterPosition()), aid));
                        }
                        this.q = i2;
                        if ((c2ItemViewHolder instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder2 = (C2FeedBaseViewHolder) c2ItemViewHolder) != null && (c2Card2 = c2FeedBaseViewHolder2.h) != null) {
                            C1BBI c1bbiLJFF = C1BBR.LJFF(c2Card2);
                            Aweme aweme3 = c1bbiLJFF.LIZ;
                            if (aweme3 != null) {
                                aweme3.putOtherParams("IS_FROM_PREVIEW_DIRECT_CLICK", Boolean.valueOf((boolean) i2));
                            }
                            Aweme aweme4 = c1bbiLJFF.LIZ;
                            if (aweme4 != null) {
                                aweme4.putOtherParams("IS_FROM_PREVIEW_DIRECT_CLICK_AND_IN_OUTER", Boolean.valueOf((boolean) i2));
                            }
                        }
                        if ((itemView instanceof ViewGroup) && (viewGroup = (ViewGroup) itemView) != null) {
                            final View view4 = new View(LJIILIIL().getContext());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, new ViewGroup.LayoutParams(i, viewGroup.getHeight()));
                            view4.setBackgroundColor(i);
                            view4.setAlpha(0.0f);
                            viewGroup.addView(view4);
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view4, (Property<View, Float>) View.ALPHA, 0.0f, 0.5f);
                            objectAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.65f, 0.0f, 0.35f, 1.0f));
                            objectAnimatorOfFloat.setDuration(150L);
                            Property property = View.ALPHA;
                            float[] fArr = new float[i2];
                            fArr[0] = 0.0f;
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view4, (Property<View, Float>) property, fArr);
                            objectAnimatorOfFloat2.setInterpolator(new InterpolatorC300840Bjz(0.65f, 0.0f, 0.35f, 1.0f));
                            objectAnimatorOfFloat2.setDuration(150L);
                            objectAnimatorOfFloat2.setStartDelay(150L);
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03ej
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view4);
                                    function0.invoke();
                                }
                            });
                            animatorSet.start();
                        } else {
                            function0.invoke();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("当前在预览模式下点击的卡片为：click position: ");
                        sb.append(c2ItemViewHolder.getAdapterPosition());
                        sb.append(", aid: ");
                        sb.append(aid);
                        Log.d("PreviewDirectEnter", StringBuilderCache.release(sb));
                    }
                }
                c = 0;
                i = -1;
                i2 = 1;
            }
        }
        if (this.q) {
            C1B63 c1b632 = LJIILIIL().getViewContext().LIZ;
            if (c1b632 != null && (listLJI = c1b632.LJI()) != null) {
                for (C2ItemViewHolder c2ItemViewHolder2 : listLJI) {
                    if ((c2ItemViewHolder2 instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder = (C2FeedBaseViewHolder) c2ItemViewHolder2) != null && (c2Card = c2FeedBaseViewHolder.h) != null && (aweme = C1BBR.LJFF(c2Card).LIZ) != null) {
                        C1BCM.LJJIII(aweme, i2);
                    }
                }
            }
            C2PreviewViewModel c2PreviewViewModelLJJIJIIJI3 = LJJIJIIJI();
            if (c2PreviewViewModelLJJIJIIJI3 != null && (mutableLiveData2 = c2PreviewViewModelLJJIJIIJI3.h) != null && (value2 = mutableLiveData2.getValue()) != null) {
                Iterator<T> it = value2.iterator();
                while (it.hasNext()) {
                    Aweme aweme5 = ((C1BBI) ((Pair) it.next()).getFirst()).LIZ;
                    if (aweme5 != null) {
                        C1BCM.LJJIII(aweme5, i2);
                    }
                }
            }
            C2PreviewViewModel c2PreviewViewModelLJJIJIIJI4 = LJJIJIIJI();
            if (c2PreviewViewModelLJJIJIIJI4 != null && (mutableLiveData = c2PreviewViewModelLJJIJIIJI4.k) != null && (value = mutableLiveData.getValue()) != null) {
                Iterator<T> it2 = value.iterator();
                while (it2.hasNext()) {
                    Aweme aweme6 = ((C1BBI) ((Pair) it2.next()).getFirst()).LIZ;
                    if (aweme6 != null) {
                        C1BCM.LJJIII(aweme6, i2);
                    }
                }
                return;
            }
            return;
        }
        function0.invoke();
    }
}
