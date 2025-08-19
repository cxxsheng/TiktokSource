package com.ss.android.ugc.aweme.commerce_challenge_impl.duet;

import X.C04DZ;
import X.C0XNL;
import X.InterfaceC1103204Db;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce_challenge_impl.duet.ChallengeTaskDuetSelectEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ChallengeTaskDuetListViewPager extends C04DZ {
    public float b;
    public float c;
    public int d;
    public float e;
    public boolean f;

    public final void setBounceScrollListener(InterfaceC1103204Db listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final void setHandleClickChange(boolean z) {
        this.f = z;
    }

    @Override // X.C04DZ, androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (getAdapter() == null) {
            zOnTouchEvent = super.onTouchEvent(ev);
        } else {
            if (ev.getAction() == 1) {
                getTranslationX();
            }
            if (super.onTouchEvent(ev)) {
                zOnTouchEvent = true;
            } else {
                zOnTouchEvent = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.due.ChallengeTaskDuetListViewPager", "com_ss_android_ugc_aweme_commerce_challenge_impl_duet_ChallengeTaskDuetListViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
    @Override // X.C04DZ, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r1 = r7.getAction()
            if (r1 == 0) goto L48
            r0 = 2
            if (r1 != r0) goto L57
            int r0 = r6.d
            r2 = 1
            if (r0 != 0) goto L1d
            float r1 = r7.getX()
            float r0 = r6.e
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L3d
        L1d:
            androidx.viewpager.widget.PagerAdapter r0 = r6.getAdapter()
            if (r0 == 0) goto L57
            int r1 = r6.d
            androidx.viewpager.widget.PagerAdapter r0 = r6.getAdapter()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getCount()
            int r0 = r0 - r2
            if (r1 != r0) goto L57
            float r1 = r7.getX()
            float r0 = r6.e
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L57
        L3d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L7b
            boolean r5 = r0.booleanValue()
            goto L5c
        L48:
            float r0 = r7.getX()
            r6.e = r0
            int r0 = r6.getCurrentItem()
            r6.d = r0
            r6.getTranslationX()
        L57:
            boolean r2 = super.onInterceptTouchEvent(r7)
            goto L3d
        L5c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L6e
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L6e
            if (r0 == 0) goto L7a
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L6e
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L6e
            if (r0 == 0) goto L7a
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L6e
            return r5
        L6e:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com15.due.ChallengeTaskDuetListViewPager"
            java.lang.String r0 = "com_ss_android_ugc_aweme_commerce_challenge_impl_duet_ChallengeTaskDuetListViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L7a:
            return r5
        L7b:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce_challenge_impl.duet.ChallengeTaskDuetListViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) throws Resources.NotFoundException {
        double width;
        int width2;
        float rawX;
        Intrinsics.checkNotNullParameter(ev, "ev");
        char c = 0;
        if (ev.getAction() == 0) {
            this.b = ev.getX();
            this.c = ev.getY();
            EventBusWrapper.post(new ChallengeTaskDuetSelectEvent(ChallengeTaskDuetSelectEvent.SelectState.START, ChallengeTaskDuetSelectEvent.Producer.MAIN_DUET, 0, 0.0f));
        } else {
            int i = 1;
            if (ev.getAction() == 1 && this.f) {
                float x = ev.getX();
                float y = ev.getY();
                if (Math.abs(x - this.b) <= 60.0f && Math.abs(y - this.c) <= 60.0f) {
                    int childCount = getChildCount();
                    int currentItem = getCurrentItem();
                    int[] iArr = new int[2];
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                        Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag();
                        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue = ((Integer) tag).intValue();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, iArr);
                        int i3 = iArr[c];
                        int i4 = iArr[i];
                        int width3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() + i3;
                        int height = iArr[i] + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight();
                        if (iIntValue < currentItem) {
                            float f = i;
                            double d = f - 0.68f;
                            float f2 = f - 1.0f;
                            width3 -= (int) (((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() * d) * 0.5d) + ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() * Math.abs(f2)) * 0.5d));
                            width = (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() * d * 0.5d) + (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() * Math.abs(f2) * 0.5d);
                        } else if (iIntValue == currentItem) {
                            width2 = i3 + ((int) (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() * Math.abs(i - 1.0f)));
                            rawX = ev.getRawX();
                            float rawY = ev.getRawY();
                            if (rawX <= width2 && rawX < width3 && rawY > i4 && rawY < height) {
                                Object tag2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag();
                                Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type kotlin.Int");
                                int iIntValue2 = ((Integer) tag2).intValue();
                                if (getCurrentItem() != iIntValue2) {
                                    setCurrentItem(iIntValue2, true);
                                }
                            } else {
                                i2++;
                                c = 0;
                                i = 1;
                            }
                        } else {
                            float f3 = 1 - 1.0f;
                            width3 -= (int) ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() * Math.abs(f3)) * 0.5d);
                            width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() * Math.abs(f3) * 0.5d;
                        }
                        width2 = i3 - ((int) width);
                        rawX = ev.getRawX();
                        float rawY2 = ev.getRawY();
                        if (rawX <= width2) {
                        }
                        i2++;
                        c = 0;
                        i = 1;
                    }
                    super.dispatchTouchEvent(ev);
                } else {
                    super.dispatchTouchEvent(ev);
                }
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeTaskDuetListViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = true;
    }
}
