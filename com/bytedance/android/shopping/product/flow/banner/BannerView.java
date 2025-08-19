package com.bytedance.android.shopping.product.flow.banner;

import X.C0DIX;
import X.C0DJM;
import X.C0XNL;
import X.C344330DVc;
import X.InterfaceC340430DGc;
import X.InterfaceC341840DLn;
import X.InterfaceC341850DLo;
import X.InterfaceC344340DVd;
import Y.ASListenerS1S0200000_7;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes53.dex */
public final class BannerView extends FrameLayout {
    public final RecyclerView a;
    public final C0DIX b;
    public final C344330DVc c;
    public List<? extends ECUrlModel> d;
    public final OrientationHelper e;
    public final LinkedList<InterfaceC340430DGc> f;
    public InterfaceC341840DLn g;
    public InterfaceC344340DVd h;
    public int i;
    public boolean j;
    public boolean k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public C0DJM f7214m;

    public final InterfaceC341850DLo getOnVolumeClickListener() {
        return null;
    }

    public final C0DIX getAdapter() {
        return this.b;
    }

    public final boolean getCanPullLeft() {
        return this.k;
    }

    public final int getCurPagePos() {
        return this.i;
    }

    public final List<ECUrlModel> getImages() {
        return this.d;
    }

    public final C0DJM getOnItemClickListener() {
        return this.f7214m;
    }

    public final InterfaceC344340DVd getOnOverScrollListener() {
        return this.h;
    }

    public final OrientationHelper getOrientationHelper() {
        return this.e;
    }

    public final boolean getShouldJump() {
        return this.j;
    }

    public final C344330DVc getSnapHelper() {
        return this.c;
    }

    public final int getThreshold() {
        return this.l;
    }

    public final RecyclerView getViewPager() {
        return this.a;
    }

    private final VideoBannerHolder getVideoBannerHolder() {
        this.b.getClass();
        return null;
    }

    public final void setCanPullLeft(boolean z) {
        this.k = z;
    }

    public final void setCurPagePos(int i) {
        this.i = i;
    }

    public final void setImages(List<? extends ECUrlModel> list) {
        this.d = list;
    }

    public final void setShouldJump(boolean z) {
        this.j = z;
    }

    public final void setOnItemClickListener(C0DJM c0djm) {
        this.b.c = c0djm;
        this.f7214m = c0djm;
    }

    public final void setOnOverScrollListener(InterfaceC344340DVd interfaceC344340DVd) {
        this.c.LIZ = interfaceC344340DVd;
        this.h = interfaceC344340DVd;
    }

    public final void setOnVolumeClickListener(InterfaceC341850DLo interfaceC341850DLo) {
        getVideoBannerHolder();
        this.b.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setIndicator(InterfaceC341840DLn IBannerIndicator) {
        Intrinsics.checkNotNullParameter(IBannerIndicator, "IBannerIndicator");
        addView((View) IBannerIndicator);
        this.g = IBannerIndicator;
        IBannerIndicator.LIZIZ(this);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.pro14.flo.ban.BannerView", "com_bytedance_android_shopping_product_flow_banner_BannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        RecyclerView recyclerView = new RecyclerView(context);
        this.a = recyclerView;
        LinkedList<InterfaceC340430DGc> linkedList = new LinkedList<>();
        this.f = linkedList;
        this.k = true;
        this.l = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        addView(recyclerView, new FrameLayout.LayoutParams(-1, -1));
        C0DIX c0dix = new C0DIX();
        this.b = c0dix;
        recyclerView.setAdapter(c0dix);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        C344330DVc c344330DVc = new C344330DVc();
        this.c = c344330DVc;
        c344330DVc.attachToRecyclerView(recyclerView);
        OrientationHelper orientationHelperCreateOrientationHelper = OrientationHelper.createOrientationHelper(recyclerView.getLayoutManager(), 0);
        Intrinsics.checkNotNullExpressionValue(orientationHelperCreateOrientationHelper, "createOrientationHelper(...)");
        this.e = orientationHelperCreateOrientationHelper;
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.addOnScrollListener(new ASListenerS1S0200000_7(this, 4));
        linkedList.add(new InterfaceC340430DGc() { // from class: X.0DLl
            @Override // X.InterfaceC340430DGc
            public final void LIZ(ECDraweeView eCDraweeView) {
            }

            @Override // X.InterfaceC340430DGc
            public final void onPageSelected(int i, boolean z) {
                InterfaceC341840DLn interfaceC341840DLn = this.LIZ.g;
                if (interfaceC341840DLn != null) {
                    interfaceC341840DLn.LIZ(i, r0.getAdapter().getItemCount() - 1);
                }
                this.LIZ.getAdapter().getClass();
            }
        });
    }
}
