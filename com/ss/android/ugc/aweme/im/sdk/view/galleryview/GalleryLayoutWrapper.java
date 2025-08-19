package com.ss.android.ugc.aweme.im.sdk.view.galleryview;

import X.C0XNL;
import X.C1674960tZz;
import X.InterfaceC1674950tZy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public final class GalleryLayoutWrapper extends FrameLayout {
    public final Context a;
    public C1674960tZz b;
    public InterfaceC1674950tZy c;
    public float d;
    public float e;
    public boolean f;

    public final Context getCtx() {
        return this.a;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(true, ev, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.v.galleryview.GalleryLayoutWrapper", "com_ss_android_ugc_aweme_im_sdk_view_galleryview_GalleryLayoutWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.v.galleryview.GalleryLayoutWrapper", "com_ss_android_ugc_aweme_im_sdk_view_galleryview_GalleryLayoutWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        int childAdapterPosition;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int actionMasked = ev.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    C1674960tZz c1674960tZz = this.b;
                    if (c1674960tZz != null) {
                        if (c1674960tZz.getParent() == null && Math.abs(ev.getX() - this.d) > Math.abs(ev.getY() - this.e) * 2) {
                            addView(c1674960tZz);
                            InterfaceC1674950tZy interfaceC1674950tZy = this.c;
                            if (interfaceC1674950tZy != null) {
                                interfaceC1674950tZy.LIZIZ();
                            }
                            this.f = true;
                        }
                        float rawX = ev.getRawX();
                        float rawY = ev.getRawY();
                        c1674960tZz.k = rawX - c1674960tZz.j;
                        c1674960tZz.j = rawX;
                        if (!c1674960tZz.g) {
                            int i = (int) (c1674960tZz.h * 0.15f);
                            c1674960tZz.i = i;
                            c1674960tZz.b.setPadding(i, 0, i, 0);
                            c1674960tZz.g = true;
                        }
                        int i2 = c1674960tZz.h;
                        float f = c1674960tZz.j;
                        int i3 = c1674960tZz.i;
                        if (f >= i3 && f <= i2 - i3) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1674960tZz.b, new int[2]);
                            View viewFindChildViewUnder = c1674960tZz.b.findChildViewUnder(RangesKt___RangesKt.coerceIn(rawX - r6[0], 5.0f, RangesKt___RangesKt.coerceAtLeast(c1674960tZz.b.getWidth(), 5.0f)), rawY - r6[1]);
                            if (viewFindChildViewUnder != null && (childAdapterPosition = c1674960tZz.b.getChildAdapterPosition(viewFindChildViewUnder)) > -1 && c1674960tZz.e != childAdapterPosition) {
                                c1674960tZz.LIZ(childAdapterPosition);
                            }
                            int i4 = c1674960tZz.h;
                            float f2 = c1674960tZz.j;
                            if (f2 >= c1674960tZz.i && f2 <= i4 - r1) {
                                GalleryRecyclerView galleryRecyclerView = c1674960tZz.b;
                                float f3 = c1674960tZz.k * c1674960tZz.l;
                                if (f3 > 0.0f) {
                                    f3 += 0.5f;
                                } else if (f3 < 0.0f) {
                                    f3 -= 0.5f;
                                }
                                galleryRecyclerView.scrollBy((int) f3, 0);
                            }
                        } else if (f < i3) {
                            c1674960tZz.b.smoothScrollToPosition(0);
                            c1674960tZz.LIZ(0);
                        } else {
                            c1674960tZz.b.smoothScrollToPosition(c1674960tZz.d.getItemCount() - 1);
                            c1674960tZz.LIZ(c1674960tZz.d.getItemCount() - 1);
                        }
                    }
                    if (this.f) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                }
            } else {
                C1674960tZz c1674960tZz2 = this.b;
                if (c1674960tZz2 != null) {
                    InterfaceC1674950tZy interfaceC1674950tZy2 = this.c;
                    if (interfaceC1674950tZy2 != null) {
                        interfaceC1674950tZy2.LIZ();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, c1674960tZz2);
                }
            }
        } else {
            this.d = ev.getX();
            this.e = ev.getY();
            this.f = false;
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryLayoutWrapper(Context ctx, AttributeSet attributeSet) throws Throwable {
        super(ctx, attributeSet, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = ctx;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(ctx), R.layout.__res_0x7f0d186d, this, true);
    }
}
