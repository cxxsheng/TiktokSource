package com.ss.android.ugc.aweme.im.sdk.chat.input.live.view;

import X.C0FEA;
import X.C0XNL;
import Y.ACListenerS79S0100000_42;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.ImAdvancedNoticeSettingModel;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveAdvanceNoticeDialogEditPan extends ConstraintLayout {
    public Map<Integer, View> a;
    public Function1<? super Long, Unit> b;
    public Function0<Unit> c;
    public final String d;
    public Long e;
    public Conversation f;
    public ImAdvancedNoticeSettingModel g;
    public String h;

    public final Function1<Long, Unit> getGoSettingCallback() {
        return this.b;
    }

    public final Function0<Unit> getOnSendCallback() {
        return this.c;
    }

    public final void E1() {
        D1(R.id.a_p_res_0x7f0a0cd1).setTag("close");
        ((AppCompatImageView) D1(R.id.a_p_res_0x7f0a0cd1)).setBackgroundResource(R.drawable.im_ic_arrow_right_light);
        ((TextView) D1(R.id.a_o_res_0x7f0a0cd0)).setPadding(0, 0, 0, 0);
        ((TextView) D1(R.id.a_o_res_0x7f0a0cd0)).setText(C0FEA.LIZ(R.string.__res_0x7f114559));
    }

    public final void setGoSettingCallback(Function1<? super Long, Unit> function1) {
        this.b = function1;
    }

    public final void setOnSendCallback(Function0<Unit> function0) {
        this.c = function0;
    }

    public final View D1(int i) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.l.v.LiveAdvanceNoticeDialogEditPan", "com_ss_android_ugc_aweme_im_sdk_chat_input_live_view_LiveAdvanceNoticeDialogEditPan_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveAdvanceNoticeDialogEditPan(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAdvanceNoticeDialogEditPan(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        View.inflate(context, R.layout.__res_0x7f0d1cbe, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.xru), new ACListenerS79S0100000_42(this, 84));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.a_r_res_0x7f0a0cd3), new ACListenerS79S0100000_42(this, 85));
        this.d = "LiveAdvanceNoticeDialogEditPan";
        this.e = 0L;
    }
}
