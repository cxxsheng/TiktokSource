package com.bytedance.android.xr.ringtone.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.xrsdk_api.model.RingToneInfoData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.tools.view.widget.MarqueeTextView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrRingToneTipView extends LinearLayout {
    public static final int c = (int) UExKt.dp(10);
    public static final int d = (int) UExKt.dp(12);
    public final MarqueeTextView a;
    public final DuxImageView b;

    public final View getDiggView() {
        return this.b;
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.ringtone.v.XrRingToneTipView", "com_bytedance_android_xr_ringtone_view_XrRingToneTipView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(RingToneInfoData ringToneInfoData) {
        String musicName;
        if (ringToneInfoData != null) {
            setVisibility(0);
            CharSequence text = this.a.getText();
            StringBuilder sb = StringBuilderCache.get();
            Music musicBase = ringToneInfoData.getMusicBase();
            String authorName = null;
            if (musicBase != null) {
                musicName = musicBase.getMusicName();
            } else {
                musicName = null;
            }
            sb.append(musicName);
            sb.append(" - ");
            Music musicBase2 = ringToneInfoData.getMusicBase();
            if (musicBase2 != null) {
                authorName = musicBase2.getAuthorName();
            }
            sb.append(authorName);
            String strRelease = StringBuilderCache.release(sb);
            if (!Intrinsics.areEqual(text, strRelease)) {
                this.a.setText(strRelease);
                this.a.setMarqueeEnable(true);
            }
            DuxImageView duxImageView = this.b;
            boolean zIsDigg = ringToneInfoData.isDigg();
            this.b.setSelected(zIsDigg);
            if (zIsDigg) {
                duxImageView.setImageResource(R.drawable.__res_0x7f082cfc);
                duxImageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f062541));
                return;
            } else {
                duxImageView.setImageResource(R.drawable.__res_0x7f082d01);
                duxImageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
                return;
            }
        }
        this.a.setText("");
        this.a.setMarqueeEnable(false);
        setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrRingToneTipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4569, this);
        setGravity(16);
        setBackgroundResource(R.drawable.__res_0x7f087592);
        setPadding(c, 0, d, 0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2qi_res_0x7f0abaa6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (MarqueeTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f62);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
