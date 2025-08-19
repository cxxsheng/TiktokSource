package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel;

import X.AbstractC1722200uoB;
import X.AbstractViewOnAttachStateChangeListenerC1718710uiY;
import X.C0FF8;
import X.C1717280ugF;
import X.C1720520ulT;
import X.C1722120uo3;
import X.C1722210uoC;
import X.C1722330uoO;
import X.C1723730uqe;
import X.C1734720v8N;
import X.C1740710vI2;
import X.C1866710yZG;
import X.C21038085x;
import X.C21040085z;
import X.C568870MCs;
import X.C571090MLg;
import X.InterfaceC1722160uo7;
import X.InterfaceC1734540v85;
import Y.ACallableS127S0200000_34;
import Y.AContinuationS660S0100000_8;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.PagerAdapter;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.indicator.DuxCarouselIndicator;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.MultiTypeInputPanelViewPager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.MultiTypeInputPanelWith2Row;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS59S0100100_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class MultiTypeInputPanelWith2Row extends AbstractViewOnAttachStateChangeListenerC1718710uiY<C1734720v8N> implements InterfaceC1734540v85 {
    public final ViewGroup c;
    public final InputPanelParams d;
    public final ChatScreenSizeLogic e;
    public final ChatPadServiceLogic f;
    public final LifecycleOwner g;
    public MultiTypeInputPanelViewPager h;
    public ViewPagerAdapter i;
    public DuxCarouselIndicator j;
    public ConstraintLayout k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f10466m;
    public int n;
    public boolean o;
    public Drawable p;
    public Drawable q;
    public boolean r;
    public final C1722120uo3 s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10467t;
    public InterfaceC1722160uo7 u;
    public boolean v;
    public boolean w;

    @Override // X.AbstractViewOnAttachStateChangeListenerC1718710uiY
    public final int LJIIL() {
        return R.layout.__res_0x7f0d1b0d;
    }

    @Override // X.InterfaceC1734540v85
    public final boolean LJII() {
        return this.o;
    }

    @Override // X.InterfaceC1734730v8O
    public final int LIZ() {
        return this.u.getPanelHeight();
    }

    @Override // X.InterfaceC1734540v85
    public final View LIZIZ() {
        View view = this.b;
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }

    public class ViewPagerAdapter extends PagerAdapter {
        public final int a;
        public final int b;
        public final InputPanelParams c;
        public final ChatScreenSizeLogic d;
        public final Lazy e;
        public boolean f;
        public final Map<Integer, C1722210uoC> g;
        public boolean h;
        public final /* synthetic */ MultiTypeInputPanelWith2Row i;

        @Override // androidx.viewpager.widget.PagerAdapter
        public final int getItemPosition(Object object) {
            Intrinsics.checkNotNullParameter(object, "object");
            return -2;
        }

        public final List<AbstractC1722200uoB> LJJ() {
            return (List) this.e.getValue();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final int getCount() {
            int size = LJJ().size();
            return ((size + (r2 * r1)) - 1) / (this.a * this.b);
        }

        public final C1722210uoC LJJI(int i) {
            C1722210uoC c1722210uoC = (C1722210uoC) ((LinkedHashMap) this.g).get(Integer.valueOf(i));
            if (c1722210uoC == null) {
                MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row = this.i;
                List list = CollectionsKt___CollectionsKt.toList(LJJ());
                int i2 = this.b;
                int i3 = this.a;
                return new C1722210uoC(multiTypeInputPanelWith2Row, list.subList(i2 * i3 * i, RangesKt___RangesKt.coerceAtMost((i + 1) * i2 * i3, LJJ().size())), this.f, i, this.c);
            }
            return c1722210uoC;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final boolean isViewFromObject(View view, Object object) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(object, "object");
            return Intrinsics.areEqual(view, object);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final Object instantiateItem(ViewGroup container, int i) {
            int screenWidth;
            Intrinsics.checkNotNullParameter(container, "container");
            final Context context = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ChatScreenSizeLogic chatScreenSizeLogic = this.d;
            GridView gridView = new GridView(context) { // from class: X.05Nu
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context);
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // android.widget.AbsListView, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.pa.MultiTypeInputPanelWith2Row$ViewPagerAdapter$NoScrollGridView", "com_ss_android_ugc_aweme_im_business_chat_feature_input_panel_MultiTypeInputPanelWith2Row$ViewPagerAdapter$NoScrollGridView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
                public final void onMeasure(int i2, int i3) {
                    super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
                }
            };
            int itemWidth = this.i.u.getItemWidth();
            if (chatScreenSizeLogic != null) {
                screenWidth = chatScreenSizeLogic.LJIJI();
            } else {
                screenWidth = UIUtils.getScreenWidth(C1740710vI2.LIZJ());
            }
            int iRoundToInt = (((screenWidth - (this.b * itemWidth)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / (this.b * 2)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gridView, new ViewGroup.LayoutParams(-1, -1));
            gridView.setPadding(iRoundToInt, 0, iRoundToInt, 0);
            gridView.setVerticalSpacing((int) C1740710vI2.LIZJ().getResources().getDimension(R.dimen.__res_0x7f07069e));
            gridView.setStretchMode(1);
            gridView.setNumColumns(this.b);
            gridView.setColumnWidth(itemWidth);
            gridView.setGravity(17);
            C1722210uoC c1722210uoCLJJI = LJJI(i);
            gridView.setAdapter((ListAdapter) c1722210uoCLJJI);
            this.g.put(Integer.valueOf(i), c1722210uoCLJJI);
            container.addView(gridView);
            if (this.h && i == 0) {
                this.h = false;
                c1722210uoCLJJI.LIZIZ(0);
            }
            return gridView;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final void destroyItem(ViewGroup container, int i, Object object) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(object, "object");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
        }

        public ViewPagerAdapter(MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row, int i, int i2, InputPanelParams params, ChatScreenSizeLogic chatScreenSizeLogic) {
            Intrinsics.checkNotNullParameter(params, "params");
            this.i = multiTypeInputPanelWith2Row;
            this.a = i;
            this.b = i2;
            this.c = params;
            this.d = chatScreenSizeLogic;
            this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(677));
            this.g = new LinkedHashMap();
            this.h = true;
        }
    }

    @Override // X.InterfaceC1734540v85
    public final void LJI() {
        if (this.o) {
            C571090MLg.LJFF(this.d.LIZ, "show_chat_compontent_button");
        }
    }

    public static InterfaceC1722160uo7 LJIILLIIL() {
        if (UnitUtils.px2dp(UIUtils.getScreenWidth(C1740710vI2.LIZJ())) >= 402) {
            return new InterfaceC1722160uo7() { // from class: X.085u
                @Override // X.InterfaceC1722160uo7
                public final int LIZ() {
                    return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }

                @Override // X.InterfaceC1722160uo7
                public final int LIZIZ() {
                    return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }

                @Override // X.InterfaceC1722160uo7
                public final int LIZJ() {
                    return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }

                @Override // X.InterfaceC1722160uo7
                public final float LIZLLL() {
                    return TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                }

                @Override // X.InterfaceC1722160uo7
                public final int getItemWidth() {
                    return LIZ() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }

                @Override // X.InterfaceC1722160uo7
                public final int getPanelHeight() {
                    return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 314, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            };
        }
        return new C21038085x();
    }

    @Override // X.InterfaceC1734540v85
    public final void onPanelClose() {
        MultiTypeInputPanelViewPager multiTypeInputPanelViewPager = this.h;
        if (multiTypeInputPanelViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            multiTypeInputPanelViewPager = null;
        }
        this.n = multiTypeInputPanelViewPager.getCurrentItem();
    }

    public static InterfaceC1722160uo7 LJIILL() {
        int iPx2dp = UnitUtils.px2dp(UIUtils.getScreenWidth(C1740710vI2.LIZJ()));
        if (iPx2dp >= 402) {
            return new InterfaceC1722160uo7() { // from class: X.085v
                @Override // X.InterfaceC1722160uo7
                public final int LIZ() {
                    return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }

                @Override // X.InterfaceC1722160uo7
                public final int LIZIZ() {
                    return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }

                @Override // X.InterfaceC1722160uo7
                public final int LIZJ() {
                    return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }

                @Override // X.InterfaceC1722160uo7
                public final float LIZLLL() {
                    return TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                }

                @Override // X.InterfaceC1722160uo7
                public final int getItemWidth() {
                    return LIZ() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }

                @Override // X.InterfaceC1722160uo7
                public final int getPanelHeight() {
                    return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 314, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            };
        }
        if (iPx2dp <= 351) {
            return new InterfaceC1722160uo7() { // from class: X.085w
                @Override // X.InterfaceC1722160uo7
                public final int LIZ() {
                    return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }

                @Override // X.InterfaceC1722160uo7
                public final int LIZIZ() {
                    return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }

                @Override // X.InterfaceC1722160uo7
                public final int LIZJ() {
                    return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }

                @Override // X.InterfaceC1722160uo7
                public final float LIZLLL() {
                    return TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                }

                @Override // X.InterfaceC1722160uo7
                public final int getItemWidth() {
                    return LIZ() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }

                @Override // X.InterfaceC1722160uo7
                public final int getPanelHeight() {
                    return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 298, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            };
        }
        return new C21040085z();
    }

    @Override // X.InterfaceC1734540v85
    public final void LIZLLL() {
        ViewPagerAdapter viewPagerAdapter = this.i;
        if (viewPagerAdapter != null) {
            viewPagerAdapter.f = false;
            ((LinkedHashMap) viewPagerAdapter.g).clear();
            ViewPagerAdapter viewPagerAdapter2 = this.i;
            if (viewPagerAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                viewPagerAdapter2 = null;
            }
            viewPagerAdapter2.notifyDataSetChanged();
        }
        if (!C568870MCs.LIZ) {
            Drawable drawable = this.p;
            if (drawable != null) {
                this.b.setBackground(drawable);
            }
            Drawable drawable2 = this.q;
            if (drawable2 != null) {
                this.c.setBackground(drawable2);
            }
        }
    }

    public final InterfaceC1722160uo7 LJIILIIL() {
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        if (this.d.LIZ.isInPadMode()) {
            ChatPadServiceLogic chatPadServiceLogic = this.f;
            final int iLJIJ = 0;
            if (chatPadServiceLogic != null && (mutableLiveData = chatPadServiceLogic.d) != null && (value = mutableLiveData.getValue()) != null && value.booleanValue()) {
                ChatScreenSizeLogic chatScreenSizeLogic = this.e;
                if (chatScreenSizeLogic != null) {
                    iLJIJ = chatScreenSizeLogic.LJIJ();
                }
                return new C21040085z(iLJIJ) { // from class: X.0860
                    public final int LIZ;

                    @Override // X.C21040085z, X.InterfaceC1722160uo7
                    public final int getPanelHeight() {
                        int i = this.LIZ;
                        if (i > 0) {
                            return (int) (i * 0.4d);
                        }
                        return super.getPanelHeight();
                    }

                    {
                        this.LIZ = iLJIJ;
                    }
                };
            }
            return LJIILL();
        }
        return LJIILL();
    }

    public final InterfaceC1722160uo7 LJIILJJIL() {
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        if (this.d.LIZ.isInPadMode()) {
            ChatPadServiceLogic chatPadServiceLogic = this.f;
            final int iLJIJ = 0;
            if (chatPadServiceLogic != null && (mutableLiveData = chatPadServiceLogic.d) != null && (value = mutableLiveData.getValue()) != null && value.booleanValue()) {
                ChatScreenSizeLogic chatScreenSizeLogic = this.e;
                if (chatScreenSizeLogic != null) {
                    iLJIJ = chatScreenSizeLogic.LJIJ();
                }
                return new C21038085x(iLJIJ) { // from class: X.085y
                    public final int LIZ;

                    @Override // X.C21038085x, X.InterfaceC1722160uo7
                    public final int getPanelHeight() {
                        int i = this.LIZ;
                        if (i > 0) {
                            return (int) (i * 0.4d);
                        }
                        return super.getPanelHeight();
                    }

                    {
                        this.LIZ = iLJIJ;
                    }
                };
            }
            return LJIILLIIL();
        }
        return LJIILLIIL();
    }

    @Override // X.InterfaceC1734540v85
    public final void LIZJ() {
        int color;
        int color2;
        ViewPagerAdapter viewPagerAdapter = this.i;
        if (viewPagerAdapter != null) {
            viewPagerAdapter.f = true;
            ((LinkedHashMap) viewPagerAdapter.g).clear();
            ViewPagerAdapter viewPagerAdapter2 = this.i;
            DuxCarouselIndicator duxCarouselIndicator = null;
            if (viewPagerAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                viewPagerAdapter2 = null;
            }
            viewPagerAdapter2.notifyDataSetChanged();
            DuxCarouselIndicator duxCarouselIndicator2 = this.j;
            if (duxCarouselIndicator2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicator");
                duxCarouselIndicator2 = null;
            }
            if (C1722330uoO.LIZ) {
                DuxCarouselIndicator duxCarouselIndicator3 = this.j;
                if (duxCarouselIndicator3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("indicator");
                    duxCarouselIndicator3 = null;
                }
                Context context = duxCarouselIndicator3.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                color = ImResUtilKt.getColor(context, R.color.__res_0x7f061029);
            } else {
                DuxCarouselIndicator duxCarouselIndicator4 = this.j;
                if (duxCarouselIndicator4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("indicator");
                    duxCarouselIndicator4 = null;
                }
                Context context2 = duxCarouselIndicator4.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                color = ImResUtilKt.getColor(context2, R.color.__res_0x7f06102b);
            }
            duxCarouselIndicator2.setDotsColor(color);
            DuxCarouselIndicator duxCarouselIndicator5 = this.j;
            if (duxCarouselIndicator5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicator");
                duxCarouselIndicator5 = null;
            }
            if (C1722330uoO.LIZ) {
                DuxCarouselIndicator duxCarouselIndicator6 = this.j;
                if (duxCarouselIndicator6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("indicator");
                } else {
                    duxCarouselIndicator = duxCarouselIndicator6;
                }
                Context context3 = duxCarouselIndicator.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                color2 = ImResUtilKt.getColor(context3, R.color.__res_0x7f061028);
            } else {
                DuxCarouselIndicator duxCarouselIndicator7 = this.j;
                if (duxCarouselIndicator7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("indicator");
                } else {
                    duxCarouselIndicator = duxCarouselIndicator7;
                }
                Context context4 = duxCarouselIndicator.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                color2 = ImResUtilKt.getColor(context4, R.color.__res_0x7f06102a);
            }
            duxCarouselIndicator5.setSelectedDotColor(color2);
        }
        if (!C568870MCs.LIZ) {
            this.p = this.b.getBackground();
            this.q = this.c.getBackground();
            View view = this.b;
            if (view != null) {
                view.setBackgroundColor(0);
            }
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.setBackgroundColor(0);
            }
        }
    }

    @Override // X.InterfaceC1734540v85
    public final void LJ() {
        String str;
        MultiTypeInputPanelViewPager multiTypeInputPanelViewPager = this.h;
        MultiTypeInputPanelViewPager multiTypeInputPanelViewPager2 = null;
        if (multiTypeInputPanelViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            multiTypeInputPanelViewPager = null;
        }
        TimonTransmit.android_view_View_post(multiTypeInputPanelViewPager, new Runnable() { // from class: X.0uo6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                MultiTypeInputPanelViewPager multiTypeInputPanelViewPager3 = this.a.h;
                if (multiTypeInputPanelViewPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewpager");
                    multiTypeInputPanelViewPager3 = null;
                }
                multiTypeInputPanelViewPager3.setCurrentItem(this.a.n, false);
                MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row = this.a;
                multiTypeInputPanelWith2Row.s.onPageSelected(multiTypeInputPanelWith2Row.n);
            }
        });
        this.w = false;
        if (!this.v) {
            HashMap map = new HashMap();
            if (this.d.LIZ.isSingleChat()) {
                str = "private";
            } else {
                str = "group";
            }
            map.put("chat_type", str);
            map.put("enter_from", "chat");
            map.put("conversation_id", this.d.LIZ.getConversationId());
            for (Map.Entry entry : ((LinkedHashMap) C1717280ugF.LJFF(this.d.LIZ.getSingleChatFromUserId())).entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            C1866710yZG.LJFF("chat_menu_show", map);
            this.v = true;
        }
        MultiTypeInputPanelViewPager multiTypeInputPanelViewPager3 = this.h;
        if (multiTypeInputPanelViewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        } else {
            multiTypeInputPanelViewPager2 = multiTypeInputPanelViewPager3;
        }
        TimonTransmit.android_view_View_postDelayed(multiTypeInputPanelViewPager2, new Runnable() { // from class: X.0uo4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row = this.a;
                SessionInfo sessionInfo = multiTypeInputPanelWith2Row.d.LIZ;
                MultiTypeInputPanelWith2Row.ViewPagerAdapter viewPagerAdapter = multiTypeInputPanelWith2Row.i;
                if (viewPagerAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    viewPagerAdapter = null;
                }
                List data = CollectionsKt___CollectionsKt.toList(viewPagerAdapter.LJJ());
                MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row2 = this.a;
                int i = multiTypeInputPanelWith2Row2.f10466m * multiTypeInputPanelWith2Row2.l;
                int i2 = multiTypeInputPanelWith2Row2.n;
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                Intrinsics.checkNotNullParameter(data, "data");
                C1849320y7D c1849320y7D = (C1849320y7D) C1722110uo2.LIZ(sessionInfo);
                c1849320y7D.LJJIFFI("action_type", "panel_show");
                c1849320y7D.LJI(C1722110uo2.LIZIZ(i, i2, data), "button_name");
                C1866710yZG.LJFF("chat_panel_action", c1849320y7D.builder());
            }
        }, 1000L);
    }

    @Override // X.InterfaceC1734540v85
    public final void LJFF(IMUser iMUser) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1723730uqe c1723730uqe = new C1723730uqe(this.d, iMUser, this.g);
        ALambdaS59S0100100_34 aLambdaS59S0100100_34 = new ALambdaS59S0100100_34(this, jCurrentTimeMillis, 2);
        ImTask.callInBackground("getPanelConfigData", new ACallableS127S0200000_34(c1723730uqe, aLambdaS59S0100100_34, 18)).continueWith(new AContinuationS660S0100000_8(aLambdaS59S0100100_34, 0), Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTypeInputPanelWith2Row(SoftInputResizeFuncLayoutView container, InputPanelParams params, ChatScreenSizeLogic chatScreenSizeLogic, ChatPadServiceLogic chatPadServiceLogic, LifecycleOwner lifecycleOwner) throws Resources.NotFoundException {
        InterfaceC1722160uo7 interfaceC1722160uo7LJIILIIL;
        IMUser iMUserLJIILJJIL;
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(params, "params");
        this.c = container;
        this.d = params;
        this.e = chatScreenSizeLogic;
        this.f = chatPadServiceLogic;
        this.g = lifecycleOwner;
        this.l = 2;
        this.f10466m = 4;
        this.r = true;
        C1722120uo3 c1722120uo3 = new C1722120uo3(this);
        this.s = c1722120uo3;
        this.f10467t = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 306));
        if (ABIMExperienceOptPart1.LJFF()) {
            interfaceC1722160uo7LJIILIIL = LJIILJJIL();
        } else {
            interfaceC1722160uo7LJIILIIL = LJIILIIL();
        }
        this.u = interfaceC1722160uo7LJIILIIL;
        this.k = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.ron);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.z_d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (MultiTypeInputPanelViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.indicator);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = (DuxCarouselIndicator) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.i = new ViewPagerAdapter(this, 2, 4, params, chatScreenSizeLogic);
        MultiTypeInputPanelViewPager multiTypeInputPanelViewPager = null;
        if (params.LIZ.isSingleChat()) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = params.LIZ.getSingleChatFromUserId();
            c0ff8.LIZ.LJ = "MultiTypeInputPanel-refreshData";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
        } else {
            iMUserLJIILJJIL = null;
        }
        LJFF(iMUserLJIILJJIL);
        if (params.LIZ.isSingleChat() && iMUserLJIILJJIL == null) {
            C0FF8 c0ff82 = new C0FF8();
            c0ff82.LIZ.LIZ = params.LIZ.getSingleChatFromUserId();
            c0ff82.LIZ.LJ = "MultiTypeInputPanel-refreshData-Async";
            c0ff82.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            IMUserRepository.LJIILJJIL(c0ff82.LIZ, new ALambdaS918S0100000_34(this, 332));
        }
        MultiTypeInputPanelViewPager multiTypeInputPanelViewPager2 = this.h;
        if (multiTypeInputPanelViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            multiTypeInputPanelViewPager2 = null;
        }
        ViewPagerAdapter viewPagerAdapter = this.i;
        if (viewPagerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            viewPagerAdapter = null;
        }
        multiTypeInputPanelViewPager2.setAdapter(viewPagerAdapter);
        if (ABIMExperienceOptPart1.LJFF()) {
            DuxCarouselIndicator duxCarouselIndicator = this.j;
            if (duxCarouselIndicator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicator");
                duxCarouselIndicator = null;
            }
            MultiTypeInputPanelViewPager multiTypeInputPanelViewPager3 = this.h;
            if (multiTypeInputPanelViewPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewpager");
                multiTypeInputPanelViewPager3 = null;
            }
            duxCarouselIndicator.LJIIIIZZ(multiTypeInputPanelViewPager3, new ALambdaS865S0100000_34(this, 307));
        } else {
            DuxCarouselIndicator duxCarouselIndicator2 = this.j;
            if (duxCarouselIndicator2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicator");
                duxCarouselIndicator2 = null;
            }
            MultiTypeInputPanelViewPager multiTypeInputPanelViewPager4 = this.h;
            if (multiTypeInputPanelViewPager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewpager");
                multiTypeInputPanelViewPager4 = null;
            }
            ViewPagerAdapter viewPagerAdapter2 = this.i;
            if (viewPagerAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                viewPagerAdapter2 = null;
            }
            duxCarouselIndicator2.setViewPager(multiTypeInputPanelViewPager4, viewPagerAdapter2.getCount());
        }
        DuxCarouselIndicator duxCarouselIndicator3 = this.j;
        if (duxCarouselIndicator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicator");
            duxCarouselIndicator3 = null;
        }
        duxCarouselIndicator3.setDotsClickable(false);
        DuxCarouselIndicator duxCarouselIndicator4 = this.j;
        if (duxCarouselIndicator4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicator");
            duxCarouselIndicator4 = null;
        }
        IMViewExtKt.setBottomMargin(duxCarouselIndicator4, this.u.LIZIZ());
        MultiTypeInputPanelViewPager multiTypeInputPanelViewPager5 = this.h;
        if (multiTypeInputPanelViewPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            multiTypeInputPanelViewPager5 = null;
        }
        multiTypeInputPanelViewPager5.addOnPageChangeListener(c1722120uo3);
        MultiTypeInputPanelViewPager multiTypeInputPanelViewPager6 = this.h;
        if (multiTypeInputPanelViewPager6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        } else {
            multiTypeInputPanelViewPager = multiTypeInputPanelViewPager6;
        }
        multiTypeInputPanelViewPager.setInitializationCallback(new ALambdaS865S0100000_34(this, 308));
        if (chatPadServiceLogic != null) {
            chatPadServiceLogic.LJIJI(new ALambdaS865S0100000_34(this, 309));
        }
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZIZ(this.k);
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            ConstraintLayout constraintLayout = this.k;
            if (constraintLayout != null) {
                constraintLayout.setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
            }
            container.setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
        }
    }
}
