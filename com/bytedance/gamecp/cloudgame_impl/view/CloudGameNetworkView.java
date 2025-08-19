package com.bytedance.gamecp.cloudgame_impl.view;

import X.C0XNL;
import X.C1791230wbW;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.gamecp.common.utils.Sp;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CloudGameNetworkView extends LinearLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public boolean i;

    public final boolean getShowNetWorkState() {
        return this.i;
    }

    private final Drawable getBNetwork() {
        return (Drawable) this.e.getValue();
    }

    private final int getBNetworkTextColor() {
        return ((Number) this.h.getValue()).intValue();
    }

    private final Drawable getGNetwork() {
        return (Drawable) this.c.getValue();
    }

    private final int getGNetworkTextColor() {
        return ((Number) this.f.getValue()).intValue();
    }

    private final Drawable getMNetwork() {
        return (Drawable) this.d.getValue();
    }

    private final int getMNetworkTextColor() {
        return ((Number) this.g.getValue()).intValue();
    }

    public final TextView getDes() {
        return (TextView) this.b.getValue();
    }

    public final ImageView getIcon() {
        return (ImageView) this.a.getValue();
    }

    public final void setShowNetWorkState(boolean z) {
        this.i = z;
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
                CatcherTrace.reportThrowable(e, "c.b.g.cl.v.CloudGameNetworkView", "com_bytedance_gamecp_cloudgame_impl_view_CloudGameNetworkView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudGameNetworkView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 362));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 361));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(261));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(263));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(259));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(262));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(264));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(260));
        LinearLayout.inflate(context, R.layout.__res_0x7f0d137b, this);
        setVisibility(8);
        setBackgroundResource(R.drawable.__res_0x7f082199);
        setPadding(UtilityKotlinExtentionsKt.LIZJ(6), UtilityKotlinExtentionsKt.LIZJ(2), UtilityKotlinExtentionsKt.LIZJ(6), UtilityKotlinExtentionsKt.LIZJ(2));
        this.i = C1791230wbW.LJFF(Sp.LIZIZ(), "key_cloud_game_show_net_state", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.Integer r4, java.lang.Integer r5) {
        /*
            r3 = this;
            boolean r0 = r3.i
            if (r0 == 0) goto La0
            r0 = 0
        L5:
            r3.setVisibility(r0)
            com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive$XplayConstants$NetworkQuality r0 = com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive$XplayConstants$NetworkQuality.GREAT
            int r1 = r0.ordinal()
            int r0 = r4.intValue()
            if (r0 == r1) goto L89
            com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive$XplayConstants$NetworkQuality r0 = com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive$XplayConstants$NetworkQuality.GOOD
            int r1 = r0.ordinal()
            int r0 = r4.intValue()
            if (r0 == r1) goto L89
            com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive$XplayConstants$NetworkQuality r0 = com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive$XplayConstants$NetworkQuality.MEDIUM
            int r1 = r0.ordinal()
            int r0 = r4.intValue()
            if (r0 != r1) goto L5a
            android.widget.ImageView r1 = r3.getIcon()
            android.graphics.drawable.Drawable r0 = r3.getMNetwork()
            r1.setImageDrawable(r0)
            android.widget.TextView r1 = r3.getDes()
            int r0 = r3.getMNetworkTextColor()
            r1.setTextColor(r0)
        L42:
            android.widget.TextView r2 = r3.getDes()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            java.lang.String r0 = "ms"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.setText(r0)
            return
        L5a:
            com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive$XplayConstants$NetworkQuality r0 = com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive$XplayConstants$NetworkQuality.BAD
            int r1 = r0.ordinal()
            int r0 = r4.intValue()
            if (r0 == r1) goto L72
            com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive$XplayConstants$NetworkQuality r0 = com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive$XplayConstants$NetworkQuality.TERRIBLE
            int r1 = r0.ordinal()
            int r0 = r4.intValue()
            if (r0 != r1) goto L42
        L72:
            android.widget.ImageView r1 = r3.getIcon()
            android.graphics.drawable.Drawable r0 = r3.getBNetwork()
            r1.setImageDrawable(r0)
            android.widget.TextView r1 = r3.getDes()
            int r0 = r3.getBNetworkTextColor()
            r1.setTextColor(r0)
            goto L42
        L89:
            android.widget.ImageView r1 = r3.getIcon()
            android.graphics.drawable.Drawable r0 = r3.getGNetwork()
            r1.setImageDrawable(r0)
            android.widget.TextView r1 = r3.getDes()
            int r0 = r3.getGNetworkTextColor()
            r1.setTextColor(r0)
            goto L42
        La0:
            r0 = 8
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.view.CloudGameNetworkView.LIZ(java.lang.Integer, java.lang.Integer):void");
    }
}
