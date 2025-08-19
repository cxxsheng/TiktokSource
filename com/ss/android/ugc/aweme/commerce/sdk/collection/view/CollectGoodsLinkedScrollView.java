package com.ss.android.ugc.aweme.commerce.sdk.collection.view;

import X.C0E54;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.collection.view.CollectGoodsLinkedScrollView;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectGoodsLinkedScrollView extends C0E54 {

    /* renamed from: m, reason: collision with root package name */
    public final MaxHeightRecyclerView f9055m;
    public final CollectGoodsGULView n;

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
    }

    public final CollectGoodsGULView getGul() {
        return this.n;
    }

    public final RecyclerView getRv() {
        return this.f9055m;
    }

    @Override // X.C0E54
    public final void LJ(int i) {
        try {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
            int[] iArr2 = new int[2];
            boolean z = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0), iArr2);
            MaxHeightRecyclerView maxHeightRecyclerView = this.f9055m;
            if (iArr[1] == iArr2[1]) {
                z = true;
            }
            maxHeightRecyclerView.setParentIsTop(z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.col1.v.col55", "oscr1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0E54, androidx.core.widget.NestedScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.v.col55", "com_ss_android_ugc_aweme_commerce_sdk_collection_view_CollectGoodsLinkedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CollectGoodsLinkedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectGoodsLinkedScrollView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0726, this, true);
        setInnerLayout((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v66);
        MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LJFF(maxHeightRecyclerView, "rev1");
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.f9055m = maxHeightRecyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r3i);
        CollectGoodsGULView collectGoodsGULView = (CollectGoodsGULView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LJFF(collectGoodsGULView.getFeedView(), "rev2");
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.n = collectGoodsGULView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0E53
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                if (this.a.f9055m.getMaxHeight() != this.a.getHeight()) {
                    CollectGoodsLinkedScrollView collectGoodsLinkedScrollView = this.a;
                    collectGoodsLinkedScrollView.f9055m.setMaxHeight(collectGoodsLinkedScrollView.getHeight());
                }
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
    }
}
