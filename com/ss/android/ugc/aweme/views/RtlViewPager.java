package com.ss.android.ugc.aweme.views;

import X.C0XNL;
import X.C1ASJ;
import X.C1ASQ;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.views.RtlViewPager;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class RtlViewPager extends ViewPager {
    public int a;
    public final HashMap<ViewPager.OnPageChangeListener, C1ASJ> b;
    public boolean c;

    public final boolean isRtl() {
        if (this.a == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public PagerAdapter getAdapter() {
        C1ASQ c1asq = (C1ASQ) super.getAdapter();
        if (c1asq == null) {
            return null;
        }
        return c1asq.a;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.a);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public int getCurrentItem() {
        int currentItem = super.getCurrentItem();
        if (super.getAdapter() != null && isRtl()) {
            return (r1.getCount() - currentItem) - 1;
        }
        return currentItem;
    }

    public int getItemCount() {
        if (getAdapter() == null) {
            return 0;
        }
        return getAdapter().getCount();
    }

    public void setCheckScrollXWhenIdle(boolean z) {
        this.c = z;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        C1ASJ c1asj = new C1ASJ(this, onPageChangeListener);
        this.b.put(onPageChangeListener, c1asj);
        super.addOnPageChangeListener(c1asj);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        super.removeOnPageChangeListener(this.b.get(onPageChangeListener));
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setAdapter(final PagerAdapter pagerAdapter) throws Resources.NotFoundException {
        if (pagerAdapter != null) {
            pagerAdapter = new C1ASQ(pagerAdapter) { // from class: X.1ASR
                @Override // X.C1ASQ, androidx.fragment.app.FragmentPagerAdapter
                public final Fragment getItem(int i) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    return super.getItem(i);
                }

                @Override // androidx.fragment.app.FragmentPagerAdapter
                public final long getItemId(int i) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    return super.getItemId(i);
                }

                @Override // X.C1ASQ, androidx.viewpager.widget.PagerAdapter
                public final int getItemPosition(Object obj) {
                    int itemPosition = super.getItemPosition(obj);
                    if (this.b.isRtl()) {
                        if (itemPosition != -1 && itemPosition != -2) {
                            return (getCount() - itemPosition) - 1;
                        }
                        return -2;
                    }
                    return itemPosition;
                }

                @Override // X.C1ASQ, androidx.viewpager.widget.PagerAdapter
                public final CharSequence getPageTitle(int i) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    return super.getPageTitle(i);
                }

                @Override // X.C1ASQ, androidx.viewpager.widget.PagerAdapter
                public final float getPageWidth(int i) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    return super.getPageWidth(i);
                }

                @Override // X.C1ASQ, androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
                public final Object instantiateItem(ViewGroup viewGroup, int i) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    return super.instantiateItem(viewGroup, i);
                }

                @Override // X.C1ASQ, androidx.viewpager.widget.PagerAdapter
                public final Object instantiateItem(View view, int i) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    return super.instantiateItem(view, i);
                }

                @Override // X.C1ASQ, androidx.viewpager.widget.PagerAdapter
                public final void destroyItem(View view, int i, Object obj) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    super.destroyItem(view, i, obj);
                }

                @Override // X.C1ASQ, androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
                public final void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    super.setPrimaryItem(viewGroup, i, obj);
                }

                @Override // X.C1ASQ, androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
                public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    if (i < 0) {
                        i = 0;
                    }
                    super.destroyItem(viewGroup, i, obj);
                }

                @Override // X.C1ASQ, androidx.viewpager.widget.PagerAdapter
                public final void setPrimaryItem(View view, int i, Object obj) {
                    if (this.b.isRtl()) {
                        i = (getCount() - i) - 1;
                    }
                    super.setPrimaryItem(view, i, obj);
                }
            };
        }
        super.setAdapter(pagerAdapter);
        setCurrentItem(0);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        super.setOnPageChangeListener(new C1ASJ(this, onPageChangeListener));
    }

    public RtlViewPager(Context context) {
        super(context);
        this.b = new HashMap<>();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.a = savedState.b;
        super.onRestoreInstanceState(savedState.a);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) throws Resources.NotFoundException {
        PagerAdapter adapter = super.getAdapter();
        if (adapter != null && isRtl()) {
            i = (adapter.getCount() - i) - 1;
        }
        super.setCurrentItem(i);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) throws Resources.NotFoundException {
        super.onRtlPropertiesChanged(i);
        int currentItem = 0;
        int i2 = 1;
        if (i != 1) {
            i2 = 0;
        }
        if (i2 != this.a) {
            PagerAdapter adapter = super.getAdapter();
            if (adapter != null) {
                currentItem = getCurrentItem();
            }
            this.a = i2;
            if (adapter != null) {
                adapter.notifyDataSetChanged();
                setCurrentItem(currentItem);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        try {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.rtl", "com_ss_android_ugc_aweme_views_RtlViewPager__onInterceptTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            zOnInterceptTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vie3.rtl", "com_ss_android_ugc_aweme_views_RtlViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        try {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.rtl", "com_ss_android_ugc_aweme_views_RtlViewPager__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            if (motionEvent.getAction() == 1) {
                motionEvent.setAction(3);
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            } else {
                zOnTouchEvent = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vie3.rtl", "com_ss_android_ugc_aweme_views_RtlViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new ParcelableCompatCreatorCallbacks<SavedState>() { // from class: X.1ASW
            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public final RtlViewPager.SavedState[] newArray(int i) {
                return new RtlViewPager.SavedState[i];
            }

            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public final RtlViewPager.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new RtlViewPager.SavedState(parcel, classLoader);
            }
        });
        public final Parcelable a;
        public final int b;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public SavedState(Parcelable parcelable, int i) {
            this.a = parcelable;
            this.b = i;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.a, i);
            parcel.writeInt(this.b);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            this.a = parcel.readParcelable(classLoader == null ? getClass().getClassLoader() : classLoader);
            this.b = parcel.readInt();
        }
    }

    public RtlViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new HashMap<>();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        try {
            return super.getChildDrawingOrder(i, i2);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.rtl", "gchi1dra3ord", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        if (View.MeasureSpec.getMode(i2) == 0) {
            int i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(i, View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                if (measuredHeight > i3) {
                    i3 = measuredHeight;
                }
            }
            i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i, boolean z) throws Resources.NotFoundException {
        PagerAdapter adapter = super.getAdapter();
        if (adapter != null && isRtl()) {
            i = (adapter.getCount() - i) - 1;
        }
        super.setCurrentItem(i, z);
    }
}
