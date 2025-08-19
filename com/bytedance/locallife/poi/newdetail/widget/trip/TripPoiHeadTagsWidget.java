package com.bytedance.locallife.poi.newdetail.widget.trip;

import X.C028N;
import X.C09FK;
import X.C0XNL;
import X.C1345910l1G;
import X.C1918330zuW;
import X.C20645515jm;
import X.C20645815jp;
import X.C20646115js;
import X.C305480BrT;
import X.C835750Wji;
import X.InterfaceC20645715jo;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS54S0200000_42;
import Y.ASListenerS14S0200000_42;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.experiment.PoiBigFontExperiment;
import com.bytedance.locallife.poi.utils.PoiSaaSUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes38.dex */
public final class TripPoiHeadTagsWidget extends LinearLayout {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean a;
    public final Paint b;
    public final LinearLayout c;
    public final RecyclerView d;
    public final C20645515jm e;
    public final DuxImageView f;
    public final View g;
    public final LinearLayout h;
    public final DuxTextView i;
    public final DuxTextView j;
    public final DuxTextView k;
    public final DuxImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final DuxImageView f8053m;
    public final SmartImageView n;
    public InterfaceC20645715jo o;
    public DuxImageView p;
    public final DuxImageView q;
    public final DuxImageView r;
    public final View s;

    /* renamed from: t, reason: collision with root package name */
    public final LinearLayout f8054t;
    public final LinearLayout u;
    public boolean v;
    public List<C20646115js> w;
    public int x;
    public int y;
    public String z;

    public final boolean getHeadImageTagOpt() {
        return this.B;
    }

    public final boolean getShowAlbumText() {
        return this.C;
    }

    private final int getCurrentWindowWidth() {
        int i = C1918330zuW.LIZJ;
        if (i == 0) {
            return C305480BrT.LIZJ();
        }
        return i;
    }

    public final void LIZIZ() {
        DuxImageView duxImageView = this.p;
        if (duxImageView != null && duxImageView.getVisibility() == 0) {
            setVideoMuteRes(true);
            if (this.a) {
                return;
            }
            HostServiceUtilsKt.LJJJJZ().LIZIZ("poi_repo", "poi_head_video_play_mute_status", true);
            InterfaceC20645715jo interfaceC20645715jo = this.o;
            if (interfaceC20645715jo != null) {
                interfaceC20645715jo.LJ(this.v, false);
            }
        }
    }

    public final void setHeadImageTagOpt(boolean z) {
        this.B = z;
    }

    public final void setShowAlbumText(boolean z) {
        this.C = z;
    }

    public final void setContainerBackground(int i) {
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            linearLayout.setBackgroundResource(i);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        List<C20646115js> list = this.w;
        if (list != null) {
            LIZJ(this.x, list);
        }
    }

    public final void setCurrentPictureIndex(int i) {
        DuxTextView duxTextView = this.j;
        if (duxTextView != null) {
            duxTextView.setText(String.valueOf(i + 1));
        }
    }

    public final void setCurrentTabIndex(int i) {
        C20645515jm c20645515jm = this.e;
        int i2 = c20645515jm.b;
        if (i2 != i) {
            c20645515jm.b = i;
            c20645515jm.notifyItemChanged(i2);
            c20645515jm.notifyItemChanged(c20645515jm.b);
            RecyclerView recyclerView = c20645515jm.a;
            if (recyclerView != null) {
                recyclerView.smoothScrollToPosition(i);
            }
        }
    }

    public final void setMuteViewVisible(boolean z) {
        if (z) {
            DuxImageView duxImageView = this.p;
            if (duxImageView != null) {
                duxImageView.setVisibility(0);
                return;
            }
            return;
        }
        DuxImageView duxImageView2 = this.p;
        if (duxImageView2 == null) {
            return;
        }
        duxImageView2.setVisibility(4);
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.trip.TripPoiHeadTagsWidget", "com_bytedance_locallife_poi_newdetail_widget_trip_TripPoiHeadTagsWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setVideoMuteRes(boolean z) {
        if (z) {
            Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082edb);
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "wrap(it).mutate()");
                DuxImageView duxImageView = this.p;
                if (duxImageView != null) {
                    duxImageView.setImageDrawable(drawableMutate);
                    return;
                }
                return;
            }
            return;
        }
        Drawable drawable2 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082ee6);
        if (drawable2 == null) {
            return;
        }
        DrawableCompat.wrap(drawable2);
        Drawable drawableMutate2 = drawable2.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate2, "wrap(it).mutate()");
        DuxImageView duxImageView2 = this.p;
        if (duxImageView2 == null) {
            return;
        }
        duxImageView2.setImageDrawable(drawableMutate2);
    }

    public final int LIZ(int i, String str) {
        if (str == null || str.length() == 0 || i <= 0) {
            return 0;
        }
        this.b.setTextSize(UIUtils.sp2px(getContext(), i) + 0.5f);
        return (int) this.b.measureText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripPoiHeadTagsWidget(Context context, AttributeSet attrs) {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.b = new Paint();
        C20645515jm c20645515jm = new C20645515jm();
        this.e = c20645515jm;
        setOrientation(1);
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2d3d, this);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._072_res_0x7f0ab0d2);
        this.c = linearLayout;
        if (linearLayout != null) {
            linearLayout.setBackground(C835750Wji.LIZ(new ALambdaS921S0100000_37(this, 273)));
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._075_res_0x7f0ab0d5);
        this.d = recyclerView;
        this.f = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._074_res_0x7f0ab0d4);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._073_res_0x7f0ab0d3);
        this.f8054t = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b_c_res_0x7f0a12fb);
        LinearLayout linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b_n_res_0x7f0a1306);
        this.u = linearLayout2;
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._07t_res_0x7f0ab0c9);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._07s_res_0x7f0ab0c8);
        this.i = duxTextView;
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._07w_res_0x7f0ab0cc);
        this.j = duxTextView2;
        DuxTextView duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._079_res_0x7f0ab0d9);
        this.k = duxTextView3;
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._07u_res_0x7f0ab0ca);
        this.l = duxImageView;
        this.f8053m = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e5e);
        this.n = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._076_res_0x7f0ab0d6);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4pu_res_0x7f0ac725);
        c20645515jm.a = recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(c20645515jm);
        }
        LinearLayout.LayoutParams layoutParams4 = null;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
            recyclerView.setOverScrollMode(2);
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            final Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(context2) { // from class: X.0BLV
                public final int a;

                {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    this.a = (int) UIUtils.dip2Px(context2, 2.0f);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int i;
                    C20645515jm c20645515jm2;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if ((adapter instanceof C20645515jm) && (c20645515jm2 = (C20645515jm) adapter) != null) {
                        i = c20645515jm2.b;
                    } else {
                        i = -1;
                    }
                    if (i >= 0 && i == parent.getChildAdapterPosition(view)) {
                        int i2 = this.a;
                        outRect.set(i2, 0, i2, 0);
                    } else {
                        outRect.set(0, 0, 0, 0);
                    }
                }
            });
        }
        this.q = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._07__res_0x7f0ab0db);
        this.r = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._07__res_0x7f0ab0da);
        if (PoiBigFontExperiment.LIZ()) {
            if (recyclerView != null) {
                layoutParams = recyclerView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 != null) {
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            if (recyclerView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams2);
            }
            if (linearLayout2 != null) {
                layoutParams3 = linearLayout2.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams4 = (LinearLayout.LayoutParams) layoutParams3) != null) {
                layoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams4);
            }
        }
        C09FK.LIZ(duxTextView, 10.0f);
        C09FK.LIZ(duxTextView2, 10.0f);
        C09FK.LIZ(duxTextView3, 10.0f);
        if (PoiSaaSUtils.LIZ() && duxImageView != null) {
            duxImageView.setVisibility(8);
        }
    }

    public final int LIZJ(int i, List list) {
        int iDip2Px;
        int i2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        String strRelease;
        int currentWindowWidth;
        ViewGroup.LayoutParams layoutParams3;
        int size = list.size();
        int iDip2Px2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 == this.e.b && ((C20646115js) list.get(i3)).LIZLLL() > 1) {
                if (((C20646115js) list.get(i3)).LJIIIIZZ < 1) {
                    ((C20646115js) list.get(i3)).LJIIIIZZ = 1;
                }
                C20646115js c20646115js = (C20646115js) list.get(i3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((C20646115js) list.get(i3)).LJ());
                sb.append(' ');
                sb.append(((C20646115js) list.get(i3)).LJIIIIZZ);
                sb.append('/');
                sb.append(((C20646115js) list.get(i3)).LIZLLL());
                c20646115js.LJII = StringBuilderCache.release(sb);
            } else {
                ((C20646115js) list.get(i3)).LJII = ((C20646115js) list.get(i3)).LJ();
            }
        }
        if (this.B) {
            if (this.C) {
                strRelease = C20645815jp.LIZ(R.string.__res_0x7f11687b);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(i);
                sb2.append('/');
                sb2.append(i);
                strRelease = StringBuilderCache.release(sb2);
            }
            float f = 16;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            String str = this.z;
            if (str != null && str.length() != 0) {
                currentWindowWidth = getCurrentWindowWidth() - this.y;
            } else {
                currentWindowWidth = (((getCurrentWindowWidth() - iRoundToInt) - iRoundToInt4) - iRoundToInt3) - iRoundToInt2;
            }
            int iMin = Math.min((currentWindowWidth - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - LIZ(10, strRelease), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CameraPositionSearchWaitTime.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            int iDip2Px3 = (int) UIUtils.dip2Px(getContext(), 6.0f);
            int size2 = list.size();
            while (iDip2Px2 < size2) {
                iDip2Px3 += LIZ(10, ((C20646115js) list.get(iDip2Px2)).LJII) + ((int) UIUtils.dip2Px(getContext(), 12.0f));
                iDip2Px2++;
            }
            iDip2Px = Math.min(iDip2Px3, iMin);
            RecyclerView recyclerView = this.d;
            if (recyclerView != null && (layoutParams3 = recyclerView.getLayoutParams()) != null) {
                layoutParams3.width = iDip2Px;
                RecyclerView recyclerView2 = this.d;
                if (recyclerView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, layoutParams3);
                }
            }
        } else {
            int currentWindowWidth2 = (getCurrentWindowWidth() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - ((int) UIUtils.dip2Px(getContext(), 108.0f));
            iDip2Px = (int) UIUtils.dip2Px(getContext(), 6.0f);
            if (this.a) {
                currentWindowWidth2 = (int) (((getCurrentWindowWidth() * 0.9d) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 112, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            int size3 = list.size();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i5 >= size3) {
                    break;
                }
                Integer numLJFF = ((C20646115js) list.get(i5)).LJFF();
                if (numLJFF != null && numLJFF.intValue() == 1) {
                    i2 = 12;
                } else {
                    Integer numLJFF2 = ((C20646115js) list.get(i5)).LJFF();
                    if (numLJFF2 != null && numLJFF2.intValue() == 0) {
                        i2 = 11;
                    } else {
                        i2 = 10;
                    }
                }
                iDip2Px += LIZ(i2, ((C20646115js) list.get(i5)).LJII) + ((int) UIUtils.dip2Px(getContext(), 12.0f));
                if (iDip2Px > currentWindowWidth2) {
                    RecyclerView recyclerView3 = this.d;
                    if (recyclerView3 != null && (layoutParams = recyclerView3.getLayoutParams()) != null) {
                        layoutParams.width = currentWindowWidth2;
                        RecyclerView recyclerView4 = this.d;
                        if (recyclerView4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView4, layoutParams);
                        }
                        return currentWindowWidth2;
                    }
                } else {
                    if (this.a) {
                        i4 = iDip2Px;
                    } else if (i5 >= 2) {
                        if (list.size() > 3) {
                            iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 20.0f);
                        }
                        int i6 = iDip2Px2 + iDip2Px;
                        if (i6 < currentWindowWidth2) {
                            iDip2Px = i6;
                        }
                        RecyclerView recyclerView5 = this.d;
                        if (recyclerView5 != null && (layoutParams2 = recyclerView5.getLayoutParams()) != null) {
                            layoutParams2.width = iDip2Px;
                            RecyclerView recyclerView6 = this.d;
                            if (recyclerView6 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView6, layoutParams2);
                                return iDip2Px;
                            }
                        }
                    }
                    i5++;
                }
            }
            return i4;
        }
        return iDip2Px;
    }

    public final void LJ(List<C20646115js> list, int i, InterfaceC20645715jo listener, boolean z) {
        LinearLayout linearLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.w = list;
        this.x = i;
        this.o = listener;
        if (!list.isEmpty()) {
            C20645515jm c20645515jm = this.e;
            c20645515jm.getClass();
            c20645515jm.c = list;
            c20645515jm.d = listener;
            this.e.notifyDataSetChanged();
            RecyclerView recyclerView = this.d;
            if (recyclerView != null) {
                recyclerView.addOnScrollListener(new ASListenerS14S0200000_42(this, listener, 9));
            }
            int iLIZJ = LIZJ(i, list);
            ViewGroup.LayoutParams layoutParams3 = null;
            if (this.a) {
                LinearLayout linearLayout2 = this.c;
                if (linearLayout2 != null) {
                    layoutParams = linearLayout2.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    if (layoutParams2 != null) {
                        layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 112, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iLIZJ + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                } else {
                    layoutParams2 = null;
                }
                LinearLayout linearLayout3 = this.c;
                if (linearLayout3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams2);
                }
            }
            if (list.size() > 4 && iLIZJ > 0 && z) {
                SmartImageView smartImageView = this.n;
                if (smartImageView != null) {
                    smartImageView.setVisibility(0);
                }
                SmartImageView smartImageView2 = this.n;
                if (smartImageView2 != null) {
                    layoutParams3 = smartImageView2.getLayoutParams();
                }
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams.leftMargin = iLIZJ - ((int) UIUtils.dip2Px(getContext(), 30.0f));
                    SmartImageView smartImageView3 = this.n;
                    if (smartImageView3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, marginLayoutParams);
                    }
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load("https://lf3-static.bytednsdoc.com/obj/eden-cn/nupenulogvbn/header/mask.png");
                lightenImageRequestBuilderLoad.with(getContext());
                lightenImageRequestBuilderLoad.into(this.n);
                lightenImageRequestBuilderLoad.display();
            }
        } else {
            RecyclerView recyclerView2 = this.d;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(8);
            }
            View view = this.g;
            if (view != null) {
                view.setVisibility(8);
            }
            DuxImageView duxImageView = this.f;
            if (duxImageView != null) {
                duxImageView.setVisibility(0);
            }
        }
        if (!PoiSaaSUtils.LIZ() && (linearLayout = this.h) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(listener, 1158));
        }
        if (this.C) {
            DuxTextView duxTextView = this.i;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
                return;
            }
            return;
        }
        DuxTextView duxTextView2 = this.j;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(0);
        }
        DuxTextView duxTextView3 = this.j;
        if (duxTextView3 != null) {
            duxTextView3.setText(ProfileManager.VERSION);
        }
        DuxTextView duxTextView4 = this.k;
        if (duxTextView4 != null) {
            duxTextView4.setVisibility(0);
        }
        DuxTextView duxTextView5 = this.k;
        if (duxTextView5 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('/');
        sb.append(i);
        duxTextView5.setText(StringBuilderCache.release(sb));
    }

    public final void LIZLLL(List<C20646115js> tags, int i, String str, InterfaceC20645715jo listener, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        LinearLayout.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        ViewGroup.LayoutParams layoutParams6;
        FrameLayout.LayoutParams layoutParams7;
        ViewGroup.LayoutParams layoutParams8;
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        LinearLayout.LayoutParams layoutParams9 = null;
        if (C028N.LIZ(str)) {
            this.z = str;
            this.y = (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 118, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + LIZ(12, str)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            DuxImageView duxImageView = this.r;
            if (duxImageView != null) {
                duxImageView.setVisibility(8);
            }
            this.p = this.q;
            View view = this.s;
            if (view != null) {
                view.setVisibility(8);
            }
            LinearLayout linearLayout = this.f8054t;
            if (linearLayout != null) {
                layoutParams6 = linearLayout.getLayoutParams();
            } else {
                layoutParams6 = null;
            }
            if (layoutParams6 instanceof FrameLayout.LayoutParams) {
                layoutParams7 = (FrameLayout.LayoutParams) layoutParams6;
            } else {
                layoutParams7 = null;
            }
            if (layoutParams7 != null) {
                layoutParams7.width = -2;
            }
            LinearLayout linearLayout2 = this.f8054t;
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams7);
            }
            LinearLayout linearLayout3 = this.u;
            if (linearLayout3 != null) {
                layoutParams8 = linearLayout3.getLayoutParams();
            } else {
                layoutParams8 = null;
            }
            if ((layoutParams8 instanceof LinearLayout.LayoutParams) && (layoutParams9 = (LinearLayout.LayoutParams) layoutParams8) != null) {
                layoutParams9.width = -2;
            }
            LinearLayout linearLayout4 = this.u;
            if (linearLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout4, layoutParams9);
            }
        } else if (z) {
            this.a = true;
            DuxImageView duxImageView2 = this.q;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(8);
            }
            DuxImageView duxImageView3 = this.r;
            this.p = duxImageView3;
            if (duxImageView3 != null) {
                duxImageView3.setVisibility(0);
            }
            View view2 = this.s;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            LinearLayout linearLayout5 = this.c;
            if (linearLayout5 != null) {
                layoutParams = linearLayout5.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 != null) {
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 47, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            LinearLayout linearLayout6 = this.c;
            if (linearLayout6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout6, layoutParams2);
            }
            LinearLayout linearLayout7 = this.c;
            if (linearLayout7 != null) {
                linearLayout7.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            LinearLayout linearLayout8 = this.u;
            if (linearLayout8 != null) {
                layoutParams3 = linearLayout8.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                if (layoutParams4 != null) {
                    layoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 47, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else {
                layoutParams4 = null;
            }
            LinearLayout linearLayout9 = this.u;
            if (linearLayout9 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout9, layoutParams4);
            }
            DuxTextView duxTextView = this.i;
            if (duxTextView != null) {
                duxTextView.setText("更多");
            }
            C09FK.LIZ(this.i, 11.0f);
            DuxTextView duxTextView2 = this.i;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(C1345910l1G.LIZIZ("#D9FFFFFF"));
            }
            View view3 = this.g;
            if (view3 != null) {
                view3.setBackgroundColor(C1345910l1G.LIZIZ("#66FFFFFF"));
            }
            DuxImageView duxImageView4 = this.l;
            if (duxImageView4 != null) {
                duxImageView4.setVisibility(8);
            }
            DuxImageView duxImageView5 = this.f8053m;
            if (duxImageView5 != null) {
                duxImageView5.setVisibility(0);
            }
            DuxImageView duxImageView6 = this.p;
            if (duxImageView6 != null) {
                ViewGroup.LayoutParams layoutParams10 = duxImageView6.getLayoutParams();
                if ((layoutParams10 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams10) != null) {
                    marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView6, marginLayoutParams);
            }
            RecyclerView recyclerView = this.d;
            if (recyclerView != null && (layoutParams5 = recyclerView.getLayoutParams()) != null) {
                layoutParams5.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 19, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                RecyclerView recyclerView2 = this.d;
                if (recyclerView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, layoutParams5);
                }
            }
        } else {
            DuxImageView duxImageView7 = this.q;
            if (duxImageView7 != null) {
                duxImageView7.setVisibility(8);
            }
            DuxImageView duxImageView8 = this.r;
            this.p = duxImageView8;
            if (duxImageView8 != null) {
                duxImageView8.setVisibility(0);
            }
            View view4 = this.s;
            if (view4 != null) {
                view4.setVisibility(0);
            }
        }
        DuxImageView duxImageView9 = this.p;
        if (duxImageView9 != null) {
            duxImageView9.setBackground(C835750Wji.LIZ(new ALambdaS921S0100000_37(this, 274)));
        }
        LJ(tags, i, listener, !z);
        boolean z2 = HostServiceUtilsKt.LJJJJZ().getBoolean("poi_repo", "poi_head_video_play_mute_status", true);
        this.v = z2;
        setVideoMuteRes(z2);
        DuxImageView duxImageView10 = this.p;
        if (duxImageView10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView10, new ACListenerS54S0200000_42(this, listener, 18));
        }
    }
}
