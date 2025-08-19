package com.bytedance.android.shopping.anchorv4.voavhs.head.smallmode;

import X.AbstractC321330Cbw;
import X.AbstractC321670CcU;
import X.C1057903yA;
import X.C320340CaL;
import X.C320660Car;
import X.C321090CbY;
import X.C321160Cbf;
import X.C321700CcX;
import X.C321760Ccd;
import X.C321950Ccw;
import X.C322050Cd6;
import X.C329450Cp2;
import X.C357840Dtj;
import X.InterfaceC320350CaM;
import X.InterfaceC321340Cbx;
import X.InterfaceC322090CdA;
import X.RunnableC322240CdP;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.OverScroller;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.shopping.anchorv3.detail.widget.ECHorizontalScrollView;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewHolderBuilder;
import com.bytedance.android.shopping.anchorv4.voavhs.head.holder.VideoHolderBuilder;
import com.bytedance.android.shopping.anchorv4.voavhs.head.smallmode.AnchorV4SmallTransition;
import com.bytedance.android.shopping.anchorv4.voavhs.head.smallmode.TransSmallComponent;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class TransSmallComponent implements InterfaceC322090CdA {
    public static final Companion LJIIZILJ = new Companion();
    public final Context LIZ;
    public final C321700CcX LIZIZ;
    public final InterfaceC321340Cbx LIZJ;
    public boolean LIZLLL;
    public final ECHorizontalScrollView LJ;
    public C1057903yA LJFF;
    public final AnchorV4SmallTransition LJI;
    public HeadViewHolderBuilder LJII;
    public List<C321160Cbf> LJIIIIZZ;
    public C322050Cd6 LJIIIZ;
    public final ArrayList<AbstractC321330Cbw> LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public int LJIILLIIL;

    @Override // X.InterfaceC322090CdA
    public final ECHorizontalScrollView LJJLIIIJJIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC322090CdA
    public final boolean LJJLIIJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC322090CdA
    public final C1057903yA LJJLJLI() {
        return this.LJFF;
    }

    @Override // X.InterfaceC322090CdA
    public final int LJJLIIIJL() {
        return LIZ();
    }

    @Override // X.InterfaceC322090CdA
    public final int LJJLIL() {
        return this.LIZIZ.getCurrentItem();
    }

    @Override // X.InterfaceC322090CdA
    public final void LJJLL() {
        this.LIZIZ.requestLayout();
    }

    public final int LIZ() {
        return ((Number) this.LJIILIIL.getValue()).intValue();
    }

    public final int LIZIZ() {
        return ((Number) this.LJIIJJI.getValue()).intValue();
    }

    @Override // X.InterfaceC322090CdA
    public final List<View> LJJLIIIJLLLLLLLZ() {
        List<View> listEmptyList;
        ArrayList arrayList = new ArrayList();
        C1057903yA c1057903yA = this.LJFF;
        if (c1057903yA == null || (listEmptyList = ViewKt.getChildren(c1057903yA)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList.addAll(listEmptyList);
        return arrayList;
    }

    @Override // X.InterfaceC322090CdA
    public final void LJJLJ() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        OverScroller overScroller;
        ECHorizontalScrollView eCHorizontalScrollView = this.LJ;
        if (eCHorizontalScrollView.d == null) {
            Field declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(eCHorizontalScrollView);
            if (obj instanceof OverScroller) {
                overScroller = (OverScroller) obj;
            } else {
                overScroller = null;
            }
            eCHorizontalScrollView.d = overScroller;
        }
        OverScroller overScroller2 = eCHorizontalScrollView.d;
        if (overScroller2 != null) {
            overScroller2.forceFinished(true);
        }
    }

    @Override // X.InterfaceC322090CdA
    public final void LJJLIIIJLJLI(RunnableC322240CdP runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        TimonTransmit.android_view_View_post(this.LIZIZ, runnable);
    }

    /* loaded from: classes12.dex */
    public static final class Companion {
        public static int LIZ(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return (((Number) LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(ctx, 25)).getValue()).intValue() * 2) + ((int) UIUtils.dip2Px(ctx, 6.0f));
        }
    }

    public final void LIZLLL(View view) {
        Object next;
        List<View> children;
        List<View> listSubList;
        Iterator<T> it = ViewKt.getChildren(view).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!(next instanceof C321760Ccd));
        View view2 = (View) next;
        if (view2 != null && (children = ViewKt.getChildren(view2)) != null && children.size() > 3 && (listSubList = children.subList(0, 4)) != null) {
            for (View view3 : listSubList) {
                int iLIZ = (LIZ() - C357840Dtj.LIZIZ(8)) / 2;
                view3.getLayoutParams().width = iLIZ;
                view3.getLayoutParams().height = iLIZ;
            }
        }
    }

    public final void LIZJ(Integer num, List list) {
        AbstractC321670CcU abstractC321670CcU;
        View viewLIZJ;
        if (num != null) {
            num.intValue();
            ViewGroup viewGroup = (ViewGroup) CollectionsKt___CollectionsKt.getOrNull(list, num.intValue());
            if (viewGroup != null && (abstractC321670CcU = (AbstractC321670CcU) CollectionsKt___CollectionsKt.getOrNull(this.LJIIJ, num.intValue())) != null && (viewLIZJ = abstractC321670CcU.LIZJ()) != null) {
                LIZLLL(viewLIZJ);
                viewGroup.addView(viewLIZJ, new FrameLayout.LayoutParams(-1, -1));
                if (num.intValue() >= 0 && num.intValue() < list.size()) {
                    list.set(num.intValue(), null);
                }
            }
        }
    }

    public final void LJ(List<C321160Cbf> headNodeGroupList, C329450Cp2 c329450Cp2) {
        InterfaceC320350CaM interfaceC320350CaMInvoke;
        InterfaceC320350CaM interfaceC320350CaMInvoke2;
        List<AbstractC321330Cbw> listEmptyList;
        Intrinsics.checkNotNullParameter(headNodeGroupList, "headNodeGroupList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(headNodeGroupList, 10));
        for (C321160Cbf c321160Cbf : headNodeGroupList) {
            String str = c321160Cbf.LIZ;
            String str2 = c321160Cbf.LIZIZ;
            List<C320660Car> list = c321160Cbf.LIZJ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(C320660Car.LIZ((C320660Car) it.next(), null, null, 0, null, null, null, null, false, null, null, -2097153, 7));
            }
            arrayList.add(new C321160Cbf(str, str2, c321160Cbf.LJ, arrayList2, c321160Cbf.LIZLLL));
        }
        this.LJIIIIZZ = arrayList;
        HeadViewHolderBuilder headViewHolderBuilder = new HeadViewHolderBuilder(this.LIZ, null, arrayList, c329450Cp2, this.LIZJ, true);
        this.LJII = headViewHolderBuilder;
        if (headViewHolderBuilder.LIZJ() > 0) {
            this.LJIIIZ = new C322050Cd6(headViewHolderBuilder);
            ALambdaS944S0100000_7 aLambdaS944S0100000_7 = new ALambdaS944S0100000_7(this, 95);
            VideoHolderBuilder videoHolderBuilder = headViewHolderBuilder.LIZLLL;
            videoHolderBuilder.getClass();
            videoHolderBuilder.l = aLambdaS944S0100000_7;
            C321700CcX c321700CcX = this.LIZIZ;
            ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(this, 237);
            c321700CcX.getClass();
            HeadViewHolderBuilder headViewHolderBuilder2 = c321700CcX.j;
            if (headViewHolderBuilder2 != null) {
                aLambdaS891S0100000_7.invoke(headViewHolderBuilder2);
            } else {
                c321700CcX.r = aLambdaS891S0100000_7;
            }
        }
        C1057903yA c1057903yA = this.LJFF;
        if (c1057903yA != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1057903yA);
        }
        if (this.LJFF == null) {
            final ArrayList arrayList3 = new ArrayList();
            final ArrayList arrayList4 = new ArrayList();
            C1057903yA c1057903yA2 = new C1057903yA(this.LIZ);
            ArrayList<AbstractC321330Cbw> arrayList5 = this.LJIIJ;
            HeadViewHolderBuilder headViewHolderBuilder3 = this.LJII;
            if (headViewHolderBuilder3 != null) {
                listEmptyList = headViewHolderBuilder3.LIZIZ();
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList5.addAll(listEmptyList);
            Iterator<AbstractC321330Cbw> it2 = this.LJIIJ.iterator();
            int i = 0;
            while (it2.hasNext()) {
                AbstractC321330Cbw next = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                AbstractC321330Cbw abstractC321330Cbw = next;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(LIZ(), LIZ());
                layoutParams.topMargin = ((Number) this.LJIILJJIL.getValue()).intValue();
                layoutParams.bottomMargin = ((Number) this.LJIILJJIL.getValue()).intValue();
                layoutParams.leftMargin = ((Number) this.LJIILJJIL.getValue()).intValue() + ((LIZ() + ((Number) this.LJIILL.getValue()).intValue()) * i);
                if (this.LJIIJ.size() == 1) {
                    layoutParams.leftMargin = (UIUtils.getScreenWidth(c1057903yA2.getContext()) - LIZ()) / 2;
                } else {
                    layoutParams.rightMargin = C357840Dtj.LIZIZ(Float.valueOf(16.0f));
                }
                arrayList3.add(Integer.valueOf(layoutParams.leftMargin));
                C321090CbY.LIZ.getClass();
                if (BusinessSample.getIESEC_HEAD_COMPONENT_OPT()) {
                    RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(this.LIZ);
                    if (i < 2) {
                        View viewLIZJ = abstractC321330Cbw.LIZJ();
                        LIZLLL(viewLIZJ);
                        roundedFrameLayout.addView(viewLIZJ);
                    }
                    roundedFrameLayout.setRadius(C357840Dtj.LIZIZ(8));
                    c1057903yA2.addView(roundedFrameLayout, layoutParams);
                    if (i < 2) {
                        roundedFrameLayout = null;
                    }
                    arrayList4.add(roundedFrameLayout);
                } else {
                    View viewLIZJ2 = abstractC321330Cbw.LIZJ();
                    LIZLLL(viewLIZJ2);
                    c1057903yA2.addView(viewLIZJ2, layoutParams);
                }
                i = i2;
            }
            this.LJFF = c1057903yA2;
            this.LJ.addView(c1057903yA2, new ViewGroup.LayoutParams(-1, -2));
            arrayList3.add(Integer.valueOf(UserPublishActiveness.INVALID_VALUE));
            C321090CbY.LIZ.getClass();
            if (BusinessSample.getIESEC_HEAD_COMPONENT_OPT()) {
                this.LIZIZ.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0CdF
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i3) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i3, float f, int i4) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i3) {
                        TransSmallComponent transSmallComponent = this.a;
                        if (!transSmallComponent.LIZLLL) {
                            return;
                        }
                        List<FrameLayout> list2 = arrayList4;
                        transSmallComponent.LIZJ(Integer.valueOf(i3), list2);
                        transSmallComponent.LIZJ(Integer.valueOf(i3 - 1), list2);
                        transSmallComponent.LIZJ(Integer.valueOf(i3 + 1), list2);
                    }
                });
            }
            this.LJ.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: X.0Ccz
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view, int i3, int i4, int i5, int i6) {
                    Function0<InterfaceC320350CaM> function0;
                    InterfaceC320350CaM interfaceC320350CaMInvoke3;
                    C322050Cd6 c322050Cd6;
                    HeadViewHolderBuilder headViewHolderBuilder4;
                    C321090CbY.LIZ.getClass();
                    int i7 = -1;
                    if (BusinessSample.getIESEC_HEAD_COMPONENT_OPT()) {
                        TransSmallComponent transSmallComponent = this.LIZ;
                        List<FrameLayout> list2 = arrayList4;
                        List<Integer> list3 = arrayList3;
                        float f = transSmallComponent.LJI.LJIIJ;
                        if (f == 0.0f || f == -1.0f) {
                            Iterator<Integer> it3 = list3.iterator();
                            int i8 = 0;
                            while (true) {
                                if (it3.hasNext()) {
                                    if (i3 - transSmallComponent.LIZIZ() <= it3.next().intValue()) {
                                        break;
                                    } else {
                                        i8++;
                                    }
                                } else {
                                    i8 = -1;
                                    break;
                                }
                            }
                            Iterator<Integer> it4 = list3.iterator();
                            int i9 = 0;
                            while (true) {
                                if (it4.hasNext()) {
                                    if (transSmallComponent.LIZIZ() + i3 <= it4.next().intValue()) {
                                        break;
                                    } else {
                                        i9++;
                                    }
                                } else {
                                    i9 = -1;
                                    break;
                                }
                            }
                            transSmallComponent.LIZJ(Integer.valueOf(i8), list2);
                            transSmallComponent.LIZJ(Integer.valueOf(i9), list2);
                        }
                    }
                    List<Integer> list4 = arrayList3;
                    TransSmallComponent transSmallComponent2 = this.LIZ;
                    Iterator<Integer> it5 = list4.iterator();
                    int i10 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        if ((transSmallComponent2.LIZIZ() / 2) + i3 <= it5.next().intValue()) {
                            i7 = i10;
                            break;
                        }
                        i10++;
                    }
                    Integer numValueOf = Integer.valueOf(i7);
                    TransSmallComponent transSmallComponent3 = this.LIZ;
                    numValueOf.intValue();
                    float f2 = transSmallComponent3.LJI.LJIIJ;
                    if ((f2 == 0.0f || f2 == -1.0f) && 1 != 0) {
                        TransSmallComponent transSmallComponent4 = this.LIZ;
                        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, numValueOf.intValue() - 1);
                        if (iCoerceAtLeast >= 0 && iCoerceAtLeast < transSmallComponent4.LJIIJ.size()) {
                            if (transSmallComponent4.LJIILLIIL != iCoerceAtLeast && (c322050Cd6 = transSmallComponent4.LJIIIZ) != null && (headViewHolderBuilder4 = c322050Cd6.LIZ) != null) {
                                Iterator it6 = ((ArrayList) headViewHolderBuilder4.LIZLLL.f7064m).iterator();
                                while (it6.hasNext()) {
                                    ((InterfaceC321080CbX) it6.next()).pauseVideo();
                                }
                            }
                            transSmallComponent4.LJIILLIIL = iCoerceAtLeast;
                            C320340CaL tabLogicInterceptor = transSmallComponent4.LIZIZ.getTabLogicInterceptor();
                            if (tabLogicInterceptor != null && (function0 = tabLogicInterceptor.LIZJ) != null && (interfaceC320350CaMInvoke3 = function0.invoke()) != null) {
                                interfaceC320350CaMInvoke3.LIZIZ(iCoerceAtLeast, null, null, false);
                            }
                            transSmallComponent4.LIZIZ.LIZJ(Integer.valueOf(iCoerceAtLeast), null, Boolean.FALSE);
                            C320340CaL tabLogicInterceptor2 = transSmallComponent4.LIZIZ.getTabLogicInterceptor();
                            if (tabLogicInterceptor2 != null) {
                                tabLogicInterceptor2.LJ(Integer.valueOf(iCoerceAtLeast));
                            }
                        }
                    }
                }
            });
        }
        C320340CaL tabLogicInterceptor = this.LIZIZ.getTabLogicInterceptor();
        if (tabLogicInterceptor != null) {
            tabLogicInterceptor.LIZ(this.LJIIIIZZ);
            Function0<InterfaceC320350CaM> function0 = tabLogicInterceptor.LIZJ;
            if (function0 != null && (interfaceC320350CaMInvoke2 = function0.invoke()) != null) {
                interfaceC320350CaMInvoke2.LIZIZ(0, null, null, false);
            }
            Function0<InterfaceC320350CaM> function02 = tabLogicInterceptor.LIZJ;
            if (function02 != null && (interfaceC320350CaMInvoke = function02.invoke()) != null) {
                interfaceC320350CaMInvoke.LJFF(false);
            }
        }
        TimonTransmit.android_view_View_postDelayed(this.LJ, new Runnable() { // from class: X.0Cd0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int width;
                AnchorV4SmallTransition anchorV4SmallTransition = this.a.LJI;
                int height = 0;
                int i3 = 0;
                for (View view : anchorV4SmallTransition.LIZ()) {
                    ((ArrayList) anchorV4SmallTransition.LIZIZ).add(new C322230CdO(view.getX(), view.getY(), view.getWidth(), view.getHeight()));
                    ((ArrayList) anchorV4SmallTransition.LIZJ).add(new C322230CdO(i3 * anchorV4SmallTransition.LIZIZ(), 0.0f, anchorV4SmallTransition.LIZIZ(), anchorV4SmallTransition.LIZIZ()));
                    i3++;
                }
                C1057903yA c1057903yALJJLJLI = anchorV4SmallTransition.LIZ.LJJLJLI();
                if (c1057903yALJJLJLI != null) {
                    width = c1057903yALJJLJLI.getWidth();
                } else {
                    width = 0;
                }
                anchorV4SmallTransition.LJFF = width;
                anchorV4SmallTransition.LJIIIIZZ = anchorV4SmallTransition.LIZ().size() * anchorV4SmallTransition.LIZIZ();
                C1057903yA c1057903yALJJLJLI2 = anchorV4SmallTransition.LIZ.LJJLJLI();
                if (c1057903yALJJLJLI2 != null) {
                    height = c1057903yALJJLJLI2.getHeight();
                }
                anchorV4SmallTransition.LJI = height;
                anchorV4SmallTransition.LJII = anchorV4SmallTransition.LIZIZ();
            }
        }, 200L);
    }

    public TransSmallComponent(Context ctx, C321700CcX viewPager, C321950Ccw headViewAction) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(headViewAction, "headViewAction");
        this.LIZ = ctx;
        this.LIZIZ = viewPager;
        this.LIZJ = headViewAction;
        View viewInflate = View.inflate(ctx, R.layout.__res_0x7f0d0ce2, null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv3.detail.widget.ECHorizontalScrollView");
        this.LJ = (ECHorizontalScrollView) viewInflate;
        this.LJI = new AnchorV4SmallTransition(this);
        this.LJIIIIZZ = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIJ = new ArrayList<>();
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 454));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 455));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 452));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 451));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 453));
    }
}
