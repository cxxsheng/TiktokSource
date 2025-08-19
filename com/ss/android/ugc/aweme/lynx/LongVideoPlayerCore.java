package com.ss.android.ugc.aweme.lynx;

import X.C09DR;
import X.C0XNL;
import X.C1687510tuE;
import X.InterfaceC1685040tqF;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DashVideoInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.setting.LongVideoPlayerCoreFixSetting;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LongVideoPlayerCore extends FrameLayout {
    public final Lazy a;

    private final boolean getAttached() {
        return getDataProvider().LJ;
    }

    private final C09DR getMPlayer() {
        return getDataProvider().LIZ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setAttached(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
    }

    public final void LIZ() {
        C09DR mPlayer = getMPlayer();
        if (mPlayer != null) {
            mPlayer.LJLL();
        }
    }

    public final C1687510tuE getDataProvider() {
        return (C1687510tuE) this.a.getValue();
    }

    public final void LIZIZ() {
        Aweme aweme;
        Video video;
        DashVideoInfo dashVideoInfo;
        if (getAttached() && (aweme = getDataProvider().LIZIZ) != null && aweme.getAid() != null && (video = aweme.getVideo()) != null && video.hasValidDash()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playMedia aid");
            sb.append(aweme.getAid());
            sb.append(" dashVideoInfo: ");
            Video video2 = aweme.getVideo();
            if (video2 != null) {
                dashVideoInfo = video2.getDashVideoInfo();
            } else {
                dashVideoInfo = null;
            }
            sb.append(dashVideoInfo);
            sb.append(" startPosition:");
            sb.append(getDataProvider().LIZJ);
            StringBuilderCache.release(sb);
            C09DR mPlayer = getMPlayer();
            if (mPlayer != null) {
                mPlayer.LJJLJ(InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, new ALambdaS506S0200000_33(this, aweme, 42)));
            }
        }
    }

    public final void LIZJ() {
        String aid;
        String aid2;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        SimVideoUrlModel simVideoUrlModelLJJIII;
        if (LongVideoPlayerCoreFixSetting.INSTANCE.getConfig().getPlayerStopFixEnable()) {
            Aweme aweme = getDataProvider().LIZIZ;
            String sourceId = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (!TextUtils.isEmpty(aid)) {
                Aweme aweme2 = getDataProvider().LIZIZ;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                C09DR mPlayer = getMPlayer();
                if (mPlayer != null && (videoInfoProvider = mPlayer.getVideoInfoProvider()) != null && (simVideoUrlModelLJJIII = videoInfoProvider.LJJIII()) != null) {
                    sourceId = simVideoUrlModelLJJIII.getSourceId();
                }
                if (!TextUtils.equals(aid2, sourceId)) {
                    return;
                }
            }
        }
        C09DR mPlayer2 = getMPlayer();
        if (mPlayer2 != null) {
            mPlayer2.stop();
        }
    }

    public final String getSubTag() {
        HashMap<String, String> map = getDataProvider().LJIIIIZZ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey().equals("enter_from") && entry.getValue() != null) {
                    return entry.getValue();
                }
                if (entry.getKey().equals("enter_type") && entry.getValue() != null) {
                    return entry.getValue();
                }
            }
            return "lynx_component";
        }
        return "lynx_component";
    }

    private final void setAttached(boolean z) {
        getDataProvider().LJ = z;
    }

    private final void setMPlayer(C09DR c09dr) {
        getDataProvider().LIZ = c09dr;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ly.LongVideoPlayerCore", "com_ss_android_ugc_aweme_lynx_LongVideoPlayerCore_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoPlayerCore(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(493));
    }
}
