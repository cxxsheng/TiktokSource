package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ViewHolderCommonTagTextView extends DmtTextView {
    public ViewHolderCommonTagTextView() {
        throw null;
    }

    public final void LJIL() {
        setText("");
        setVisibility(8);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.ViewHolderCommonTagTextView", "com_ss_android_ugc_aweme_feed_ui_ViewHolderCommonTagTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDouLandlordType(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        setText(desc);
        setBackgroundResource(R.drawable.__res_0x7f084db5);
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        setTypeface(Typeface.defaultFromStyle(1));
    }

    public final void setFoodTagType(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        setText(desc);
        setBackgroundResource(R.drawable.__res_0x7f084db7);
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        setTypeface(Typeface.defaultFromStyle(1));
    }

    public final void setFriendOrFollowType(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        setText(desc);
        setBackgroundResource(R.drawable.__res_0x7f084dba);
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse));
        setTypeface(Typeface.defaultFromStyle(1));
    }

    public final void setRecordType(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        setText(desc);
        setBackgroundResource(R.drawable.__res_0x7f084db7);
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        setTypeface(Typeface.defaultFromStyle(1));
    }

    public final void setTalentType(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        setText(desc);
        setBackgroundResource(R.drawable.__res_0x7f084dc5);
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse));
        setTypeface(Typeface.defaultFromStyle(1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderCommonTagTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
