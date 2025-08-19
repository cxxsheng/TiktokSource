package com.ss.android.ugc.aweme.discover.widget;

import X.C0XNL;
import X.C0YN2;
import X.C14HI;
import X.C850710XIs;
import X.C871030XzW;
import X.InterfaceC1642606On;
import Y.ACListenerS17S0200000_3;
import Y.ATListenerS614S0100000_3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.flexbox.FlexboxLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.widget.SearchFlexLayoutConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes15.dex */
public final class SearchFlexLayout extends FlexboxLayout {
    public final List<Object> r;
    public SearchFlexLayoutConfig s;

    /* renamed from: t, reason: collision with root package name */
    public View f9556t;
    public InterfaceC1642606On u;

    public final InterfaceC1642606On getSearchFlexItem() {
        return this.u;
    }

    private final int getMaxShowCount() {
        SearchFlexLayoutConfig searchFlexLayoutConfig = this.s;
        if (searchFlexLayoutConfig.LJ == SearchFlexLayoutConfig.Style.GRIDS) {
            return getColumnNum() * LJIILIIL(((ArrayList) this.r).size(), getColumnNum());
        }
        Iterator<T> it = searchFlexLayoutConfig.LJI.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) ((Pair) it.next()).getFirst()).intValue();
        }
        return iIntValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int getColumnNum() {
        /*
            r5 = this;
            java.util.List<java.lang.Object> r0 = r5.r
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r2 = r0.size()
            com.ss.android.ugc.aweme.discover.widget.SearchFlexLayoutConfig r1 = r5.s
            int r0 = r1.LIZIZ
            if (r2 >= r0) goto L17
            java.util.List<java.lang.Object> r0 = r5.r
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            return r0
        L17:
            boolean r0 = r1.LIZ
            r3 = 1
            if (r0 == 0) goto L64
            java.util.List<java.lang.Object> r0 = r5.r
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            com.ss.android.ugc.aweme.discover.widget.SearchFlexLayoutConfig r0 = r5.s
            int r0 = r0.LIZIZ
            int r0 = r0 * r0
            if (r1 > r0) goto L64
            java.util.List<java.lang.Object> r0 = r5.r
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            float r0 = (float) r0
            double r0 = (double) r0
            double r0 = java.lang.Math.sqrt(r0)
            float r4 = (float) r0
            java.util.List<java.lang.Object> r0 = r5.r
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            float r0 = (float) r0
            double r0 = (double) r0
            double r1 = java.lang.Math.sqrt(r0)
            float r0 = (float) r1
            double r0 = (double) r0
            double r1 = java.lang.Math.floor(r0)
            float r0 = (float) r1
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto L64
        L53:
            java.util.List<java.lang.Object> r0 = r5.r
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            float r0 = (float) r0
            double r0 = (double) r0
            double r1 = java.lang.Math.sqrt(r0)
            float r0 = (float) r1
            int r0 = (int) r0
            return r0
        L64:
            com.ss.android.ugc.aweme.discover.widget.SearchFlexLayoutConfig r0 = r5.s
            boolean r0 = r0.LIZJ
            if (r0 == 0) goto L7a
            java.util.List<java.lang.Object> r0 = r5.r
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            com.ss.android.ugc.aweme.discover.widget.SearchFlexLayoutConfig r0 = r5.s
            int r0 = r0.LIZIZ
            int r1 = r1 / r0
            if (r1 > r3) goto L7a
            goto L53
        L7a:
            com.ss.android.ugc.aweme.discover.widget.SearchFlexLayoutConfig r0 = r5.s
            int r0 = r0.LIZIZ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.widget.SearchFlexLayout.getColumnNum():int");
    }

    public final void setConfig(SearchFlexLayoutConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.s = config;
    }

    public final void setContainer(View container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.f9556t = container;
    }

    public final void setSearchFlexItem(InterfaceC1642606On interfaceC1642606On) {
        Intrinsics.checkNotNullParameter(interfaceC1642606On, "<set-?>");
        this.u = interfaceC1642606On;
    }

    @Override // com.google.android.flexbox.FlexboxLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchFlexLayout", "com_ss_android_ugc_aweme_discover_widget_SearchFlexLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJJI(Collection<? extends Object> dataList) {
        int i;
        int size;
        int size2;
        Integer numValueOf;
        boolean z;
        float size3;
        float fCeil;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ((ArrayList) this.r).clear();
        ((ArrayList) this.r).addAll(dataList);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        int i2 = C871030XzW.LIZ[this.s.LJ.ordinal()];
        int i3 = 0;
        Integer numValueOf2 = null;
        if (i2 != 1) {
            if (i2 == 2) {
                SearchFlexLayoutConfig searchFlexLayoutConfig = this.s;
                if (searchFlexLayoutConfig.LJ != SearchFlexLayoutConfig.Style.GRIDS) {
                    searchFlexLayoutConfig.getClass();
                }
                setFlexDirection(0);
                setJustifyContent(0);
                setAlignContent(3);
                setFlexWrap(1);
                ViewGroup.LayoutParams layoutParams = this.f9556t.getLayoutParams();
                if (layoutParams != null) {
                    numValueOf = Integer.valueOf(layoutParams.width);
                } else {
                    numValueOf = null;
                }
                Intrinsics.checkNotNull(numValueOf);
                int iIntValue = numValueOf.intValue();
                ViewGroup.LayoutParams layoutParams2 = this.f9556t.getLayoutParams();
                if (layoutParams2 != null) {
                    numValueOf2 = Integer.valueOf(layoutParams2.height);
                }
                Intrinsics.checkNotNull(numValueOf2);
                int iIntValue2 = numValueOf2.intValue();
                float fLIZ = C850710XIs.LIZ(this.s.LIZLLL);
                List<Pair<Integer, Integer>> list = this.s.LJI;
                int size4 = ((ArrayList) this.r).size() - getMaxShowCount();
                if (getFlexDirection() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (size4 >= 0) {
                    Iterator<T> it = list.iterator();
                    int iIntValue3 = 0;
                    while (it.hasNext()) {
                        iIntValue3 += ((Number) ((Pair) it.next()).getSecond()).intValue();
                    }
                    int size5 = list.size();
                    int i4 = 1;
                    int i5 = 0;
                    while (i3 < size5) {
                        int iIntValue4 = list.get(i3).getFirst().intValue();
                        if (z) {
                            size3 = (float) Math.ceil((iIntValue - ((iIntValue4 - 1) * fLIZ)) / iIntValue4);
                            fCeil = ((iIntValue2 - ((list.size() - 1) * fLIZ)) * list.get(i3).getSecond().floatValue()) / iIntValue3;
                        } else {
                            size3 = ((iIntValue - ((list.size() - i4) * fLIZ)) * list.get(i3).getSecond().floatValue()) / iIntValue3;
                            fCeil = (float) Math.ceil((iIntValue2 - ((iIntValue4 - 1) * fLIZ)) / iIntValue4);
                        }
                        for (int i6 = 0; i6 < iIntValue4; i6++) {
                            View viewLIZ = this.u.LIZ(i5);
                            viewLIZ.setClickable(true);
                            viewLIZ.setTag(Integer.valueOf(i5));
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLIZ, new ATListenerS614S0100000_3(this, 17));
                            i5++;
                            int i7 = iIntValue4 - 1;
                            if (i6 == i7) {
                                if (z) {
                                    float f = iIntValue - (i7 * (size3 + fLIZ));
                                    if (size3 > f) {
                                        size3 = f;
                                    }
                                } else {
                                    float f2 = iIntValue2 - (i7 * (fCeil + fLIZ));
                                    if (fCeil > f2) {
                                        fCeil = f2;
                                    }
                                }
                            }
                            FlexboxLayout.LayoutParams layoutParams3 = new FlexboxLayout.LayoutParams((int) size3, (int) fCeil);
                            if (i6 != 0) {
                                int i8 = (int) fLIZ;
                                if (z) {
                                    ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = i8;
                                } else {
                                    ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = i8;
                                }
                            }
                            if (i3 != 0) {
                                int i9 = (int) fLIZ;
                                if (z) {
                                    ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = i9;
                                } else {
                                    ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = i9;
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams3);
                            if (i3 == 0 && i6 == 0) {
                                C0YN2.LJIIJ(viewLIZ, 4, true, false, false, false);
                            }
                            if (i3 == list.size() - 1 && i6 == 0) {
                                if (z) {
                                    C0YN2.LJIIJ(viewLIZ, 4, false, false, false, true);
                                } else {
                                    C0YN2.LJIIJ(viewLIZ, 4, false, true, false, false);
                                }
                            }
                            if (i3 == 0 && i6 == i7) {
                                if (z) {
                                    C0YN2.LJIIJ(viewLIZ, 4, false, true, false, false);
                                } else {
                                    C0YN2.LJIIJ(viewLIZ, 4, false, false, false, true);
                                }
                            }
                            if (i3 == list.size() - 1 && i6 == i7) {
                                C0YN2.LJIIJ(viewLIZ, 4, false, false, true, false);
                            }
                            if (this.s.LJFF && i5 == getMaxShowCount() && size4 > 0) {
                                addView(LJIIL(size4, viewLIZ));
                            } else {
                                addView(viewLIZ);
                            }
                        }
                        i3++;
                        i4 = 1;
                    }
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        SearchFlexLayoutConfig searchFlexLayoutConfig2 = this.s;
        if (searchFlexLayoutConfig2.LJ == SearchFlexLayoutConfig.Style.GRIDS) {
            i = 0;
        } else {
            searchFlexLayoutConfig2.getClass();
            i = 0;
        }
        setFlexDirection(i);
        setJustifyContent(i);
        setAlignContent(3);
        setFlexWrap(1);
        if (((ArrayList) this.r).size() >= 1) {
            if (((ArrayList) this.r).size() == 1) {
                int i10 = this.f9556t.getLayoutParams().width;
                int i11 = this.f9556t.getLayoutParams().height;
                View viewLIZ2 = this.u.LIZ(0);
                viewLIZ2.setTag(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ2, new ACListenerS17S0200000_3(this, viewLIZ2, 66));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ2, new FlexboxLayout.LayoutParams(i10, i11));
                addView(viewLIZ2);
                return;
            }
            int iLIZIZ = (int) (C14HI.LIZIZ(getContext(), null, null) - ((C850710XIs.LIZIZ(16) + C850710XIs.LIZIZ(4)) * 2));
            float fLIZ2 = C850710XIs.LIZ(this.s.LIZLLL);
            float f3 = (iLIZIZ - ((r4 - 1) * fLIZ2)) / this.s.LIZIZ;
            int columnNum = getColumnNum();
            ViewGroup.LayoutParams layoutParams4 = this.f9556t.getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.width = (int) ((columnNum * f3) + ((columnNum - 1) * fLIZ2));
            }
            int iLJIILIIL = LJIILIIL(((ArrayList) this.r).size(), columnNum);
            ViewGroup.LayoutParams layoutParams5 = this.f9556t.getLayoutParams();
            if (layoutParams5 != null) {
                layoutParams5.height = (int) ((iLJIILIIL * f3) + ((iLJIILIIL - 1) * fLIZ2));
            }
            requestLayout();
            int columnNum2 = getColumnNum();
            if (((ArrayList) this.r).size() > getMaxShowCount()) {
                size = getMaxShowCount();
            } else {
                size = ((ArrayList) this.r).size();
            }
            if (((ArrayList) this.r).size() > getMaxShowCount()) {
                size2 = ((ArrayList) this.r).size() - getMaxShowCount();
            } else {
                size2 = 0;
            }
            for (int i12 = 0; i12 < size; i12++) {
                View viewLIZ3 = this.u.LIZ(i12);
                viewLIZ3.setTag(Integer.valueOf(i12));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ3, new ACListenerS17S0200000_3(this, viewLIZ3, 65));
                int i13 = (int) f3;
                FlexboxLayout.LayoutParams layoutParams6 = new FlexboxLayout.LayoutParams(i13, i13);
                if (i12 == 0) {
                    C0YN2.LJIIJ(viewLIZ3, 8, true, false, false, false);
                }
                if (i12 == columnNum2 - 1) {
                    C0YN2.LJIIJ(viewLIZ3, 8, false, true, false, false);
                }
                if (i12 == (LJIILIIL(((ArrayList) this.r).size(), columnNum2) - 1) * columnNum2) {
                    C0YN2.LJIIJ(viewLIZ3, 8, false, false, false, true);
                }
                int i14 = size - 1;
                if (i12 == i14) {
                    C0YN2.LJIIJ(viewLIZ3, 8, false, false, true, false);
                }
                int i15 = size % columnNum2;
                if (i15 != 0 && i12 == size - (i15 + 1)) {
                    C0YN2.LJIIJ(viewLIZ3, 8, false, false, true, false);
                }
                if (i12 % columnNum2 != 0) {
                    layoutParams6.setMarginStart((int) fLIZ2);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ3, layoutParams6);
                if (this.s.LJFF && i12 == i14 && size2 > 0) {
                    C0YN2.LJIIJ(viewLIZ3, 8, false, false, true, false);
                    addView(LJIIL(size2, viewLIZ3));
                } else {
                    addView(viewLIZ3);
                }
            }
        }
    }

    public SearchFlexLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = new ArrayList();
        this.s = new SearchFlexLayoutConfig();
        this.f9556t = this;
        this.u = new InterfaceC1642606On() { // from class: X.0Xxk
            @Override // X.InterfaceC1642606On
            public final void onClick(int i) {
            }

            @Override // X.InterfaceC1642606On
            public final View LIZ(int i) {
                return new View(this.LIZ.getContext());
            }
        };
    }

    public final int LJIILIIL(int i, int i2) {
        if (this.s.LIZJ) {
            return RangesKt___RangesKt.coerceAtMost(i / i2, i2);
        }
        int i3 = (i + (i2 - 1)) / i2;
        if (i3 > i2) {
            return i2;
        }
        return i3;
    }

    public final FrameLayout LJIIL(int i, View view) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, view.getLayoutParams());
        FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(view.getLayoutParams());
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        layoutParams.setMarginStart(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        frameLayout.addView(view);
        RelativeLayout relativeLayout = new RelativeLayout(frameLayout.getContext());
        C0YN2.LJIIJ(relativeLayout, 8, false, false, true, false);
        relativeLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(relativeLayout.getContext(), R.color.__res_0x7f061883));
        TextView textView = new TextView(relativeLayout.getContext());
        StringBuilder sb = StringBuilderCache.get();
        sb.append('+');
        sb.append(i);
        textView.setText(StringBuilderCache.release(sb));
        textView.setTextSize(20.0f);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.white));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        relativeLayout.addView(textView);
        frameLayout.addView(relativeLayout);
        return frameLayout;
    }
}
