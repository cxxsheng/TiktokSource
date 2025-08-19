package com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.updated;

import X.C0XNL;
import X.C2182411AMq;
import X.C559490LqC;
import X.InterfaceC288010BAm;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.AudioTrackView;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes52.dex */
public final class StickerTimeRangeSelectView extends FrameLayout implements View.OnTouchListener {
    public RecyclerView a;
    public C2182411AMq b;
    public AudioTrackView c;
    public FrameLayout d;
    public View e;
    public View f;
    public View g;
    public DuxTextView h;
    public DuxTextView i;
    public DuxTextView j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f13956m;
    public View n;
    public View o;
    public float p;
    public float q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public int f13957t;
    public float u;
    public long v;
    public BaseSticker w;
    public InterfaceC288010BAm x;
    public final List<Float> y;

    private final float getEndX() {
        View view = this.f13956m;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightHandle");
            view = null;
        }
        float x = view.getX();
        View view3 = this.f13956m;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightHandle");
            view3 = null;
        }
        int measuredWidth = view3.getMeasuredWidth();
        View view4 = this.n;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightHandleContent");
        } else {
            view2 = view4;
        }
        return x + (measuredWidth - view2.getMeasuredWidth());
    }

    private final float getSeekSlideX() {
        View view = this.o;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekSlide");
            view = null;
        }
        return view.getX() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    private final float getStartX() {
        View view = this.k;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftHandle");
            view = null;
        }
        float x = view.getX();
        View view3 = this.l;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftHandleContent");
        } else {
            view2 = view3;
        }
        return x + view2.getMeasuredWidth();
    }

    public final void LIZJ() {
        Iterator<T> it = getAllMaskViews().iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(4);
        }
        AudioTrackView audioTrackView = this.c;
        if (audioTrackView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioTrackView");
            audioTrackView = null;
        }
        audioTrackView.setVisibility(4);
    }

    public final void LJ() {
        if (this.w != null) {
            Iterator<T> it = getAllMaskViews().iterator();
            while (it.hasNext()) {
                ((View) it.next()).setVisibility(0);
            }
            LJII();
            return;
        }
        LIZJ();
    }

    private final List<View> getAllMaskViews() {
        View[] viewArr = new View[8];
        View view = this.e;
        DuxTextView duxTextView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftMask");
            view = null;
        }
        viewArr[0] = view;
        View view2 = this.g;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleMask");
            view2 = null;
        }
        viewArr[1] = view2;
        View view3 = this.f;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightMask");
            view3 = null;
        }
        viewArr[2] = view3;
        View view4 = this.k;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftHandle");
            view4 = null;
        }
        viewArr[3] = view4;
        View view5 = this.f13956m;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightHandle");
            view5 = null;
        }
        viewArr[4] = view5;
        DuxTextView duxTextView2 = this.h;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectTimeTv");
            duxTextView2 = null;
        }
        viewArr[5] = duxTextView2;
        DuxTextView duxTextView3 = this.i;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startTimeTv");
            duxTextView3 = null;
        }
        viewArr[6] = duxTextView3;
        DuxTextView duxTextView4 = this.j;
        if (duxTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endTimeTv");
        } else {
            duxTextView = duxTextView4;
        }
        viewArr[7] = duxTextView;
        return CollectionsKt__CollectionsKt.listOf((Object[]) viewArr);
    }

    public final void LJII() {
        BaseSticker baseSticker = this.w;
        View view = null;
        if (baseSticker != null && (baseSticker instanceof TextStickerV2)) {
            TextStickerModel textStickerModel = ((TextStickerV2) baseSticker).LLIILII().LIZIZ;
            if (textStickerModel.getHasReadTextAudio()) {
                AudioTrackView audioTrackView = this.c;
                if (audioTrackView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioTrackView");
                    audioTrackView = null;
                }
                audioTrackView.setVisibility(0);
                int iMin = Math.min(textStickerModel.getAudioTrackDuration(), this.f13957t - LJFF(getStartX()));
                AudioTrackView audioTrackView2 = this.c;
                if (audioTrackView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioTrackView");
                    audioTrackView2 = null;
                }
                View view2 = this.k;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftHandle");
                } else {
                    view = view2;
                }
                audioTrackView2.LIZ(view.getX(), iMin / this.u, iMin);
                return;
            }
        }
        AudioTrackView audioTrackView3 = this.c;
        if (audioTrackView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioTrackView");
        } else {
            view = audioTrackView3;
        }
        view.setVisibility(4);
    }

    public final void LJIIIIZZ() {
        DuxTextView duxTextView = null;
        if (getStartX() > this.r) {
            View view = this.e;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftMask");
                view = null;
            }
            view.setX(this.r);
            View view2 = this.e;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftMask");
                view2 = null;
            }
            IndicatorExternalsKt.LIZ(view2, (int) (getStartX() - this.r));
            View view3 = this.e;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftMask");
                view3 = null;
            }
            view3.setVisibility(0);
        } else {
            View view4 = this.e;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftMask");
                view4 = null;
            }
            IndicatorExternalsKt.LIZ(view4, 0);
            View view5 = this.e;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftMask");
                view5 = null;
            }
            view5.setVisibility(4);
        }
        if (getEndX() < this.s) {
            View view6 = this.f;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightMask");
                view6 = null;
            }
            view6.setX(getEndX());
            View view7 = this.f;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightMask");
                view7 = null;
            }
            IndicatorExternalsKt.LIZ(view7, (int) ((this.s - getEndX()) + 3));
            View view8 = this.f;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightMask");
                view8 = null;
            }
            view8.setVisibility(0);
        } else {
            View view9 = this.f;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightMask");
                view9 = null;
            }
            IndicatorExternalsKt.LIZ(view9, 0);
            View view10 = this.f;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightMask");
                view10 = null;
            }
            view10.setVisibility(4);
        }
        View view11 = this.g;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleMask");
            view11 = null;
        }
        view11.setX(getStartX());
        View view12 = this.g;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleMask");
            view12 = null;
        }
        IndicatorExternalsKt.LIZ(view12, (int) ((getEndX() - getStartX()) + 3));
        View view13 = this.g;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleMask");
            view13 = null;
        }
        view13.setVisibility(0);
        float fLIZIZ = LIZIZ(getStartX());
        float fLIZIZ2 = LIZIZ(getEndX());
        float f = fLIZIZ2 - fLIZIZ;
        DuxTextView duxTextView2 = this.i;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startTimeTv");
            duxTextView2 = null;
        }
        duxTextView2.setText(getContext().getResources().getString(R.string.__res_0x7f1132f6, Float.valueOf(fLIZIZ)));
        DuxTextView duxTextView3 = this.j;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endTimeTv");
            duxTextView3 = null;
        }
        duxTextView3.setText(getContext().getResources().getString(R.string.__res_0x7f1132f6, Float.valueOf(fLIZIZ2)));
        DuxTextView duxTextView4 = this.h;
        if (duxTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectTimeTv");
            duxTextView4 = null;
        }
        duxTextView4.setText(getContext().getResources().getString(R.string.__res_0x7f1132f6, Float.valueOf(f)));
        DuxTextView duxTextView5 = this.j;
        if (duxTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endTimeTv");
            duxTextView5 = null;
        }
        duxTextView5.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        DuxTextView duxTextView6 = this.i;
        if (duxTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startTimeTv");
            duxTextView6 = null;
        }
        duxTextView6.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        DuxTextView duxTextView7 = this.j;
        if (duxTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endTimeTv");
            duxTextView7 = null;
        }
        duxTextView7.setX(getEndX());
        DuxTextView duxTextView8 = this.i;
        if (duxTextView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startTimeTv");
            duxTextView8 = null;
        }
        float startX = getStartX();
        DuxTextView duxTextView9 = this.j;
        if (duxTextView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endTimeTv");
            duxTextView9 = null;
        }
        float fMin = Math.min(startX, duxTextView9.getX());
        DuxTextView duxTextView10 = this.i;
        if (duxTextView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startTimeTv");
            duxTextView10 = null;
        }
        duxTextView8.setX(fMin - duxTextView10.getMeasuredWidth());
        DuxTextView duxTextView11 = this.h;
        if (duxTextView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectTimeTv");
            duxTextView11 = null;
        }
        duxTextView11.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        DuxTextView duxTextView12 = this.h;
        if (duxTextView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectTimeTv");
            duxTextView12 = null;
        }
        int measuredWidth = duxTextView12.getMeasuredWidth();
        View view14 = this.g;
        if (view14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleMask");
            view14 = null;
        }
        if (measuredWidth > view14.getMeasuredWidth()) {
            DuxTextView duxTextView13 = this.h;
            if (duxTextView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectTimeTv");
                duxTextView13 = null;
            }
            duxTextView13.setVisibility(4);
            DuxTextView duxTextView14 = this.h;
            if (duxTextView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectTimeTv");
            } else {
                duxTextView = duxTextView14;
            }
            duxTextView.setText("");
            return;
        }
        DuxTextView duxTextView15 = this.h;
        if (duxTextView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectTimeTv");
            duxTextView15 = null;
        }
        float endX = getEndX();
        DuxTextView duxTextView16 = this.h;
        if (duxTextView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectTimeTv");
            duxTextView16 = null;
        }
        duxTextView15.setX(endX - duxTextView16.getMeasuredWidth());
        DuxTextView duxTextView17 = this.h;
        if (duxTextView17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectTimeTv");
        } else {
            duxTextView = duxTextView17;
        }
        duxTextView.setVisibility(0);
    }

    public final void LJIIIZ(int i) {
        setSeekSlideX(LJI(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c A[PHI: r1
      0x000c: PHI (r1v1 float) = (r1v0 float), (r1v3 float) binds: [B:3:0x0004, B:5:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(float r3) {
        /*
            r2 = this;
            float r1 = r2.s
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto Lc
            float r1 = r2.r
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto Ld
        Lc:
            r3 = r1
        Ld:
            r2.setSeekSlideX(r3)
            X.0BAm r1 = r2.x
            if (r1 == 0) goto L1f
            float r0 = r2.getSeekSlideX()
            int r0 = r2.LJFF(r0)
            r1.seekTo(r0)
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.updated.StickerTimeRangeSelectView.LIZLLL(float):void");
    }

    public final int LJFF(float f) {
        float f2 = f - this.r;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        int i = (int) (this.u * f2);
        int i2 = this.f13957t;
        if (i > i2) {
            return i2;
        }
        if (i < 0) {
            return 0;
        }
        return i;
    }

    private final void setSeekSlideX(float f) {
        View view = this.o;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekSlide");
            view = null;
        }
        view.setX(f - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public final float LJI(int i) {
        if (i == -2) {
            i = this.f13957t;
        } else if (i < 0) {
            i = 0;
        } else {
            int i2 = this.f13957t;
            if (i > i2) {
                i = i2;
            }
        }
        float f = i / this.u;
        float f2 = this.r;
        float f3 = f + f2;
        if (f3 >= f2) {
            f2 = f3;
        }
        float f4 = this.s;
        if (f2 > f4) {
            return f4;
        }
        return f2;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.tim8.updated.StickerTimeRangeSelectView", "com_ss_android_ugc_gamora_editor_v2_sticker_timeedit_updated_StickerTimeRangeSelectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final float LIZ(float f) {
        if (((ArrayList) this.y).isEmpty()) {
            return this.r;
        }
        float fFloatValue = ((Number) ((ArrayList) this.y).get(0)).floatValue();
        float fAbs = Math.abs(f - fFloatValue);
        Iterator it = ((ArrayList) this.y).iterator();
        while (it.hasNext()) {
            float fFloatValue2 = ((Number) it.next()).floatValue();
            float fAbs2 = Math.abs(f - fFloatValue2);
            if (fAbs2 < fAbs) {
                fFloatValue = fFloatValue2;
                fAbs = fAbs2;
            }
        }
        return fFloatValue;
    }

    public final float LIZIZ(float f) throws NumberFormatException {
        float f2 = 1000;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((this.f13957t * this.u) / f2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        float f3 = Float.parseFloat(str);
        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(((f - this.r) * this.u) / f2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        float f4 = Float.parseFloat(str2);
        if (f4 > f3) {
            return f3;
        }
        if (f4 < 0.0f) {
            return 0.0f;
        }
        return f4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerTimeRangeSelectView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.p = -1.0f;
        this.q = -1.0f;
        this.r = -1.0f;
        this.s = -1.0f;
        this.v = System.currentTimeMillis();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2115, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4ec_res_0x7f0ac559);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.a = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a99);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (AudioTrackView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4d__res_0x7f0ac555);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view = null;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, this);
        View view2 = this.e;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftMask");
            view2 = null;
        }
        view2.setTag("left_mask");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4d__res_0x7f0ac556);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, this);
        View view3 = this.f;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightMask");
            view3 = null;
        }
        view3.setTag("right_mask");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xpt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, this);
        View view4 = this.g;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleMask");
            view4 = null;
        }
        view4.setTag("middle_mask");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xpr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yzc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hqh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.j = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ood);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, this);
        View view5 = this.k;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftHandle");
            view5 = null;
        }
        view5.setTag("left_handle");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ooe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.f13956m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, this);
        View view6 = this.f13956m;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightHandle");
            view6 = null;
        }
        view6.setTag("right_handle");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xm6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, this);
        View view7 = this.o;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekSlide");
        } else {
            view = view7;
        }
        view.setTag("seek_slide");
        this.y = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        Object tag = v.getTag();
        if (!(tag instanceof String) || TextUtils.isEmpty((CharSequence) tag)) {
            return false;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    String str = (String) tag;
                    if (this.q >= 0.0f) {
                        float rawX = this.q + (event.getRawX() - this.p);
                        switch (str.hashCode()) {
                            case -1355545248:
                                if (str.equals("left_handle")) {
                                    float endX = this.r;
                                    if (rawX >= endX) {
                                        if ((getEndX() - rawX) * this.u < 100.0f) {
                                            C559490LqC.LIZIZ(10L);
                                            endX = getEndX() - (100.0f / this.u);
                                        } else {
                                            endX = rawX;
                                        }
                                    }
                                    float fLIZ = LIZ(rawX);
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    if ((jCurrentTimeMillis - this.v > ABManager.getInstance().getLongValue(true, "adsorption_duration", 31744, PageSessionHandleDelay.DEFAULT) || jCurrentTimeMillis - this.v <= 48) && getEndX() > fLIZ && Math.abs(rawX - fLIZ) <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                                        this.v = jCurrentTimeMillis;
                                        C559490LqC.LIZIZ(10L);
                                        endX = fLIZ;
                                    }
                                    View view = this.k;
                                    if (view == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("leftHandle");
                                        view = null;
                                    }
                                    View view2 = this.l;
                                    if (view2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("leftHandleContent");
                                        view2 = null;
                                    }
                                    view.setX(endX - view2.getMeasuredWidth());
                                    LIZLLL(endX);
                                    LJIIIIZZ();
                                    LJII();
                                    return true;
                                }
                                break;
                            case -55397078:
                                if (str.equals("seek_slide")) {
                                    LIZLLL(rawX);
                                    return true;
                                }
                                break;
                            case 421043030:
                                if (str.equals("middle_mask")) {
                                    float endX2 = getEndX() - getStartX();
                                    float f = this.r;
                                    if (rawX < f) {
                                        rawX = f;
                                    } else {
                                        float f2 = rawX + endX2;
                                        float f3 = this.s;
                                        if (f2 > f3) {
                                            rawX = f3 - endX2;
                                        }
                                    }
                                    View view3 = this.k;
                                    if (view3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("leftHandle");
                                        view3 = null;
                                    }
                                    View view4 = this.l;
                                    if (view4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("leftHandleContent");
                                        view4 = null;
                                    }
                                    view3.setX(rawX - view4.getMeasuredWidth());
                                    View view5 = this.f13956m;
                                    if (view5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("rightHandle");
                                        view5 = null;
                                    }
                                    float f4 = endX2 + rawX;
                                    View view6 = this.f13956m;
                                    if (view6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("rightHandle");
                                        view6 = null;
                                    }
                                    int measuredWidth = view6.getMeasuredWidth();
                                    View view7 = this.n;
                                    if (view7 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("rightHandleContent");
                                        view7 = null;
                                    }
                                    view5.setX(f4 - (measuredWidth - view7.getMeasuredWidth()));
                                    LIZLLL(rawX);
                                    LJIIIIZZ();
                                    LJII();
                                    return true;
                                }
                                break;
                            case 1857900971:
                                if (str.equals("right_handle")) {
                                    float startX = this.s;
                                    if (rawX <= startX) {
                                        if ((rawX - getStartX()) * this.u < 100.0f) {
                                            C559490LqC.LIZIZ(10L);
                                            startX = getStartX() + (100.0f / this.u);
                                        } else {
                                            startX = rawX;
                                        }
                                    }
                                    float fLIZ2 = LIZ(rawX);
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    if ((jCurrentTimeMillis2 - this.v > ABManager.getInstance().getLongValue(true, "adsorption_duration", 31744, PageSessionHandleDelay.DEFAULT) || jCurrentTimeMillis2 - this.v <= 48) && getStartX() < fLIZ2 && Math.abs(rawX - fLIZ2) <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                                        this.v = jCurrentTimeMillis2;
                                        C559490LqC.LIZIZ(10L);
                                        startX = fLIZ2;
                                    }
                                    View view8 = this.f13956m;
                                    if (view8 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("rightHandle");
                                        view8 = null;
                                    }
                                    View view9 = this.f13956m;
                                    if (view9 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("rightHandle");
                                        view9 = null;
                                    }
                                    int measuredWidth2 = view9.getMeasuredWidth();
                                    View view10 = this.n;
                                    if (view10 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("rightHandleContent");
                                        view10 = null;
                                    }
                                    view8.setX(startX - (measuredWidth2 - view10.getMeasuredWidth()));
                                    LIZLLL(startX);
                                    LJIIIIZZ();
                                    return true;
                                }
                                break;
                        }
                    }
                }
            } else {
                String str2 = (String) tag;
                this.p = -1.0f;
                switch (str2.hashCode()) {
                    case -1355545248:
                        if (!str2.equals("left_handle")) {
                            return true;
                        }
                        break;
                    case -55397078:
                        str2.equals("seek_slide");
                        return true;
                    case 421043030:
                        if (str2.equals("middle_mask")) {
                        }
                        break;
                    case 1857900971:
                        if (!str2.equals("right_handle")) {
                            return true;
                        }
                        break;
                    default:
                        return true;
                }
                int iLJFF = LJFF(getStartX());
                int iLJFF2 = LJFF(getEndX());
                InterfaceC288010BAm interfaceC288010BAm = this.x;
                if (interfaceC288010BAm != null) {
                    interfaceC288010BAm.LIZ(this.w, iLJFF, iLJFF2);
                }
                InterfaceC288010BAm interfaceC288010BAm2 = this.x;
                if (interfaceC288010BAm2 != null) {
                    interfaceC288010BAm2.LIZIZ(this.w);
                    return true;
                }
            }
        } else {
            String str3 = (String) tag;
            this.p = event.getRawX();
            switch (str3.hashCode()) {
                case -1387860177:
                    if (str3.equals("right_mask")) {
                        float x = event.getX();
                        View view11 = this.f;
                        if (view11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rightMask");
                            view11 = null;
                        }
                        setSeekSlideX(x + view11.getX());
                        InterfaceC288010BAm interfaceC288010BAm3 = this.x;
                        if (interfaceC288010BAm3 != null) {
                            interfaceC288010BAm3.seekTo(LJFF(getSeekSlideX()));
                            return true;
                        }
                    }
                    break;
                case -1355545248:
                    if (str3.equals("left_handle")) {
                        InterfaceC288010BAm interfaceC288010BAm4 = this.x;
                        if (interfaceC288010BAm4 != null) {
                            interfaceC288010BAm4.LIZ(this.w, 0, this.f13957t);
                        }
                        this.q = getStartX();
                        return true;
                    }
                    break;
                case -55397078:
                    if (str3.equals("seek_slide")) {
                        this.q = getSeekSlideX();
                        return true;
                    }
                    break;
                case 421043030:
                    if (str3.equals("middle_mask")) {
                        setSeekSlideX(event.getX());
                        InterfaceC288010BAm interfaceC288010BAm5 = this.x;
                        if (interfaceC288010BAm5 != null) {
                            interfaceC288010BAm5.seekTo(LJFF(getSeekSlideX()));
                        }
                        if (getStartX() - this.r < 5.0f && this.s - getEndX() < 5.0f) {
                            this.q = -1.0f;
                            return true;
                        }
                        InterfaceC288010BAm interfaceC288010BAm6 = this.x;
                        if (interfaceC288010BAm6 != null) {
                            interfaceC288010BAm6.LIZ(this.w, 0, this.f13957t);
                        }
                        this.q = getStartX();
                        return true;
                    }
                    break;
                case 1741753380:
                    if (str3.equals("left_mask")) {
                        float x2 = event.getX();
                        View view12 = this.e;
                        if (view12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("leftMask");
                            view12 = null;
                        }
                        setSeekSlideX(x2 + view12.getX());
                        InterfaceC288010BAm interfaceC288010BAm7 = this.x;
                        if (interfaceC288010BAm7 != null) {
                            interfaceC288010BAm7.seekTo(LJFF(getSeekSlideX()));
                            return true;
                        }
                    }
                    break;
                case 1857900971:
                    if (str3.equals("right_handle")) {
                        InterfaceC288010BAm interfaceC288010BAm8 = this.x;
                        if (interfaceC288010BAm8 != null) {
                            interfaceC288010BAm8.LIZ(this.w, 0, this.f13957t);
                        }
                        this.q = getEndX();
                        return true;
                    }
                    break;
                default:
                    return true;
            }
        }
        return true;
    }
}
