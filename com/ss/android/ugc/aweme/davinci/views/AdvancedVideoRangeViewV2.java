package com.ss.android.ugc.aweme.davinci.views;

import X.C0MCY;
import X.C0XNL;
import X.C1F84;
import X.C1HDK;
import X.C1HDO;
import X.C683020Qjx;
import X.C694510R5y;
import X.C783770Ui4;
import X.C793180UxF;
import Y.ASListenerS37S0100000_51;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.views.AdvancedVideoRangeViewV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.ALambdaS987S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class AdvancedVideoRangeViewV2 extends ConstraintLayout {
    public final RecyclerView a;
    public final MoveCursorImageViewV2 b;
    public final TextView c;
    public final View d;
    public float e;
    public final C1F84 f;
    public ImmutableFrameAdapterV2 g;
    public C1HDO h;
    public int i;
    public boolean j;
    public boolean k;
    public C1HDK l;

    /* renamed from: m, reason: collision with root package name */
    public C694510R5y<Long> f9303m;
    public C694510R5y<Long> n;
    public C694510R5y<Long> o;

    public final C694510R5y<Long> getCurStartTimeEvent() {
        return this.f9303m;
    }

    public final C1HDK getCursorTouchListener() {
        return this.l;
    }

    public final C694510R5y<Long> getOnScrollTouchUp() {
        return this.o;
    }

    public final C694510R5y<Long> getRangeSeekEvent() {
        return this.n;
    }

    public final float getCursorOffsetX() {
        return this.b.getTranslationX();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.LIZ();
    }

    public final void setCursorTouchListener(C1HDK c1hdk) {
        this.l = c1hdk;
    }

    public final void setCurStartTimeEvent(C694510R5y<Long> c694510R5y) {
        Intrinsics.checkNotNullParameter(c694510R5y, "<set-?>");
        this.f9303m = c694510R5y;
    }

    public final void setCursorOffsetX(float f) {
        this.b.setTranslationX(f);
    }

    public final void setOnScrollTouchUp(C694510R5y<Long> c694510R5y) {
        Intrinsics.checkNotNullParameter(c694510R5y, "<set-?>");
        this.o = c694510R5y;
    }

    public final void setRangeSeekEvent(C694510R5y<Long> c694510R5y) {
        Intrinsics.checkNotNullParameter(c694510R5y, "<set-?>");
        this.n = c694510R5y;
    }

    public final void D1(long j) {
        if (!this.k) {
            return;
        }
        final float fMin = Math.min(Math.max((this.e * j) - this.i, 0.0f), this.d.getWidth());
        final float cursorOffsetX = getCursorOffsetX();
        while (true) {
            cursorOffsetX += 3.0f;
            if (cursorOffsetX < fMin) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1HDI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.setCursorOffsetX(cursorOffsetX);
                    }
                });
            } else {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1HDJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.setCursorOffsetX(fMin);
                    }
                });
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dav.vie3.AdvancedVideoRangeViewV2", "com_ss_android_ugc_aweme_davinci_views_AdvancedVideoRangeViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdvancedVideoRangeViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void E1(C1HDO segment, final long j) {
        long j2;
        Intrinsics.checkNotNullParameter(segment, "segment");
        int i = 1;
        double d = 1000;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf((segment.LJ / d) / d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(((segment.LIZLLL - segment.LIZJ) / d) / d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        TextView textView = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("s/");
        sb.append(str);
        sb.append('s');
        textView.setText(StringBuilderCache.release(sb));
        this.h = segment;
        float f = C793180UxF.LIZ / (segment.LIZLLL - segment.LIZJ);
        this.e = f;
        int i2 = (int) (j * f);
        this.i = i2;
        this.f9303m.LJI(Long.valueOf(MathKt__MathJVMKt.roundToLong(i2 / f)));
        this.j = false;
        this.a.scrollTo(0, 0);
        setCursorOffsetX(0.0f);
        float f2 = C793180UxF.LIZJ / this.e;
        float f3 = segment.LJ / f2;
        C0MCY c0mcy = C0MCY.LIZ;
        String str3 = segment.LIZIZ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zLJ = C0MCY.LJ(context, null, str3);
        ArrayList arrayList = new ArrayList();
        double d2 = f3;
        int iCeil = (int) Math.ceil(d2);
        int i3 = 0;
        while (i3 < iCeil) {
            float f4 = 1.0f;
            if (i3 == ((int) Math.ceil(d2)) - i) {
                float f5 = f3 - ((int) f3);
                if (f5 != 0.0f) {
                    f4 = f5;
                }
            }
            String str4 = segment.LIZIZ;
            if (zLJ) {
                j2 = 0;
            } else {
                j2 = (long) (i3 * f2);
            }
            arrayList.add(new C783770Ui4(f4, segment.LJI, segment.LJII, j2, str4, zLJ));
            i3++;
            i = 1;
        }
        ImmutableFrameAdapterV2 immutableFrameAdapterV2 = new ImmutableFrameAdapterV2(this.f);
        this.g = immutableFrameAdapterV2;
        this.a.setAdapter(immutableFrameAdapterV2);
        ImmutableFrameAdapterV2 immutableFrameAdapterV22 = this.g;
        if (immutableFrameAdapterV22 != null) {
            ((ArrayList) immutableFrameAdapterV22.b).clear();
            ((ArrayList) immutableFrameAdapterV22.b).addAll(arrayList);
            immutableFrameAdapterV22.notifyDataSetChanged();
        }
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.1HDH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AdvancedVideoRangeViewV2 advancedVideoRangeViewV2 = this.a;
                advancedVideoRangeViewV2.a.scrollBy((int) (j * advancedVideoRangeViewV2.e), 0);
                this.a.j = true;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedVideoRangeViewV2(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new C1F84(new C683020Qjx());
        this.k = true;
        this.f9303m = new C694510R5y<>();
        this.n = new C694510R5y<>();
        this.o = new C694510R5y<>();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d01e3, this, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jj7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4p__res_0x7f0ac736);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        int i2 = (C793180UxF.LJ - C793180UxF.LIZ) / 2;
        recyclerView.setPadding(i2, getPaddingTop(), i2, getPaddingBottom());
        recyclerView.setClipToPadding(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hfq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        MoveCursorImageViewV2 moveCursorImageViewV2 = (MoveCursorImageViewV2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.b = moveCursorImageViewV2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hfr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        moveCursorImageViewV2.setOnMoveListener(new ALambdaS987S0100000_51(this, 39));
        moveCursorImageViewV2.setOnMoveDownListener(new ALambdaS935S0100000_51(this, 179));
        moveCursorImageViewV2.setOnMoveUpListener(new ALambdaS935S0100000_51(this, 180));
        recyclerView.addOnScrollListener(new ASListenerS37S0100000_51(this, 5));
    }
}
