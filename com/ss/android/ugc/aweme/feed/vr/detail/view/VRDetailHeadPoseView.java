package com.ss.android.ugc.aweme.feed.vr.detail.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class VRDetailHeadPoseView extends AppCompatImageView {
    public double a;
    public HeadPoseState b;

    public final double getMRotation() {
        return this.a;
    }

    public final HeadPoseState getState() {
        return this.b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class HeadPoseState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HeadPoseState[] $VALUES;
        public static final HeadPoseState FIXED;
        public static final HeadPoseState FREE;

        public static EnumEntries<HeadPoseState> getEntries() {
            return $ENTRIES;
        }

        public static HeadPoseState[] values() {
            return (HeadPoseState[]) $VALUES.clone();
        }

        static {
            HeadPoseState headPoseState = new HeadPoseState("FREE", 0);
            FREE = headPoseState;
            HeadPoseState headPoseState2 = new HeadPoseState("FIXED", 1);
            FIXED = headPoseState2;
            HeadPoseState[] headPoseStateArr = {headPoseState, headPoseState2};
            $VALUES = headPoseStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(headPoseStateArr);
        }

        public static HeadPoseState valueOf(String str) {
            return (HeadPoseState) Enum.valueOf(HeadPoseState.class, str);
        }

        public HeadPoseState(String str, int i) {
        }
    }

    public final void setMRotation(double d) {
        this.a = d;
    }

    public final void setState(HeadPoseState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.b = value;
        if (value == HeadPoseState.FREE) {
            setImageResource(R.drawable.__res_0x7f0815e5);
        } else {
            setImageResource(R.drawable.__res_0x7f0815e4);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vr.de.v.VRDetailHeadPoseView", "com_ss_android_ugc_aweme_feed_vr_detail_view_VRDetailHeadPoseView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VRDetailHeadPoseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = HeadPoseState.FREE;
        setImageResource(R.drawable.__res_0x7f0815e5);
        setBackgroundResource(R.drawable.__res_0x7f0815e3);
    }
}
