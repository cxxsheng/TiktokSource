package com.ss.android.ugc.aweme.feed.widget;

import X.C0XNL;
import X.C2265751DfW;
import X.InterfaceC815030VrO;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.genre.DiggPadUISizeManager;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.zoominsizemanager.DiggUISizeManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DiggAnimationLayout extends FrameLayout {
    public final HashMap<String, View> a;
    public String b;

    public final String getType() {
        String str = this.b;
        if (str != null && str.length() != 0) {
            return this.b;
        }
        return "common";
    }

    public final void setType(String str) {
        this.b = str;
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        View view = this.a.get(getType());
        if (view != null) {
            view.setSelected(z);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.DiggAnimationLayout", "com_ss_android_ugc_aweme_feed_widget_DiggAnimationLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggAnimationLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new HashMap<>();
        this.b = "common";
        LIZ(null, "common");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r3 = "getContext(...)"
            if (r7 == 0) goto L77
            java.lang.String r0 = "common"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            r5 = 1
            r0 = r0 ^ 1
            r1 = 0
            if (r0 == 0) goto L77
            com.ss.android.ugc.aweme.feed.model.MainArchCommon r0 = r7.mainArchCommon
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.feed.model.DiggAlienationInfo r0 = r0.diggAlienationInfo
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.feed.model.LottieConfigStruct r0 = r0.getLottieConfig()
            if (r0 == 0) goto L75
            java.lang.Integer r2 = r0.getTotalFrame()
        L22:
            com.ss.android.ugc.aweme.feed.model.MainArchCommon r0 = r7.mainArchCommon
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.feed.model.DiggAlienationInfo r0 = r0.diggAlienationInfo
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.feed.model.LottieConfigStruct r0 = r0.getLottieConfig()
            if (r0 == 0) goto L34
            java.lang.Integer r1 = r0.getDivideFrame()
        L34:
            if (r2 == 0) goto L77
            int r0 = r2.intValue()
            if (r0 <= 0) goto L77
            if (r1 == 0) goto L77
            int r0 = r1.intValue()
            if (r0 <= 0) goto L77
            X.0USs r4 = new X.0USs
            int r1 = r1.intValue()
            int r0 = r2.intValue()
            r4.<init>(r1, r0)
            com.ss.android.ugc.aweme.feed.widget.DiggAnimationViewV2 r2 = new com.ss.android.ugc.aweme.feed.widget.DiggAnimationViewV2
            android.content.Context r0 = r6.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            r2.<init>(r0, r8, r4)
            android.content.Context r0 = r2.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            LIZIZ(r2, r0, r5)
            r0 = 8
            r2.setVisibility(r0)
        L6c:
            r6.addView(r2)
            java.util.HashMap<java.lang.String, android.view.View> r0 = r6.a
            r0.put(r8, r2)
            return
        L75:
            r2 = r1
            goto L22
        L77:
            com.ss.android.ugc.aweme.feed.widget.DiggAnimationView r2 = new com.ss.android.ugc.aweme.feed.widget.DiggAnimationView
            android.content.Context r0 = r6.getContext()
            r2.<init>(r0)
            android.content.Context r1 = r2.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            r0 = 0
            LIZIZ(r2, r1, r0)
            X.0Vt1 r0 = X.C816040Vt1.LIZJ
            if (r0 != 0) goto L96
            X.0Vt1 r0 = new X.0Vt1
            r0.<init>()
            X.C816040Vt1.LIZJ = r0
        L96:
            X.0Vt1 r1 = X.C816040Vt1.LIZJ
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.widget.helper.CommonDiggController"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.content.Context r0 = r2.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            android.graphics.drawable.Drawable r0 = r1.LIZIZ(r0)
            r2.setImageDrawable(r0)
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.DiggAnimationLayout.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    public final void LIZJ(Aweme aweme, InterfaceC815030VrO interfaceC815030VrO) {
        DiggAnimationView diggAnimationView;
        if (!this.a.containsKey(getType())) {
            String type = getType();
            if (type == null) {
                type = "common";
            }
            LIZ(aweme, type);
        }
        boolean z = false;
        for (Map.Entry<String, View> entry : this.a.entrySet()) {
            if (Intrinsics.areEqual(entry.getKey(), getType())) {
                entry.getValue().setVisibility(0);
                View value = entry.getValue();
                if ((value instanceof DiggAnimationView) && (diggAnimationView = (DiggAnimationView) value) != null) {
                    diggAnimationView.setImageDrawable(diggAnimationView.LIZJ(aweme, interfaceC815030VrO));
                }
                entry.getValue().setSelected(isSelected());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showView: ");
                sb.append(getType());
                sb.append(", size:  ");
                sb.append(this.a.size());
                sb.append(", ");
                sb.append(entry.getKey());
                sb.append(' ');
                sb.append(entry.getValue());
                CrashlyticsWrapper.log(4, "DiggAnimationLayout", StringBuilderCache.release(sb));
                z = true;
            } else {
                entry.getValue().setVisibility(8);
            }
        }
        if (z) {
            return;
        }
        int size = this.a.size();
        LIZ(aweme, "common");
        View view = this.a.get("common");
        if (view != null) {
            view.setVisibility(0);
        }
        Exception exc = new Exception("DiggAnimationLayout");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("size: ");
        sb2.append(size);
        sb2.append(' ');
        sb2.append(this.a.size());
        Ensure.ensureNotReachHere(exc, StringBuilderCache.release(sb2));
    }

    public static void LIZIZ(AppCompatImageView appCompatImageView, Context context, boolean z) {
        int iLIZIZ;
        if (!C2265751DfW.LIZIZ.LIZJ() && !FeedLargeScreenAdaption.LIZJ()) {
            if (z) {
                iLIZIZ = DiggUISizeManager.Companion.LIZ(context);
            } else {
                iLIZIZ = DiggUISizeManager.Companion.LIZIZ(context);
            }
        } else if (z) {
            iLIZIZ = DiggPadUISizeManager.Companion.LIZ(context);
        } else {
            iLIZIZ = DiggPadUISizeManager.Companion.LIZIZ(context);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iLIZIZ, iLIZIZ);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, layoutParams);
        appCompatImageView.setFocusableInTouchMode(false);
        appCompatImageView.setFocusable(false);
        appCompatImageView.setImportantForAccessibility(2);
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
    }
}
