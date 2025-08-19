package com.bytedance.locallife.pdp.headimage.view;

import X.C0XNL;
import X.C1018630cVO;
import X.InterfaceC1018810cVg;
import X.InterfaceC1018820cVh;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.pdp.headimage.view.HeadImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class HeadImageView extends FrameLayout {
    public final ViewPager2 a;
    public final C1018630cVO b;
    public final Map<Integer, Integer> c;
    public final Map<Integer, Integer> d;
    public InterfaceC1018810cVg e;

    public final void setOnPageScrollListener(InterfaceC1018820cVh pageScrollListener) {
        Intrinsics.checkNotNullParameter(pageScrollListener, "pageScrollListener");
    }

    public final void setOnPageSelectListener(InterfaceC1018810cVg pageSelectListener) {
        Intrinsics.checkNotNullParameter(pageSelectListener, "pageSelectListener");
        this.e = pageSelectListener;
    }

    public final void LIZIZ(int i) {
        Object parent = this.a.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = (View) parent;
        if (view.getHeight() != i) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i;
            }
            view.requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.headimage.v.HeadImageView", "com_bytedance_locallife_pdp_headimage_view_HeadImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(RecyclerView recyclerView, int i) {
        View view;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            this.d.put(Integer.valueOf(i), Integer.valueOf(view.getMeasuredHeight()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadImageView(Context context, AttributeSet attributeSet) throws Throwable {
        RecyclerView recyclerView;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d219f, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.viewpager);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.viewpager)");
        ViewPager2 viewPager2 = (ViewPager2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = viewPager2;
        viewPager2.setOrientation(0);
        View childAt = viewPager2.getChildAt(0);
        if ((childAt instanceof RecyclerView) && (recyclerView = (RecyclerView) childAt) != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.0cVe
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(final int i) {
                super.onPageSelected(i);
                InterfaceC1018810cVg interfaceC1018810cVg = this.a.e;
                if (interfaceC1018810cVg != null) {
                    interfaceC1018810cVg.LIZ(i);
                }
                this.a.getClass();
                Integer num = (Integer) ((LinkedHashMap) this.a.d).get(Integer.valueOf(i));
                if (num == null) {
                    num = (Integer) ((LinkedHashMap) this.a.c).get(Integer.valueOf(i));
                    if (num == null) {
                        final HeadImageView headImageView = this.a;
                        TimonTransmit.android_view_View_postDelayed(headImageView.a, new Runnable() { // from class: X.0cVf
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int itemCount;
                                HeadImageView headImageView2 = headImageView;
                                View childAt2 = headImageView2.a.getChildAt(0);
                                Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                                RecyclerView recyclerView2 = (RecyclerView) childAt2;
                                int currentItem = headImageView2.a.getCurrentItem();
                                RecyclerView.Adapter adapter = headImageView2.a.getAdapter();
                                if (adapter != null && (itemCount = adapter.getItemCount()) > 0) {
                                    int i2 = currentItem - 1;
                                    if (i2 >= 0) {
                                        if (((LinkedHashMap) headImageView2.d).get(Integer.valueOf(i2)) == null) {
                                            headImageView2.LIZ(recyclerView2, i2);
                                        }
                                    }
                                    if (((LinkedHashMap) headImageView2.d).get(Integer.valueOf(currentItem)) == null) {
                                        headImageView2.LIZ(recyclerView2, currentItem);
                                    }
                                    int i3 = currentItem + 1;
                                    if (i3 < itemCount) {
                                        if (((LinkedHashMap) headImageView2.d).get(Integer.valueOf(i3)) == null) {
                                            headImageView2.LIZ(recyclerView2, i3);
                                        }
                                    }
                                }
                                Integer num2 = (Integer) ((LinkedHashMap) headImageView.d).get(Integer.valueOf(i));
                                if (num2 == null) {
                                    num2 = (Integer) ((LinkedHashMap) headImageView.c).get(Integer.valueOf(i));
                                    if (num2 == null) {
                                        return;
                                    }
                                }
                                headImageView.LIZIZ(num2.intValue());
                            }
                        }, 200L);
                        return;
                    }
                }
                this.a.LIZIZ(num.intValue());
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrolled(int i, float f, int i2) {
                super.onPageScrolled(i, f, i2);
                this.a.getClass();
                Integer num = (Integer) ((LinkedHashMap) this.a.d).get(Integer.valueOf(i));
                if (num == null) {
                    num = (Integer) ((LinkedHashMap) this.a.c).get(Integer.valueOf(i));
                }
                int i3 = i + 1;
                Integer num2 = (Integer) ((LinkedHashMap) this.a.d).get(Integer.valueOf(i3));
                if (num2 == null) {
                    num2 = (Integer) ((LinkedHashMap) this.a.c).get(Integer.valueOf(i3));
                }
                if (num != null && num2 != null) {
                    this.a.LIZIZ((int) (num.intValue() + ((num2.intValue() - num.intValue()) * f)));
                }
            }
        });
        C1018630cVO c1018630cVO = new C1018630cVO(0);
        this.b = c1018630cVO;
        viewPager2.setAdapter(c1018630cVO);
    }
}
