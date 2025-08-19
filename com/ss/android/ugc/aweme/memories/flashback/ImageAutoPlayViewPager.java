package com.ss.android.ugc.aweme.memories.flashback;

import X.C0XNL;
import X.C812700Vnd;
import Y.AConsumerS107S0100000_20;
import Y.AUListenerS25S0101000_20;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.memories.flashback.ImageAutoPlayViewPager;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ImageAutoPlayViewPager extends ViewPager {
    public final List<View> a;
    public final List<String> b;
    public final C812700Vnd c;
    public Disposable d;
    public ValueAnimator e;
    public Field f;
    public boolean g;
    public long h;
    public LoopType i;
    public long j;
    public boolean k;
    public final Lazy l;

    public final boolean getAutoPlayEnable() {
        return this.g;
    }

    public final long getAutoPlayInterval() {
        return this.h;
    }

    public final boolean getEnableScroll() {
        return this.k;
    }

    public final long getFakeDragDuration() {
        return this.j;
    }

    public final LoopType getLoopType() {
        return this.i;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJIIIIZZ(true);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class LoopType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoopType[] $VALUES;
        public static final LoopType ALPHA_ANIM;
        public static final LoopType SCROLL_ANIM;

        public static EnumEntries<LoopType> getEntries() {
            return $ENTRIES;
        }

        public static LoopType[] values() {
            return (LoopType[]) $VALUES.clone();
        }

        static {
            LoopType loopType = new LoopType("ALPHA_ANIM", 0);
            ALPHA_ANIM = loopType;
            LoopType loopType2 = new LoopType("SCROLL_ANIM", 1);
            SCROLL_ANIM = loopType2;
            LoopType[] loopTypeArr = {loopType, loopType2};
            $VALUES = loopTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loopTypeArr);
        }

        public static LoopType valueOf(String str) {
            return (LoopType) Enum.valueOf(LoopType.class, str);
        }

        public LoopType(String str, int i) {
        }
    }

    public final AUListenerS25S0101000_20 getDragUpdateListener() {
        return (AUListenerS25S0101000_20) this.l.getValue();
    }

    public final Field getViewPagerItems() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mItems");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.fla16.ima48", "gvpag1ite", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.g && ((ArrayList) this.a).size() > 0) {
            LJII();
        }
    }

    public final void LJII() {
        LJIIIIZZ(false);
        if (!this.g) {
            return;
        }
        this.d = Observable.interval(2000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 252), 40), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(162), 40));
    }

    public final void setEnableScroll(boolean z) {
        this.k = z;
    }

    public final void setFakeDragDuration(long j) {
        this.j = j;
    }

    public final void setAutoPlayEnable(boolean z) {
        this.g = z;
        if (z) {
            LJII();
        } else {
            LJIIIIZZ(false);
        }
    }

    public final void setAutoPlayInterval(long j) {
        if (j < 1000) {
            j = 1000;
        }
        this.h = j;
    }

    public final void LJIIIIZZ(boolean z) {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = null;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.e = null;
        if (z) {
            getCount();
            setCurrentItem(0, false);
        }
    }

    public final void setLoopType(LoopType value) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(value, "value");
        this.i = value;
        if (value == LoopType.ALPHA_ANIM) {
            setPageTransformer(false, new ViewPager.PageTransformer() { // from class: X.08iQ
                @Override // androidx.viewpager.widget.ViewPager.PageTransformer
                public final void transformPage(View page, float f) {
                    Boolean bool;
                    Intrinsics.checkNotNullParameter(page, "page");
                    if (!(page instanceof ViewGroup)) {
                        return;
                    }
                    ViewGroup viewGroup = (ViewGroup) page;
                    Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 1).getTag();
                    if (tag instanceof Boolean) {
                        bool = (Boolean) tag;
                    } else {
                        bool = null;
                    }
                    if (bool != null && bool.booleanValue()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 1).setTag(null);
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 1).setAlpha(1.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 1).setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 1).animate().alpha(0.0f).setDuration(1000L).setInterpolator(new DecelerateInterpolator());
                }
            });
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.k && super.onInterceptTouchEvent(motionEvent)) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.fla16.ima48", "com_ss_android_ugc_aweme_memories_flashback_ImageAutoPlayViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.k && super.onTouchEvent(motionEvent)) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.fla16.ima48", "com_ss_android_ugc_aweme_memories_flashback_ImageAutoPlayViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Vnd] */
    public ImageAutoPlayViewPager(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new PagerAdapter() { // from class: X.0Vnd
            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getItemPosition(Object object) {
                Intrinsics.checkNotNullParameter(object, "object");
                return -2;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final boolean isViewFromObject(View view, Object object) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(object, "object");
                return view == object;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                if ((!this.a.a.isEmpty()) && this.a.getLoopType() == ImageAutoPlayViewPager.LoopType.SCROLL_ANIM) {
                    return ((ArrayList) this.a.a).size() * LivePhotoEditExperiments.DEFAULT;
                }
                return ((ArrayList) this.a.a).size();
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final Object instantiateItem(ViewGroup container, int i) {
                Intrinsics.checkNotNullParameter(container, "container");
                if ((!this.a.a.isEmpty()) && this.a.getLoopType() == ImageAutoPlayViewPager.LoopType.SCROLL_ANIM) {
                    ImageAutoPlayViewPager imageAutoPlayViewPager = this.a;
                    String str = (String) ((ArrayList) imageAutoPlayViewPager.b).get(i % ((ArrayList) imageAutoPlayViewPager.a).size());
                    Context context2 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    Intrinsics.checkNotNullParameter(str, "<this>");
                    SmartImageView smartImageView = new SmartImageView(context2);
                    smartImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.display();
                    container.addView(smartImageView);
                    return smartImageView;
                }
                List<View> list = this.a.a;
                View view = (View) ((ArrayList) list).get(i % ((ArrayList) list).size());
                if (Intrinsics.areEqual(container, view.getParent())) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
                }
                container.addView(view);
                return view;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final void destroyItem(ViewGroup container, int i, Object object) {
                View view;
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(object, "object");
                if ((object instanceof View) && (view = (View) object) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
                }
            }
        };
        setClickable(false);
        setOffscreenPageLimit(1);
        setImportantForAccessibility(2);
        this.g = true;
        this.h = 2000L;
        this.i = LoopType.SCROLL_ANIM;
        this.j = 700L;
        this.l = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 506));
    }
}
