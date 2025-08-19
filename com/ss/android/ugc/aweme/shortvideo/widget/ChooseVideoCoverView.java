package com.ss.android.ugc.aweme.shortvideo.widget;

import X.C0QZY;
import X.C0SBM;
import X.C0XNL;
import X.C1105804Eb;
import Y.AConsumerS104S0100000_17;
import Y.ATListenerS623S0100000_17;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class ChooseVideoCoverView extends FrameLayout {
    public Integer a;
    public Function4<? super Float, ? super Float, ? super Float, ? super Float, Float> b;
    public Integer c;
    public int d;
    public boolean e;
    public long f;
    public Integer g;
    public Integer h;
    public boolean i;
    public final RecyclerView j;
    public final C1105804Eb k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public C0SBM f12639m;
    public final PublishSubject<MotionEvent> n;
    public final Lazy o;
    public boolean p;

    public final Integer getAutoAdsorb() {
        return this.c;
    }

    public final boolean getEnableVibrate() {
        return this.e;
    }

    public final Integer getItemCount() {
        return this.a;
    }

    public final Function4<Float, Float, Float, Float, Float> getOnMoveResult() {
        return this.b;
    }

    public final Integer getRecommendTag() {
        return this.g;
    }

    public final boolean getScrollLimit() {
        return this.i;
    }

    public final Integer getShadowBackground() {
        return this.h;
    }

    public final long getVibrateInterval() {
        return this.f;
    }

    public final C1105804Eb getVideoCoverView() {
        return this.k;
    }

    public final RecyclerView.Adapter<RecyclerView.ViewHolder> getAdapter() {
        return this.j.getAdapter();
    }

    public final int getCoverFrameCount() {
        return this.k.getItemCount();
    }

    public final float getOneThumbWidth() {
        return this.k.getMeasuredWidth();
    }

    private final Vibrator getVibrator() {
        return (Vibrator) this.o.getValue();
    }

    public final int getAdsorbThreshold() {
        return (int) (getOneThumbWidth() / this.d);
    }

    private final float getOneThumbHeight() {
        float measuredHeight = getMeasuredHeight();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return measuredHeight - (2 * UIUtils.dip2Px(context, 2.0f));
    }

    public final void LJI() {
        int childCount = this.j.getChildCount();
        if (childCount <= 0) {
            return;
        }
        float x = this.k.getX();
        int i = 0;
        do {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.j, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                float x2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getX();
                if (Math.abs(x2 - x) <= getAdsorbThreshold()) {
                    setAdapterCurrentItem(i);
                    return;
                } else if (x2 > x) {
                    return;
                } else {
                    i++;
                }
            } else {
                return;
            }
        } while (i < childCount);
    }

    public final void LJII() {
        if (this.e && !this.p) {
            if (Build.VERSION.SDK_INT >= 26) {
                getVibrator().vibrate(VibrationEffect.createOneShot(35L, -1));
            } else {
                getVibrator().vibrate(35L);
            }
            this.p = true;
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0SBZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.p = false;
                }
            }, this.f);
        }
    }

    public final float getVideoCoverViewCenterX() {
        int i;
        if (getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            i = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        } else {
            i = 0;
        }
        return this.k.getX() + (getOneThumbWidth() / 2) + i;
    }

    public final void setAdsorbThreshold(int i) {
        this.d = i;
    }

    public final void setAutoAdsorb(Integer num) {
        this.c = num;
    }

    public final void setEnableVibrate(boolean z) {
        this.e = z;
    }

    public final void setOnMoveResult(Function4<? super Float, ? super Float, ? super Float, ? super Float, Float> function4) {
        this.b = function4;
    }

    public final void setScrollLimit(boolean z) {
        this.i = z;
    }

    public final void setVibrateInterval(long j) {
        this.f = j;
    }

    public final void setOnScrollListener(C0SBM onScrollListener) {
        Intrinsics.checkNotNullParameter(onScrollListener, "onScrollListener");
        this.f12639m = onScrollListener;
    }

    private final void setAdapterCurrentItem(int i) {
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = getAdapter();
        if (!(adapter instanceof C0QZY)) {
            return;
        }
        adapter.getClass();
    }

    public final void setAdapter(RecyclerView.Adapter<RecyclerView.ViewHolder> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.j.setAdapter(adapter);
    }

    public final void setItemCount(Integer num) {
        C1105804Eb c1105804Eb = this.k;
        c1105804Eb.setFixSize(num);
        c1105804Eb.requestLayout();
        this.a = num;
    }

    public final void setRecommendTag(Integer num) {
        if (num != null) {
            num.intValue();
            setFrameDrawBitmap(num.intValue());
        }
        this.g = num;
    }

    public final void LJFF(float f) {
        this.k.animate().scaleX(f).scaleY(f).setDuration(100L).start();
    }

    public final void setShadowBackground(Integer num) {
        this.h = num;
        if (num != null) {
            this.l.setBackgroundResource(num.intValue());
        } else {
            this.l.setBackgroundColor(0);
        }
    }

    public final void setVideoCoverXPercent(float f) {
        this.k.setX(RangesKt___RangesKt.coerceAtMost(getMeasuredWidth() * f, getMeasuredWidth() - getOneThumbWidth()));
        LJI();
    }

    public final void setVideoCoverXWithPercent(float f) {
        this.k.setX((getMeasuredWidth() - getOneThumbWidth()) * f);
    }

    private final void setFrameDrawBitmap(int i) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.outWidth = (int) getOneThumbWidth();
        options.outHeight = (int) getOneThumbHeight();
        this.k.setRecommendTag(BitmapFactory.decodeResource(getContext().getResources(), i, options));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.ChooseVideoCoverView", "com_ss_android_ugc_aweme_shortvideo_widget_ChooseVideoCoverView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.ChooseVideoCoverView", "com_ss_android_ugc_aweme_shortvideo_widget_ChooseVideoCoverView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setVideoCoverXWithIndex(int i) {
        int itemCount;
        RecyclerView.Adapter adapter = this.j.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = -1;
        }
        if (i > itemCount) {
            return;
        }
        Integer num = this.c;
        if (num != null && i == num.intValue()) {
            this.k.LIZJ(true);
        }
        this.k.setX(getOneThumbWidth() * i);
        setAdapterCurrentItem(i);
    }

    public final float LIZ(float f) {
        float oneThumbWidth;
        float f2;
        Function4<? super Float, ? super Float, ? super Float, ? super Float, Float> function4 = this.b;
        if (function4 != null) {
            return function4.invoke(Float.valueOf(f), Float.valueOf(getOneThumbWidth()), Float.valueOf(getMeasuredWidth()), Float.valueOf(getX())).floatValue();
        }
        if (f <= getOneThumbWidth()) {
            f2 = 0.0f;
        } else {
            if (f >= getMeasuredWidth() - (getOneThumbWidth() / 2)) {
                f = getMeasuredWidth();
                oneThumbWidth = getOneThumbWidth();
            } else {
                oneThumbWidth = getOneThumbWidth();
            }
            f2 = f - oneThumbWidth;
        }
        float measuredWidth = f2 / (getMeasuredWidth() - getOneThumbWidth());
        if (measuredWidth <= 0.9f) {
            return measuredWidth;
        }
        return 0.9f;
    }

    public final float LJ(MotionEvent motionEvent) {
        float fLIZLLL;
        float x = motionEvent.getX();
        if (LIZJ(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(x, getX()), getX() + getMeasuredWidth()) - (getOneThumbWidth() / 2), getX()), getAdsorbThreshold(), true)) {
            LJII();
            RecyclerView recyclerView = this.j;
            Integer num = this.c;
            Intrinsics.checkNotNull(num);
            fLIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, num.intValue()).getX() + getX();
            this.k.LIZJ(true);
            C1105804Eb c1105804Eb = this.k;
            RecyclerView recyclerView2 = this.j;
            Integer num2 = this.c;
            Intrinsics.checkNotNull(num2);
            c1105804Eb.setX(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView2, num2.intValue()).getX());
        } else {
            this.k.LIZJ(false);
            fLIZLLL = LIZLLL(x);
        }
        LJI();
        return fLIZLLL;
    }

    public final void setVideoCoverFrameView(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Rect rectLIZIZ = LIZIZ(bitmap.getWidth(), bitmap.getHeight());
        RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, rectLIZIZ.width(), rectLIZIZ.height(), true));
        Intrinsics.checkNotNullExpressionValue(roundedBitmapDrawableCreate, "create(...)");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        roundedBitmapDrawableCreate.setCornerRadius(UIUtils.dip2Px(context, 2.0f));
        this.k.setImageDrawable(roundedBitmapDrawableCreate);
    }

    public final float LIZLLL(float f) {
        float oneThumbWidth = f - getOneThumbWidth();
        if (f <= getOneThumbWidth()) {
            oneThumbWidth = 0.0f;
        }
        float f2 = 2;
        if (f >= getMeasuredWidth() - (getOneThumbWidth() / f2)) {
            oneThumbWidth = getMeasuredWidth() - getOneThumbWidth();
        }
        if (!this.i) {
            oneThumbWidth = f - getOneThumbWidth();
        }
        if (LIZJ(RangesKt___RangesKt.coerceAtLeast(f - (getOneThumbWidth() / f2), getX()), 0, false)) {
            LJII();
            this.k.LIZJ(true);
        } else {
            this.k.LIZJ(false);
        }
        this.k.setX(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(oneThumbWidth, getMeasuredWidth() - getOneThumbWidth()), 0.0f));
        if (oneThumbWidth == f - getOneThumbWidth()) {
            return RangesKt___RangesKt.coerceAtLeast(f - (getOneThumbWidth() / f2), 0.0f);
        }
        return oneThumbWidth;
    }

    public final Rect LIZIZ(int i, int i2) {
        int i3;
        int i4;
        float oneThumbWidth = getOneThumbWidth();
        float oneThumbHeight = getOneThumbHeight();
        if (i2 * oneThumbWidth > i * oneThumbHeight) {
            i3 = (int) oneThumbHeight;
            i4 = (i * i3) / i2;
        } else {
            int i5 = (int) oneThumbWidth;
            i3 = (i2 * i5) / i;
            i4 = i5;
        }
        return new Rect(0, 0, i4, i3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseVideoCoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = 3;
        this.f = 500L;
        this.h = Integer.valueOf(R.drawable.__res_0x7f080a9c);
        this.i = true;
        RecyclerView recyclerView = new RecyclerView(context, attributeSet);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.setHasFixedSize(true);
        this.j = recyclerView;
        C1105804Eb c1105804Eb = new C1105804Eb(context);
        c1105804Eb.setScaleType(ImageView.ScaleType.CENTER_CROP);
        c1105804Eb.setVisibility(4);
        c1105804Eb.setStrokeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061c03));
        this.k = c1105804Eb;
        View view = new View(context, attributeSet);
        view.setBackgroundResource(R.drawable.__res_0x7f080a9c);
        this.l = view;
        PublishSubject<MotionEvent> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.n = publishSubjectCreate;
        final AFLambdaS373S0000000_17 aFLambdaS373S0000000_17 = AFLambdaS373S0000000_17.get$arr$(67);
        Observable<MotionEvent> observableFilter = publishSubjectCreate.filter(new Predicate(aFLambdaS373S0000000_17) { // from class: X.0SBY
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS373S0000000_17, "function");
                this.a = aFLambdaS373S0000000_17;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        });
        final AFLambdaS373S0000000_17 aFLambdaS373S0000000_172 = AFLambdaS373S0000000_17.get$arr$(68);
        Observable<MotionEvent> observableFilter2 = publishSubjectCreate.filter(new Predicate(aFLambdaS373S0000000_172) { // from class: X.0SBY
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS373S0000000_172, "function");
                this.a = aFLambdaS373S0000000_172;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        });
        final AFLambdaS373S0000000_17 aFLambdaS373S0000000_173 = AFLambdaS373S0000000_17.get$arr$(69);
        Observable<MotionEvent> observableFilter3 = publishSubjectCreate.filter(new Predicate(aFLambdaS373S0000000_173) { // from class: X.0SBY
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS373S0000000_173, "function");
                this.a = aFLambdaS373S0000000_173;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        });
        final AFLambdaS373S0000000_17 aFLambdaS373S0000000_174 = AFLambdaS373S0000000_17.get$arr$(66);
        Observable<MotionEvent> observableFilter4 = publishSubjectCreate.filter(new Predicate(aFLambdaS373S0000000_174) { // from class: X.0SBY
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS373S0000000_174, "function");
                this.a = aFLambdaS373S0000000_174;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        });
        this.o = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS848S0100000_17(context, 239));
        addView(recyclerView, new FrameLayout.LayoutParams(-1, -1));
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        addView(c1105804Eb, new FrameLayout.LayoutParams(-1, -1));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS623S0100000_17(this, 5));
        observableFilter.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 213), 10));
        observableFilter2.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 214), 10));
        observableFilter3.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 215), 10));
        observableFilter4.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 212), 10));
    }

    public final boolean LIZJ(float f, int i, boolean z) {
        Integer num = this.c;
        if (num == null) {
            return false;
        }
        num.intValue();
        RecyclerView recyclerView = this.j;
        Integer num2 = this.c;
        Intrinsics.checkNotNull(num2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, num2.intValue());
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
            return false;
        }
        float x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getX() + getX();
        getOneThumbWidth();
        if (z) {
            float f2 = i;
            if (f < x - f2 || f > x + f2) {
                return false;
            }
        } else {
            float f3 = i;
            if (f != x - f3 && f != x + f3) {
                return false;
            }
        }
        return true;
    }
}
