package com.ss.android.ugc.aweme.c2feed.helper;

import X.AbstractC2206581BHp;
import X.AbstractC2206631BHu;
import X.C0G0D;
import X.C0MFC;
import X.C1314050kBs;
import X.C14HE;
import X.C1BCM;
import X.C1BF6;
import X.C1BHH;
import X.C1BIT;
import X.C1BIU;
import X.C1BIW;
import X.C1BIY;
import X.C1BIZ;
import X.C1BJI;
import X.C2206531BHk;
import X.C2206611BHs;
import X.C2206621BHt;
import X.C2206691BIa;
import X.C2206711BIc;
import X.C2206751BIg;
import X.C2206801BIl;
import X.C569160MDv;
import X.C569170MDw;
import X.C788130Up6;
import X.C920003bv;
import X.C979103lS;
import X.InterfaceC1665400tKZ;
import Y.AObjectS0S2500000_46;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS213S0100000_29;
import Y.AUListenerS233S0200000_46;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2feed.exp.C2DoubleToSingleDelayExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2SwitchDirectlyMonitorSettings;
import com.ss.android.ugc.aweme.c2feed.exp.C2TopTabHideTouchInterceptedFix;
import com.ss.android.ugc.aweme.c2feed.helper.C2EnterAnimHelper;
import com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2feed.ui.XTabContainerCustomViewPager;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2AnimDurationEnterExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2AnimDurationExitExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2BackAlphaAnimDurationExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2BackWithAlphaAnimExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HideButtonAndChangeAnimExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecBackBtnAnimExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2SingleToDoubleTopViewFixSettings;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.exp.C2RecResumePlayInversionExp;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import com.ss.android.ugc.aweme.feed.helper.C2TabChangeHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SpreadBuilder;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class C2OtherEntranceViewModel extends ViewModel {
    public static final /* synthetic */ int p = 0;
    public final MutableLiveData<C1BIY> a = new MutableLiveData<>(C1BIZ.LIZ);
    public final MutableLiveData<Boolean> b;
    public final MutableLiveData<Boolean> c;
    public final float d;
    public final float e;
    public final MutableLiveData<Boolean> f;
    public final NextLiveData<Float> g;
    public C2206531BHk h;
    public C569170MDw i;
    public C1BHH j;
    public final List<Function0<Unit>> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8789m;
    public boolean n;
    public C2206751BIg o;

    public C2OtherEntranceViewModel() {
        Boolean bool = Boolean.FALSE;
        this.b = new MutableLiveData<>(bool);
        this.c = new MutableLiveData<>(bool);
        this.d = DuxUnitExtensionKt.LJ(4);
        this.e = DuxUnitExtensionKt.LJ(12);
        this.f = new MutableLiveData<>(bool);
        this.g = new NextLiveData<>(Float.valueOf(0.0f));
        this.k = new ArrayList();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(712));
        this.f8789m = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(97));
    }

    public static XTabContainerCustomViewPager hl1(FragmentActivity fragmentActivity) {
        View viewFindViewById;
        if (fragmentActivity != null) {
            viewFindViewById = fragmentActivity.findViewById(R.id._4t4_res_0x7f0ac7d3);
        } else {
            viewFindViewById = null;
        }
        if (!(viewFindViewById instanceof XTabContainerCustomViewPager)) {
            return null;
        }
        return (XTabContainerCustomViewPager) viewFindViewById;
    }

    public static InterfaceC1665400tKZ jl1(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            C788130Up6.LIZ.getClass();
            return (InterfaceC1665400tKZ) C788130Up6.LJFF(InterfaceC1665400tKZ.class, fragmentActivity);
        }
        return null;
    }

    public final C2206531BHk il1(FragmentActivity fragmentActivity) {
        C2206531BHk c2206531BHk;
        if (this.h == null) {
            if (fragmentActivity != null) {
                c2206531BHk = (C2206531BHk) ViewModelProviders.of(fragmentActivity).get(C2206531BHk.class);
            } else {
                c2206531BHk = null;
            }
            this.h = c2206531BHk;
        }
        return this.h;
    }

    public final void ml1(boolean z) {
        if (((Boolean) C2SwitchDirectlyMonitorSettings.LIZ.getValue()).booleanValue()) {
            ((FpsMonitor) this.l.getValue()).LIZ(Boolean.valueOf(z), "is_enter_c2");
            ((FpsMonitor) this.l.getValue()).start();
        }
    }

    public final void nl1(boolean z) {
        if (((Boolean) C2SwitchDirectlyMonitorSettings.LIZ.getValue()).booleanValue()) {
            ((FpsMonitor) this.l.getValue()).LIZ(Boolean.valueOf(z), "is_enter_c2");
            ((FpsMonitor) this.l.getValue()).stop();
        }
    }

    public final int[] fl1(FragmentActivity context) {
        AbstractC2206581BHp value;
        MutableLiveData<AbstractC2206581BHp> mutableLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        float fLJ = DuxUnitExtensionKt.LJ(36);
        float fLJ2 = DuxUnitExtensionKt.LJ(48);
        float screenWidth = (ScreenUtils.getScreenWidth(context) / 2.0f) - DuxUnitExtensionKt.LJ(30);
        float screenHeight = ((ScreenUtils.getScreenHeight(context) - ScreenUtils.getDynamicNavigationBarHeight(context)) - DuxUnitExtensionKt.LJ(20)) - DuxUnitExtensionKt.LJ(48);
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        float fLJ3 = screenHeight - DuxUnitExtensionKt.LJ(C14HE.LJIIIZ(context));
        C2206531BHk c2206531BHkIl1 = il1(context);
        C2206611BHs c2206611BHs = C2206611BHs.LIZ;
        if (c2206531BHkIl1 != null && (mutableLiveData = c2206531BHkIl1.d) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (Intrinsics.areEqual(c2206611BHs, value)) {
            screenWidth = ScreenUtils.getScreenWidth(context) - DuxUnitExtensionKt.LJ(54);
        }
        return new int[]{(int) fLJ, (int) fLJ2, (int) screenWidth, (int) fLJ3};
    }

    public final int[] Zk1(FragmentActivity context) {
        AbstractC2206581BHp value;
        int[] iArrLIZJ;
        MutableLiveData<AbstractC2206581BHp> mutableLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        float fLJ = DuxUnitExtensionKt.LJ(36);
        float fLJ2 = DuxUnitExtensionKt.LJ(48);
        float screenWidth = (ScreenUtils.getScreenWidth(context) - DuxUnitExtensionKt.LJ(36)) / 2.0f;
        float screenHeight = ((ScreenUtils.getScreenHeight(context) - ScreenUtils.getDynamicNavigationBarHeight(context)) - DuxUnitExtensionKt.LJ(20)) - DuxUnitExtensionKt.LJ(48);
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        float fLJ3 = screenHeight - DuxUnitExtensionKt.LJ(C14HE.LJIIIZ(context));
        C2206531BHk c2206531BHkIl1 = il1(context);
        C2206611BHs c2206611BHs = C2206611BHs.LIZ;
        if (c2206531BHkIl1 != null && (mutableLiveData = c2206531BHkIl1.d) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (Intrinsics.areEqual(c2206611BHs, value)) {
            screenWidth = ScreenUtils.getScreenWidth(context) - DuxUnitExtensionKt.LJ(54);
        }
        if (C2HideButtonAndChangeAnimExp.LIZ() && (iArrLIZJ = C2HideButtonAndChangeAnimExp.LIZJ()) != null) {
            fLJ3 = iArrLIZJ[3] - DuxUnitExtensionKt.LJ(48);
        }
        return new int[]{(int) fLJ, (int) fLJ2, (int) screenWidth, (int) fLJ3};
    }

    public static int cl1(int i, int[] iArr) {
        if (iArr != null) {
            return iArr[3] + i;
        }
        C2MoveAnimHelper.LIZ.getClass();
        return C2MoveAnimHelper.LJIILLIIL();
    }

    public final void Yk1(View view, View view2) {
        C2MoveAnimHelper.LIZ.getClass();
        C2MoveAnimHelper.LJJI(view, view2);
        view2.setAlpha(1.0f);
        this.a.setValue(C1BIT.LIZ);
        this.a.setValue(C1BIZ.LIZ);
        this.n = false;
        nl1(false);
    }

    public static int bl1(int i, int i2, int[] iArr) {
        if (iArr != null) {
            int i3 = (i - iArr[3]) - iArr[1];
            C2ViewHelper.LIZ.getClass();
            return i3 + C2ViewHelper.LJII(null) + i2;
        }
        C2MoveAnimHelper.LIZ.getClass();
        return C2MoveAnimHelper.LJIILJJIL();
    }

    public static int[] dl1(int[] iArr, int[] iArr2, int[] iArr3) {
        if (iArr2 == null) {
            iArr2 = iArr3;
        }
        if (iArr != null && iArr2 != null && iArr.length == 4 && iArr2.length == 4) {
            int length = iArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (iArr[i] == 0) {
                    i++;
                } else {
                    for (int i2 : iArr2) {
                        if (i2 != 0) {
                            int i3 = iArr[0];
                            int i4 = iArr[1];
                            int i5 = iArr2[0];
                            int i6 = iArr2[1];
                            if (i4 != 0 && i6 != 0) {
                                float f = i3;
                                float f2 = i4;
                                float f3 = i5 / i6;
                                if (f / f2 < f3) {
                                    int i7 = (int) ((f2 - (f / f3)) / 2);
                                    return new int[]{0, i7, 0, i7};
                                }
                                int i8 = (int) ((f - (f2 * f3)) / 2);
                                return new int[]{i8, 0, i8, 0};
                            }
                            int[] iArr4 = new int[4];
                            int i9 = 0;
                            do {
                                iArr4[i9] = 0;
                                i9++;
                            } while (i9 < 4);
                            return iArr4;
                        }
                    }
                }
            }
        }
        int[] iArr5 = new int[4];
        int i10 = 0;
        do {
            iArr5[i10] = 0;
            i10++;
        } while (i10 < 4);
        return iArr5;
    }

    public final Animator al1(int i, int i2, final View view) {
        ((ColorDrawable) this.f8789m.getValue()).setAlpha(i);
        ((Drawable) this.f8789m.getValue()).setBounds(0, 0, view.getWidth(), view.getHeight());
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i, i2);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lIc
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.getOverlay().remove((Drawable) this.f8789m.getValue());
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.getOverlay().add((Drawable) this.f8789m.getValue());
            }
        });
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 39));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a1 A[PHI: r11
      0x02a1: PHI (r11v1 int) = (r11v0 int), (r11v9 int) binds: [B:95:0x029d, B:26:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ll1(androidx.fragment.app.FragmentActivity r37, float r38, com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.ScaleRule r39) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel.ll1(androidx.fragment.app.FragmentActivity, float, com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper$ScaleRule):void");
    }

    public final void kl1(FragmentActivity fragmentActivity, float f, List list, final Function0 callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (Intrinsics.areEqual(this.a.getValue(), C1BIZ.LIZ) && this.n && this.o != null) {
            this.a.setValue(C2206691BIa.LIZ);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS233S0200000_46(this, fragmentActivity, 0));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(200L);
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.add(valueAnimatorOfFloat);
            if (list == null) {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            spreadBuilder.addSpread(list.toArray(new Animator[0]));
            animatorSet.playTogether((Animator[]) spreadBuilder.toArray(new Animator[spreadBuilder.size()]));
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1BIh
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    callBack.invoke();
                    this.a.setValue(C1BIZ.LIZ);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    callBack.invoke();
                    this.a.setValue(C1BIZ.LIZ);
                }
            });
            animatorSet.start();
        }
    }

    public final void ul1(FragmentActivity fragmentActivity, String str, String str2, Function0<Unit> function0, Function0<Unit> function02) {
        Aweme currentItem;
        if (fragmentActivity == null) {
            this.a.setValue(C1BIZ.LIZ);
            if (function02 != null) {
                function02.invoke();
            }
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        InterfaceC1665400tKZ interfaceC1665400tKZJl1 = jl1(fragmentActivity);
        if (!C2RecResumePlayInversionExp.LIZ()) {
            if (interfaceC1665400tKZJl1 != null) {
                currentItem = interfaceC1665400tKZJl1.getCurrentItem();
            } else {
                currentItem = null;
            }
            if (!CommonUtilsKt.LJIILJJIL(Boolean.valueOf(C1BCM.LIZJ(currentItem)))) {
                ql1(fragmentActivity, str, str2, function0, function02);
                return;
            }
        }
        sl1(fragmentActivity, str, str2, function0, function02, true);
    }

    public final void ql1(final FragmentActivity fragmentActivity, final String str, final String str2, final Function0<Unit> function0, final Function0<Unit> function02) {
        Aweme currentItem;
        XTabContainerCustomViewPager xTabContainerCustomViewPager;
        Boolean boolValueOf;
        NextLiveData<C0MFC> nextLiveData;
        MutableLiveData<String> mutableLiveData;
        String str3;
        C1BIY value = this.a.getValue();
        C1BIZ c1biz = C1BIZ.LIZ;
        if (!Intrinsics.areEqual(value, c1biz)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isInAnimator: ");
            sb.append(!Intrinsics.areEqual(this.a.getValue(), c1biz));
            StringBuilderCache.release(sb);
            return;
        }
        this.a.setValue(C2206711BIc.LIZ);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (fragmentActivity == null) {
            this.a.setValue(c1biz);
            if (function02 != null) {
                function02.invoke();
            }
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        il1(fragmentActivity);
        C2206531BHk c2206531BHk = this.h;
        if (c2206531BHk != null && (mutableLiveData = c2206531BHk.b) != null) {
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            IMExtKt.setValueSafely(mutableLiveData, str3);
        }
        if (C2RecResumePlayInversionExp.LIZ()) {
            if (function02 != null) {
                function02.invoke();
            }
            if (function0 != null) {
                function0.invoke();
            }
            this.a.setValue(c1biz);
            return;
        }
        final InterfaceC1665400tKZ interfaceC1665400tKZJl1 = jl1(fragmentActivity);
        if (interfaceC1665400tKZJl1 != null) {
            currentItem = interfaceC1665400tKZJl1.getCurrentItem();
        } else {
            currentItem = null;
        }
        if (CommonUtilsKt.LJIILJJIL(Boolean.valueOf(C1BCM.LIZIZ(currentItem)))) {
            this.a.setValue(c1biz);
            if (function02 != null) {
                function02.invoke();
            }
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        final XTabContainerCustomViewPager xTabContainerCustomViewPagerHl1 = hl1(fragmentActivity);
        if (xTabContainerCustomViewPagerHl1 != null && interfaceC1665400tKZJl1 != null) {
            if (this.i == null) {
                this.i = (C569170MDw) ViewModelProviders.of(fragmentActivity).get(C569170MDw.class);
            }
            C569170MDw c569170MDw = this.i;
            this.i = c569170MDw;
            if (c569170MDw != null && (nextLiveData = c569170MDw.a) != null) {
                xTabContainerCustomViewPager = xTabContainerCustomViewPagerHl1;
                C979103lS.LIZIZ(nextLiveData, fragmentActivity, 800L, new Observer(jCurrentTimeMillis, this, function02, function0, fragmentActivity, interfaceC1665400tKZJl1, xTabContainerCustomViewPagerHl1, str, str2) { // from class: X.1BId
                    public final /* synthetic */ C2OtherEntranceViewModel a;
                    public final /* synthetic */ Function0<Unit> b;
                    public final /* synthetic */ Function0<Unit> c;
                    public final /* synthetic */ FragmentActivity d;
                    public final /* synthetic */ InterfaceC1665400tKZ e;
                    public final /* synthetic */ XTabContainerCustomViewPager f;
                    public final /* synthetic */ String g;
                    public final /* synthetic */ String h;

                    {
                        this.a = this;
                        this.b = function02;
                        this.c = function0;
                        this.d = fragmentActivity;
                        this.e = interfaceC1665400tKZJl1;
                        this.f = xTabContainerCustomViewPagerHl1;
                        this.g = str;
                        this.h = str2;
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C1BHH c1bhh;
                        RecyclerView recyclerView;
                        C0MFC c0mfc = (C0MFC) obj;
                        System.currentTimeMillis();
                        if (c0mfc == null) {
                            C1BIY value2 = this.a.a.getValue();
                            C1BIZ c1biz2 = C1BIZ.LIZ;
                            if (!Intrinsics.areEqual(value2, c1biz2)) {
                                this.a.a.setValue(c1biz2);
                                Function0<Unit> function03 = this.b;
                                if (function03 != null) {
                                    function03.invoke();
                                }
                                Function0<Unit> function04 = this.c;
                                if (function04 != null) {
                                    function04.invoke();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        C2OtherEntranceViewModel c2OtherEntranceViewModel = this.a;
                        FragmentActivity fragmentActivity2 = this.d;
                        c2OtherEntranceViewModel.getClass();
                        int[] iArrLIZ = null;
                        if (fragmentActivity2 != null) {
                            C788130Up6.LIZ.getClass();
                            c1bhh = (C1BHH) C788130Up6.LJFF(C1BHH.class, fragmentActivity2);
                        } else {
                            c1bhh = null;
                        }
                        c2OtherEntranceViewModel.j = c1bhh;
                        C1BHH c1bhh2 = this.a.j;
                        if (c1bhh2 != null && (recyclerView = c1bhh2.getRecyclerView()) != null) {
                            recyclerView.stopScroll();
                        }
                        this.a.c.setValue(Boolean.TRUE);
                        View viewLIZIZ = C2TabChangeHelper.LIZIZ(this.e);
                        if (((Boolean) C2TopTabHideTouchInterceptedFix.LIZ.getValue()).booleanValue()) {
                            XTabContainerCustomViewPager xTabContainerCustomViewPager2 = this.f;
                            final C2OtherEntranceViewModel c2OtherEntranceViewModel2 = this.a;
                            TimonTransmit.android_view_View_post(xTabContainerCustomViewPager2, new Runnable() { // from class: X.0jsH
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Iterator<Function0<Unit>> it = c2OtherEntranceViewModel2.k.iterator();
                                    while (it.hasNext()) {
                                        it.next().invoke();
                                    }
                                }
                            });
                        } else {
                            Iterator it = ((ArrayList) this.a.k).iterator();
                            while (it.hasNext()) {
                                ((Function0) it.next()).invoke();
                            }
                        }
                        Function0<Unit> function05 = this.b;
                        if (function05 != null) {
                            function05.invoke();
                        }
                        C2OtherEntranceViewModel c2OtherEntranceViewModel3 = this.a;
                        XTabContainerCustomViewPager xTabContainerCustomViewPager3 = this.f;
                        String str4 = this.g;
                        String str5 = this.h;
                        this.e.getCurrentItem();
                        int[] iArr = c0mfc.LIZIZ;
                        if (viewLIZIZ != null) {
                            iArrLIZ = C1314050kBs.LIZ(viewLIZIZ);
                        }
                        if (CommonUtilsKt.LJIILJJIL(Boolean.valueOf(c2OtherEntranceViewModel3.ol1("homepage_hot", xTabContainerCustomViewPager3, str4, str5, iArr, iArrLIZ, null, null, false, false)))) {
                            this.a.a.setValue(C1BIZ.LIZ);
                            Function0<Unit> function06 = this.b;
                            if (function06 != null) {
                                function06.invoke();
                            }
                            Function0<Unit> function07 = this.c;
                            if (function07 == null) {
                                return;
                            }
                            function07.invoke();
                            return;
                        }
                        this.a.b.setValue(Boolean.TRUE);
                    }
                });
            } else {
                xTabContainerCustomViewPager = xTabContainerCustomViewPagerHl1;
            }
            C2MoveAnimHelper.LIZ.getClass();
            if (C2MoveAnimHelper.LJJIII(xTabContainerCustomViewPager)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("preload_viewpager", xTabContainerCustomViewPager);
                linkedHashMap.put("preload_page", "homepage_square");
                Context context = xTabContainerCustomViewPager.getContext();
                if (context != null) {
                    linkedHashMap.put("preload_context", context);
                }
                C2206801BIl.LIZ(linkedHashMap);
                return;
            }
            C788130Up6.LIZ.getClass();
            C1BF6 c1bf6 = (C1BF6) C788130Up6.LJFF(C1BF6.class, fragmentActivity);
            Aweme currentItem2 = interfaceC1665400tKZJl1.getCurrentItem();
            if (currentItem2 != null && c1bf6 != null) {
                boolValueOf = Boolean.valueOf(c1bf6.rd0(currentItem2, false));
            } else {
                boolValueOf = null;
            }
            if (!C0G0D.LIZLLL(boolValueOf)) {
                this.c.setValue(Boolean.FALSE);
                this.a.setValue(c1biz);
                if (function02 != null) {
                    function02.invoke();
                }
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            this.c.setValue(Boolean.TRUE);
            return;
        }
        this.a.setValue(c1biz);
        if (function02 != null) {
            function02.invoke();
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void xl1(androidx.fragment.app.FragmentActivity r21, java.lang.String r22, java.lang.String r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel.xl1(androidx.fragment.app.FragmentActivity, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):void");
    }

    public final void sl1(FragmentActivity fragmentActivity, String str, String str2, Function0<Unit> function0, Function0<Unit> function02, boolean z) {
        C2206531BHk c2206531BHk;
        NextLiveData<int[]> nextLiveData;
        int[] value;
        NextLiveData<int[]> nextLiveData2;
        NextLiveData<int[]> nextLiveData3;
        MutableLiveData<String> mutableLiveData;
        String str3;
        C1BIY value2 = this.a.getValue();
        C1BIZ c1biz = C1BIZ.LIZ;
        if (!Intrinsics.areEqual(value2, c1biz)) {
            return;
        }
        this.a.setValue(C2206711BIc.LIZ);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (fragmentActivity == null) {
            this.a.setValue(c1biz);
            if (function02 != null) {
                function02.invoke();
            }
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        InterfaceC1665400tKZ interfaceC1665400tKZJl1 = jl1(fragmentActivity);
        Aweme currentItem = null;
        if (interfaceC1665400tKZJl1 != null) {
            currentItem = interfaceC1665400tKZJl1.getCurrentItem();
        }
        if (CommonUtilsKt.LJIILJJIL(Boolean.valueOf(C1BCM.LIZIZ(currentItem))) && !z) {
            this.a.setValue(c1biz);
            if (function02 != null) {
                function02.invoke();
            }
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        XTabContainerCustomViewPager xTabContainerCustomViewPagerHl1 = hl1(fragmentActivity);
        if (xTabContainerCustomViewPagerHl1 != null && interfaceC1665400tKZJl1 != null) {
            this.h = il1(fragmentActivity);
            C788130Up6.LIZ.getClass();
            this.j = (C1BHH) C788130Up6.LJFF(C1BHH.class, fragmentActivity);
            C2206531BHk c2206531BHk2 = this.h;
            if (c2206531BHk2 != null && (mutableLiveData = c2206531BHk2.b) != null) {
                if (str == null) {
                    str3 = "";
                } else {
                    str3 = str;
                }
                IMExtKt.setValueSafely(mutableLiveData, str3);
            }
            C2206531BHk c2206531BHk3 = this.h;
            if ((c2206531BHk3 == null || (nextLiveData3 = c2206531BHk3.f) == null || nextLiveData3.getValue() == null) && (c2206531BHk = this.h) != null && (nextLiveData = c2206531BHk.f) != null) {
                C979103lS.LIZIZ(nextLiveData, fragmentActivity, 800L, new AObjectS0S2500000_46(jCurrentTimeMillis, this, function02, function0, xTabContainerCustomViewPagerHl1, interfaceC1665400tKZJl1, str, str2, 0));
            }
            C2MoveAnimHelper.LIZ.getClass();
            if (C2MoveAnimHelper.LJJIII(xTabContainerCustomViewPagerHl1)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("preload_viewpager", xTabContainerCustomViewPagerHl1);
                linkedHashMap.put("preload_page", "homepage_square");
                Context context = xTabContainerCustomViewPagerHl1.getContext();
                if (context != null) {
                    linkedHashMap.put("preload_context", context);
                }
                C2206801BIl.LIZ(linkedHashMap);
                return;
            }
            C2206531BHk c2206531BHk4 = this.h;
            if (c2206531BHk4 == null || (nextLiveData2 = c2206531BHk4.f) == null || (value = nextLiveData2.getValue()) == null) {
                value = new int[4];
            }
            gl1(interfaceC1665400tKZJl1, value, function02, xTabContainerCustomViewPagerHl1, str, str2, function0);
            return;
        }
        this.a.setValue(c1biz);
        if (function02 != null) {
            function02.invoke();
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void gl1(InterfaceC1665400tKZ interfaceC1665400tKZ, int[] iArr, Function0<Unit> function0, XTabContainerCustomViewPager xTabContainerCustomViewPager, String str, String str2, Function0<Unit> function02) {
        int[] iArrLIZ;
        C2206531BHk c2206531BHk;
        RecyclerView recyclerView;
        C1BHH c1bhh = this.j;
        if (c1bhh != null && (recyclerView = c1bhh.getRecyclerView()) != null) {
            recyclerView.stopScroll();
        }
        View viewLIZIZ = C2TabChangeHelper.LIZIZ(interfaceC1665400tKZ);
        Iterator it = ((ArrayList) this.k).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        if (function0 != null) {
            function0.invoke();
        }
        interfaceC1665400tKZ.getCurrentItem();
        if (viewLIZIZ != null) {
            iArrLIZ = C1314050kBs.LIZ(viewLIZIZ);
        } else {
            iArrLIZ = null;
        }
        if (CommonUtilsKt.LJIILJJIL(Boolean.valueOf(ol1("homepage_hot", xTabContainerCustomViewPager, str, str2, null, iArrLIZ, iArr, null, false, false)))) {
            this.a.setValue(C1BIZ.LIZ);
            if (function0 != null) {
                function0.invoke();
            }
            if (function02 != null) {
                function02.invoke();
                return;
            }
            return;
        }
        this.b.setValue(Boolean.TRUE);
        if (!C2RecBackBtnAnimExp.LIZIZ() || (c2206531BHk = this.h) == null) {
            return;
        }
        c2206531BHk.a = true;
        MutableLiveData<AbstractC2206631BHu> mutableLiveData = c2206531BHk.c;
        if (mutableLiveData == null) {
            return;
        }
        IMExtKt.setValueSafely(mutableLiveData, C2206621BHt.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0023 A[EDGE_INSN: B:47:0x0023->B:17:0x0023 BREAK  A[LOOP:1: B:12:0x0018->B:15:0x001e]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0118 A[PHI: r1
      0x0118: PHI (r1v10 java.lang.Integer) = (r1v9 java.lang.Integer), (r1v21 java.lang.Integer) binds: [B:24:0x0090, B:26:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011d A[PHI: r1
      0x011d: PHI (r1v8 java.lang.Integer) = (r1v7 java.lang.Integer), (r1v22 java.lang.Integer) binds: [B:19:0x006d, B:21:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.c2feed.helper.Quadruple el1(int[] r9, int[] r10, android.view.View r11, X.InterfaceC2207861BMn r12, int r13, int r14, int r15, int r16) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel.el1(int[], int[], android.view.View, X.1BMn, int, int, int, int):com.ss.android.ugc.aweme.c2feed.helper.Quadruple");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void wl1(com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel r18, androidx.fragment.app.FragmentActivity r19, java.lang.String r20, java.lang.String r21, X.C2206751BIg r22, boolean r23, boolean r24, kotlin.jvm.functions.Function0 r25, int r26) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel.wl1(com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel, androidx.fragment.app.FragmentActivity, java.lang.String, java.lang.String, X.1BIg, boolean, boolean, kotlin.jvm.functions.Function0, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ol1(String str, final XTabContainerCustomViewPager xTabContainerCustomViewPager, final String str2, final String str3, int[] iArr, int[] iArr2, int[] iArr3, C2206751BIg c2206751BIg, boolean z, boolean z2) {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZIZ3;
        int[] iArr4;
        FragmentActivity fragmentActivity;
        ImageView imageViewLJIIJ;
        float f;
        PathInterpolator pathInterpolator;
        long jFloatValue;
        float f2;
        int i;
        T tValueOf;
        VideoItemParams videoItemParams;
        BaseFeedPlayerView baseFeedPlayerView;
        FragmentActivity fragmentActivity2;
        float f3;
        float f4;
        PathInterpolator pathInterpolator2;
        long jFloatValue2;
        ValueAnimator valueAnimatorLIZ;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        int i2;
        float f5;
        int i3;
        int i4;
        if (xTabContainerCustomViewPager == null || xTabContainerCustomViewPager.getChildCount() != 2) {
            return false;
        }
        C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
        c2MoveAnimHelper.getClass();
        final View viewLJIILL = C2MoveAnimHelper.LJIILL(xTabContainerCustomViewPager);
        final View viewLJIIJJI = C2MoveAnimHelper.LJIIJJI(xTabContainerCustomViewPager);
        if (viewLJIILL == null || viewLJIIJJI == null) {
            return false;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        Integer numValueOf4 = null;
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab2 = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab2 = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_hot_container") || !Intrinsics.areEqual(strCurrentShowTab2, "homepage_home")) {
            return false;
        }
        int screenHeight = UIUtils.getScreenHeight(xTabContainerCustomViewPager.getContext());
        if (Intrinsics.areEqual(str, "homepage_square")) {
            if (iArr2 != null && (i4 = iArr2[2]) < 0) {
                iArr2[2] = i4 + xTabContainerCustomViewPager.getWidth();
            }
            if (iArr != null && iArr[2] > xTabContainerCustomViewPager.getWidth()) {
                iArr[2] = iArr[2] - xTabContainerCustomViewPager.getWidth();
            }
            if (iArr3 != null && iArr3[2] > xTabContainerCustomViewPager.getWidth()) {
                iArr3[2] = iArr3[2] - xTabContainerCustomViewPager.getWidth();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("surfacePos: ");
        if (iArr2 != null) {
            strLIZIZ = C569160MDv.LIZIZ(iArr2);
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        sb.append(", coverPos: ");
        if (iArr != null) {
            strLIZIZ2 = C569160MDv.LIZIZ(iArr);
        } else {
            strLIZIZ2 = null;
        }
        sb.append(strLIZIZ2);
        sb.append(", coverButtonPos: ");
        if (iArr3 != null) {
            strLIZIZ3 = C569160MDv.LIZIZ(iArr3);
        } else {
            strLIZIZ3 = null;
        }
        sb.append(strLIZIZ3);
        StringBuilderCache.release(sb);
        if (z) {
            C2ViewHelper.LIZ.getClass();
            iArr4 = new int[]{0, C2ViewHelper.LJII(null), 0, C2ViewHelper.LJ()};
        } else {
            int[] iArrDl1 = dl1(iArr2, iArr, iArr3);
            iArr4 = new int[]{iArrDl1[0], cl1(iArrDl1[1], iArr2), iArrDl1[2], bl1(screenHeight, iArrDl1[3], iArr2)};
        }
        float f6 = 1.0f;
        if (!Intrinsics.areEqual(str, "homepage_hot")) {
            if (Intrinsics.areEqual(str, "homepage_square")) {
                if (((Boolean) C2BackWithAlphaAnimExp.LIZ.getValue()).booleanValue() && z2) {
                    this.a.setValue(new C1BIY() { // from class: X.1BIb
                    });
                    viewLJIIJJI.setElevation(1.0f);
                    xTabContainerCustomViewPager.LJIJ(0);
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 != null) {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("smoothScroll", false);
                        bundle.putString("enterType", str2);
                        bundle.putString("parentTabId", "homepage_hot_container");
                        bundle.putString("enter_from", str3);
                        topTabAbility2.switchToTab("homepage_hot", bundle);
                    }
                    viewLJIILL.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                    this.a.setValue(C1BIU.LIZ);
                    viewLJIIJJI.setTranslationX(xTabContainerCustomViewPager.getWidth() * (-1.0f));
                    long jFloatValue3 = (long) (((Number) C2BackAlphaAnimDurationExp.LIZ.getValue()).floatValue() * 1000);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.65f, 0.0f, 0.35f, 1.0f));
                    valueAnimatorOfFloat.setDuration(jFloatValue3);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(viewLJIIJJI, 101));
                    if (TiktokSkinHelper.isNightMode()) {
                        i3 = 2;
                        f6 = 0.0f;
                    } else {
                        i3 = 2;
                    }
                    float[] fArr = new float[i3];
                    fArr[0] = f6;
                    fArr[1] = 0.0f;
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fArr);
                    valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0WRQ
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                            if (bottomTabAbility2 != null) {
                                Object animatedValue = it.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                bottomTabAbility2.UP0(((Float) animatedValue).floatValue(), false, true);
                            }
                        }
                    });
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(jFloatValue3);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter(viewLJIILL, viewLJIIJJI, xTabContainerCustomViewPager) { // from class: X.1BIk
                        public DelegateAnimatorListener _d_p;
                        public final /* synthetic */ View b;
                        public final /* synthetic */ View c;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            this.a.Yk1(this.b, this.c);
                        }
                    });
                    animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                    animatorSet.start();
                    return true;
                }
                ml1(false);
                this.a.setValue(new C1BIY() { // from class: X.1BIb
                });
                int i5 = iArr4[0];
                int i6 = iArr4[1];
                int i7 = iArr4[2];
                int i8 = iArr4[3];
                Quadruple quadrupleEl1 = el1(iArr3, null, viewLJIILL, xTabContainerCustomViewPager, i5, i6, i7, i8);
                float fFloatValue = ((Number) quadrupleEl1.getFirst()).floatValue();
                float fFloatValue2 = ((Number) quadrupleEl1.getSecond()).floatValue();
                float fFloatValue3 = ((Number) quadrupleEl1.getThird()).floatValue();
                float fFloatValue4 = ((Number) quadrupleEl1.getFourth()).floatValue();
                viewLJIILL.setElevation(1.0f);
                viewLJIILL.setScaleX(fFloatValue3);
                viewLJIILL.setScaleY(fFloatValue4);
                float width = fFloatValue - ((viewLJIILL.getWidth() - (fFloatValue3 * viewLJIILL.getWidth())) / 2.0f);
                if (c2206751BIg != null) {
                    f3 = c2206751BIg.LJIIJ;
                } else {
                    f3 = 0.0f;
                }
                viewLJIILL.setTranslationX(width + f3);
                float height = fFloatValue2 - ((viewLJIILL.getHeight() - (fFloatValue4 * viewLJIILL.getHeight())) / 2.0f);
                if (c2206751BIg != null) {
                    f4 = c2206751BIg.LJIIJJI;
                } else {
                    f4 = 0.0f;
                }
                viewLJIILL.setTranslationY(height + f4);
                xTabContainerCustomViewPager.LJIJ(0);
                ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
                if (topTabAbility3 != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean("smoothScroll", false);
                    bundle2.putString("enterType", str2);
                    bundle2.putString("parentTabId", "homepage_hot_container");
                    bundle2.putString("enter_from", str3);
                    bundle2.putString("route_cid", "C2OtherEntranceViewModel_doubleToSingle");
                    topTabAbility3.switchToTab("homepage_hot", bundle2);
                }
                viewLJIILL.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                this.a.setValue(C1BIU.LIZ);
                viewLJIIJJI.setTranslationX(xTabContainerCustomViewPager.getWidth() * (-1.0f));
                if (C2HideButtonAndChangeAnimExp.LIZ()) {
                    pathInterpolator2 = new PathInterpolator(0.33f, 1.0f, 0.68f, 1.0f);
                } else {
                    pathInterpolator2 = null;
                }
                if (C2HideButtonAndChangeAnimExp.LIZ()) {
                    jFloatValue2 = (long) (((Number) C2AnimDurationExitExp.LIZ.getValue()).floatValue() * 1000);
                } else {
                    jFloatValue2 = 200;
                }
                c2MoveAnimHelper.getClass();
                ObjectAnimator[] objectAnimatorArrLJII = C2MoveAnimHelper.LJII(viewLJIILL, 0.0f, 0.0f, 1.0f, 1.0f, jFloatValue2, jFloatValue2, pathInterpolator2, false, null);
                if (c2206751BIg != null) {
                    int[] iArrLIZ = c2206751BIg.LIZ();
                    int i9 = iArrLIZ[0];
                    int i10 = iArrLIZ[1];
                    int i11 = iArrLIZ[2];
                    int i12 = iArrLIZ[3];
                    float f7 = (c2206751BIg.LJFF - c2206751BIg.LIZLLL) / c2206751BIg.LJII;
                    float f8 = c2206751BIg.LJIILL;
                    float f9 = c2206751BIg.LJIILJJIL;
                    valueAnimatorLIZ = C2MoveAnimHelper.LIZ(viewLJIILL, i10, i12, i9, i11, ((f8 - f9) * f7) + f9, 0, 0, 0, 0, 0.0f, jFloatValue2);
                } else {
                    valueAnimatorLIZ = C2MoveAnimHelper.LIZ(viewLJIILL, i6, i8, i5, i7, this.d, 0, 0, 0, 0, 0.0f, jFloatValue2);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("coverButtonPos");
                if (iArr3 != null) {
                    numValueOf = Integer.valueOf(iArr3[0]);
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                sb2.append(", ");
                if (iArr3 != null) {
                    numValueOf2 = Integer.valueOf(iArr3[1]);
                } else {
                    numValueOf2 = null;
                }
                sb2.append(numValueOf2);
                sb2.append(", ");
                if (iArr3 != null) {
                    numValueOf3 = Integer.valueOf(iArr3[2]);
                } else {
                    numValueOf3 = null;
                }
                sb2.append(numValueOf3);
                sb2.append(", ");
                if (iArr3 != null) {
                    numValueOf4 = Integer.valueOf(iArr3[3]);
                }
                sb2.append(numValueOf4);
                sb2.append(", ");
                StringBuilderCache.release(sb2);
                Animator animatorAl1 = al1(0, 255, viewLJIIJJI);
                if (TiktokSkinHelper.isNightMode()) {
                    i2 = 2;
                    f5 = 0.0f;
                } else {
                    i2 = 2;
                    f5 = 1.0f;
                }
                float[] fArr2 = new float[i2];
                fArr2[0] = f5;
                fArr2[1] = 0.0f;
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(fArr2);
                valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0WRP
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                        if (bottomTabAbility2 != null) {
                            Object animatedValue = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                            bottomTabAbility2.UP0(((Float) animatedValue).floatValue(), false, true);
                        }
                    }
                });
                final AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.setDuration(jFloatValue2);
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter(viewLJIILL, viewLJIIJJI, xTabContainerCustomViewPager) { // from class: X.1BIj
                    public DelegateAnimatorListener _d_p;
                    public final /* synthetic */ View b;
                    public final /* synthetic */ View c;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        this.a.Yk1(this.b, this.c);
                    }
                });
                SpreadBuilder spreadBuilder = new SpreadBuilder(4);
                spreadBuilder.addSpread(objectAnimatorArrLJII);
                spreadBuilder.add(valueAnimatorLIZ);
                spreadBuilder.add(animatorAl1);
                spreadBuilder.add(valueAnimatorOfFloat3);
                animatorSet2.playTogether((Animator[]) spreadBuilder.toArray(new Animator[spreadBuilder.size()]));
                if (((Boolean) C2DoubleToSingleDelayExp.LIZ.getValue()).booleanValue()) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        animatorSet2.setCurrentPlayTime(0L);
                    }
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0lAy
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            animatorSet2.start();
                        }
                    });
                    return true;
                }
                animatorSet2.start();
                return true;
            }
            return true;
        }
        C1BJI.LIZ.LJ = Long.valueOf(System.currentTimeMillis());
        ml1(true);
        this.a.setValue(C1BIW.LIZ);
        if (!Intrinsics.areEqual(str2, "pinch_zoom_out")) {
            Lazy lazy = C2EnterAnimHelper.LIZ;
            Context context = xTabContainerCustomViewPager.getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity2 = (FragmentActivity) context;
            } else {
                fragmentActivity2 = null;
            }
            ICleanModeService iCleanModeService = (ICleanModeService) C2EnterAnimHelper.LIZ.getValue();
            if (iCleanModeService != null) {
                iCleanModeService.toggleCleanMode(fragmentActivity2, "homepage_hot", (CleanModeCommand) C2EnterAnimHelper.LIZIZ.getValue());
            }
        }
        Context context2 = xTabContainerCustomViewPager.getContext();
        if (context2 instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context2;
        } else {
            fragmentActivity = null;
        }
        InterfaceC1665400tKZ interfaceC1665400tKZJl1 = jl1(fragmentActivity);
        if (Intrinsics.areEqual(str2, "pinch_zoom_out") && interfaceC1665400tKZJl1 != null && (videoItemParams = interfaceC1665400tKZJl1.getVideoItemParams()) != null && (baseFeedPlayerView = videoItemParams.mBaseFeedPlayerView) != null && (imageViewLJIIJ = baseFeedPlayerView.LJIIJ()) != null) {
            imageViewLJIIJ.setVisibility(4);
        } else {
            imageViewLJIIJ = null;
        }
        if (Intrinsics.areEqual(str2, "pinch_zoom_out")) {
            viewLJIILL.setBackgroundResource(R.drawable.__res_0x7f08130b);
        } else {
            viewLJIILL.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (((Boolean) C2SingleToDoubleTopViewFixSettings.LIZ.getValue()).booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIILL, R.id._00y_res_0x7f0aafb6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                tValueOf = Float.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getAlpha());
            } else {
                tValueOf = 0;
            }
            objectRef.element = tValueOf;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
            }
        }
        int i13 = iArr4[0];
        int i14 = iArr4[1];
        int i15 = iArr4[2];
        int i16 = iArr4[3];
        xTabContainerCustomViewPager.LJIJ(1);
        viewLJIILL.setTranslationX(xTabContainerCustomViewPager.getWidth() * 1.0f);
        if (iArr != null && iArr[2] < xTabContainerCustomViewPager.getWidth()) {
            iArr[2] = iArr[2] + xTabContainerCustomViewPager.getWidth();
        }
        if (iArr3 != null && iArr3[2] < xTabContainerCustomViewPager.getWidth()) {
            iArr3[2] = iArr3[2] + xTabContainerCustomViewPager.getWidth();
        }
        Quadruple quadrupleEl12 = el1(iArr3, iArr, viewLJIILL, xTabContainerCustomViewPager, i13, i14, i15, i16);
        float fFloatValue5 = ((Number) quadrupleEl12.getFirst()).floatValue();
        float fFloatValue6 = ((Number) quadrupleEl12.getSecond()).floatValue();
        float fFloatValue7 = ((Number) quadrupleEl12.getThird()).floatValue();
        float fFloatValue8 = ((Number) quadrupleEl12.getFourth()).floatValue();
        if (C2HideButtonAndChangeAnimExp.LIZ()) {
            f = 1.0f;
            pathInterpolator = new PathInterpolator(0.33f, 1.0f, 0.68f, 1.0f);
        } else {
            f = 1.0f;
            pathInterpolator = null;
        }
        if (C2HideButtonAndChangeAnimExp.LIZ()) {
            jFloatValue = (long) (((Number) C2AnimDurationEnterExp.LIZ.getValue()).floatValue() * 1000);
        } else {
            jFloatValue = 200;
        }
        c2MoveAnimHelper.getClass();
        ObjectAnimator[] objectAnimatorArrLJII2 = C2MoveAnimHelper.LJII(viewLJIILL, fFloatValue5, fFloatValue6, fFloatValue7, fFloatValue8, jFloatValue, jFloatValue, pathInterpolator, false, null);
        ValueAnimator valueAnimator = (ValueAnimator) ArraysKt___ArraysKt.getOrNull(objectAnimatorArrLJII2, 0);
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(new AUListenerS213S0100000_29(this, 38));
        }
        if (z) {
            f2 = this.e;
        } else {
            f2 = this.d;
        }
        ValueAnimator valueAnimatorLIZ2 = C2MoveAnimHelper.LIZ(viewLJIILL, 0, 0, 0, 0, 0.0f, i14, i16, i13, i15, f2, jFloatValue);
        Animator animatorAl12 = al1(255, 0, viewLJIIJJI);
        if (TiktokSkinHelper.isNightMode()) {
            i = 2;
            f = 0.0f;
        } else {
            i = 2;
        }
        float[] fArr3 = new float[i];
        fArr3[0] = 0.0f;
        fArr3[1] = f;
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(fArr3);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0WRO
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null) {
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    bottomTabAbility2.UP0(((Float) animatedValue).floatValue(), false, true);
                }
            }
        });
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.setDuration(jFloatValue);
        final ImageView imageView = imageViewLJIIJ;
        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.1BIX
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                FragmentActivity fragmentActivity3;
                C2206531BHk c2206531BHk;
                MutableLiveData<AbstractC2206631BHu> mutableLiveData;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                C2OtherEntranceViewModel c2OtherEntranceViewModel = this.a;
                View view = viewLJIILL;
                View view2 = viewLJIIJJI;
                XTabContainerCustomViewPager xTabContainerCustomViewPager2 = xTabContainerCustomViewPager;
                String str4 = str2;
                String str5 = str3;
                ImageView imageView2 = imageView;
                Float f10 = objectRef.element;
                c2OtherEntranceViewModel.getClass();
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                if (((Boolean) C2SingleToDoubleTopViewFixSettings.LIZ.getValue()).booleanValue() && f10 != null) {
                    f10.floatValue();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._00y_res_0x7f0aafb6);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(f10.floatValue());
                    }
                }
                C2MoveAnimHelper.LIZ.getClass();
                C2MoveAnimHelper.LJJI(view, view2);
                ITopTabAbility topTabAbility4 = EzHomePage.getTopTabAbility();
                if (topTabAbility4 != null) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putBoolean("smoothScroll", false);
                    bundle3.putString("enterType", str4);
                    bundle3.putString("parentTabId", "homepage_hot_container");
                    bundle3.putString("enter_from", str5);
                    bundle3.putString("route_cid", "C2OtherEntranceViewModel_doOnSingleToDoubleAnimEnd");
                    topTabAbility4.switchToTab("homepage_square", bundle3);
                }
                Lazy lazy2 = C2EnterAnimHelper.LIZ;
                Context context3 = xTabContainerCustomViewPager2.getContext();
                if (context3 instanceof FragmentActivity) {
                    fragmentActivity3 = (FragmentActivity) context3;
                } else {
                    fragmentActivity3 = null;
                }
                C2EnterAnimHelper.LIZ(fragmentActivity3);
                c2OtherEntranceViewModel.a.setValue(C1BIV.LIZ);
                c2OtherEntranceViewModel.a.setValue(C1BIZ.LIZ);
                if (C2RecBackBtnAnimExp.LIZIZ() && (c2206531BHk = c2OtherEntranceViewModel.h) != null && (mutableLiveData = c2206531BHk.c) != null) {
                    IMExtKt.setValueSafely(mutableLiveData, new AbstractC2206631BHu() { // from class: X.1BHv
                    });
                }
                C1BJI.LIZ.LJFF = Long.valueOf(System.currentTimeMillis());
                c2OtherEntranceViewModel.nl1(true);
            }
        });
        SpreadBuilder spreadBuilder2 = new SpreadBuilder(4);
        spreadBuilder2.addSpread(objectAnimatorArrLJII2);
        spreadBuilder2.add(valueAnimatorLIZ2);
        spreadBuilder2.add(animatorAl12);
        spreadBuilder2.add(valueAnimatorOfFloat4);
        animatorSet3.playTogether((Animator[]) spreadBuilder2.toArray(new Animator[spreadBuilder2.size()]));
        animatorSet3.start();
        return true;
    }
}
