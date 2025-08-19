package com.ss.android.ugc.aweme.shortvideo.scan.record.tag;

import X.C04AB;
import X.C0XNL;
import X.C1373670lk2;
import X.C698530RLk;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes9.dex */
public final class ScanTagView extends FrameLayout {
    public final DuxRadiusImageView a;
    public final DuxRadiusImageView b;
    public final DuxRadiusImageView c;
    public final DuxRadiusImageView d;
    public final DuxTextView e;
    public final DuxImageView f;
    public final View g;
    public final View h;
    public final float i;
    public final float j;
    public DotDirection k;
    public DotDirection l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f12532m;
    public final Lazy n;
    public boolean o;
    public final float p;
    public final float q;
    public final float r;
    public final AnimatorSet s;

    /* renamed from: t, reason: collision with root package name */
    public final AnimatorSet f12533t;

    public final boolean getHasPic() {
        return this.o;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DotDirection {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DotDirection[] $VALUES;
        public static final DotDirection BOTTOM;
        public static final DotDirection LEFT;
        public static final DotDirection RIGHT;
        public static final DotDirection TOP;

        public static EnumEntries<DotDirection> getEntries() {
            return $ENTRIES;
        }

        public static DotDirection[] values() {
            return (DotDirection[]) $VALUES.clone();
        }

        static {
            DotDirection dotDirection = new DotDirection("LEFT", 0);
            LEFT = dotDirection;
            DotDirection dotDirection2 = new DotDirection("RIGHT", 1);
            RIGHT = dotDirection2;
            DotDirection dotDirection3 = new DotDirection("TOP", 2);
            TOP = dotDirection3;
            DotDirection dotDirection4 = new DotDirection("BOTTOM", 3);
            BOTTOM = dotDirection4;
            DotDirection[] dotDirectionArr = {dotDirection, dotDirection2, dotDirection3, dotDirection4};
            $VALUES = dotDirectionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dotDirectionArr);
        }

        public static DotDirection valueOf(String str) {
            return (DotDirection) Enum.valueOf(DotDirection.class, str);
        }

        public DotDirection(String str, int i) {
        }
    }

    private final Vibrator getVibrator() {
        return (Vibrator) this.n.getValue();
    }

    public final void LIZ() {
        this.f12532m = null;
        this.o = false;
        DuxRadiusImageView duxRadiusImageView = this.a;
        if (duxRadiusImageView != null) {
            duxRadiusImageView.setImageBitmap(null);
        }
        View view = this.g;
        if (view != null) {
            view.setVisibility(8);
        }
        this.f12533t.cancel();
        this.s.cancel();
    }

    public final void setHasPic(boolean z) {
        this.o = z;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View view = this.h;
        if (view != null) {
            C1373670lk2.LJ(view, 1500, new ALambdaS541S0200000_16(onClickListener, this, 66));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sca.rec.tag.sca43", "com_ss_android_ugc_aweme_shortvideo_scan_record_tag_ScanTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanTagView(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = DotDirection.LEFT;
        this.l = DotDirection.TOP;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 635));
        float fLIZ = C04AB.LIZ(getContext(), 12.0f);
        this.p = fLIZ;
        float fLIZ2 = C04AB.LIZ(getContext(), 6.0f);
        this.q = fLIZ2;
        float fLIZ3 = C04AB.LIZ(getContext(), 3.0f);
        this.r = fLIZ3;
        AnimatorSet animatorSet = new AnimatorSet();
        this.s = animatorSet;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f12533t = animatorSet2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d69, this, true);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oiv);
        DuxRadiusImageView duxRadiusImageView = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ngw);
        this.a = duxRadiusImageView;
        if (duxRadiusImageView != null) {
            duxRadiusImageView.setRadius(UiSizeChangeExtKt.dp(8, getContext()));
        }
        DuxRadiusImageView duxRadiusImageView2 = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ngs);
        this.b = duxRadiusImageView2;
        if (duxRadiusImageView2 != null) {
            duxRadiusImageView2.setRadius(fLIZ3);
        }
        DuxRadiusImageView duxRadiusImageView3 = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ngu);
        this.c = duxRadiusImageView3;
        if (duxRadiusImageView3 != null) {
            duxRadiusImageView3.setRadius(fLIZ2);
        }
        DuxRadiusImageView duxRadiusImageView4 = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ngt);
        this.d = duxRadiusImageView4;
        if (duxRadiusImageView4 != null) {
            duxRadiusImageView4.setRadius(fLIZ);
        }
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._27__res_0x7f0abd73);
        this.f = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lmk);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wi0);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.i = C04AB.LIZ(getContext(), 62.0f);
        this.j = C04AB.LIZ(getContext(), 40.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxRadiusImageView4, "scaleX", 1.0f, 0.5f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(duxRadiusImageView4, "scaleY", 1.0f, 0.5f);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(2);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(1000L);
        animatorSet2.playTogether(ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "scaleY", 0.0f, 1.0f));
        animatorSet2.setDuration(500L);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        DuxTextView duxTextView = this.e;
        if (duxTextView != null) {
            duxTextView.getLayoutParams();
            duxTextView.setGravity(16);
            duxTextView.setTextSize(2, 14.0f);
        }
        DuxImageView duxImageView = this.f;
        if (duxImageView != null) {
            ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = MathKt__MathJVMKt.roundToInt(C698530RLk.LIZIZ());
                layoutParams.height = MathKt__MathJVMKt.roundToInt(C698530RLk.LIZIZ());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x031b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(float r26, float r27, android.graphics.RectF r28, com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem r29, X.C0RLX r30) {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.scan.record.tag.ScanTagView.LIZIZ(float, float, android.graphics.RectF, com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem, X.0RLX):boolean");
    }
}
