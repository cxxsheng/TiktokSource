package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player;

import X.AbstractC1071590dso;
import X.C1071620dsr;
import X.C1071660dsv;
import X.InterfaceC1665920tLP;
import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import defpackage.VisionSearchSlidesDetailPositionExp;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class PhotosVisualSearchPresenter extends AbstractC1071590dso {
    public ConstraintLayout i;
    public LinearLayout j;
    public DuxImageView k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public CountDownTimer f7755m;
    public CountDownTimer n;
    public InterfaceC1665920tLP o;
    public String p;
    public String q;
    public final Keva r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f7756t;
    public View u;

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        CountDownTimer countDownTimer = this.n;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        CountDownTimer countDownTimer2 = this.f7755m;
        if (countDownTimer2 != null) {
            countDownTimer2.cancel();
        }
    }

    public PhotosVisualSearchPresenter() {
        Keva repo = Keva.getRepo("slides_visual_search_guide");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.r = repo;
        new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS857S0100000_26(this, 5), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013d  */
    @Override // X.AbstractC1077990e38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL() {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.PhotosVisualSearchPresenter.LJJIIJZLJL():void");
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() throws Throwable {
        int i;
        this.o = C1071620dsr.LIZIZ(this);
        View viewLJJIFFI = LJJIFFI();
        Intrinsics.checkNotNull(viewLJJIFFI, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ViewGroup viewGroup = (ViewGroup) viewLJJIFFI;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        boolean z = VisionSearchSlidesDetailPositionExp.LIZIZ;
        if (z) {
            i = R.layout.__res_0x7f0d27e9;
        } else {
            i = R.layout.__res_0x7f0d27e8;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        constraintLayout.setId(R.id.tb5);
        SceneContextHookUtil.setViewInvokePoint(constraintLayout, "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.PhotosVisualSearchPresenter.createSearchContainer()");
        Context context = constraintLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, LargeFontStyleHelper.Attr.LJIJJLI(context));
        layoutParams.bottomToBottom = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (z) {
            layoutParams.endToStart = R.id.j6u;
            layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            layoutParams.startToStart = R.id.tbe;
            layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams);
        viewGroup.addView(constraintLayout);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS37S0200000_24(this, constraintLayout, 3));
        this.i = constraintLayout;
        this.u = LJJIII(R.id.tbe);
        this.j = (LinearLayout) LJJII(R.id._4w0_res_0x7f0ac847);
        this.k = (DuxImageView) LJJII(R.id.nt5);
        this.l = (DuxTextView) LJJII(R.id._3j__res_0x7f0abff9);
        ConstraintLayout constraintLayout2 = this.i;
        DuxTextView duxTextView = null;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchContainer");
            constraintLayout2 = null;
        }
        Context context2 = constraintLayout2.getContext();
        if (context2 != null) {
            LinearLayout linearLayout = this.j;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchBg");
                linearLayout = null;
            }
            ViewUtilsKt.LJIIJJI(LargeFontStyleHelper.Attr.LJIL(context2), LargeFontStyleHelper.Attr.LJIL(context2), linearLayout);
            LinearLayout linearLayout2 = this.j;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchBg");
                linearLayout2 = null;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable();
            try {
                Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#803A3A3A"));
                if (numValueOf != null) {
                    shapeDrawable.getPaint().setColor(numValueOf.intValue());
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.flo.car.ph.pl.pho40", "ada1larfon", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            }
            Lazy lazy = LargeFontStyleHelper.LIZ;
            float fIntValue = ((Number) LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))))).intValue();
            shapeDrawable.setShape(new RoundRectShape(new float[]{fIntValue, fIntValue, fIntValue, fIntValue, fIntValue, fIntValue, fIntValue, fIntValue}, null, null));
            linearLayout2.setBackground(shapeDrawable);
            DuxImageView duxImageView = this.k;
            if (duxImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSearchIcon");
                duxImageView = null;
            }
            ViewUtilsKt.LJIIJJI(LargeFontStyleHelper.Attr.LJJI(context2), LargeFontStyleHelper.Attr.LJJI(context2), duxImageView);
            if (VisionSearchSlidesDetailPositionExp.LIZIZ) {
                DuxImageView duxImageView2 = this.k;
                if (duxImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivSearchIcon");
                    duxImageView2 = null;
                }
                ViewExKt.updateMarginRight(duxImageView2, LargeFontStyleHelper.Attr.LJJ(context2));
            } else {
                DuxImageView duxImageView3 = this.k;
                if (duxImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivSearchIcon");
                    duxImageView3 = null;
                }
                ViewExKt.LIZIZ(LargeFontStyleHelper.Attr.LJJ(context2), duxImageView3);
            }
            DuxImageView duxImageView4 = this.k;
            if (duxImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSearchIcon");
                duxImageView4 = null;
            }
            ViewExKt.LIZ(LargeFontStyleHelper.Attr.LJJ(context2), duxImageView4);
            DuxTextView duxTextView2 = this.l;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guideTextView");
                duxTextView2 = null;
            }
            duxTextView2.setTextSize(0, ((Number) LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))))).intValue());
            DuxTextView duxTextView3 = this.l;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guideTextView");
            } else {
                duxTextView = duxTextView3;
            }
            float f = 6;
            ViewExKt.updateMarginRight(duxTextView, ((Number) LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))))).intValue());
        }
    }

    public final void LJJJJ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJL().getEventType());
        eventMapBuilderNewBuilder.appendParam("enter_method", "graphic_detail");
        eventMapBuilderNewBuilder.appendParam("group_id", LJJJI().getAid());
        eventMapBuilderNewBuilder.appendParamIfNotNull("words_content", this.p);
        eventMapBuilderNewBuilder.appendParamIfNotNull("intent", this.q);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.PhotosVisualSearchPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.PhotosVisualSearchPresenter", "mobWithSimpleParam", "(Ljava/lang/String;)V", "0");
    }
}
