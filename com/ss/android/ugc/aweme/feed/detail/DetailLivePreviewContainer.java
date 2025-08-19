package com.ss.android.ugc.aweme.feed.detail;

import X.C0XNL;
import X.C0ZP4;
import X.C0ZP5;
import X.C0ZP6;
import X.C0ZTD;
import X.C0ZTE;
import X.C0ZTF;
import X.C0ZTJ;
import X.C14HE;
import X.C905040ZVr;
import X.C913390Zle;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.utils.LiveScreenUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DetailLivePreviewContainer extends FrameLayout implements C0ZTE {
    public static final C0ZP5 f;
    public C0ZTF a;
    public LivePlayerView b;
    public final FrameLayout c;
    public boolean d;
    public final Lazy e;

    public View getView() {
        return this;
    }

    static {
        C0ZP5 c0zp5 = C0ZP4.LIZ;
        f = C0ZP6.LIZ("detail_live_preview");
    }

    private final C0ZTJ getLiveStrategyOuterService() {
        return (C0ZTJ) this.e.getValue();
    }

    private final int getScreenWidth() {
        Lazy lazy = LiveScreenUtils.LIZ;
        return LiveScreenUtils.LIZLLL(getContext());
    }

    @Override // X.C0ZTE
    public void setPlayerEventCallback(C0ZTF callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailLivePreviewContainer(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(766));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.de.DetailLivePreviewContainer", "com_ss_android_ugc_aweme_feed_detail_DetailLivePreviewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.Room r14) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail.DetailLivePreviewContainer.LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    public final void LIZ(Room room, Pair<Integer, Integer> pair) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZIZ;
        FrameLayout.LayoutParams layoutParams;
        if (pair == null) {
            return;
        }
        int iIntValue = pair.getFirst().intValue();
        int iIntValue2 = pair.getSecond().intValue();
        C913390Zle.LIZJ(getContext());
        ViewGroup.LayoutParams layoutParams2 = this.c.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            if (iIntValue > iIntValue2) {
                int screenWidth = getScreenWidth();
                marginLayoutParams.width = screenWidth;
                marginLayoutParams.height = (int) (screenWidth * (iIntValue2 / iIntValue));
                if ((marginLayoutParams instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) marginLayoutParams) != null) {
                    layoutParams.gravity = 1;
                }
                if (room.isMergeVSRoom()) {
                    iLIZIZ = C905040ZVr.LJIIIIZZ();
                } else if (C14HE.LJIIJJI() == 0) {
                    iLIZIZ = C905040ZVr.LIZIZ() + LiveScreenUtils.LJ();
                } else {
                    iLIZIZ = C905040ZVr.LIZIZ();
                }
                marginLayoutParams.topMargin = iLIZIZ;
            } else {
                LivePlayerView livePlayerView = this.b;
                if (livePlayerView != null) {
                    livePlayerView.setScaleType(2);
                }
                marginLayoutParams.width = -1;
                marginLayoutParams.height = -1;
                marginLayoutParams.topMargin = 0;
            }
            C0ZTD.LIZ("adjustLiveSize room(" + room.getRoomId() + "), params = " + marginLayoutParams.height + ", " + marginLayoutParams.width);
        }
    }
}
