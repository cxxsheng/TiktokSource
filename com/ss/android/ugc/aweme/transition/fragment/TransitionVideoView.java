package com.ss.android.ugc.aweme.transition.fragment;

import X.C0XNL;
import X.C1DW1;
import X.C300640Bjf;
import android.content.Context;
import android.graphics.Outline;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.router.SurfaceShareConfig;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public final class TransitionVideoView extends FrameLayout {
    public IPlayerManager a;
    public KeepSurfaceTextureView b;
    public View c;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra53.fra.tra54", "com_ss_android_ugc_aweme_transition_fragment_TransitionVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransitionVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.inflate(context, R.layout.__res_0x7f0d2ca6, this);
    }

    public final void LIZ(View view, final SurfaceShareConfig surfaceShareConfig, boolean z, final Aweme aweme) {
        FrameLayout.LayoutParams layoutParams;
        int iLIZIZ;
        int width;
        float x;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FragmentActivity fragmentActivityLIZ = C300640Bjf.LIZ(context);
        if (fragmentActivityLIZ == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            if (z) {
                iLIZIZ = C1DW1.LIZIZ(fragmentActivityLIZ, aweme);
                if (surfaceShareConfig.getHeight() < iLIZIZ) {
                    floatRef.element += (iLIZIZ - surfaceShareConfig.getHeight()) / 2.0f;
                }
            } else {
                iLIZIZ = 0;
            }
            layoutParams.height = Math.max(surfaceShareConfig.getHeight(), iLIZIZ);
            if (z) {
                width = ScreenUtils.getScreenWidth(fragmentActivityLIZ);
            } else {
                width = surfaceShareConfig.getWidth();
            }
            layoutParams.width = width;
            float y = 0.0f;
            if (z) {
                x = 0.0f;
            } else {
                x = surfaceShareConfig.getX();
            }
            view.setX(x);
            if (!z) {
                y = surfaceShareConfig.getY();
            }
            view.setY(y);
            if (C1DW1.LJIIIZ(aweme)) {
                view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.1DW3
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view2, Outline outline) {
                        float f;
                        float height = surfaceShareConfig.getHeight();
                        FakeHorizontalStruct fakeHorizontalStruct = aweme.fakeHorizontalInfo;
                        float f2 = 0.0f;
                        if (fakeHorizontalStruct != null) {
                            f = (float) fakeHorizontalStruct.top;
                        } else {
                            f = 0.0f;
                        }
                        float f3 = floatRef.element;
                        float f4 = (f * height) - f3;
                        if (fakeHorizontalStruct != null) {
                            f2 = (float) fakeHorizontalStruct.bottom;
                        }
                        float f5 = (height * f2) + f3;
                        if (outline != null) {
                            outline.setRect(surfaceShareConfig.getX(), (int) f4, (-surfaceShareConfig.getX()) + surfaceShareConfig.getWidth(), (int) f5);
                        }
                    }
                });
                view.setClipToOutline(true);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
