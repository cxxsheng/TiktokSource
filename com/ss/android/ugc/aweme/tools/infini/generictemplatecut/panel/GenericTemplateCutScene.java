package com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel;

import X.C1098190eZi;
import X.C1113960ez9;
import X.C1778750wHO;
import X.C2352701GwT;
import X.C677150QaU;
import X.C719500S4b;
import X.InterfaceC1778740wHN;
import X.RunnableC835430WjC;
import X.ViewOnClickListenerC1231404l3;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS53S0100000_16;
import android.app.Activity;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.gesture.VideoEditorGestureLayout;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.model.VideoMetaDataInfo;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.view.CenterMaskView;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.view.SingleSelectFrameView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.pixelplastic.ItemCrop;
import com.ss.ugc.aweme.pixelplastic.LivePhotoInfo;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes48.dex */
public final class GenericTemplateCutScene extends UIScene<C2352701GwT, C677150QaU> {
    public boolean A;
    public Point B = new Point(0, 0);
    public final Lazy C = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 354));
    public final RunnableC835430WjC D = new Runnable() { // from class: X.0WjC
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            CenterMaskView centerMaskView = this.a.d;
            if (centerMaskView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("maskView");
                centerMaskView = null;
            }
            centerMaskView.LIZ(centerMaskView.k, centerMaskView.i);
        }
    };
    public Integer a;
    public ViewGroup b;
    public ConstraintLayout c;
    public CenterMaskView d;
    public ImageView e;
    public ImageView f;
    public ConstraintLayout g;
    public DuxTextView h;
    public DuxTextView i;
    public DuxTextView j;
    public DuxTextView k;
    public Space l;

    /* renamed from: m, reason: collision with root package name */
    public SurfaceView f13377m;
    public ConstraintLayout n;
    public SingleSelectFrameView o;
    public DuxTextView p;
    public View q;
    public VideoEditorGestureLayout r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f13378t;
    public ImageView u;
    public DuxTextView v;
    public LinearLayout w;
    public LinearLayout x;
    public VideoMetaDataInfo y;
    public MediaItem z;

    public final C1113960ez9 LLJJIJIIJIL() {
        return (C1113960ez9) this.C.getValue();
    }

    public final void LLJJJ() {
        getUiActions().LJI.invoke(Boolean.valueOf(LLJJIJIIJIL().LJIJ));
    }

    @Override // com.bytedance.als.ui.UIScene
    public final void onHide() {
        super.onHide();
        SurfaceView surfaceView = this.f13377m;
        if (surfaceView != null) {
            surfaceView.setVisibility(8);
        }
        LLJLIL(false);
    }

    public final void LLJJJIL() {
        Point point;
        float lowerRightY;
        float upperLeftY;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        MediaItem mediaItem = this.z;
        if (mediaItem == null) {
            return;
        }
        Point point2 = this.B;
        VideoMetaDataInfo videoMetaDataInfo = this.y;
        SurfaceView surfaceView = null;
        if (videoMetaDataInfo != null) {
            C1113960ez9 c1113960ez9LLJJIJIIJIL = LLJJIJIIJIL();
            c1113960ez9LLJJIJIIJIL.getClass();
            Intrinsics.checkNotNullParameter(point2, "<set-?>");
            c1113960ez9LLJJIJIIJIL.LIZLLL = point2;
            CenterMaskView centerMaskView = this.d;
            if (centerMaskView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("maskView");
                centerMaskView = null;
            }
            centerMaskView.setVisibility(0);
            int i = 52;
            if (Intrinsics.areEqual(mediaItem.getType(), UGCMonitor.TYPE_VIDEO)) {
                if (getUiActions().LIZIZ != CutPageMode.ALBUM) {
                    i = 24;
                }
                point = new Point(32, i);
            } else if (getUiActions().LJIIJJI.invoke().booleanValue() && getUiActions().LIZIZ == CutPageMode.ALBUM) {
                point = new Point(32, 52);
            } else {
                point = new Point(32, 108);
            }
            CenterMaskView centerMaskView2 = this.d;
            if (centerMaskView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("maskView");
                centerMaskView2 = null;
            }
            int slotWidth = mediaItem.getSlotWidth();
            int slotHeight = mediaItem.getSlotHeight();
            float f = 2;
            float f2 = slotWidth;
            float f3 = slotHeight;
            float fMin = Math.min((centerMaskView2.getWidth() - ((point.x * f) * C719500S4b.LIZIZ())) / f2, (centerMaskView2.getHeight() - ((point.y * f) * C719500S4b.LIZIZ())) / f3);
            float f4 = f2 * fMin;
            float f5 = fMin * f3;
            centerMaskView2.l = false;
            centerMaskView2.e = (int) f4;
            centerMaskView2.f = (int) f5;
            centerMaskView2.invalidate();
            Triple triple = new Triple(Float.valueOf(f5 / f3), Float.valueOf(f4), Float.valueOf(f5));
            float fFloatValue = ((Number) triple.getSecond()).floatValue();
            float fFloatValue2 = ((Number) triple.getThird()).floatValue();
            LivePhotoInfo livePhotoInfo = mediaItem.getLivePhotoInfo();
            if (livePhotoInfo != null) {
                LinearLayout linearLayout = this.w;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("livePhotoTag");
                    linearLayout = null;
                }
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (marginLayoutParams != null) {
                        CenterMaskView centerMaskView3 = this.d;
                        if (centerMaskView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("maskView");
                            centerMaskView3 = null;
                        }
                        marginLayoutParams.leftMargin = (centerMaskView3.getWidth() - ((int) fFloatValue)) / 2;
                        CenterMaskView centerMaskView4 = this.d;
                        if (centerMaskView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("maskView");
                            centerMaskView4 = null;
                        }
                        marginLayoutParams.topMargin = (centerMaskView4.getHeight() - ((int) fFloatValue2)) / 2;
                    }
                } else {
                    marginLayoutParams = null;
                }
                LinearLayout linearLayout2 = this.w;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("livePhotoTag");
                    linearLayout2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams);
                LinearLayout linearLayout3 = this.w;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("livePhotoTag");
                    linearLayout3 = null;
                }
                linearLayout3.setVisibility(0);
                LinearLayout linearLayout4 = this.x;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("livePhotoTagContainer");
                    linearLayout4 = null;
                }
                ViewGroup.LayoutParams layoutParams2 = linearLayout4.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.leftMargin = C719500S4b.LIZ(12);
                        marginLayoutParams2.rightMargin = C719500S4b.LIZ(12);
                        marginLayoutParams2.bottomMargin = C719500S4b.LIZ(12);
                        marginLayoutParams2.topMargin = C719500S4b.LIZ(12);
                    }
                } else {
                    marginLayoutParams2 = null;
                }
                LinearLayout linearLayout5 = this.x;
                if (linearLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("livePhotoTagContainer");
                    linearLayout5 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout5, marginLayoutParams2);
                LLJJL(livePhotoInfo.isLiveMode());
            }
            C1113960ez9 c1113960ez9LLJJIJIIJIL2 = LLJJIJIIJIL();
            String alignMode = mediaItem.getAlignMode();
            ItemCrop crop = mediaItem.getCrop();
            c1113960ez9LLJJIJIIJIL2.getClass();
            Intrinsics.checkNotNullParameter(alignMode, "alignMode");
            Intrinsics.checkNotNullParameter(crop, "crop");
            c1113960ez9LLJJIJIIJIL2.LJIJI = alignMode;
            int i2 = videoMetaDataInfo.a;
            int i3 = videoMetaDataInfo.b;
            int i4 = videoMetaDataInfo.e;
            if (i4 == 90 || i4 == 270) {
                i3 = i2;
                i2 = i3;
            }
            float f6 = i2;
            float f7 = i3;
            Point point3 = c1113960ez9LLJJIJIIJIL2.LIZLLL;
            float fMin2 = Math.min(point3.x / f6, point3.y / f7);
            float f8 = f6 * fMin2;
            float f9 = f7 * fMin2;
            float fMax = Math.max(fFloatValue / f8, fFloatValue2 / f9);
            c1113960ez9LLJJIJIIJIL2.LJIIJ = fMax;
            Point point4 = c1113960ez9LLJJIJIIJIL2.LIZLLL;
            float f10 = 1;
            float f11 = fFloatValue - f10;
            float f12 = fFloatValue2 - f10;
            float f13 = (point4.x - f11) / f;
            float f14 = (point4.y - f12) / f;
            c1113960ez9LLJJIJIIJIL2.LJ.set(f13, f14, f11 + f13, f12 + f14);
            C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" init box rect is ");
            sb.append(c1113960ez9LLJJIJIIJIL2.LJ);
            ToolsLogUtil.d(c1098190eZi, "CutClipAreaHelper", StringBuilderCache.release(sb));
            float f15 = f8 * fMax;
            float f16 = f9 * fMax;
            Point point5 = c1113960ez9LLJJIJIIJIL2.LIZLLL;
            float f17 = (point5.x - f15) / f;
            float f18 = (point5.y - f16) / f;
            c1113960ez9LLJJIJIIJIL2.LJFF.set(f17, f18, f15 + f17, f16 + f18);
            Point point6 = c1113960ez9LLJJIJIIJIL2.LIZLLL;
            if (c1113960ez9LLJJIJIIJIL2.LJ.width() / c1113960ez9LLJJIJIIJIL2.LJ.height() >= c1113960ez9LLJJIJIIJIL2.LJFF.width() / c1113960ez9LLJJIJIIJIL2.LJFF.height()) {
                lowerRightY = crop.getLowerRightX();
                upperLeftY = crop.getUpperLeftX();
            } else {
                lowerRightY = crop.getLowerRightY();
                upperLeftY = crop.getUpperLeftY();
            }
            float f19 = 1.0f;
            float f20 = 1.0f / (lowerRightY - upperLeftY);
            float f21 = 0.0f;
            if (f20 != 0.0f && !Float.isInfinite(f20) && !Float.isNaN(f20)) {
                f19 = f20;
            }
            c1113960ez9LLJJIJIIJIL2.LJIILJJIL = f19;
            c1113960ez9LLJJIJIIJIL2.LJIIJJI = f19;
            float fWidth = ((c1113960ez9LLJJIJIIJIL2.LJ.width() / (crop.getLowerRightX() - crop.getUpperLeftX())) * (0.5f - crop.getUpperLeftX())) + c1113960ez9LLJJIJIIJIL2.LJ.left;
            c1113960ez9LLJJIJIIJIL2.LJI = fWidth;
            float fCenterX = (fWidth - c1113960ez9LLJJIJIIJIL2.LJFF.centerX()) / point6.x;
            if (Float.isInfinite(fCenterX) || Float.isNaN(fCenterX)) {
                fCenterX = 0.0f;
            }
            c1113960ez9LLJJIJIIJIL2.LJIILL = fCenterX;
            c1113960ez9LLJJIJIIJIL2.LJIIL = fCenterX;
            float fHeight = ((c1113960ez9LLJJIJIIJIL2.LJ.height() / (crop.getLowerRightY() - crop.getUpperLeftY())) * (0.5f - crop.getUpperLeftY())) + c1113960ez9LLJJIJIIJIL2.LJ.top;
            c1113960ez9LLJJIJIIJIL2.LJII = fHeight;
            float fCenterY = (fHeight - c1113960ez9LLJJIJIIJIL2.LJFF.centerY()) / point6.y;
            if (!Float.isInfinite(fCenterY) && !Float.isNaN(fCenterY)) {
                f21 = fCenterY;
            }
            c1113960ez9LLJJIJIIJIL2.LJIILLIIL = f21;
            c1113960ez9LLJJIJIIJIL2.LJIILIIL = f21;
            c1113960ez9LLJJIJIIJIL2.LIZIZ(true);
            VideoEditorGestureLayout videoEditorGestureLayout = this.r;
            if (videoEditorGestureLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gestureLayout");
                videoEditorGestureLayout = null;
            }
            videoEditorGestureLayout.setOnGestureListener(LLJJIJIIJIL().LJIJJ);
        }
        SurfaceView surfaceView2 = this.f13377m;
        if (surfaceView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clipSurface");
        } else {
            surfaceView = surfaceView2;
        }
        surfaceView.setVisibility(0);
    }

    public final void LLJJL(boolean z) {
        int i;
        String str;
        String str2;
        this.A = z;
        ImageView imageView = this.u;
        LinearLayout linearLayout = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLivePhotoTag");
            imageView = null;
        }
        if (z) {
            i = R.drawable.__res_0x7f0803f7;
        } else {
            i = R.drawable.__res_0x7f0803f6;
        }
        imageView.setImageResource(i);
        DuxTextView duxTextView = this.v;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLivePhotoTag");
            duxTextView = null;
        }
        if (z) {
            str = "动图";
        } else {
            str = "静图";
        }
        duxTextView.setText(str);
        LinearLayout linearLayout2 = this.w;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("livePhotoTag");
            linearLayout2 = null;
        }
        if (z) {
            str2 = "关闭实况";
        } else {
            str2 = "开启实况";
        }
        linearLayout2.setContentDescription(str2);
        if (!getUiActions().LJIIL.invoke().getSuccess()) {
            LinearLayout linearLayout3 = this.w;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("livePhotoTag");
            } else {
                linearLayout = linearLayout3;
            }
            linearLayout.setAlpha(0.6f);
        }
    }

    public final void LLJLIL(boolean z) {
        Window window;
        Window window2;
        Window window3;
        Integer numValueOf = null;
        if (z) {
            Activity activity = getActivity();
            if (activity != null && (window3 = activity.getWindow()) != null) {
                numValueOf = Integer.valueOf(window3.getNavigationBarColor());
            }
            this.a = numValueOf;
            Activity activity2 = getActivity();
            if (activity2 != null && (window2 = activity2.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F1F1F"));
                return;
            }
            return;
        }
        Integer num = this.a;
        if (num != null) {
            int iIntValue = num.intValue();
            Activity activity3 = getActivity();
            if (activity3 != null && (window = activity3.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, iIntValue);
            }
        }
        this.a = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.view.SingleSelectFrameView] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0QPO] */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.View, com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.view.SingleSelectFrameView] */
    public final void LLJJIJIL(final MediaItem mediaItem) {
        int i;
        int i2;
        int i3;
        DuxTextView duxTextView = null;
        if (C1778750wHO.LIZ(mediaItem)) {
            ConstraintLayout constraintLayout = this.n;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeClip");
                constraintLayout = null;
            }
            constraintLayout.setVisibility(8);
            CutPageMode cutPageMode = getUiActions().LIZIZ;
            CutPageMode cutPageMode2 = CutPageMode.ALBUM;
            if (cutPageMode == cutPageMode2) {
                ConstraintLayout constraintLayout2 = this.c;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clipOperation");
                    constraintLayout2 = null;
                }
                if (getUiActions().LJIIJJI.invoke().booleanValue()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                constraintLayout2.setVisibility(i2);
                ConstraintLayout constraintLayout3 = this.n;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("timeClip");
                    constraintLayout3 = null;
                }
                if (getUiActions().LJIIJJI.invoke().booleanValue()) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                constraintLayout3.setVisibility(i3);
                if (getUiActions().LJIIJJI.invoke().booleanValue()) {
                    LLJLIL(true);
                }
                SingleSelectFrameView singleSelectFrameView = this.o;
                if (singleSelectFrameView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("timeSelectView");
                    singleSelectFrameView = null;
                }
                singleSelectFrameView.setVisibility(8);
                DuxTextView duxTextView2 = this.j;
                if (duxTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvBottomTime");
                    duxTextView2 = null;
                }
                duxTextView2.setVisibility(8);
                ImageView imageView = this.f13378t;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playIconPanel");
                    imageView = null;
                }
                imageView.setVisibility(8);
            } else {
                ConstraintLayout constraintLayout4 = this.c;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clipOperation");
                    constraintLayout4 = null;
                }
                constraintLayout4.setBackground(null);
                constraintLayout4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F1F1F"));
                LLJLIL(true);
                ViewGroup.LayoutParams layoutParams = constraintLayout4.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.bottomToTop = -1;
                layoutParams2.bottomToBottom = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout4, layoutParams2);
            }
            View view = this.q;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clipOperationSplit");
                view = null;
            }
            View view2 = this.q;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clipOperationSplit");
                view2 = null;
            }
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            layoutParams4.topToTop = 0;
            layoutParams4.bottomToBottom = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams4);
            DuxTextView duxTextView3 = this.p;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragTips");
                duxTextView3 = null;
            }
            DuxTextView duxTextView4 = this.p;
            if (duxTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragTips");
                duxTextView4 = null;
            }
            ViewGroup.LayoutParams layoutParams5 = duxTextView4.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5;
            if (getUiActions().LIZIZ == cutPageMode2) {
                i = 90;
            } else {
                i = 110;
            }
            marginLayoutParams.bottomMargin = C719500S4b.LIZ(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView3, marginLayoutParams);
            if (getUiActions().LJIIJJI.invoke().booleanValue()) {
                DuxTextView duxTextView5 = this.p;
                if (duxTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragTips");
                } else {
                    duxTextView = duxTextView5;
                }
                duxTextView.setText("该模板固定图片比例，可移动底图选择展示区域");
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout5 = this.n;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeClip");
            constraintLayout5 = null;
        }
        constraintLayout5.setVisibility(0);
        ConstraintLayout constraintLayout6 = this.c;
        if (constraintLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clipOperation");
            constraintLayout6 = null;
        }
        constraintLayout6.setVisibility(0);
        LLJLIL(true);
        if (getUiActions().LIZIZ == CutPageMode.ALBUM) {
            DuxTextView duxTextView6 = this.j;
            if (duxTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvBottomTime");
                duxTextView6 = null;
            }
            duxTextView6.setVisibility(0);
            ImageView imageView2 = this.f13378t;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playIconPanel");
                imageView2 = null;
            }
            imageView2.setVisibility(0);
            SingleSelectFrameView singleSelectFrameView2 = this.o;
            if (singleSelectFrameView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeSelectView");
                singleSelectFrameView2 = null;
            }
            singleSelectFrameView2.setVisibility(0);
        }
        ConstraintLayout constraintLayout7 = this.c;
        if (constraintLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clipOperation");
            constraintLayout7 = null;
        }
        constraintLayout7.setBackground(constraintLayout7.getContext().getDrawable(R.drawable.__res_0x7f080c6e));
        ViewGroup.LayoutParams layoutParams6 = constraintLayout7.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams7 = (ConstraintLayout.LayoutParams) layoutParams6;
        ConstraintLayout constraintLayout8 = this.n;
        if (constraintLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeClip");
            constraintLayout8 = null;
        }
        layoutParams7.bottomToTop = constraintLayout8.getId();
        layoutParams7.bottomToBottom = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout7, layoutParams7);
        View view3 = this.q;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clipOperationSplit");
            view3 = null;
        }
        View view4 = this.q;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clipOperationSplit");
            view4 = null;
        }
        ViewGroup.LayoutParams layoutParams8 = view4.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams8, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams9 = (ConstraintLayout.LayoutParams) layoutParams8;
        layoutParams9.topToTop = -1;
        layoutParams9.bottomToBottom = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams9);
        DuxTextView duxTextView7 = this.p;
        if (duxTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dragTips");
            duxTextView7 = null;
        }
        DuxTextView duxTextView8 = this.p;
        if (duxTextView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dragTips");
            duxTextView8 = null;
        }
        ViewGroup.LayoutParams layoutParams10 = duxTextView8.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams10, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams10;
        marginLayoutParams2.bottomMargin = C719500S4b.LIZ(14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView7, marginLayoutParams2);
        final VideoMetaDataInfo videoMetaDataInfo = this.y;
        if (videoMetaDataInfo == null) {
            return;
        }
        ?? r0 = this.o;
        if (r0 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("timeSelectView");
        } else {
            duxTextView = r0;
        }
        final ?? r5 = duxTextView;
        r5.LIZIZ(mediaItem, new Point(videoMetaDataInfo.a, videoMetaDataInfo.b), videoMetaDataInfo.c, new InterfaceC1778740wHN() { // from class: X.0QPO
            public boolean LIZ = true;
            public boolean LIZIZ;

            @Override // X.InterfaceC1778740wHN
            public final void LIZIZ() {
                this.LIZ = this.LIZJ.getUiStates().getState().LJ.peekContent().booleanValue();
                this.LIZIZ = true;
            }

            @Override // X.InterfaceC1778740wHN
            public final void LIZ(int i4) {
                if (!this.LIZIZ) {
                    return;
                }
                this.LIZIZ = false;
                this.LIZJ.getUiActions().LJIIIIZZ.invoke(Integer.valueOf(i4), Boolean.valueOf(this.LIZ));
            }

            @Override // X.InterfaceC1778740wHN
            public final void onScroll(int i4) {
                this.LIZJ.getUiActions().LJII.invoke(Integer.valueOf(i4));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(r5.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0wHS
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (r5.getWidth() != 0) {
                    r5.LIZJ(mediaItem.getSourceStartTime() / videoMetaDataInfo.c);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(r5.getViewTreeObserver(), this);
                }
            }
        });
        if (mediaItem.getDuration() > mediaItem.slotDuration()) {
            return;
        }
        r5.LIZLLL();
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._34b_res_0x7f0ac324);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mgr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mgu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1il_res_0x7f0ab319);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1in_res_0x7f0ab31b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.i = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1ih_res_0x7f0ab315);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.j = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1im_res_0x7f0ab31a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1ii_res_0x7f0ab316);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.k = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dv8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.d = (CenterMaskView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j2m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.l = (Space) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dv__res_0x7f0a1d51);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.f13377m = (SurfaceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.n = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0iw_res_0x7f0aaccc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.o = (SingleSelectFrameView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._34c_res_0x7f0ac325);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hio);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.r = (VideoEditorGestureLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mgv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.s = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mgw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.f13378t = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1i9_res_0x7f0ab331);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.p = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m8__res_0x7f0a58bb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.u = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2lw_res_0x7f0ab9eb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.v = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o9v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        this.w = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o9x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
        this.x = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        CutPageMode cutPageMode = getUiActions().LIZIZ;
        CutPageMode cutPageMode2 = CutPageMode.ALBUM;
        ViewGroup viewGroup = null;
        if (cutPageMode == cutPageMode2) {
            DuxTextView duxTextView = this.k;
            if (duxTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomTitle");
                duxTextView = null;
            }
            duxTextView.setVisibility(8);
            ImageView imageView = this.e;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
                imageView = null;
            }
            imageView.setVisibility(8);
            ImageView imageView2 = this.f;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
                imageView2 = null;
            }
            imageView2.setVisibility(8);
            View view2 = this.q;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clipOperationSplit");
                view2 = null;
            }
            view2.setVisibility(8);
            DuxTextView duxTextView2 = this.i;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSaveBtn");
                duxTextView2 = null;
            }
            duxTextView2.setVisibility(0);
            DuxTextView duxTextView3 = this.h;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCloseBtn");
                duxTextView3 = null;
            }
            duxTextView3.setVisibility(0);
            ConstraintLayout constraintLayout = this.g;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvClipOperation");
                constraintLayout = null;
            }
            constraintLayout.setVisibility(0);
            DuxTextView duxTextView4 = this.j;
            if (duxTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvBottomTime");
                duxTextView4 = null;
            }
            duxTextView4.setVisibility(0);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Long.valueOf(((C2352701GwT) obj).LJI);
            }
        }, null, new ALambdaS935S0100000_51(this, 276), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2352701GwT) obj).LIZIZ;
            }
        }, null, new ALambdaS935S0100000_51(this, 277), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C2352701GwT) obj).LJII);
            }
        }, null, new ALambdaS935S0100000_51(this, 278), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2352701GwT) obj).LJ;
            }
        }, null, new ALambdaS935S0100000_51(this, 279), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2352701GwT) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS919S0100000_35(this, 158), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2352701GwT) obj).LJIIIZ;
            }
        }, null, new ALambdaS919S0100000_35(this, 159), 2, null);
        ImageView imageView3 = this.e;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
            imageView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS40S0100000_2(this, 4265));
        ImageView imageView4 = this.f;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
            imageView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ViewOnClickListenerC1231404l3(1000L, new ALambdaS847S0100000_16(this, 1036)));
        if (getUiActions().LIZIZ == cutPageMode2) {
            DuxTextView duxTextView5 = this.i;
            if (duxTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSaveBtn");
                duxTextView5 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView5, new ViewOnClickListenerC1231404l3(1000L, new ALambdaS847S0100000_16(this, 1037)));
            DuxTextView duxTextView6 = this.h;
            if (duxTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCloseBtn");
                duxTextView6 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView6, new ACListenerS40S0100000_2(this, 4266));
            ImageView imageView5 = this.f13378t;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playIconPanel");
                imageView5 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, new ACListenerS53S0100000_16(this, 123));
            LinearLayout linearLayout = this.w;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("livePhotoTag");
                linearLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS53S0100000_16(this, 124));
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            viewGroup = viewGroup2;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, new View.OnTouchListener() { // from class: X.1HDC
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                return true;
            }
        });
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d146b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.b = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return viewGroup;
    }
}
