package com.ss.android.ugc.aweme.im.face2face.group.ui;

import X.C0XNL;
import X.C1376750lp0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2fGroupCommandExpiredView extends FrameLayout {
    public Map<Integer, View> a;

    public final void setOnBackClick(Function0<Unit> click) {
        Intrinsics.checkNotNullParameter(click, "click");
        View viewLIZ = LIZ(R.id._1q__res_0x7f0ab477);
        if (viewLIZ != null) {
            ViewExtentionKt.LIZ(viewLIZ);
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewLIZ, new ALambdaS888S0100000_4(click, (Function0<Unit>) 274));
        }
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fac1.gr.ui.F2fGroupCommandExpiredView", "com_ss_android_ugc_aweme_im_face2face_group_ui_F2fGroupCommandExpiredView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCommand(EnterF2fParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ViewGroup viewGroup = (ViewGroup) LIZ(R.id.pfj);
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        if (params.isWordUiForHLG()) {
            DmtTextView dmtTextView = new DmtTextView(getContext());
            dmtTextView.setTextSize(40.0f);
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.TextPrimary));
            RelationService.INSTANCE.f2fService().f2fService();
            C1376750lp0.LIZ.LJ(dmtTextView, params.getInputCommand(), params.getInputCommandNo());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            ViewGroup viewGroup2 = (ViewGroup) LIZ(R.id.pfj);
            if (viewGroup2 != null) {
                viewGroup2.addView(dmtTextView, layoutParams);
            }
        } else {
            String inputCommand = params.getInputCommand();
            if (inputCommand != null) {
                for (int i = 0; i < inputCommand.length(); i++) {
                    char cCharAt = inputCommand.charAt(i);
                    DmtTextView dmtTextView2 = new DmtTextView(getContext());
                    dmtTextView2.setTextSize(40.0f);
                    if (params.isNumberUiForHLG()) {
                        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.__res_0x7f060156));
                    } else {
                        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.__res_0x7f060098));
                    }
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    double d = 8;
                    layoutParams2.setMarginStart(UnitUtils.dp2px(d));
                    layoutParams2.setMarginEnd(UnitUtils.dp2px(d));
                    dmtTextView2.setText(String.valueOf(cCharAt));
                    ViewGroup viewGroup3 = (ViewGroup) LIZ(R.id.pfj);
                    if (viewGroup3 != null) {
                        viewGroup3.addView(dmtTextView2, layoutParams2);
                    }
                }
            }
        }
        if (params.isUiForHLG()) {
            ((TextView) LIZ(R.id._1y3_res_0x7f0ab5b2)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#A74817"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2fGroupCommandExpiredView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        View.inflate(context, R.layout.__res_0x7f0d1311, this);
    }
}
