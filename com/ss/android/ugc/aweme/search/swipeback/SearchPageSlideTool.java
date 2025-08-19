package com.ss.android.ugc.aweme.search.swipeback;

import X.C1164480gId;
import X.C1165660gKX;
import X.C1175810gau;
import X.C777820UWj;
import X.C860960XjH;
import Y.AUListenerS20S0201000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.SearchIntermediateView;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ui.LongPressPlayControlModalUIHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimize;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimizeConfig;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.swipeback.SearchPageSlideTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.Result;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS0S0801001_26;
import kotlin.jvm.internal.ALambdaS145S0400000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS86S0210000_26;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchPageSlideTool {
    public static boolean LIZ;

    public static boolean LIZIZ(WeakReference weakReference) {
        FragmentActivity fragmentActivity;
        if (LIZ || (fragmentActivity = (FragmentActivity) weakReference.get()) == null || fragmentActivity.isFinishing() || fragmentActivity.isDestroyed() || fragmentActivity.isChangingConfigurations()) {
            return false;
        }
        SearchSwipeBackViewModel searchSwipeBackViewModelLIZ = C860960XjH.LIZ(fragmentActivity);
        if (searchSwipeBackViewModelLIZ != null && searchSwipeBackViewModelLIZ.Yk1()) {
            return false;
        }
        return true;
    }

    public static Triple LIZ(C1164480gId c1164480gId) {
        SwipeBackLayout swipeBackLayoutX3;
        SwipeBackLayout swipeBackLayoutVV;
        SwipeBackLayout swipeBackLayoutVV2;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        SearchSwipeBaseActivity searchSwipeBaseActivity;
        FragmentActivity fragmentActivity = c1164480gId.LIZIZ.get();
        Boolean boolValueOf3 = null;
        if ((fragmentActivity instanceof SearchResultActivity) && (searchSwipeBaseActivity = (SearchSwipeBaseActivity) fragmentActivity) != null) {
            swipeBackLayoutX3 = searchSwipeBaseActivity.X3();
        } else {
            swipeBackLayoutX3 = null;
        }
        C1165660gKX c1165660gKX = c1164480gId.LJ.get();
        if (c1165660gKX != null) {
            swipeBackLayoutVV = c1165660gKX.vV();
        } else {
            swipeBackLayoutVV = null;
        }
        C1175810gau c1175810gau = c1164480gId.LIZLLL.get();
        if (c1175810gau != null) {
            swipeBackLayoutVV2 = c1175810gau.vV();
        } else {
            swipeBackLayoutVV2 = null;
        }
        if (swipeBackLayoutX3 != null) {
            boolValueOf = Boolean.valueOf(swipeBackLayoutX3.getEnableGesture());
        } else {
            boolValueOf = null;
        }
        if (swipeBackLayoutVV != null) {
            boolValueOf2 = Boolean.valueOf(swipeBackLayoutVV.getEnableGesture());
        } else {
            boolValueOf2 = null;
        }
        if (swipeBackLayoutVV2 != null) {
            boolValueOf3 = Boolean.valueOf(swipeBackLayoutVV2.getEnableGesture());
        }
        Triple triple = new Triple(boolValueOf, boolValueOf2, boolValueOf3);
        if (swipeBackLayoutX3 != null) {
            swipeBackLayoutX3.setEnableGesture(false);
        }
        if (swipeBackLayoutVV != null) {
            swipeBackLayoutVV.setEnableGesture(false);
        }
        if (swipeBackLayoutVV2 != null) {
            swipeBackLayoutVV2.setEnableGesture(false);
        }
        return triple;
    }

    public static void LIZJ(C1164480gId c1164480gId, Triple triple) {
        SwipeBackLayout swipeBackLayoutX3;
        SwipeBackLayout swipeBackLayoutVV;
        SearchSwipeBaseActivity searchSwipeBaseActivity;
        FragmentActivity fragmentActivity = c1164480gId.LIZIZ.get();
        SwipeBackLayout swipeBackLayoutVV2 = null;
        if ((fragmentActivity instanceof SearchResultActivity) && (searchSwipeBaseActivity = (SearchSwipeBaseActivity) fragmentActivity) != null) {
            swipeBackLayoutX3 = searchSwipeBaseActivity.X3();
        } else {
            swipeBackLayoutX3 = null;
        }
        C1165660gKX c1165660gKX = c1164480gId.LJ.get();
        if (c1165660gKX != null) {
            swipeBackLayoutVV = c1165660gKX.vV();
        } else {
            swipeBackLayoutVV = null;
        }
        C1175810gau c1175810gau = c1164480gId.LIZLLL.get();
        if (c1175810gau != null) {
            swipeBackLayoutVV2 = c1175810gau.vV();
        }
        Boolean bool = (Boolean) triple.getFirst();
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (swipeBackLayoutX3 != null) {
                swipeBackLayoutX3.setEnableGesture(zBooleanValue);
            }
        }
        Boolean bool2 = (Boolean) triple.getSecond();
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            if (swipeBackLayoutVV != null) {
                swipeBackLayoutVV.setEnableGesture(zBooleanValue2);
            }
        }
        Boolean bool3 = (Boolean) triple.getThird();
        if (bool3 != null) {
            boolean zBooleanValue3 = bool3.booleanValue();
            if (swipeBackLayoutVV2 != null) {
                swipeBackLayoutVV2.setEnableGesture(zBooleanValue3);
            }
        }
    }

    public static void LIZLLL(WeakReference activityRef, Function2 observer) {
        FragmentActivity fragmentActivity;
        SearchResultActivity searchResultActivity;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ViewGroup viewGroup;
        Window window;
        Intrinsics.checkNotNullParameter(activityRef, "activityRef");
        Intrinsics.checkNotNullParameter(observer, "observer");
        SearchBackGestureOptimizeConfig searchBackGestureOptimizeConfig = SearchBackGestureOptimize.LIZ;
        if (SearchBackGestureOptimize.LJI((Context) activityRef.get()) && LIZIZ(activityRef) && (fragmentActivity = (FragmentActivity) activityRef.get()) != null && fragmentActivity.getSupportFragmentManager().getBackStackEntryCount() <= 0 && (!fragmentActivity.isTaskRoot())) {
            Object obj = activityRef.get();
            if (obj instanceof SearchResultActivity) {
                searchResultActivity = (SearchResultActivity) obj;
            } else {
                searchResultActivity = null;
            }
            Activity activity = (Activity) activityRef.get();
            if (activity != null && (window = activity.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
            if (searchResultActivity != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, SearchBackGestureOptimize.LIZJ().getSlideByActivityDuration(), new ALambdaS857S0100000_26(searchResultActivity, 951), AFLambdaS356S0000000_4.get$arr$(554), new ALambdaS888S0100000_4(observer, (Function2<? super Aweme, ? super Map<String, String>, Unit>) 675));
                return;
            } else {
                observer.invoke(Boolean.FALSE, null);
                return;
            }
        }
        observer.invoke(Boolean.FALSE, null);
    }

    public static void LJI(final C1164480gId pageContext, Function2 observer) {
        boolean z;
        View viewLIZIZ;
        final RecyclerView recyclerViewEV;
        AppCompatImageView appCompatImageView;
        View view;
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(observer, "observer");
        SearchBackGestureOptimizeConfig searchBackGestureOptimizeConfig = SearchBackGestureOptimize.LIZ;
        if (SearchBackGestureOptimize.LIZIZ(pageContext.LIZIZ.get()) && SearchBackGestureOptimize.LIZJ().getSlideResultToSugEnable()) {
            z = true;
        } else {
            z = false;
        }
        if (z && LIZIZ(pageContext.LIZIZ)) {
            final SearchResultFragment searchResultFragment = pageContext.LIZJ.get();
            C1175810gau c1175810gau = pageContext.LIZLLL.get();
            if (c1175810gau != null && (view = c1175810gau.getView()) != null) {
                viewLIZIZ = LongPressPlayControlModalUIHelper.LIZIZ(view);
            } else {
                viewLIZIZ = null;
            }
            final SearchIntermediateView searchIntermediateView = pageContext.LJI.get();
            C1165660gKX c1165660gKX = pageContext.LJ.get();
            if (c1165660gKX != null) {
                recyclerViewEV = c1165660gKX.EV();
            } else {
                recyclerViewEV = null;
            }
            C1175810gau c1175810gau2 = pageContext.LIZLLL.get();
            if (c1175810gau2 != null) {
                appCompatImageView = c1175810gau2.n;
            } else {
                appCompatImageView = null;
            }
            if (searchResultFragment != null && viewLIZIZ != null && searchIntermediateView != null && recyclerViewEV != null && appCompatImageView != null) {
                float translationX = viewLIZIZ.getTranslationX();
                Drawable background = viewLIZIZ.getBackground();
                int visibility = appCompatImageView.getVisibility();
                Drawable background2 = appCompatImageView.getBackground();
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                final AppCompatImageView appCompatImageView2 = appCompatImageView;
                final View view2 = viewLIZIZ;
                LJIIIZ(viewLIZIZ, SearchBackGestureOptimize.LIZJ().getSlideResultToSugDuration(), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.search.swipeback.SearchPageSlideTool$slideResult2Sug$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        appCompatImageView2.setVisibility(0);
                        if (pageContext.LIZ()) {
                            booleanRef.element = searchResultFragment.VX(appCompatImageView2, new ALambdaS903S0100000_19(appCompatImageView2, 576));
                        } else {
                            appCompatImageView2.setBackgroundColor(pageContext.LIZ);
                        }
                        view2.setBackgroundColor(pageContext.LIZ);
                        searchIntermediateView.setAlpha(1.0f);
                        searchIntermediateView.setVisibility(0);
                        recyclerViewEV.setVisibility(0);
                        return Unit.INSTANCE;
                    }
                }, AFLambdaS356S0000000_4.get$arr$(557), new ALambdaS0S0801001_26(appCompatImageView, visibility, booleanRef, background2, viewLIZIZ, translationX, background, pageContext, LIZ(pageContext), observer, 1));
                return;
            }
            observer.invoke(Boolean.FALSE, null);
            return;
        }
        observer.invoke(Boolean.FALSE, null);
    }

    public static Object LJ(boolean z, WeakReference weakReference, Continuation continuation) throws NoSuchMethodException, SecurityException {
        FragmentActivity fragmentActivity;
        SearchResultActivity searchResultActivity;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ViewGroup viewGroup;
        Window window;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        SearchBackGestureOptimizeConfig searchBackGestureOptimizeConfig = SearchBackGestureOptimize.LIZ;
        if (SearchBackGestureOptimize.LJI((Context) weakReference.get()) && z && LIZIZ(weakReference) && (fragmentActivity = (FragmentActivity) weakReference.get()) != null && fragmentActivity.getSupportFragmentManager().getBackStackEntryCount() <= 0 && (!fragmentActivity.isTaskRoot())) {
            Object obj = weakReference.get();
            if (obj instanceof SearchResultActivity) {
                searchResultActivity = (SearchResultActivity) obj;
            } else {
                searchResultActivity = null;
            }
            Activity activity = (Activity) weakReference.get();
            if (activity != null && (window = activity.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
            if (searchResultActivity != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, SearchBackGestureOptimize.LIZJ().getSlideByActivityDuration(), new ALambdaS857S0100000_26(searchResultActivity, 952), AFLambdaS356S0000000_4.get$arr$(555), new ALambdaS903S0100000_19(safeContinuation, (Continuation<? super C777820UWj>) 574));
            } else {
                C777820UWj c777820UWj = new C777820UWj(false, null);
                Result.m1866constructorimpl(c777820UWj);
                safeContinuation.resumeWith(c777820UWj);
            }
        } else {
            C777820UWj c777820UWj2 = new C777820UWj(false, null);
            Result.m1866constructorimpl(c777820UWj2);
            safeContinuation.resumeWith(c777820UWj2);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static void LJIIIIZZ(boolean z, final C1164480gId pageContext, final Function2 observer) {
        boolean z2;
        final RecyclerView recyclerViewEV;
        ViewGroup viewGroup;
        View view;
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(observer, "observer");
        SearchBackGestureOptimizeConfig searchBackGestureOptimizeConfig = SearchBackGestureOptimize.LIZ;
        if (SearchBackGestureOptimize.LIZIZ(pageContext.LIZIZ.get()) && SearchBackGestureOptimize.LIZJ().getSlideSugToSquareEnable()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && z && LIZIZ(pageContext.LIZIZ)) {
            C1165660gKX c1165660gKX = pageContext.LJ.get();
            if (c1165660gKX != null) {
                recyclerViewEV = c1165660gKX.EV();
                viewGroup = c1165660gKX.E;
            } else {
                recyclerViewEV = null;
                viewGroup = null;
            }
            ContainerIntermediateFragment containerIntermediateFragment = pageContext.LJFF.get();
            if (containerIntermediateFragment != null) {
                view = containerIntermediateFragment.getView();
            } else {
                view = null;
            }
            if (recyclerViewEV != null && viewGroup != null && view != null) {
                final float translationX = recyclerViewEV.getTranslationX();
                final float z3 = recyclerViewEV.getZ();
                final Drawable background = recyclerViewEV.getBackground();
                final Triple tripleLIZ = LIZ(pageContext);
                LJIIIZ(recyclerViewEV, SearchBackGestureOptimize.LIZJ().getSlideSugToSquareDuration(), new ALambdaS145S0400000_26(recyclerViewEV, c1165660gKX, viewGroup, view, 3), AFLambdaS356S0000000_4.get$arr$(559), new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.search.swipeback.SearchPageSlideTool$slideSug2Square$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        bool.booleanValue();
                        recyclerViewEV.setVisibility(8);
                        recyclerViewEV.setZ(z3);
                        recyclerViewEV.setTranslationX(translationX);
                        recyclerViewEV.setBackground(background);
                        SearchPageSlideTool.LIZJ(pageContext, tripleLIZ);
                        observer.invoke(Boolean.TRUE, "drawer");
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            observer.invoke(Boolean.FALSE, null);
            return;
        }
        observer.invoke(Boolean.FALSE, null);
    }

    public static void LJFF(boolean z, final C1164480gId pageContext, Function2 observer) {
        boolean z2;
        View viewLIZIZ;
        AppCompatImageView appCompatImageView;
        ViewGroup viewGroup;
        final View view;
        final RecyclerView recyclerViewEV;
        Integer numValueOf;
        Object tag;
        String name;
        View view2;
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(observer, "observer");
        SearchBackGestureOptimizeConfig searchBackGestureOptimizeConfig = SearchBackGestureOptimize.LIZ;
        if (SearchBackGestureOptimize.LIZIZ(pageContext.LIZIZ.get()) && SearchBackGestureOptimize.LIZJ().getSlideResultToSquareEnable()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && z && LIZIZ(pageContext.LIZIZ)) {
            final SearchResultFragment searchResultFragment = pageContext.LIZJ.get();
            C1175810gau c1175810gau = pageContext.LIZLLL.get();
            if (c1175810gau != null && (view2 = c1175810gau.getView()) != null) {
                viewLIZIZ = LongPressPlayControlModalUIHelper.LIZIZ(view2);
            } else {
                viewLIZIZ = null;
            }
            C1175810gau c1175810gau2 = pageContext.LIZLLL.get();
            if (c1175810gau2 != null) {
                appCompatImageView = c1175810gau2.n;
            } else {
                appCompatImageView = null;
            }
            C1165660gKX c1165660gKX = pageContext.LJ.get();
            if (c1165660gKX != null) {
                viewGroup = c1165660gKX.E;
            } else {
                viewGroup = null;
            }
            ContainerIntermediateFragment containerIntermediateFragment = pageContext.LJFF.get();
            if (containerIntermediateFragment != null) {
                view = containerIntermediateFragment.getView();
            } else {
                view = null;
            }
            final SearchIntermediateView searchIntermediateView = pageContext.LJI.get();
            C1165660gKX c1165660gKX2 = pageContext.LJ.get();
            if (c1165660gKX2 != null) {
                recyclerViewEV = c1165660gKX2.EV();
            } else {
                recyclerViewEV = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("container: id=");
            if (viewLIZIZ != null) {
                numValueOf = Integer.valueOf(viewLIZIZ.getId());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" tag=");
            if (viewLIZIZ != null) {
                tag = viewLIZIZ.getTag();
            } else {
                tag = null;
            }
            sb.append(tag);
            sb.append(" name=");
            if (viewLIZIZ != null) {
                name = viewLIZIZ.getClass().getName();
            } else {
                name = null;
            }
            sb.append(name);
            StringBuilderCache.release(sb);
            if (searchResultFragment != null && viewLIZIZ != null && viewGroup != null && searchIntermediateView != null && appCompatImageView != null && view != null && recyclerViewEV != null) {
                float translationX = viewLIZIZ.getTranslationX();
                Drawable background = viewLIZIZ.getBackground();
                int visibility = appCompatImageView.getVisibility();
                Drawable background2 = appCompatImageView.getBackground();
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                final AppCompatImageView appCompatImageView2 = appCompatImageView;
                final View view3 = viewLIZIZ;
                final ViewGroup viewGroup2 = viewGroup;
                LJIIIZ(viewLIZIZ, SearchBackGestureOptimize.LIZJ().getSlideResultToSquareDuration(), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.search.swipeback.SearchPageSlideTool$slideResult2Square$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        appCompatImageView2.setVisibility(0);
                        if (pageContext.LIZ()) {
                            booleanRef.element = searchResultFragment.VX(appCompatImageView2, new ALambdaS903S0100000_19(appCompatImageView2, 575));
                        } else {
                            appCompatImageView2.setBackgroundColor(pageContext.LIZ);
                        }
                        view3.setBackgroundColor(pageContext.LIZ);
                        searchIntermediateView.setAlpha(1.0f);
                        searchIntermediateView.setVisibility(0);
                        viewGroup2.setVisibility(0);
                        view.setVisibility(0);
                        recyclerViewEV.setVisibility(8);
                        return Unit.INSTANCE;
                    }
                }, AFLambdaS356S0000000_4.get$arr$(556), new ALambdaS0S0801001_26(appCompatImageView, visibility, booleanRef, background2, viewLIZIZ, translationX, background, pageContext, LIZ(pageContext), observer, 0));
                return;
            }
            observer.invoke(Boolean.FALSE, null);
            return;
        }
        observer.invoke(Boolean.FALSE, null);
    }

    public static void LJII(boolean z, final C1164480gId pageContext, final Function2 observer) {
        boolean z2;
        View viewLIZIZ;
        Integer numValueOf;
        Object tag;
        String name;
        final ViewGroup viewGroup;
        View view;
        View view2;
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(observer, "observer");
        SearchBackGestureOptimizeConfig searchBackGestureOptimizeConfig = SearchBackGestureOptimize.LIZ;
        final boolean z3 = true;
        if (SearchBackGestureOptimize.LIZIZ(pageContext.LIZIZ.get()) && SearchBackGestureOptimize.LIZJ().getSlideSugToResultEnable()) {
            z2 = true;
        } else {
            z2 = false;
        }
        final Drawable background = null;
        if (z2 && z && LIZIZ(pageContext.LIZIZ)) {
            C1175810gau c1175810gau = pageContext.LIZLLL.get();
            if (c1175810gau != null && (view2 = c1175810gau.getView()) != null) {
                viewLIZIZ = LongPressPlayControlModalUIHelper.LIZIZ(view2);
            } else {
                viewLIZIZ = null;
            }
            final SearchIntermediateView searchIntermediateView = pageContext.LJI.get();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("container: id=");
            if (viewLIZIZ != null) {
                numValueOf = Integer.valueOf(viewLIZIZ.getId());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" tag=");
            if (viewLIZIZ != null) {
                tag = viewLIZIZ.getTag();
            } else {
                tag = null;
            }
            sb.append(tag);
            sb.append(" name=");
            if (viewLIZIZ != null) {
                name = viewLIZIZ.getClass().getName();
            } else {
                name = null;
            }
            sb.append(name);
            StringBuilderCache.release(sb);
            if (searchIntermediateView != null && viewLIZIZ != null) {
                final float translationX = searchIntermediateView.getTranslationX();
                final Triple tripleLIZ = LIZ(pageContext);
                SearchResultFragment searchResultFragment = pageContext.LIZJ.get();
                if (searchResultFragment != null && (view = (View) searchResultFragment.b1.getValue()) != null && view.getVisibility() == 0 && SearchBackGestureOptimize.LIZJ().getDynamicAmbientFix()) {
                    SearchResultFragment searchResultFragment2 = pageContext.LIZJ.get();
                    if (searchResultFragment2 != null) {
                        viewGroup = (ViewGroup) searchResultFragment2.g1.getValue();
                        if (viewGroup != null) {
                            background = viewGroup.getBackground();
                        }
                    }
                    LJIIIZ(searchIntermediateView, SearchBackGestureOptimize.LIZJ().getSlideSugToResultDuration(), new ALambdaS86S0210000_26(z3, viewGroup, viewLIZIZ, 1), AFLambdaS356S0000000_4.get$arr$(558), new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.search.swipeback.SearchPageSlideTool$slideSug2Result$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            ViewGroup viewGroup2;
                            bool.booleanValue();
                            if (z3 && (viewGroup2 = viewGroup) != null) {
                                viewGroup2.setBackground(background);
                            }
                            searchIntermediateView.setVisibility(8);
                            searchIntermediateView.setTranslationX(translationX);
                            SearchPageSlideTool.LIZJ(pageContext, tripleLIZ);
                            observer.invoke(Boolean.TRUE, "drawer");
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                z3 = false;
                viewGroup = null;
                LJIIIZ(searchIntermediateView, SearchBackGestureOptimize.LIZJ().getSlideSugToResultDuration(), new ALambdaS86S0210000_26(z3, viewGroup, viewLIZIZ, 1), AFLambdaS356S0000000_4.get$arr$(558), new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.search.swipeback.SearchPageSlideTool$slideSug2Result$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        ViewGroup viewGroup2;
                        bool.booleanValue();
                        if (z3 && (viewGroup2 = viewGroup) != null) {
                            viewGroup2.setBackground(background);
                        }
                        searchIntermediateView.setVisibility(8);
                        searchIntermediateView.setTranslationX(translationX);
                        SearchPageSlideTool.LIZJ(pageContext, tripleLIZ);
                        observer.invoke(Boolean.TRUE, "drawer");
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            observer.invoke(Boolean.FALSE, null);
            return;
        }
        observer.invoke(Boolean.FALSE, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIZ(View view, long j, Function0 function0, Function1 function1, Function1 function12) throws NoSuchMethodException, SecurityException {
        LIZ = true;
        function0.invoke();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = function12;
        int i = view.getContext().getResources().getDisplayMetrics().widthPixels;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, i);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        try {
            Method declaredMethod = ValueAnimator.class.getDeclaredMethod("overrideDurationScale", Float.TYPE);
            declaredMethod.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, valueAnimatorOfFloat, new Object[]{Float.valueOf(1.0f)});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.swipeback.SearchPageSlideTool", "ovani3dusca1", "java/lang/Exception", ProfileManager.VERSION);
        }
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0201000_1(i, function1, view, 4));
        final Ref.LongRef longRef = new Ref.LongRef();
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.08Es
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                longRef.element = System.currentTimeMillis();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function1<Boolean, Unit> function13 = objectRef.element;
                if (function13 != null) {
                    function13.invoke(Boolean.FALSE);
                }
                objectRef.element = null;
                SearchPageSlideTool.LIZ = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function1<Boolean, Unit> function13 = objectRef.element;
                if (function13 != null) {
                    function13.invoke(Boolean.TRUE);
                }
                objectRef.element = null;
                SearchPageSlideTool.LIZ = false;
            }
        });
        valueAnimatorOfFloat.start();
    }
}
