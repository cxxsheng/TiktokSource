package com.ss.android.ugc.tools.view.style;

import X.C0XNL;
import X.InterfaceC744600T2p;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StyleTabLayout extends TabLayout {
    public InterfaceC744600T2p a;
    public int b;
    public int c;

    @Override // com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout
    public final void clearOnTabSelectedListeners() {
        this.a = null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout
    public final void addOnTabSelectedListener(InterfaceC744600T2p listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout, android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.sty.StyleTabLayout", "com_ss_android_ugc_tools_view_style_StyleTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c27);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c28);
        setOverScrollMode(2);
        setTabTextColors(this.c, this.b);
        setSelectedTabIndicatorColor(this.b);
        setTabMargin(14);
        super.addOnTabSelectedListener(new InterfaceC744600T2p() { // from class: X.0T2o
            @Override // X.InterfaceC744600T2p
            public final void LIZIZ(C1374850llw tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                InterfaceC744600T2p interfaceC744600T2p = this.LIZ.a;
                if (interfaceC744600T2p != null) {
                    Intrinsics.checkNotNull(interfaceC744600T2p);
                    interfaceC744600T2p.LIZIZ(tab);
                }
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZJ(C1374850llw tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                InterfaceC744600T2p interfaceC744600T2p = this.LIZ.a;
                if (interfaceC744600T2p != null) {
                    Intrinsics.checkNotNull(interfaceC744600T2p);
                    interfaceC744600T2p.LIZJ(tab);
                }
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZ(C1374850llw tab, boolean z) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                InterfaceC744600T2p interfaceC744600T2p = this.LIZ.a;
                if (interfaceC744600T2p != null) {
                    Intrinsics.checkNotNull(interfaceC744600T2p);
                    interfaceC744600T2p.LIZ(tab, z);
                }
            }
        });
    }
}
