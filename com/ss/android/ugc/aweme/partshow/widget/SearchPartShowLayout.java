package com.ss.android.ugc.aweme.partshow.widget;

import X.C0XNL;
import X.C1178010geS;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SearchPartShowLayout extends FrameLayout {
    public C1178010geS a;

    public final C1178010geS getSearchPartShowGestureHandleManager() {
        return this.a;
    }

    private final C1178010geS getSearchPartShowGestureHandleHelper() {
        MutableLiveData<Boolean> mutableLiveData;
        C1178010geS c1178010geS = this.a;
        if (c1178010geS != null && (mutableLiveData = c1178010geS.LIZJ) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
            return this.a;
        }
        return null;
    }

    public final void setSearchPartShowGestureHandleManager(C1178010geS c1178010geS) {
        this.a = c1178010geS;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        C1178010geS searchPartShowGestureHandleHelper = getSearchPartShowGestureHandleHelper();
        if (searchPartShowGestureHandleHelper != null) {
            zOnInterceptTouchEvent = searchPartShowGestureHandleHelper.onInterceptTouchEvent(motionEvent);
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.par11.w.SearchPartShowLayout", "com_ss_android_ugc_aweme_partshow_widget_SearchPartShowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        C1178010geS searchPartShowGestureHandleHelper = getSearchPartShowGestureHandleHelper();
        if (searchPartShowGestureHandleHelper != null) {
            zOnTouchEvent = searchPartShowGestureHandleHelper.onTouchEvent(motionEvent);
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.par11.w.SearchPartShowLayout", "com_ss_android_ugc_aweme_partshow_widget_SearchPartShowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPartShowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04098b}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = new C1178010geS(this, typedArrayObtainStyledAttributes.getFloat(0, 0.7f));
        typedArrayObtainStyledAttributes.recycle();
    }
}
