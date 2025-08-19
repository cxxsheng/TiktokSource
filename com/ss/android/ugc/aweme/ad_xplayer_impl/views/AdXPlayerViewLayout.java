package com.ss.android.ugc.aweme.ad_xplayer_impl.views;

import X.C0XNL;
import X.C1544500qBZ;
import X.C1556780qVN;
import X.C1881240ywh;
import X.C1881280ywl;
import X.C1881290ywm;
import X.C19718311yc;
import X.C19766412Ff;
import X.C19768312Fy;
import X.InterfaceC1881260ywj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdXPlayerViewLayout extends FrameLayout implements InterfaceC1881260ywj {
    public boolean a;
    public boolean b;

    @Override // X.InterfaceC1881260ywj
    public void onXPlayerEvent(PlayerEvent playerEvent) {
        Integer numValueOf;
        if (playerEvent != null && (numValueOf = Integer.valueOf(playerEvent.LIZ)) != null && numValueOf.intValue() == 8) {
            this.a = true;
            C1881240ywh.LIZ.LIZIZ(this);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerViewLayout", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) throws JSONException {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 1 && this.a && !this.b) {
            Map<String, String> mapLIZIZ = C19768312Fy.LIZIZ();
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                iAppLogDepend.onEventV3Map("xplayer_first_play", mapLIZIZ);
            }
            C1556780qVN c1556780qVN = C19718311yc.LIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("refer", "xplay");
            jSONObject.put("ad_extra_data", C19768312Fy.LIZLLL());
            C1881290ywm c1881290ywm = C1881280ywl.LIZ;
            C19766412Ff c19766412Ff = c1881290ywm.LIZ;
            if (c19766412Ff != null) {
                str = c19766412Ff.LJFF;
            } else {
                str = null;
            }
            jSONObject.put("log_extra", str);
            C19766412Ff c19766412Ff2 = c1881290ywm.LIZ;
            if (c19766412Ff2 == null || (str2 = c19766412Ff2.LIZJ) == null) {
                str2 = "0";
            }
            c1556780qVN.onV1Event("embeded_ad", "cloudgame_track_xplayer_first_play", jSONObject, str2, null);
            this.b = true;
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdXPlayerViewLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C1881240ywh.LIZ.LIZ(this);
    }
}
