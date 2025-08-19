package com.ss.android.ugc.aweme.homepage.ui.titlebar;

import X.C0B11;
import X.C0XNL;
import X.InterfaceC21645619gh;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.MainTitleMeasureOnceOpt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MainTitleBar extends MeasureOnceRelativeLayout2 implements C0B11, InterfaceC21645619gh {

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList<Function1<Integer, Unit>> f10401t;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MainTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVisibility: ");
        sb.append(i);
        ALog.i("MainTitleBar", StringBuilderCache.release(sb));
        super.setVisibility(i);
    }

    @Override // X.InterfaceC21645619gh
    public final void LIZ(int i) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null && layoutParams.width != i) {
            layoutParams.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            Iterator<Function1<Integer, Unit>> it = this.f10401t.iterator();
            while (it.hasNext()) {
                it.next().invoke(Integer.valueOf(i));
            }
        }
    }

    @Override // com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2, X.C2234511CRa, X.C285500B0v, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ui.tit.MainTitleBar", "com_ss_android_ugc_aweme_homepage_ui_titlebar_MainTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MainTitleBar(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0, 0);
        this.f10401t = new ArrayList<>();
        setEnableOptimize(((Boolean) MainTitleMeasureOnceOpt.LIZ.getValue()).booleanValue());
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1571, this);
        setClipChildren(false);
    }
}
