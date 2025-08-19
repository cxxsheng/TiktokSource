package com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui;

import X.C0XNL;
import X.C1661120tDf;
import X.InterfaceC1965107g6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.log.PhotosALog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ISlidesPhotosViewPagerInterceptor;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SlidesPhotosViewPager extends C1661120tDf implements InterfaceC1965107g6 {
    public ISlidesPhotosViewPagerInterceptor C3;
    public boolean G3;
    public boolean V2;
    public boolean o3;

    public final void setISlidesPhotosViewPagerInterceptor(ISlidesPhotosViewPagerInterceptor iSlidesPhotosViewPagerInterceptor) {
        this.C3 = iSlidesPhotosViewPagerInterceptor;
    }

    @Override // X.C1661120tDf, com.bytedance.android.horizon.view.HandyViewPager, android.view.View
    public final boolean canScrollHorizontally(int i) {
        ISlidesPhotosViewPagerInterceptor iSlidesPhotosViewPagerInterceptor;
        if (getMIsDisableScroll()) {
            return false;
        }
        ScrollInterceptor mScrollInterceptor = getMScrollInterceptor();
        if (mScrollInterceptor != null && mScrollInterceptor.forbidScrollHorizontally()) {
            return false;
        }
        if (i > 0) {
            ISlidesPhotosViewPagerInterceptor iSlidesPhotosViewPagerInterceptor2 = this.C3;
            if (iSlidesPhotosViewPagerInterceptor2 != null && iSlidesPhotosViewPagerInterceptor2.interceptInLastPage()) {
                return false;
            }
        } else if (i < 0 && (iSlidesPhotosViewPagerInterceptor = this.C3) != null && iSlidesPhotosViewPagerInterceptor.interceptInFirstPage()) {
            return false;
        }
        return super.canScrollHorizontally(i);
    }

    @Override // X.C1661120tDf, X.AbstractC1659010tAG, com.bytedance.android.horizon.view.HandyViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ScrollInterceptor mScrollInterceptor;
        if (motionEvent != null) {
            motionEvent.getAction();
        }
        boolean zOnTouchEvent = true;
        if (this.G3 && motionEvent != null && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            ScrollInterceptor mScrollInterceptor2 = getMScrollInterceptor();
            if (mScrollInterceptor2 != null) {
                mScrollInterceptor2.onInterceptLastSlideLeft();
            }
            this.G3 = false;
        }
        if (getMInterceptSlideRight() && motionEvent != null && ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (mScrollInterceptor = getMScrollInterceptor()) != null)) {
            mScrollInterceptor.onInterceptSlideRight();
        }
        if (getMInterceptSlideLeft() && motionEvent != null) {
            if (motionEvent.getAction() == 1) {
                ScrollInterceptor mScrollInterceptor3 = getMScrollInterceptor();
                if (mScrollInterceptor3 != null) {
                    mScrollInterceptor3.onInterceptSlideLeft();
                }
            } else {
                motionEvent.getAction();
            }
        }
        if (!getMInterceptSlideLeft() && !getMInterceptSlideRight()) {
            try {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.ui.pho3.ui.sli41", "com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosViewPager__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = PhotosALog.LIZ;
                PhotosALog.LIZIZ("SlidesPhotosViewPager", th.getMessage() + '\n' + th.getStackTrace());
                zOnTouchEvent = false;
            }
        } else if (motionEvent != null) {
            motionEvent.getAction();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.pho3.ui.sli41", "com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fc  */
    @Override // X.C1661120tDf, com.bytedance.android.horizon.view.HandyViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r8) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidesPhotosViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
