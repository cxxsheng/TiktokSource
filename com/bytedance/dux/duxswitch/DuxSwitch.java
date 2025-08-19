package com.bytedance.dux.duxswitch;

import X.C0XNL;
import X.C773960UHn;
import X.C840010Wqa;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DuxSwitch extends C840010Wqa {
    public static final DuxComponent P0 = DuxComponent.SWITCH;
    public boolean H0;
    public final boolean L0;
    public final boolean T;
    public boolean U;
    public final boolean V;
    public final boolean W;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class DuxSwitchStyleMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DuxSwitchStyleMode[] $VALUES;
        public static final DuxSwitchStyleMode DARK;
        public static final DuxSwitchStyleMode DEFAULT;
        public static final DuxSwitchStyleMode LIGHT;

        public static EnumEntries<DuxSwitchStyleMode> getEntries() {
            return $ENTRIES;
        }

        public static DuxSwitchStyleMode[] values() {
            return (DuxSwitchStyleMode[]) $VALUES.clone();
        }

        static {
            DuxSwitchStyleMode duxSwitchStyleMode = new DuxSwitchStyleMode("DARK", 0);
            DARK = duxSwitchStyleMode;
            DuxSwitchStyleMode duxSwitchStyleMode2 = new DuxSwitchStyleMode("LIGHT", 1);
            LIGHT = duxSwitchStyleMode2;
            DuxSwitchStyleMode duxSwitchStyleMode3 = new DuxSwitchStyleMode("DEFAULT", 2);
            DEFAULT = duxSwitchStyleMode3;
            DuxSwitchStyleMode[] duxSwitchStyleModeArr = {duxSwitchStyleMode, duxSwitchStyleMode2, duxSwitchStyleMode3};
            $VALUES = duxSwitchStyleModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(duxSwitchStyleModeArr);
        }

        public static DuxSwitchStyleMode valueOf(String str) {
            return (DuxSwitchStyleMode) Enum.valueOf(DuxSwitchStyleMode.class, str);
        }

        public DuxSwitchStyleMode(String str, int i) {
        }
    }

    public final void LIZLLL() {
        this.U = false;
        if (getParent() instanceof ViewGroup) {
            Object parent = getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((View) parent).setTouchDelegate(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0079  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            r4 = this;
            super.onAttachedToWindow()
            boolean r0 = r4.U
            if (r0 == 0) goto L35
            boolean r0 = r4.L0
            r3 = 1
            r1 = 21
            if (r0 == 0) goto L36
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r3, r1, r0)
            int r2 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
        L1f:
            r0 = 4
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r3, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r2 = r2 + r0
            com.bytedance.dux.tools.ViewExtensionsKt.expandTouchArea(r4, r2)
        L35:
            return
        L36:
            boolean r0 = r4.H0
            if (r0 == 0) goto L79
            boolean r0 = r4.T
            if (r0 == 0) goto L62
            float r2 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r1 = r0.fontScale
            r0 = 1066611507(0x3f933333, float:1.15)
            float r0 = kotlin.ranges.RangesKt.coerceAtMost(r1, r0)
            float r2 = r2 * r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r3, r2, r0)
            int r2 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L1f
        L62:
            boolean r0 = r4.T
            if (r0 != 0) goto L79
            float r2 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
            r0 = 2
            float r0 = android.util.TypedValue.applyDimension(r0, r2, r1)
            int r2 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L1f
        L79:
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r3, r1, r0)
            int r2 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.duxswitch.DuxSwitch.onAttachedToWindow():void");
    }

    @Override // X.C840010Wqa, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        LJ(z, true);
    }

    public final void setCheckedWithoutFeedback(boolean z) {
        LJ(z, false);
    }

    private final void setAdaptLargeFontInternal(Boolean bool) {
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.H0 = DuxLargeFontHelper.LIZ(P0, bool);
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        float f;
        super.setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        setAlpha(f);
    }

    @Override // X.C840010Wqa, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.duxswitch.DuxSwitch", "com_bytedance_dux_duxswitch_DuxSwitch_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDrawableStyle(DuxSwitchStyleMode styleMode) {
        Integer numValueOf;
        TransitionDrawable transitionDrawable;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(styleMode, "styleMode");
        int i = C773960UHn.LIZ[styleMode.ordinal()];
        Object objCreateFailure = null;
        if (i != 1) {
            if (i != 2) {
                if (!this.W && !this.V) {
                    return;
                } else {
                    numValueOf = Integer.valueOf(R.color.__res_0x7f0600f3);
                }
            } else if (this.V) {
                return;
            } else {
                numValueOf = Integer.valueOf(R.color.__res_0x7f0601ed);
            }
        } else if (this.W) {
            return;
        } else {
            numValueOf = Integer.valueOf(R.color.__res_0x7f06008e);
        }
        if (numValueOf == null) {
            return;
        }
        int iIntValue = numValueOf.intValue();
        try {
            Drawable trackDrawable = getTrackDrawable();
            if ((trackDrawable instanceof TransitionDrawable) && (transitionDrawable = (TransitionDrawable) trackDrawable) != null && (drawable = transitionDrawable.getDrawable(0)) != null) {
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, iIntValue));
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.du.duxswitch.DuxSwitch", "setDrawableStyle", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1865boximpl(objCreateFailure);
    }

    public final void LJ(boolean z, boolean z2) {
        if (z != isChecked() && (getTrackDrawable() instanceof TransitionDrawable)) {
            if (z) {
                Drawable trackDrawable = getTrackDrawable();
                Intrinsics.checkNotNull(trackDrawable, "null cannot be cast to non-null type android.graphics.drawable.TransitionDrawable");
                ((TransitionDrawable) trackDrawable).startTransition(180);
            } else {
                Drawable trackDrawable2 = getTrackDrawable();
                Intrinsics.checkNotNull(trackDrawable2, "null cannot be cast to non-null type android.graphics.drawable.TransitionDrawable");
                ((TransitionDrawable) trackDrawable2).reverseTransition(180);
            }
            if (z2) {
                performHapticFeedback(1, 2);
            }
        }
        super.setChecked(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DuxSwitch(final android.content.Context r20, android.util.AttributeSet r21) {
        /*
            Method dump skipped, instructions count: 1026
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.duxswitch.DuxSwitch.<init>(android.content.Context, android.util.AttributeSet):void");
    }
}
