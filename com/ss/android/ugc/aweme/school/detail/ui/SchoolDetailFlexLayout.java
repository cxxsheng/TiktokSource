package com.ss.android.ugc.aweme.school.detail.ui;

import X.C0XNL;
import X.C10846045x;
import X.C860380XiL;
import X.C871190Xzm;
import X.C871210Xzo;
import X.C901003Xh;
import X.InterfaceC1642506Om;
import Y.ACListenerS17S0200000_3;
import Y.ATListenerS614S0100000_3;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.flexbox.FlexboxLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.school.detail.ui.SchoolFlexLayoutConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class SchoolDetailFlexLayout extends FlexboxLayout {
    public final List<Object> r;
    public SchoolFlexLayoutConfig s;

    /* renamed from: t, reason: collision with root package name */
    public View f11983t;
    public InterfaceC1642506Om u;

    public final InterfaceC1642506Om getSearchFlexItem() {
        return this.u;
    }

    private final int getMaxShowCount() {
        SchoolFlexLayoutConfig schoolFlexLayoutConfig = this.s;
        if (schoolFlexLayoutConfig.LIZJ == SchoolFlexLayoutConfig.Style.GRIDS) {
            int i = schoolFlexLayoutConfig.LIZ;
            return i * i;
        }
        Iterator<T> it = schoolFlexLayoutConfig.LJ.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) ((Pair) it.next()).getFirst()).intValue();
        }
        return iIntValue;
    }

    private final int getColumnNum() {
        int size = ((ArrayList) this.r).size();
        SchoolFlexLayoutConfig schoolFlexLayoutConfig = this.s;
        if (size < schoolFlexLayoutConfig.LIZ) {
            return ((ArrayList) this.r).size();
        }
        schoolFlexLayoutConfig.getClass();
        int size2 = ((ArrayList) this.r).size();
        int i = this.s.LIZ;
        if (size2 <= i * i && ((float) Math.sqrt(((ArrayList) this.r).size())) == ((float) Math.floor((float) Math.sqrt(((ArrayList) this.r).size())))) {
            return (int) Math.sqrt(((ArrayList) this.r).size());
        }
        return this.s.LIZ;
    }

    public final void setConfig(SchoolFlexLayoutConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.s = config;
    }

    public final void setContainer(View container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.f11983t = container;
    }

    public final void setSearchFlexItem(InterfaceC1642506Om interfaceC1642506Om) {
        Intrinsics.checkNotNullParameter(interfaceC1642506Om, "<set-?>");
        this.u = interfaceC1642506Om;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.de.ui.SchoolDetailFlexLayout", "com_ss_android_ugc_aweme_school_detail_ui_SchoolDetailFlexLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJJI(Collection<? extends Object> dataList) {
        int screenWidth;
        int size;
        int size2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int i2;
        boolean z5;
        float size3;
        float fCeil;
        boolean z6;
        boolean z7;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ((ArrayList) this.r).clear();
        ((ArrayList) this.r).addAll(dataList);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        int i3 = C871190Xzm.LIZ[this.s.LIZJ.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                SchoolFlexLayoutConfig.Style style = SchoolFlexLayoutConfig.Style.GRIDS;
                setFlexDirection(0);
                setJustifyContent(0);
                setAlignContent(3);
                setFlexWrap(1);
                ViewGroup.LayoutParams layoutParams = this.f11983t.getLayoutParams();
                if (layoutParams != null) {
                    i = layoutParams.width;
                } else {
                    i = 0;
                }
                ViewGroup.LayoutParams layoutParams2 = this.f11983t.getLayoutParams();
                if (layoutParams2 != null) {
                    i2 = layoutParams2.height;
                } else {
                    i2 = 0;
                }
                float fLIZ = C901003Xh.LIZ(this.s.LIZIZ);
                List<Pair<Integer, Integer>> list = this.s.LJ;
                int size4 = ((ArrayList) this.r).size() - getMaxShowCount();
                if (getFlexDirection() == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (size4 >= 0) {
                    Iterator<T> it = list.iterator();
                    int iIntValue = 0;
                    while (it.hasNext()) {
                        iIntValue += ((Number) ((Pair) it.next()).getSecond()).intValue();
                    }
                    int size5 = list.size();
                    int i4 = 0;
                    for (int i5 = 0; i5 < size5; i5++) {
                        int iIntValue2 = list.get(i5).getFirst().intValue();
                        if (z5) {
                            size3 = (float) Math.ceil((i - ((iIntValue2 - 1) * fLIZ)) / iIntValue2);
                            fCeil = ((i2 - ((list.size() - 1) * fLIZ)) * list.get(i5).getSecond().floatValue()) / iIntValue;
                        } else {
                            size3 = ((i - ((list.size() - 1) * fLIZ)) * list.get(i5).getSecond().floatValue()) / iIntValue;
                            fCeil = (float) Math.ceil((i2 - ((iIntValue2 - 1) * fLIZ)) / iIntValue2);
                        }
                        for (int i6 = 0; i6 < iIntValue2; i6++) {
                            View viewLIZ = this.u.LIZ(i4);
                            viewLIZ.setClickable(true);
                            viewLIZ.setTag(Integer.valueOf(i4));
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLIZ, new ATListenerS614S0100000_3(this, 19));
                            i4++;
                            int i7 = iIntValue2 - 1;
                            if (i6 == i7) {
                                if (z5) {
                                    float f = i - (i7 * (size3 + fLIZ));
                                    if (size3 > f) {
                                        size3 = f;
                                    }
                                } else {
                                    float f2 = i2 - (i7 * (fCeil + fLIZ));
                                    if (fCeil > f2) {
                                        fCeil = f2;
                                    }
                                }
                            }
                            FlexboxLayout.LayoutParams layoutParams3 = new FlexboxLayout.LayoutParams((int) size3, (int) fCeil);
                            if (i6 != 0) {
                                if (z5) {
                                    ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = (int) fLIZ;
                                } else {
                                    ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = (int) fLIZ;
                                }
                            }
                            if (i5 != 0) {
                                if (z5) {
                                    ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = (int) fLIZ;
                                } else {
                                    ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = (int) fLIZ;
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams3);
                            if (i5 == 0 && i6 == 0) {
                                z6 = true;
                                C10846045x.LIZ(viewLIZ, true, false, false, false);
                            } else {
                                z6 = true;
                            }
                            if (i5 == list.size() - 1 && i6 == 0) {
                                if (z5) {
                                    z7 = false;
                                    C10846045x.LIZ(viewLIZ, false, false, false, z6);
                                } else {
                                    z7 = false;
                                    C10846045x.LIZ(viewLIZ, false, z6, false, false);
                                }
                            } else {
                                z7 = false;
                            }
                            if (i5 == 0 && i6 == i7) {
                                if (z5) {
                                    C10846045x.LIZ(viewLIZ, z7, z6, z7, z7);
                                } else {
                                    C10846045x.LIZ(viewLIZ, z7, z7, z7, z6);
                                }
                            }
                            if (i5 == list.size() - 1 && i6 == i7) {
                                C10846045x.LIZ(viewLIZ, false, false, z6, false);
                            }
                            if (this.s.LIZLLL && i4 == getMaxShowCount() && size4 > 0) {
                                addView(LJIIL(size4, viewLIZ));
                            } else {
                                addView(viewLIZ);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        SchoolFlexLayoutConfig.Style style2 = SchoolFlexLayoutConfig.Style.GRIDS;
        setFlexDirection(0);
        setJustifyContent(0);
        setAlignContent(3);
        setFlexWrap(1);
        if (((ArrayList) this.r).size() >= 1) {
            if (((ArrayList) this.r).size() == 1) {
                View viewLIZ2 = this.u.LIZ(0);
                viewLIZ2.setTag(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ2, new ACListenerS17S0200000_3(this, viewLIZ2, 86));
                Context context = viewLIZ2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int i8 = viewLIZ2.getLayoutParams().width;
                int i9 = viewLIZ2.getLayoutParams().height;
                ViewGroup.LayoutParams layoutParams4 = viewLIZ2.getLayoutParams();
                int[] iArr = new int[2];
                int screenWidth2 = UIUtils.getScreenWidth(context);
                int screenHeight = UIUtils.getScreenHeight(context);
                if (C860380XiL.LIZ()) {
                    screenHeight = C860380XiL.LIZIZ();
                    screenWidth2 = C860380XiL.LIZJ();
                }
                C871210Xzo.LIZ(i8, i9, screenWidth2, screenHeight, UIUtils.dip2Px(context, 16.0f), i9 / i8, iArr);
                layoutParams4.width = iArr[0];
                layoutParams4.height = iArr[1];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ2, layoutParams4);
                C10846045x.LIZ(viewLIZ2, true, true, true, true);
                ViewGroup.LayoutParams layoutParams5 = this.f11983t.getLayoutParams();
                layoutParams5.width = -1;
                layoutParams5.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f11983t, layoutParams5);
                addView(viewLIZ2);
                return;
            }
            if (C860380XiL.LIZ()) {
                screenWidth = C860380XiL.LIZJ();
            } else {
                screenWidth = UIUtils.getScreenWidth(getContext());
            }
            int iRoundToInt = screenWidth - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2);
            float fLIZ2 = C901003Xh.LIZ(this.s.LIZIZ);
            float f3 = (iRoundToInt - ((r1 - 1) * fLIZ2)) / this.s.LIZ;
            int columnNum = getColumnNum();
            ViewGroup.LayoutParams layoutParams6 = this.f11983t.getLayoutParams();
            if (layoutParams6 != null) {
                layoutParams6.width = (int) ((columnNum * f3) + ((columnNum - 1) * fLIZ2));
            }
            int size6 = (((ArrayList) this.r).size() + (columnNum - 1)) / columnNum;
            if (size6 <= columnNum) {
                columnNum = size6;
            }
            ViewGroup.LayoutParams layoutParams7 = this.f11983t.getLayoutParams();
            if (layoutParams7 != null) {
                layoutParams7.height = (int) ((columnNum * f3) + ((columnNum - 1) * fLIZ2));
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
            for (int i10 = 0; i10 < size; i10++) {
                View viewLIZ3 = this.u.LIZ(i10);
                viewLIZ3.setTag(Integer.valueOf(i10));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ3, new ACListenerS17S0200000_3(this, viewLIZ3, 85));
                int i11 = (int) f3;
                FlexboxLayout.LayoutParams layoutParams8 = new FlexboxLayout.LayoutParams(i11, i11);
                if (i10 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                int i12 = columnNum2 - 1;
                if (i10 == i12) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int size7 = (((ArrayList) this.r).size() + i12) / columnNum2;
                if (size7 > columnNum2) {
                    size7 = columnNum2;
                }
                if (i10 == (size7 - 1) * columnNum2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i13 = size - 1;
                if (i10 == i13) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                int i14 = size % columnNum2;
                if (i14 != 0 && i10 == size - (i14 + 1)) {
                    z4 = true;
                }
                if (i10 % columnNum2 != 0) {
                    layoutParams8.setMarginStart((int) fLIZ2);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ3, layoutParams8);
                if (this.s.LIZLLL && i10 == i13 && size2 > 0) {
                    C10846045x.LIZ(viewLIZ3, z, z2, true, z3);
                    addView(LJIIL(size2, viewLIZ3));
                } else {
                    C10846045x.LIZ(viewLIZ3, z, z2, z4, z3);
                    addView(viewLIZ3);
                }
            }
        }
    }

    public SchoolDetailFlexLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = new ArrayList();
        this.s = new SchoolFlexLayoutConfig();
        this.f11983t = this;
        this.u = new InterfaceC1642506Om() { // from class: X.0Xzn
            @Override // X.InterfaceC1642506Om
            public final void onClick(int i) {
            }

            @Override // X.InterfaceC1642506Om
            public final View LIZ(int i) {
                return new View(this.LIZ.getContext());
            }
        };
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
        C10846045x.LIZ(relativeLayout, false, false, true, false);
        relativeLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(relativeLayout.getContext(), R.color.__res_0x7f060261));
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
