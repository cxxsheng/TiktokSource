package com.bytedance.android.window.shop.product.pinrecyclerview;

import X.C046I;
import X.C0XNL;
import X.InterfaceC612520NtX;
import X.InterfaceC612540NtZ;
import Y.ASListenerS7S0100000_14;
import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.product.pinrecyclerview.ECRecyclerViewPinnableLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECRecyclerViewPinnableLayout extends FrameLayout {
    public int a;
    public RecyclerView b;
    public final C046I c;
    public final List<Integer> d;
    public final SparseIntArray e;
    public int f;
    public int g;
    public final SparseIntArray h;
    public InterfaceC612520NtX i;

    public final InterfaceC612520NtX getPinedCallback() {
        return this.i;
    }

    public final int getPinnedAreaHeight() {
        return this.a;
    }

    public final int LIZJ() {
        int i = this.g;
        if (i >= 0 && i < ((ArrayList) this.d).size()) {
            return ((Number) ((ArrayList) this.d).get(0)).intValue();
        }
        return -1;
    }

    public final void LJFF() {
        this.f = 0;
        this.g = -1;
        this.a = 0;
        this.h.clear();
        Object adapter = getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.android.window.shop.product.pinrecyclerview.IECPinAdapterData");
        ((InterfaceC612540NtZ) adapter).clear();
        RecyclerView.Adapter adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        RecyclerView recyclerView;
        super.onFinishInflate();
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            RecyclerView recyclerView2 = null;
            if ((childAt instanceof RecyclerView) && (recyclerView = (RecyclerView) childAt) != null) {
                this.b = recyclerView;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, new ViewGroup.LayoutParams(-1, -2));
                setItemAnimator(null);
                addView(this.c);
                RecyclerView recyclerView3 = this.b;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("realRv");
                } else {
                    recyclerView2 = recyclerView3;
                }
                recyclerView2.addOnScrollListener(new ASListenerS7S0100000_14(this, 36));
                return;
            }
            throw new IllegalStateException("ECPinnableRecyclerView must have a recyclerView inside!!!");
        }
        throw new IllegalStateException("ECPinnableRecyclerView must have a recyclerView inside!!!");
    }

    public final void LJ() {
        View viewFindViewByPosition;
        int i = this.g;
        if (i >= 0 && i < ((ArrayList) this.d).size()) {
            int iIntValue = ((Number) ((ArrayList) this.d).get(this.g)).intValue();
            RecyclerView recyclerView = this.b;
            RecyclerView recyclerView2 = null;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("realRv");
                recyclerView = null;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(iIntValue)) != null) {
                if (viewFindViewByPosition.getBottom() >= this.a - 500) {
                    int i2 = this.g;
                    if (this.h.indexOfKey(i2) < 0) {
                        this.h.put(i2, i2);
                        RecyclerView recyclerView3 = this.b;
                        if (recyclerView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("realRv");
                            recyclerView3 = null;
                        }
                        RecyclerView.Adapter adapter = recyclerView3.getAdapter();
                        if (adapter != null) {
                            adapter.notifyItemChanged(((Number) ((ArrayList) this.d).get(i2)).intValue());
                        }
                    }
                }
                int bottom = viewFindViewByPosition.getBottom();
                int i3 = this.a;
                if (bottom >= i3) {
                    final int i4 = this.g;
                    this.g = i4 - 1;
                    this.f--;
                    this.a = i3 - viewFindViewByPosition.getHeight();
                    RecyclerView recyclerView4 = this.b;
                    if (recyclerView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("realRv");
                    } else {
                        recyclerView2 = recyclerView4;
                    }
                    Object adapter2 = recyclerView2.getAdapter();
                    Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.bytedance.android.window.shop.product.pinrecyclerview.IECPinAdapterData");
                    Object adapter3 = getAdapter();
                    Intrinsics.checkNotNull(adapter3, "null cannot be cast to non-null type com.bytedance.android.window.shop.product.pinrecyclerview.IECPinAdapterData");
                    ((InterfaceC612540NtZ) adapter3).remove(((InterfaceC612540NtZ) adapter2).getItem(((Number) ((ArrayList) this.d).get(i4)).intValue()));
                    TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.0NtY
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RecyclerView.Adapter adapter4 = getAdapter();
                            if (adapter4 != null) {
                                adapter4.notifyItemChanged(i4);
                            }
                            InterfaceC612520NtX pinedCallback = this.a.getPinedCallback();
                            if (pinedCallback != null) {
                                ECRecyclerViewPinnableLayout eCRecyclerViewPinnableLayout = this.a;
                                C046I c046i = eCRecyclerViewPinnableLayout.c;
                                ((Number) ((ArrayList) eCRecyclerViewPinnableLayout.d).get(i4)).intValue();
                                pinedCallback.LJJJJI(c046i);
                            }
                        }
                    });
                    LJ();
                }
            }
        }
    }

    public final void setPinedCallback(InterfaceC612520NtX interfaceC612520NtX) {
        this.i = interfaceC612520NtX;
    }

    public final void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        setLayoutManager(layoutManager);
    }

    public final void setAdapter(RecyclerView.Adapter<?> adapter) {
        if (adapter instanceof InterfaceC612540NtZ) {
            setAdapter(adapter);
            return;
        }
        throw new IllegalStateException("ECPinnableRecyclerView adapter must be IECPinAdapterData!!!");
    }

    public final void LIZ(int i) {
        if (((ArrayList) this.d).isEmpty() || ((Number) CollectionsKt___CollectionsKt.last((List) this.d)).intValue() < i) {
            ((ArrayList) this.d).add(Integer.valueOf(i));
        }
    }

    public final void LIZLLL(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realRv");
            recyclerView = null;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyItemChanged(i);
        }
        RecyclerView.Adapter adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.notifyItemChanged(((ArrayList) this.d).indexOf(Integer.valueOf(i)));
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.pro14.pinrecyclerview.ECRecyclerViewPinnableLayout", "com_bytedance_android_window_shop_product_pinrecyclerview_ECRecyclerViewPinnableLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.046I] */
    public ECRecyclerViewPinnableLayout(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new RecyclerView(context) { // from class: X.046I
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.pro14.pinrecyclerview.ECRecyclerViewPinnableLayout$InnerRecyclerView", "com_bytedance_android_window_shop_product_pinrecyclerview_ECRecyclerViewPinnableLayout$InnerRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        this.d = new ArrayList();
        this.e = new SparseIntArray();
        this.g = -1;
        this.h = new SparseIntArray();
    }

    public final void LIZIZ(int i, int i2) {
        this.g++;
        this.f++;
        this.a += i2;
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realRv");
            recyclerView = null;
        }
        Object adapter = recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.android.window.shop.product.pinrecyclerview.IECPinAdapterData");
        Object adapter2 = getAdapter();
        Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.bytedance.android.window.shop.product.pinrecyclerview.IECPinAdapterData");
        ((InterfaceC612540NtZ) adapter2).add(((InterfaceC612540NtZ) adapter).getItem(((Number) ((ArrayList) this.d).get(i)).intValue()));
        RecyclerView.Adapter adapter3 = getAdapter();
        if (adapter3 != null) {
            adapter3.notifyItemChanged(i);
        }
        InterfaceC612520NtX interfaceC612520NtX = this.i;
        if (interfaceC612520NtX != null) {
            interfaceC612520NtX.LLJILJILJ(this.c, ((Number) ((ArrayList) this.d).get(i)).intValue());
        }
    }
}
