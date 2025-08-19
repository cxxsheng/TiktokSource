package com.ss.android.ugc.aweme.discover.widget;

import X.C05NV;
import X.C0XNL;
import X.C0YN2;
import X.C14HI;
import X.C850710XIs;
import X.C860140Xhx;
import X.C860380XiL;
import Y.ACListenerS16S0200000_2;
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
import com.ss.android.ugc.aweme.search.view.SearchRoundImageView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes15.dex */
public class SearchNewFlexLayout extends FlexboxLayout {
    public final List<Object> r;
    public SearchFlexLayoutConfig s;

    /* renamed from: t, reason: collision with root package name */
    public View f9557t;
    public C05NV u;

    public final C05NV getSearchFlexItem() {
        return this.u;
    }

    private final int getMaxShowCount() {
        SearchFlexLayoutConfig searchFlexLayoutConfig = this.s;
        if (searchFlexLayoutConfig.LJ == SearchFlexLayoutConfig.Style.GRIDS) {
            return getColumnNum() * LJIIL(((ArrayList) this.r).size(), getColumnNum());
        }
        Iterator<T> it = searchFlexLayoutConfig.LJI.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) ((Pair) it.next()).getFirst()).intValue();
        }
        return iIntValue;
    }

    private final int getColumnNum() {
        int size = ((ArrayList) this.r).size();
        SearchFlexLayoutConfig searchFlexLayoutConfig = this.s;
        if (size < searchFlexLayoutConfig.LIZIZ) {
            return ((ArrayList) this.r).size();
        }
        if (searchFlexLayoutConfig.LIZ) {
            int size2 = ((ArrayList) this.r).size();
            int i = this.s.LIZIZ;
            if (size2 <= i * i && ((float) Math.sqrt(((ArrayList) this.r).size())) == ((float) Math.floor((float) Math.sqrt(((ArrayList) this.r).size())))) {
                return (int) Math.sqrt(((ArrayList) this.r).size());
            }
        }
        return this.s.LIZIZ;
    }

    public final void setConfig(SearchFlexLayoutConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.s = config;
    }

    public final void setContainer(View container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.f9557t = container;
    }

    public final void setSearchFlexItem(C05NV c05nv) {
        Intrinsics.checkNotNullParameter(c05nv, "<set-?>");
        this.u = c05nv;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchNewFlexLayout", "com_ss_android_ugc_aweme_discover_widget_SearchNewFlexLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJJI(Collection<? extends Object> dataList) {
        int iLIZIZ;
        int i;
        float f;
        int size;
        int size2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ((ArrayList) this.r).clear();
        ((ArrayList) this.r).addAll(dataList);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        SearchFlexLayoutConfig searchFlexLayoutConfig = this.s;
        if (searchFlexLayoutConfig.LJ != SearchFlexLayoutConfig.Style.GRIDS) {
            searchFlexLayoutConfig.getClass();
        }
        setFlexDirection(0);
        setJustifyContent(0);
        setAlignContent(3);
        int i2 = 1;
        setFlexWrap(1);
        if (((ArrayList) this.r).size() >= 1) {
            if (C860380XiL.LIZ()) {
                iLIZIZ = C860380XiL.LIZJ();
            } else {
                iLIZIZ = C14HI.LIZIZ(getContext(), null, null);
            }
            if (C860140Xhx.LIZ()) {
                i = 24;
            } else {
                i = 16;
            }
            float f2 = 2;
            int iLIZIZ2 = (int) (iLIZIZ - (C850710XIs.LIZIZ(i) * f2));
            float fLIZ = C850710XIs.LIZ(this.s.LIZLLL);
            if (((ArrayList) this.r).size() == 1) {
                int i3 = (int) ((iLIZIZ2 - fLIZ) / f2);
                LJIILIIL(i3, fLIZ);
                View viewLIZ = this.u.LIZ(0);
                viewLIZ.setTag(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS16S0200000_2(this, viewLIZ, 441));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, new FlexboxLayout.LayoutParams(i3, i3));
                Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.view.SearchRoundImageView");
                ((SearchRoundImageView) viewLIZ).LJIILIIL(this.s.LJII, true, true, true, true);
                addView(viewLIZ);
                return;
            }
            float f3 = iLIZIZ2;
            if (((ArrayList) this.r).size() == 2) {
                f = (f3 - fLIZ) / f2;
            } else {
                f = (f3 - ((r1 - 1) * fLIZ)) / this.s.LIZIZ;
            }
            LJIILIIL(f, fLIZ);
            int columnNum = getColumnNum();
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
            int i4 = 0;
            while (i4 < size) {
                View viewLIZ2 = this.u.LIZ(i4);
                viewLIZ2.setTag(Integer.valueOf(i4));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ2, new ACListenerS16S0200000_2(this, viewLIZ2, 440));
                int i5 = (int) f;
                FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(i5, i5);
                if (i4 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i4 == columnNum - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i4 == (LJIIL(((ArrayList) this.r).size(), columnNum) - i2) * columnNum) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i6 = size - 1;
                if (i4 == i6) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                int i7 = size % columnNum;
                if (i7 != 0 && i4 == size - (i7 + 1)) {
                    z4 = true;
                }
                Intrinsics.checkNotNull(viewLIZ2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.view.SearchRoundImageView");
                SearchRoundImageView searchRoundImageView = (SearchRoundImageView) viewLIZ2;
                searchRoundImageView.LJIILIIL(this.s.LJII, z, z2, z4, z3);
                if (i4 % columnNum != 0) {
                    layoutParams.setMarginStart((int) fLIZ);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchRoundImageView, layoutParams);
                SearchFlexLayoutConfig searchFlexLayoutConfig2 = this.s;
                if (searchFlexLayoutConfig2.LJFF && i4 == i6 && size2 > 0) {
                    boolean z5 = false;
                    C0YN2.LJIIJ(viewLIZ2, searchFlexLayoutConfig2.LJII, false, false, true, false);
                    if (this.s.LIZJ && z2) {
                        z5 = true;
                    }
                    FrameLayout frameLayout = new FrameLayout(getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, viewLIZ2.getLayoutParams());
                    FlexboxLayout.LayoutParams layoutParams2 = new FlexboxLayout.LayoutParams(viewLIZ2.getLayoutParams());
                    ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = 0;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
                    layoutParams2.setMarginStart(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ2, layoutParams2);
                    frameLayout.addView(viewLIZ2);
                    RelativeLayout relativeLayout = new RelativeLayout(frameLayout.getContext());
                    C0YN2.LJIIJ(relativeLayout, this.s.LJII, false, z5, true, false);
                    relativeLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(relativeLayout.getContext(), R.color.__res_0x7f061883));
                    TextView textView = new TextView(relativeLayout.getContext());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('+');
                    sb.append(size2);
                    textView.setText(StringBuilderCache.release(sb));
                    textView.setTextSize(20.0f);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.white));
                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams3.addRule(13);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
                    relativeLayout.addView(textView);
                    frameLayout.addView(relativeLayout);
                    addView(frameLayout);
                } else {
                    addView(viewLIZ2);
                }
                i4++;
                i2 = 1;
            }
        }
    }

    public SearchNewFlexLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = new ArrayList();
        this.s = new SearchFlexLayoutConfig();
        this.f9557t = this;
        this.u = new C05NV() { // from class: X.0XzX
            @Override // X.C05NV
            public final void LIZIZ(int i, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // X.C05NV
            public final View LIZ(int i) {
                return new View(this.LIZ.getContext());
            }
        };
    }

    public final int LJIIL(int i, int i2) {
        if (this.s.LIZJ) {
            i2 = RangesKt___RangesKt.coerceAtMost(i / i2, i2);
        } else {
            int i3 = (i + (i2 - 1)) / i2;
            if (i3 <= i2) {
                i2 = i3;
            }
        }
        int i4 = this.s.LJIIIIZZ;
        if (i4 != -1) {
            return RangesKt___RangesKt.coerceAtMost(i2, i4);
        }
        return i2;
    }

    public final void LJIILIIL(float f, float f2) {
        int columnNum = getColumnNum();
        ViewGroup.LayoutParams layoutParams = this.f9557t.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) ((columnNum * f) + ((columnNum - 1) * f2));
        }
        int iLJIIL = LJIIL(((ArrayList) this.r).size(), columnNum);
        ViewGroup.LayoutParams layoutParams2 = this.f9557t.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = (int) ((f * iLJIIL) + ((iLJIIL - 1) * f2));
        }
        requestLayout();
    }
}
