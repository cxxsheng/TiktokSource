package com.ss.android.ugc.aweme.base.module.player.newplayer.mask;

import X.C0XNL;
import X.C0YN2;
import X.C1181120gjT;
import X.C850690XIq;
import X.C850710XIs;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CoverTagView extends DuxTextView {
    public final void LJIJJLI(C850690XIq c850690XIq) {
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[bind] ");
        if (c850690XIq != null) {
            strLIZ = c850690XIq.LIZ();
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        C1181120gjT.LIZ("CoverTagView", StringBuilderCache.release(sb));
        if (c850690XIq == null) {
            setVisibility(8);
            setText("");
        } else {
            setVisibility(0);
            setText(c850690XIq.LIZ());
        }
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.pl.newplayer.mas.CoverTagView", "com_ss_android_ugc_aweme_base_module_player_newplayer_mask_CoverTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverTagView(Context context, AttributeSet attrs) {
        super(context, attrs, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        setTextSize(12.0f);
        setTextColor(-1);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57292929"));
        C0YN2.LJIIJ(this, C850710XIs.LIZJ(1), true, true, true, true);
        setGravity(2);
        setPadding(C850710XIs.LIZJ(4), 0, C850710XIs.LIZJ(4), 0);
    }
}
