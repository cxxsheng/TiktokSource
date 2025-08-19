package com.ss.android.ugc.aweme.discover.mixfeed.ui.widget;

import X.C0XNL;
import X.C1221820hn7;
import X.C2238608j7;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSwiper;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchSwiper<T extends UrlModel> extends FrameLayout {
    public final ViewPager2 a;
    public C2238608j7<T, ?> b;
    public ViewPager2.OnPageChangeCallback c;
    public final int[] d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final C1221820hn7 k;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 0 || action == 2) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void LIZ(List<? extends T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.b != null) {
            this.i = data.size();
            C2238608j7<T, ?> c2238608j7 = this.b;
            Intrinsics.checkNotNull(c2238608j7);
            c2238608j7.getClass();
            ((ArrayList) c2238608j7.a).clear();
            ((ArrayList) c2238608j7.a).addAll(data);
            if (!data.isEmpty()) {
                setupViewPager(data);
                return;
            }
            return;
        }
        throw new NullPointerException("You must set adapter for SearchSwiper");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            super.onInterceptTouchEvent(r7)
            if (r7 == 0) goto L52
            int r0 = r7.getAction()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        Ld:
            r3 = 0
            if (r0 == 0) goto L4d
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L4d
            float r1 = r7.getX()
            int r0 = r6.j
            float r0 = (float) r0
            float r1 = r1 - r0
            float r2 = java.lang.Math.abs(r1)
            float r1 = r7.getY()
            float r0 = (float) r3
            float r1 = r1 - r0
            float r0 = java.lang.Math.abs(r1)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L4d
            r1 = 1
        L32:
            float r0 = r7.getX()
            int r0 = (int) r0
        L37:
            r6.j = r0
            if (r7 == 0) goto L40
            float r0 = r7.getY()
            int r3 = (int) r0
        L40:
            r6.j = r3
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto L73
            boolean r5 = r0.booleanValue()
            goto L54
        L4d:
            r1 = 0
            if (r7 != 0) goto L32
            r0 = 0
            goto L37
        L52:
            r0 = 0
            goto Ld
        L54:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L66
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L66
            if (r0 == 0) goto L72
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L66
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L66
            if (r0 == 0) goto L72
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L66
            return r5
        L66:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.d.mix.ui.w.SearchSwiper"
            java.lang.String r0 = "com_ss_android_ugc_aweme_discover_mixfeed_ui_widget_SearchSwiper_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L72:
            return r5
        L73:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSwiper.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        RecyclerView recyclerView;
        ViewPager2 viewPager2 = this.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        if (viewPager2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager2, 0);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) && (recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
            zOnTouchEvent = recyclerView.onTouchEvent(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.w.SearchSwiper", "com_ss_android_ugc_aweme_discover_mixfeed_ui_widget_SearchSwiper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setupViewPager(List<? extends T> list) {
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (this.b != null) {
            ViewPager2 viewPager2 = this.a;
            RecyclerView recyclerView = null;
            if (viewPager2 != null) {
                callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager2, 0);
            } else {
                callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
            if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) {
                recyclerView = (RecyclerView) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
            if (recyclerView != null) {
                int[] iArr = this.d;
                recyclerView.setPadding(iArr[0], iArr[1], iArr[2], iArr[3]);
                recyclerView.setClipToPadding(false);
            }
            C2238608j7<T, ?> c2238608j7 = this.b;
            Intrinsics.checkNotNull(c2238608j7);
            c2238608j7.b = this.e;
            C2238608j7<T, ?> c2238608j72 = this.b;
            Intrinsics.checkNotNull(c2238608j72);
            c2238608j72.c = this.f;
            ViewPager2 viewPager22 = this.a;
            if (viewPager22 != null) {
                viewPager22.setAdapter(this.b);
            }
            int i = this.i;
            if (i > 1 && this.e) {
                this.h = 1073741823 - (1073741823 % i);
                ViewPager2 viewPager23 = this.a;
                Intrinsics.checkNotNull(viewPager23);
                viewPager23.setCurrentItem(this.h, false);
            } else {
                ViewPager2 viewPager24 = this.a;
                Intrinsics.checkNotNull(viewPager24);
                viewPager24.setCurrentItem(0, false);
            }
            ViewPager2 viewPager25 = this.a;
            if (viewPager25 != null) {
                viewPager25.unregisterOnPageChangeCallback(this.k);
            }
            ViewPager2 viewPager26 = this.a;
            if (viewPager26 != null) {
                viewPager26.registerOnPageChangeCallback(this.k);
            }
            ViewPager2 viewPager27 = this.a;
            if (viewPager27 != null) {
                viewPager27.setOffscreenPageLimit(this.g);
                return;
            }
            return;
        }
        throw new NullPointerException("You must set adapter for BannerViewPager");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0hn7] */
    public SearchSwiper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new int[]{0, 0, 0, 0};
        this.f = 1;
        this.k = new ViewPager2.OnPageChangeCallback(this) { // from class: X.0hn7
            public final /* synthetic */ SearchSwiper<UrlModel> a;

            {
                this.a = this;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                super.onPageScrollStateChanged(i);
                ViewPager2.OnPageChangeCallback onPageChangeCallback = this.a.c;
                if (onPageChangeCallback != null) {
                    onPageChangeCallback.onPageScrollStateChanged(i);
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                super.onPageSelected(i);
                C2238608j7<T, ?> c2238608j7 = this.a.b;
                Intrinsics.checkNotNull(c2238608j7);
                int realPosition = c2238608j7.getRealPosition(i);
                ViewPager2.OnPageChangeCallback onPageChangeCallback = this.a.c;
                if (onPageChangeCallback != null) {
                    onPageChangeCallback.onPageSelected(realPosition);
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrolled(int i, float f, int i2) {
                super.onPageScrolled(i, f, i2);
                C2238608j7<T, ?> c2238608j7 = this.a.b;
                Intrinsics.checkNotNull(c2238608j7);
                int realPosition = c2238608j7.getRealPosition(i);
                ViewPager2.OnPageChangeCallback onPageChangeCallback = this.a.c;
                if (onPageChangeCallback != null) {
                    onPageChangeCallback.onPageScrolled(realPosition, f, i2);
                }
            }
        };
        ViewPager2 viewPager2 = new ViewPager2(context);
        addView(viewPager2);
        this.a = viewPager2;
    }
}
