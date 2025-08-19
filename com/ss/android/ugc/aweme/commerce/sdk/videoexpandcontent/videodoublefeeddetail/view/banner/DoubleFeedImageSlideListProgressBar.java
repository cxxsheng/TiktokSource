package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.banner;

import X.C047S;
import X.C04DN;
import X.C04DP;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.banner.DoubleFeedImageSlideListProgressBar;
import defpackage.v2;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DoubleFeedImageSlideListProgressBar extends LinearLayout {
    public final Context a;
    public int b;
    public final int c;
    public Function1<? super Boolean, Unit> d;

    public final Function1<Boolean, Unit> getOnProgressBarSelected() {
        return this.d;
    }

    public final void setOnProgressBarSelected(Function1<? super Boolean, Unit> function1) {
        this.d = function1;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.v.ban.DoubleFeedImageSlideListProgressBar", "com_ss_android_ugc_aweme_commerce_sdk_videoexpandcontent_videodoublefeeddetail_view_banner_DoubleFeedImageSlideListProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setProgress(int i) {
        C04DN c04dn;
        C04DN c04dn2;
        int i2 = 0;
        for (Object obj : ViewKt.getChildren(this)) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            if (i2 <= i) {
                if ((view instanceof C04DN) && (c04dn2 = (C04DN) view) != null) {
                    c04dn2.setProgressBarSelected(true);
                }
            } else if ((view instanceof C04DN) && (c04dn = (C04DN) view) != null) {
                c04dn.setProgressBarSelected(false);
            }
            i2 = i3;
        }
        this.b = i;
    }

    public final void setImageSlideListProgressBar(Integer num) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.b = 0;
        if (num != null && num.intValue() > 1) {
            setVisibility(0);
            int iIntValue = num.intValue();
            for (final int i = 0; i < iIntValue; i++) {
                int iIntValue2 = num.intValue();
                Context mContext = this.a;
                Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
                C04DN c04dn = new C04DN(mContext);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
                if (i != iIntValue2 - 1) {
                    layoutParams.setMargins(0, 0, this.c, 0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04dn, layoutParams);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c04dn, new C04DP() { // from class: X.04DO
                    @Override // X.C04DP
                    public final void LIZ(View v) {
                        Function1<Boolean, Unit> onProgressBarSelected;
                        boolean z;
                        Intrinsics.checkNotNullParameter(v, "v");
                        DoubleFeedImageSlideListProgressBar doubleFeedImageSlideListProgressBar = this.c;
                        if (doubleFeedImageSlideListProgressBar.b != i && (onProgressBarSelected = doubleFeedImageSlideListProgressBar.getOnProgressBarSelected()) != null) {
                            if (i > this.c.b) {
                                z = true;
                            } else {
                                z = false;
                            }
                            onProgressBarSelected.invoke(Boolean.valueOf(z));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                });
                addView(c04dn);
            }
            setProgress(0);
            return;
        }
        setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleFeedImageSlideListProgressBar(Context ctx, AttributeSet attributeSet) {
        super(ctx, attributeSet, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = getContext();
        this.c = C047S.LIZ(Double.valueOf(5.0d));
    }
}
