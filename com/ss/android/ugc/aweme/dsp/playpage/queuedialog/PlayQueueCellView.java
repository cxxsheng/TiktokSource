package com.ss.android.ugc.aweme.dsp.playpage.queuedialog;

import X.C0B9H;
import X.C0B9I;
import X.C0XNL;
import X.C2194521Anv;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PlayQueueCellView extends ConstraintLayout {
    public PlayStatus a;
    public TextView b;
    public TextView c;
    public View d;
    public AnimationImageView e;
    public C0B9H f;
    public View g;
    public C2194521Anv h;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PlayStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PlayStatus[] $VALUES;
        public static final PlayStatus NO_PLAYING;
        public static final PlayStatus PAUSE;
        public static final PlayStatus PLAYING;

        public static EnumEntries<PlayStatus> getEntries() {
            return $ENTRIES;
        }

        public static PlayStatus[] values() {
            return (PlayStatus[]) $VALUES.clone();
        }

        static {
            PlayStatus playStatus = new PlayStatus("PLAYING", 0);
            PLAYING = playStatus;
            PlayStatus playStatus2 = new PlayStatus("PAUSE", 1);
            PAUSE = playStatus2;
            PlayStatus playStatus3 = new PlayStatus("NO_PLAYING", 2);
            NO_PLAYING = playStatus3;
            PlayStatus[] playStatusArr = {playStatus, playStatus2, playStatus3};
            $VALUES = playStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(playStatusArr);
        }

        public static PlayStatus valueOf(String str) {
            return (PlayStatus) Enum.valueOf(PlayStatus.class, str);
        }

        public PlayStatus(String str, int i) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        D1(this.a);
    }

    public /* synthetic */ PlayQueueCellView(Context context) {
        this(context, null, 0);
    }

    public final void setTrackActionListener(C0B9H listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = listener;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.queuedialog.PlayQueueCellView", "com_ss_android_ugc_aweme_dsp_playpage_queuedialog_PlayQueueCellView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(PlayStatus playStatus) {
        this.a = playStatus;
        int i = C0B9I.LIZ[playStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    AnimationImageView animationImageView = this.e;
                    if (animationImageView != null) {
                        animationImageView.cancelAnimation();
                    }
                    AnimationImageView animationImageView2 = this.e;
                    if (animationImageView2 != null) {
                        animationImageView2.setVisibility(8);
                    }
                    TextView textView = this.b;
                    if (textView != null) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
                    }
                    TextView textView2 = this.c;
                    if (textView2 != null) {
                        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198));
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            AnimationImageView animationImageView3 = this.e;
            if (animationImageView3 != null) {
                animationImageView3.setVisibility(0);
            }
            AnimationImageView animationImageView4 = this.e;
            if (animationImageView4 != null) {
                animationImageView4.pauseAnimation();
            }
            TextView textView3 = this.b;
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060000));
            }
            TextView textView4 = this.c;
            if (textView4 == null) {
                return;
            }
            textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060000));
            return;
        }
        AnimationImageView animationImageView5 = this.e;
        if (animationImageView5 != null) {
            animationImageView5.setVisibility(0);
        }
        AnimationImageView animationImageView6 = this.e;
        if (animationImageView6 != null) {
            animationImageView6.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060000));
        }
        AnimationImageView animationImageView7 = this.e;
        if (animationImageView7 != null) {
            animationImageView7.playAnimation();
        }
        TextView textView5 = this.b;
        if (textView5 != null) {
            textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060000));
        }
        TextView textView6 = this.c;
        if (textView6 == null) {
            return;
        }
        textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060000));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayQueueCellView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = PlayStatus.NO_PLAYING;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d244b, this, true);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
        layoutParams.setMargins((int) UIUtils.dip2Px(context, 20.0f), 0, (int) UIUtils.dip2Px(context, 20.0f), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._032_res_0x7f0ab032);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a4__res_0x7f0a0b7c);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fu3);
        this.e = (AnimationImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tlw);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._033_res_0x7f0ab033);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 454));
        }
        View view = this.d;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(this, 455));
        }
        AnimationImageView animationImageView = this.e;
        if (animationImageView != null) {
            animationImageView.setAnimation("md_sound_wave_red.json");
        }
        AnimationImageView animationImageView2 = this.e;
        if (animationImageView2 != null) {
            animationImageView2.setRepeatCount(-1);
        }
    }
}
