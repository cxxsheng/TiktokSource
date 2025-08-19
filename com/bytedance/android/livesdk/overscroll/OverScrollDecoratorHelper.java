package com.bytedance.android.livesdk.overscroll;

import X.C10878047d;
import X.C1752906my;
import X.C1IH8;
import X.C274850AjA;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.overscroll.adapters.IOverScrollDecoratorAdapter;
import com.bytedance.android.livesdk.overscroll.config.OverScrollDecoratorConfig;
import com.bytedance.android.livesdk.overscroll.view.OverScrollFooterView;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes52.dex */
public class OverScrollDecoratorHelper {
    public static IOverScrollDecor setUpOverScroll(final HorizontalScrollView horizontalScrollView) {
        return new C1IH8(new IOverScrollDecoratorAdapter(horizontalScrollView) { // from class: X.0BAh
            public final HorizontalScrollView a;

            @Override // com.bytedance.android.livesdk.overscroll.adapters.IOverScrollDecoratorAdapter
            public final View getView() {
                return this.a;
            }

            @Override // com.bytedance.android.livesdk.overscroll.adapters.IOverScrollDecoratorAdapter
            public final boolean LIZ() {
                return !this.a.canScrollHorizontally(1);
            }

            @Override // com.bytedance.android.livesdk.overscroll.adapters.IOverScrollDecoratorAdapter
            public final boolean LIZIZ() {
                return !this.a.canScrollHorizontally(-1);
            }

            {
                this.a = horizontalScrollView;
            }
        });
    }

    public static VerticalOverScrollBounceEffectDecorator setUpOverScroll(FrameLayout frameLayout, LiveVerticalViewPager liveVerticalViewPager, OverScrollDecoratorConfig overScrollDecoratorConfig) {
        Context context = frameLayout.getContext();
        View viewLIZ = null;
        if (context == null) {
            return null;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        if (overScrollDecoratorConfig.LIZIZ) {
            viewLIZ = LIZ(0, context, overScrollDecoratorConfig, true);
            frameLayout.addView(viewLIZ, layoutParams);
        }
        View viewLIZ2 = LIZ(1, context, overScrollDecoratorConfig, false);
        frameLayout.addView(viewLIZ2, layoutParams);
        return new VerticalOverScrollBounceEffectDecorator(new C274850AjA(liveVerticalViewPager), viewLIZ, viewLIZ2);
    }

    public static View LIZ(int i, Context context, OverScrollDecoratorConfig overScrollDecoratorConfig, boolean z) {
        int i2;
        int iLIZ = ((int) C1752906my.LIZ(context, 160.0f)) + 5;
        if (i == 1) {
            if (overScrollDecoratorConfig.LIZJ == 1) {
                OverScrollFooterView overScrollFooterView = new OverScrollFooterView(context);
                overScrollFooterView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0603d9));
                overScrollFooterView.setTranslationY(C1752906my.LIZIZ(context));
                return overScrollFooterView;
            }
        } else if (i == 0 && z) {
            C10878047d c10878047d = new C10878047d(context);
            c10878047d.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0603d9));
            c10878047d.setTranslationY(-iLIZ);
            return c10878047d;
        }
        TextView textView = new TextView(context);
        textView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0603d9));
        textView.setHeight(iLIZ);
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57ffffff"));
        if (i == 0) {
            textView.setText(context.getString(R.string.__res_0x7f1194c8));
            textView.setTranslationY(-iLIZ);
            textView.setGravity(81);
            textView.setPadding(0, 0, 0, (int) C1752906my.LIZ(context, 16.0f));
            return textView;
        }
        if (overScrollDecoratorConfig.LIZ) {
            i2 = R.string.__res_0x7f11a7b5;
        } else {
            i2 = R.string.__res_0x7f11a7b4;
        }
        textView.setText(context.getString(i2));
        textView.setTranslationY(C1752906my.LIZIZ(context));
        textView.setGravity(49);
        textView.setPadding(0, (int) C1752906my.LIZ(context, 16.0f), 0, 0);
        return textView;
    }
}
