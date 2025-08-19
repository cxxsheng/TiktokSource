package com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.view;

import X.AbstractC676590QZa;
import X.C0DYU;
import X.C0U0M;
import X.C0XNL;
import X.C765610Tts;
import X.C769480U0h;
import Y.ATListenerS447S0200000_18;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.util.TypedValue;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.RecommendCoverExperiment2;
import com.ss.android.ugc.aweme.view.RadiusLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class NewChooseVideoCoverView extends FrameLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f12461m = 0;
    public Integer a;
    public int b;
    public long c;
    public Integer d;
    public Integer e;
    public final RecyclerView f;
    public final C0DYU g;
    public final C769480U0h h;
    public final ImageView i;
    public final View j;
    public C0U0M k;
    public final Lazy l;

    public final Integer getItemCount() {
        return this.a;
    }

    public final ImageView getRecommendImgTag() {
        return this.i;
    }

    public final Integer getRecommendTag() {
        return this.d;
    }

    public final Integer getShadowBackground() {
        return this.e;
    }

    public final long getVibrateInterval() {
        return this.c;
    }

    public final C769480U0h getVideoCoverStrokeView() {
        return this.h;
    }

    public final C0DYU getVideoCoverView() {
        return this.g;
    }

    private final float getOneThumbHeight() {
        return this.h.getMeasuredHeight();
    }

    public final RecyclerView.Adapter<RecyclerView.ViewHolder> getAdapter() {
        return this.f.getAdapter();
    }

    public final int getCoverFrameCount() {
        return this.h.getItemCount();
    }

    public final float getOneThumbWidth() {
        return this.h.getMeasuredWidth();
    }

    private final Vibrator getVibrator() {
        return (Vibrator) this.l.getValue();
    }

    public final int getAdsorbThreshold() {
        return (int) (getOneThumbWidth() / this.b);
    }

    public final void setAdsorbThreshold(int i) {
        this.b = i;
    }

    public final void setVibrateInterval(long j) {
        this.c = j;
    }

    public final void setOnScrollListener(C0U0M onScrollListener) {
        Intrinsics.checkNotNullParameter(onScrollListener, "onScrollListener");
        this.k = onScrollListener;
    }

    private final void setAdapterCurrentItem(int i) {
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = getAdapter();
        if (!(adapter instanceof AbstractC676590QZa)) {
            return;
        }
        adapter.getClass();
    }

    public final void setAdapter(RecyclerView.Adapter<RecyclerView.ViewHolder> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.f.setAdapter(adapter);
    }

    public final void setRecommendTag(Integer num) {
        if (num != null) {
            num.intValue();
            setFrameDrawBitmap(num.intValue());
        }
        this.d = num;
    }

    public final void setItemCount(Integer num) {
        C769480U0h c769480U0h = this.h;
        c769480U0h.setFixSize(num);
        c769480U0h.requestLayout();
        C0DYU c0dyu = this.g;
        c0dyu.setFixSize(num);
        c0dyu.requestLayout();
        this.a = num;
    }

    public final void setShadowBackground(Integer num) {
        this.e = num;
        if (num != null) {
            this.j.setBackgroundResource(num.intValue());
        } else {
            this.j.setBackgroundColor(0);
        }
    }

    private final void setFrameDrawBitmap(int i) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.outWidth = (int) getOneThumbWidth();
        options.outHeight = (int) getOneThumbHeight();
        this.h.setRecommendTag(BitmapFactory.decodeResource(getContext().getResources(), i, options));
    }

    public final float LIZ(float f) {
        float oneThumbWidth;
        float f2 = 2;
        if (f <= getOneThumbWidth() / f2) {
            return 0.0f;
        }
        if (f >= getMeasuredWidth() - (getOneThumbWidth() / f2)) {
            f = getMeasuredWidth();
            oneThumbWidth = getOneThumbWidth();
        } else {
            oneThumbWidth = getOneThumbWidth() / f2;
        }
        return f - oneThumbWidth;
    }

    public final void LIZLLL(float f) {
        this.h.animate().scaleX(f).scaleY(f).setDuration(100L).start();
        this.g.animate().scaleX(f).scaleY(f).setDuration(100L).start();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.pic9.v.NewChooseVideoCoverView", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_pick_view_NewChooseVideoCoverView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.pic9.v.NewChooseVideoCoverView", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_pick_view_NewChooseVideoCoverView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final float LIZIZ(float f) {
        float measuredWidth = f / (getMeasuredWidth() - getOneThumbWidth());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event.x= ");
        sb.append(f);
        sb.append(" percent=");
        sb.append(measuredWidth);
        C765610Tts.LIZ("NewCoverView", StringBuilderCache.release(sb));
        if (!RecommendCoverExperiment2.INSTANCE.isOpen() && measuredWidth > 0.9f) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("event.x= ");
            sb2.append(f);
            sb2.append(" percent>=0.9");
            C765610Tts.LIZ("NewCoverView", StringBuilderCache.release(sb2));
            return 0.9f;
        }
        return measuredWidth;
    }

    public final void setVideoCoverFrameView(Bitmap bitmap) {
        int i;
        int i2;
        int iWidth;
        int iHeight;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float oneThumbWidth = getOneThumbWidth();
            float oneThumbHeight = getOneThumbHeight();
            if (height * oneThumbWidth > width * oneThumbHeight) {
                i = (int) oneThumbHeight;
                i2 = (width * i) / height;
            } else {
                int i3 = (int) oneThumbWidth;
                i = (height * i3) / width;
                i2 = i3;
            }
            Rect rect = new Rect(0, 0, i2, i);
            if (rect.width() <= 0) {
                iWidth = (int) getOneThumbWidth();
            } else {
                iWidth = rect.width();
            }
            if (rect.height() <= 0) {
                iHeight = (int) getOneThumbHeight();
            } else {
                iHeight = rect.height();
            }
            if (iWidth > 0 && iHeight > 0) {
                RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iWidth, iHeight, true));
                Intrinsics.checkNotNullExpressionValue(roundedBitmapDrawableCreate, "create(...)");
                roundedBitmapDrawableCreate.setCornerRadius(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                this.g.setImageDrawable(roundedBitmapDrawableCreate);
            }
        }
    }

    public final void LJ(final float f, final int i) {
        if (getMeasuredWidth() <= 0) {
            if (i < 1) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0U0L
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJ(f, i + 1);
                    }
                });
            }
        } else {
            float measuredWidth = (getMeasuredWidth() - getOneThumbWidth()) * f;
            this.h.setX(measuredWidth);
            this.g.setX(measuredWidth);
            this.h.getX();
        }
    }

    public final void LIZJ(float f, boolean z) {
        if (z) {
            this.h.animate().translationX(f - this.h.getLeft()).setDuration(100L).start();
            this.g.animate().translationX(f - this.g.getLeft()).setDuration(100L).start();
        } else {
            this.h.setX(f);
            this.g.setX(f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewChooseVideoCoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 3;
        this.c = 500L;
        this.e = Integer.valueOf(R.drawable.__res_0x7f080a9c);
        RadiusLayout radiusLayout = new RadiusLayout(context, attributeSet, 0);
        radiusLayout.setRoundDp(6.0f);
        RecyclerView recyclerView = new RecyclerView(context, attributeSet);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.setHasFixedSize(true);
        this.f = recyclerView;
        C0DYU c0dyu = new C0DYU(context);
        c0dyu.setScaleType(ImageView.ScaleType.CENTER_CROP);
        c0dyu.setVisibility(4);
        this.g = c0dyu;
        C769480U0h c769480U0h = new C769480U0h(context);
        c769480U0h.setVisibility(4);
        c769480U0h.setStrokeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
        this.h = c769480U0h;
        this.i = new ImageView(context);
        View view = new View(context, attributeSet);
        view.setBackgroundResource(R.drawable.__res_0x7f080f22);
        this.j = view;
        this.l = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS849S0100000_18(context, 68));
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        addView(radiusLayout, layoutParams);
        radiusLayout.addView(recyclerView, layoutParams);
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        addView(c0dyu, layoutParams2);
        addView(c769480U0h, layoutParams2);
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = -1.0f;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS447S0200000_18(this, floatRef, 0));
    }
}
