package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim;

import X.C06RD;
import X.C0XNL;
import X.C568550MBm;
import X.C759160TjT;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class UnifyConsoleBar extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public String f;
    public C06RD g;

    public final C06RD getListener() {
        return this.g;
    }

    private final View getBackView() {
        return (View) this.d.getValue();
    }

    private final View getCurrentTimeView() {
        return (View) this.a.getValue();
    }

    private final ImageView getPlayView() {
        return (ImageView) this.c.getValue();
    }

    private final ViewGroup getTimeRoot() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    private final View getTotalTimeView() {
        return (View) this.b.getValue();
    }

    public final void setListener(C06RD c06rd) {
        this.g = c06rd;
    }

    public final void setPlayDesc(CharSequence desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        ImageView playView = getPlayView();
        if (playView != null) {
            playView.setContentDescription(desc);
        }
    }

    public final void setPlayIcon(int i) {
        ImageView playView = getPlayView();
        if (playView != null) {
            playView.setImageResource(i);
        }
    }

    public final void setBackVisibility(boolean z) {
        if (z) {
            View backView = getBackView();
            if (backView != null) {
                C759160TjT.LJ(backView);
                return;
            }
            return;
        }
        View backView2 = getBackView();
        if (backView2 == null) {
            return;
        }
        C759160TjT.LIZIZ(backView2);
    }

    public final void setCurrentTime(int i) {
        TextView textView;
        String strLIZJ = C568550MBm.LIZJ(i);
        View currentTimeView = getCurrentTimeView();
        if (currentTimeView instanceof TextView) {
            textView = (TextView) currentTimeView;
        } else {
            textView = null;
        }
        if (!Intrinsics.areEqual((Object) null, strLIZJ) && textView != null) {
            textView.setText(strLIZJ);
        }
    }

    public final void setTimeVisibility(boolean z) {
        if (z) {
            C759160TjT.LJ(getTimeRoot());
        } else {
            C759160TjT.LIZIZ(getTimeRoot());
        }
    }

    public final void setTotalTime(int i) {
        TextView textView;
        String strLIZJ = C568550MBm.LIZJ(i);
        if (Intrinsics.areEqual(this.f, strLIZJ)) {
            return;
        }
        this.f = strLIZJ;
        View totalTimeView = getTotalTimeView();
        if ((totalTimeView instanceof TextView) && (textView = (TextView) totalTimeView) != null) {
            textView.setText(strLIZJ);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.pa.edi9.tri3.UnifyConsoleBar", "com_ss_android_ugc_aweme_tools_infini_unifyeditor_panel_editpanel_trim_UnifyConsoleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UnifyConsoleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyConsoleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 237));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, ReportExperiment.MASK_REPORT));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 238));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 236));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 239));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2137, this);
        ImageView playView = getPlayView();
        if (playView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(playView, new ACListenerS41S0100000_3(this, 433));
        }
        View backView = getBackView();
        if (backView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backView, new ACListenerS41S0100000_3(this, 434));
        }
    }
}
