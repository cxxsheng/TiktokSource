package com.ss.android.ugc.aweme.poi.dcard.horizon.feedPhotosModule.view;

import X.C0XNL;
import X.C1012560cLb;
import X.InterfaceC1012550cLa;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DescView extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final View c;
    public final TextView d;
    public final TextView e;
    public InterfaceC1012550cLa f;
    public int g;

    public final void setCurrentPage(int i) {
        this.g = i;
    }

    public final void setCallBack(InterfaceC1012550cLa callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f = callback;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.hor.fee101.v.DescView", "com_ss_android_ugc_aweme_poi_dcard_horizon_feedPhotosModule_view_DescView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DescView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d287f, this, true);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t18);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t17);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2o9_res_0x7f0aba71);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j28);
    }

    public final void LIZ(Aweme aweme, String str, String str2) {
        String str3;
        if (C1012560cLb.LIZJ(aweme)) {
            str3 = "click_location_detail";
        } else if (C1012560cLb.LIZIZ(aweme)) {
            str3 = "click_groupbuy_detail";
        } else {
            str3 = "";
        }
        InterfaceC1012550cLa interfaceC1012550cLa = this.f;
        if (interfaceC1012550cLa != null) {
            interfaceC1012550cLa.LJJIL(str3, str);
        }
        IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
        if (iPoiDCardServiceLJIJ != null) {
            iPoiDCardServiceLJIJ.LJIIIZ(aweme, Integer.valueOf(this.g), str, str2, null);
        }
    }
}
