package com.ss.android.ugc.aweme.ad.search.views;

import X.C05FB;
import X.C0G0D;
import X.C0XNL;
import X.C0YUT;
import X.C0YUZ;
import X.C826780WOr;
import X.C930390aD4;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchAdView extends C05FB {
    public View a;
    public View b;
    public C0YUZ c;
    public SearchAdData d;

    @Override // X.C05FB
    public View getLineDevider() {
        return this.a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w06);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0m_res_0x7f0a047d);
    }

    @Override // X.C05FB, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.sea.vie3.SearchAdView", "com_ss_android_ugc_aweme_ad_search_views_SearchAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C05FB
    public void setup(SearchAdData searchAdData) {
        this.d = searchAdData;
        if (searchAdData.adStyleType == 13) {
            this.a.setVisibility(0);
            setPadding(UnitUtils.dp2px(16.0d), 0, 0, 0);
            if (this.c == null) {
                this.c = new C0YUZ(this.b);
            }
            C0YUZ c0yuz = this.c;
            SearchAdData adData = this.d;
            c0yuz.getClass();
            Intrinsics.checkNotNullParameter(adData, "adData");
            c0yuz.LJ = adData;
            if (TextUtils.isEmpty(adData.title)) {
                c0yuz.LIZIZ.setVisibility(8);
            } else {
                c0yuz.LIZIZ.setText(adData.title);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0yuz.LIZIZ, new ACListenerS58S0100000_21(c0yuz, 81));
                c0yuz.LIZIZ.setVisibility(0);
                C0YUT.LIZIZ("show", String.valueOf(adData.id), "link", adData.logExtra);
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().LIZ("show", adData.trackUrlList, Long.valueOf(adData.getCreativeId()), adData.logExtra);
            }
            if (CollectionUtils.isEmpty(adData.challengeList)) {
                c0yuz.LIZJ.setVisibility(8);
            } else {
                C826780WOr c826780WOr = c0yuz.LIZLLL;
                if (c826780WOr == null) {
                    C826780WOr c826780WOr2 = new C826780WOr(C0G0D.LIZ(adData.challengeList), c0yuz);
                    c0yuz.LIZLLL = c826780WOr2;
                    c0yuz.LIZJ.setAdapter(c826780WOr2);
                } else {
                    List<? extends Challenge> list = C0G0D.LIZ(adData.challengeList);
                    Intrinsics.checkNotNullParameter(list, "list");
                    c826780WOr.a = list;
                    c826780WOr.notifyDataSetChanged();
                }
                c0yuz.LIZJ.setVisibility(0);
            }
            this.b.setVisibility(0);
        }
    }

    public SearchAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
