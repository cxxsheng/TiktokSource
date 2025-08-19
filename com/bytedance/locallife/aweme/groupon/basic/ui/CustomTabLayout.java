package com.bytedance.locallife.aweme.groupon.basic.ui;

import X.C0BFX;
import X.C0XNL;
import X.C1000490c28;
import X.C1007360cDD;
import X.C1012640cLj;
import X.C547560LSt;
import X.C972830bJW;
import X.C974970bMy;
import X.C983660baz;
import X.C983940bbR;
import X.C984050bbc;
import X.C990910bmg;
import X.C996820bwD;
import X.InterfaceC983930bbQ;
import X.InterfaceC990920bmh;
import X.RunnableC990880bmd;
import Y.AUListenerS208S0100000_23;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.basic.ui.CustomTabLayout;
import com.bytedance.locallife.aweme.groupon.basic.ui.NestedHorizontalScrollView;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.GrouponRedDotStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabConfig;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.model.TabIconInfo;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class CustomTabLayout extends FrameLayout {
    public static final /* synthetic */ int C = 0;
    public InterfaceC983930bbQ A;
    public Integer B;
    public final View a;
    public final FrameLayout b;
    public final LinearLayout c;
    public final View d;
    public final NestedHorizontalScrollView e;
    public final LinearLayout f;
    public final View g;
    public InterfaceC990920bmh h;
    public final View i;
    public final float j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f7919m;
    public boolean n;
    public Float o;
    public final List<C990910bmg> p;
    public final List<C990910bmg> q;
    public final List<C990910bmg> r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public C990910bmg f7920t;
    public boolean u;
    public boolean v;
    public float w;
    public float x;
    public float y;
    public float z;

    private final int getScreenWidth() {
        if (C1000490c28.LIZLLL()) {
            if (NearbyUtils.LIZIZ()) {
                return C1007360cDD.LIZLLL();
            }
            return C1007360cDD.LIZ()[0];
        }
        return UIUtils.getScreenWidth(getContext());
    }

    public final void LJIIJ() {
        int screenWidth;
        Float f = this.o;
        if (f != null) {
            float fFloatValue = f.floatValue();
            if (C1000490c28.LIZLLL()) {
                screenWidth = (int) ((getScreenWidth() - fFloatValue) / 2);
            } else {
                screenWidth = 0;
            }
            View view = this.i;
            if (view != null) {
                C996820bwD.LIZLLL(view, screenWidth);
            }
            View view2 = this.i;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public final List<C990910bmg> getVisibleItem() {
        int width;
        int scrollX;
        if (this.n) {
            List<C990910bmg> list = this.p;
            ArrayList arrayList = new ArrayList();
            for (C990910bmg c990910bmg : list) {
                C990910bmg c990910bmg2 = c990910bmg;
                NestedHorizontalScrollView nestedHorizontalScrollView = this.e;
                if (nestedHorizontalScrollView != null) {
                    width = nestedHorizontalScrollView.getWidth();
                } else {
                    width = 0;
                }
                NestedHorizontalScrollView nestedHorizontalScrollView2 = this.e;
                if (nestedHorizontalScrollView2 != null) {
                    scrollX = nestedHorizontalScrollView2.getScrollX();
                } else {
                    scrollX = 0;
                }
                if (c990910bmg2.LIZ.getY() > scrollX || c990910bmg2.LIZ.getX() < width + scrollX) {
                    arrayList.add(c990910bmg);
                }
            }
            return arrayList;
        }
        return this.p;
    }

    public final void setTabSelectedListener(InterfaceC990920bmh interfaceC990920bmh) {
        this.h = interfaceC990920bmh;
    }

    public static int LIZIZ(int i) {
        return MathKt__MathJVMKt.roundToInt(i * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().scaledDensity);
    }

    public final void LJIIIIZZ(int i) {
        C990910bmg c990910bmg;
        C990910bmg c990910bmg2 = this.f7920t;
        if ((c990910bmg2 != null && c990910bmg2.LIZLLL == i) || (c990910bmg = (C990910bmg) CollectionsKt___CollectionsKt.getOrNull(this.p, i)) == null) {
            return;
        }
        LJII(this.f7920t, c990910bmg, false);
    }

    public static View LIZLLL(View layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.rz__res_0x7f0a76b9);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.rz_);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() == 0) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        }
        return layout;
    }

    public final View LJ(int i) {
        Object next;
        View view;
        Iterator it = ((ArrayList) this.p).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C990910bmg) next).LIZIZ.LIZJ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C990910bmg c990910bmg = (C990910bmg) next;
        if (c990910bmg == null || (view = c990910bmg.LIZ) == null) {
            return null;
        }
        return LIZLLL(view);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.ui.CustomTabLayout", "com_bytedance_locallife_aweme_groupon_basic_ui_CustomTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJJI(C990910bmg c990910bmg) {
        View view;
        DuxTextView duxTextView;
        ViewGroup.LayoutParams layoutParams = null;
        if (c990910bmg != null) {
            view = c990910bmg.LIZ;
            if (view != null && (duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rz_)) != null) {
                duxTextView.setTypeface(C1012640cLj.LIZ(getContext()));
                duxTextView.setTextSize(16.0f);
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            }
        } else {
            view = null;
        }
        if (!this.n) {
            if (view != null) {
                layoutParams = view.getLayoutParams();
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                if (!TextUtils.isEmpty(c990910bmg.LIZIZ.LIZ)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.leftMargin = 0;
                    marginLayoutParams.rightMargin = 0;
                }
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                }
            }
        }
    }

    public final void LJIILIIL(C990910bmg c990910bmg) {
        View view;
        DuxTextView duxTextView;
        ViewGroup.LayoutParams layoutParams = null;
        if (c990910bmg != null) {
            view = c990910bmg.LIZ;
            if (view != null && (duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rz_)) != null) {
                duxTextView.setTypeface(Typeface.defaultFromStyle(0));
                duxTextView.setTextSize(15.0f);
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6161823"));
            }
        } else {
            view = null;
        }
        if (!this.n) {
            if (view != null) {
                layoutParams = view.getLayoutParams();
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                if (!TextUtils.isEmpty(c990910bmg.LIZIZ.LIZ)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.leftMargin = (int) UIUtils.dip2Px(getContext(), c990910bmg.LIZIZ.LIZ.length());
                    marginLayoutParams.rightMargin = (int) UIUtils.dip2Px(getContext(), c990910bmg.LIZIZ.LIZ.length());
                }
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        float width;
        float width2;
        InterfaceC990920bmh interfaceC990920bmh;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        float scrollX = 0.0f;
        if (action != 1 && action != 3) {
            if (action == 2) {
                if (ev.getX() - this.w < 0.0f) {
                    this.u = true;
                } else if (ev.getX() - this.w > 0.0f) {
                    this.v = true;
                }
            } else if (action == 0) {
                this.u = false;
                this.v = false;
                this.w = ev.getX();
                NestedHorizontalScrollView nestedHorizontalScrollView = this.e;
                if (nestedHorizontalScrollView != null) {
                    scrollX = nestedHorizontalScrollView.getScrollX();
                }
                this.x = scrollX;
            }
        } else if (this.u || this.v) {
            if (this.n) {
                NestedHorizontalScrollView nestedHorizontalScrollView2 = this.e;
                if (nestedHorizontalScrollView2 != null) {
                    width = nestedHorizontalScrollView2.getWidth();
                } else {
                    width = 0.0f;
                }
                LinearLayout linearLayout = this.f;
                if (linearLayout != null) {
                    width2 = linearLayout.getWidth();
                } else {
                    width2 = 0.0f;
                }
                if (this.x < width2 - width && (interfaceC990920bmh = this.h) != null) {
                    interfaceC990920bmh.LIZLLL(this.u, this.v);
                }
                List<C990910bmg> visibleItem = getVisibleItem();
                if (visibleItem != null) {
                    for (C990910bmg c990910bmg : visibleItem) {
                        InterfaceC990920bmh interfaceC990920bmh2 = this.h;
                        if (interfaceC990920bmh2 != null) {
                            interfaceC990920bmh2.LJ(c990910bmg);
                        }
                    }
                }
            }
            this.u = false;
            this.v = false;
            this.x = 0.0f;
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void LJIIL(float f) {
        int i;
        int i2;
        float f2;
        int i3;
        int i4;
        C990910bmg c990910bmg;
        float f3;
        this.s = f;
        int size = ((ArrayList) this.p).size();
        int i5 = 0;
        boolean z = false;
        for (C990910bmg c990910bmg2 : this.p) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C990910bmg c990910bmg3 = c990910bmg2;
            View view = c990910bmg3.LIZ;
            float f4 = c990910bmg3.LIZJ;
            if (i5 == 0) {
                if (this.n) {
                    f3 = this.j;
                } else {
                    f3 = ((int) this.k) + (this.l / 2.0f);
                }
                view.setPadding((int) f3, (int) UIUtils.dip2Px(getContext(), 5.0f), (int) (this.l / 2.0f), (int) UIUtils.dip2Px(getContext(), 4.0f));
            } else if (i5 == size - 1) {
                int i7 = (int) (this.l / 2.0f);
                int iDip2Px = (int) UIUtils.dip2Px(getContext(), 5.0f);
                if (this.n) {
                    i3 = (int) this.j;
                } else {
                    i3 = ((int) this.k) + ((int) (this.l / 2.0f));
                }
                view.setPadding(i7, iDip2Px, i3, (int) UIUtils.dip2Px(getContext(), 5.0f));
            } else {
                view.setPadding((int) (this.l / 2.0f), (int) UIUtils.dip2Px(getContext(), 5.0f), (int) (this.l / 2.0f), (int) UIUtils.dip2Px(getContext(), 4.0f));
            }
            float paddingLeft = f4 + view.getPaddingLeft() + view.getPaddingRight();
            if (this.n) {
                i4 = -2;
            } else {
                i4 = (int) paddingLeft;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, LIZIZ(30));
            layoutParams.gravity = 16;
            if (z || c990910bmg3.LIZIZ.LIZLLL) {
                if (c990910bmg3.LIZIZ.LIZLLL) {
                    this.z = paddingLeft;
                }
                z = true;
            } else {
                this.y += paddingLeft;
            }
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                linearLayout.addView(view, layoutParams);
            }
            int i8 = c990910bmg3.LIZIZ.LIZJ;
            Integer num = this.B;
            if (num != null && i8 == num.intValue()) {
                LJII(this.f7920t, c990910bmg3, false);
            } else if (this.B == null && i5 == 0 && (c990910bmg = this.f7920t) == null) {
                LJII(c990910bmg, c990910bmg3, false);
            } else {
                LJIILIIL(c990910bmg3);
            }
            i5 = i6;
        }
        int size2 = ((ArrayList) this.p).size();
        int i9 = 0;
        for (C990910bmg c990910bmg4 : this.q) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C990910bmg c990910bmg5 = c990910bmg4;
            View view2 = c990910bmg5.LIZ;
            float f5 = c990910bmg5.LIZJ;
            if (i9 == 0) {
                if (this.n) {
                    f2 = this.j;
                } else {
                    f2 = ((int) this.k) + (this.l / 2.0f);
                }
                view2.setPadding((int) f2, (int) UIUtils.dip2Px(getContext(), 5.0f), (int) (this.l / 2.0f), (int) UIUtils.dip2Px(getContext(), 4.0f));
            } else if (i9 == size2 - 1) {
                int i11 = (int) (this.l / 2.0f);
                int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 5.0f);
                if (this.n) {
                    i = (int) this.j;
                } else {
                    i = ((int) this.k) + ((int) (this.l / 2.0f));
                }
                view2.setPadding(i11, iDip2Px2, i, (int) UIUtils.dip2Px(getContext(), 5.0f));
            } else {
                view2.setPadding((int) (this.l / 2.0f), (int) UIUtils.dip2Px(getContext(), 5.0f), (int) (this.l / 2.0f), (int) UIUtils.dip2Px(getContext(), 4.0f));
            }
            float paddingLeft2 = f5 + view2.getPaddingLeft() + view2.getPaddingRight();
            if (this.n) {
                i2 = -2;
            } else {
                i2 = (int) paddingLeft2;
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i2, LIZIZ(30));
            layoutParams2.gravity = 16;
            LinearLayout linearLayout2 = this.c;
            if (linearLayout2 != null) {
                linearLayout2.addView(view2, layoutParams2);
            }
            i9 = i10;
        }
        NestedHorizontalScrollView nestedHorizontalScrollView = this.e;
        if (nestedHorizontalScrollView != null) {
            TimonTransmit.android_view_View_post(nestedHorizontalScrollView, new Runnable() { // from class: X.0bme
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<C990910bmg> visibleItem = this.a.getVisibleItem();
                    CustomTabLayout customTabLayout = this.a;
                    for (C990910bmg c990910bmg6 : visibleItem) {
                        InterfaceC990920bmh interfaceC990920bmh = customTabLayout.h;
                        if (interfaceC990920bmh != null) {
                            interfaceC990920bmh.LJ(c990910bmg6);
                        }
                    }
                }
            });
        }
        NestedHorizontalScrollView nestedHorizontalScrollView2 = this.e;
        if (nestedHorizontalScrollView2 != null) {
            nestedHorizontalScrollView2.requestLayout();
        }
    }

    public static void LJI(GrouponRedDotStruct grouponRedDotStruct, View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r0g);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        C996820bwD.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (grouponRedDotStruct != null) {
            grouponRedDotStruct.setShowing(false);
        }
    }

    public static float LIZ(View view, C983660baz c983660baz) {
        int iMeasureText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rz__res_0x7f0a76b9);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rz_);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width > 0) {
            iMeasureText = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width;
        } else {
            iMeasureText = (int) textView.getPaint().measureText(c983660baz.LIZ);
        }
        return iMeasureText;
    }

    public static void LJFF(GrouponRedDotStruct grouponRedDotStruct, View view) {
        if (grouponRedDotStruct == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r0g);
        if (grouponRedDotStruct.isShowing() && !grouponRedDotStruct.getDotHasClick()) {
            grouponRedDotStruct.setDotHasClick(true);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            LJI(grouponRedDotStruct, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            FrequencyInfo frequencyData = grouponRedDotStruct.getFrequencyData();
            if (frequencyData != null) {
                C984050bbc.LIZ(frequencyData, ImpressionData.Type.CLICK);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTabLayout(Context context, AttributeSet attributeSet) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LinearLayout linearLayout;
        NestedHorizontalScrollView nestedHorizontalScrollView;
        LinearLayout linearLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        List<FeedTabInfo> listLJFF;
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLJ;
        FeedTabConfig feedTabConfig;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = UIUtils.dip2Px(context, 14.0f);
        this.k = UIUtils.dip2Px(context, 8.0f);
        this.l = UIUtils.dip2Px(context, 26.0f);
        this.f7919m = UIUtils.dip2Px(context, 20.0f);
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = new ArrayList();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2674, this, true);
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zts);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.is9);
        } else {
            frameLayout = null;
        }
        this.b = frameLayout;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.is_);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.itb);
        } else {
            linearLayout = null;
        }
        this.c = linearLayout;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            nestedHorizontalScrollView = (NestedHorizontalScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sxi);
        } else {
            nestedHorizontalScrollView = null;
        }
        this.e = nestedHorizontalScrollView;
        if (nestedHorizontalScrollView != null) {
            nestedHorizontalScrollView.setOnScrollListener(new C0BFX() { // from class: X.0bmc
                @Override // X.C0BFX
                public final void LIZ(MotionEvent e2) {
                    Intrinsics.checkNotNullParameter(e2, "e2");
                }

                @Override // X.C0BFX
                public final void LIZIZ(MotionEvent e2) {
                    Intrinsics.checkNotNullParameter(e2, "e2");
                }

                @Override // X.C0BFX
                public final void onSingleTapUp(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // X.C0BFX
                public final void onScrollChanged(int i, int i2, int i3, int i4) {
                    int width;
                    int height;
                    int width2;
                    int height2;
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onScrollChanged left: ");
                    sb.append(i);
                    sb.append(",fixedViewMarginLeft:");
                    sb.append(this.LIZ.y);
                    log.d("CustomTabLayout", StringBuilderCache.release(sb));
                    float f = i;
                    CustomTabLayout customTabLayout = this.LIZ;
                    if (f > customTabLayout.y) {
                        NestedHorizontalScrollView nestedHorizontalScrollView2 = customTabLayout.e;
                        if (nestedHorizontalScrollView2 != null) {
                            CustomTabLayout customTabLayout2 = this.LIZ;
                            int i5 = ((int) customTabLayout2.z) + ((int) customTabLayout2.k);
                            NestedHorizontalScrollView nestedHorizontalScrollView3 = customTabLayout2.e;
                            if (nestedHorizontalScrollView3 != null) {
                                width2 = nestedHorizontalScrollView3.getWidth();
                            } else {
                                width2 = 0;
                            }
                            NestedHorizontalScrollView nestedHorizontalScrollView4 = this.LIZ.e;
                            if (nestedHorizontalScrollView4 != null) {
                                height2 = nestedHorizontalScrollView4.getHeight();
                            } else {
                                height2 = 0;
                            }
                            nestedHorizontalScrollView2.setClipBounds(new Rect(i5, 0, width2, height2));
                        }
                        FrameLayout frameLayout2 = this.LIZ.b;
                        if (frameLayout2 != null) {
                            C996820bwD.LJI(frameLayout2);
                        }
                    } else {
                        NestedHorizontalScrollView nestedHorizontalScrollView5 = customTabLayout.e;
                        if (nestedHorizontalScrollView5 != null) {
                            NestedHorizontalScrollView nestedHorizontalScrollView6 = this.LIZ.e;
                            if (nestedHorizontalScrollView6 != null) {
                                width = nestedHorizontalScrollView6.getWidth();
                            } else {
                                width = 0;
                            }
                            NestedHorizontalScrollView nestedHorizontalScrollView7 = this.LIZ.e;
                            if (nestedHorizontalScrollView7 != null) {
                                height = nestedHorizontalScrollView7.getHeight();
                            } else {
                                height = 0;
                            }
                            nestedHorizontalScrollView5.setClipBounds(new Rect(0, 0, width, height));
                        }
                        FrameLayout frameLayout3 = this.LIZ.b;
                        if (frameLayout3 != null) {
                            C996820bwD.LJFF(frameLayout3);
                        }
                    }
                    InterfaceC983930bbQ interfaceC983930bbQ = this.LIZ.A;
                    if (interfaceC983930bbQ != null) {
                        interfaceC983930bbQ.LJIIIIZZ();
                    }
                }
            });
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wy__res_0x7f0a9618);
        } else {
            linearLayout2 = null;
        }
        this.f = linearLayout2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wy4);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C983940bbR c983940bbR = NearbyC2MultiTabOptExperiment.LIZ;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
        if (NearbyC2MultiTabOptExperiment.LJ(nearbyPageType)) {
            C972830bJW<NearbyC2FeedCacheManager> c972830bJW = NearbyC2FeedCacheManager.LJIJ;
            NearbyC2FeedCacheManager nearbyC2FeedCacheManagerLIZ = C974970bMy.LIZ(nearbyPageType);
            if ((nearbyC2FeedCacheManagerLIZ != null && (nearbyC2FeedDataLJ = nearbyC2FeedCacheManagerLIZ.LJ(false)) != null && (feedTabConfig = nearbyC2FeedDataLJ.getFeedTabConfig()) != null && (listLJFF = feedTabConfig.getTabInfoList()) != null) || (listLJFF = NearbyC2MultiTabOptExperiment.LIZJ().LJFF()) != null || (listLJFF = NearbyC2MultiTabOptExperiment.LIZIZ) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
                for (FeedTabInfo feedTabInfo : listLJFF) {
                    String tabName = feedTabInfo.getTabName();
                    if (tabName == null) {
                        tabName = "";
                    }
                    arrayList.add(new C983660baz(tabName, feedTabInfo.getTabIcon(), feedTabInfo.getTabId(), feedTabInfo.isFixed(), feedTabInfo.getRedDot(), feedTabInfo.getBottomBar(), true));
                }
                LJIIIZ(arrayList, null, null);
                CrashlyticsWrapper.log("CustomTabLayout", " NearbyC2MultiTab preload item list");
            }
        }
    }

    public final View LIZJ(C983660baz c983660baz, boolean z) {
        UrlStruct image;
        List<String> urlListImpl;
        int iIntValue;
        int iIntValue2;
        List<C990910bmg> list;
        if (z && (list = this.r) != null) {
            for (C990910bmg c990910bmg : list) {
                if (Intrinsics.areEqual(c990910bmg.LIZIZ, c983660baz)) {
                    View view = c990910bmg.LIZ;
                    if (view instanceof FrameLayout) {
                        LJIIJJI(c990910bmg);
                        return view;
                    }
                }
            }
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2673, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        final DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rz_);
        if (duxTextView != null) {
            duxTextView.setTypeface(Typeface.defaultFromStyle(0));
            duxTextView.setText(c983660baz.LIZ);
        }
        GrouponRedDotStruct grouponRedDotStruct = c983660baz.LJ;
        if (grouponRedDotStruct != null && !C547560LSt.LIZLLL(Boolean.valueOf(grouponRedDotStruct.getDotHasClick()), false)) {
            GrouponRedDotStruct grouponRedDotStruct2 = c983660baz.LJ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.r0g);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C996820bwD.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            if (grouponRedDotStruct2 != null) {
                grouponRedDotStruct2.setShowing(true);
                FrequencyInfo frequencyData = grouponRedDotStruct2.getFrequencyData();
                if (frequencyData != null) {
                    C984050bbc.LIZ(frequencyData, ImpressionData.Type.EXPOSE);
                }
            }
        } else {
            LJI(c983660baz.LJ, viewInflate);
        }
        TabIconInfo tabIconInfo = c983660baz.LIZIZ;
        if (tabIconInfo != null && (image = tabIconInfo.getImage()) != null && (urlListImpl = image.getUrlListImpl()) != null && c983660baz.LIZIZ.isValid()) {
            final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rz__res_0x7f0a76b9);
            Integer width = c983660baz.LIZIZ.getWidth();
            if (width != null) {
                iIntValue = width.intValue();
            } else {
                iIntValue = 0;
            }
            Integer height = c983660baz.LIZIZ.getHeight();
            if (height != null) {
                iIntValue2 = height.intValue();
            } else {
                iIntValue2 = 0;
            }
            if (iIntValue > 0 || iIntValue2 > 0) {
                smartImageView.setVisibility(0);
                ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                layoutParams.height = LIZIZ(iIntValue2);
                layoutParams.width = LIZIZ(iIntValue);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlListImpl));
                lightenImageRequestBuilderLoad.callerId("groupon_multi_tab");
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.05Po
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view2, Throwable th) {
                        smartImageView.setVisibility(8);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                        duxTextView.setVisibility(8);
                    }
                });
                return viewInflate;
            }
        }
        return viewInflate;
    }

    public final void LJII(C990910bmg c990910bmg, final C990910bmg selectedInfo, boolean z) {
        float width;
        float width2;
        Number numberValueOf;
        int scrollX;
        C983660baz c983660baz;
        Intrinsics.checkNotNullParameter(selectedInfo, "selectedInfo");
        LJIILIIL(c990910bmg);
        InterfaceC990920bmh interfaceC990920bmh = this.h;
        if (interfaceC990920bmh != null) {
            interfaceC990920bmh.LIZJ(selectedInfo);
        }
        if (this.n) {
            NestedHorizontalScrollView nestedHorizontalScrollView = this.e;
            float f = 0.0f;
            if (nestedHorizontalScrollView != null) {
                width = nestedHorizontalScrollView.getWidth();
            } else {
                width = 0.0f;
            }
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                width2 = linearLayout.getWidth();
            } else {
                width2 = 0.0f;
            }
            float f2 = (width2 - width) + this.z;
            float x = (selectedInfo.LIZ.getX() + (selectedInfo.LIZ.getWidth() / 2.0f)) - (width / 2.0f);
            if (c990910bmg != null && (c983660baz = c990910bmg.LIZIZ) != null && c983660baz.LIZLLL) {
                f = -this.z;
            }
            float f3 = x + f;
            if (f3 <= 0) {
                numberValueOf = 0;
            } else if (f3 >= f2) {
                numberValueOf = Float.valueOf(f2);
            } else {
                numberValueOf = Float.valueOf(f3);
            }
            NestedHorizontalScrollView nestedHorizontalScrollView2 = this.e;
            if (nestedHorizontalScrollView2 != null) {
                scrollX = nestedHorizontalScrollView2.getScrollX();
            } else {
                scrollX = 0;
            }
            if (!Intrinsics.areEqual(numberValueOf, Integer.valueOf(scrollX))) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(scrollX, numberValueOf.intValue());
                valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0100000_23(this, 0));
                valueAnimatorOfInt.start();
            }
            NestedHorizontalScrollView nestedHorizontalScrollView3 = this.e;
            if (nestedHorizontalScrollView3 != null) {
                TimonTransmit.android_view_View_post(nestedHorizontalScrollView3, new Runnable() { // from class: X.0bmf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CustomTabLayout customTabLayout = this.a;
                        C990910bmg c990910bmg2 = selectedInfo;
                        View view = customTabLayout.a;
                        if (view != null) {
                            TimonTransmit.android_view_View_post(view, new RunnableC990880bmd(customTabLayout, c990910bmg2));
                        }
                    }
                });
            }
        } else {
            View view = this.a;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new RunnableC990880bmd(this, selectedInfo));
            }
        }
        this.f7920t = selectedInfo;
        LJIIJJI(selectedInfo);
        for (C990910bmg c990910bmg2 : this.q) {
            if (c990910bmg2.LIZIZ.LIZJ == selectedInfo.LIZIZ.LIZJ) {
                LJIIJJI(c990910bmg2);
                View view2 = this.d;
                if (view2 != null) {
                    C996820bwD.LJI(view2);
                }
            } else {
                LJIILIIL(c990910bmg2);
                View view3 = this.d;
                if (view3 != null) {
                    C996820bwD.LJFF(view3);
                }
            }
        }
        InterfaceC990920bmh interfaceC990920bmh2 = this.h;
        if (interfaceC990920bmh2 != null) {
            interfaceC990920bmh2.LIZIZ(c990910bmg, selectedInfo, z);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
    
        r7 = r13.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r7.hasNext() == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        r6 = r7.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r6.LIZJ != com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab.RECOMMEND.getTabId()) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        r6 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        if (r6 == null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
    
        r6.LIZLLL = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0109, code lost:
    
        r6 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(java.util.List<X.C983660baz> r13, X.InterfaceC983930bbQ r14, java.lang.Integer r15) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.basic.ui.CustomTabLayout.LJIIIZ(java.util.List, X.0bbQ, java.lang.Integer):void");
    }
}
