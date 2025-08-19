package dmt.viewpager;

import X.C0XNL;
import X.C1ASL;
import X.C21633619el;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import defpackage.v2;
import dmt.viewpager.DmtRtlViewPager;
import dmt.viewpager.DmtViewPager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class DmtRtlViewPager extends DmtViewPager {
    public int H3;
    public final HashMap<ViewPager.OnPageChangeListener, C21633619el> P3;

    public final boolean LJJJJIZL() {
        if (this.H3 == 1) {
            return true;
        }
        return false;
    }

    @Override // dmt.viewpager.DmtViewPager
    public PagerAdapter getAdapter() {
        C1ASL c1asl = (C1ASL) super.getAdapter();
        if (c1asl == null) {
            return null;
        }
        return c1asl.a;
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.View
    public final Parcelable onSaveInstanceState() {
        return new SavedState((DmtViewPager.SavedState) super.onSaveInstanceState(), this.H3);
    }

    @Override // dmt.viewpager.DmtViewPager
    public int getCurrentItem() {
        int currentItem = super.getCurrentItem();
        if (super.getAdapter() != null && LJJJJIZL()) {
            return (r1.getCount() - currentItem) - 1;
        }
        return currentItem;
    }

    public DmtRtlViewPager(Context context) {
        super(context);
        this.P3 = new HashMap<>();
    }

    @Override // dmt.viewpager.DmtViewPager
    public void setAdapter(PagerAdapter pagerAdapter) throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        if (pagerAdapter != null) {
            pagerAdapter = new C1ASL(this, pagerAdapter);
        }
        super.setAdapter(pagerAdapter);
        setCurrentItem(0);
    }

    @Override // dmt.viewpager.DmtViewPager
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        super.setOnPageChangeListener(new C21633619el(this, onPageChangeListener));
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LIZJ(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (this.P3.containsKey(onPageChangeListener)) {
            return;
        }
        C21633619el c21633619el = new C21633619el(this, onPageChangeListener);
        this.P3.put(onPageChangeListener, c21633619el);
        super.LIZJ(c21633619el);
    }

    @Override // dmt.viewpager.DmtViewPager
    public void LJJIJLIJ(ViewPager.OnPageChangeListener onPageChangeListener) {
        super.LJJIJLIJ(this.P3.get(onPageChangeListener));
        this.P3.remove(onPageChangeListener);
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.H3 = savedState.b;
        super.onRestoreInstanceState(savedState.a);
    }

    @Override // dmt.viewpager.DmtViewPager
    public void setCurrentItem(int i) throws Resources.NotFoundException {
        PagerAdapter adapter = super.getAdapter();
        if (adapter != null && LJJJJIZL()) {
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
        if (i2 != this.H3) {
            PagerAdapter adapter = super.getAdapter();
            if (adapter != null) {
                currentItem = getCurrentItem();
            }
            this.H3 = i2;
            if (adapter != null) {
                adapter.notifyDataSetChanged();
                setCurrentItem(currentItem);
            }
        }
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        boolean zPush = SceneContextTracker.push(this, "onInterceptTouchEvent", "view");
        try {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } catch (Exception e) {
            if (!(e instanceof IllegalStateException) && !(e instanceof IllegalArgumentException)) {
                CrashlyticsWrapper.catchException(e);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            zOnInterceptTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            SceneContextTracker.pop(zPush);
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        boolean zOnTouchEvent;
        try {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            if (!(e instanceof IllegalStateException) && !(e instanceof IllegalArgumentException)) {
                CrashlyticsWrapper.catchException(e);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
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
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new ParcelableCompatCreatorCallbacks<SavedState>() { // from class: X.19em
            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public final DmtRtlViewPager.SavedState[] newArray(int i) {
                return new DmtRtlViewPager.SavedState[i];
            }

            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public final DmtRtlViewPager.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new DmtRtlViewPager.SavedState(parcel, classLoader);
            }
        });
        public final Parcelable a;
        public final int b;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public SavedState(DmtViewPager.SavedState savedState, int i) {
            this.a = savedState;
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

    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        try {
            throw null;
        } catch (IndexOutOfBoundsException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public DmtRtlViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.P3 = new HashMap<>();
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LJJJ(int i, boolean z) throws Resources.NotFoundException {
        PagerAdapter adapter = super.getAdapter();
        if (adapter != null && LJJJJIZL()) {
            i = (adapter.getCount() - i) - 1;
        }
        super.LJJJ(i, z);
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        if (View.MeasureSpec.getMode(i2) == 0) {
            int i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredHeight > i3) {
                    i3 = measuredHeight;
                }
            }
            i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
