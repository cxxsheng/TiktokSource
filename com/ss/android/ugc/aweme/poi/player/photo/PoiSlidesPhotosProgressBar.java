package com.ss.android.ugc.aweme.poi.player.photo;

import X.C0XNL;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.feed.api.model.ProgressBarConfig;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryProgressBar;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PoiSlidesPhotosProgressBar extends LinearLayout {
    public int a;
    public final float b;
    public float c;
    public ProgressBarConfig d;
    public boolean e;
    public int f;
    public int g;
    public boolean h;

    public final int getCurrentPosition() {
        return this.a;
    }

    public final void setProgressBarConfig(ProgressBarConfig progressBarConfig) {
        this.d = progressBarConfig;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(new ALambdaS864S0100000_33(this, 980));
    }

    public final void LIZJ(int i) {
        float f;
        float f2;
        int childCount = getChildCount();
        if (i > this.a) {
            for (int i2 = 0; i2 < i; i2++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof StoryProgressBar) {
                    if (i2 < i) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    ((StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).LIZIZ(f2, false);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; -1 < i3; i3--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof StoryProgressBar) {
                if (i3 >= i) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                ((StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2).LIZIZ(f, false);
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pl.pho.PoiSlidesPhotosProgressBar", "com_ss_android_ugc_aweme_poi_player_photo_PoiSlidesPhotosProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i) {
        if (i <= 0) {
            return;
        }
        this.c = this.b;
        if (getOrientation() == 0) {
            int measuredWidth = getMeasuredWidth();
            if (measuredWidth <= 0) {
                return;
            }
            this.g = getMeasuredHeight();
            float f = this.c;
            int i2 = (int) ((measuredWidth - ((i - 1) * f)) / i);
            this.f = i2;
            if (i2 < f) {
                int i3 = (measuredWidth / ((i * 2) - 1)) + 1;
                this.f = i3;
                this.c = i3;
                return;
            }
            return;
        }
        int measuredHeight = getMeasuredHeight();
        if (measuredHeight <= 0) {
            return;
        }
        this.f = getMeasuredWidth();
        float f2 = this.c;
        int i4 = (int) ((measuredHeight - ((i - 1) * f2)) / i);
        this.g = i4;
        if (i4 < f2) {
            int i5 = (measuredHeight / ((i * 2) - 1)) + 1;
            this.g = i5;
            this.c = i5;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiSlidesPhotosProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        float fDip2Px = UIUtils.dip2Px(context, 3.0f);
        this.b = fDip2Px;
        this.c = fDip2Px;
        this.e = true;
    }

    public final void LJ(float f, int i) {
        LIZLLL(this, i, 0.0f, 0L, 12);
        LIZLLL(this, i, f, 0L, 12);
    }

    public final StoryProgressBar LIZIZ(int i, int i2) {
        boolean z;
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StoryProgressBar storyProgressBar = new StoryProgressBar(context);
        if (getOrientation() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            layoutParams = new LinearLayout.LayoutParams(0, -1);
            layoutParams.weight = 1.0f;
            if (i < i2 - 1) {
                int i3 = (int) this.c;
                layoutParams.rightMargin = i3;
                layoutParams.setMarginEnd(i3);
            }
        } else {
            storyProgressBar.setOrientation(1);
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.height = this.g;
            layoutParams.width = this.f;
            if (i < i2 - 1) {
                layoutParams.bottomMargin = (int) this.c;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(storyProgressBar, layoutParams);
        ProgressBarConfig progressBarConfig = this.d;
        if (progressBarConfig != null) {
            storyProgressBar.setProgressBarConfig(progressBarConfig);
        }
        return storyProgressBar;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.e || this.h) {
            int childCount = getChildCount();
            LIZ(childCount);
            for (int i3 = 0; i3 < childCount; i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.height = this.g;
                    layoutParams2.weight = 1.0f;
                    if (i3 < childCount - 1) {
                        if (getOrientation() == 0) {
                            int i4 = (int) this.c;
                            layoutParams2.rightMargin = i4;
                            layoutParams2.setMarginEnd(i4);
                        } else {
                            layoutParams2.bottomMargin = (int) this.c;
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams2);
                }
            }
            this.e = false;
            this.h = false;
        }
    }

    public static void LIZLLL(PoiSlidesPhotosProgressBar poiSlidesPhotosProgressBar, int i, float f, long j, int i2) {
        boolean z;
        if ((i2 & 4) != 0) {
            j = 300;
        }
        if ((i2 & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (poiSlidesPhotosProgressBar.a != i) {
            if (f == 1.0f) {
                poiSlidesPhotosProgressBar.LJ(f, i);
            } else {
                poiSlidesPhotosProgressBar.LIZJ(i);
            }
        } else {
            int childCount = poiSlidesPhotosProgressBar.getChildCount();
            for (int i3 = i + 1; i3 < childCount; i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(poiSlidesPhotosProgressBar, i3);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof StoryProgressBar) {
                    ((StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).LIZIZ(0.0f, false);
                }
            }
            if (i >= 0 && i < poiSlidesPhotosProgressBar.getChildCount()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(poiSlidesPhotosProgressBar, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof StoryProgressBar) {
                    StoryProgressBar storyProgressBar = (StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                    storyProgressBar.setAnimationInterval(j);
                    storyProgressBar.LIZIZ(f, z);
                }
            }
        }
        poiSlidesPhotosProgressBar.a = i;
    }
}
