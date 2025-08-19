package com.ss.android.ugc.aweme.ad_xplayer_impl.views;

import X.C0XNL;
import X.C1556780qVN;
import X.C1881280ywl;
import X.C1881290ywm;
import X.C19718311yc;
import X.C19718511ye;
import X.C19766412Ff;
import Y.ACListenerS15S1200000_39;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdXPlayerComplianceView extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    private final int getLayoutId() {
        if (C19718511ye.LIZ()) {
            return R.layout.__res_0x7f0d01cc;
        }
        return R.layout.__res_0x7f0d01cd;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerComplianceView", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerComplianceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setComplianceInfo(C19766412Ff c19766412Ff) {
        if (c19766412Ff == null) {
            return;
        }
        String str = c19766412Ff.LJIL;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = c19766412Ff.LJJ;
        if (str3 == null) {
            str3 = "";
        }
        TextView textView = this.a;
        String string = getContext().getString(R.string.__res_0x7f11b996);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Object[] objArr = new Object[1];
        String str4 = c19766412Ff.LJI;
        if (str4 == null) {
            str4 = "";
        }
        objArr[0] = str4;
        String str5 = String.format(string, Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        textView.setText(str5);
        TextView textView2 = this.b;
        String string2 = getContext().getString(R.string.__res_0x7f11b995);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Object[] objArr2 = new Object[1];
        String str6 = c19766412Ff.LJIJJLI;
        if (str6 == null) {
            str6 = "";
        }
        objArr2[0] = str6;
        String str7 = String.format(string2, Arrays.copyOf(objArr2, 1));
        Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
        textView2.setText(str7);
        TextView textView3 = this.c;
        textView3.setText(textView3.getContext().getString(R.string.__res_0x7f11b9b5));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS15S1200000_39(c19766412Ff, this, str, 1));
        TextView textView4 = this.d;
        textView4.setText(textView4.getContext().getString(R.string.__res_0x7f11b9b7));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS15S1200000_39(c19766412Ff, this, str3, 2));
        TextView textView5 = this.e;
        String string3 = getContext().getString(R.string.__res_0x7f11b997);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Object[] objArr3 = new Object[1];
        String str8 = c19766412Ff.LJJI;
        if (str8 != null) {
            str2 = str8;
        }
        objArr3[0] = str2;
        String str9 = String.format(string3, Arrays.copyOf(objArr3, 1));
        Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
        textView5.setText(str9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdXPlayerComplianceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(getLayoutId(), this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1o2_res_0x7f0ab41f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1oz_res_0x7f0ab41c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1o3_res_0x7f0ab420);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1o4_res_0x7f0ab421);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1o5_res_0x7f0ab422);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }

    public final void LIZ(String str, String str2) throws JSONException {
        String str3;
        String str4;
        SmartRouter.buildRoute(getContext(), str).open();
        C1556780qVN c1556780qVN = C19718311yc.LIZ;
        JSONObject jSONObject = new JSONObject();
        C1881290ywm c1881290ywm = C1881280ywl.LIZ;
        C19766412Ff c19766412Ff = c1881290ywm.LIZ;
        if (c19766412Ff != null) {
            str3 = c19766412Ff.LJFF;
        } else {
            str3 = null;
        }
        jSONObject.put("log_extra", str3);
        jSONObject.put("refer", str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("click_type", "xplay");
        jSONObject.put("ad_extra_data", jSONObject2);
        C19766412Ff c19766412Ff2 = c1881290ywm.LIZ;
        if (c19766412Ff2 == null || (str4 = c19766412Ff2.LIZJ) == null) {
            str4 = "0";
        }
        c1556780qVN.onV1Event("landing_ad", "lp_app_dialog_click", jSONObject, str4, null);
    }
}
