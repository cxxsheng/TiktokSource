package com.ss.android.ugc.aweme.base.module.player.newplayer.mask;

import X.C0XNL;
import X.C0YN2;
import X.C1181120gjT;
import X.C850700XIr;
import X.C850710XIs;
import X.C864970Xpk;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PaidTagView extends RelativeLayout {
    public final DuxTextView a;
    public final DuxTextView b;

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.LayoutParams(-2, -2);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.pl.newplayer.mas.PaidTagView", "com_ss_android_ugc_aweme_base_module_player_newplayer_mask_PaidTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C850700XIr c850700XIr) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[bind] ");
        sb.append(c850700XIr);
        C1181120gjT.LIZ("PaidTagModule", StringBuilderCache.release(sb));
        int i2 = 8;
        if (c850700XIr != null && c850700XIr.LIZLLL()) {
            setVisibility(0);
            this.a.setText(c850700XIr.LIZJ());
            this.b.setText(c850700XIr.LIZIZ());
            DuxTextView duxTextView = this.a;
            String strLIZJ = c850700XIr.LIZJ();
            if (strLIZJ != null && strLIZJ.length() != 0) {
                i = 0;
            } else {
                i = 8;
            }
            C864970Xpk.LIZIZ(i, duxTextView);
            DuxTextView duxTextView2 = this.b;
            String strLIZIZ = c850700XIr.LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                i2 = 0;
            }
            C864970Xpk.LIZIZ(i2, duxTextView2);
            return;
        }
        this.a.setText("");
        this.b.setText("");
        C864970Xpk.LIZIZ(0, this.a);
        C864970Xpk.LIZIZ(0, this.b);
        setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidTagView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setId(R.id.xhs);
        SceneContextHookUtil.setViewInvokePoint(duxTextView, "com.ss.android.ugc.aweme.base.module.player.newplayer.mask.PaidTagView.<init>()");
        duxTextView.setBackgroundResource(R.drawable.__res_0x7f085674);
        duxTextView.setGravity(17);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF703A17"));
        duxTextView.setTextSize(12.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, C850710XIs.LIZJ(20));
        layoutParams.addRule(9, -1);
        addView(duxTextView, layoutParams);
        duxTextView.setPadding(C850710XIs.LIZJ(4), 0, C850710XIs.LIZJ(4), 0);
        this.a = duxTextView;
        DuxTextView duxTextView2 = new DuxTextView(context, null, 0);
        duxTextView2.setId(R.id.xhr);
        SceneContextHookUtil.setViewInvokePoint(duxTextView2, "com.ss.android.ugc.aweme.base.module.player.newplayer.mask.PaidTagView.<init>()");
        duxTextView2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#804D4D4D"));
        duxTextView2.setPadding(C850710XIs.LIZJ(4), 0, C850710XIs.LIZJ(4), 0);
        duxTextView2.setGravity(17);
        duxTextView2.setTextColor(-1);
        duxTextView2.setTextSize(12.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, C850710XIs.LIZJ(20));
        layoutParams2.addRule(6, R.id.xhs);
        layoutParams2.addRule(8, R.id.xhs);
        layoutParams2.addRule(17, R.id.xhs);
        addView(duxTextView2, layoutParams2);
        duxTextView2.setPadding(C850710XIs.LIZJ(4), 0, C850710XIs.LIZJ(4), 0);
        this.b = duxTextView2;
        C0YN2.LJIIJ(this, C850710XIs.LIZJ(1), true, true, true, true);
    }
}
