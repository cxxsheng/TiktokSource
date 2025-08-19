package com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view;

import X.C03UJ;
import X.C0XNL;
import X.C0ZCT;
import X.C1181130gjU;
import X.C1204760hLb;
import X.InterfaceC1204310hKs;
import X.InterfaceC1204880hLn;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SoftInputResizeFuncLayoutView extends FrameLayout {
    public final C1204760hLb a;
    public EditText b;

    public C1204760hLb getAnimatorHelper() {
        return this.a;
    }

    public void setEditText(EditText editText) {
        this.b = editText;
    }

    public final void LIZIZ(View view) {
        C1204760hLb c1204760hLb = this.a;
        c1204760hLb.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        if (c1204760hLb.LJII.get(2) == null) {
            c1204760hLb.LJII.put(2, view);
            view.setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.inp.ke.op.v.SoftInputResizeFuncLayoutView", "com_ss_android_ugc_aweme_search_component_ui_input_keyboard_opt_view_SoftInputResizeFuncLayoutView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SoftInputResizeFuncLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new C1204760hLb();
    }

    public final void LIZ(int i, InterfaceC1204880hLn panel) {
        C1204760hLb c1204760hLb = this.a;
        c1204760hLb.getClass();
        Intrinsics.checkNotNullParameter(panel, "panel");
        c1204760hLb.LJI.put(i, panel);
    }

    public final void LIZJ(C0ZCT listener, InterfaceC1204310hKs panelChangeListener, boolean z) {
        long j;
        C1204760hLb c1204760hLb = this.a;
        c1204760hLb.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(panelChangeListener, "panelChangeListener");
        c1204760hLb.LJIILIIL = listener;
        c1204760hLb.LJIIIIZZ = panelChangeListener;
        c1204760hLb.LJIILJJIL = Boolean.valueOf(z);
        if (z) {
            Keva keva = C03UJ.LIZ;
            long j2 = 0;
            if (keva != null) {
                j = keva.getLong("key_board_animator_duration_up", 0L);
            } else {
                j = 0;
            }
            c1204760hLb.LJIIZILJ = j;
            if (keva != null) {
                j2 = keva.getLong("key_board_animator_duration_down", 0L);
            }
            c1204760hLb.LJIJ = j2;
        }
    }

    public final void LIZLLL(String str, boolean z, boolean z2) {
        String str2;
        HashMap map = new HashMap();
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("keepKeyboard", str2);
        C1204760hLb c1204760hLb = this.a;
        Context context = getContext();
        EditText editText = this.b;
        String str3 = c1204760hLb.LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetPanel panelType =");
        sb.append(-1);
        sb.append(" currentPanelType = ");
        sb.append(c1204760hLb.LJ);
        sb.append(", from=");
        sb.append(0);
        sb.append(" source=");
        sb.append(str);
        C1181130gjU.LIZ(str3, StringBuilderCache.release(sb));
        if (c1204760hLb.LJ != -1) {
            c1204760hLb.LJFF(context, -1, editText, map, str, z2);
        }
    }

    public final void LJ(int i, String str, boolean z) {
        C1204760hLb c1204760hLb = this.a;
        Context context = getContext();
        EditText editText = this.b;
        String str2 = c1204760hLb.LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchPanel panelType =");
        sb.append(i);
        sb.append(" currentPanelType = ");
        sb.append(c1204760hLb.LJ);
        sb.append(" enterMethod = ");
        sb.append(str);
        C1181130gjU.LIZ(str2, StringBuilderCache.release(sb));
        if (c1204760hLb.LJ == i) {
            String str3 = c1204760hLb.LJIIIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#switchPanel() panelType =");
            sb2.append(i);
            sb2.append(" currentPanelType = ");
            sb2.append(c1204760hLb.LJ);
            sb2.append(" enterMethod = ");
            sb2.append(str);
            sb2.append(", so return");
            C1181130gjU.LIZ(str3, StringBuilderCache.release(sb2));
            return;
        }
        c1204760hLb.LJFF(context, i, editText, null, str, z);
    }
}
