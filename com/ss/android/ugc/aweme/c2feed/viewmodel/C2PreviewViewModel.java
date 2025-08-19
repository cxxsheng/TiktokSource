package com.ss.android.ugc.aweme.c2feed.viewmodel;

import X.C18MP;
import X.C1BBI;
import X.C1BCW;
import X.C2204461B9l;
import X.InterfaceC2205911BFa;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper;
import com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper;
import com.ss.android.ugc.aweme.c2feed.helper.C2PreviewVerticalLayoutHelper;
import com.ss.android.ugc.aweme.c2feed.helper.C2PreviewWindowLayoutHelper;
import com.ss.android.ugc.aweme.c2feed.ui.XTabContainerCustomViewPager;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewDirectEnterDetailPageExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewLayoutStyleExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewLayoutType;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewWindowLayoutConfig;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class C2PreviewViewModel extends ViewModel {
    public static long w;
    public static final /* synthetic */ int x = 0;
    public CleanModeCommand d;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData<Set<C1BCW>> g;
    public final MutableLiveData<Set<Pair<C1BBI, C2204461B9l>>> h;
    public final MutableLiveData<Boolean> i;
    public final MutableLiveData<Set<C1BCW>> j;
    public final MutableLiveData<Set<Pair<C1BBI, C2204461B9l>>> k;
    public final MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Float> f8792m;
    public final MutableLiveData<PreviewModeGesture> n;
    public final MutableLiveData<Boolean> o;
    public final MutableLiveData<Pair<Integer, String>> p;
    public InterfaceC2205911BFa q;
    public final MutableLiveData<Pair<Integer, Integer>> r;
    public AnimatorSet s;

    /* renamed from: t, reason: collision with root package name */
    public Long f8793t;
    public Long u;
    public Function0<Boolean> v;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(171));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(83));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(84));
    public final MutableStateFlow<PreviewState> e = StateFlowKt.MutableStateFlow(PreviewState.NORMAL.INSTANCE);

    /* JADX WARN: Removed duplicated region for block: B:264:0x0955  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0971  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x09b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Yk1(final com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r20, androidx.fragment.app.FragmentActivity r21, X.C1BJP r22, boolean r23, android.animation.ValueAnimator[] r24, android.animation.ValueAnimator[] r25, int r26, kotlin.jvm.functions.Function0 r27, int r28) {
        /*
            Method dump skipped, instructions count: 2906
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel.Yk1(com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel, androidx.fragment.app.FragmentActivity, X.1BJP, boolean, android.animation.ValueAnimator[], android.animation.ValueAnimator[], int, kotlin.jvm.functions.Function0, int):void");
    }

    public final boolean bl1() {
        if (!cl1() && !al1()) {
            return false;
        }
        return true;
    }

    public final boolean fl1() {
        return Intrinsics.areEqual(this.e.getValue(), PreviewState.NORMAL.INSTANCE);
    }

    public final boolean dl1() {
        if (!Intrinsics.areEqual(this.e.getValue(), PreviewState.DOUBLE_PREVIEW.INSTANCE) && !Intrinsics.areEqual(this.e.getValue(), PreviewState.SINGLE_PREVIEW.INSTANCE)) {
            return false;
        }
        return true;
    }

    public final boolean el1() {
        boolean zLIZ = C2PreviewWindowLayoutConfig.LIZ();
        boolean zAreEqual = Intrinsics.areEqual(this.n.getValue(), PreviewModeGesture.SLIDE_VERTICAL_AND_ENTER_DOUBLE.INSTANCE);
        if (zLIZ && zAreEqual) {
            return true;
        }
        return false;
    }

    public final boolean al1() {
        return SetsKt__SetsKt.setOf((Object[]) new PreviewState[]{PreviewState.DOUBLE_PREVIEW.INSTANCE, PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE, PreviewState.DOUBLE_PREVIEW_TO_NORMAL.INSTANCE, PreviewState.DOUBLE_PREVIEW_TO_DOUBLE_NORMAL.INSTANCE, PreviewState.DOUBLE_PREVIEW_TO_SINGLE_NORMAL.INSTANCE}).contains(this.e.getValue());
    }

    public final boolean cl1() {
        return SetsKt__SetsKt.setOf((Object[]) new PreviewState[]{PreviewState.SINGLE_PREVIEW.INSTANCE, PreviewState.NORMAL_TO_SINGLE_PREVIEW.INSTANCE, PreviewState.SINGLE_PREVIEW_TO_NORMAL.INSTANCE, PreviewState.SINGLE_PREVIEW_TO_SINGLE_NORMAL.INSTANCE, PreviewState.SINGLE_PREVIEW_TO_DOUBLE_NORMAL.INSTANCE}).contains(this.e.getValue());
    }

    public final boolean gl1() {
        int iIntValue;
        String second;
        boolean z;
        Pair<Integer, String> value = this.p.getValue();
        if (value != null) {
            iIntValue = value.getFirst().intValue();
        } else {
            iIntValue = -1;
        }
        Pair<Integer, String> value2 = this.p.getValue();
        if (value2 == null || (second = value2.getSecond()) == null) {
            second = "";
        }
        boolean zLIZ = C2PreviewDirectEnterDetailPageExp.LIZ();
        if (iIntValue >= 0 && second.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (zLIZ && z) {
            return true;
        }
        return false;
    }

    public C2PreviewViewModel() {
        Boolean bool = Boolean.FALSE;
        this.f = new MutableLiveData<>(bool);
        this.g = new MutableLiveData<>(new LinkedHashSet());
        this.h = new MutableLiveData<>(new LinkedHashSet());
        this.i = new MutableLiveData<>(bool);
        this.j = new MutableLiveData<>(new LinkedHashSet());
        this.k = new MutableLiveData<>(new LinkedHashSet());
        this.l = new MutableLiveData<>(bool);
        this.f8792m = new MutableLiveData<>(Float.valueOf(0.8f));
        this.n = new MutableLiveData<>(PreviewModeGesture.NULL.INSTANCE);
        this.o = new MutableLiveData<>(bool);
        this.p = new MutableLiveData<>(new Pair(-1, ""));
        this.r = new MutableLiveData<>(new Pair(0, 0));
    }

    public final void jl1(FragmentActivity fragmentActivity) {
        ICleanModeService iCleanModeService;
        CleanModeCommand cleanModeCommand = this.d;
        if (cleanModeCommand != null && (iCleanModeService = (ICleanModeService) this.a.getValue()) != null) {
            iCleanModeService.toggleCleanMode(fragmentActivity, "homepage_hot", cleanModeCommand.LJ());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void kl1(android.animation.ObjectAnimator[] r11, java.lang.Long r12) {
        /*
            int r6 = r11.length
            r5 = 0
        L2:
            if (r5 >= r6) goto L37
            r4 = r11[r5]
            long r2 = r4.getDuration()
            if (r12 == 0) goto L31
            long r9 = r12.longValue()
            r7 = 0
            int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r0 <= 0) goto L2f
            r0 = 1
        L17:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L31
            long r0 = r12.longValue()
        L25:
            long r0 = java.lang.Math.min(r2, r0)
            r4.setDuration(r0)
            int r5 = r5 + 1
            goto L2
        L2f:
            r0 = 0
            goto L17
        L31:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L25
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel.kl1(android.animation.ObjectAnimator[], java.lang.Long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void ll1(android.animation.ValueAnimator[] r11, java.lang.Long r12) {
        /*
            int r6 = r11.length
            r5 = 0
        L2:
            if (r5 >= r6) goto L37
            r4 = r11[r5]
            long r2 = r4.getDuration()
            if (r12 == 0) goto L31
            long r9 = r12.longValue()
            r7 = 0
            int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r0 <= 0) goto L2f
            r0 = 1
        L17:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L31
            long r0 = r12.longValue()
        L25:
            long r0 = java.lang.Math.min(r2, r0)
            r4.setDuration(r0)
            int r5 = r5 + 1
            goto L2
        L2f:
            r0 = 0
            goto L17
        L31:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L25
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel.ll1(android.animation.ValueAnimator[], java.lang.Long):void");
    }

    public final void hl1(int i, View single, View view, View view2, View view3, XTabContainerCustomViewPager viewPager, final Function0 function0, ValueAnimator[] valueAnimatorArr) {
        int i2;
        boolean z;
        Object[] array;
        int i3;
        ValueAnimator[] valueAnimatorArrLJIIIIZZ;
        final ArrayList arrayList = new ArrayList();
        C2PreviewLayoutType c2PreviewLayoutTypeLIZ = C2PreviewLayoutStyleExp.LIZ();
        int[] iArr = C18MP.LIZ;
        int i4 = iArr[c2PreviewLayoutTypeLIZ.ordinal()];
        boolean z2 = true;
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 == 3) {
                    C2PreviewWindowLayoutHelper.LIZ.getClass();
                    Intrinsics.checkNotNullParameter(viewPager, "viewPager");
                    Intrinsics.checkNotNullParameter(single, "single");
                    Intrinsics.checkNotNullParameter(view, "double");
                    single.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    int width = viewPager.getWidth();
                    C2PreviewWindowLayoutHelper.WindowPreviewItemType windowPreviewItemType = C2PreviewWindowLayoutHelper.WindowPreviewItemType.SMALL_CARD;
                    float fLJIILJJIL = C2PreviewWindowLayoutHelper.LJIILJJIL(width, windowPreviewItemType);
                    float fLJIILIIL = C2PreviewWindowLayoutHelper.LJIILIIL(viewPager.getHeight(), windowPreviewItemType);
                    C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
                    long jLJIIJ = C2PreviewWindowLayoutHelper.LJIIJ();
                    long jLJIIJ2 = C2PreviewWindowLayoutHelper.LJIIJ();
                    PathInterpolator pathInterpolator = C2PreviewWindowLayoutHelper.LIZLLL;
                    c2MoveAnimHelper.getClass();
                    ObjectAnimator[] objectAnimatorArrLJII = C2MoveAnimHelper.LJII(single, fLJIILJJIL, fLJIILIIL, 0.24f, 0.24f, jLJIIJ, jLJIIJ2, pathInterpolator, false, null);
                    view.setTranslationX(viewPager.getWidth() * (-1.0f));
                    float translationX = view.getTranslationX();
                    int width2 = viewPager.getWidth();
                    C2PreviewWindowLayoutHelper.WindowPreviewItemType windowPreviewItemType2 = C2PreviewWindowLayoutHelper.WindowPreviewItemType.LARGE_CARD;
                    ObjectAnimator[] objectAnimatorArrLJII2 = C2MoveAnimHelper.LJII(view, translationX + C2PreviewWindowLayoutHelper.LJIILJJIL(width2, windowPreviewItemType2), C2PreviewWindowLayoutHelper.LJIILIIL(viewPager.getHeight(), windowPreviewItemType2) - (i * 0.82f), 0.82f, 0.82f, C2PreviewWindowLayoutHelper.LIZJ(), C2PreviewWindowLayoutHelper.LIZJ(), pathInterpolator, true, arrayList);
                    i2 = 2;
                    SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                    spreadBuilder.addSpread(objectAnimatorArrLJII);
                    spreadBuilder.addSpread(objectAnimatorArrLJII2);
                    array = spreadBuilder.toArray(new ObjectAnimator[spreadBuilder.size()]);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i2 = 2;
                C2PreviewVerticalLayoutHelper.LIZ.getClass();
                Intrinsics.checkNotNullParameter(viewPager, "viewPager");
                Intrinsics.checkNotNullParameter(single, "single");
                Intrinsics.checkNotNullParameter(view, "double");
                single.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                int width3 = viewPager.getWidth();
                C2PreviewVerticalLayoutHelper.VerticalPreviewItemType verticalPreviewItemType = C2PreviewVerticalLayoutHelper.VerticalPreviewItemType.BOTTOM_CARD;
                float fLJIIIIZZ = C2PreviewVerticalLayoutHelper.LJIIIIZZ(width3, verticalPreviewItemType);
                float fLJII = C2PreviewVerticalLayoutHelper.LJII(viewPager.getHeight(), verticalPreviewItemType);
                C2MoveAnimHelper c2MoveAnimHelper2 = C2MoveAnimHelper.LIZ;
                long jLIZIZ = C2PreviewVerticalLayoutHelper.LIZIZ();
                long jLIZIZ2 = C2PreviewVerticalLayoutHelper.LIZIZ();
                PathInterpolator pathInterpolator2 = C2PreviewVerticalLayoutHelper.LIZJ;
                c2MoveAnimHelper2.getClass();
                ObjectAnimator[] objectAnimatorArrLJII3 = C2MoveAnimHelper.LJII(single, fLJIIIIZZ, fLJII, 0.92f, 0.92f, jLIZIZ, jLIZIZ2, pathInterpolator2, false, null);
                view.setTranslationX(viewPager.getWidth() * (-1.0f));
                float translationX2 = view.getTranslationX();
                int width4 = viewPager.getWidth();
                C2PreviewVerticalLayoutHelper.VerticalPreviewItemType verticalPreviewItemType2 = C2PreviewVerticalLayoutHelper.VerticalPreviewItemType.TOP_CARD;
                float fLJIIIIZZ2 = translationX2 + C2PreviewVerticalLayoutHelper.LJIIIIZZ(width4, verticalPreviewItemType2);
                float fLJII2 = C2PreviewVerticalLayoutHelper.LJII(viewPager.getHeight(), verticalPreviewItemType2);
                long jLIZIZ3 = C2PreviewVerticalLayoutHelper.LIZIZ();
                long jLIZIZ4 = C2PreviewVerticalLayoutHelper.LIZIZ();
                c2MoveAnimHelper2.getClass();
                ObjectAnimator[] objectAnimatorArrLJII4 = C2MoveAnimHelper.LJII(view, fLJIIIIZZ2, fLJII2, 0.88f, 0.88f, jLIZIZ3, jLIZIZ4, pathInterpolator2, false, null);
                SpreadBuilder spreadBuilder2 = new SpreadBuilder(2);
                spreadBuilder2.addSpread(objectAnimatorArrLJII3);
                spreadBuilder2.addSpread(objectAnimatorArrLJII4);
                array = spreadBuilder2.toArray(new ObjectAnimator[spreadBuilder2.size()]);
            }
        } else {
            i2 = 2;
            C2PreviewHorizontalLayoutHelper.LIZ.getClass();
            Intrinsics.checkNotNullParameter(viewPager, "viewPager");
            Intrinsics.checkNotNullParameter(single, "single");
            Intrinsics.checkNotNullParameter(view, "double");
            single.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
            if (iFoldCommonServiceDelegate.isFoldDevice() && iFoldCommonServiceDelegate.getFoldStatus() == 3 && iFoldCommonServiceDelegate.getFoldType() == 1) {
                z = true;
            } else {
                z2 = false;
                z = false;
            }
            int width5 = viewPager.getWidth();
            C2PreviewHorizontalLayoutHelper.HorizontalPreviewItemType horizontalPreviewItemType = C2PreviewHorizontalLayoutHelper.HorizontalPreviewItemType.RIGHT_CARD;
            float fLJI = C2PreviewHorizontalLayoutHelper.LJI(width5, horizontalPreviewItemType, z2);
            float fLJFF = C2PreviewHorizontalLayoutHelper.LJFF(viewPager.getHeight(), horizontalPreviewItemType);
            C2MoveAnimHelper c2MoveAnimHelper3 = C2MoveAnimHelper.LIZ;
            long jLIZLLL = C2PreviewHorizontalLayoutHelper.LIZLLL();
            long jLIZLLL2 = C2PreviewHorizontalLayoutHelper.LIZLLL();
            Interpolator interpolatorLIZIZ = C2PreviewHorizontalLayoutHelper.LIZIZ();
            c2MoveAnimHelper3.getClass();
            ObjectAnimator[] objectAnimatorArrLJII5 = C2MoveAnimHelper.LJII(single, fLJI, fLJFF, 0.68f, 0.68f, jLIZLLL, jLIZLLL2, interpolatorLIZIZ, false, null);
            view.setTranslationX(viewPager.getWidth() * (-1.0f));
            float translationX3 = view.getTranslationX();
            int width6 = viewPager.getWidth();
            C2PreviewHorizontalLayoutHelper.HorizontalPreviewItemType horizontalPreviewItemType2 = C2PreviewHorizontalLayoutHelper.HorizontalPreviewItemType.LEFT_CARD;
            float fLJI2 = C2PreviewHorizontalLayoutHelper.LJI(width6, horizontalPreviewItemType2, z) + translationX3;
            float fLJFF2 = C2PreviewHorizontalLayoutHelper.LJFF(viewPager.getHeight(), horizontalPreviewItemType2);
            long jLIZLLL3 = C2PreviewHorizontalLayoutHelper.LIZLLL();
            long jLIZLLL4 = C2PreviewHorizontalLayoutHelper.LIZLLL();
            Interpolator interpolatorLIZIZ2 = C2PreviewHorizontalLayoutHelper.LIZIZ();
            c2MoveAnimHelper3.getClass();
            ObjectAnimator[] objectAnimatorArrLJII6 = C2MoveAnimHelper.LJII(view, fLJI2, fLJFF2, 0.65f, 0.65f, jLIZLLL3, jLIZLLL4, interpolatorLIZIZ2, false, null);
            SpreadBuilder spreadBuilder3 = new SpreadBuilder(2);
            spreadBuilder3.addSpread(objectAnimatorArrLJII5);
            spreadBuilder3.addSpread(objectAnimatorArrLJII6);
            array = spreadBuilder3.toArray(new ObjectAnimator[spreadBuilder3.size()]);
        }
        int i5 = iArr[C2PreviewLayoutStyleExp.LIZ().ordinal()];
        if (i5 != 1) {
            if (i5 != i2) {
                i3 = 3;
                if (i5 == 3) {
                    C2PreviewWindowLayoutHelper.LIZ.getClass();
                    valueAnimatorArrLJIIIIZZ = C2PreviewWindowLayoutHelper.LJI(single, view, view2, true, i, arrayList);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i3 = 3;
                C2PreviewVerticalLayoutHelper.LIZ.getClass();
                valueAnimatorArrLJIIIIZZ = C2PreviewVerticalLayoutHelper.LIZLLL(single, view, view2, view3);
            }
        } else {
            i3 = 3;
            C2PreviewHorizontalLayoutHelper.LIZ.getClass();
            valueAnimatorArrLJIIIIZZ = C2PreviewHorizontalLayoutHelper.LJIIIIZZ(single, view, view2);
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.1BIo
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.f8793t = Long.valueOf(System.currentTimeMillis());
                List<C1BJS> list = arrayList;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (((C1BJS) obj).LIZ) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((C1BJS) it.next()).LIZ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                List<C1BJS> list = arrayList;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (!((C1BJS) obj).LIZ) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((C1BJS) it.next()).LIZ();
                }
                C1BJI.LIZIZ.LIZLLL = Long.valueOf(System.currentTimeMillis());
                ALog.d("xqdebug", "previewMob endEnterPreviewTs:" + System.currentTimeMillis() + ' ');
                this.a.u = Long.valueOf(System.currentTimeMillis() - NullableExtensionsKt.LIZIZ(this.a.f8793t));
                this.a.e.setValue(PreviewState.SINGLE_PREVIEW.INSTANCE);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        SpreadBuilder spreadBuilder4 = new SpreadBuilder(i3);
        spreadBuilder4.addSpread(array);
        spreadBuilder4.addSpread(valueAnimatorArrLJIIIIZZ);
        spreadBuilder4.addSpread(valueAnimatorArr);
        animatorSet2.playTogether((Animator[]) spreadBuilder4.toArray(new Animator[spreadBuilder4.size()]));
        animatorSet2.start();
        this.s = animatorSet2;
    }

    public final void Zk1(int i, View view, final View single, View view2, View view3, XTabContainerCustomViewPager viewPager, final Function0 function0, boolean z, ValueAnimator[] valueAnimatorArr) {
        ObjectAnimator[] objectAnimatorArrLJII;
        int i2;
        ObjectAnimator[] objectAnimatorArr;
        int i3;
        ValueAnimator valueAnimatorLJIILIIL;
        ValueAnimator[] valueAnimatorArrLJIIJ;
        long jLongValue;
        final ArrayList arrayList = new ArrayList();
        C2PreviewLayoutType c2PreviewLayoutTypeLIZ = C2PreviewLayoutStyleExp.LIZ();
        int[] iArr = C18MP.LIZ;
        int i4 = iArr[c2PreviewLayoutTypeLIZ.ordinal()];
        View view4 = view;
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 == 3) {
                    C2PreviewWindowLayoutHelper c2PreviewWindowLayoutHelper = C2PreviewWindowLayoutHelper.LIZ;
                    Boolean boolValueOf = Boolean.valueOf(gl1());
                    Boolean boolValueOf2 = Boolean.valueOf(el1());
                    c2PreviewWindowLayoutHelper.getClass();
                    Intrinsics.checkNotNullParameter(viewPager, "viewPager");
                    Intrinsics.checkNotNullParameter(single, "single");
                    Intrinsics.checkNotNullParameter(view4, "double");
                    C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
                    long jLJIIJJI = C2PreviewWindowLayoutHelper.LJIIJJI(boolValueOf, boolValueOf2);
                    long jLJIIJJI2 = C2PreviewWindowLayoutHelper.LJIIJJI(boolValueOf, boolValueOf2);
                    PathInterpolator pathInterpolator = C2PreviewWindowLayoutHelper.LIZLLL;
                    c2MoveAnimHelper.getClass();
                    ObjectAnimator[] objectAnimatorArrLJII2 = C2MoveAnimHelper.LJII(view4, 0.0f, 0.0f, 1.0f, 1.0f, jLJIIJJI, jLJIIJJI2, pathInterpolator, false, null);
                    ObjectAnimator[] objectAnimatorArrLJII3 = C2MoveAnimHelper.LJII(single, viewPager.getWidth(), 0.0f, 1.0f, 1.0f, C2PreviewWindowLayoutHelper.LIZLLL(boolValueOf, boolValueOf2), C2PreviewWindowLayoutHelper.LIZLLL(boolValueOf, boolValueOf2), pathInterpolator, false, arrayList);
                    SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                    spreadBuilder.addSpread(objectAnimatorArrLJII3);
                    spreadBuilder.addSpread(objectAnimatorArrLJII2);
                    objectAnimatorArr = (ObjectAnimator[]) spreadBuilder.toArray(new ObjectAnimator[spreadBuilder.size()]);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                C2PreviewVerticalLayoutHelper c2PreviewVerticalLayoutHelper = C2PreviewVerticalLayoutHelper.LIZ;
                Boolean boolValueOf3 = Boolean.valueOf(gl1());
                c2PreviewVerticalLayoutHelper.getClass();
                Intrinsics.checkNotNullParameter(viewPager, "viewPager");
                Intrinsics.checkNotNullParameter(single, "single");
                Intrinsics.checkNotNullParameter(view4, "double");
                C2MoveAnimHelper c2MoveAnimHelper2 = C2MoveAnimHelper.LIZ;
                long jLIZJ = C2PreviewVerticalLayoutHelper.LIZJ(boolValueOf3);
                long jLIZJ2 = C2PreviewVerticalLayoutHelper.LIZJ(boolValueOf3);
                PathInterpolator pathInterpolator2 = C2PreviewVerticalLayoutHelper.LIZJ;
                c2MoveAnimHelper2.getClass();
                ObjectAnimator[] objectAnimatorArrLJII4 = C2MoveAnimHelper.LJII(view4, 0.0f, 0.0f, 1.0f, 1.0f, jLIZJ, jLIZJ2, pathInterpolator2, false, null);
                float width = viewPager.getWidth();
                long jLIZJ3 = C2PreviewVerticalLayoutHelper.LIZJ(boolValueOf3);
                long jLIZJ4 = C2PreviewVerticalLayoutHelper.LIZJ(boolValueOf3);
                c2MoveAnimHelper2.getClass();
                ObjectAnimator[] objectAnimatorArrLJII5 = C2MoveAnimHelper.LJII(single, width, 0.0f, 1.0f, 1.0f, jLIZJ3, jLIZJ4, pathInterpolator2, false, null);
                SpreadBuilder spreadBuilder2 = new SpreadBuilder(2);
                spreadBuilder2.addSpread(objectAnimatorArrLJII5);
                spreadBuilder2.addSpread(objectAnimatorArrLJII4);
                objectAnimatorArr = (ObjectAnimator[]) spreadBuilder2.toArray(new ObjectAnimator[spreadBuilder2.size()]);
            }
            i2 = 2;
        } else {
            C2PreviewHorizontalLayoutHelper.LIZ.getClass();
            Intrinsics.checkNotNullParameter(viewPager, "viewPager");
            Intrinsics.checkNotNullParameter(single, "single");
            Intrinsics.checkNotNullParameter(view4, "double");
            C2MoveAnimHelper c2MoveAnimHelper3 = C2MoveAnimHelper.LIZ;
            long jLJ = C2PreviewHorizontalLayoutHelper.LJ();
            long jLJ2 = C2PreviewHorizontalLayoutHelper.LJ();
            Interpolator interpolatorLIZJ = C2PreviewHorizontalLayoutHelper.LIZJ();
            c2MoveAnimHelper3.getClass();
            ObjectAnimator[] objectAnimatorArrLJII6 = C2MoveAnimHelper.LJII(view4, 0.0f, 0.0f, 1.0f, 1.0f, jLJ, jLJ2, interpolatorLIZJ, false, null);
            if (C2PreviewHorizontalLayoutHelper.LIZ() && !z) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(single, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
                objectAnimatorOfFloat.setInterpolator(C2PreviewHorizontalLayoutHelper.LJ);
                objectAnimatorOfFloat.setDuration(C2PreviewHorizontalLayoutHelper.LJ());
                objectAnimatorArrLJII = new ObjectAnimator[]{objectAnimatorOfFloat};
            } else {
                float width2 = viewPager.getWidth();
                long jLJ3 = C2PreviewHorizontalLayoutHelper.LJ();
                long jLJ4 = C2PreviewHorizontalLayoutHelper.LJ();
                c2MoveAnimHelper3.getClass();
                objectAnimatorArrLJII = C2MoveAnimHelper.LJII(single, width2, 0.0f, 1.0f, 1.0f, jLJ3, jLJ4, null, false, null);
            }
            i2 = 2;
            SpreadBuilder spreadBuilder3 = new SpreadBuilder(2);
            spreadBuilder3.addSpread(objectAnimatorArrLJII);
            spreadBuilder3.addSpread(objectAnimatorArrLJII6);
            objectAnimatorArr = (ObjectAnimator[]) spreadBuilder3.toArray(new ObjectAnimator[spreadBuilder3.size()]);
        }
        int i5 = iArr[C2PreviewLayoutStyleExp.LIZ().ordinal()];
        if (i5 != 1) {
            if (i5 != i2) {
                i3 = 3;
                if (i5 == 3) {
                    C2PreviewWindowLayoutHelper c2PreviewWindowLayoutHelper2 = C2PreviewWindowLayoutHelper.LIZ;
                    Boolean boolValueOf4 = Boolean.valueOf(gl1());
                    Boolean boolValueOf5 = Boolean.valueOf(el1());
                    c2PreviewWindowLayoutHelper2.getClass();
                    C2MoveAnimHelper c2MoveAnimHelper4 = C2MoveAnimHelper.LIZ;
                    long jLIZLLL = C2PreviewWindowLayoutHelper.LIZLLL(boolValueOf4, boolValueOf5);
                    PathInterpolator pathInterpolator3 = C2PreviewWindowLayoutHelper.LIZLLL;
                    c2MoveAnimHelper4.getClass();
                    valueAnimatorLJIILIIL = C2MoveAnimHelper.LJIIZILJ(jLIZLLL, pathInterpolator3);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i3 = 3;
                C2PreviewVerticalLayoutHelper c2PreviewVerticalLayoutHelper2 = C2PreviewVerticalLayoutHelper.LIZ;
                Boolean boolValueOf6 = Boolean.valueOf(gl1());
                c2PreviewVerticalLayoutHelper2.getClass();
                C2MoveAnimHelper c2MoveAnimHelper5 = C2MoveAnimHelper.LIZ;
                long jLIZJ5 = C2PreviewVerticalLayoutHelper.LIZJ(boolValueOf6);
                PathInterpolator pathInterpolator4 = C2PreviewVerticalLayoutHelper.LIZJ;
                c2MoveAnimHelper5.getClass();
                valueAnimatorLJIILIIL = C2MoveAnimHelper.LJIIZILJ(jLIZJ5, pathInterpolator4);
            }
        } else {
            i3 = 3;
            C2PreviewHorizontalLayoutHelper.LIZ.getClass();
            valueAnimatorLJIILIIL = C2PreviewHorizontalLayoutHelper.LJIILIIL();
        }
        int i6 = iArr[C2PreviewLayoutStyleExp.LIZ().ordinal()];
        if (i6 != 1) {
            if (i6 != i2) {
                if (i6 == i3) {
                    C2PreviewWindowLayoutHelper c2PreviewWindowLayoutHelper3 = C2PreviewWindowLayoutHelper.LIZ;
                    Boolean boolValueOf7 = Boolean.valueOf(gl1());
                    Boolean boolValueOf8 = Boolean.valueOf(el1());
                    c2PreviewWindowLayoutHelper3.getClass();
                    view4 = view4;
                    valueAnimatorArrLJIIJ = C2PreviewWindowLayoutHelper.LJII(single, view4, view2, false, boolValueOf7, boolValueOf8, i, false, arrayList);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                C2PreviewVerticalLayoutHelper c2PreviewVerticalLayoutHelper3 = C2PreviewVerticalLayoutHelper.LIZ;
                Boolean boolValueOf9 = Boolean.valueOf(gl1());
                c2PreviewVerticalLayoutHelper3.getClass();
                valueAnimatorArrLJIIJ = C2PreviewVerticalLayoutHelper.LJFF(single, view4, view2, view3, boolValueOf9);
            }
        } else {
            C2PreviewHorizontalLayoutHelper.LIZ.getClass();
            valueAnimatorArrLJIIJ = C2PreviewHorizontalLayoutHelper.LJIIJ(single, view4, view2);
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        final View view5 = view4;
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.1BIq
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                List<C1BJS> list = arrayList;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (((C1BJS) obj).LIZ) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((C1BJS) it.next()).LIZ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                List<C1BJS> list = arrayList;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (!((C1BJS) obj).LIZ) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((C1BJS) it.next()).LIZ();
                }
                C2MoveAnimHelper c2MoveAnimHelper6 = C2MoveAnimHelper.LIZ;
                View view6 = single;
                View view7 = view5;
                c2MoveAnimHelper6.getClass();
                C2MoveAnimHelper.LJJ(view6, view7, false);
                this.e.setValue(PreviewState.DOUBLE_PREVIEW_TO_DOUBLE_NORMAL_END.INSTANCE);
                this.e.setValue(PreviewState.NORMAL.INSTANCE);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        if (z) {
            SpreadBuilder spreadBuilder4 = new SpreadBuilder(4);
            kl1(objectAnimatorArr, this.u);
            spreadBuilder4.addSpread(objectAnimatorArr);
            ll1(valueAnimatorArrLJIIJ, this.u);
            spreadBuilder4.addSpread(valueAnimatorArrLJIIJ);
            Long l = this.u;
            long duration = valueAnimatorLJIILIIL.getDuration();
            if (l != null && l.longValue() > 0) {
                jLongValue = l.longValue();
            } else {
                jLongValue = Long.MAX_VALUE;
            }
            valueAnimatorLJIILIIL.setDuration(Math.min(duration, jLongValue));
            spreadBuilder4.add(valueAnimatorLJIILIIL);
            ll1(valueAnimatorArr, this.u);
            spreadBuilder4.addSpread(valueAnimatorArr);
            animatorSet2.playTogether((Animator[]) spreadBuilder4.toArray(new Animator[spreadBuilder4.size()]));
        } else {
            SpreadBuilder spreadBuilder5 = new SpreadBuilder(4);
            spreadBuilder5.addSpread(objectAnimatorArr);
            spreadBuilder5.addSpread(valueAnimatorArrLJIIJ);
            spreadBuilder5.add(valueAnimatorLJIILIIL);
            spreadBuilder5.addSpread(valueAnimatorArr);
            animatorSet2.playTogether((Animator[]) spreadBuilder5.toArray(new Animator[spreadBuilder5.size()]));
        }
        animatorSet2.start();
        this.s = animatorSet2;
    }

    public final void il1(int i, View view, final View view2, View view3, View view4, XTabContainerCustomViewPager viewPager, final Function0 function0, boolean z, ValueAnimator[] valueAnimatorArr) {
        ObjectAnimator[] objectAnimatorArrLJII;
        int i2;
        ObjectAnimator[] objectAnimatorArr;
        ValueAnimator[] valueAnimatorArrLJIIJ;
        final ArrayList arrayList = new ArrayList();
        C2PreviewLayoutType c2PreviewLayoutTypeLIZ = C2PreviewLayoutStyleExp.LIZ();
        int[] iArr = C18MP.LIZ;
        int i3 = iArr[c2PreviewLayoutTypeLIZ.ordinal()];
        View single = view;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    C2PreviewWindowLayoutHelper c2PreviewWindowLayoutHelper = C2PreviewWindowLayoutHelper.LIZ;
                    Boolean boolValueOf = Boolean.valueOf(gl1());
                    Boolean boolValueOf2 = Boolean.valueOf(el1());
                    c2PreviewWindowLayoutHelper.getClass();
                    Intrinsics.checkNotNullParameter(viewPager, "viewPager");
                    Intrinsics.checkNotNullParameter(single, "single");
                    Intrinsics.checkNotNullParameter(view2, "double");
                    C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
                    long jLJIIJJI = C2PreviewWindowLayoutHelper.LJIIJJI(boolValueOf, boolValueOf2);
                    long jLJIIJJI2 = C2PreviewWindowLayoutHelper.LJIIJJI(boolValueOf, boolValueOf2);
                    PathInterpolator pathInterpolator = C2PreviewWindowLayoutHelper.LIZLLL;
                    c2MoveAnimHelper.getClass();
                    ObjectAnimator[] objectAnimatorArrLJII2 = C2MoveAnimHelper.LJII(single, 0.0f, 0.0f, 1.0f, 1.0f, jLJIIJJI, jLJIIJJI2, pathInterpolator, false, null);
                    ObjectAnimator[] objectAnimatorArrLJII3 = C2MoveAnimHelper.LJII(view2, viewPager.getWidth() * (-1.0f), 0.0f, 1.0f, 1.0f, C2PreviewWindowLayoutHelper.LIZLLL(boolValueOf, boolValueOf2), C2PreviewWindowLayoutHelper.LIZLLL(boolValueOf, boolValueOf2), pathInterpolator, false, arrayList);
                    SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                    spreadBuilder.addSpread(objectAnimatorArrLJII2);
                    spreadBuilder.addSpread(objectAnimatorArrLJII3);
                    objectAnimatorArr = (ObjectAnimator[]) spreadBuilder.toArray(new ObjectAnimator[spreadBuilder.size()]);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                C2PreviewVerticalLayoutHelper c2PreviewVerticalLayoutHelper = C2PreviewVerticalLayoutHelper.LIZ;
                Boolean boolValueOf3 = Boolean.valueOf(gl1());
                c2PreviewVerticalLayoutHelper.getClass();
                Intrinsics.checkNotNullParameter(viewPager, "viewPager");
                Intrinsics.checkNotNullParameter(single, "single");
                Intrinsics.checkNotNullParameter(view2, "double");
                C2MoveAnimHelper c2MoveAnimHelper2 = C2MoveAnimHelper.LIZ;
                long jLIZJ = C2PreviewVerticalLayoutHelper.LIZJ(boolValueOf3);
                long jLIZJ2 = C2PreviewVerticalLayoutHelper.LIZJ(boolValueOf3);
                PathInterpolator pathInterpolator2 = C2PreviewVerticalLayoutHelper.LIZJ;
                c2MoveAnimHelper2.getClass();
                ObjectAnimator[] objectAnimatorArrLJII4 = C2MoveAnimHelper.LJII(single, 0.0f, 0.0f, 1.0f, 1.0f, jLIZJ, jLIZJ2, pathInterpolator2, false, null);
                long jLIZJ3 = C2PreviewVerticalLayoutHelper.LIZJ(boolValueOf3);
                long jLIZJ4 = C2PreviewVerticalLayoutHelper.LIZJ(boolValueOf3);
                c2MoveAnimHelper2.getClass();
                ObjectAnimator[] objectAnimatorArrLJII5 = C2MoveAnimHelper.LJII(view2, viewPager.getWidth() * (-1.0f), 0.0f, 1.0f, 1.0f, jLIZJ3, jLIZJ4, pathInterpolator2, false, null);
                SpreadBuilder spreadBuilder2 = new SpreadBuilder(2);
                spreadBuilder2.addSpread(objectAnimatorArrLJII4);
                spreadBuilder2.addSpread(objectAnimatorArrLJII5);
                objectAnimatorArr = (ObjectAnimator[]) spreadBuilder2.toArray(new ObjectAnimator[spreadBuilder2.size()]);
            }
            i2 = 2;
        } else {
            C2PreviewHorizontalLayoutHelper.LIZ.getClass();
            Intrinsics.checkNotNullParameter(viewPager, "viewPager");
            Intrinsics.checkNotNullParameter(single, "single");
            Intrinsics.checkNotNullParameter(view2, "double");
            C2MoveAnimHelper c2MoveAnimHelper3 = C2MoveAnimHelper.LIZ;
            long jLJ = C2PreviewHorizontalLayoutHelper.LJ();
            long jLJ2 = C2PreviewHorizontalLayoutHelper.LJ();
            Interpolator interpolatorLIZJ = C2PreviewHorizontalLayoutHelper.LIZJ();
            c2MoveAnimHelper3.getClass();
            ObjectAnimator[] objectAnimatorArrLJII6 = C2MoveAnimHelper.LJII(single, 0.0f, 0.0f, 1.0f, 1.0f, jLJ, jLJ2, interpolatorLIZJ, false, null);
            if (C2PreviewHorizontalLayoutHelper.LIZ() && !z) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, viewPager.getWidth() * (-2.0f));
                objectAnimatorOfFloat.setInterpolator(C2PreviewHorizontalLayoutHelper.LJ);
                objectAnimatorOfFloat.setDuration(C2PreviewHorizontalLayoutHelper.LJ());
                objectAnimatorArrLJII = new ObjectAnimator[]{objectAnimatorOfFloat};
            } else {
                long jLJ3 = C2PreviewHorizontalLayoutHelper.LJ();
                long jLJ4 = C2PreviewHorizontalLayoutHelper.LJ();
                Interpolator interpolatorLIZJ2 = C2PreviewHorizontalLayoutHelper.LIZJ();
                c2MoveAnimHelper3.getClass();
                objectAnimatorArrLJII = C2MoveAnimHelper.LJII(view2, viewPager.getWidth() * (-1.0f), 0.0f, 1.0f, 1.0f, jLJ3, jLJ4, interpolatorLIZJ2, false, null);
            }
            i2 = 2;
            SpreadBuilder spreadBuilder3 = new SpreadBuilder(2);
            spreadBuilder3.addSpread(objectAnimatorArrLJII6);
            spreadBuilder3.addSpread(objectAnimatorArrLJII);
            objectAnimatorArr = (ObjectAnimator[]) spreadBuilder3.toArray(new ObjectAnimator[spreadBuilder3.size()]);
        }
        int i4 = iArr[C2PreviewLayoutStyleExp.LIZ().ordinal()];
        if (i4 != 1) {
            if (i4 != i2) {
                if (i4 == 3) {
                    C2PreviewWindowLayoutHelper c2PreviewWindowLayoutHelper2 = C2PreviewWindowLayoutHelper.LIZ;
                    Boolean boolValueOf4 = Boolean.valueOf(gl1());
                    Boolean boolValueOf5 = Boolean.valueOf(el1());
                    c2PreviewWindowLayoutHelper2.getClass();
                    single = single;
                    valueAnimatorArrLJIIJ = C2PreviewWindowLayoutHelper.LJII(single, view2, view3, true, boolValueOf4, boolValueOf5, i, false, arrayList);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                C2PreviewVerticalLayoutHelper c2PreviewVerticalLayoutHelper2 = C2PreviewVerticalLayoutHelper.LIZ;
                Boolean boolValueOf6 = Boolean.valueOf(gl1());
                c2PreviewVerticalLayoutHelper2.getClass();
                valueAnimatorArrLJIIJ = C2PreviewVerticalLayoutHelper.LJFF(single, view2, view3, view4, boolValueOf6);
            }
        } else {
            C2PreviewHorizontalLayoutHelper.LIZ.getClass();
            valueAnimatorArrLJIIJ = C2PreviewHorizontalLayoutHelper.LJIIJ(single, view2, view3);
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        final View view5 = single;
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.1BIr
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                List<C1BJS> list = arrayList;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (((C1BJS) obj).LIZ) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((C1BJS) it.next()).LIZ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                List<C1BJS> list = arrayList;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (!((C1BJS) obj).LIZ) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((C1BJS) it.next()).LIZ();
                }
                C2MoveAnimHelper c2MoveAnimHelper4 = C2MoveAnimHelper.LIZ;
                View view6 = view5;
                View view7 = view2;
                c2MoveAnimHelper4.getClass();
                C2MoveAnimHelper.LJJ(view6, view7, false);
                this.e.setValue(PreviewState.SINGLE_PREVIEW_TO_SINGLE_NORMAL_END.INSTANCE);
                this.e.setValue(PreviewState.NORMAL.INSTANCE);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        if (z) {
            SpreadBuilder spreadBuilder4 = new SpreadBuilder(3);
            kl1(objectAnimatorArr, this.u);
            spreadBuilder4.addSpread(objectAnimatorArr);
            ll1(valueAnimatorArrLJIIJ, this.u);
            spreadBuilder4.addSpread(valueAnimatorArrLJIIJ);
            ll1(valueAnimatorArr, this.u);
            spreadBuilder4.addSpread(valueAnimatorArr);
            animatorSet2.playTogether((Animator[]) spreadBuilder4.toArray(new Animator[spreadBuilder4.size()]));
        } else {
            SpreadBuilder spreadBuilder5 = new SpreadBuilder(3);
            spreadBuilder5.addSpread(objectAnimatorArr);
            spreadBuilder5.addSpread(valueAnimatorArrLJIIJ);
            spreadBuilder5.addSpread(valueAnimatorArr);
            animatorSet2.playTogether((Animator[]) spreadBuilder5.toArray(new Animator[spreadBuilder5.size()]));
        }
        animatorSet2.start();
        this.s = animatorSet2;
    }
}
