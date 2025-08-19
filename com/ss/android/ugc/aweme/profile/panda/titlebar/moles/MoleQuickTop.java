package com.ss.android.ugc.aweme.profile.panda.titlebar.moles;

import X.AbstractC19287710Rc;
import X.C0XVK;
import X.C0XVL;
import X.C0XZ1;
import X.C10N5;
import X.C10OS;
import X.C19281410Or;
import X.C19292310Sw;
import X.C19295510Uc;
import X.C19348710g6;
import X.C3232017b;
import X.C817760Vvn;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.profile.experiment.ProfileQuickToTopThresholdSettings;
import com.ss.android.ugc.aweme.profile.panda.bubble.QuickToTopGuideBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class MoleQuickTop extends C0XZ1 {
    public C0XVK e;
    public C10N5 f;

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.QUICK_TOP;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.e;
    }

    @Override // X.C0XZ1
    public final boolean LIZ() {
        return !LJIILJJIL();
    }

    @Override // X.C0XZ1
    public final void LJIJ() {
        C0XVK c0xvk = this.e;
        if (c0xvk != null) {
            ViewExtensionsKt.makeGone(c0xvk);
        }
    }

    @Override // X.C0XZ1
    public final void LJIILIIL() {
        Drawable drawableMutate;
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        Drawable drawable = ContextCompat.getDrawable(fragmentActivityLIZJ, R.drawable.__res_0x7f082afe);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ, R.color.TextPrimary));
        } else {
            drawableMutate = null;
        }
        C0XVL c0xvl = new C0XVL(fragmentActivityLIZJ);
        c0xvl.LIZJ = true;
        c0xvl.LIZLLL = drawableMutate;
        C0XVK c0xvkLIZ = c0xvl.LIZ();
        this.e = c0xvkLIZ;
        c0xvkLIZ.setContentDescription(C817760Vvn.LJFF(R.string.__res_0x7f110be1));
        C0XVK c0xvk = this.e;
        if (c0xvk != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, c0xvk, new ALambdaS922S0100000_38(this, 715));
        }
        this.f = new C10N5(this);
    }

    public final void LJIL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C10N5 c10n5 = this.f;
        if (c10n5 != null) {
            String str = c10n5.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTabFragmentDestroy, fragment = ");
            sb.append(fragment);
            PandaLog.LIZLLL(str, StringBuilderCache.release(sb));
            c10n5.LIZIZ.remove(fragment);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJJLI(final Fragment fragment) {
        final View viewLJJLIIIJJIZ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        final C10N5 c10n5 = this.f;
        if (c10n5 != null) {
            String str = c10n5.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTabFragmentCreate, fragment = ");
            sb.append(fragment);
            PandaLog.LIZLLL(str, StringBuilderCache.release(sb));
            if (fragment instanceof AbstractC19287710Rc) {
                viewLJJLIIIJJIZ = ((AbstractC19287710Rc) fragment).LJJI();
            } else if (fragment instanceof C10OS) {
                viewLJJLIIIJJIZ = ((C10OS) fragment).LJJLIIIJJIZ();
            } else {
                viewLJJLIIIJJIZ = null;
            }
            if (C3232017b.LIZ(C10N5.LIZ(fragment)) && !(fragment instanceof PostTabFragment2)) {
                String str2 = c10n5.LIZLLL;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addScrollListener, fragment = ");
                sb2.append(fragment);
                PandaLog.LIZLLL(str2, StringBuilderCache.release(sb2));
                if (viewLJJLIIIJJIZ instanceof RecyclerView) {
                    ((RecyclerView) viewLJJLIIIJJIZ).addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.10N6
                        public int a;

                        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                            super.onScrolled(recyclerView, i, i2);
                            if (i2 == 0) {
                                this.a = ((RecyclerView) viewLJJLIIIJJIZ).computeVerticalScrollOffset();
                            } else {
                                this.a += i2;
                            }
                            if (this.a > UtilityKotlinExtentionsKt.getDp(((Number) ProfileQuickToTopThresholdSettings.LIZ.getValue()).intValue())) {
                                c10n5.LIZJ(fragment);
                            } else {
                                c10n5.LIZIZ(fragment);
                            }
                        }
                    });
                }
            }
        }
    }

    public final void LJJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C10N5 c10n5 = this.f;
        if (c10n5 != null && !(fragment instanceof C19281410Or) && !(fragment instanceof CollectTabParentFragment)) {
            c10n5.LIZJ = new WeakReference<>(fragment);
            String str = c10n5.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTabSelect: ");
            sb.append(fragment);
            PandaLog.LIZLLL(str, StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(((LinkedHashMap) c10n5.LIZIZ).get(fragment), Boolean.TRUE)) {
                c10n5.LIZJ(fragment);
            } else {
                c10n5.LIZIZ(fragment);
            }
        }
    }

    public final void LJIJJ(Fragment fragment, boolean z) {
        WeakReference<Fragment> weakReference;
        final C0XVK c0xvk = this.e;
        if (c0xvk != null) {
            C10N5 c10n5 = this.f;
            if (c10n5 != null && ((fragment != null || ((weakReference = c10n5.LIZJ) != null && (fragment = weakReference.get()) != null)) && C19295510Uc.LIZIZ(fragment))) {
                c10n5.LIZIZ.put(fragment, Boolean.FALSE);
            }
            if (c0xvk.getVisibility() != 0) {
                return;
            }
            c0xvk.clearAnimation();
            if (z) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(300L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.10N7
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c0xvk.setVisibility(8);
                    }
                });
                c0xvk.startAnimation(alphaAnimation);
                return;
            }
            c0xvk.setVisibility(8);
        }
    }

    public final void LJJI(Fragment fragment, boolean z) {
        String str;
        int iLIZ;
        final C0XVK c0xvk = this.e;
        if (c0xvk != null) {
            C10N5 c10n5 = this.f;
            if (c10n5 != null && fragment != null && C19295510Uc.LIZIZ(fragment)) {
                c10n5.LIZIZ.put(fragment, Boolean.TRUE);
            }
            if (c0xvk.getVisibility() == 0) {
                return;
            }
            c0xvk.clearAnimation();
            if (z) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(300L);
                c0xvk.startAnimation(alphaAnimation);
            }
            c0xvk.setVisibility(0);
            HashMap map = new HashMap();
            map.put("enter_from", "others_homepage");
            C19348710g6 c19348710g6LJIIJJI = LJIIJJI();
            String str2 = null;
            if (c19348710g6LJIIJJI != null) {
                str = c19348710g6LJIIJJI.LJJIIZI;
            } else {
                str = null;
            }
            map.put("to_user_id", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("output_fast_return_show", map, "com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop", "com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop", "showQuickToTop", "(Landroidx/fragment/app/Fragment;Z)V", "0");
            HashMap map2 = new HashMap();
            if (this.f != null) {
                iLIZ = C10N5.LIZ(fragment);
            } else {
                iLIZ = -1;
            }
            map2.put("tab_id", String.valueOf(iLIZ));
            C19348710g6 c19348710g6LJIIJJI2 = LJIIJJI();
            if (c19348710g6LJIIJJI2 != null) {
                str2 = c19348710g6LJIIJJI2.LJJIIZI;
            }
            map2.put("to_user_id", str2);
            map2.put("tab_name", C19292310Sw.LIZIZ(iLIZ));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_back_to_top_show", map2, "com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop", "com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop", "showQuickToTop", "(Landroidx/fragment/app/Fragment;Z)V", "0");
            TimonTransmit.android_view_View_post(c0xvk, new Runnable() { // from class: X.10N0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ProfileBubbleManager profileBubbleManager;
                    C10TZ c10tzLJI = this.a.LJI();
                    if (c10tzLJI != null && (profileBubbleManager = c10tzLJI.q) != null) {
                        C0XVK c0xvk2 = c0xvk;
                        C19348710g6 c19348710g6LJIIJJI3 = this.a.LJIIJJI();
                        final QuickToTopGuideBubbleManager quickToTopGuideBubbleManager = (QuickToTopGuideBubbleManager) profileBubbleManager.LJIIJJI.getValue();
                        quickToTopGuideBubbleManager.LIZJ = c0xvk2;
                        quickToTopGuideBubbleManager.LJ = c19348710g6LJIIJJI3;
                        if (c0xvk2 != null) {
                            if (c0xvk2.getWidth() != 0) {
                                quickToTopGuideBubbleManager.LJFF.invoke();
                            } else {
                                TimonTransmit.android_view_View_post(c0xvk2, new Runnable() { // from class: X.10Mz
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        quickToTopGuideBubbleManager.LJFF.invoke();
                                    }
                                });
                            }
                        }
                    }
                }
            });
        }
    }
}
